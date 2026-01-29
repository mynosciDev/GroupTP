package fr.mynosci.groupTP.commands;


import fr.mynosci.groupTP.GroupTP;
import fr.mynosci.groupTP.utils.ConfigManager;
import fr.mynosci.groupTP.utils.User;
import fr.mynosci.groupTP.utils.UserManager;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Default;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.annotation.Suggest;
import revxrsal.commands.bukkit.actor.BukkitCommandActor;

import static revxrsal.commands.bukkit.util.BukkitUtils.legacyColorize;

@Command({"grouptp", "gtp", "groupteleport", "gteleport", "groupteleportation"})
@Description("Base command for GroupTP plugin")
public class GroupTPCommand {

    @Command({"grouptp help","gtp help","groupteleport help","gteleport help","groupteleportation help"})
    public void onNoArgOrHelp(Player p) {
        User u = UserManager.getUser(p);
        ConfigManager cfg = GroupTP.getInstance().getConfManager();
        boolean isAdmin = p.hasPermission("grouptp.admin");
        if(isAdmin) {
            u.sendMessage("&7/grouptp reload &8- &fReload the config file.");
            u.sendMessage("&7/grouptp  &8- &fRegister ");
        } else {
            u.sendMessage(cfg.noPermission);
        }
    }

}
