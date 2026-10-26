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

import java.util.List;
import java.util.Map;

public class RemoveCommand {

    private final ToolStats toolStats;

    public RemoveCommand(ToolStats toolStats) {
        this.toolStats = toolStats;
    }

    /**
     * Handle remove subcommand.
     *
     * @param stat   The stat to remove.
     * @param player The player using the command.
     */
    public void remove(String stat, Player player) {
        ItemStack editedItem = player.getInventory().getItemInMainHand().clone();
        if (!toolStats.itemChecker.isValidItem(editedItem.getType())) {
            player.sendMessage(Component.text("This is not a valid item.", NamedTextColor.RED));
            return;
        }
        ItemMeta editedItemMeta = editedItem.getItemMeta();
        PersistentDataContainer container = editedItemMeta.getPersistentDataContainer();
        switch (stat) {
            case "crops-harvested": {
                if (container.has(toolStats.toolStatsKeys.getCropsHarvested())) {
                    Integer statValue = container.get(toolStats.toolStatsKeys.getCropsHarvested(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    String tokens = container.get(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING);
                    if (tokens == null) {
                        player.sendMessage(Component.text("Unable to get tokens from item.", NamedTextColor.RED));
                        return;
                    }
                    container.remove(toolStats.toolStatsKeys.getCropsHarvested());
                    List<String> newTokens = toolStats.itemChecker.removeToken(tokens, "crops-mined");
                    if (newTokens.isEmpty()) {
                        container.remove(toolStats.toolStatsKeys.getTokenApplied());
                    } else {
                        container.set(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING, String.join(",", newTokens));
                    }

                    Component oldLine = toolStats.configTools.formatLore("crops-harvested", "{crops}", toolStats.numberFormat.formatInt(statValue));
                    List<Component> newLore = toolStats.itemLore.removeLore(editedItemMeta.lore(), oldLine);
                    editedItemMeta.lore(newLore);
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "blocks-mined": {
                if (container.has(toolStats.toolStatsKeys.getBlocksMined())) {
                    Integer statValue = container.get(toolStats.toolStatsKeys.getBlocksMined(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    String tokens = container.get(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING);
                    if (tokens == null) {
                        player.sendMessage(Component.text("Unable to get tokens from item.", NamedTextColor.RED));
                        return;
                    }
                    container.remove(toolStats.toolStatsKeys.getBlocksMined());
                    List<String> newTokens = toolStats.itemChecker.removeToken(tokens, "blocks-mined");
                    if (newTokens.isEmpty()) {
                        container.remove(toolStats.toolStatsKeys.getTokenApplied());
                    } else {
                        container.set(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING, String.join(",", newTokens));
                    }

                    Component oldLine = toolStats.configTools.formatLore("blocks-mined", "{blocks}", toolStats.numberFormat.formatInt(statValue));
                    List<Component> newLore = toolStats.itemLore.removeLore(editedItemMeta.lore(), oldLine);
                    editedItemMeta.lore(newLore);
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "damage-taken": {
                if (container.has(toolStats.toolStatsKeys.getArmorDamage())) {
                    Double statValue = container.get(toolStats.toolStatsKeys.getArmorDamage(), PersistentDataType.DOUBLE);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    String tokens = container.get(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING);
                    if (tokens == null) {
                        player.sendMessage(Component.text("Unable to get tokens from item.", NamedTextColor.RED));
                        return;
                    }
                    container.remove(toolStats.toolStatsKeys.getArmorDamage());
                    List<String> newTokens = toolStats.itemChecker.removeToken(tokens, "damage-taken");
                    if (newTokens.isEmpty()) {
                        container.remove(toolStats.toolStatsKeys.getTokenApplied());
                    } else {
                        container.set(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING, String.join(",", newTokens));
                    }

                    Component oldLine = toolStats.configTools.formatLore("damage-taken", "{damage}", toolStats.numberFormat.formatDouble(statValue));
                    List<Component> newLore = toolStats.itemLore.removeLore(editedItemMeta.lore(), oldLine);
                    editedItemMeta.lore(newLore);
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "damage-done": {
                if (container.has(toolStats.toolStatsKeys.getDamageDone())) {
                    Double statValue = container.get(toolStats.toolStatsKeys.getDamageDone(), PersistentDataType.DOUBLE);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    String tokens = container.get(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING);
                    if (tokens == null) {
                        player.sendMessage(Component.text("Unable to get tokens from item.", NamedTextColor.RED));
                        return;
                    }
                    container.remove(toolStats.toolStatsKeys.getDamageDone());
                    List<String> newTokens = toolStats.itemChecker.removeToken(tokens, "damage-done");
                    if (newTokens.isEmpty()) {
                        container.remove(toolStats.toolStatsKeys.getTokenApplied());
                    } else {
                        container.set(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING, String.join(",", newTokens));
                    }

                    Component oldLine = toolStats.configTools.formatLore("damage-done", "{damage}", toolStats.numberFormat.formatDouble(statValue));
                    List<Component> newLore = toolStats.itemLore.removeLore(editedItemMeta.lore(), oldLine);
                    editedItemMeta.lore(newLore);
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "mob-kills": {
                if (container.has(toolStats.toolStatsKeys.getMobKills())) {
                    Integer statValue = container.get(toolStats.toolStatsKeys.getMobKills(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    String tokens = container.get(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING);
                    if (tokens == null) {
                        player.sendMessage(Component.text("Unable to get tokens from item.", NamedTextColor.RED));
                        return;
                    }
                    container.remove(toolStats.toolStatsKeys.getMobKills());
                    List<String> newTokens = toolStats.itemChecker.removeToken(tokens, "mob-kills");
                    if (newTokens.isEmpty()) {
                        container.remove(toolStats.toolStatsKeys.getTokenApplied());
                    } else {
                        container.set(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING, String.join(",", newTokens));
                    }

                    Component oldLine = toolStats.configTools.formatLore("kills.mob", "{kills}", toolStats.numberFormat.formatInt(statValue));
                    List<Component> newLore = toolStats.itemLore.removeLore(editedItemMeta.lore(), oldLine);
                    editedItemMeta.lore(newLore);
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "player-kills": {
                if (container.has(toolStats.toolStatsKeys.getPlayerKills())) {
                    Integer statValue = container.get(toolStats.toolStatsKeys.getPlayerKills(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    String tokens = container.get(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING);
                    if (tokens == null) {
                        player.sendMessage(Component.text("Unable to get tokens from item.", NamedTextColor.RED));
                        return;
                    }
                    container.remove(toolStats.toolStatsKeys.getPlayerKills());
                    List<String> newTokens = toolStats.itemChecker.removeToken(tokens, "player-kills");
                    if (newTokens.isEmpty()) {
                        container.remove(toolStats.toolStatsKeys.getTokenApplied());
                    } else {
                        container.set(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING, String.join(",", newTokens));
                    }

                    Component oldLine = toolStats.configTools.formatLore("kills.player", "{kills}", toolStats.numberFormat.formatInt(statValue));
                    List<Component> newLore = toolStats.itemLore.removeLore(editedItemMeta.lore(), oldLine);
                    editedItemMeta.lore(newLore);
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "sheep-sheared": {
                if (container.has(toolStats.toolStatsKeys.getSheepSheared())) {
                    Integer statValue = container.get(toolStats.toolStatsKeys.getSheepSheared(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    String tokens = container.get(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING);
                    if (tokens == null) {
                        player.sendMessage(Component.text("Unable to get tokens from item.", NamedTextColor.RED));
                        return;
                    }
                    container.remove(toolStats.toolStatsKeys.getSheepSheared());
                    List<String> newTokens = toolStats.itemChecker.removeToken(tokens, "sheep-sheared");
                    if (newTokens.isEmpty()) {
                        container.remove(toolStats.toolStatsKeys.getTokenApplied());
                    } else {
                        container.set(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING, String.join(",", newTokens));
                    }

                    Component oldLine = toolStats.configTools.formatLore("sheep-sheared", "{sheep}", toolStats.numberFormat.formatInt(statValue));
                    List<Component> newLore = toolStats.itemLore.removeLore(editedItemMeta.lore(), oldLine);
                    editedItemMeta.lore(newLore);
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "flight-time": {
                if (container.has(toolStats.toolStatsKeys.getFlightTime())) {
                    Long statValue = container.get(toolStats.toolStatsKeys.getFlightTime(), PersistentDataType.LONG);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    String tokens = container.get(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING);
                    if (tokens == null) {
                        player.sendMessage(Component.text("Unable to get tokens from item.", NamedTextColor.RED));
                        return;
                    }
                    container.remove(toolStats.toolStatsKeys.getFlightTime());
                    List<String> newTokens = toolStats.itemChecker.removeToken(tokens, "flight-time");
                    if (newTokens.isEmpty()) {
                        container.remove(toolStats.toolStatsKeys.getTokenApplied());
                    } else {
                        container.set(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING, String.join(",", newTokens));
                    }

                    Map<String, String> timeFormatted = toolStats.numberFormat.formatTime(statValue);
                    Component oldLine = toolStats.configTools.formatLoreMultiplePlaceholders("flight-time", timeFormatted);
                    List<Component> newLore = toolStats.itemLore.removeLore(editedItemMeta.lore(), oldLine);
                    editedItemMeta.lore(newLore);
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "fish-caught": {
                if (container.has(toolStats.toolStatsKeys.getFishCaught())) {
                    Integer statValue = container.get(toolStats.toolStatsKeys.getFishCaught(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    String tokens = container.get(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING);
                    if (tokens == null) {
                        player.sendMessage(Component.text("Unable to get tokens from item.", NamedTextColor.RED));
                        return;
                    }
                    container.remove(toolStats.toolStatsKeys.getFishCaught());
                    List<String> newTokens = toolStats.itemChecker.removeToken(tokens, "fish-caught");
                    if (newTokens.isEmpty()) {
                        container.remove(toolStats.toolStatsKeys.getTokenApplied());
                    } else {
                        container.set(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING, String.join(",", newTokens));
                    }

                    Component oldLine = toolStats.configTools.formatLore("fished.fish-caught", "{fish}", toolStats.numberFormat.formatInt(statValue));
                    List<Component> newLore = toolStats.itemLore.removeLore(editedItemMeta.lore(), oldLine);
                    editedItemMeta.lore(newLore);
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "wither-kills": {
                if (container.has(toolStats.toolStatsKeys.getWitherKills())) {
                    Integer statValue = container.get(toolStats.toolStatsKeys.getWitherKills(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    String tokens = container.get(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING);
                    if (tokens == null) {
                        player.sendMessage(Component.text("Unable to get tokens from item.", NamedTextColor.RED));
                        return;
                    }
                    container.remove(toolStats.toolStatsKeys.getWitherKills());
                    List<String> newTokens = toolStats.itemChecker.removeToken(tokens, "wither-kills");
                    if (newTokens.isEmpty()) {
                        container.remove(toolStats.toolStatsKeys.getTokenApplied());
                    } else {
                        container.set(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING, String.join(",", newTokens));
                    }

                    Component oldLine = toolStats.configTools.formatLore("bosses-killed.wither", "{kills}", toolStats.numberFormat.formatInt(statValue));
                    List<Component> newLore = toolStats.itemLore.removeLore(editedItemMeta.lore(), oldLine);
                    editedItemMeta.lore(newLore);
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "enderdragon-kills": {
                if (container.has(toolStats.toolStatsKeys.getEnderDragonKills())) {
                    Integer statValue = container.get(toolStats.toolStatsKeys.getEnderDragonKills(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    String tokens = container.get(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING);
                    if (tokens == null) {
                        player.sendMessage(Component.text("Unable to get tokens from item.", NamedTextColor.RED));
                        return;
                    }
                    container.remove(toolStats.toolStatsKeys.getEnderDragonKills());
                    List<String> newTokens = toolStats.itemChecker.removeToken(tokens, "enderdragon-kills");
                    if (newTokens.isEmpty()) {
                        container.remove(toolStats.toolStatsKeys.getTokenApplied());
                    } else {
                        container.set(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING, String.join(",", newTokens));
                    }

                    Component oldLine = toolStats.configTools.formatLore("bosses-killed.enderdragon", "{kills}", toolStats.numberFormat.formatInt(statValue));
                    List<Component> newLore = toolStats.itemLore.removeLore(editedItemMeta.lore(), oldLine);
                    editedItemMeta.lore(newLore);
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "elderguardian-kills": {
                if (container.has(toolStats.toolStatsKeys.getElderGuardianKills())) {
                    Integer statValue = container.get(toolStats.toolStatsKeys.getElderGuardianKills(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    String tokens = container.get(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING);
                    if (tokens == null) {
                        player.sendMessage(Component.text("Unable to get tokens from item.", NamedTextColor.RED));
                        return;
                    }
                    container.remove(toolStats.toolStatsKeys.getElderGuardianKills());
                    List<String> newTokens = toolStats.itemChecker.removeToken(tokens, "elderguardian-kills");
                    if (newTokens.isEmpty()) {
                        container.remove(toolStats.toolStatsKeys.getTokenApplied());
                    } else {
                        container.set(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING, String.join(",", newTokens));
                    }

                    Component oldLine = toolStats.configTools.formatLore("bosses-killed.elderguardian", "{kills}", toolStats.numberFormat.formatInt(statValue));
                    List<Component> newLore = toolStats.itemLore.removeLore(editedItemMeta.lore(), oldLine);
                    editedItemMeta.lore(newLore);
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "warden-kills": {
                if (container.has(toolStats.toolStatsKeys.getWardenKills())) {
                    Integer statValue = container.get(toolStats.toolStatsKeys.getWardenKills(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    String tokens = container.get(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING);
                    if (tokens == null) {
                        player.sendMessage(Component.text("Unable to get tokens from item.", NamedTextColor.RED));
                        return;
                    }
                    container.remove(toolStats.toolStatsKeys.getEnderDragonKills());
                    List<String> newTokens = toolStats.itemChecker.removeToken(tokens, "warden-kills");
                    if (newTokens.isEmpty()) {
                        container.remove(toolStats.toolStatsKeys.getTokenApplied());
                    } else {
                        container.set(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING, String.join(",", newTokens));
                    }

                    Component oldLine = toolStats.configTools.formatLore("bosses-killed.warden", "{kills}", toolStats.numberFormat.formatInt(statValue));
                    List<Component> newLore = toolStats.itemLore.removeLore(editedItemMeta.lore(), oldLine);
                    editedItemMeta.lore(newLore);
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "critical-strikes": {
                if (container.has(toolStats.toolStatsKeys.getCriticalStrikes())) {
                    Integer statValue = container.get(toolStats.toolStatsKeys.getCriticalStrikes(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    String tokens = container.get(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING);
                    if (tokens == null) {
                        player.sendMessage(Component.text("Unable to get tokens from item.", NamedTextColor.RED));
                        return;
                    }
                    container.remove(toolStats.toolStatsKeys.getCriticalStrikes());
                    List<String> newTokens = toolStats.itemChecker.removeToken(tokens, "critical-strikes");
                    if (newTokens.isEmpty()) {
                        container.remove(toolStats.toolStatsKeys.getTokenApplied());
                    } else {
                        container.set(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING, String.join(",", newTokens));
                    }

                    Component oldLine = toolStats.configTools.formatLore("critical-strikes", "{strikes}", toolStats.numberFormat.formatInt(statValue));
                    List<Component> newLore = toolStats.itemLore.removeLore(editedItemMeta.lore(), oldLine);
                    editedItemMeta.lore(newLore);
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "trident-throws": {
                if (container.has(toolStats.toolStatsKeys.getTridentThrows())) {
                    Integer statValue = container.get(toolStats.toolStatsKeys.getTridentThrows(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    String tokens = container.get(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING);
                    if (tokens == null) {
                        player.sendMessage(Component.text("Unable to get tokens from item.", NamedTextColor.RED));
                        return;
                    }
                    container.remove(toolStats.toolStatsKeys.getTridentThrows());
                    List<String> newTokens = toolStats.itemChecker.removeToken(tokens, "trident-throws");
                    if (newTokens.isEmpty()) {
                        container.remove(toolStats.toolStatsKeys.getTokenApplied());
                    } else {
                        container.set(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING, String.join(",", newTokens));
                    }

                    Component oldLine = toolStats.configTools.formatLore("trident-throws", "{times}", toolStats.numberFormat.formatInt(statValue));
                    List<Component> newLore = toolStats.itemLore.removeLore(editedItemMeta.lore(), oldLine);
                    editedItemMeta.lore(newLore);
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "logs-stripped": {
                if (container.has(toolStats.toolStatsKeys.getLogsStripped())) {
                    Integer statValue = container.get(toolStats.toolStatsKeys.getLogsStripped(), PersistentDataType.INTEGER);
                    if (statValue == null) {
                        player.sendMessage(Component.text("Unable to get stat from item.", NamedTextColor.RED));
                        return;
                    }
                    String tokens = container.get(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING);
                    if (tokens == null) {
                        player.sendMessage(Component.text("Unable to get tokens from item.", NamedTextColor.RED));
                        return;
                    }
                    container.remove(toolStats.toolStatsKeys.getLogsStripped());
                    List<String> newTokens = toolStats.itemChecker.removeToken(tokens, "logs-stripped");
                    if (newTokens.isEmpty()) {
                        container.remove(toolStats.toolStatsKeys.getTokenApplied());
                    } else {
                        container.set(toolStats.toolStatsKeys.getTokenApplied(), PersistentDataType.STRING, String.join(",", newTokens));
                    }

                    Component oldLine = toolStats.configTools.formatLore("logs-stripped", "{logs}", toolStats.numberFormat.formatInt(statValue));
                    List<Component> newLore = toolStats.itemLore.removeLore(editedItemMeta.lore(), oldLine);
                    editedItemMeta.lore(newLore);
                } else {
                    player.sendMessage(Component.text("This item does not have that stat.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            default: {
                player.sendMessage(Component.text("That is not a valid stat to update.", NamedTextColor.RED));
                return;
            }
        }
        editedItem.setItemMeta(editedItemMeta);
        player.getInventory().setItemInMainHand(editedItem);
        player.sendMessage(Component.text("Removed stat " + stat + " for held item!", NamedTextColor.GREEN));
    }
}
