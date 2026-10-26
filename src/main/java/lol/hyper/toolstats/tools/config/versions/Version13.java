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
import org.bukkit.configuration.ConfigurationSection;

public class Version13 extends ConfigVersion {

    /**
     * Used for updating from version 12 to 13.
     *
     * @param toolStats ToolStats instance.
     */
    public Version13(ToolStats toolStats) {
        super(toolStats, 12, 13);
    }

    /**
     * Apply configuration changes for version 13.
     */
    @Override
    protected void applyChanges() {
        ConfigurationSection tokens = toolStats.config.getConfigurationSection("tokens.data");

        if (tokens == null) {
            throw new IllegalStateException("Missing tokens.data configuration section!");
        }

        for (String key : tokens.getKeys(false)) {
            addConfigValue("tokens.data." + key + ".material", "PAPER");
            addConfigValue("tokens.data." + key + ".custom-model-data.enabled", false);
            addConfigValue("tokens.data." + key + ".custom-model-data.type", "float");
            addConfigValue("tokens.data." + key + ".custom-model-data.value", 1001);
        }
    }
}
