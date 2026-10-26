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

public class Version10 extends ConfigVersion{

    /**
     * Used for updating from version 9 to 10.
     *
     * @param toolStats ToolStats instance.
     */
    public Version10(ToolStats toolStats) {
        super(toolStats, 9, 10);
    }

    /**
     * Apply configuration changes for version 10.
     */
    @Override
    protected void applyChanges() {
        // Add missing values I forgot...
        addConfigValue("enabled.created-by.fishing-rod", true);
        addConfigValue("enabled.created-date.fishing-rod", true);
        addConfigValue("enabled.fished-tag.fishing-rod", true);
        addConfigValue("enabled.looted-tag.fishing-rod", true);
        addConfigValue("enabled.traded-tag.fishing-rod", true);
        addConfigValue("enabled.spawned-in.fishing-rod", true);

        addConfigValue("enabled.crops-harvested", true);
        addConfigValue("messages.crops-harvested", "&7Crops harvested: &8{crops}");
    }
}
