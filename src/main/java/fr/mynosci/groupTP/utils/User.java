package fr.mynosci.groupTP.utils;

import fr.mynosci.groupTP.GroupTP;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class User {

    private String uuid;
    private String name;
    private Player p;

    public User(String uuid, String name, Player p) {
        this.uuid = uuid;
        this.name = name;
        this.p = p;
    }

    public String getUuid() {
        return uuid;
    }

    public String getName() {
        return name;
    }

    public void sendMessage(String message) {
        message = ChatColor.translateAlternateColorCodes('&', message);
        p.sendMessage(GroupTP.getInstance().getPrefix() + message);
    }
}
