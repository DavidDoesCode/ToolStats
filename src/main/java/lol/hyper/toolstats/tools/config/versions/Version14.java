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

public class Version14 extends ConfigVersion {

    /**
     * Used for updating from version 13 to 14.
     *
     * @param toolStats ToolStats instance.
     */
    public Version14(ToolStats toolStats) {
        super(toolStats, 13, 14);
    }

    /**
     * Apply configuration changes for version 14.
     */
    @Override
    protected void applyChanges() {
        // add spear to sections to be a toggle
        addConfigValue("enabled.crafted-by.spear", true);
        addConfigValue("enabled.crafted-on.spear", true);
        addConfigValue("enabled.looted-by.spear", true);
        addConfigValue("enabled.looted-on.spear", true);
        addConfigValue("enabled.damage-done.spear", true);
        addConfigValue("enabled.player-kills.spear", true);
        addConfigValue("enabled.mob-kills.spear", true);
        addConfigValue("enabled.spawned-in-by.spear", true);
        addConfigValue("enabled.spawned-in-on.spear", true);
    }
}
