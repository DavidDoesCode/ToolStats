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

public class Version18 extends ConfigVersion {

    /**
     * Used for updating from version 17 to 18.
     *
     * @param toolStats ToolStats instance.
     */
    public Version18(ToolStats toolStats) {
        super(toolStats, 17, 18);
    }

    /**
     * Apply configuration changes for version 18.
     */
    @Override
    protected void applyChanges() {
        for (String key : toolStats.config.getConfigurationSection("tokens.data").getKeys(false)) {
            addConfigValue("tokens.data." + key + ".item-model.enabled", false);
            addConfigValue("tokens.data." + key + ".item-model.value", "minecraft:paper");
        }
    }
}
