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
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;

public class AddStatCommand {

    private final ToolStats toolStats;

    public AddStatCommand(ToolStats toolStats) {
        this.toolStats = toolStats;
    }

    /**
     * Add a stat to an item, setting it to zero.
     * @param stat The stat to add.
     * @param player The player running the command.
     */
    public void add(String stat, Player player) {
        PlayerInventory playerInventory = player.getInventory();
        ItemStack heldItem = playerInventory.getItemInMainHand();
        ItemMeta heldItemMeta = heldItem.getItemMeta();
        if (heldItemMeta == null) {
            return;
        }
        if (toolStats.itemChecker.checkTokens(heldItemMeta.getPersistentDataContainer(), stat)) {
            player.sendMessage(Component.text("This item already has this stat.", NamedTextColor.RED));
            return;
        }

        if (stat.equalsIgnoreCase("remove") || stat.equalsIgnoreCase("reset")) {
            player.sendMessage(Component.text("That is not a valid stat.", NamedTextColor.RED));
            return;
        }

        ItemStack newItem = toolStats.itemChecker.addToken(heldItem, stat);
        switch (stat) {
            case "crops-mined": {
                if (toolStats.config.getBoolean("enabled.crops-harvested")) {
                    newItem.setItemMeta(toolStats.itemLore.updateCropsMined(newItem, 0));
                } else {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "blocks-mined": {
                if (toolStats.configTools.checkConfig(newItem.getType(), "blocks-mined")) {
                    newItem.setItemMeta(toolStats.itemLore.updateBlocksMined(newItem, 0));
                } else {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "damage-taken": {
                if (toolStats.config.getBoolean("enabled.armor-damage")) {
                    newItem.setItemMeta(toolStats.itemLore.updateArmorDamage(newItem, 0.0, false));
                } else {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "damage-done": {
                if (toolStats.configTools.checkConfig(newItem.getType(), "damage-done")) {
                    newItem.setItemMeta(toolStats.itemLore.updateWeaponDamage(newItem, 0.0, false));
                } else {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "mob-kills": {
                if (toolStats.configTools.checkConfig(newItem.getType(), "mob-kills")) {
                    newItem.setItemMeta(toolStats.itemLore.updateMobKills(newItem, 0));
                } else {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "player-kills": {
                if (toolStats.configTools.checkConfig(newItem.getType(), "player-kills")) {
                    newItem.setItemMeta(toolStats.itemLore.updatePlayerKills(newItem, 0));
                } else {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "arrows-shot": {
                if (toolStats.config.getBoolean("enabled.arrows-shot")) {
                    newItem.setItemMeta(toolStats.itemLore.updateArrowsShot(newItem, 0));
                } else {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "sheep-sheared": {
                if (toolStats.config.getBoolean("enabled.sheep-sheared")) {
                    newItem.setItemMeta(toolStats.itemLore.updateSheepSheared(newItem, 0));
                } else {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "flight-time": {
                if (toolStats.config.getBoolean("enabled.flight-time")) {
                    newItem.setItemMeta(toolStats.itemLore.updateFlightTime(newItem, 0));
                } else {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "fish-caught": {
                if (toolStats.config.getBoolean("enabled.fish-caught")) {
                    newItem.setItemMeta(toolStats.itemLore.updateFishCaught(newItem, 0));
                } else {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "wither-kills": {
                if (toolStats.config.getBoolean("enabled.bosses-killed.wither")) {
                    newItem.setItemMeta(toolStats.itemLore.updateBossesKilled(newItem, 0, "wither"));
                } else {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "enderdragon-kills": {
                if (toolStats.config.getBoolean("enabled.bosses-killed.enderdragon")) {
                    newItem.setItemMeta(toolStats.itemLore.updateBossesKilled(newItem, 0, "enderdragon"));
                } else {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "elderguardian-kills": {
                if (toolStats.config.getBoolean("enabled.bosses-killed.elderguardian")) {
                    newItem.setItemMeta(toolStats.itemLore.updateBossesKilled(newItem, 0, "elderguardian"));
                } else {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "warden-kills": {
                if (toolStats.config.getBoolean("enabled.bosses-killed.warden")) {
                    newItem.setItemMeta(toolStats.itemLore.updateBossesKilled(newItem, 0, "warden"));
                } else {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "critical-strikes": {
                if (toolStats.config.getBoolean("enabled.critical-strikes")) {
                    newItem.setItemMeta(toolStats.itemLore.updateCriticalStrikes(newItem, 0));
                } else {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "trident-throws": {
                if (toolStats.config.getBoolean("enabled.trident-throws")) {
                    newItem.setItemMeta(toolStats.itemLore.updateTridentThrows(newItem, 0));
                } else {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                break;
            }
            case "logs-stripped": {
                if (toolStats.config.getBoolean("enabled.logs-stripped")) {
                    newItem.setItemMeta(toolStats.itemLore.updateLogsStripped(newItem, 0));
                } else {
                    player.sendMessage(Component.text("This stat is disabled.", NamedTextColor.RED));
                    return;
                }
                break;
            }
        }
        player.sendMessage(Component.text(stat + " has been added!", NamedTextColor.GREEN));
    }
}
