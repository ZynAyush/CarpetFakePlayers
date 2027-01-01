## Carpet Fake Players

<p align="center">
  <strong>A server-side fake-player plugin for Paper and Purpur.</strong><br>
  Spawn and manage bots with configurable ownership, combat actions, persistent inventories, custom skins and player-like physics.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Downloads-Modrinth-1bd96a?logo=modrinth&logoColor=white" alt="Download on Modrinth">
  <img src="https://img.shields.io/badge/Minecraft-26.1.x%20%7C%2026.2%20%7C%2026.3%20%7C%2026.4.1-3C8527" alt="Minecraft 26.1.x, 26.2, 26.3 and 26.4">
  <img src="https://img.shields.io/badge/Platform-Paper%20%7C%20Purpur-blue" alt="Paper and Purpur">
  <img src="https://img.shields.io/badge/License-MIT-yellow.svg" alt="MIT License">
</p>

<p align="center">
  <a href="https://modrinth.com/plugin/carpetfakeplayer"><strong>Download on Modrinth</strong></a> ·
  <a href="https://github.com/ZynAyush/CarpetFakePlayers">GitHub source</a> ·
  <a href="https://github.com/ZynAyush/CarpetFakePlayers/issues">Report an issue</a> ·
  <a href="CHANGELOG.md">Changelog</a>
</p>

---

## Features

- **Fake players** — spawn, inspect, manage and rejoin server-side bots.
- **Player ownership** — let players control their own bots with configurable limits.
- **Persistent data** — preserve bot inventories and data according to the configuration.
- **Combat actions** — run single, continuous or interval-based attacks.
- **Item usage** — make bots use items with configurable action timing.
- **Inventory control** — select hotbar slots, manage offhand items and drop items or inventories.
- **Skins** — set custom bot skins using player names; changed skins persist across bot deaths and rejoins.
- **Movement physics** — configure gravity, collision, natural knockback and explosion knockback.
- **Sneaking** — enable or disable sneaking for individual bots.
- **Rejoining** — bring bots back after they leave.
- **Original bots** — create protected original bots and grant or revoke access.
- **Integrations** — optional LuckPerms support and AuthMe compatibility.
- **Configuration** — customize bot limits, attributes, hunger exhaustion and messages.

## Commands

Run `/bot help` in-game for the complete command list.

```text
/bot spawn [name] [at <x> <y> <z>] [in <world>] [facing <yaw> <pitch>] [persistent]
/bot kill [name|all]
/bot kill_other <name>
/bot rejoin [name]
/bot info [name]
/bot attack [name] [single|continuously|interval <ticks>|stop]
/bot use [name] [single|continuously|interval <ticks>|stop]
/bot mine [name] [single|continuously|interval <ticks>|stop]
/bot hotbar [name] <0-8>
/bot offhand [name] <0-35|clear>
/bot drop [name]
/bot dropstack [name] [item]
/bot dropinv [name]
/bot sneak [name] [on|off]
/bot skin [name] <minecraft-username>
/bot original spawn <name>
/bot original grant <player>
/bot original revoke <player>
/bot reload
```

When you own exactly one normal bot, the `[name]` argument can be omitted on supported bot-control commands. Specify a name when you own multiple bots. `/bot kill all`, `/bot kill_other`, `/bot mine`, and `/bot reload` are administrator-only. Skin lookup accepts a public Minecraft username even when that account is not online on the server.

## Inventory persistence

Bot inventories can be preserved when bots die or are removed, depending on the configuration. Inventory preservation supports bot removal and normal bot deaths.

## Hunger configuration

Attack and item-use exhaustion can be configured independently in `config.yml`:

```yaml
hunger:
  attack: true
  use: true
```

Set either option to `false` to disable exhaustion from that action.

## Permissions

| Permission | Purpose | Default |
|---|---|---|
| `bot.*` | Parent permission | false |
| `bot.player` | Normal controls for owned bots | false |
| `bot.action` | Attack and item-use actions | false |
| `bot.admin` | Administrative controls | op |
| `bot.kill-other` | Remove another player's bot | op |
| `bot.original` | Create protected original bots | op |
| `bot.original.grant` | Grant or revoke original-bot access | op |
| `bot.reload` | Reload plugin configuration | op |
| `bot.rejoin` | Rejoin the player's own saved bot | false |
| `bot.use` | Standard owned-bot controls | false |

The matching version's `plugin.yml` is the source of truth for available permissions and defaults. Ownership checks still apply.

## Compatibility

| Minecraft version | Server software | Java | Source |
|---|---|---:|---|
| 26.1.x | Paper / Purpur | 25 | [26.1 source](Carpet-Fake-Players-26.1-source/) |
| 26.2.x | Paper / Purpur | 25 | [26.2 source](Carpet-Fake-Players-26.2-source/) |
| 26.3.x | Paper / Purpur | 25 | [26.3 source](Carpet-Fake-Players-26.3-source/) |
| 26.4 / 26.4.1 | Paper / Purpur | 25 | [26.4 source](Carpet-Fake-Players-26.4-source/) |

These four target lines are documented in this repository. Use the build matching your exact Minecraft version; version-specific builds are not interchangeable. Check [Modrinth versions](https://modrinth.com/plugin/carpetfakeplayer/versions) for currently published downloads.

## Installation

1. Check your Minecraft version and confirm your server runs Paper or Purpur with Java 25.
2. Download the matching file from [Modrinth](https://modrinth.com/plugin/carpetfakeplayer). The latest 26.4.1 build is [2.1.0 (Beta)](https://modrinth.com/plugin/carpetfakeplayer/version/juxu9NXe).
3. Stop the server and make a backup.
4. Place the plugin JAR in the server's `plugins/` directory.
5. Start the server and configure the generated `config.yml`.
6. Grant players only the permissions they need.

## Build from source

Each Minecraft target has its own Gradle project. Use JDK 25 and build from the matching source directory.

**Windows**
```powershell
.\gradlew.bat clean build
```

**Linux / macOS**
```bash
./gradlew clean build
```

The output JAR is written to that project's `build/libs/` directory. Build and test each target separately.

## Reporting issues

Report bugs through the [GitHub issue tracker](https://github.com/ZynAyush/CarpetFakePlayers/issues). Include:

- Minecraft version and Paper/Purpur build
- Plugin version and Java version
- Steps to reproduce the issue
- Relevant configuration with secrets removed
- Full relevant console errors or stack traces

Do not post server addresses, access tokens or private player data.

## License

MIT License. Copyright © 2026 ZynAyush.

See [LICENSE.txt](LICENSE.txt). Third-party components remain subject to their own licenses and notices.
