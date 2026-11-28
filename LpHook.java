package me.settings;

import net.luckperms.api.LuckPerms;
import net.luckperms.api.model.user.User;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.RegisteredServiceProvider;

/** Достаёт префикс из LuckPerms. Этот класс загружается, только если LuckPerms установлен. */
final class LpHook {
    private LpHook() {}

    static String prefix(Player p) {
        RegisteredServiceProvider<LuckPerms> rsp = Bukkit.getServicesManager().getRegistration(LuckPerms.class);
        if (rsp == null) return null;
        User u = rsp.getProvider().getPlayerAdapter(Player.class).getUser(p);
        return u.getCachedData().getMetaData().getPrefix();
    }
}
