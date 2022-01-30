package com.hyzeria.hub.scoreboard.adapters;


import com.hyzeria.hub.Hub;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import rip.mine.pivot.Pivot;
import rip.mine.pivot.PivotConstants;
import rip.mine.pivot.cosmetics.booster.BoosterType;
import rip.mine.pivot.player.PlayerData;
import rip.mine.pivot.player.grant.Grant;
import rip.mine.pivot.player.punishment.Punishment;
import rip.mine.pivot.player.punishment.PunishmentType;
import rip.mine.pivot.server.queue.Queue;
import rip.mine.pivot.util.CC;
import rip.mine.pivot.util.StringUtil;
import rip.mine.pivot.util.TimeUtil;
import rip.mine.spartan.scoreboard.ScoreFunction;
import rip.mine.spartan.util.LinkedList;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.function.BiConsumer;


public class ScoreAdapter implements BiConsumer<Player, LinkedList<String>> {
    @Override
    public void accept(Player player, LinkedList<String> lines) {
        SimpleDateFormat formatter = new SimpleDateFormat("&8MM/dd/yyyy &7HH:mm");
        Date date = new Date();

        PlayerData data = PlayerData.getByUuid(player.getUniqueId());
        final Queue queue = Queue.getByName(String.valueOf(player.getUniqueId()));

//                getByPlayer(player.getUniqueId());

        Punishment ban = data.getActivePunishmentByType(PunishmentType.BAN);
        Punishment ipban = data.getActivePunishmentByType(PunishmentType.IP_BAN);
        Punishment mute = data.getActivePunishmentByType(PunishmentType.MUTE);

        if (data.getActivePunishmentByType(PunishmentType.BAN) != null) {
            lines.add("&4&b&7&m------------------");
            lines.add("&c&lBanned");
            lines.add("&cYou are banned from &6&lMineRIP");
            lines.add("&6Reason: " + CC.YELLOW + ban.getAddedReason());
            lines.add("&6ID: " + CC.YELLOW + "#"+  ban.getId());
//            lines.add("&6Ban expires in: " + CC.YELLOW + ban.getNiceDuration());
            lines.add("");
            lines.add("&3&b&7&m------------------");

        } else if (data.getActivePunishmentByType(PunishmentType.IP_BAN) != null) {
            lines.add("&a&1&7&m------------------");
            lines.add("&c&lBanned");
            lines.add("&cYou are banned from &6&lMineRIP");
            lines.add("&6Reason: " + CC.YELLOW + ipban.getAddedReason());
            lines.add("&6ID: " + CC.YELLOW + "#"+  ipban.getId());
//            lines.add("&6Ban expires in: " + CC.YELLOW + ban.getNiceDuration());
            lines.add("");
            lines.add("&6&b&7&m------------------");
        }  else {

            lines.add("&a&b&7&m------------------");
            lines.add("&7" + formatter.format(date));
            lines.add("");
            lines.add("&ePlayers: &b" + Hub.getInstance().getGlobalCount() + "&e/&b2,021");
            lines.add("");
            lines.add("&dYou:");
            if (Pivot.INSTANCE.getDisguiseManager().isDisguised(player.getUniqueId())) {
                lines.add(" &a&lDISGUISED &7(" +
                        data.getDisguiseRank().getColor() + data.getDisguiseName() /*+ " - " + data.getDisplayRank()*/ + "&7)");
            }
            lines.add(" &eRank: " + (data != null ? data.getDisplayRank().getColor() + data.getDisplayRank().getName() : "User"));
            if (!data.getGrant().isPermanent()) {
                lines.add(CC.GRAY + "(" + data.getGrant().getNiceDuration() + ")");
            }
            lines.add(" &6Coins: &f" + (data.getCoins()) + " &e⛃");

//        if (data.getPlaytimeGlobal() >= 10) { //preventing some weird bug just IN CASE to a new player :D
//            lines.add(" &9Playtime: &7(Global)");
//            lines.add(CC.RESET + StringUtil.getSexyTime((data.getPlaytimeGlobal())));
//        }

            lines.add("");
            if (queue != null) {
                lines.add(CC.B_GOLD + "Queued for:");
                lines.add(CC.PINK + queue.getName()
//                    getServerData().getName()
                );
                lines.add(CC.YELLOW + "Position: §f#" + queue.getPosition(player.getUniqueId()) + " of " + queue.getPlayers().size());
                lines.add("  ");
            }
            lines.add("&7mine.rip");
            lines.add("&e&b&7&m------------------");
            return;
        }
    }
}
