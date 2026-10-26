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

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Version15 extends ConfigVersion {

    /**
     * Used for updating from version 14 to 15.
     *
     * @param toolStats ToolStats instance.
     */
    public Version15(ToolStats toolStats) {
        super(toolStats, 14, 15);
    }

    /**
     * Apply configuration changes for version 15.
     */
    @Override
    protected void applyChanges() {
        // wither kills token
        addConfigValue("tokens.data.wither-kills.title", "&7ToolStats: &8Wither Kills Token");
        addConfigValue("tokens.data.wither-kills.lore", List.of(
                "&8Combine with a melee or ranged weapon in an anvil to track wither kills.",
                "&8Uses &7{levels} &8level."
        ));
        addConfigValue("tokens.data.wither-kills.levels", 1);
        addConfigValue("tokens.data.wither-kills.material", "PAPER");

        addConfigValue("tokens.data.wither-kills.custom-model-data.enabled", false);
        addConfigValue("tokens.data.wither-kills.custom-model-data.type", "float");
        addConfigValue("tokens.data.wither-kills.custom-model-data.value", 1001);

        // ender dragon kills token
        addConfigValue("tokens.data.enderdragon-kills.title", "&7ToolStats: &8Ender Dragon Kills Token");
        addConfigValue("tokens.data.enderdragon-kills.lore", List.of(
                "&8Combine with a melee or ranged weapon in an anvil to track Ender Dragon kills.",
                "&8Uses &7{levels} &8level."
        ));
        addConfigValue("tokens.data.enderdragon-kills.levels", 1);
        addConfigValue("tokens.data.enderdragon-kills.material", "PAPER");

        addConfigValue("tokens.data.enderdragon-kills.custom-model-data.enabled", false);
        addConfigValue("tokens.data.enderdragon-kills.custom-model-data.type", "float");
        addConfigValue("tokens.data.enderdragon-kills.custom-model-data.value", 1001);
        
        // critical strikes token
        addConfigValue("tokens.data.critical-strikes.title", "&7ToolStats: &8Critical Strikes Token");
        addConfigValue("tokens.data.critical-strikes.lore", List.of(
                "&8Combine with a melee or ranged weapon in an anvil to track critical strikes.",
                "&8Uses &7{levels} &8level."
        ));
        addConfigValue("tokens.data.critical-strikes.levels", 1);
        addConfigValue("tokens.data.critical-strikes.material", "PAPER");

        addConfigValue("tokens.data.critical-strikes.custom-model-data.enabled", false);
        addConfigValue("tokens.data.critical-strikes.custom-model-data.type", "float");
        addConfigValue("tokens.data.critical-strikes.custom-model-data.value", 1001);

        // trident throws token
        addConfigValue("tokens.data.trident-throws.title", "&7ToolStats: &8Trident Throws Token");
        addConfigValue("tokens.data.trident-throws.lore", List.of(
                "&8Combine with a trident in an anvil to track times thrown.",
                "&8Uses &7{levels} &8level."
        ));
        addConfigValue("tokens.data.trident-throws.levels", 1);
        addConfigValue("tokens.data.trident-throws.material", "PAPER");

        addConfigValue("tokens.data.trident-throws.custom-model-data.enabled", false);
        addConfigValue("tokens.data.trident-throws.custom-model-data.type", "float");
        addConfigValue("tokens.data.trident-throws.custom-model-data.value", 1001);

        // bosses-killed stuff
        addConfigValue("enabled.bosses-killed.wither", true);
        addConfigValue("enabled.bosses-killed.enderdragon", true);

        // critical strikes
        addConfigValue("enabled.critical-strikes", true);

        //trident throws
        addConfigValue("enabled.trident-throws", true);

        // default for new stats
        addConfigValue("messages.bosses-killed.wither", "&7Withers killed: &8{kills}");
        addConfigValue("messages.bosses-killed.enderdragon", "&7Ender Dragons killed: &8{kills}");
        addConfigValue("messages.critical-strikes", "&7Critical strikes: &8{strikes}");
        addConfigValue("messages.trident-throws", "&7Times thrown: &8{times}");

        // blacklist feature
        toolStats.logger.info("Adding new world-limit feature, which is disabled by default");
        addConfigValue("world-limit.enabled", false);
        addConfigValue("world-limit.mode", "blacklist");
        addConfigValue("world-limit.worlds", List.of("world_1", "world_2"));

        updateTokenLore();

        // these keys were old from different things in the past, so we just remove them
        toolStats.config.set("messages.flight-time-old", null);
        toolStats.config.set("messages.shift-click-warning", null);
    }

    private void updateTokenLore() {
        ConfigurationSection tokens = toolStats.config.getConfigurationSection("tokens.data");

        if (tokens == null) {
            throw new IllegalStateException("Missing tokens.data configuration section!");
        }

        String levelsLine = "&8Uses &7{levels} &8level.";

        for (String token : tokens.getKeys(false)) {
            String path = "tokens.data." + token + ".lore";

            if (!toolStats.config.isList(path)) {
                toolStats.logger.warn("Skipping invalid token lore at {}.", path);
                continue;
            }

            List<String> lore = new ArrayList<>(toolStats.config.getStringList(path));

            if (!lore.contains(levelsLine)) {
                lore.add(levelsLine);
                addConfigValue(path, lore);
            }
        }
    }
}
