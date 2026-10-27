/*
 * This file is part of ToolStats.
 *
 * ToolStats is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * ToolStats is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with ToolStats.  If not, see <https://www.gnu.org/licenses/>.
 */

package lol.hyper.toolstats.tools;

import lol.hyper.hyperlib.datatypes.UUIDDataType;
import lol.hyper.toolstats.ToolStats;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.util.*;
import java.util.function.Function;

public class ItemLore {

    private final ToolStats toolStats;

    public ItemLore(ToolStats toolStats) {
        this.toolStats = toolStats;
    }

    /**
     * Updates existing lore on an item.
     *
     * @param itemMeta The item's meta.
     * @param oldLine  The old line to replace.
     * @param newLine  The new line to replace oldLine.
     * @return The item's new lore.
     */
    public List<Component> updateItemLore(ItemMeta itemMeta, Component oldLine, Component newLine) {
        List<Component> itemLore;
        if (itemMeta.hasLore()) {
            itemLore = itemMeta.lore();
            // keep track of line index
            // this doesn't mess the lore of existing items
            for (int x = 0; x < itemLore.size(); x++) {
                String line = PlainTextComponentSerializer.plainText().serialize(itemLore.get(x));
                // find the old line to update, keeping index
                // this means we update this line only!
                if (line.equals(PlainTextComponentSerializer.plainText().serialize(oldLine))) {
                    itemLore.set(x, newLine);
                    return itemLore;
                }
            }
            // if the item has lore, but we didn't find the line
            itemLore.add(newLine);
        } else {
            // if the item has no lore, create a new list and add the line
            itemLore = new ArrayList<>();
            itemLore.add(newLine);
        }
        return itemLore;
    }

    /**
     * Remove a given lore from an item.
     *
     * @param inputLore The item's lore.
     * @param toRemove  The line to remove.
     * @return The lore with the line removed.
     */
    public List<Component> removeLore(List<Component> inputLore, Component toRemove) {
        if (inputLore == null) {
            return Collections.emptyList();
        }
        List<Component> newLore = new ArrayList<>(inputLore);
        newLore.removeIf(line -> PlainTextComponentSerializer.plainText().serialize(line).equals(PlainTextComponentSerializer.plainText().serialize(toRemove)));
        return newLore;
    }

    /**
     * Add x to the crops mined stat.
     *
     * @param playerTool The tool to update.
     */
    public ItemMeta updateCropsMined(ItemStack playerTool, int add) {
        ItemStack clone = playerTool.clone();
        ItemMeta meta = clone.getItemMeta();
        if (meta == null) {
            toolStats.logger.warn("{} does NOT have any meta! Unable to update stats.", clone);
            return null;
        }

        // if it's disabled, don't update the stats
        // check to see if the item has the stats, remove them if it does
        if (!toolStats.config.getBoolean("enabled.crops-harvested")) {
            return removeStat(
                    meta,
                    toolStats.toolStatsKeys.getCropsHarvested(),
                    PersistentDataType.INTEGER,
                    "crops-mined",
                    "crops-harvested",
                    "{crops}",
                    toolStats.numberFormat::formatInt);
        }

        // check for tokens and migrate if needed
        if (!validateTokens(meta, toolStats.toolStatsKeys.getCropsHarvested(), "crops-mined")) {
            return null;
        }

        // Update the statistic and its lore.
        return updateStat(
                meta,
                toolStats.toolStatsKeys.getCropsHarvested(),
                add,
                "crops-harvested",
                "{crops}"
        );
    }

    /**
     * Add x to the blocks mined stat.
     *
     * @param playerTool The tool to update.
     */
    public ItemMeta updateBlocksMined(ItemStack playerTool, int add) {
        ItemStack clone = playerTool.clone();
        ItemMeta meta = clone.getItemMeta();
        if (meta == null) {
            toolStats.logger.warn("{} does NOT have any meta! Unable to update stats.", clone);
            return null;
        }

        // if it's disabled, don't update the stats
        // check to see if the item has the stats, remove them if it does
        if (!toolStats.configTools.checkConfig(clone.getType(), "blocks-mined")) {
            toolStats.logger.info("disabled");
            return removeStat(
                    meta,
                    toolStats.toolStatsKeys.getBlocksMined(),
                    PersistentDataType.INTEGER,
                    "blocks-mined",
                    "blocks-mined",
                    "{blocks}",
                    toolStats.numberFormat::formatInt);
        }

        // check for tokens and migrate if needed
        if (!validateTokens(meta, toolStats.toolStatsKeys.getBlocksMined(), "blocks-mined")) {
            toolStats.logger.info("not valid token");
            return null;
        }

        toolStats.logger.info("updating");

        // Update the statistic and its lore.
        return updateStat(
                meta,
                toolStats.toolStatsKeys.getBlocksMined(),
                add,
                "blocks-mined",
                "{blocks}"
        );
    }

    /**
     * Add +1 to the player kills stat.
     *
     * @param playerWeapon The tool to update.
     */
    public ItemMeta updatePlayerKills(ItemStack playerWeapon, int add) {
        ItemStack clone = playerWeapon.clone();
        ItemMeta meta = clone.getItemMeta();
        if (meta == null) {
            toolStats.logger.warn("{} does NOT have any meta! Unable to update stats.", clone);
            return null;
        }

        // if it's disabled, don't update the stats
        // check to see if the item has the stats, remove them if it does
        if (!toolStats.configTools.checkConfig(clone.getType(), "player-kills")) {
            return removeStat(
                    meta,
                    toolStats.toolStatsKeys.getPlayerKills(),
                    PersistentDataType.INTEGER,
                    "player-kills",
                    "kills.player",
                    "{kills}",
                    toolStats.numberFormat::formatInt);
        }

        // check for tokens and migrate if needed
        if (!validateTokens(meta, toolStats.toolStatsKeys.getPlayerKills(), "player-kills")) {
            return null;
        }

        // Update the statistic and its lore.
        return updateStat(
                meta,
                toolStats.toolStatsKeys.getPlayerKills(),
                add,
                "kills.player",
                "{kills}"
        );
    }

    /**
     * Add x to the mob kills stat.
     *
     * @param playerWeapon The tool to update.
     */
    public ItemMeta updateMobKills(ItemStack playerWeapon, int add) {
        ItemStack clone = playerWeapon.clone();
        ItemMeta meta = clone.getItemMeta();
        if (meta == null) {
            toolStats.logger.warn("{} does NOT have any meta! Unable to update stats.", clone);
            return null;
        }

        // if it's disabled, don't update the stats
        // check to see if the item has the stats, remove them if it does
        if (!toolStats.configTools.checkConfig(clone.getType(), "mob-kills")) {
            return removeStat(
                    meta,
                    toolStats.toolStatsKeys.getMobKills(),
                    PersistentDataType.INTEGER,
                    "mob-kills",
                    "kills.mob",
                    "{kills}",
                    toolStats.numberFormat::formatInt);
        }

        // check for tokens and migrate if needed
        if (!validateTokens(meta, toolStats.toolStatsKeys.getMobKills(), "mob-kills")) {
            return null;
        }

        // Update the statistic and its lore.
        return updateStat(
                meta,
                toolStats.toolStatsKeys.getMobKills(),
                add,
                "kills.mob",
                "{kills}"
        );
    }

    /**
     * Add damage to an armor piece.
     *
     * @param armorPiece The armor to update.
     * @param damage     The amount of damage to apply.
     * @param bypass     Bypass the negative damage check.
     */
    public ItemMeta updateArmorDamage(ItemStack armorPiece, double damage, boolean bypass) {
        // ignore if the damage is zero or negative
        if (damage < 0) {
            if (!bypass) {
                return null;
            }
        }
        ItemStack clone = armorPiece.clone();
        ItemMeta meta = clone.getItemMeta();
        if (meta == null) {
            toolStats.logger.warn("{} does NOT have any meta! Unable to update stats.", clone);
            return null;
        }

        // if it's disabled, don't update the stats
        // check to see if the item has the stats, remove them if it does
        if (!toolStats.config.getBoolean("enabled.armor-damage")) {
            return removeStat(
                    meta,
                    toolStats.toolStatsKeys.getArmorDamage(),
                    PersistentDataType.DOUBLE,
                    "damage-taken",
                    "damage-taken",
                    "{damage}",
                    toolStats.numberFormat::formatDouble);
        }

        // check for tokens and migrate if needed
        if (!validateTokens(meta, toolStats.toolStatsKeys.getArmorDamage(), "damage-taken")) {
            return null;
        }

        return updateDoubleStat(
                meta,
                toolStats.toolStatsKeys.getArmorDamage(),
                damage,
                "damage-taken",
                "{damage}"
        );
    }

    /**
     * Add damage to a weapon.
     *
     * @param weapon The weapon to update.
     * @param damage The amount of damage to apply.
     * @param bypass Bypass the negative damage check.
     */
    public ItemMeta updateWeaponDamage(ItemStack weapon, double damage, boolean bypass) {
        // ignore if the damage is zero or negative
        if (damage < 0) {
            if (!bypass) {
                return null;
            }
        }
        ItemStack clone = weapon.clone();
        ItemMeta meta = clone.getItemMeta();
        if (meta == null) {
            toolStats.logger.warn("{} does NOT have any meta! Unable to update stats.", clone);
            return null;
        }

        // if it's disabled, don't update the stats
        // check to see if the item has the stats, remove them if it does
        if (!toolStats.configTools.checkConfig(clone.getType(), "damage-done")) {
            return removeStat(
                    meta,
                    toolStats.toolStatsKeys.getDamageDone(),
                    PersistentDataType.DOUBLE,
                    "damage-done",
                    "damage-done",
                    "{damage}",
                    toolStats.numberFormat::formatDouble);
        }

        // check for tokens and migrate if needed
        if (!validateTokens(meta, toolStats.toolStatsKeys.getDamageDone(), "damage-done")) {
            return null;
        }

        return updateDoubleStat(
                meta,
                toolStats.toolStatsKeys.getDamageDone(),
                damage,
                "damage-done",
                "{damage}"
        );
    }

    /**
     * Add flight time to an elytra.
     *
     * @param elytra The player's elytra.
     */
    public ItemMeta updateFlightTime(ItemStack elytra, long duration) {
        ItemStack clone = elytra.clone();
        ItemMeta meta = clone.getItemMeta();

        if (meta == null) {
            toolStats.logger.warn("{} does NOT have any meta! Unable to update stats.", clone);
            return null;
        }

        PersistentDataContainer container = meta.getPersistentDataContainer();
        NamespacedKey statKey = toolStats.toolStatsKeys.getFlightTime();

        // If disabled, remove the statistic and its associated lore.
        if (!toolStats.config.getBoolean("enabled.flight-time")) {
            Long flightTime = container.get(statKey, PersistentDataType.LONG);

            if (flightTime == null) {
                return null;
            }

            // Remove the old flight-time lore format, if present.
            if (meta.hasLore() && toolStats.config.getString("messages.flight-time-old") != null) {
                Component oldFormat = toolStats.configTools.formatLore(
                        "flight-time-old",
                        "{time}",
                        toolStats.numberFormat.formatDouble(flightTime / 1000.0)
                );

                if (oldFormat != null) {
                    meta.lore(removeLore(meta.lore(), oldFormat));
                }
            }

            // Remove the current flight-time lore.
            if (meta.hasLore()) {
                Component currentFormat = toolStats.configTools.formatLoreMultiplePlaceholders(
                        "flight-time",
                        toolStats.numberFormat.formatTime(flightTime)
                );

                if (currentFormat != null) {
                    meta.lore(removeLore(meta.lore(), currentFormat));
                }
            }

            // Remove the statistic and its token.
            container.remove(statKey);

            NamespacedKey tokenKey = toolStats.toolStatsKeys.getTokenApplied();
            String appliedTokens = container.get(tokenKey, PersistentDataType.STRING);

            if (appliedTokens != null) {
                List<String> newTokens = toolStats.itemChecker.removeToken(appliedTokens, "flight-time");

                if (newTokens.isEmpty()) {
                    container.remove(tokenKey);
                } else {
                    container.set(tokenKey, PersistentDataType.STRING, String.join(",", newTokens));
                }
            }

            return meta;
        }

        // Check tokens and migrate if necessary.
        if (!validateTokens(meta, statKey, "flight-time")) {
            return null;
        }

        // Read the current flight time.
        Long currentValue = container.get(statKey, PersistentDataType.LONG);

        if (currentValue == null) {
            currentValue = 0L;
        }

        long newValue = currentValue + duration;

        // Remove legacy lore before updating.
        if (meta.hasLore() && toolStats.config.getString("messages.flight-time-old") != null) {
            Component oldFormat = toolStats.configTools.formatLore(
                    "flight-time-old",
                    "{time}",
                    toolStats.numberFormat.formatDouble(currentValue / 1000.0)
            );

            if (oldFormat != null) {
                meta.lore(removeLore(meta.lore(), oldFormat));
            }
        }

        // Format the old and new lore.
        Component oldLine = toolStats.configTools.formatLoreMultiplePlaceholders(
                "flight-time",
                toolStats.numberFormat.formatTime(currentValue)
        );

        Component newLine = toolStats.configTools.formatLoreMultiplePlaceholders(
                "flight-time",
                toolStats.numberFormat.formatTime(newValue)
        );

        if (oldLine == null || newLine == null) {
            return null;
        }

        // Update the statistic.
        container.set(statKey, PersistentDataType.LONG, newValue);

        // Update the lore.
        meta.lore(updateItemLore(meta, oldLine, newLine));

        return meta;
    }

    /**
     * Add x to sheep sheared stat.
     *
     * @param shears The shears.
     */
    public ItemMeta updateSheepSheared(ItemStack shears, int add) {
        ItemStack clone = shears.clone();
        ItemMeta meta = clone.getItemMeta();
        if (meta == null) {
            toolStats.logger.warn("{} does NOT have any meta! Unable to update stats.", clone);
            return null;
        }

        // if it's disabled, don't update the stats
        // check to see if the item has the stats, remove them if it does
        if (!toolStats.config.getBoolean("enabled.sheep-sheared")) {
            return removeStat(
                    meta,
                    toolStats.toolStatsKeys.getSheepSheared(),
                    PersistentDataType.INTEGER,
                    "sheep-sheared",
                    "sheep-sheared",
                    "{sheep}",
                    toolStats.numberFormat::formatInt);
        }

        // check for tokens and migrate if needed
        if (!validateTokens(meta, toolStats.toolStatsKeys.getSheepSheared(), "sheep-sheared")) {
            return null;
        }

        // Update the statistic and its lore.
        return updateStat(
                meta,
                toolStats.toolStatsKeys.getSheepSheared(),
                add,
                "sheep-sheared",
                "{sheep}"
        );
    }

    /**
     * Add x to arrows shot stat.
     *
     * @param bow The bow.
     */
    public ItemMeta updateArrowsShot(ItemStack bow, int add) {
        ItemStack clone = bow.clone();
        ItemMeta meta = clone.getItemMeta();
        if (meta == null) {
            toolStats.logger.warn("{} does NOT have any meta! Unable to update stats.", clone);
            return null;
        }

        // if it's disabled, don't update the stats
        // check to see if the item has the stats, remove them if it does
        if (!toolStats.config.getBoolean("enabled.arrows-shot")) {
            return removeStat(
                    meta,
                    toolStats.toolStatsKeys.getArrowsShot(),
                    PersistentDataType.INTEGER,
                    "arrows-shot",
                    "arrows-shot",
                    "{arrows}",
                    toolStats.numberFormat::formatInt);
        }

        // check for tokens and migrate if needed
        if (!validateTokens(meta, toolStats.toolStatsKeys.getArrowsShot(), "arrows-shot")) {
            return null;
        }

        // Update the statistic and its lore.
        return updateStat(
                meta,
                toolStats.toolStatsKeys.getArrowsShot(),
                add,
                "arrows-shot",
                "{arrows}"
        );
    }

    /**
     * Add x to fish caught stat.
     *
     * @param fishingRod The fishing rod.
     */
    public ItemMeta updateFishCaught(ItemStack fishingRod, int add) {
        ItemStack clone = fishingRod.clone();
        ItemMeta meta = clone.getItemMeta();
        if (meta == null) {
            toolStats.logger.warn("{} does NOT have any meta! Unable to update stats.", clone);
            return null;
        }

        // if it's disabled, don't update the stats
        // check to see if the item has the stats, remove them if it does
        if (!toolStats.config.getBoolean("enabled.fish-caught")) {
            return removeStat(
                    meta,
                    toolStats.toolStatsKeys.getFishCaught(),
                    PersistentDataType.INTEGER,
                    "fish-caught",
                    "fished.fish-caught",
                    "{fish}",
                    toolStats.numberFormat::formatInt);
        }

        // check for tokens and migrate if needed
        if (!validateTokens(meta, toolStats.toolStatsKeys.getFishCaught(), "fish-caught")) {
            return null;
        }

        // Update the statistic and its lore.
        return updateStat(
                meta,
                toolStats.toolStatsKeys.getFishCaught(),
                add,
                "fished.fish-caught",
                "{fish}"
        );
    }

    /**
     * Add x to bosses killed stat.
     *
     * @param weapon The weapon used.
     * @param add How many to add.
     * @param boss The boss killed
     */
    public ItemMeta updateBossesKilled(ItemStack weapon, int add, String boss) {
        ItemStack clone = weapon.clone();
        ItemMeta meta = clone.getItemMeta();
        if (meta == null) {
            toolStats.logger.warn("{} does NOT have any meta! Unable to update stats.", clone);
            return null;
        }

        NamespacedKey bossesKey = null;
        if (boss.equalsIgnoreCase("wither")) {
            bossesKey = toolStats.toolStatsKeys.getWitherKills();
        }
        if (boss.equalsIgnoreCase("enderdragon")) {
            bossesKey = toolStats.toolStatsKeys.getEnderDragonKills();
        }
        if (boss.equalsIgnoreCase("elderguardian")) {
            bossesKey = toolStats.toolStatsKeys.getElderGuardianKills();
        }
        if (boss.equalsIgnoreCase("warden")) {
            bossesKey = toolStats.toolStatsKeys.getWardenKills();
        }

        if (bossesKey == null) {
            return null;
        }

        // if it's disabled, don't update the stats
        // check to see if the item has the stats, remove them if it does
        if (!toolStats.config.getBoolean("enabled.bosses-killed." + boss)) {
            return removeStat(
                    meta,
                    bossesKey,
                    PersistentDataType.INTEGER,
                    boss + "-kills",
                    "bosses-killed." + boss,
                    "{kills}",
                    toolStats.numberFormat::formatInt);
        }

        // check for tokens and migrate if needed
        if (!validateTokens(meta, bossesKey, boss + "-kills")) {
            return null;
        }

        // Update the statistic and its lore.
        return updateStat(
                meta,
                bossesKey,
                add,
                "bosses-killed." + boss,
                "{kills}"
        );
    }

    /**
     * Add x to critical strikes stat.
     *
     * @param weapon The weapon used.
     */
    public ItemMeta updateCriticalStrikes(ItemStack weapon, int add) {
        ItemStack clone = weapon.clone();
        ItemMeta meta = clone.getItemMeta();
        if (meta == null) {
            toolStats.logger.warn("{} does NOT have any meta! Unable to update stats.", clone);
            return null;
        }

        // if it's disabled, don't update the stats
        // check to see if the item has the stats, remove them if it does
        if (!toolStats.config.getBoolean("enabled.critical-strikes")) {
            return removeStat(
                    meta,
                    toolStats.toolStatsKeys.getCriticalStrikes(),
                    PersistentDataType.INTEGER,
                    "critical-strikes",
                    "critical-strikes",
                    "{strikes}",
                    toolStats.numberFormat::formatInt);
        }

        // check for tokens and migrate if needed
        if (!validateTokens(meta, toolStats.toolStatsKeys.getCriticalStrikes(), "critical-strikes")) {
            return null;
        }

        // Update the statistic and its lore.
        return updateStat(
                meta,
                toolStats.toolStatsKeys.getCriticalStrikes(),
                add,
                "critical-strikes",
                "{strikes}"
        );
    }

    /**
     * Add x to trident throws.
     *
     * @param trident The trident used.
     */
    public ItemMeta updateTridentThrows(ItemStack trident, int add) {
        ItemStack clone = trident.clone();
        ItemMeta meta = clone.getItemMeta();
        if (meta == null) {
            toolStats.logger.warn("{} does NOT have any meta! Unable to update stats.", clone);
            return null;
        }

        // if it's disabled, don't update the stats
        // check to see if the item has the stats, remove them if it does
        if (!toolStats.config.getBoolean("enabled.trident-throws")) {
            return removeStat(
                    meta,
                    toolStats.toolStatsKeys.getTridentThrows(),
                    PersistentDataType.INTEGER,
                    "trident-throws",
                    "trident-throws",
                    "{times}",
                    toolStats.numberFormat::formatInt);
        }

        // check for tokens and migrate if needed
        if (!validateTokens(meta, toolStats.toolStatsKeys.getTridentThrows(), "trident-throws")) {
            return null;
        }

        // Update the statistic and its lore.
        return updateStat(
                meta,
                toolStats.toolStatsKeys.getTridentThrows(),
                add,
                "trident-throws",
                "{times}"
        );
    }

    /**
     * Add x to logs stripped.
     *
     * @param axe The axe used.
     */
    public ItemMeta updateLogsStripped(ItemStack axe, int add) {
        ItemStack clone = axe.clone();
        ItemMeta meta = clone.getItemMeta();
        if (meta == null) {
            toolStats.logger.warn("{} does NOT have any meta! Unable to update stats.", clone);
            return null;
        }

        // if it's disabled, don't update the stats
        // check to see if the item has the stats, remove them if it does
        if (!toolStats.config.getBoolean("enabled.logs-stripped")) {
            return removeStat(
                    meta,
                    toolStats.toolStatsKeys.getLogsStripped(),
                    PersistentDataType.INTEGER,
                    "logs-stripped",
                    "logs-stripped",
                    "{logs}",
                    toolStats.numberFormat::formatInt);
        }

        // check for tokens and migrate if needed
        if (!validateTokens(meta, toolStats.toolStatsKeys.getLogsStripped(), "logs-stripped")) {
            return null;
        }

        // Update the statistic and its lore.
        return updateStat(
                meta,
                toolStats.toolStatsKeys.getLogsStripped(),
                add,
                "logs-stripped",
                "{logs}"
        );
    }

    /**
     * Format the item owner lore.
     *
     * @param playerName The player's name who owns the items.
     * @param origin     The origin type.
     * @param item       The item.
     * @return A component with the lore.
     */
    public Component formatOwner(String playerName, int origin, ItemStack item) {
        switch (origin) {
            case 0: {
                if (toolStats.configTools.checkConfig(item.getType(), "crafted-by")) {
                    return toolStats.configTools.formatLore("crafted.crafted-by", "{player}", playerName);
                }
                break;
            }
            case 2: {
                if (toolStats.configTools.checkConfig(item.getType(), "looted-by")) {
                    return toolStats.configTools.formatLore("looted.looted-by", "{player}", playerName);
                }
                break;
            }
            case 3: {
                if (toolStats.configTools.checkConfig(item.getType(), "traded-by")) {
                    return toolStats.configTools.formatLore("traded.traded-by", "{player}", playerName);
                }
                break;
            }
            case 4: {
                if (toolStats.config.getBoolean("enabled.elytra-tag")) {
                    return toolStats.configTools.formatLore("looted.found-by", "{player}", playerName);
                }
                break;
            }
            case 5: {
                if (toolStats.configTools.checkConfig(item.getType(), "fished-by")) {
                    return toolStats.configTools.formatLore("fished.caught-by", "{player}", playerName);
                }
                break;
            }
            case 6: {
                if (toolStats.configTools.checkConfig(item.getType(), "spawned-in-by")) {
                    return toolStats.configTools.formatLore("spawned-in.spawned-by", "{player}", playerName);
                }
                break;
            }
        }
        return null;
    }

    /**
     * Format the item creation time.
     *
     * @param creationDate When the item was created.
     * @param origin       The origin type.
     * @param item         The item.
     * @return A component with the lore.
     */
    public Component formatCreationTime(long creationDate, int origin, ItemStack item) {
        String date = toolStats.numberFormat.formatDate(new Date(creationDate));
        switch (origin) {
            case 0: {
                if (toolStats.configTools.checkConfig(item.getType(), "crafted-on")) {
                    return toolStats.configTools.formatLore("crafted.crafted-on", "{date}", date);
                }
                break;
            }
            case 1: {
                if (toolStats.config.getBoolean("enabled.dropped-on")) {
                    return toolStats.configTools.formatLore("dropped-on", "{date}", date);
                }
                break;
            }
            case 2: {
                if (toolStats.configTools.checkConfig(item.getType(), "looted-on")) {
                    return toolStats.configTools.formatLore("looted.looted-on", "{date}", date);
                }
                break;
            }
            case 3: {
                if (toolStats.configTools.checkConfig(item.getType(), "traded-on")) {
                    return toolStats.configTools.formatLore("traded.traded-on", "{date}", date);
                }
                break;
            }
            case 4: {
                if (toolStats.config.getBoolean("enabled.elytra-tag")) {
                    return toolStats.configTools.formatLore("looted.found-on", "{date}", date);
                }
                break;
            }
            case 5: {
                if (toolStats.configTools.checkConfig(item.getType(), "fished-on")) {
                    return toolStats.configTools.formatLore("fished.caught-on", "{date}", date);
                }
                break;
            }
            case 6: {
                if (toolStats.configTools.checkConfig(item.getType(), "spawned-in-on")) {
                    return toolStats.configTools.formatLore("spawned-in.spawned-on", "{date}", date);
                }
                break;
            }
        }
        return null;
    }

    /**
     * Remove all stats, ownership, and creation time from an item.
     *
     * @param inputItem The input item to remove stats from.
     * @param removeMeta Remove ownership and creation time?
     * @return The item without its statistics.
     */
    public ItemStack removeAll(ItemStack inputItem, boolean removeMeta) {
        ItemStack finalItem = inputItem.clone();
        ItemMeta meta = finalItem.getItemMeta();

        if (meta == null) {
            return finalItem;
        }

        PersistentDataContainer container = meta.getPersistentDataContainer();

        // Remove integer statistics.
        removeStat(meta, toolStats.toolStatsKeys.getPlayerKills(),
                PersistentDataType.INTEGER, "player-kills",
                "kills.player", "{kills}", toolStats.numberFormat::formatInt);

        removeStat(meta, toolStats.toolStatsKeys.getMobKills(),
                PersistentDataType.INTEGER, "mob-kills",
                "kills.mob", "{kills}", toolStats.numberFormat::formatInt);

        removeStat(meta, toolStats.toolStatsKeys.getBlocksMined(),
                PersistentDataType.INTEGER, "blocks-mined",
                "blocks-mined", "{blocks}", toolStats.numberFormat::formatInt);

        removeStat(meta, toolStats.toolStatsKeys.getCropsHarvested(),
                PersistentDataType.INTEGER, "crops-mined",
                "crops-harvested", "{crops}", toolStats.numberFormat::formatInt);

        removeStat(meta, toolStats.toolStatsKeys.getFishCaught(),
                PersistentDataType.INTEGER, "fish-caught",
                "fished.fish-caught", "{fish}", toolStats.numberFormat::formatInt);

        removeStat(meta, toolStats.toolStatsKeys.getSheepSheared(),
                PersistentDataType.INTEGER, "sheep-sheared",
                "sheep-sheared", "{sheep}", toolStats.numberFormat::formatInt);

        removeStat(meta, toolStats.toolStatsKeys.getArrowsShot(),
                PersistentDataType.INTEGER, "arrows-shot",
                "arrows-shot", "{arrows}", toolStats.numberFormat::formatInt);

        removeStat(meta, toolStats.toolStatsKeys.getWitherKills(),
                PersistentDataType.INTEGER, "wither-kills",
                "bosses-killed.wither", "{kills}", toolStats.numberFormat::formatInt);

        removeStat(meta, toolStats.toolStatsKeys.getEnderDragonKills(),
                PersistentDataType.INTEGER, "enderdragon-kills",
                "bosses-killed.enderdragon", "{kills}", toolStats.numberFormat::formatInt);

        removeStat(meta, toolStats.toolStatsKeys.getElderGuardianKills(),
                PersistentDataType.INTEGER, "elderguardian-kills",
                "bosses-killed.elderguardian", "{kills}", toolStats.numberFormat::formatInt);

        removeStat(meta, toolStats.toolStatsKeys.getWardenKills(),
                PersistentDataType.INTEGER, "warden-kills",
                "bosses-killed.warden", "{kills}", toolStats.numberFormat::formatInt);

        removeStat(meta, toolStats.toolStatsKeys.getCriticalStrikes(),
                PersistentDataType.INTEGER, "critical-strikes",
                "critical-strikes", "{strikes}", toolStats.numberFormat::formatInt);

        removeStat(meta, toolStats.toolStatsKeys.getTridentThrows(),
                PersistentDataType.INTEGER, "trident-throws",
                "trident-throws", "{times}", toolStats.numberFormat::formatInt);

        removeStat(meta, toolStats.toolStatsKeys.getLogsStripped(),
                PersistentDataType.INTEGER, "logs-stripped",
                "logs-stripped", "{logs}", toolStats.numberFormat::formatInt);

        // Remove double statistics.
        removeStat(meta, toolStats.toolStatsKeys.getArmorDamage(),
                PersistentDataType.DOUBLE, "damage-taken",
                "damage-taken", "{damage}", toolStats.numberFormat::formatDouble);

        removeStat(meta, toolStats.toolStatsKeys.getDamageDone(),
                PersistentDataType.DOUBLE, "damage-done",
                "damage-done", "{damage}", toolStats.numberFormat::formatDouble);

        // Remove flight time.
        removeFlightTime(meta);

        // Remove all applied tokens.
        container.remove(toolStats.toolStatsKeys.getTokenApplied());

        // Remove ownership and creation metadata if requested.
        if (removeMeta) {
            Integer origin = container.get(
                    toolStats.toolStatsKeys.getOriginType(),
                    PersistentDataType.INTEGER
            );

            Long timeCreated = container.get(
                    toolStats.toolStatsKeys.getTimeCreated(),
                    PersistentDataType.LONG
            );

            if (timeCreated != null && origin != null) {
                Component timeCreatedLore = formatCreationTime(timeCreated, origin, finalItem);

                if (timeCreatedLore != null && meta.hasLore()) {
                    meta.lore(removeLore(meta.lore(), timeCreatedLore));
                }

                container.remove(toolStats.toolStatsKeys.getTimeCreated());
            }

            UUID owner = container.get(
                    toolStats.toolStatsKeys.getItemOwner(),
                    new UUIDDataType()
            );

            if (owner != null && origin != null) {
                String ownerName = Bukkit.getOfflinePlayer(owner).getName();

                if (ownerName != null) {
                    Component ownerLore = formatOwner(ownerName, origin, finalItem);

                    if (ownerLore != null && meta.hasLore()) {
                        meta.lore(removeLore(meta.lore(), ownerLore));
                    }
                }

                container.remove(toolStats.toolStatsKeys.getItemOwner());
            }

            container.remove(toolStats.toolStatsKeys.getOriginType());
            container.remove(toolStats.toolStatsKeys.getTimeCreated());
            container.remove(toolStats.toolStatsKeys.getItemOwner());
            container.remove(toolStats.toolStatsKeys.getOriginType());
        }

        // Apply all changes once.
        finalItem.setItemMeta(meta);

        return finalItem;
    }

    /**
     * Removes a statistic, its associated token, and lore from an item's metadata.
     *
     * @param meta The item's metadata.
     * @param statKey The namespaced key of the statistic to remove.
     * @param dataType The persistent data type of the statistic.
     * @param tokenKey The identifier of the associated token.
     * @param loreKey The configuration key for the statistic's lore.
     * @param placeholder The placeholder to replace in the lore.
     * @param formatter The function used to format the statistic's value.
     * @param <T> The primitive type stored in the persistent data container.
     * @param <Z> The Java type returned by the persistent data container.
     * @return The updated item metadata, or null if the statistic does not exist.
     */
    private <T, Z> ItemMeta removeStat(
            ItemMeta meta,
            NamespacedKey statKey,
            PersistentDataType<T, Z> dataType,
            String tokenKey,
            String loreKey,
            String placeholder,
            Function<Z, String> formatter
    ) {
        PersistentDataContainer container = meta.getPersistentDataContainer();

        Z value = container.get(statKey, dataType);
        if (value == null) {
            return null;
        }

        // Remove the statistic
        container.remove(statKey);

        // Remove its associated token
        NamespacedKey tokenAppliedKey = toolStats.toolStatsKeys.getTokenApplied();
        String appliedTokens = container.get(tokenAppliedKey, PersistentDataType.STRING);

        if (appliedTokens != null) {
            List<String> newTokens = toolStats.itemChecker.removeToken(appliedTokens, tokenKey);

            if (newTokens.isEmpty()) {
                container.remove(tokenAppliedKey);
            } else {
                container.set(tokenAppliedKey, PersistentDataType.STRING, String.join(",", newTokens));
            }
        }

        // Remove the corresponding lore
        if (meta.hasLore()) {
            Component lineToRemove = toolStats.configTools.formatLore(
                    loreKey,
                    placeholder,
                    formatter.apply(value)
            );

            if (lineToRemove != null) {
                meta.lore(removeLore(meta.lore(), lineToRemove));
            }
        }

        return meta;
    }

    /**
     * Validates whether an item can track a statistic.
     * Automatically adds missing tokens for existing statistics.
     *
     * @param meta The item's metadata.
     * @param statKey The statistic's namespaced key.
     * @param tokenKey The required token.
     * @return True if the statistic can be updated.
     */
    private boolean validateTokens(ItemMeta meta, NamespacedKey statKey, String tokenKey) {
        // Tokens are disabled, allow all statistics to update.
        if (!toolStats.config.getBoolean("tokens.enabled")) {
            return true;
        }

        PersistentDataContainer container = meta.getPersistentDataContainer();

        // The item already has the required token.
        if (toolStats.itemChecker.checkTokens(container, tokenKey)) {
            return true;
        }

        // Don't create new statistics without a token.
        if (!container.has(statKey)) {
            return false;
        }

        // The statistic already exists, so migrate its missing token.
        NamespacedKey appliedKey = toolStats.toolStatsKeys.getTokenApplied();

        String existingTokens = container.get(appliedKey, PersistentDataType.STRING);

        if (existingTokens == null || existingTokens.isBlank()) {
            container.set(appliedKey, PersistentDataType.STRING, tokenKey);
        } else {
            container.set(
                    appliedKey,
                    PersistentDataType.STRING,
                    existingTokens + "," + tokenKey
            );
        }

        return true;
    }

    /**
     * Updates a statistic and its associated lore.
     *
     * @param meta The item's metadata.
     * @param statKey The statistic's namespaced key.
     * @param add The amount to add to the statistic.
     * @param loreKey The configuration key for the statistic's lore.
     * @param placeholder The placeholder to replace in the lore.
     * @return The updated item metadata, or null if the lore cannot be formatted.
     */
    private ItemMeta updateStat(ItemMeta meta, NamespacedKey statKey, int add, String loreKey, String placeholder) {
        PersistentDataContainer container = meta.getPersistentDataContainer();

        // Read the current statistic, defaulting to zero.
        Integer currentValue = container.get(statKey, PersistentDataType.INTEGER);

        if (currentValue == null) {
            currentValue = 0;
        }

        int newValue = currentValue + add;
        toolStats.logger.info(String.valueOf(newValue));

        // Format the old and new lore.
        Component oldLine = toolStats.configTools.formatLore(
                loreKey,
                placeholder,
                toolStats.numberFormat.formatInt(currentValue)
        );

        Component newLine = toolStats.configTools.formatLore(
                loreKey,
                placeholder,
                toolStats.numberFormat.formatInt(newValue)
        );

        if (oldLine == null || newLine == null) {
            return null;
        }

        // Update the statistic.
        container.set(statKey, PersistentDataType.INTEGER, newValue);

        // Update the lore.
        meta.lore(updateItemLore(meta, oldLine, newLine));

        return meta;
    }

    /**
     * Updates a double statistic and its associated lore.
     *
     * @param meta The item's metadata.
     * @param statKey The statistic's namespaced key.
     * @param add The amount to add to the statistic.
     * @param loreKey The configuration key for the statistic's lore.
     * @param placeholder The placeholder to replace in the lore.
     * @return The updated item metadata, or null if the lore cannot be formatted.
     */
    private ItemMeta updateDoubleStat(ItemMeta meta, NamespacedKey statKey, double add, String loreKey, String placeholder) {
        PersistentDataContainer container = meta.getPersistentDataContainer();

        // Read the current statistic, defaulting to zero.
        Double currentValue = container.get(statKey, PersistentDataType.DOUBLE);

        if (currentValue == null) {
            currentValue = 0.0;
        }

        double newValue = currentValue + add;

        // Format the old and new lore.
        Component oldLine = toolStats.configTools.formatLore(
                loreKey,
                placeholder,
                toolStats.numberFormat.formatDouble(currentValue)
        );

        Component newLine = toolStats.configTools.formatLore(
                loreKey,
                placeholder,
                toolStats.numberFormat.formatDouble(newValue)
        );

        if (oldLine == null || newLine == null) {
            return null;
        }

        // Update the statistic.
        container.set(statKey, PersistentDataType.DOUBLE, newValue);

        // Update the lore.
        meta.lore(updateItemLore(meta, oldLine, newLine));

        return meta;
    }

    /**
     * Removes flight time and its associated lore, including legacy formatting.
     *
     * @param meta The item's metadata.
     */
    private void removeFlightTime(ItemMeta meta) {
        PersistentDataContainer container = meta.getPersistentDataContainer();
        NamespacedKey statKey = toolStats.toolStatsKeys.getFlightTime();

        Long flightTime = container.get(statKey, PersistentDataType.LONG);

        if (flightTime == null) {
            return;
        }

        container.remove(statKey);

        if (!meta.hasLore()) {
            return;
        }

        // Remove legacy flight-time lore.
        if (toolStats.config.getString("messages.flight-time-old") != null) {
            Component oldFormat = toolStats.configTools.formatLore(
                    "flight-time-old",
                    "{time}",
                    toolStats.numberFormat.formatDouble(flightTime / 1000.0)
            );

            if (oldFormat != null) {
                meta.lore(removeLore(meta.lore(), oldFormat));
            }
        }

        // Remove current flight-time lore.
        Component currentFormat = toolStats.configTools.formatLoreMultiplePlaceholders(
                "flight-time",
                toolStats.numberFormat.formatTime(flightTime)
        );

        if (currentFormat != null) {
            meta.lore(removeLore(meta.lore(), currentFormat));
        }
    }
}