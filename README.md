# Carpet Fake Players

**Server-side fake players for Paper and Purpur.**

Carpet Fake Players lets server owners and permitted players spawn, manage and control fake players with persistent inventories, configurable behaviour and player-like actions.

<p align="center">
  <a href="https://modrinth.com/plugin/carpetfakeplayer"><img src="https://img.shields.io/modrinth/dt/carpetfakeplayer?logo=modrinth&label=downloads&color=1bd96a" alt="Modrinth downloads"></a>
  <a href="https://modrinth.com/plugin/carpetfakeplayer"><img src="https://img.shields.io/modrinth/game-versions/carpetfakeplayer?label=Minecraft&color=green" alt="Supported Minecraft versions"></a>
  <a href="https://github.com/ZynAyush/Carpet-Fake-Players/blob/main/LICENSE.txt"><img src="https://img.shields.io/badge/license-All%20Rights%20Reserved-red" alt="All Rights Reserved"></a>
</p>

<p align="center">
  <a href="https://modrinth.com/plugin/carpetfakeplayer"><strong>Download</strong></a> ·
  <a href="https://github.com/ZynAyush/Carpet-Fake-Players/issues/new/choose">Report an issue</a> ·
  <a href="CHANGELOG.md">Changelog</a> ·
  <a href="ROADMAP.md">Roadmap</a>
</p>

## Compatibility

| Minecraft | Server software | Java | Source |
|---|---|---:|---|
| 26.1.x | Paper / Purpur | 25 | `Carpet-Fake-Players-26.1-source/` |
| 26.2.x | Paper / Purpur | 25 | `Carpet-Fake-Players-26.2-source/` |
| 26.3.x | Paper / Purpur | 25 | `Carpet-Fake-Players-26.3-source/` |

**Install the build that matches your exact Minecraft version.** These builds use version-specific server internals and are not interchangeable. Spigot, standalone Bukkit and Folia are not listed as supported.

Check [Modrinth versions](https://modrinth.com/plugin/carpetfakeplayer/versions) for currently published downloads. A source folder in this repository does not necessarily mean that a matching release is available.

## Features

- Spawn, manage and remove fake players.
- Player ownership and permission-based access control.
- Configurable global and per-player bot limits.
- Persistent bot inventories and configurable rejoin behaviour.
- Hotbar, offhand, equipment and sneaking controls.
- Single, continuous and interval-based attack actions.
- Single, continuous and interval-based item-use actions.
- Player-name-based skin support.
- Configurable gravity, collision, knockback and item pickup.
- Protected original bots with grant and revoke controls.
- Optional LuckPerms and AuthMe integrations.

## Installation

1. Make sure your server is running a supported Paper or Purpur version with **Java 25**.
2. Open the [Modrinth project](https://modrinth.com/plugin/carpetfakeplayer) and download the file for your exact Minecraft version.
3. Stop your server and make a backup.
4. Put the downloaded JAR in the server's `plugins/` folder.
5. Start the server and review `plugins/Carpet Fake Players/config.yml`.
6. Assign only the permissions players need.

Do not install a build made for a different Minecraft version. If the plugin fails to start, open a [GitHub issue](https://github.com/ZynAyush/Carpet-Fake-Players/issues) and include the relevant console output.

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

Single-action mode is the default for attack and item use. Repeating actions run on the server tick loop. If a player owns exactly one active bot, supported bot-control commands can target it without a name; specify the name when they own multiple bots.

### Original bots

```text
/bot original spawn <name>
/bot original grant <player>
/bot original revoke <player>
```

Command availability can differ between Minecraft targets. Check the README and `plugin.yml` inside the matching source folder before relying on a command or permission.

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

Permission inheritance and available nodes are defined in the matching version's `plugin.yml`. Ownership checks still apply: having a general command permission does not automatically grant control over another player's bot.

## Build from source

Each supported Minecraft target has its own Gradle project. Use **JDK 25** and run the build from the matching version directory.

**Windows**

```powershell
cd Carpet-Fake-Players-26.3-source
.\gradlew.bat clean build
```

**Linux / macOS**

```bash
cd Carpet-Fake-Players-26.3-source
./gradlew clean build
```

Replace `26.3` with the target version you want to build. The output JAR is placed in that source project's `build/libs/` directory. Build and test each target separately on its matching Paper or Purpur server.

## Repository layout

```text
.github/
Carpet-Fake-Players-26.1-source/
Carpet-Fake-Players-26.2-source/
Carpet-Fake-Players-26.3-source/
.gitignore
CHANGELOG.md
LICENSE.txt
README.md
ROADMAP.md
```

Each version directory contains the Gradle build files and source for that Minecraft target.

## Release checks

Published files are listed on [Modrinth](https://modrinth.com/plugin/carpetfakeplayer/versions). The repository's release workflow can generate SHA-256 checksums for GitHub Release assets and submit JARs to VirusTotal when `VIRUSTOTAL_API_KEY` is configured.

A checksum verifies file integrity against a digest; it does not establish that a file is safe. Automated VirusTotal results are signals, not a guarantee. Do not treat a scan as completed unless the workflow has actually run and published its result.

## Support

For bug reports and feature requests, use the [GitHub issue tracker](https://github.com/ZynAyush/Carpet-Fake-Players/issues/new/choose).

Include:
- Minecraft version and Paper/Purpur build.
- Carpet Fake Players version and Java version.
- Steps to reproduce and expected versus actual behaviour.
- Relevant configuration, with secrets removed.
- Full relevant console error or stack trace.
- Other plugins that may affect the behaviour.

Do not include server addresses, access tokens, personal information or private player data.

## License

**All Rights Reserved (ARR).** Copyright © 2026 ZynAyush.

No permission is granted to copy, modify, redistribute, sublicense or sell this project without prior written permission, except where a separate written agreement or applicable law permits it. See [LICENSE.txt](LICENSE.txt).

Third-party components remain subject to their own licenses and notices.
