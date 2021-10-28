package com.hyzeria.hub.scoreboard.adapters;


import com.hyzeria.hub.Hub;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import rip.mine.pivot.player.PlayerData;
import rip.mine.spartan.scoreboard.ScoreFunction;
import rip.mine.spartan.util.LinkedList;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.function.BiConsumer;

/**
 * Created by DaddyDombo daddydombo@gmail.com on 9/18/2020.
 */
public class ScoreAdapter implements BiConsumer<Player, LinkedList<String>> {
    @Override
    public void accept(Player player, LinkedList<String> lines) {
        SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
        Date date = new Date();

        PlayerData data = PlayerData.getByUuid(player.getUniqueId());
        lines.add("&a&b&7&m------------------");
        lines.add("&7" + formatter.format(date));
        lines.add("");
        lines.add("&ePlayers: &b" + Hub.getInstance().getGlobalCount() + "/500");
        lines.add("");
        lines.add("&dYou:");
        lines.add(" &eRank: " + (data != null ? data.getRank().getColor() + data.getRank().name() : "Member"));
        lines.add("");
        lines.add("&7mine.rip");
        lines.add("&e&b&7&m------------------");
        return;
    }
}
