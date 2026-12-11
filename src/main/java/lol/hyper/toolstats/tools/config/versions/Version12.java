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

public class Version12 extends ConfigVersion {

    /**
     * Used for updating from version 11 to 12.
     *
     * @param toolStats ToolStats instance.
     */
    public Version12(ToolStats toolStats) {
        super(toolStats, 11, 12);
    }

    /**
     * Apply configuration changes for version 12.
     */
    @Override
    protected void applyChanges() {
        transfer("enabled.created-by", "enabled.crafted-by");
        transfer("enabled.created-date", "enabled.crafted-on");

        transfer("enabled.fished-tag", "enabled.fished-by");
        transfer("enabled.fished-tag", "enabled.fished-on");

        transfer("enabled.looted-tag", "enabled.looted-by");
        transfer("enabled.looted-tag", "enabled.looted-on");

        transfer("enabled.traded-tag", "enabled.traded-by");
        transfer("enabled.traded-tag", "enabled.traded-on");

        transfer("enabled.spawned-in", "enabled.spawned-in-by");
        transfer("enabled.spawned-in", "enabled.spawned-in-on");

        transfer("messages.created", "messages.crafted");

        addConfigValue("enabled.created-by", null);
        addConfigValue("enabled.created-date", null);
        addConfigValue("enabled.fished-tag", null);
        addConfigValue("enabled.looted-tag", null);
        addConfigValue("enabled.traded-tag", null);
        addConfigValue("enabled.spawned-in", null);
        
        boolean droppedBy = toolStats.config.getBoolean("enabled.dropped-by");
        addConfigValue("enabled.dropped-on", droppedBy);
        addConfigValue("messages.dropped-on", "&7Dropped on: &8{date}");


        // rename created to crafted here
        // copy the old ones first
        String craftedByMessage = toolStats.config.getString("messages.created.created-by");
        String craftedOnMessage = toolStats.config.getString("messages.created.created-on");

        addConfigValue("messages.created", null);
        addConfigValue("messages.crafted.created-by", null);
        addConfigValue("messages.crafted.created-on", null);

        addConfigValue("messages.crafted.crafted-by", craftedByMessage);
        addConfigValue("messages.crafted.crafted-on", craftedOnMessage);

        addConfigValue("normalize-time-creation", false);
        addConfigValue("allow-creative", false);
    }

    private void transfer(String oldSection, String newSection) {
        ConfigurationSection section = toolStats.config.getConfigurationSection(oldSection);

        if (section == null) {
            throw new IllegalStateException("Missing configuration section: " + oldSection);
        }

        for (String key : section.getKeys(true)) {
            if (section.isConfigurationSection(key)) {
                continue;
            }

            addConfigValue(newSection + "." + key, section.get(key));
        }
    }
}
