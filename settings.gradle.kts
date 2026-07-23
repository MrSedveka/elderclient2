pluginManagement {
    repositories {
        /*
         * Preserve the existing repository order because this project may use
         * locally published legacy plugins during development.
         */
        gradlePluginPortal()
        mavenCentral()
        mavenLocal()

        maven {
            name = "openOsrsHosting"
            url = uri(
                "https://raw.githubusercontent.com/open-osrs/hosting/master"
            )
        }

        maven {
            name = "openOsrsRepository"
            url = uri(
                "https://repo.openosrs.com/repository/maven"
            )
        }

        maven {
            name = "runeLiteRepository"
            url = uri("https://repo.runelite.net")
        }
    }
}

rootProject.name = "ElysiumClient"

include(
    ":cache",
    ":deobfuscator",
    ":http-api",
    ":injected-client",
    ":injection-annotations",
    ":runelite-api",
    ":runelite-client",
    ":runelite-jshell",
    ":runelite-mixins",
    ":runescape-api",
    ":runescape-client",
    ":wiki-scraper"
)

/*
 * Every included module is stored directly under the root project and uses
 * a module-specific Kotlin DSL build script, for example:
 *
 *   cache/cache.gradle.kts
 *   runelite-client/runelite-client.gradle.kts
 */
rootProject.children.forEach { child ->
    child.projectDir = file(child.name)
    child.buildFileName = "${child.name}.gradle.kts"

    check(child.projectDir.isDirectory) {
        "Project '${child.path}' must have directory '${child.projectDir}'."
    }

    check(child.buildFile.isFile) {
        "Project '${child.path}' must have build script '${child.buildFile}'."
    }
}
