package com.hyzeria.hub.cosmetics.particle.format.impl;

import com.hyzeria.hub.Hub;
import com.hyzeria.hub.cosmetics.particle.format.ParticleFormat;
import com.hyzeria.hub.cosmetics.particle.format.ParticleFormatType;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.UUID;

public class TrailFormat extends ParticleFormatType {

    public TrailFormat() {
        super(ParticleFormat.TRAIL);
    }

    @Override
    public void start(UUID uuid) {
        new BukkitRunnable() {

            final float offset = 0.0f;
            final float spread = 0.1f;
            final float speed = 0.01f;

            @Override
            public void run() {
                Player player = Bukkit.getPlayer(uuid);

                if(shouldCancel(player)) {
                    cancel();
                    return;
                }

                Hub.getInstance().getCosmeticManager().getCosmeticPlayer(player).getParticleType().getEffect()
                        .display(this.spread, this.spread, this.spread, this.speed, 1,
                                player.getLocation().clone().add(0, this.offset, 0), player);
            }
        }.runTaskTimerAsynchronously(Hub.getInstance(), 0L, 1L);
    }
}
