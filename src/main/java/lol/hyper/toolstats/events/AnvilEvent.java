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

package lol.hyper.toolstats.events;

import lol.hyper.toolstats.ToolStats;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.inventory.AnvilInventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.util.Locale;

public class AnvilEvent implements Listener {

    private final ToolStats toolStats;

    public AnvilEvent(ToolStats toolStats) {
        this.toolStats = toolStats;
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onAnvilEvent(PrepareAnvilEvent event) {
        // only listen if the token system is enabled
        if (!toolStats.config.getBoolean("tokens.enabled")) {
            return;
        }
        AnvilInventory inventory = event.getInventory();

        ItemStack firstSlot = inventory.getItem(0);
        ItemStack secondSlot = inventory.getItem(1);

        // make sure both slots have items
        if (firstSlot == null || secondSlot == null) {
            return;
        }

        // make sure the first item is a valid item
        if (!toolStats.itemChecker.isValidItem(firstSlot.getType())) {
            return;
        }

        ItemMeta tokenMeta = secondSlot.getItemMeta();
        if (tokenMeta == null) {
            return;
        }

        PersistentDataContainer secondSlotContainer = secondSlot.getItemMeta().getPersistentDataContainer();

        // make sure the 2nd item is one of ours
        if (!secondSlotContainer.has(toolStats.toolStatsKeys.getTokenType(), PersistentDataType.STRING)) {
            return;
        }

        // get the type from the token
        String tokenType = secondSlotContainer.get(toolStats.toolStatsKeys.getTokenType(), PersistentDataType.STRING);
        // don't let the player use more than one
        if (tokenType == null || secondSlot.getAmount() != 1) {
            return;
        }

        // clone the item
        ItemStack clone = firstSlot.clone();

        if (tokenType.equalsIgnoreCase("reset")) {
            reset(event, clone);
            return;
        }

        if (tokenType.equalsIgnoreCase("remove")) {
            event.setResult(toolStats.itemLore.removeAll(clone, false));
            event.getView().setRepairCost(toolStats.itemChecker.getCost("remove"));
            return;
        }

        tokenType = tokenType.toLowerCase(Locale.ROOT);

        if (!canApplyToken(clone, tokenType)) {
            event.setResult(null);
            return;
        }

        addToken(event, tokenType, clone);
    }

    private boolean canApplyToken(ItemStack item, String token) {
        Material material = item.getType();
        String materialName = material.name();

        boolean isHoe = materialName.endsWith("_HOE");
        boolean isAxe = materialName.endsWith("_AXE");
        boolean isShears = material == Material.SHEARS;
        boolean isBow = material == Material.BOW || material == Material.CROSSBOW;

        boolean isMiningTool = toolStats.itemChecker.isMineTool(material);
        boolean isMeleeWeapon = toolStats.itemChecker.isMeleeWeapon(material);

        boolean isWeapon = isMeleeWeapon || isAxe;
        boolean isRangedWeapon = isBow;

        return switch (token) {
            case "blocks-mined" -> isMiningTool;
            case "crops-mined" -> isMiningTool && isHoe;
            case "sheep-sheared" -> isShears;

            case "player-kills", "mob-kills", "damage-done",
                 "wither-kills", "enderdragon-kills",
                 "elderguardian-kills", "warden-kills" ->
                    isWeapon || isRangedWeapon;

            case "critical-strikes" -> isWeapon;
            case "logs-stripped" -> isAxe;

            case "arrows-shot" -> isBow;
            case "trident-throws" -> material == Material.TRIDENT;

            case "flight-time" -> toolStats.itemChecker.canGlide(item);
            case "damage-taken" -> toolStats.itemChecker.isArmor(material);
            case "fish-caught" -> material == Material.FISHING_ROD;

            default -> false;
        };
    }

    /**
     * Add token to an item.
     *
     * @param event  The anvil event.
     * @param token  The token in the 2nd slot of the anvil. The one the player wants to add.
     * @param item  The item we are adding the token to.
     */
    private void addToken(PrepareAnvilEvent event, String token, ItemStack item) {
        if (toolStats.itemChecker.checkTokens(
                item.getItemMeta().getPersistentDataContainer(), token)) {
            event.setResult(null);
            return;
        }

        ItemStack newItem = toolStats.itemChecker.addToken(item, token);

        ItemMeta meta = switch (token) {
            case "crops-mined" -> toolStats.config.getBoolean("enabled.crops-harvested")
                    ? toolStats.itemLore.updateCropsMined(newItem, 0) : null;

            case "blocks-mined" -> toolStats.configTools.checkConfig(newItem.getType(), "blocks-mined")
                    ? toolStats.itemLore.updateBlocksMined(newItem, 0) : null;

            case "damage-taken" -> toolStats.config.getBoolean("enabled.armor-damage")
                    ? toolStats.itemLore.updateArmorDamage(newItem, 0.0, false) : null;

            case "damage-done" -> toolStats.configTools.checkConfig(newItem.getType(), "damage-done")
                    ? toolStats.itemLore.updateWeaponDamage(newItem, 0.0, false) : null;

            case "mob-kills" -> toolStats.configTools.checkConfig(newItem.getType(), "mob-kills")
                    ? toolStats.itemLore.updateMobKills(newItem, 0) : null;

            case "player-kills" -> toolStats.configTools.checkConfig(newItem.getType(), "player-kills")
                    ? toolStats.itemLore.updatePlayerKills(newItem, 0) : null;

            case "arrows-shot" -> toolStats.config.getBoolean("enabled.arrows-shot")
                    ? toolStats.itemLore.updateArrowsShot(newItem, 0) : null;

            case "sheep-sheared" -> toolStats.config.getBoolean("enabled.sheep-sheared")
                    ? toolStats.itemLore.updateSheepSheared(newItem, 0) : null;

            case "flight-time" -> toolStats.config.getBoolean("enabled.flight-time")
                    ? toolStats.itemLore.updateFlightTime(newItem, 0) : null;

            case "fish-caught" -> toolStats.config.getBoolean("enabled.fish-caught")
                    ? toolStats.itemLore.updateFishCaught(newItem, 0) : null;

            case "wither-kills" -> toolStats.config.getBoolean("enabled.bosses-killed.wither")
                    ? toolStats.itemLore.updateBossesKilled(newItem, 0, "wither") : null;

            case "enderdragon-kills" -> toolStats.config.getBoolean("enabled.bosses-killed.enderdragon")
                    ? toolStats.itemLore.updateBossesKilled(newItem, 0, "enderdragon") : null;

            case "elderguardian-kills" -> toolStats.config.getBoolean("enabled.bosses-killed.elderguardian")
                    ? toolStats.itemLore.updateBossesKilled(newItem, 0, "elderguardian") : null;

            case "warden-kills" -> toolStats.config.getBoolean("enabled.bosses-killed.warden")
                    ? toolStats.itemLore.updateBossesKilled(newItem, 0, "warden") : null;

            case "critical-strikes" -> toolStats.config.getBoolean("enabled.critical-strikes")
                    ? toolStats.itemLore.updateCriticalStrikes(newItem, 0) : null;

            case "trident-throws" -> toolStats.config.getBoolean("enabled.trident-throws")
                    ? toolStats.itemLore.updateTridentThrows(newItem, 0) : null;

            case "logs-stripped" -> toolStats.config.getBoolean("enabled.logs-stripped")
                    ? toolStats.itemLore.updateLogsStripped(newItem, 0) : null;

            default -> null;
        };

        if (meta == null) {
            event.setResult(null);
            return;
        }

        newItem.setItemMeta(meta);
        event.setResult(newItem);
        event.getView().setRepairCost(toolStats.itemChecker.getCost(token));
    }

    /**
     * Reset an item's stats. This function is... gross.
     * Because of how the lore system is set up, we have to basically revert the stats.
     * The lore function requires the old value, then adds x to the current stat.
     * This is required, so it can find the old line in the lore and update it.
     * So we simply make the stat negative, and add it to reset it to zero.
     * Gross? Yeah, but I don't want to rewrite the lore system again...
     *
     * @param event     The PrepareAnvilEvent event.
     * @param inputItem The input item to reset.
     */
    private void reset(PrepareAnvilEvent event, ItemStack inputItem) {
        ItemStack finalItem = inputItem.clone();
        ItemMeta meta = finalItem.getItemMeta();
        PersistentDataContainer container = meta.getPersistentDataContainer();

        if (container.has(toolStats.toolStatsKeys.getPlayerKills())) {
            Integer playerKills = container.get(toolStats.toolStatsKeys.getPlayerKills(), PersistentDataType.INTEGER);
            if (playerKills == null) {
                return;
            }
            meta = toolStats.itemLore.updatePlayerKills(finalItem, -playerKills);
            finalItem.setItemMeta(meta);
        }
        if (container.has(toolStats.toolStatsKeys.getMobKills())) {
            Integer mobKills = container.get(toolStats.toolStatsKeys.getMobKills(), PersistentDataType.INTEGER);
            if (mobKills == null) {
                return;
            }
            meta = toolStats.itemLore.updateMobKills(finalItem, -mobKills);
            finalItem.setItemMeta(meta);
        }
        if (container.has(toolStats.toolStatsKeys.getBlocksMined())) {
            Integer blocksMined = container.get(toolStats.toolStatsKeys.getBlocksMined(), PersistentDataType.INTEGER);
            if (blocksMined == null) {
                return;
            }
            meta = toolStats.itemLore.updateBlocksMined(finalItem, -blocksMined);
            finalItem.setItemMeta(meta);
        }
        if (container.has(toolStats.toolStatsKeys.getCropsHarvested())) {
            Integer cropsHarvested = container.get(toolStats.toolStatsKeys.getCropsHarvested(), PersistentDataType.INTEGER);
            if (cropsHarvested == null) {
                return;
            }
            meta = toolStats.itemLore.updateCropsMined(finalItem, -cropsHarvested);
            finalItem.setItemMeta(meta);
        }
        if (container.has(toolStats.toolStatsKeys.getFishCaught())) {
            Integer fishCaught = container.get(toolStats.toolStatsKeys.getFishCaught(), PersistentDataType.INTEGER);
            if (fishCaught == null) {
                return;
            }
            meta = toolStats.itemLore.updateFishCaught(finalItem, -fishCaught);
            finalItem.setItemMeta(meta);
        }
        if (container.has(toolStats.toolStatsKeys.getSheepSheared())) {
            Integer sheepSheared = container.get(toolStats.toolStatsKeys.getSheepSheared(), PersistentDataType.INTEGER);
            if (sheepSheared == null) {
                return;
            }
            meta = toolStats.itemLore.updateSheepSheared(finalItem, -sheepSheared);
            finalItem.setItemMeta(meta);
        }
        if (container.has(toolStats.toolStatsKeys.getArmorDamage())) {
            Double armorDamage = container.get(toolStats.toolStatsKeys.getArmorDamage(), PersistentDataType.DOUBLE);
            if (armorDamage == null) {
                return;
            }
            meta = toolStats.itemLore.updateArmorDamage(finalItem, -armorDamage, true);
            finalItem.setItemMeta(meta);
        }
        if (container.has(toolStats.toolStatsKeys.getDamageDone())) {
            Double damageDone = container.get(toolStats.toolStatsKeys.getDamageDone(), PersistentDataType.DOUBLE);
            if (damageDone == null) {
                return;
            }
            meta = toolStats.itemLore.updateWeaponDamage(finalItem, -damageDone, true);
            finalItem.setItemMeta(meta);
        }
        if (container.has(toolStats.toolStatsKeys.getArrowsShot())) {
            Integer arrowsShot = container.get(toolStats.toolStatsKeys.getArrowsShot(), PersistentDataType.INTEGER);
            if (arrowsShot == null) {
                return;
            }
            meta = toolStats.itemLore.updateArrowsShot(finalItem, -arrowsShot);
            finalItem.setItemMeta(meta);
        }
        if (container.has(toolStats.toolStatsKeys.getFlightTime())) {
            Long flightTime = container.get(toolStats.toolStatsKeys.getFlightTime(), PersistentDataType.LONG);
            if (flightTime == null) {
                return;
            }
            meta = toolStats.itemLore.updateFlightTime(finalItem, -flightTime);
            finalItem.setItemMeta(meta);
        }
        if (container.has(toolStats.toolStatsKeys.getWitherKills())) {
            Integer witherKills = container.get(toolStats.toolStatsKeys.getWitherKills(), PersistentDataType.INTEGER);
            if (witherKills == null) {
                return;
            }
            meta = toolStats.itemLore.updateBossesKilled(finalItem, -witherKills, "wither");
            finalItem.setItemMeta(meta);
        }
        if (container.has(toolStats.toolStatsKeys.getEnderDragonKills())) {
            Integer enderDragonKills = container.get(toolStats.toolStatsKeys.getEnderDragonKills(), PersistentDataType.INTEGER);
            if (enderDragonKills == null) {
                return;
            }
            meta = toolStats.itemLore.updateBossesKilled(finalItem, -enderDragonKills, "enderdragon");
            finalItem.setItemMeta(meta);
        }
        if (container.has(toolStats.toolStatsKeys.getElderGuardianKills())) {
            Integer elderWardenKills = container.get(toolStats.toolStatsKeys.getElderGuardianKills(), PersistentDataType.INTEGER);
            if (elderWardenKills == null) {
                return;
            }
            meta = toolStats.itemLore.updateBossesKilled(finalItem, -elderWardenKills, "elderguardian");
            finalItem.setItemMeta(meta);
        }
        if (container.has(toolStats.toolStatsKeys.getWardenKills())) {
            Integer wardenKills = container.get(toolStats.toolStatsKeys.getWardenKills(), PersistentDataType.INTEGER);
            if (wardenKills == null) {
                return;
            }
            meta = toolStats.itemLore.updateBossesKilled(finalItem, -wardenKills, "warden");
            finalItem.setItemMeta(meta);
        }
        if (container.has(toolStats.toolStatsKeys.getCriticalStrikes())) {
            Integer criticalStrikes = container.get(toolStats.toolStatsKeys.getCriticalStrikes(), PersistentDataType.INTEGER);
            if (criticalStrikes == null) {
                return;
            }
            meta = toolStats.itemLore.updateCriticalStrikes(finalItem, -criticalStrikes);
            finalItem.setItemMeta(meta);
        }
        if (container.has(toolStats.toolStatsKeys.getTridentThrows())) {
            Integer tridentThrows = container.get(toolStats.toolStatsKeys.getTridentThrows(), PersistentDataType.INTEGER);
            if (tridentThrows == null) {
                return;
            }
            meta = toolStats.itemLore.updateTridentThrows(finalItem, -tridentThrows);
            finalItem.setItemMeta(meta);
        }
        if (container.has(toolStats.toolStatsKeys.getLogsStripped())) {
            Integer logsStripped = container.get(toolStats.toolStatsKeys.getLogsStripped(), PersistentDataType.INTEGER);
            if (logsStripped == null) {
                return;
            }
            meta = toolStats.itemLore.updateLogsStripped(finalItem, -logsStripped);
            finalItem.setItemMeta(meta);
        }
        event.setResult(finalItem);
        event.getView().setRepairCost(toolStats.itemChecker.getCost("reset"));
    }
}
