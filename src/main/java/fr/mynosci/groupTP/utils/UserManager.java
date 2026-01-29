package fr.mynosci.groupTP.utils;

import org.bukkit.entity.Player;

import java.util.HashMap;

public class UserManager {

    public static HashMap<Player, User> users = new HashMap<>();

    public static User getUser(Player p) {
        if(!users.containsValue(p)) {
            User user = new User(p.getUniqueId().toString(), p.getName(), p);
            users.put(p, user);
        }
        return users.get(p);
    }

    public static void removeUser(Player p) {
        users.values().removeIf(player -> player.equals(p));
    }



}
