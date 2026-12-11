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

public class Version8 extends ConfigVersion {

    /**
     * Used for updating from version 7 to 8.
     *
     * @param toolStats ToolStats instance.
     */
    public Version8(ToolStats toolStats) {
        super(toolStats, 7, 8);
    }

    /**
     * Apply configuration changes for version 8.
     */
    @Override
    protected void applyChanges() {
        addConfigValue("messages.mob.ZOMBIE", "Zombie");
        addConfigValue("enabled.created-by.mace", true);
        addConfigValue("enabled.created-date.mace", true);
        addConfigValue("enabled.player-kills.mace", true);
        addConfigValue("enabled.mob-kills.mace", true);
        addConfigValue("enabled.spawned-in-by.mace", true);
        addConfigValue("enabled.spawned-in-on.mace", true);

        toolStats.config.setComments("messages.mob", List.of("Set display name for mobs. See: https://hub.spigotmc.org/javadocs/bukkit/org/bukkit/entity/EntityType.html"));
    }
}
