package lol.hyper.toolstats.tools.config.versions;

import lol.hyper.toolstats.ToolStats;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;

public abstract class ConfigVersion {

    protected final ToolStats toolStats;

    protected final int fromVersion;
    protected final int toVersion;

    public ConfigVersion(ToolStats toolStats, int fromVersion, int toVersion) {
        this.toolStats = toolStats;
        this.fromVersion = fromVersion;
        this.toVersion = toVersion;
    }

    /**
     * Perform the config update.
     *
     * @return True if the update succeeded, false otherwise.
     */
    public final boolean update() {
        File configFile = new File(toolStats.getDataFolder(), "config.yml");
        File backupFile = new File(toolStats.getDataFolder(), "config-" + fromVersion + ".yml");

        // save the old config first
        try {
            toolStats.config.save(backupFile);
        } catch (IOException exception) {
            toolStats.logger.error("Unable to save config-{}.yml!", fromVersion, exception);
            return false;
        }

        toolStats.logger.info("Updating config.yml to version {}.", toVersion);

        try {
            applyChanges();
            toolStats.config.set("config-version", toVersion);
            toolStats.config.save(configFile);
        } catch (Exception exception) {
            toolStats.logger.error("Unable to update config.yml to version {}!", toVersion, exception);

            // something broke with the migration, so restore the old one
            try {
                YamlConfiguration backup = YamlConfiguration.loadConfiguration(backupFile);

                backup.save(configFile);
                toolStats.loadConfig();

                toolStats.logger.info("Restored config.yml from config-{}.yml.", fromVersion);
            } catch (Exception restoreException) {
                toolStats.logger.error("Unable to restore config.yml!", restoreException);
            }

            return false;
        }

        toolStats.config = YamlConfiguration.loadConfiguration(configFile);

        toolStats.logger.info(
                "Config has been updated to version {}. A copy of version {} has been saved as config-{}.yml",
                toVersion, fromVersion, fromVersion
        );

        return true;
    }

    /**
     * Apply changes specific to this config version.
     */
    protected abstract void applyChanges();

    /**
     * Add a configuration value and log the change.
     *
     * @param path Configuration path.
     * @param value Value to set.
     */
    protected void addConfigValue(String path, Object value) {
        toolStats.logger.info("Adding {} to config.yml.", path);
        toolStats.config.set(path, value);
    }
}