package com.hyzeria.hub.scoreboard;

import com.hyzeria.hub.scoreboard.adapters.BannedScore;
import com.hyzeria.hub.scoreboard.adapters.ScoreAdapter;
import rip.mine.spartan.scoreboard.ScoreboardConfiguration;
import rip.mine.spartan.scoreboard.TitleGetter;

/**
 * Created by DaddyDombo daddydombo@gmail.com on 9/18/2020.
 */
public final class HubScoreboardConfiguration {
    public static ScoreboardConfiguration create() {
        ScoreboardConfiguration configuration = new ScoreboardConfiguration();
        configuration.setTitleGetter(new TitleGetter("&6&lMineRIP"));
        configuration.setScoreGetter(
                new MultiPlexingScoreGetter(new ScoreAdapter(),
                        new BannedScore()));
        return configuration;
    }
}
