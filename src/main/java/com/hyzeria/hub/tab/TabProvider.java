/*
 * *
 *  * @author Bunni // Emily
 *  * @since 2/14/22, 12:17 PM
 *
 */

package com.hyzeria.hub.tab;

import io.github.nosequel.tab.shared.entry.TabElement;
import io.github.nosequel.tab.shared.entry.TabElementHandler;
import rip.mine.pivot.rank.Rank;
import rip.mine.pivot.server.ServerData;
import rip.mine.pivot.server.queue.Queue;
import rip.mine.pivot.util.CC;
import rip.mine.pivot.util.ServerUtil;
import rip.mine.spartan.tab.LayoutProvider;
import rip.mine.spartan.tab.TabLayout;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import rip.mine.pivot.player.PlayerData;

public class TabProvider implements TabElementHandler {

    /**
     * Get the tab element of a player
     *
     * @param player the player
     * @return the element
     * @see io.github.nosequel.tab.shared.entry.TabElementHandler#getElement(Player)
     */
    @Override
    public TabElement getElement(Player player) {
        final TabElement element = new TabElement();
        PlayerData data = PlayerData.getByUuid(player.getUniqueId());
        Rank rank = data.getRank();
        Queue queue = Queue.getByName(String.valueOf(player.getUniqueId()));
        element.add(1, 0, ChatColor.GOLD.toString() + ChatColor.BOLD + "MineRIP Network");
        element.add(1, 1, ChatColor.GRAY + "mine.rip");
        element.add(1, 4, ChatColor.GOLD + ChatColor.BOLD.toString() + "Network Info");
        element.add(1, 5, ChatColor.GRAY + "Online: " + ChatColor.WHITE + ServerUtil.getGlobalOnline());
        element.add(1, 6, ChatColor.GRAY + "Servers: " + ChatColor.WHITE + "2");
        element.add(1, 7, ChatColor.GRAY + "Proxy: " + ChatColor.WHITE + ServerUtil.getRegion());
        element.add(0, 5, ChatColor.GOLD + ChatColor.BOLD.toString() + "Servers");
        element.add(0, 7, ChatColor.GRAY + "SoupPvP: " + ChatColor.WHITE + ServerData.getByName("SoupPvP").getOnlinePlayers());
//        element.add(0, 8, ChatColor.GRAY + "BattleGrounds: " + ChatColor.WHITE + ServerData.getByName("BattleGrounds").getOnlinePlayers());
        element.add(2, 5, ChatColor.LIGHT_PURPLE.toString() + ChatColor.BOLD + "Player Info");
        element.add(2, 6, ChatColor.GRAY + "Name: " + ChatColor.translateAlternateColorCodes('&', rank.getColor() + player.getName()));
        element.add(2, 7, ChatColor.GRAY + "Rank: " + data.getDisplayRank().getColor() + data.getDisplayRank().getName());
        if (queue != null) {
            element.add(2, 8, ChatColor.GRAY + "Queue: " + ChatColor.WHITE + queue.getName());
            element.add(2, 9, ChatColor.GRAY + "Queue #: " + ChatColor.WHITE + queue.getPosition(player.getUniqueId()));
        } else {
            element.add(2, 8, ChatColor.GRAY + "Queue: " + ChatColor.WHITE + "None");
        }

        element.add(0, 19, ChatColor.YELLOW.toString() + ChatColor.BOLD + "buy.mine.rip");
        element.add(1, 19, ChatColor.YELLOW.toString() + ChatColor.BOLD + "mine.rip");
        element.add(2, 19, ChatColor.YELLOW.toString() + ChatColor.BOLD + "discord.mine.rip");
//        element.add(0, 3, ChatColor.DARK_AQUA + ChatColor.BOLD.toString() + "Store");
//        element.add(0, 4, ChatColor.GRAY + "store.hcspirit.net");
//        element.add(1, 0, ChatColor.DARK_AQUA + ChatColor.BOLD.toString() + "HCSpirit Network");
//
//        element.add(1, 3, ChatColor.DARK_AQUA + ChatColor.BOLD.toString() + "Player Info");
//        element.add(1, 4, ChatColor.GRAY + "Rank: " );
//        element.add(1, 5, ChatColor.GRAY + "Experience: " );
//
//        element.add(2, 3, ChatColor.DARK_AQUA + ChatColor.BOLD.toString() + "Discord");
//        element.add(2, 4, ChatColor.GRAY + "discord.hcspirit.net");

        return element;
    }
}