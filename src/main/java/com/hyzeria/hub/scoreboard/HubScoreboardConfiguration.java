package com.hyzeria.hub.scoreboard;

import com.hyzeria.hub.scoreboard.adapters.BannedScore;
import com.hyzeria.hub.scoreboard.adapters.ScoreAdapter;
import org.bukkit.entity.Player;
import rip.mine.spartan.scoreboard.ScoreboardConfiguration;
import rip.mine.spartan.scoreboard.TitleGetter;
import rip.mine.spartan.util.LinkedList;

/**
 * Created by DaddyDombo daddydombo@gmail.com on 9/18/2020.
 */
public final class HubScoreboardConfiguration {
    public static ScoreboardConfiguration create() {
        ScoreboardConfiguration configuration = new ScoreboardConfiguration();
//        if(ServerUtil.getServerName().contains("hub-restricted")) {
//            configuration.setTitleGetter(new TitleGetter("&6&lMineRIP &7⎜&fRestricted  "));
//        } else
            configuration.setTitleGetter(new TitleGetter("&6&lMineRIP  "));
        configuration.setScoreGetter(
                new MultiPlexingScoreGetter(new ScoreAdapter(),
                        new BannedScore() {
                            @Override
                            public void accept(Player player, LinkedList<String> strings) {

                            }
                        }));
        return configuration;
    }
}
