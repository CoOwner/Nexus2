package com.hyzeria.hub.cosmetics.particle.format.impl;

import com.google.common.collect.Lists;
import com.hyzeria.hub.Hub;
import com.hyzeria.hub.cosmetics.CosmeticPlayer;
import com.hyzeria.hub.cosmetics.particle.format.ParticleFormat;
import com.hyzeria.hub.cosmetics.particle.format.ParticleFormatType;
import com.hyzeria.hub.util.MathL;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.List;
import java.util.UUID;

public class HaloFormat extends ParticleFormatType {

    public HaloFormat() {
        super(ParticleFormat.HALO);
    }

    @Override
    public void start(UUID uuid) {
        new BukkitRunnable() {

            final int points = 16;
            final double radius = 0.65;
            final double playerOffset = 1.5;

            boolean skipNextSpawn = false;

            @Override
            public void run() {
                Player player = Bukkit.getPlayer(uuid);

                if(shouldCancel(player)) {
                    cancel();
                    return;
                }

                this.skipNextSpawn = !this.skipNextSpawn;

                if(this.skipNextSpawn) {
                    return;
                }

                Location location = player.getLocation().clone().add(0, 1, 0);

                List<Location> particles = Lists.newLinkedList();
                double slice = 2 * Math.PI / this.points;

                for(int i = 0; i < this.points; i++) {
                    double angle = slice * i;
                    double dx = this.radius * MathL.cos(angle);
                    double dz = this.radius * MathL.sin(angle);

                    particles.add(location.clone().add(dx, this.playerOffset, dz));
                }

                CosmeticPlayer cosmeticPlayer = Hub.getInstance().getCosmeticManager().getCosmeticPlayer(player);

                particles.forEach(particle ->
                        cosmeticPlayer.getParticleType().getEffect().display(0, 0, 0, 0, 1, particle, player));
            }
        }.runTaskTimerAsynchronously(Hub.getInstance(), 0L, 1L);
    }
}
