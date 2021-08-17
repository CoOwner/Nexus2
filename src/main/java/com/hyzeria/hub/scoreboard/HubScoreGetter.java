package com.hyzeria.hub.scoreboard;

import com.hyzeria.hub.Hub;

import org.bukkit.entity.Player;
import rip.mine.falcon.Falcon;
import rip.mine.falcon.profile.Profile;
import rip.mine.spartan.Spartan;
import rip.mine.spartan.scoreboard.FrozenScoreboardHandler;
import rip.mine.spartan.scoreboard.ScoreGetter;
import rip.mine.spartan.scoreboard.ScoreboardConfiguration;
import rip.mine.spartan.scoreboard.TitleGetter;

import java.util.LinkedList;

public class HubScoreGetter implements ScoreGetter {

    public static void init() {
        ScoreboardConfiguration configuration = new ScoreboardConfiguration();
        configuration.setScoreGetter(new HubScoreGetter());
        configuration.setTitleGetter(new TitleGetter("§6§lHyzeria"));

        FrozenScoreboardHandler.setConfiguration(configuration);
    }

    @Override
    public String[] getScores(LinkedList<String> lines, Player player) {
        lines.add("§7§m--------------------");
        lines.add("§9Players");
        lines.add("&f" + Hub.getInstance().getGlobalCount() + "§7/500");
        lines.add("§d");

        Profile profile = Falcon.getInstance().getProfileHandler().getCache().get(player.getUniqueId());

        lines.add("§9Rank§7: " + (profile != null ? profile.getActiveRank().getFancyName() : "§aDefault"));
        lines.add("§4");
        lines.add("§7§iwww.hyzeria.com");
        lines.add("§1§7§m--------------------");
        return null;
    }
}
