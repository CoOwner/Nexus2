package com.hyzeria.hub.scoreboard;

import com.hyzeria.hub.scoreboard.adapters.BannedScore;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import rip.mine.pivot.player.PlayerData;
import rip.mine.spartan.scoreboard.ScoreGetter;
import rip.mine.spartan.util.LinkedList;

import java.util.function.BiConsumer;

public class MultiPlexingScoreGetter implements ScoreGetter {

    private final BiConsumer<Player, LinkedList<String>> scoreboard;

    MultiPlexingScoreGetter(BiConsumer<Player, LinkedList<String>> scoreboard, BannedScore bannedScore) {
        this.scoreboard = scoreboard;
    }

    @Override
    public void getScores(LinkedList<String> scores, Player player) {
        PlayerData data = PlayerData.getByUuid(player.getUniqueId());


        scoreboard.accept(player, scores);

        }

}
