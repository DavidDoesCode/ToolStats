package lol.hyper.toolstats.tools.config;

import lol.hyper.toolstats.ToolStats;
import lol.hyper.toolstats.tools.config.versions.*;

public class ConfigUpdater {

    private final ToolStats toolStats;

    public ConfigUpdater(ToolStats toolStats) {
        this.toolStats = toolStats;
    }

    public boolean updateConfig() {
        int version = toolStats.config.getInt("config-version");

        while (version < ToolStats.CONFIG_VERSION) {
            ConfigVersion migration = switch (version) {
                case 5 -> new Version6(toolStats);
                case 6 -> new Version7(toolStats);
                case 7 -> new Version8(toolStats);
                case 8 -> new Version9(toolStats);
                case 9 -> new Version10(toolStats);
                case 10 -> new Version11(toolStats);
                case 11 -> new Version12(toolStats);
                case 12 -> new Version13(toolStats);
                case 13 -> new Version14(toolStats);
                case 14 -> new Version15(toolStats);
                case 15 -> new Version16(toolStats);
                case 16 -> new Version17(toolStats);
                case 17 -> new Version18(toolStats);
                case 18 -> new Version19(toolStats);
                default -> null;
            };

            if (migration == null) {
                toolStats.logger.error("No configuration migration found for version {}!", version);
                return false;
            }

            if (!migration.update()) {
                toolStats.logger.error("Configuration migration from version {} failed!", version);
                return false;
            }

            version = toolStats.config.getInt("config-version");
        }

        return true;
    }
}