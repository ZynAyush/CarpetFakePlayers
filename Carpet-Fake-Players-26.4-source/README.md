# Carpet Fake Players 1.1.0 — Minecraft 26.4

Server-side fake players for Paper and Purpur 26.4.

Carpet Fake Players creates visible fake players that can interact with the world, hold items, attack, use items, sneak, collide, keep inventory/data, and rejoin at their last saved location.

## Supported Version

- Minecraft: 26.4.x
- Server: Paper / Purpur
- Java: 25

Use the build that matches the server version.

## Commands

### Bot management

```text
/bot help
/bot spawn [name]
/bot kill [name]
/bot kill all
/bot kill_other <name>
/bot rejoin [name]
/bot info [name]
/bot hotbar [name] <0-8>
/bot offhand [name] <0-35|clear>
/bot drop [name]
/bot dropstack [name]
/bot dropinv [name]
/bot sneak [name] [on|off]
/bot skin [name] <minecraft-username>
/bot reload
```

When a player owns exactly one normal bot, `[name]` can be omitted on supported bot-control commands and that bot is targeted automatically.

When the player owns two or more bots, the bot name is required to avoid ambiguity.

`/bot sneak [name]` is a toggle when no state is supplied.

### Attack

```text
/bot attack [name]
/bot attack [name] single
/bot attack [name] continuously
/bot attack [name] interval <ticks>
/bot attack [name] stop
```

### Item use

```text
/bot use [name]
/bot use [name] single
/bot use [name] continuously
/bot use [name] interval <ticks>
/bot use [name] stop
```

### Mining

Mining is an administrator-only action:

```text
/bot mine [name]
/bot mine [name] single
/bot mine [name] continuously
/bot mine [name] interval <ticks>
/bot mine [name] stop
```

Normal bot ownership rules still apply to ordinary bot control. Admin-only commands can target other players' bots.

### Original bots

```text
/bot original spawn <name>
/bot original grant <player>
/bot original revoke <player>
```

## Bot ownership and security

Normal bots are owned by the player who spawned them.

A bot can be controlled only by:

- its owner;
- a server operator (OP); or
- an administrator with `bot.admin`.

Normal permissions such as `bot.player`, `bot.action`, or `bot.use` do not override ownership.
Knowing another player's bot name is not enough to control it.

`/bot kill_other <name>` and `/bot kill all` are operator/admin-only.

## Implicit bot targeting

With exactly one owned bot:

```text
/bot attack
/bot use
/bot hotbar 4
/bot offhand clear
/bot drop
/bot dropinv
/bot sneak
/bot skin Technoblade
/bot rejoin
```

With multiple owned bots, specify the bot name:

```text
/bot attack BOT_A
/bot use BOT_B
/bot hotbar BOT_A 4
```

## Skin lookup

`/bot skin <name> <minecraft-username>` accepts a public Minecraft username; the account does not need to be online on the server. The server contacts Mojang profile services to retrieve the skin texture, so outbound HTTPS access is required.

## Rejoin

`/bot rejoin` recreates a saved bot using the same fake-player spawn path as `/bot spawn`, then restores the last saved state.

The saved state includes:

- world;
- X, Y and Z;
- yaw and pitch;
- inventory;
- held slot;
- persistent bot data.

The saved location is re-applied after the synthetic login so join-handling plugins cannot move the bot away from its last location.

## Inventory

Bot inventory can be preserved on configured bot removal and normal bot death. Saved inventory is restored on a later spawn/rejoin when the stored bot data is available.

## Offhand

Bots support a normal main hand and offhand.

```text
/bot offhand <slot>
/bot offhand clear
```

`<slot>` is `0-35`.

## Sneaking

Sneak is a toggle:

```text
/bot sneak
```

Run it again to toggle sneaking off. `on` and `off` can also be supplied explicitly.

## Physics

Bots use server-side entity physics, including gravity, falling, collision, knockback and explosion knockback. Carpet Fake Players avoids continuously forcing position or velocity so normal server physics can operate.

## Prefix, TAB and nametag

Carpet Fake Players has its own bot prefix in `config.yml`:

```yml
luckperms:
  hide-prefix: true
  prefix: "&7&l[&6&lBOT&7&l] "
```

This Carpet Fake Players prefix is authoritative for the bot's visible name in TAB and above its head.

External LuckPerms rank prefixes and TAB group prefixes are not used for the bot. The bot keeps the Carpet Fake Players-configured prefix, including its formatting such as `&l` for bold text.

Carpet Fake Players does not modify the owner's LuckPerms rank.

TAB is optional. When TAB is installed, Carpet Fake Players uses TAB's API to apply the bot prefix to tablist and nametag formatting after TAB loads the fake player.

## LuckPerms

Broad permission groups:

```text
bot.*
bot.player
bot.action
```

Individual permissions include:

```text
bot.admin
bot.kill-other
bot.original
bot.original.grant
bot.reload
bot.rejoin
bot.use
```

Example:

```text
/lp group default permission set bot.* false
/lp group default permission set bot.* true
```

Permission grants do not bypass bot ownership checks.

## AuthMe

Carpet Fake Players includes AuthMe compatibility for fake players and uses its fake-player metadata/connection handling where available.

## Configuration

Configuration is stored in:

```text
plugins/CarpetFakePlayers/config.yml
```

Configuration areas include bot limits, owner timeout, physics, attributes, knockback, hunger/exhaustion, inventory preservation, collision, AuthMe, LuckPerms prefix, rejoin behavior and messages.

## Installation

1. Download the JAR matching the Minecraft version.
2. Stop the server.
3. Put the JAR into `plugins`.
4. Start the server.
5. Edit `plugins/CarpetFakePlayers/config.yml` as needed.

## Building

Requires JDK 25 and network access for Gradle/Paperweight dependency downloads.

On Windows PowerShell, run from the project directory:

```powershell
.\gradlew.bat clean build
```

The plugin JAR is written to `build/libs/`.

From the version directory:

```bat
.\gradlew.bat clean build
```

The compiled JAR is placed in:

```text
build/libs/Carpet-Fake-Players-26.4-1.1.0.jar
```

## Compatibility notes

The fake player uses an in-memory Netty `EmbeddedChannel` and exposes named `encoder` and `decoder` pipeline handlers so packet/protocol plugins that expect a normal player pipeline can inject safely.

The fake channel does not open a real socket. Its close/disconnect handling is isolated so synthetic fake-player cleanup does not intentionally create repeated `StacklessClosedChannelException` spam.

The NMS implementation is kept under `dev.zynayush.carpetfakeplayers.nms` and is version-specific to this Minecraft target.

## Reporting issues

Include:

```text
Minecraft version:
Server software and version:
Java version:
Carpet Fake Players version:
Relevant plugins:
Full console error:
Steps to reproduce:
```

Include the complete stack trace whenever possible.

## License

Carpet Fake Players is released under the MIT License.
## Skin commands (26.4)

`/bot skin <bot-name> <minecraft-username>` looks up a public Minecraft account skin through Mojang's profile services. The account does not need to be online on the server. The server needs outbound HTTPS access to Mojang's API and session server. Invalid/nonexistent usernames and lookup failures are reported to the command sender.

Command feedback no longer adds a `[Bot]` prefix to every line. The separately configured fake-player join/leave messages retain their `[BOT]` prefix.
