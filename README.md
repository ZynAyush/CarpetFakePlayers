# Carpet Fake Players

<p align="center">
  <strong>Server-side fake players for Paper and Purpur.</strong><br>
  Spawn, manage and control player-like bots with configurable ownership, inventories and actions.
</p>

<p align="center">
  <a href="https://modrinth.com/plugin/carpetfakeplayers"><img src="https://img.shields.io/modrinth/dt/carpetfakeplayers?logo=modrinth&label=downloads&color=1bd96a" alt="Modrinth downloads"></a>
  <a href="https://modrinth.com/plugin/carpetfakeplayers"><img src="https://img.shields.io/modrinth/version/carpetfakeplayers?logo=modrinth&label=latest%20version" alt="Latest Modrinth version"></a>
  <img src="https://img.shields.io/badge/platform-Paper%20%7C%20Purpur-blue" alt="Paper and Purpur">
  <img src="https://img.shields.io/badge/Java-25-orange" alt="Java 25">
  <img src="https://img.shields.io/badge/license-ARR-red" alt="ARR license">
</p>

<p align="center">
  <a href="https://modrinth.com/plugin/carpetfakeplayers"><strong>Download on Modrinth</strong></a> ·
  <a href="https://github.com/ZynAyush/CarpetFakePlayers/releases">GitHub releases</a> ·
  <a href="https://zynayush.github.io/carpetfakeplayer/">Documentation</a> ·
  <a href="CHANGELOG.md">Changelog</a> ·
  <a href="https://github.com/ZynAyush/CarpetFakePlayers/issues">Issues</a>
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

## Latest release

**Modrinth Builds — December 21, 2026.** The [GitHub release](https://github.com/ZynAyush/CarpetFakePlayers/releases/tag/modrinth-builds-2026-12-21) bundles the published JAR builds for Minecraft 26.1.x through 26.4.x. Download the ZIP and choose the JAR matching your server version.

| Minecraft | Modrinth version |
|---|---:|
| 26.4.x | 1.0 |
| 26.3 | 2.0.1 |
| 26.2 | 2.0 |
| 26.1.x | 2.0 |

These are existing published Modrinth binaries bundled for convenience; the archive does not claim they were rebuilt from the current repository source.

## Installation

1. Download the build matching your Minecraft server version from [Modrinth](https://modrinth.com/plugin/carpetfakeplayers).
2. Stop the server and make a backup.
3. Place the downloaded JAR in the server's `plugins/` directory.
4. Start the server and review `plugins/Carpet Fake Players/config.yml`.
5. Grant players only the permissions they need.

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

Each Minecraft target has its own Gradle project. Use JDK 25 and build from the matching directory.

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

## Support

Use the [GitHub issue tracker](https://github.com/ZynAyush/CarpetFakePlayers/issues) for bug reports and feature requests. Include your Minecraft version, server software, plugin version, Java version, steps to reproduce and relevant logs. Remove secrets and private player data before posting.

## License

**ARR — All Rights Reserved.** See [LICENSE.txt](LICENSE.txt).
