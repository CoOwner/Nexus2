package com.hyzeria.hub.listener;

import com.lunarclient.bukkitapi.LunarClientAPI;
import org.bukkit.event.player.PlayerQuitEvent;

import com.hyzeria.hub.Hub;
import rip.mine.pivot.Pivot;
import rip.mine.pivot.player.PlayerData;
import rip.mine.pivot.server.queue.Queue;
import rip.mine.pivot.util.CC;
//import me.joeleoli.portal.shared.queue.Queue;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.scheduler.BukkitScheduler;


import java.util.ArrayList;
import java.util.List;

public class ClientListener implements Listener {

    private static int number;

    public void updateNameTag(Player player) {
        for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            Bukkit.getServer().getScheduler().scheduleAsyncRepeatingTask(Hub.getInstance(), () -> LunarClientAPI.getInstance().overrideNametag(onlinePlayer, resetNameTag(onlinePlayer), player), 0L, 60L);
        }
    }

    public List<String> resetNameTag(Player player) {
        PlayerData data = PlayerData.getByUuid(player.getUniqueId());

        String nameTag =  data.getDisplayRank().getColor() + player.getName();
        List<String> tag = new ArrayList<>();
        Queue queue = Queue.getByName(String.valueOf(player.getUniqueId())
//                getByPlayer(player.getUniqueId()
        );

        if (player.hasPermission("pivot.staff")) {
            tag.add( CC.translate("&8[&6&lStaff&8]"));
        }


        if (queue != null) {
            tag.add(CC.translate("&c&lQueue&7► &6&l" + queue.getName() + "&8: &7&f#" + queue.getPosition(player.getUniqueId()) + " &6&l/ &f" + queue.getPlayers().size() ));
            System.out.println(player.getName() + " is in queue " + queue.getName());
        }
        tag.add(CC.translate(nameTag)
        );
        return tag;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        Bukkit.getServer().getScheduler().runTaskLater(Hub.getInstance(), () -> {
            this.updateNameTag(player);
        }, 20L);
    }

    @EventHandler
    public void onLeave(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        Bukkit.getServer().getScheduler().cancelTask(number);
    }
}