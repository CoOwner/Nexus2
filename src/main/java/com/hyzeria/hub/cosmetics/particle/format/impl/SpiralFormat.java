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

public class SpiralFormat extends ParticleFormatType {

    public SpiralFormat() {
        super(ParticleFormat.SPIRAL);
    }

    @Override
    public void start(UUID uuid) {
        new BukkitRunnable() {

            int stepX = 0;

            final int particles = 12;
            final int particlesPerRotation = 90;
            final double radius = 0.8;

            @Override
            public void run() {
                Player player = Bukkit.getPlayer(uuid);

                if(shouldCancel(player)) {
                    cancel();
                    return;
                }

                this.stepX++;

                Location location = player.getLocation().clone().add(0, 1, 0);

                List<Location> particles = Lists.newLinkedList();
                for (double stepY = -60; stepY < 60; stepY += 120D / this.particles) {
                    double dx = -(MathL.cos(((this.stepX + stepY) / (double) this.particlesPerRotation) * Math.PI * 2)) * this.radius;
                    double dy = stepY / this.particlesPerRotation / 2D;
                    double dz = -(MathL.sin(((this.stepX + stepY) / (double) this.particlesPerRotation) * Math.PI * 2)) * this.radius;

                    particles.add(location.clone().add(dx, dy, dz));
                }

                CosmeticPlayer cosmeticPlayer = Hub.getInstance().getCosmeticManager().getCosmeticPlayer(player);

                particles.forEach(particle ->
                        cosmeticPlayer.getParticleType().getEffect().display(0, 0, 0, 0, 1, particle, player));
            }
        }.runTaskTimerAsynchronously(Hub.getInstance(), 0L, 1L);
    }
}
