<div align="center">

<h1>Elysium Client</h1>

<p><strong>An independently maintained open-source fork of OpenOSRS and Unethicalite</strong></p>

<p>
  <a href="./README.md"><strong>Overview</strong></a>
  &nbsp;&bull;&nbsp;
  <a href="./docs/ROADMAP.md"><strong>Roadmap</strong></a>
  &nbsp;&bull;&nbsp;
  <a href="./docs/UPDATES.md"><strong>Updates</strong></a>
  &nbsp;&bull;&nbsp;
  <a href="./.github/CONTRIBUTING.md"><strong>Contributing</strong></a>
  &nbsp;&bull;&nbsp;
  <a href="./LICENSE"><strong>License</strong></a>
</p>

<p>
  <img alt="Java 23" src="https://img.shields.io/badge/Java-23-ED8B00?style=flat-square&logo=openjdk&logoColor=white">
  <img alt="Gradle 8.10.2" src="https://img.shields.io/badge/Gradle-8.10.2-02303A?style=flat-square&logo=gradle&logoColor=white">
  <img alt="Kotlin 1.9.24" src="https://img.shields.io/badge/Kotlin-1.9.24-7F52FF?style=flat-square&logo=kotlin&logoColor=white">
  <img alt="Revision 211 protected" src="https://img.shields.io/badge/Revision-211_protected-8250DF?style=flat-square">
</p>

</div>

<table>
  <tbody>
    <tr>
      <td>
        <a href="./docs/ROADMAP.md"><strong>🗺️ Roadmap</strong></a><br>
        Exact modernization batches, compatibility gates, and proof of work
      </td>
      <td>
        <a href="./docs/UPDATES.md"><strong>📰 Updates</strong></a><br>
        Dated development progress and completed milestones
      </td>
      <td>
        <a href="./README.md#building"><strong>🛠️ Build</strong></a><br>
        Compile, test, inject, and run the client locally
      </td>
      <td>
        <a href="./.github/CONTRIBUTING.md"><strong>🤝 Contribute</strong></a><br>
        Compatibility-first contribution and validation rules
      </td>
    </tr>
  </tbody>
</table>

---

I am actively maintaining and modernizing this project as a long-term development and learning experience. The goal is to preserve the existing client, plugin, injection, and private-server functionality while gradually improving the build system, Java platform, dependencies, tests, documentation, and internal APIs.

Development discussion and knowledge sharing take place in the project Discord:

**Discord:** https://discord.gg/

> [!IMPORTANT]
> This repository is undergoing incremental modernization. Compatibility-sensitive components are being preserved and tested while the surrounding platform is upgraded.

---

## Project Status

<table>
  <thead>
    <tr>
      <th>Component</th>
      <th>Current baseline</th>
      <th>Long-term target</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td>Java</td>
      <td><img alt="Java: 23" src="https://img.shields.io/badge/Java-23-ED8B00?style=flat-square"></td>
      <td><img alt="Java: 25" src="https://img.shields.io/badge/Java-25-ED8B00?style=flat-square"></td>
    </tr>
    <tr>
      <td>Gradle</td>
      <td><img alt="Gradle: 8.10.2" src="https://img.shields.io/badge/Gradle-8.10.2-02303A?style=flat-square"></td>
      <td><img alt="Gradle: 9.6.1" src="https://img.shields.io/badge/Gradle-9.6.1-02303A?style=flat-square"></td>
    </tr>
    <tr>
      <td>Kotlin</td>
      <td><img alt="Kotlin: 1.9.24" src="https://img.shields.io/badge/Kotlin-1.9.24-7F52FF?style=flat-square"></td>
      <td><img alt="Kotlin: 2.4.0" src="https://img.shields.io/badge/Kotlin-2.4.0-7F52FF?style=flat-square"></td>
    </tr>
    <tr>
      <td>Protected client revision</td>
      <td><img alt="revision: 211" src="https://img.shields.io/badge/revision-211-8250DF?style=flat-square"></td>
      <td>Preserved until a separately validated revision migration</td>
    </tr>
    <tr>
      <td>Modernization</td>
      <td><img alt="status: in progress" src="https://img.shields.io/badge/status-in_progress-d29922?style=flat-square"></td>
      <td>Phase 11 final validation</td>
    </tr>
  </tbody>
</table>

> [!IMPORTANT]
> The revision-211 gamepack and injection pipeline are protected compatibility inputs. Modernization work is completed incrementally with focused tests, roadmap updates, and Git commits for each accepted change.

### Current Focus

<table>
  <tbody>
    <tr>
      <td><strong>Next chapter</strong></td>
      <td><a href="./docs/ROADMAP.md#phase-53--runelite-api-340-files"><code>Phase 5.3 — runelite-api</code></a></td>
    </tr>
    <tr>
      <td><strong>Status</strong></td>
      <td><img alt="status: ready" src="https://img.shields.io/badge/status-ready-0969da?style=flat-square"></td>
    </tr>
    <tr>
      <td><strong>Prepared scope</strong></td>
      <td>340 module files, 334 main Java files, 23 tightly scoped source batches</td>
    </tr>
    <tr>
      <td><strong>Required gates</strong></td>
      <td><code>runelite-api:test</code>, dependent compilation, API-surface checks, and injector verification</td>
    </tr>
  </tbody>
</table>

### Complete Modernization Tracker

<details>
<summary><strong>View every planned modernization step and its current status</strong></summary>

<br>

<table>
  <thead>
    <tr>
      <th>Step</th>
      <th>Scope</th>
      <th>Status</th>
      <th>Current record</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-1--gradle-foundation"><strong>Phase 1</strong></a></td>
      <td>Gradle foundation</td>
      <td><img alt="status: complete" src="https://img.shields.io/badge/status-complete-2ea44f?style=flat-square"></td>
      <td>Build foundation stabilized</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-2--buildsrc-modernization"><strong>Phase 2</strong></a></td>
      <td><code>buildSrc</code> modernization</td>
      <td><img alt="status: complete" src="https://img.shields.io/badge/status-complete-2ea44f?style=flat-square"></td>
      <td>Build logic modernized</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-3--module-build-scripts"><strong>Phase 3</strong></a></td>
      <td>Module build scripts</td>
      <td><img alt="status: complete" src="https://img.shields.io/badge/status-complete-2ea44f?style=flat-square"></td>
      <td>All module scripts modernized</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-4--injector-pipeline-protection"><strong>Phase 4</strong></a></td>
      <td>Injector pipeline protection</td>
      <td><img alt="status: complete" src="https://img.shields.io/badge/status-complete-2ea44f?style=flat-square"></td>
      <td>Protected verifier established</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-5--source-modernization"><strong>Phase 5</strong></a></td>
      <td>Source modernization</td>
      <td><img alt="status: in progress" src="https://img.shields.io/badge/status-in_progress-d29922?style=flat-square"></td>
      <td>Incremental module-by-module work</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-51--http-api--exact-completed-roadmap"><strong>Phase 5.1</strong></a></td>
      <td><code>http-api</code></td>
      <td><img alt="status: complete" src="https://img.shields.io/badge/status-complete-2ea44f?style=flat-square"></td>
      <td>111 current files accounted for</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-52--cache--exact-completed-roadmap"><strong>Phase 5.2</strong></a></td>
      <td><code>cache</code></td>
      <td><img alt="status: complete" src="https://img.shields.io/badge/status-complete-2ea44f?style=flat-square"></td>
      <td>390 current files accounted for</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-53--runelite-api-340-files"><strong>Phase 5.3</strong></a></td>
      <td><code>runelite-api</code></td>
      <td><img alt="status: ready" src="https://img.shields.io/badge/status-ready-0969da?style=flat-square"></td>
      <td>Exact 340-file roadmap prepared</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-54--runelite-jshell-9-files"><strong>Phase 5.4</strong></a></td>
      <td><code>runelite-jshell</code></td>
      <td><img alt="status: not started" src="https://img.shields.io/badge/status-not_started-6e7781?style=flat-square"></td>
      <td>9 files</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-55--wiki-scraper-9-files"><strong>Phase 5.5</strong></a></td>
      <td><code>wiki-scraper</code></td>
      <td><img alt="status: not started" src="https://img.shields.io/badge/status-not_started-6e7781?style=flat-square"></td>
      <td>9 files</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-56--deobfuscator-390-files"><strong>Phase 5.6</strong></a></td>
      <td><code>deobfuscator</code></td>
      <td><img alt="status: not started" src="https://img.shields.io/badge/status-not_started-6e7781?style=flat-square"></td>
      <td>390 files</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-57--runelite-client-core-2610-files-total"><strong>Phase 5.7</strong></a></td>
      <td><code>runelite-client</code> core</td>
      <td><img alt="status: not started" src="https://img.shields.io/badge/status-not_started-6e7781?style=flat-square"></td>
      <td>2,610 files total</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-58--built-in-runelite-plugin-inventory"><strong>Phase 5.8</strong></a></td>
      <td>Built-in RuneLite plugins</td>
      <td><img alt="status: not started" src="https://img.shields.io/badge/status-not_started-6e7781?style=flat-square"></td>
      <td>Inventory and modernization</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-59--additional-bundled-pluginapplication-families"><strong>Phase 5.9</strong></a></td>
      <td>Bundled plugin/application families</td>
      <td><img alt="status: not started" src="https://img.shields.io/badge/status-not_started-6e7781?style=flat-square"></td>
      <td>Additional package families</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-510--unethicalite-automation-layer"><strong>Phase 5.10</strong></a></td>
      <td>Unethicalite automation layer</td>
      <td><img alt="status: not started" src="https://img.shields.io/badge/status-not_started-6e7781?style=flat-square"></td>
      <td>Automation-facing APIs</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-511--gpu-and-117-hd"><strong>Phase 5.11</strong></a></td>
      <td>GPU and 117 HD</td>
      <td><img alt="status: not started" src="https://img.shields.io/badge/status-not_started-6e7781?style=flat-square"></td>
      <td>Rendering and native boundaries</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-512--resources-and-client-scripts"><strong>Phase 5.12</strong></a></td>
      <td>Resources and client scripts</td>
      <td><img alt="status: not started" src="https://img.shields.io/badge/status-not_started-6e7781?style=flat-square"></td>
      <td>Runtime resources and scripts</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-513--injection-annotations-16-files"><strong>Phase 5.13</strong></a></td>
      <td><code>injection-annotations</code></td>
      <td><img alt="status: not started" src="https://img.shields.io/badge/status-not_started-6e7781?style=flat-square"></td>
      <td>16 files</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-514--runescape-api-293-files"><strong>Phase 5.14</strong></a></td>
      <td><code>runescape-api</code></td>
      <td><img alt="status: not started" src="https://img.shields.io/badge/status-not_started-6e7781?style=flat-square"></td>
      <td>293 files</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-515--runelite-mixins-128-files"><strong>Phase 5.15</strong></a></td>
      <td><code>runelite-mixins</code></td>
      <td><img alt="status: not started" src="https://img.shields.io/badge/status-not_started-6e7781?style=flat-square"></td>
      <td>128 files</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-516--runescape-client-523-files"><strong>Phase 5.16</strong></a></td>
      <td><code>runescape-client</code></td>
      <td><img alt="status: not started" src="https://img.shields.io/badge/status-not_started-6e7781?style=flat-square"></td>
      <td>523 files</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-6--runtime-and-service-modernization"><strong>Phase 6</strong></a></td>
      <td>Runtime and service modernization</td>
      <td><img alt="status: not started" src="https://img.shields.io/badge/status-not_started-6e7781?style=flat-square"></td>
      <td>Runtime behavior and services</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-7--dependency-and-local-maven-modernization"><strong>Phase 7</strong></a></td>
      <td>Dependency and local Maven modernization</td>
      <td><img alt="status: not started" src="https://img.shields.io/badge/status-not_started-6e7781?style=flat-square"></td>
      <td>Dependency and artifact migration</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-8--testing-static-analysis-and-reproducibility"><strong>Phase 8</strong></a></td>
      <td>Testing, static analysis, and reproducibility</td>
      <td><img alt="status: not started" src="https://img.shields.io/badge/status-not_started-6e7781?style=flat-square"></td>
      <td>Project-wide quality gates</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-9--packaging-branding-and-release-engineering"><strong>Phase 9</strong></a></td>
      <td>Packaging, branding, and release engineering</td>
      <td><img alt="status: not started" src="https://img.shields.io/badge/status-not_started-6e7781?style=flat-square"></td>
      <td>Installers, releases, and branding</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-10--gradle-9-kotlin-24-and-java-25-migration"><strong>Phase 10</strong></a></td>
      <td>Gradle 9, Kotlin 2.4, and Java 25</td>
      <td><img alt="status: not started" src="https://img.shields.io/badge/status-not_started-6e7781?style=flat-square"></td>
      <td>Final platform migration</td>
    </tr>
    <tr>
      <td><a href="./docs/ROADMAP.md#phase-11--final-validation"><strong>Phase 11</strong></a></td>
      <td>Final validation</td>
      <td><img alt="status: not started" src="https://img.shields.io/badge/status-not_started-6e7781?style=flat-square"></td>
      <td>Complete project acceptance gate</td>
    </tr>
  </tbody>
</table>

</details>

<p>
  <a href="./docs/ROADMAP.md"><strong>Open the complete roadmap</strong></a>
  &nbsp;&bull;&nbsp;
  <a href="./docs/UPDATES.md"><strong>Read development updates</strong></a>
</p>

---

## About the Project

Elysium Client is based on the RuneLite, OpenOSRS, Unethicalite, and Devious Client ecosystems.

The project includes:

- An extended RuneLite API
- Client interaction helpers
- Packet APIs
- Pathfinding
- Cached definitions and compositions
- Plugin development utilities
- A configurable interaction system
- A reduced client environment
- Private-server integration support
- A protected deobfuscation and injection pipeline

This fork is maintained independently and is not an official continuation of any upstream project.

---

## Features

### Extended RuneLite API

RuneLite types such as actors, NPCs, tile objects, items, widgets, and other client entities are extended with higher-level interaction APIs.

Examples:

```text
npc.interact("Attack");
tileObject.interact("Open");
```

The mixin and injection layers provide the bridge between the vanilla client and these extended APIs.

---

### Simplified Game API

The project includes convenience APIs for locating and interacting with common game entities.

```text
Inventory.getFirst("Coins");
NPCs.getNearest("Goblin");
Magic.cast("Wind Strike");
```

These APIs reduce repetitive client-state, collection, and lookup code when developing plugins.

---

### Definitions and Compositions

Item, NPC, object, and widget information often originates from client-thread-sensitive composition lookups.

The client caches composition data where possible, reducing repeated client-thread lookups and allowing supported information to remain available from other execution contexts.

Examples include:

```text
tileObject.getName();
widget.isVisible();
item.getActions();
```

A client-thread lookup may still be required when the requested composition has not yet been cached.

---

### Packet API

The client exposes supported game-packet builders for direct client-to-server interaction.

```text
ItemPackets
    .createFirstAction(widgetId, itemId, slot)
    .send();
```

Packet structures are revision-sensitive and must remain synchronized with the protected client revision and target server protocol.

---

### Pathfinding

The pathfinding API supports:

- Local navigation
- Long-distance route calculation
- Collision-aware movement
- Transports
- Teleports
- Region-based navigation data

Collision and region information may depend on the configured backend and server environment.

---

### Interaction System

Supported interaction methods include:

- Standard client invokes
- Mouse-based interaction
- Packet-based interaction
- Configurable click behavior
- Configurable interaction timing
- Natural mouse movement support

Interaction behavior can be configured through the client’s interaction-related plugins and APIs.

---

### Natural Mouse Support

The interaction API supports integration with the NaturalMouse library.

Natural mouse behavior can be enabled and configured through the relevant interaction plugin settings.

---

### Plugin Development

The project supports traditional RuneLite-style plugins along with additional plugin models intended to simplify recurring and task-driven behavior.

```text
LoopedPlugin
TaskPlugin
```

The external plugin system also supports additional repository configurations, including private GitHub repositories when properly configured.

---

### Minimal Client Environment

The project can be assembled with a reduced client environment for development scenarios where the complete RuneLite interface and plugin stack are unnecessary.

A minimal environment may reduce memory and CPU usage when running specialized client integrations or multiple development instances.

---

## Plugin Compatibility

The project retains a substantial amount of RuneLite and OpenOSRS-compatible infrastructure.

Many existing plugins may continue to work without modification. However, universal compatibility cannot be guaranteed because plugins may depend on:

- Outdated internal APIs
- Revision-specific mappings
- Removed upstream behavior
- Injection implementation details
- Specific RuneLite versions
- Specific OpenOSRS versions
- External dependencies
- Server-specific behavior

Compatibility-sensitive changes should be tested against:

- `runelite-api`
- `runelite-client`
- `runelite-mixins`
- `runescape-api`
- `runescape-client`
- The injected client artifact
- The configured game revision
- The target server environment

---

## Repository Structure

<details>
<summary><strong>Show the complete module tree</strong></summary>

```text
Elysium-Client/
├── _local-maven/             Protected local compatibility artifacts
├── buildSrc/                 Custom Gradle build logic
├── cache/                    Cache reading and definition tools
├── config/                   Injector verification and baseline configuration
├── deobfuscator/             Deobfuscation and injection tooling
├── docs/                     Roadmap and project documentation
├── http-api/                 Shared HTTP, Gson, and WebSocket API
├── injected-client/          Generated injected-client artifact
├── injection-annotations/    Injection annotation definitions
├── runelite-api/             Public RuneLite-facing API
├── runelite-client/          Main desktop client and plugins
├── runelite-jshell/          JShell integration
├── runelite-mixins/          Client mixins
├── runescape-api/            Mapped RuneScape client API
├── runescape-client/         Vanilla-client integration
└── wiki-scraper/             Wiki data tooling
```

</details>

---

## Protected Compatibility Components

Several parts of the repository are currently considered compatibility-sensitive.

These include:

- The revision-211 vanilla gamepack
- The patched deobfuscator dependency
- Injection annotations
- RuneScape API mappings
- Client mixins
- Injected-client generation
- Java 8 bytecode boundaries
- Packet definitions
- Protocol-sensitive client code

Avoid broad formatting changes, automatic rewrites, package renames, or dependency refreshes in these areas without completing the injector verification process.

> [!CAUTION]
> Do not run Gradle with `--refresh-dependencies` unless the protected deobfuscator and compatibility artifacts have been reviewed. The injector currently depends on a patched cached artifact.

---

## Developer Operations

<table>
  <tbody>
    <tr>
      <td><a href="#requirements"><strong>Requirements</strong></a></td>
      <td><a href="#cloning-the-repository"><strong>Clone</strong></a></td>
      <td><a href="#building"><strong>Build</strong></a></td>
      <td><a href="#injector-verification"><strong>Verify</strong></a></td>
      <td><a href="#running-the-client"><strong>Run</strong></a></td>
      <td><a href="#git-workflow"><strong>Git</strong></a></td>
    </tr>
  </tbody>
</table>

---

## Requirements

The current development baseline requires:

- Windows, Linux, or macOS
- JDK 23
- Git
- The included Gradle wrapper
- The protected local Maven artifacts included with the repository

Verify Java:

### Windows PowerShell

```powershell
java -version
```

### Linux or macOS

```bash
java -version
```

The current development environment should report Java 23.

Verify Gradle:

### Windows PowerShell

```powershell
.\gradlew.bat --version
```

### Linux or macOS

```bash
./gradlew --version
```

---

## Cloning the Repository

```powershell
git clone YOUR_REPOSITORY_URL
cd Elysium-Client
```

The repository includes required compatibility artifacts under `_local-maven`.

Do not remove that directory unless the dependencies have been migrated to another verified source.

---

<a id="building"></a>

## Building

### Compile the HTTP API

```powershell
.\gradlew.bat :http-api:compileJava `
    --no-daemon `
    --warning-mode all `
    --stacktrace
```

### Run the HTTP API tests

```powershell
.\gradlew.bat :http-api:test `
    --no-daemon `
    --warning-mode all `
    --stacktrace
```

### Run a clean HTTP API test

```powershell
.\gradlew.bat :http-api:clean :http-api:test `
    --offline `
    --no-daemon `
    --rerun-tasks `
    --warning-mode all `
    --stacktrace
```

### Build the injected client

```powershell
.\gradlew.bat :injected-client:inject `
    --offline `
    --no-daemon `
    --no-build-cache `
    --rerun-tasks `
    --stacktrace
```

---

## Injector Verification

Run the complete protected injector verification:

```powershell
powershell.exe `
    -NoProfile `
    -ExecutionPolicy Bypass `
    -File ".\config\verify-injector-pipeline.ps1"
```

A faster verification can be used after the injected artifact has already been generated:

```powershell
powershell.exe `
    -NoProfile `
    -ExecutionPolicy Bypass `
    -File ".\config\verify-injector-pipeline.ps1" `
    -SkipBuild
```

The verifier checks important compatibility conditions, including:

- Protected vanilla gamepack integrity
- Patched deobfuscator integrity
- Java 8 bytecode boundaries
- Generated injected-client structure
- Presence of `client.class`
- Injected artifact resource copying
- Compatibility baseline configuration

---

## Running the Client

Run the local development client with:

```powershell
.\gradlew.bat runLocal `
    --offline `
    --no-daemon `
    --console=plain `
    --stacktrace
```

The client may require a matching local environment, including:

- HTTP asset hosting
- The expected gamepack
- Matching cache data
- API services
- JS5 services
- A compatible game server
- Correct local configuration

A successful compilation does not guarantee that the configured local server environment is running.

For example, a connection failure to `127.0.0.1:80` indicates that the expected local HTTP service is unavailable rather than necessarily indicating a client build failure.

---

## Launcher

A public launcher download is not currently published from this repository.

Development builds should be produced from source until a release workflow and launcher distribution process are established.

Future launcher builds may be published through the repository’s releases section.

---

## Modernization Strategy

The project is being upgraded incrementally rather than through a single large rewrite.

Each modernization step should:

1. Review the exact source file and its role.
2. Preserve public APIs and serialized formats where required.
3. Protect revision-sensitive and injection-sensitive behavior.
4. Resolve legitimate compiler and IDE warnings.
5. Add or improve focused tests.
6. Compile or test the directly affected module.
7. Update the modernization roadmap.
8. Record the change in a focused Git commit.

Current modernization priorities include:

- Resource safety
- Null handling
- Gson compatibility
- HTTP response handling
- WebSocket serialization
- DTO compatibility
- Java compiler modernization
- Kotlin compiler modernization
- Gradle modernization
- Dependency updates
- Improved regression tests
- Preparation for Java 25
- Preparation for Gradle 9
- Preparation for Kotlin 2.4

---

## Revision Strategy

The current protected client baseline is revision 211.

Revision 211 is not intended to be the permanent revision ceiling. However, migration to a newer revision must be treated as a separate compatibility project.

A revision migration may require:

- A legally obtained target gamepack
- Matching cache data
- Updated mappings
- Updated mixins
- Updated injection hooks
- Updated packet definitions
- Updated server protocol support
- Updated JS5 support
- Updated tests
- Full injector validation

The current strategy is:

1. Preserve revision 211 during platform modernization.
2. Stabilize the build, source, and testing infrastructure.
3. Evaluate a newer-revision migration separately.
4. Avoid mixing revision migration with unrelated Java or Gradle upgrades.

---

## Roadmap Tracking

The modernization roadmap is stored at:

```text
docs/ROADMAP.md
```

When completing a roadmap item:

1. Make the focused source change.
2. Run the relevant test or compilation command.
3. Change the roadmap checkbox from `[ ]` to `[x]`.
4. Stage the source file and roadmap together.
5. Review the staged diff.
6. Create a focused commit.

Example:

```powershell
git add -- `
    ".\http-api\src\main\java\net\runelite\http\api\Example.java" `
    ".\docs\NEAR_REALITY_COMPLETE_MODERNIZATION_ROADMAP.md"

git diff --cached --check
git diff --cached

git commit -m "refactor(http-api): modernize example component"
```

---

## Git Workflow

Check the current repository state:

```powershell
git status
```

Review unstaged changes:

```powershell
git diff
```

Review staged changes:

```powershell
git diff --cached
```

View recent commits:

```powershell
git log --oneline --decorate --graph -20
```

Push local commits:

```powershell
git push origin main
```

The protected Phase 4 baseline is tagged as:

```text
baseline-java23-phase4
```

Restore a specific file from that baseline with:

```powershell
git restore `
    --source "baseline-java23-phase4" `
    -- ".\path\to\File.java"
```

---

## Contributing

This project is independently maintained, but useful bug reports, test results, documentation corrections, and focused pull requests are welcome.

Contributions should:

- Remain focused
- Avoid unrelated formatting changes
- Preserve wire formats
- Preserve public APIs unless intentionally changed
- Include tests where practical
- Update the modernization roadmap
- Pass the relevant Gradle tasks
- Avoid modifying generated artifacts directly
- Avoid changing protected compatibility inputs without verification

Before committing:

```powershell
git status
git diff
```

After staging:

```powershell
git diff --cached
git diff --cached --check
```

---

## Community and Development Discussion

The Discord server is available for:

- Development discussion
- Build troubleshooting
- Plugin development
- API questions
- Compatibility testing
- Modernization planning
- Knowledge sharing
- Learning together

**Discord:** https://discord.gg/

The project itself is independently maintained and should not be described as community-maintained.

---

## Attribution

This project contains work derived from or inspired by:

- RuneLite
- OpenOSRS
- Unethicalite
- Devious Client
- Gson
- Other third-party open-source projects and libraries

Individual source files retain their original copyright and license headers.

This project is not affiliated with, endorsed by, sponsored by, or officially maintained by Jagex, RuneLite, OpenOSRS, Unethicalite, Devious Client, or their respective maintainers.

RuneScape and Old School RuneScape are trademarks of Jagex Ltd.

---

## Responsible Use

Users are responsible for ensuring that their use of this software complies with:

- Applicable laws
- Server rules
- Platform terms of service
- Third-party software licenses
- The rules of any game or service they connect to

This repository is provided for development, interoperability, education, testing, plugin development, and private-server client maintenance.

---

## License

Licensing may vary between modules and source files because this repository contains code from multiple upstream open-source projects.

Review:

- Repository license files
- Module-specific license files
- Source-file license headers
- Third-party dependency licenses

Do not remove or alter existing copyright and attribution notices.