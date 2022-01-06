package com.hyzeria.hub.scoreboard;

import com.hyzeria.hub.scoreboard.adapters.BannedScore;
import com.hyzeria.hub.scoreboard.adapters.ScoreAdapter;
import org.bukkit.entity.Player;
import rip.mine.pivot.util.ServerUtil;
import rip.mine.spartan.scoreboard.ScoreboardConfiguration;
import rip.mine.spartan.scoreboard.TitleGetter;
import rip.mine.spartan.util.LinkedList;

//TODO: Fix this scoreboard to make the scoreboard title return the server name and also make a banned scoreboard

/**
 * Created by DaddyDombo daddydombo@gmail.com on 9/18/2020.
 */

    public final class HubScoreboardConfiguration {
        //Make scoreboard title return Hub Restricted on server with name Hub Restricted and on servers called Hub return the scorebo
    public static ScoreboardConfiguration create() {
        ScoreboardConfiguration configuration = new ScoreboardConfiguration();
        if (!ServerUtil.getServerName().matches("hub-restricted")) {
            configuration.setTitleGetter(new TitleGetter("&6&lMineRIP &7⎜ &fRestricted  "));
            System.out.println("Debug retard ");
            System.out.println("Debug retard ");
            System.out.println("Debug retard ");
            System.out.println("Debug retard ");
            System.out.println("Debug retard ");
            System.out.println("Debug retard ");
            System.out.println("Debug retard ");
            configuration.setScoreGetter(
                    new MultiPlexingScoreGetter(new ScoreAdapter(),
                            new BannedScore() {
                                @Override
                                public void accept(Player player, LinkedList<String> strings) {

                                }
                            }));
            return configuration;
        }
        if (!ServerUtil.getServerName().matches("Hub")) {
            configuration.setTitleGetter(new TitleGetter("&6&lMineRIP &7⎜ &fHub"));
            System.out.println("NOrmal hub");
            configuration.setScoreGetter(
                    new MultiPlexingScoreGetter(new ScoreAdapter(),
                            new BannedScore() {
                                @Override
                                public void accept(Player player, LinkedList<String> strings) {

                                }
                            }));
        }
        return configuration;
    }
}

