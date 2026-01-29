package fr.mynosci.groupTP;

import fr.mynosci.groupTP.commands.GroupTPCommand;
import fr.mynosci.groupTP.utils.ConfigManager;
import fr.mynosci.groupTP.utils.UserManager;
import fr.mynosci.groupTP.utils.thirdparty.worldguard.WorldGuardManager;
import org.bukkit.command.CommandExecutor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.Nullable;
import revxrsal.commands.Lamp;
import revxrsal.commands.bukkit.BukkitLamp;
import revxrsal.commands.bukkit.actor.BukkitCommandActor;

public final class GroupTP extends JavaPlugin implements Listener {

    /**
     *
     * Permets à un groupe de joueurs de se téléporter d'un endroit à un autre en même temps. Par exemple, pour un groupe de guildes ou une équipe de PvP, ça pourrait être super pratique.
     *
     * Ça pourrait aussi inclure des options pour définir des zones de téléportation spécifiques, comme des zones de guerre ou de ressources.
     */

    public static GroupTP instance;
    public static WorldGuardManager wgManager;
    public String prefix;
    public UserManager userManager;
    public ConfigManager confManager;

    public String getPrefix() {
        return prefix;
    }

    public static GroupTP getInstance() {
        return instance;
    }

    public static WorldGuardManager getWGManager() {
        return wgManager;
    }

    @EventHandler public void onJoin(PlayerJoinEvent event) { userManager.getUser(event.getPlayer()); }

    @Override
    public void onEnable() {
        saveDefaultConfig();
        confManager = new ConfigManager(getConfig());
        getLogger().info("GroupTP by mynosci enabled!");
        instance = this;
        if(getServer().getPluginManager().getPlugin("WorldGuard") == null || getServer().getPluginManager().getPlugin("WorldEdit") == null) {
            getLogger().info("Disabling WorldGuard integration because WorldGuard or WorldEdit is not installed.");
        } else {
             wgManager = new WorldGuardManager(this);
        }
        userManager = new UserManager();
        Lamp<BukkitCommandActor> lamp = BukkitLamp.builder(this).build();
        lamp.register(new GroupTPCommand());
        readConfig();
    }

    private void readConfig() {
        this.prefix = getConfig().getString("prefix");
        this.
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public ConfigManager getConfManager() {
    }
}
