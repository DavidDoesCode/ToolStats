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
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class GiveTokenCommand {

    private final ToolStats toolStats;

    public GiveTokenCommand(ToolStats toolStats) {
        this.toolStats = toolStats;
    }

    /**
     * Gives a player a token.
     *
     * @param target    The player.
     * @param tokenType The token type.
     */
    public void give(Player target, String tokenType, int amount) {
        ItemStack token = toolStats.tokenData.createToken(tokenType);
        token.setAmount(amount);
        target.getInventory().addItem(token);
    }
}
