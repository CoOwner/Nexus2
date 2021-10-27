package com.hyzeria.hub.scoreboard.adapters;


import com.hyzeria.hub.Hub;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import rip.mine.pivot.player.PlayerData;
import rip.mine.spartan.scoreboard.ScoreFunction;
import rip.mine.spartan.util.LinkedList;

import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.Map;
import java.util.function.BiConsumer;

/**
 * Created by DaddyDombo daddydombo@gmail.com on 9/18/2020.
 */
public class ScoreAdapter implements BiConsumer<Player, LinkedList<String>> {
    @Override
    public void accept(Player player, LinkedList<String> lines) {
        lines.add("§7§m--------------------");
        lines.add("§6Players");
        lines.add("&f" + Hub.getInstance().getGlobalCount() + "§7/500");
        lines.add("§d");
        PlayerData data = PlayerData.getByUuid(player.getUniqueId());
        lines.add("§6Rank§7: " + (data != null ? data.getRankName() : "§aDefault"));
        lines.add("§4");
        lines.add("§7§iwww.mine.rip");
        lines.add("§1§7§m--------------------");
        return;
    }
}
