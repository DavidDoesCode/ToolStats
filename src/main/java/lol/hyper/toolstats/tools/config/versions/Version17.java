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

public class Version17 extends ConfigVersion {

    /**
     * Used for updating from version 16 to 17.
     *
     * @param toolStats ToolStats instance.
     */
    public Version17(ToolStats toolStats) {
        super(toolStats, 16, 17);
    }

    /**
     * Apply configuration changes for version 17.
     */
    @Override
    protected void applyChanges() {
        addConfigValue("tokens.data.logs-stripped.title", "&7ToolStats: &8Logs Stripped Token");
        addConfigValue("tokens.data.logs-stripped.lore", List.of(
                "&8Combine with an axe in an anvil to track logs stripped.",
                "&8Uses &7{levels} &8level."
        ));
        addConfigValue("tokens.data.logs-stripped.levels", 1);
        addConfigValue("tokens.data.logs-stripped.material", "PAPER");

        addConfigValue("tokens.data.logs-stripped.custom-model-data.enabled", false);
        addConfigValue("tokens.data.logs-stripped.custom-model-data.type", "float");
        addConfigValue("tokens.data.logs-stripped.custom-model-data.value", 1001);

        addConfigValue("enabled.logs-stripped", true);

        addConfigValue("messages.logs-stripped", "&7Logs stripped: &8{logs}");
    }
}
