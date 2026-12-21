# Carpet Fake Players

<p align="center">
  <strong>Server-side fake players for Paper and Purpur.</strong><br>
  Spawn, manage and control player-like bots with configurable ownership, inventories and actions.
</p>

<p align="center">
  <a href="https://modrinth.com/plugin/carpetlikefakeplayers"><img src="https://img.shields.io/modrinth/dt/carpetlikefakeplayers?logo=modrinth&label=downloads&color=1bd96a" alt="Modrinth downloads"></a>
  <a href="https://img.shields.io/modrinth/game-versions/carpetlikefakeplayers"><img src="https://img.shields.io/modrinth/game-versions/carpetlikefakeplayers?label=Minecraft&color=green" alt="Minecraft versions"></a>
  <a href="https://img.shields.io/badge/platform-Paper%20%7C%20Purpur-blue" alt="Platforms"></a>
  <a href="https://github.com/ZynAyush/CarpetFakePlayers/blob/main/LICENSE.txt"><img src="https://img.shields.io/badge/license-ARR-red" alt="All Rights Reserved"></a>
</p>

<p align="center">
  <a href="https://modrinth.com/plugin/carpetlikefakeplayers"><strong>Download on Modrinth</strong></a> ·
  <a href="https://github.com/ZynAyush/CarpetFakePlayers/releases">GitHub releases</a> ·
  <a href="https://github.com/ZynAyush/CarpetFakePlayers/issues">Issues</a> ·
  <a href="CHANGELOG.md">Changelog</a>
</p>

---

## Overview

Carpet Fake Players is a Paper/Purpur plugin for creating and controlling server-side fake players. It is designed for server owners who need player-like entities for testing, server workflows and gameplay systems.

## Features

- **Bot management** — spawn, inspect, remove and rejoin fake players.
- **Ownership and permissions** — players manage their own bots, with configurable limits and administrative controls.
- **Persistent inventories** — preserve bot inventory data according to the plugin configuration.
- **Combat actions** — trigger single, continuous or interval-based attacks.
- **Item usage** — trigger single, continuous or interval-based item-use actions.
- **Inventory controls** — select hotbar slots, manage offhand items and drop items or inventories.
- **Skins and behaviour** — apply player-name-based skins, toggle sneaking and configure physics.
- **Original bots** — create protected bots and grant or revoke access.
- **Integrations** — optional LuckPerms and AuthMe compatibility.

## Compatibility

| Minecraft version | Server software | Java | Source |
|---|---|---:|---|
| 26.1.x | Paper / Purpur | 25 | [26.1 source](Carpet-Fake-Players-26.1-source/) |
| 26.2.x | Paper / Purpur | 25 | [26.2 source](Carpet-Fake-Players-26.2-source/) |
| 26.3.x | Paper / Purpur | 25 | [26.3 source](Carpet-Fake-Players-26.3-source/) |

Compatibility is version-specific. Install the build matching your exact Minecraft server version; do not assume that builds are interchangeable. Spigot, standalone Bukkit and Folia are not listed as supported platforms.

For the latest published files and their exact metadata, use the [Modrinth versions page](https://modrinth.com/plugin/carpetlikefakeplayers/versions).

## Installation

1. Check that your server uses a supported Paper or Purpur version and Java 25.
2. Download the file matching your exact Minecraft version from [Modrinth](https://modrinth.com/plugin/carpetlikefakeplayers).
3. Stop the server and make a backup.
4. Place the downloaded JAR in the server's `plugins/` directory.
5. Start the server and review `plugins/Carpet Fake Players/config.yml`.
6. Grant players only the permissions they need.

If the plugin does not load, check the console for errors and report the relevant output in the [issue tracker](https://github.com/ZynAyush/CarpetFakePlayers/issues).

## Commands

The command root is `/bot`.

### Bot management

```text
/bot spawn [name]
/bot kill [name|all]
/bot rejoin [name]
/bot info <name>
/bot hotbar <name> <0-8>
/bot offhand <name> <0-35>
/bot offhand <name> clear
/bot drop <name>
/bot dropstack <name>
/bot dropinv <name>
/bot sneak <name> on|off
/bot skin <name> <player>
/bot reload
```

### Attack

```text
/bot attack <name>
/bot attack <name> single
/bot attack <name> continuously
/bot attack <name> interval <ticks>
/bot attack <name> stop
```

### Item use

```text
/bot use <name>
/bot use <name> single
/bot use <name> continuously
/bot use <name> interval <ticks>
/bot use <name> stop
```

Single-action mode is the default for attack and item use. Repeating actions run on the server tick loop. If a player owns exactly one active bot, supported control commands may target it without a name; specify the name when they own multiple bots.

### Original bots

```text
/bot original spawn <name>
/bot original grant <player>
/bot original revoke <player>
```

Command availability may differ between Minecraft targets. Check the matching source directory's `plugin.yml` before relying on a command or permission.

## Permissions

| Permission | Purpose | Default |
|---|---|---|
| `bot.*` | Parent permission for plugin permissions | false |
| `bot.admin` | Administrative controls | op |
| `bot.player` | Normal controls for owned bots | false |
| `bot.action` | Attack and item-use actions | false |
| `bot.use` | Standard owned-bot controls | false |
| `bot.rejoin` | Rejoin the player's own saved bot | false |
| `bot.kill-other` | Remove another player's bot | op |
| `bot.original` | Create protected original bots | op |
| `bot.original.grant` | Grant or revoke original-bot access | op |
| `bot.reload` | Reload plugin configuration | op |
| `bot.mine` | Administrator-only mining action | op |

The matching version's `plugin.yml` is the source of truth for available permissions and defaults. Ownership checks still apply.

## Build from source

Each Minecraft target has its own Gradle project. Use JDK 25 and run the build from the matching directory.

**Windows (example: 26.3)**

```powershell
cd Carpet-Fake-Players-26.3-source
.\gradlew.bat clean build
```

**Linux / macOS**

```bash
cd Carpet-Fake-Players-26.3-source
./gradlew clean build
```

Replace `26.3` with the target you intend to build. The output JAR is written to that project's `build/libs/` directory. Build and test each target separately on its matching server version.

## Repository layout

```text
.github/
Carpet-Fake-Players-26.1-source/
Carpet-Fake-Players-26.2-source/
Carpet-Fake-Players-26.3-source/
CHANGELOG.md
LICENSE.txt
README.md
ROADMAP.md
```

## Release integrity

The repository's release workflow can generate SHA-256 checksums for GitHub release assets and submit JARs to VirusTotal when `VIRUSTOTAL_API_KEY` is configured. A checksum verifies file integrity against a digest; it does not prove that a file is safe. Automated scan results are signals, not guarantees.

## Support

Use the [GitHub issue tracker](https://github.com/ZynAyush/CarpetFakePlayers/issues) for bug reports and feature requests. Include:

- Minecraft version and Paper/Purpur build.
- Plugin version and Java version.
- Steps to reproduce and expected versus actual behaviour.
- Relevant configuration with secrets removed.
- Relevant console errors or stack traces.

Do not post server addresses, access tokens, private player data or other sensitive information.

## License

**All Rights Reserved (ARR).** Copyright © 2026 ZynAyush.

No permission is granted to copy, modify, distribute, sublicense or sell this project without prior written permission, except where a separate written agreement or applicable law permits it. See [LICENSE.txt](LICENSE.txt). Third-party components remain subject to their own licenses and notices.
