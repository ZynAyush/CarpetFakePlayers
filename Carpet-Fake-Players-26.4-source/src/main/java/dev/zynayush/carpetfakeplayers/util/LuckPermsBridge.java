package dev.zynayush.carpetfakeplayers.util;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;
import org.bukkit.plugin.Plugin;

import java.lang.reflect.Method;
import java.util.UUID;

/**
 * Keeps fake-player display data isolated from permission/TAB formatting.
 * Carpet Fake Players never writes a LuckPerms prefix node for a bot.
 */
public final class LuckPermsBridge {
    private static final int MAX_TAB_RETRIES = 40;

    private LuckPermsBridge() {}

    /**
     * Legacy entry point retained for the existing BotManager call sites.
     * The old implementation modified a LuckPerms user and could leak a
     * [BOT] prefix into TAB/nametags. This implementation never changes the
     * bot's LuckPerms data; it only isolates the fake player's display.
     */
    public static void applyBotPrefix(Plugin plugin, UUID uuid, String username, boolean ignoredEnabled, String configuredPrefix) {
        if (plugin == null || uuid == null || username == null) return;

        String botPrefix = formatPrefix(configuredPrefix);
        Player player = Bukkit.getPlayer(uuid);
        if (player != null) applyBotDisplay(player, botPrefix);

        // TAB loads TabPlayer instances asynchronously. Start one retry loop;
        // the loop gives TAB enough time to create its internal player object
        // after the synthetic join without scheduling duplicate work.
        Bukkit.getScheduler().runTask(plugin,
                () -> applyTabIsolation(plugin, uuid, username, botPrefix, 0));
    }

    private static String formatPrefix(String configuredPrefix) {
        if (configuredPrefix == null || configuredPrefix.isEmpty()) return "";
        return ChatColor.translateAlternateColorCodes('&', configuredPrefix);
    }

    private static void applyBotDisplay(Player player, String botPrefix) {
        String display = botPrefix + player.getName();
        try { player.setDisplayName(display); } catch (Throwable ignored) {}
        try { player.setPlayerListName(display); } catch (Throwable ignored) {}
    }

    private static void applyTabIsolation(Plugin plugin, UUID uuid, String username, String botPrefix, int retry) {
        if (plugin == null || !plugin.isEnabled()) return;

        Player player = Bukkit.getPlayer(uuid);
        if (player != null) applyBotDisplay(player, botPrefix);

        final Class<?> tabApiClass;
        try {
            tabApiClass = Class.forName("me.neznamy.tab.api.TabAPI");
        } catch (ClassNotFoundException ignored) {
            return; // TAB is not installed.
        }

        try {
            Object api = tabApiClass.getMethod("getInstance").invoke(null);
            if (api == null) return;

            Object tabPlayer = invokeCompatible(api, "getPlayer", uuid);
            if (tabPlayer == null) {
                if (retry < MAX_TAB_RETRIES) {
                    Bukkit.getScheduler().runTaskLater(plugin,
                            () -> applyTabIsolation(plugin, uuid, username, botPrefix, retry + 1), 1L);
                }
                return;
            }

            // Never assign the bot to TAB's "default" group here. On servers where the
            // default group has a [Member] tagprefix, doing so would make TAB re-apply that
            // prefix to the bot's nametag. Carpet Fake Players instead uses TAB's highest-priority
            // temporary per-player properties below.
            // Carpet Fake Players' configured prefix is authoritative. TAB documents temporary
            // per-player properties as the highest-priority source, so use TAGPREFIX/TABPREFIX
            // rather than changing the bot's permission group. This prevents an external
            // group tag such as [Member] from winning on the nametag.
            setTemporaryTabProperty(tabPlayer, "TAGPREFIX", botPrefix);
            setTemporaryTabProperty(tabPlayer, "TAGSUFFIX", "");
            setTemporaryTabProperty(tabPlayer, "TABPREFIX", botPrefix);

            Object tabListManager = invokeCompatible(api, "getTabListFormatManager");
            if (tabListManager != null) {
                invokeCompatible(tabListManager, "setPrefix", tabPlayer, botPrefix);
                invokeCompatible(tabListManager, "setName", tabPlayer, username);
                invokeCompatible(tabListManager, "setSuffix", tabPlayer, "");
            }

            // Nametag formatting is forced to the Carpet Fake Players prefix. Pause TAB's automatic team
            // handling so TAB cannot replace Carpet Fake Players' own collision/display scoreboard team.
            Object nameTagManager = invokeCompatible(api, "getNameTagManager");
            if (nameTagManager != null) {
                try { invokeCompatible(nameTagManager, "setPrefix", tabPlayer, botPrefix); } catch (Throwable ignored) {}
                try { invokeCompatible(nameTagManager, "setSuffix", tabPlayer, ""); } catch (Throwable ignored) {}
                try { invokeCompatible(nameTagManager, "pauseTeamHandling", tabPlayer); } catch (Throwable ignored) {}
            }

            Object teamManager = invokeCompatible(api, "getTeamManager");
            if (teamManager != null) {
                try { invokeCompatible(teamManager, "pauseTeamHandling", tabPlayer); } catch (Throwable ignored) {}
                try { invokeCompatible(teamManager, "setPrefix", tabPlayer, botPrefix); } catch (Throwable ignored) {}
                try { invokeCompatible(teamManager, "setSuffix", tabPlayer, ""); } catch (Throwable ignored) {}
            }

            // Synthetic fake-player login can trigger an immediate TAB refresh after the player
            // becomes load-ready, so re-apply the authoritative values on the following ticks.
            for (int delay : new int[] {2, 5, 10, 20}) {
                final int d = delay;
                Bukkit.getScheduler().runTaskLater(plugin,
                        () -> reapplyTabFormatting(plugin, uuid, username, botPrefix), d);
            }
        } catch (ReflectiveOperationException | LinkageError | RuntimeException ignored) {
            if (retry < MAX_TAB_RETRIES) {
                Bukkit.getScheduler().runTaskLater(plugin,
                        () -> applyTabIsolation(plugin, uuid, username, botPrefix, retry + 1), 1L);
            }
        }
    }

    private static void reapplyTabFormatting(Plugin plugin, UUID uuid, String username, String botPrefix) {
        if (plugin == null || !plugin.isEnabled()) return;
        try {
            Class<?> tabApiClass = Class.forName("me.neznamy.tab.api.TabAPI");
            Object api = tabApiClass.getMethod("getInstance").invoke(null);
            if (api == null) return;
            Object tabPlayer = invokeCompatible(api, "getPlayer", uuid);
            if (tabPlayer == null) return;

            // Re-assert the highest-priority TAB per-player properties first; TAB may refresh
            // group data during synthetic login.
            setTemporaryTabProperty(tabPlayer, "TAGPREFIX", botPrefix);
            setTemporaryTabProperty(tabPlayer, "TAGSUFFIX", "");
            setTemporaryTabProperty(tabPlayer, "TABPREFIX", botPrefix);

            Object tabListManager = invokeCompatible(api, "getTabListFormatManager");
            if (tabListManager != null) {
                invokeCompatible(tabListManager, "setPrefix", tabPlayer, botPrefix);
                invokeCompatible(tabListManager, "setName", tabPlayer, username);
                invokeCompatible(tabListManager, "setSuffix", tabPlayer, "");
            }

            Object nameTagManager = invokeCompatible(api, "getNameTagManager");
            if (nameTagManager != null) {
                try { invokeCompatible(nameTagManager, "setPrefix", tabPlayer, botPrefix); } catch (Throwable ignored) {}
                try { invokeCompatible(nameTagManager, "setSuffix", tabPlayer, ""); } catch (Throwable ignored) {}
            }

            Object teamManager = invokeCompatible(api, "getTeamManager");
            if (teamManager != null) {
                try { invokeCompatible(teamManager, "pauseTeamHandling", tabPlayer); } catch (Throwable ignored) {}
                try { invokeCompatible(teamManager, "setPrefix", tabPlayer, botPrefix); } catch (Throwable ignored) {}
                try { invokeCompatible(teamManager, "setSuffix", tabPlayer, ""); } catch (Throwable ignored) {}
            }
        } catch (Throwable ignored) {
            // TAB is optional. Bukkit display/list names remain the fallback when TAB is absent.
        }
    }

    /**
     * Uses TAB's version-independent TabPlayer#setValueTemporarily API without a compile-time
     * dependency on TAB. The enum class/package has changed across TAB API generations, so the
     * parameter type is discovered from the method itself.
     */
    private static void setTemporaryTabProperty(Object tabPlayer, String propertyName, String value) {
        if (tabPlayer == null || propertyName == null) return;
        try {
            for (Method method : tabPlayer.getClass().getMethods()) {
                if (!method.getName().equals("setValueTemporarily") || method.getParameterCount() != 2) continue;
                Class<?>[] types = method.getParameterTypes();
                if (!types[1].equals(String.class) || !types[0].isEnum()) continue;
                @SuppressWarnings({"rawtypes", "unchecked"})
                Object property = Enum.valueOf((Class<? extends Enum>) types[0].asSubclass(Enum.class), propertyName);
                method.setAccessible(true);
                method.invoke(tabPlayer, property, value);
                return;
            }
        } catch (Throwable ignored) {
            // Older TAB builds may not expose this API. The manager-based fallback below is used.
        }
    }

    private static Object invokeCompatible(Object target, String methodName, Object... args)
            throws ReflectiveOperationException {
        if (target == null) return null;
        for (Method method : target.getClass().getMethods()) {
            if (!method.getName().equals(methodName)) continue;
            Class<?>[] types = method.getParameterTypes();
            if (types.length != args.length) continue;
            boolean compatible = true;
            for (int i = 0; i < types.length; i++) {
                if (!isCompatible(types[i], args[i])) {
                    compatible = false;
                    break;
                }
            }
            if (!compatible) continue;
            method.setAccessible(true);
            return method.invoke(target, args);
        }
        throw new NoSuchMethodException(methodName);
    }

    private static boolean isCompatible(Class<?> type, Object value) {
        if (value == null) return !type.isPrimitive();
        if (!type.isPrimitive()) return type.isInstance(value);
        if (type == boolean.class) return value instanceof Boolean;
        if (type == byte.class) return value instanceof Byte;
        if (type == short.class) return value instanceof Short;
        if (type == int.class) return value instanceof Integer;
        if (type == long.class) return value instanceof Long;
        if (type == float.class) return value instanceof Float;
        if (type == double.class) return value instanceof Double;
        if (type == char.class) return value instanceof Character;
        return false;
    }
}
