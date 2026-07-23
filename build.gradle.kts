import org.apache.tools.ant.taskdefs.SignJar
import org.gradle.api.Project
import org.gradle.api.Task
import org.gradle.api.artifacts.dsl.RepositoryHandler
import org.gradle.api.plugins.JavaLibraryPlugin
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.api.plugins.quality.Checkstyle
import org.gradle.api.publish.PublishingExtension
import org.gradle.api.publish.maven.MavenPublication
import org.gradle.api.publish.maven.plugins.MavenPublishPlugin
import org.gradle.api.tasks.JavaExec
import org.gradle.api.tasks.bundling.AbstractArchiveTask
import org.gradle.api.tasks.bundling.Jar
import org.gradle.api.tasks.compile.JavaCompile
import org.gradle.api.tasks.testing.Test
import org.gradle.jvm.toolchain.JavaLanguageVersion

buildscript {
    /*
     * The injector plugin is loaded from the root buildscript classpath.
     *
     * Injector plugin 2.0.8 requests ASM 9.0, which cannot read modern
     * Java class files. Keep the working ASM override here.
     */
    configurations.named("classpath") {
        resolutionStrategy {
            force(
                "org.ow2.asm:asm:9.7.1",
                "org.ow2.asm:asm-analysis:9.7.1",
                "org.ow2.asm:asm-commons:9.7.1",
                "org.ow2.asm:asm-tree:9.7.1",
                "org.ow2.asm:asm-util:9.7.1"
            )
        }
    }

    repositories {
        mavenLocal()
        gradlePluginPortal()

        maven {
            name = "runeLiteRepository"
            url = uri("https://repo.runelite.net")
        }

        maven {
            name = "jbx5Hosting"
            url = uri(
                "https://raw.githubusercontent.com/jbx5/hosting/master"
            )
        }

        mavenCentral()

        maven {
            name = "openOsrsRepository"
            url = uri(
                "https://repo.openosrs.com/repository/maven"
            )
        }

        maven {
            name = "openOsrsHosting"
            url = uri(
                "https://raw.githubusercontent.com/" +
                        "runewiki/openosrs-hosting/master"
            )
        }
    }

    dependencies {
        classpath("com.openosrs:script-assembler-plugin:1.0.1")
        classpath("com.openosrs:injector-plugin:2.0.8")
    }
}

plugins {
    application
}

/*
 * Root project
 */

val localGitCommit = "n/a"

group = "net.unethicalite"
version = ProjectVersions.unethicaliteVersion

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(23))
    }

    sourceCompatibility = JavaVersion.VERSION_23
    targetCompatibility = JavaVersion.VERSION_23
}

application {
    /*
     * Preserve the existing distribution entry point.
     *
     * Development execution tasks explicitly launch Unethicalite below.
     */
    mainClass.set("net.runelite.client.RuneLite")
}

/*
 * The root project is the application launcher.
 *
 * Declaring runelite-client as a normal runtime dependency prevents the root
 * tasks from resolving another project's runtimeClasspath directly.
 */
repositories {
    configureProjectRepositories()
}

dependencies {
    runtimeOnly(project(":runelite-client"))
}

val java23Launcher = javaToolchains.launcherFor {
    languageVersion.set(JavaLanguageVersion.of(23))
}

val clientRuntimeClasspath = sourceSets.main
    .get()
    .runtimeClasspath

/*
 * Shared project identity and publishing plugin
 */

allprojects {
    group = "net.unethicalite"
    version = ProjectVersions.unethicaliteVersion

    apply<MavenPublishPlugin>()
}

/*
 * Shared subproject configuration
 */

subprojects {
    apply<JavaLibraryPlugin>()

    repositories {
        configureProjectRepositories()
    }

    configure<JavaPluginExtension> {
        /*
         * Compile using JDK 23 while preserving the current Java 11 bytecode
         * baseline until each module is reviewed separately.
         *
         * Individual module scripts may override these values.
         */
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(23))
        }

        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    extra["gitCommit"] = localGitCommit

    extra["rootPath"] = rootDir
        .toString()
        .replace("\\", "/")

    configurePublishing()

    configurations.named("compileOnly") {
        extendsFrom(
            configurations.named("annotationProcessor").get()
        )
    }

    configureSubprojectTasks()
}

/*
 * Client execution tasks
 */

tasks.named<JavaExec>("run") {
    group = "openosrs"
    description = "Runs the Unethicalite client."

    classpath = clientRuntimeClasspath
    javaLauncher.set(java23Launcher)

    enableAssertions = true
    mainClass.set("net.unethicalite.client.Unethicalite")
}

tasks.register<JavaExec>("runLocal") {
    group = "_nr"
    description = "Runs the client in local developer mode."

    classpath = clientRuntimeClasspath
    javaLauncher.set(java23Launcher)

    enableAssertions = true
    mainClass.set("net.unethicalite.client.Unethicalite")

    args(
        "--local",
        "--developer-mode"
    )
}

tasks.register<JavaExec>("runLiveDev") {
    group = "_nr"
    description = "Runs the live client in developer mode."

    classpath = clientRuntimeClasspath
    javaLauncher.set(java23Launcher)

    enableAssertions = true
    mainClass.set("net.unethicalite.client.Unethicalite")

    args("--developer-mode")
}

/*
 * Repository configuration
 */

fun RepositoryHandler.configureProjectRepositories() {
    if (System.getenv("JITPACK") != null) {
        mavenLocal()
    }

    /*
     * Project-local dependencies, including the local vanilla client.
     */
    maven {
        name = "projectLocalMaven"
        url = rootProject
            .file("_local-maven")
            .toURI()

        metadataSources {
            mavenPom()
            artifact()
        }
    }

    exclusiveContent {
        forRepository {
            maven {
                name = "jitPack"
                url = uri("https://jitpack.io")
            }
        }

        filter {
            includeGroup(
                "com.github.petitparser.java-petitparser"
            )

            includeModule(
                "com.github.petitparser",
                "java-petitparser"
            )
        }
    }

    exclusiveContent {
        forRepository {
            maven {
                name = "runeLiteRepository"
                url = uri("https://repo.runelite.net")
            }
        }

        filter {
            includeModule(
                "net.runelite",
                "discord"
            )

            includeModule(
                "net.runelite",
                "orange-extensions"
            )
        }
    }

    maven {
        name = "jbx5Hosting"
        url = uri(
            "https://raw.githubusercontent.com/jbx5/hosting/master"
        )
    }

    mavenCentral()

    maven {
        name = "openOsrsRepository"
        url = uri(
            "https://repo.openosrs.com/repository/maven"
        )
    }

    exclusiveContent {
        forRepository {
            maven {
                name = "openOsrsHosting"
                url = uri(
                    "https://raw.githubusercontent.com/" +
                            "runewiki/openosrs-hosting/master"
                )
            }
        }

        filter {
            includeModule(
                "net.runelite",
                "fernflower"
            )
        }
    }
}

/*
 * Maven publishing
 */

fun Project.configurePublishing() {
    configure<PublishingExtension> {
        repositories {
            maven {
                name = "localBuildRepository"

                url = layout.buildDirectory
                    .dir("repo")
                    .get()
                    .asFile
                    .toURI()
            }

            val repositoryUrl = System.getenv("REPO_URL")

            if (!repositoryUrl.isNullOrBlank()) {
                maven {
                    name = "remoteRepository"
                    url = uri(repositoryUrl)

                    credentials {
                        username = System.getenv("REPO_USERNAME")
                        password = System.getenv("REPO_PASSWORD")
                    }
                }
            }
        }

        publications {
            register<MavenPublication>("mavenJava") {
                from(components["java"])
            }
        }
    }
}

/*
 * Shared subproject task configuration
 */

fun Project.configureSubprojectTasks() {
    tasks.withType<Test>().configureEach {
        /*
         * Preserve the current project behavior while the overhaul is active.
         * Tests will be enabled module by module after they are audited.
         */
        exclude("**/*")
    }

    tasks.withType<AbstractArchiveTask>().configureEach {
        isPreserveFileTimestamps = false
        isReproducibleFileOrder = true

        dirPermissions {
            unix("0755")
        }

        filePermissions {
            unix("0644")
        }
    }

    tasks.withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
    }

    tasks.withType<Checkstyle>().configureEach {
        group = "verification"

        exclude("**/ScriptVarType.java")
        exclude("**/LayoutSolver.java")
        exclude("**/RoomType.java")
    }

    tasks.withType<Jar>().configureEach {
        exclude("**/devtoolsplugin/**")

        doLast {
            signJarOutputsIfConfigured()
        }
    }
}

/*
 * Optional JAR signing
 */

fun Task.signJarOutputsIfConfigured() {
    val keyStore = System.getProperty("signKeyStore")
        ?: return

    val storePassword = System.getProperty("signStorePass")
        ?: throw GradleException(
            "The signStorePass system property is required " +
                    "when signKeyStore is set."
        )

    val alias = System.getProperty("signAlias")
        ?: throw GradleException(
            "The signAlias system property is required " +
                    "when signKeyStore is set."
        )

    ant.invokeMethod(
        "echo",
        mapOf(
            "message" to "Initializing Ant for JAR signing"
        )
    )

    outputs.files.forEach { outputFile ->
        if (
            !outputFile.isFile ||
            outputFile.extension != "jar"
        ) {
            return@forEach
        }

        SignJar().apply {
            project = ant.project

            setKeystore(keyStore)
            setStorepass(storePassword)
            setAlias(alias)
            setJar(outputFile)
            setSignedjar(outputFile)

            execute()
        }
    }
}