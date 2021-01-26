package com.hyzeria.hub.scoreboard;

import com.hyzeria.hub.Hub;
import com.hyzeria.nucleus.Nucleus;
import com.hyzeria.nucleus.scoreboard.ScoreboardHandler;
import com.hyzeria.nucleus.scoreboard.config.ScoreboardConfiguration;
import com.hyzeria.nucleus.scoreboard.construct.ScoreGetter;
import com.hyzeria.nucleus.scoreboard.construct.TitleGetter;
import com.hyzeria.pivot.Pivot;
import com.hyzeria.pivot.PivotConstants;
import com.hyzeria.pivot.profile.Profile;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.LinkedList;

public class HubScoreGetter implements ScoreGetter {

    public static void init() {
        ScoreboardConfiguration configuration = new ScoreboardConfiguration();
        configuration.setScoreGetter(new HubScoreGetter());
        configuration.setTitleGetter(new TitleGetter("&6&lHYZERIA " + ChatColor.GRAY + PivotConstants.ARROW + ChatColor.WHITE + " NEXUS"));

        Nucleus.getInstance().getScoreboardHandler().setConfiguration(configuration);
    }

    @Override
    public String[] getScores(LinkedList<String> lines, Player player) {
        Profile profile = Pivot.getInstance().getProfileHandler().getCache().get(player.getUniqueId());

        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        Date date = new Date();
        lines.add("&a&b&7&m------------------");
        lines.add("&7" + formatter.format(date));
        lines.add("");
        lines.add("&ePlayers: &b" + Hub.getInstance().getGlobalCount() + "/500");
        lines.add("");
        lines.add("&dYou:");
        lines.add(" &eRank: " + (profile != null ? profile.getActiveRank().getFancyName() : "§aMember"));
        lines.add("");
        lines.add("&7hyzeria.com");
        lines.add("&e&b&7&m------------------");
        return null;
    }
}
