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

import java.util.List;

public class Version19 extends ConfigVersion {

    /**
     * Used for updating from version 18 to 19.
     *
     * @param toolStats ToolStats instance.
     */
    public Version19(ToolStats toolStats) {
        super(toolStats, 18, 19);
    }

    @Override
    protected void applyChanges() {
        // elderguardian kills token
        addConfigValue("enabled.bosses-killed.elderguardian", true);
        addConfigValue("messages.bosses-killed.elderguardian", "&7Elder Guardians killed: &8{kills}");
        addConfigValue("tokens.data.elderguardian-kills.item-model.enabled", false);
        addConfigValue("tokens.data.elderguardian-kills.item-model.value", "minecraft:paper");
        addConfigValue("tokens.data.elderguardian-kills.title", "&7ToolStats: &8Elder Guardian Kills Token");
        addConfigValue("tokens.data.elderguardian-kills.lore", List.of(
                "&8Combine with a melee or ranged weapon in an anvil to track Elder Guardian kills.",
                "&8Uses &7{levels} &8level."
        ));
        addConfigValue("tokens.data.elderguardian-kills.levels", 1);
        addConfigValue("tokens.data.elderguardian-kills.material", "PAPER");
        addConfigValue("tokens.data.elderguardian-kills.custom-model-data.enabled", false);
        addConfigValue("tokens.data.elderguardian-kills.custom-model-data.type", "float");
        addConfigValue("tokens.data.elderguardian-kills.custom-model-data.value", 1001);

        // warden kills token
        addConfigValue("enabled.bosses-killed.warden", true);
        addConfigValue("messages.bosses-killed.warden", "&7Wardens killed: &8{kills}");
        addConfigValue("tokens.data.warden-kills.item-model.enabled", false);
        addConfigValue("tokens.data.warden-kills.item-model.value", "minecraft:paper");
        addConfigValue("tokens.data.warden-kills.title", "&7ToolStats: &8Warden Kills Token");
        addConfigValue("tokens.data.warden-kills.lore", List.of(
                "&8Combine with a melee or ranged weapon in an anvil to track Warden kills.",
                "&8Uses &7{levels} &8level."
        ));
        addConfigValue("tokens.data.warden-kills.levels", 1);
        addConfigValue("tokens.data.warden-kills.material", "PAPER");
        addConfigValue("tokens.data.warden-kills.custom-model-data.enabled", false);
        addConfigValue("tokens.data.warden-kills.custom-model-data.type", "float");
        addConfigValue("tokens.data.warden-kills.custom-model-data.value", 1001);

        addConfigValue("ignore-armorstand-damage", false);

        // the mobs section should be mob, so this is a fix to rename it
        ConfigurationSection oldMobs = toolStats.config.getConfigurationSection("messages.mobs");
        if (oldMobs != null) {
            for (String mob : oldMobs.getKeys(false)) {
                String newPath = "messages.mob." + mob;
                if (!toolStats.config.contains(newPath)) {
                    toolStats.config.set(newPath, oldMobs.get(mob));
                }
            }
            toolStats.config.set("messages.mobs", null);
        }
    }
}
