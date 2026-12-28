# Carpet Fake Players

Create and control server-side fake players on Paper and Purpur servers.

Carpet Fake Players provides fake players that can interact with the world, attack, use items, sneak, collide, pick up items, and retain saved bot state. It supports player skins, inventory persistence, saved rejoin snapshots, server-side physics and knockback, configurable bot limits, and permission-controlled ownership.

## Features

- Owner-controlled fake players
- Inventory persistence and rejoining from saved state
- Attack and item-use actions: single, interval, and continuous modes
- Hotbar control, item dropping, sneaking, and player skins
- Server-side gravity, collision, and knockback
- Configurable behavior, limits, and messages
- AuthMe compatibility
- Original/admin bots and permissions
- Offhand controls and administrator-only mining

## Commands

```text
/bot spawn [name]
/bot kill [name|all]
/bot kill_other <name>
/bot rejoin [name]
/bot info <name>
/bot attack <name> [single|continuously|interval <ticks>|stop]
/bot use <name> [single|continuously|interval <ticks>|stop]
/bot hotbar <name> <0-8>
/bot drop <name>
/bot dropstack <name>
/bot dropinv <name>
/bot sneak <name> <on|off>
/bot skin <name> <player>
/bot original spawn <name>
/bot original grant <player>
/bot original revoke <player>
/bot reload
```

Additional commands:

```text
/bot offhand <name> <0-35|clear>
/bot mine <name> [single|continuously|interval <ticks>|stop]
```

## Supported versions

- Minecraft 26.4
- Paper and Purpur
- Java 25

This source/JAR targets Minecraft 26.4.

## Installation

1. Stop the server.
2. Put the JAR matching your Minecraft version in the server's `plugins` folder.
3. Start the server and configure `plugins/CarpetFakePlayers/config.yml`.

## Permissions

The plugin uses the `bot.*` permission namespace. See the version-specific README and `plugin.yml` for exact permission nodes and defaults.

## Source

https://github.com/ZynAyush/minecraft-playerbots
