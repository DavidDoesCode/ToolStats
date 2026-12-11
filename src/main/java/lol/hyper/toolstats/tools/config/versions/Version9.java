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

package lol.hyper.toolstats.tools.config.versions;

import lol.hyper.toolstats.ToolStats;

import java.util.List;

public class Version9 extends ConfigVersion {

    /**
     * Used for updating from version 8 to 9.
     *
     * @param toolStats ToolStats instance.
     */
    public Version9(ToolStats toolStats) {
        super(toolStats, 8, 9);
    }

    /**
     * Apply configuration changes for version 9.
     */
    @Override
    protected void applyChanges() {
        toolStats.logger.info("Adding new tokens configuration! Don't worry, this is disabled by default.");
        toolStats.logger.info("You can find more information here: https://docs.hyper.lol/plugins/toolstats/tokens/");
        // false by default so it doesn't break servers on updating
        addConfigValue("tokens.enabled", false);
        addConfigValue("tokens.craft-tokens", true);

        toolStats.config.setComments("tokens", List.of(
                "Use token system for tracking stats.",
                "See https://docs.hyper.lol/plugins/toolstats/tokens/"
        ));

        addToken("player-kills", "&7ToolStats: &8Player Kills Token", "&8Combine with a melee or ranged weapon in an anvil to track player kills.");
        addToken("mob-kills", "&7ToolStats: &8Mob Kills Token", "&8Combine with a melee or ranged weapon in an anvil to track mob kills.");
        addToken("blocks-mined", "&7ToolStats: &8Blocks Mined Token", "&8Combine with a pickaxe, axe, shovel, or shears in an anvil to track blocks mined.");
        addToken("crops-mined", "&7ToolStats: &8Crops Mined Token", "&8Combine with a hoe in an anvil to track crops broken.");
        addToken("fish-caught", "&7ToolStats: &8Fish Caught Token", "&8Combine with a fishing rod in an anvil to track fish caught.");
        addToken("sheep-sheared", "&7ToolStats: &8Sheep Sheared Token", "&8Combine with shears in an anvil to track sheep sheared.");
        addToken("damage-taken", "&7ToolStats: &8Damage Taken Token", "&8Combine with an armor piece in an anvil to track damage taken.");
        addToken("arrows-shot", "&7ToolStats: &8Arrows Shot Token", "&8Combine with a bow or crossbow in an anvil to track arrows shot.");
        addToken("flight-time", "&7ToolStats: &8Flight Time Token", "&8Combine with an elytra in an anvil to track flight time.");
        addToken("reset", "&7ToolStats: &8Reset Token", "&8Combine with an item in an anvil to reset ALL stats for that item. Tokens on this item stay.");
    }

    /**
     * Add a token to the configuration.
     *
     * @param tokenType The token type to add.
     * @param title     The title for the item.
     * @param lore      The lore of the item.
     */
    private void addToken(String tokenType, String title, String lore) {
        addConfigValue("tokens.data." + tokenType + ".title", title);
        addConfigValue("tokens.data." + tokenType + ".lore", List.of(lore));
        addConfigValue("tokens.data." + tokenType + ".levels", 1);
    }
}
