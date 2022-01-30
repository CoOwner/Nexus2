package com.hyzeria.hub.tab;

import rip.mine.pivot.rank.Rank;
import rip.mine.pivot.server.ServerData;
import rip.mine.pivot.server.queue.Queue;
import rip.mine.pivot.util.ServerUtil;
import rip.mine.spartan.tab.LayoutProvider;
import rip.mine.spartan.tab.TabLayout;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import rip.mine.pivot.player.PlayerData;


public class TabProvider implements LayoutProvider {
    public TabProvider() {
    }

    public TabLayout provide(Player player) {
        TabLayout layout = TabLayout.create(player);
        PlayerData data = PlayerData.getByUuid(player.getUniqueId());
        Rank rank = data.getRank();
        Queue queue = Queue.getByName(String.valueOf(player.getUniqueId()));
        layout.set(1, 0, ChatColor.GOLD.toString() + ChatColor.BOLD + "MineRIP Network");
        layout.set(1, 1, ChatColor.GRAY + "mine.rip");
        layout.set(1, 4, ChatColor.GOLD + ChatColor.BOLD.toString() + "Network Info");
        layout.set(1, 5, ChatColor.GRAY + "Online: " + ChatColor.WHITE + ServerUtil.getGlobalOnline());
        layout.set(1, 6, ChatColor.GRAY + "Servers: " + ChatColor.WHITE + "2");
        layout.set(1, 7, ChatColor.GRAY + "Proxy: " + ChatColor.WHITE + ServerUtil.getRegion());
        layout.set(0, 5, ChatColor.GOLD + ChatColor.BOLD.toString() + "Servers");
        layout.set(0, 7, ChatColor.GRAY + "SoupPvP: " + ChatColor.WHITE + ServerData.getByName("SoupPvP").getOnlinePlayers());
        layout.set(2, 5, ChatColor.LIGHT_PURPLE.toString() + ChatColor.BOLD + "Player Info");
        layout.set(2, 6, ChatColor.GRAY + "Name: " + ChatColor.translateAlternateColorCodes('&', rank.getColor() + player.getName()));
        layout.set(2, 7, ChatColor.GRAY + "Rank: " + data.getDisplayRank().getColor() + data.getDisplayRank().getName());
        if (queue != null) {
            layout.set(2, 8, ChatColor.GRAY + "Queue: " + ChatColor.WHITE + queue.getName());
            layout.set(2, 9, ChatColor.GRAY + "Queue #: " + ChatColor.WHITE + queue.getPosition(player.getUniqueId()));
        } else {
            layout.set(2, 8, ChatColor.GRAY + "Queue: " + ChatColor.WHITE + "None");
        }

        layout.set(0, 19, ChatColor.YELLOW.toString() + ChatColor.BOLD + "buy.mine.rip");
        layout.set(1, 19, ChatColor.YELLOW.toString() + ChatColor.BOLD + "mine.rip");
        layout.set(2, 19, ChatColor.YELLOW.toString() + ChatColor.BOLD + "discord.mine.rip");
        return layout;
    }
}