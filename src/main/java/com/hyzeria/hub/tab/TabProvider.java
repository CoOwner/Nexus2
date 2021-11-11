package com.hyzeria.hub.tab;

import com.avaje.ebean.validation.NotNull;
import com.google.common.collect.Lists;
import org.bukkit.ChatColor;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import rip.mine.pivot.player.PlayerData;
import rip.mine.spartan.tab.LayoutProvider;
import rip.mine.spartan.tab.TabLayout;

import java.text.DecimalFormat;
import java.util.List;
import java.util.stream.Collectors;

public class TabProvider implements LayoutProvider {

    public static DecimalFormat dc = new DecimalFormat("##,###");

    @NotNull
    @Override
    public TabLayout provide(Player player) {
        TabLayout layout = TabLayout.create(player);
        PlayerData data = PlayerData.getByUuid(player.getUniqueId());
        DecimalFormat dc = decimalFormat;
        /* Sorted Players (Based on Rank Display Order) */
        List<Player> sortedPlayers = Bukkit.getOnlinePlayers().stream()
                .filter(p -> !p.hasMetadata("invisible"))
                .collect(Collectors.toList());

//        sortedPlayers.sort(playerComparator);


            /* Tab Entries */

            /* Header Line */
//            layout.set(1, 0, ChatColor.GOLD.toString() + ChatColor.BOLD + "MineRIP Network");
//            layout.set(1, 0, ChatColor.LIGHT_PURPLE.toString() + ChatColor.BOLD + "Player Info");
//            layout.set(2, 0, ChatColor.YELLOW.toString() + ChatColor.BOLD + "Rank:" + data.getDisplayRank().getColor() + data.getDisplayRank().getName());
//            layout.set(3, 0, ChatColor.YELLOW.toString() + ChatColor.BOLD + "Coins: " + data.getCoins() + "&e⛃"); //THIS MAYBE WILL CAUSE ISSUE


            /* Left Column */
//            layout.set(0, 4, "&7 ");
//            layout.set(0, 5, "&bKills: &f" + dc.format(profile.getKills()));
            layout.set(0, 3, "&eStore: &f");
            layout.set(0, 4, "&dbuy.mine.rip");
//            layout.set(0, 8, "&2Rating: &f" + dc.format(profile.getElo()));

            /* Middle Column */

                layout.set(1, 0, ChatColor.GOLD.toString() + ChatColor.BOLD + "MineRIP Network");
                layout.set(1, 3, ChatColor.LIGHT_PURPLE.toString() + ChatColor.BOLD + "Player Info");
                layout.set(1, 4, ChatColor.YELLOW.toString() + ChatColor.BOLD + "Rank: " + data.getDisplayRank().getColor() + data.getDisplayRank().getName());
                layout.set(1, 5, ChatColor.YELLOW.toString() + ChatColor.BOLD + "Coins: " + ChatColor.LIGHT_PURPLE + data.getCoins() + ChatColor.GRAY + "⛃");



            int x = 0;
            int y = 10;

            for (Player players : sortedPlayers) {
                if (x == 3) {
                    x = 0;
                    y = y + 1;
                }

                if (y == 17) {
                    break;
                }

                x++;
            }

            /* Footer Row */
            layout.set(2, 3, "&eDiscord");
            layout.set(2, 4, "&ddiscord.mine.rip");
//            layout.set(2, 19, "&7store.mine.rip");
//        if(layout.is18()) {
//            layout.set(3, 7, ChatColor.DARK_RED.toString() + ChatColor.BOLD + "Warning!");
//            layout.set(3, 8, ChatColor.WHITE + "Connect with");
//            layout.set(3, 9, ChatColor.WHITE + "1.7 for the");
//            layout.set(3, 10, ChatColor.WHITE + "optimal playing");
//            layout.set(3, 11, ChatColor.WHITE + "performance.");
//        }
        return layout;
    }
    public static DecimalFormat decimalFormat = new DecimalFormat("##,###");

//    private final Comparator<? super Player> playerComparator = Comparator.comparingInt(o -> Falcon.getInstance().getProfileHandler().getProfile(o.getUniqueId()).get().getBestDisplayRank().getDisplayWeight());
}