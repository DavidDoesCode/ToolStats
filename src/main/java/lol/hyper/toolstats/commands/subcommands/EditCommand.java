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

package lol.hyper.toolstats.commands.subcommands;

import lol.hyper.toolstats.ToolStats;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

public class EditCommand {

    private final ToolStats toolStats;

    public EditCommand(ToolStats toolStats) {
        this.toolStats = toolStats;
    }

    /**
     * Handle edit subcommand.
     *
     * @param stat      The stat to edit.
     * @param userValue The value the user entered.
     * @param player    The player using the command.
     */
    public void edit(String stat, Object userValue, Player player) {
        boolean updated = false;
        ItemStack editedItem = player.getInventory().getItemInMainHand().clone();
        if (!toolStats.itemChecker.isValidItem(editedItem.getType())) {
            player.sendMessage(Component.text("This is not a valid item.", NamedTextColor.RED));
            return;
        }
        ItemMeta editedItemMeta = editedItem.getItemMeta();
        PersistentDataContainer container = editedItemMeta.getPersistentDataContainer();
        switch (stat) {
            case "crops-harvested": {
                if (!toolStats.config.getBoolean("enabled.crops-harvested")) {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                if (container.has(toolStats.toolStatsKeys.getCropsHarvested())) {
                    int value;
                    try {
                        value = Integer.parseInt((String) userValue);
                    } catch (NumberFormatException exception) {
                        player.sendMessage(Component.text("That is not a valid number.", NamedTextColor.RED));
                        return;
                    }
                    if (value < 0) {
                        player.sendMessage(Component.text("Number must be positive.", NamedTextColor.RED));
                        return;
                    }
                    Integer statValue = container.get(toolStats.toolStatsKeys.getCropsHarvested(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    int difference = value - statValue;
                    editedItemMeta = toolStats.itemLore.updateCropsMined(editedItem, difference);
                    updated = true;
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                }
                break;
            }
            case "blocks-mined": {
                if (!toolStats.configTools.checkConfig(editedItem.getType(), "blocks-mined")) {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                if (container.has(toolStats.toolStatsKeys.getBlocksMined())) {
                    int value;
                    try {
                        value = Integer.parseInt((String) userValue);
                    } catch (NumberFormatException exception) {
                        player.sendMessage(Component.text("That is not a valid number.", NamedTextColor.RED));
                        return;
                    }
                    if (value < 0) {
                        player.sendMessage(Component.text("Number must be positive.", NamedTextColor.RED));
                        return;
                    }
                    Integer statValue = container.get(toolStats.toolStatsKeys.getBlocksMined(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    int difference = value - statValue;
                    editedItemMeta = toolStats.itemLore.updateBlocksMined(editedItem, difference);
                    updated = true;
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                }
                break;
            }
            case "damage-taken": {
                if (!toolStats.config.getBoolean("enabled.armor-damage")) {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                if (container.has(toolStats.toolStatsKeys.getArmorDamage())) {
                    double value;
                    try {
                        value = Double.parseDouble((String) userValue);
                    } catch (NumberFormatException exception) {
                        player.sendMessage(Component.text("That is not a valid number.", NamedTextColor.RED));
                        return;
                    }
                    if (value < 0) {
                        player.sendMessage(Component.text("Number must be positive.", NamedTextColor.RED));
                        return;
                    }
                    Double statValue = container.get(toolStats.toolStatsKeys.getArmorDamage(), PersistentDataType.DOUBLE);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    double difference = value - statValue;
                    editedItemMeta = toolStats.itemLore.updateArmorDamage(editedItem, difference, false);
                    updated = true;
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                }
                break;
            }
            case "damage-done": {
                if (!toolStats.configTools.checkConfig(editedItem.getType(), "damage-done")) {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                if (container.has(toolStats.toolStatsKeys.getDamageDone())) {
                    double value;
                    try {
                        value = Double.parseDouble((String) userValue);
                    } catch (NumberFormatException exception) {
                        player.sendMessage(Component.text("That is not a valid number.", NamedTextColor.RED));
                        return;
                    }
                    if (value < 0) {
                        player.sendMessage(Component.text("Number must be positive.", NamedTextColor.RED));
                        return;
                    }
                    Double statValue = container.get(toolStats.toolStatsKeys.getDamageDone(), PersistentDataType.DOUBLE);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    double difference = value - statValue;
                    editedItemMeta = toolStats.itemLore.updateWeaponDamage(editedItem, difference, false);
                    updated = true;
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                }
                break;
            }
            case "mob-kills": {
                if (!toolStats.configTools.checkConfig(editedItem.getType(), "mob-kills")) {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                if (container.has(toolStats.toolStatsKeys.getMobKills())) {
                    int value;
                    try {
                        value = Integer.parseInt((String) userValue);
                    } catch (NumberFormatException exception) {
                        player.sendMessage(Component.text("That is not a valid number.", NamedTextColor.RED));
                        return;
                    }
                    if (value < 0) {
                        player.sendMessage(Component.text("Number must be positive.", NamedTextColor.RED));
                        return;
                    }
                    Integer statValue = container.get(toolStats.toolStatsKeys.getMobKills(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    int difference = value - statValue;
                    editedItemMeta = toolStats.itemLore.updateMobKills(editedItem, difference);
                    updated = true;
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                }
                break;
            }
            case "player-kills": {
                if (!toolStats.configTools.checkConfig(editedItem.getType(), "player-kills")) {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                if (container.has(toolStats.toolStatsKeys.getPlayerKills())) {
                    int value;
                    try {
                        value = Integer.parseInt((String) userValue);
                    } catch (NumberFormatException exception) {
                        player.sendMessage(Component.text("That is not a valid number.", NamedTextColor.RED));
                        return;
                    }
                    if (value < 0) {
                        player.sendMessage(Component.text("Number must be positive.", NamedTextColor.RED));
                        return;
                    }
                    Integer statValue = container.get(toolStats.toolStatsKeys.getPlayerKills(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    int difference = value - statValue;
                    editedItemMeta = toolStats.itemLore.updatePlayerKills(editedItem, difference);
                    updated = true;
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                }
                break;
            }
            case "arrows-shot": {
                if (!toolStats.config.getBoolean("enabled.arrows-shot")) {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                if (container.has(toolStats.toolStatsKeys.getArrowsShot())) {
                    int value;
                    try {
                        value = Integer.parseInt((String) userValue);
                    } catch (NumberFormatException exception) {
                        player.sendMessage(Component.text("That is not a valid number.", NamedTextColor.RED));
                        return;
                    }
                    if (value < 0) {
                        player.sendMessage(Component.text("Number must be positive.", NamedTextColor.RED));
                        return;
                    }
                    Integer statValue = container.get(toolStats.toolStatsKeys.getArrowsShot(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    int difference = value - statValue;
                    editedItemMeta = toolStats.itemLore.updateArrowsShot(editedItem, difference);
                    updated = true;
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                }
                break;
            }
            case "sheep-sheared": {
                if (!toolStats.config.getBoolean("enabled.sheep-sheared")) {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                if (container.has(toolStats.toolStatsKeys.getSheepSheared())) {
                    int value;
                    try {
                        value = Integer.parseInt((String) userValue);
                    } catch (NumberFormatException exception) {
                        player.sendMessage(Component.text("That is not a valid number.", NamedTextColor.RED));
                        return;
                    }
                    if (value < 0) {
                        player.sendMessage(Component.text("Number must be positive.", NamedTextColor.RED));
                        return;
                    }
                    Integer statValue = container.get(toolStats.toolStatsKeys.getSheepSheared(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    int difference = value - statValue;
                    editedItemMeta = toolStats.itemLore.updateSheepSheared(editedItem, difference);
                    updated = true;
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                }
                break;
            }
            case "flight-time": {
                if (!toolStats.config.getBoolean("enabled.flight-time")) {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                if (container.has(toolStats.toolStatsKeys.getFlightTime())) {
                    int value;
                    try {
                        value = Integer.parseInt((String) userValue);
                    } catch (NumberFormatException exception) {
                        player.sendMessage(Component.text("That is not a valid number.", NamedTextColor.RED));
                        return;
                    }
                    if (value < 0) {
                        player.sendMessage(Component.text("Number must be positive.", NamedTextColor.RED));
                        return;
                    }
                    Long statValue = container.get(toolStats.toolStatsKeys.getFlightTime(), PersistentDataType.LONG);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    long difference = value - statValue;
                    editedItemMeta = toolStats.itemLore.updateFlightTime(editedItem, difference);
                    updated = true;
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                }
                break;
            }
            case "fish-caught": {
                if (!toolStats.config.getBoolean("enabled.fish-caught")) {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                if (container.has(toolStats.toolStatsKeys.getFishCaught())) {
                    int value;
                    try {
                        value = Integer.parseInt((String) userValue);
                    } catch (NumberFormatException exception) {
                        player.sendMessage(Component.text("That is not a valid number.", NamedTextColor.RED));
                        return;
                    }
                    if (value < 0) {
                        player.sendMessage(Component.text("Number must be positive.", NamedTextColor.RED));
                        return;
                    }
                    Integer statValue = container.get(toolStats.toolStatsKeys.getFishCaught(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    int difference = value - statValue;
                    editedItemMeta = toolStats.itemLore.updateFishCaught(editedItem, difference);
                    updated = true;
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                }
                break;
            }
            case "wither-kills": {
                if (!toolStats.config.getBoolean("enabled.bosses-killed.wither")) {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                if (container.has(toolStats.toolStatsKeys.getWitherKills())) {
                    int value;
                    try {
                        value = Integer.parseInt((String) userValue);
                    } catch (NumberFormatException exception) {
                        player.sendMessage(Component.text("That is not a valid number.", NamedTextColor.RED));
                        return;
                    }
                    if (value < 0) {
                        player.sendMessage(Component.text("Number must be positive.", NamedTextColor.RED));
                        return;
                    }
                    Integer statValue = container.get(toolStats.toolStatsKeys.getWitherKills(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    int difference = value - statValue;
                    editedItemMeta = toolStats.itemLore.updateBossesKilled(editedItem, difference, "wither");
                    updated = true;
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                }
                break;
            }
            case "enderdragon-kills": {
                if (!toolStats.config.getBoolean("enabled.bosses-killed.enderdragon")) {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                if (container.has(toolStats.toolStatsKeys.getEnderDragonKills())) {
                    int value;
                    try {
                        value = Integer.parseInt((String) userValue);
                    } catch (NumberFormatException exception) {
                        player.sendMessage(Component.text("That is not a valid number.", NamedTextColor.RED));
                        return;
                    }
                    if (value < 0) {
                        player.sendMessage(Component.text("Number must be positive.", NamedTextColor.RED));
                        return;
                    }
                    Integer statValue = container.get(toolStats.toolStatsKeys.getEnderDragonKills(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    int difference = value - statValue;
                    editedItemMeta = toolStats.itemLore.updateBossesKilled(editedItem, difference, "enderdragon");
                    updated = true;
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                }
                break;
            }
            case "elderguardian-kills": {
                if (!toolStats.config.getBoolean("enabled.bosses-killed.elderguardian")) {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                if (container.has(toolStats.toolStatsKeys.getElderGuardianKills())) {
                    int value;
                    try {
                        value = Integer.parseInt((String) userValue);
                    } catch (NumberFormatException exception) {
                        player.sendMessage(Component.text("That is not a valid number.", NamedTextColor.RED));
                        return;
                    }
                    if (value < 0) {
                        player.sendMessage(Component.text("Number must be positive.", NamedTextColor.RED));
                        return;
                    }
                    Integer statValue = container.get(toolStats.toolStatsKeys.getElderGuardianKills(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    int difference = value - statValue;
                    editedItemMeta = toolStats.itemLore.updateBossesKilled(editedItem, difference, "elderguardian");
                    updated = true;
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                }
                break;
            }
            case "warden-kills": {
                if (!toolStats.config.getBoolean("enabled.bosses-killed.warden")) {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                if (container.has(toolStats.toolStatsKeys.getWardenKills())) {
                    int value;
                    try {
                        value = Integer.parseInt((String) userValue);
                    } catch (NumberFormatException exception) {
                        player.sendMessage(Component.text("That is not a valid number.", NamedTextColor.RED));
                        return;
                    }
                    if (value < 0) {
                        player.sendMessage(Component.text("Number must be positive.", NamedTextColor.RED));
                        return;
                    }
                    Integer statValue = container.get(toolStats.toolStatsKeys.getWardenKills(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    int difference = value - statValue;
                    editedItemMeta = toolStats.itemLore.updateBossesKilled(editedItem, difference, "warden");
                    updated = true;
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                }
                break;
            }
            case "critical-strikes": {
                if (!toolStats.config.getBoolean("enabled.critical-strikes")) {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                if (container.has(toolStats.toolStatsKeys.getCriticalStrikes())) {
                    int value;
                    try {
                        value = Integer.parseInt((String) userValue);
                    } catch (NumberFormatException exception) {
                        player.sendMessage(Component.text("That is not a valid number.", NamedTextColor.RED));
                        return;
                    }
                    if (value < 0) {
                        player.sendMessage(Component.text("Number must be positive.", NamedTextColor.RED));
                        return;
                    }
                    Integer statValue = container.get(toolStats.toolStatsKeys.getCriticalStrikes(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    int difference = value - statValue;
                    editedItemMeta = toolStats.itemLore.updateCriticalStrikes(editedItem, difference);
                    updated = true;
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                }
                break;
            }
            case "trident-throws": {
                if (!toolStats.config.getBoolean("enabled.trident-throws")) {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                if (container.has(toolStats.toolStatsKeys.getTridentThrows())) {
                    int value;
                    try {
                        value = Integer.parseInt((String) userValue);
                    } catch (NumberFormatException exception) {
                        player.sendMessage(Component.text("That is not a valid number.", NamedTextColor.RED));
                        return;
                    }
                    if (value < 0) {
                        player.sendMessage(Component.text("Number must be positive.", NamedTextColor.RED));
                        return;
                    }
                    Integer statValue = container.get(toolStats.toolStatsKeys.getTridentThrows(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    int difference = value - statValue;
                    editedItemMeta = toolStats.itemLore.updateTridentThrows(editedItem, difference);
                    updated = true;
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                }
                break;
            }
            case "logs-stripped": {
                if (!toolStats.config.getBoolean("enabled.logs-stripped")) {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                if (container.has(toolStats.toolStatsKeys.getLogsStripped())) {
                    int value;
                    try {
                        value = Integer.parseInt((String) userValue);
                    } catch (NumberFormatException exception) {
                        player.sendMessage(Component.text("That is not a valid number.", NamedTextColor.RED));
                        return;
                    }
                    if (value < 0) {
                        player.sendMessage(Component.text("Number must be positive.", NamedTextColor.RED));
                        return;
                    }
                    Integer statValue = container.get(toolStats.toolStatsKeys.getLogsStripped(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    int difference = value - statValue;
                    editedItemMeta = toolStats.itemLore.updateLogsStripped(editedItem, difference);
                    updated = true;
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                }
                break;
            }
            default: {
                player.sendMessage(Component.text("That is not a valid stat to update.", NamedTextColor.RED));
                return;
            }
        }

        if (updated) {
            editedItem.setItemMeta(editedItemMeta);
            player.getInventory().setItemInMainHand(editedItem);
            player.sendMessage(Component.text("Updated stat " + stat + " for held item!", NamedTextColor.GREEN));
        }
    }
}
