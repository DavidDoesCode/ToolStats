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

public class Version6 extends ConfigVersion {

    /**
     * Used for updating from version 5 to 6.
     *
     * @param toolStats ToolStats instance.
     */
    public Version6(ToolStats toolStats) {
        super(toolStats, 5, 6);
    }

    /**
     * Apply configuration changes for version 6.
     */
    @Override
    protected void applyChanges() {
        addConfigValue("enabled.spawned-in.pickaxe", true);
        addConfigValue("enabled.spawned-in.sword", true);
        addConfigValue("enabled.spawned-in.shovel", true);
        addConfigValue("enabled.spawned-in.axe", true);
        addConfigValue("enabled.spawned-in.hoe", true);
        addConfigValue("enabled.spawned-in.fishing-rod", true);
        addConfigValue("enabled.spawned-in.shears", true);
        addConfigValue("enabled.spawned-in.bow", true);
        addConfigValue("enabled.spawned-in.armor", true);
        addConfigValue("messages.spawned-in.spawned-by", "&7Spawned in by: &8{player}");
        addConfigValue("messages.spawned-in.spawned-on", "&7Spawned on: &8{date}");
        addConfigValue("generate-hash-for-items", true);
        addConfigValue("enabled.arrows-shot", true);
        addConfigValue("messages.arrows-shot", "&7Arrows shot: &8{arrows}");

        toolStats.config.setComments("generate-hash-for-items", List.of(
                "When any tool is created, it will generate a hash for the item.",
                "This hash is not on the item lore, only stored in the NBT data.",
                "This has no use currently, but can be used for future features for dupe detection."
        ));

        toolStats.config.setComments("enabled.spawned-in", List.of(
                "Will show \"Spawned in by <player>\""
        ));
    }
}
