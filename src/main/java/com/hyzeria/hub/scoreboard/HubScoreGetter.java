package com.hyzeria.hub.scoreboard;

import com.hyzeria.nucleus.Nucleus;
import com.hyzeria.nucleus.scoreboard.ScoreboardHandler;
import com.hyzeria.nucleus.scoreboard.config.ScoreboardConfiguration;
import com.hyzeria.nucleus.scoreboard.construct.ScoreGetter;
import com.hyzeria.nucleus.scoreboard.construct.TitleGetter;
import com.hyzeria.pivot.Pivot;
import com.hyzeria.pivot.profile.Profile;
import org.bukkit.entity.Player;

import java.util.LinkedList;

public class HubScoreGetter implements ScoreGetter {

    public static void init() {
        ScoreboardConfiguration configuration = new ScoreboardConfiguration();
        configuration.setScoreGetter(new HubScoreGetter());
        configuration.setTitleGetter(new TitleGetter("§6§lHyzeria"));

        Nucleus.getInstance().getScoreboardHandler().setConfiguration(new ScoreboardConfiguration());
    }

    @Override
    public String[] getScores(LinkedList<String> lines, Player player) {
        lines.add("§7§m--------------------");
        lines.add("§9Players");
        lines.add("&f" + "§7/500");
        lines.add("§d");

        Profile profile = Pivot.getInstance().getProfileHandler().getCache().get(player.getUniqueId());

        lines.add("§9Rank§7: " + (profile != null ? profile.getActiveRank().getFancyName() : "§aDefault"));
        lines.add("§4");
        lines.add("§7§iwww.hyzeria.com");
        lines.add("§1§7§m--------------------");
        return null;
    }
}
