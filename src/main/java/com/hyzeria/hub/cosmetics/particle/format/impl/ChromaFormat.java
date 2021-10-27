package com.hyzeria.hub.cosmetics.particle.format.impl;

import com.google.common.collect.Lists;
import com.hyzeria.hub.Hub;
import com.hyzeria.hub.cosmetics.CosmeticPlayer;
import com.hyzeria.hub.cosmetics.particle.format.ParticleFormat;
import com.hyzeria.hub.cosmetics.particle.format.ParticleFormatType;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.List;
import java.util.UUID;

import static java.lang.Math.cos;
import static java.lang.Math.sin;

public class ChromaFormat extends ParticleFormatType {

    public ChromaFormat() {
        super(ParticleFormat.CHROMA);
    }

    @Override
    public void start(UUID uuid) {
        new BukkitRunnable() {

            int ticks = 0;

            @Override
            public void run() {
                Player player = Bukkit.getPlayer(uuid);

                if(shouldCancel(player)) {
                    cancel();
                    return;
                }

                if(this.ticks >= 32) {
                    this.ticks = -1;
                }

                this.ticks++;

                Location location = player.getLocation();
                double angle = (double) this.ticks * 0.19634954084;

                List<Location> particles = Lists.newLinkedList();
                for(double t = 0; t <= 2 * Math.PI; t += Math.PI / 16) {
                    for(double i = 0; i <= 1; i += 1) {
                        particles.add(location.clone().add(0.4 * (2 * Math.PI - t) * 0.5 * cos(t + angle + i * Math.PI), 0.5 * t, 0.4 * (2 * Math.PI - t) * 0.5 * sin(t + angle + i * Math.PI)));
                    }
                }

                CosmeticPlayer cosmeticPlayer = Hub.getInstance().getCosmeticManager().getCosmeticPlayer(player);

                particles.forEach(particle ->
                        cosmeticPlayer.getParticleType().getEffect().display(0, 0, 0, 0, 1, particle, player));
            }
        }.runTaskTimerAsynchronously(Hub.getInstance(), 0L, 1L);
    }
}
