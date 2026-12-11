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

public class Version7 extends ConfigVersion {

    /**
     * Used for updating from version 6 to 7.
     *
     * @param toolStats ToolStats instance.
     */
    public Version7(ToolStats toolStats) {
        super(toolStats, 6, 7);
    }

    /**
     * Apply configuration changes for version 7.
     */
    @Override
    protected void applyChanges() {
        addConfigValue("messages.flight-time", "&7Flight time: &8{time}");
        addConfigValue("enabled.flight-time", true);
    }
}
