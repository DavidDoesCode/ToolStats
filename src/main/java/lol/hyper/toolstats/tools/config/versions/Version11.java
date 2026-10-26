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

public class Version11 extends ConfigVersion {

    /**
     * Used for updating from version 10 to 11.
     *
     * @param toolStats ToolStats instance.
     */
    public Version11(ToolStats toolStats) {
        super(toolStats, 10, 11);
    }

    /**
     * Apply configuration changes for version 11.
     */
    @Override
    protected void applyChanges() {
        // add new tokens
        addConfigValue("tokens.data.damage-done.title", "&7ToolStats: &8Damage Done Token");
        addConfigValue("tokens.data.damage-done.lore", List.of("&8Combine with a melee or ranged weapon in an anvil to track damage done."));
        addConfigValue("tokens.data.damage-done.levels", 1);

        addConfigValue("tokens.data.remove.title", "&7ToolStats: &8Remove Token");
        addConfigValue("tokens.data.remove.lore", List.of("&8Combine in an anvil with to REMOVE ALL stats and tokens for this item."));
        addConfigValue("tokens.data.remove.levels", 1);

        addConfigValue("messages.damage-done", "&7Damage done: &8{damage}");

        addConfigValue("enabled.damage-done.sword", true);
        addConfigValue("enabled.damage-done.axe", true);
        addConfigValue("enabled.damage-done.trident", true);
        addConfigValue("enabled.damage-done.bow", true);
        addConfigValue("enabled.damage-done.mace", true);

        String oldFlightTime = toolStats.config.getString("messages.flight-time");
        addConfigValue("messages.flight-time-old", oldFlightTime);
        addConfigValue("messages.flight-time", "&7Flight time: &8{years}y {months}m {days}d {hours}h {minutes}m {seconds}s");
    }
}