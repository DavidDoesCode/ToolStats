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

public class Version16 extends ConfigVersion {

    /**
     * Used for updating from version 15 to 16.
     *
     * @param toolStats ToolStats instance.
     */
    public Version16(ToolStats toolStats) {
        super(toolStats, 15, 16);
    }

    /**
     * Apply configuration changes for version 16.
     */
    @Override
    protected void applyChanges() {
        addConfigValue("enabled.crafted-on.shield", true);
        addConfigValue("enabled.crafted-by.shield", true);

        addConfigValue("enabled.traded-on.shield", true);
        addConfigValue("enabled.traded-by.shield", true);

        addConfigValue("enabled.looted-on.shield", true);
        addConfigValue("enabled.looted-by.shield", true);
    }
}
