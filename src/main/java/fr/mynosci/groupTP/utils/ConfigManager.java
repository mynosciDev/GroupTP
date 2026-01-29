package fr.mynosci.groupTP.utils;


import org.bukkit.configuration.file.FileConfiguration;

public class ConfigManager {

    public String prefix;
    public String noPermission;
    public String onlyPlayer;
    public String reload;
    public String regionNotFound;
    public String teleported;

    public ConfigManager(FileConfiguration loader) {
        this.prefix = loader.getString("prefix");
        this.noPermission = loader.getString("messages.no-permission");
        this.onlyPlayer = loader.getString("messages.only-player");
        this.reload = loader.getString("messages.reload");
        this.regionNotFound = loader.getString("messages.region-not-found");
        this.teleported = loader.getString("messages.teleported");
    }

}
