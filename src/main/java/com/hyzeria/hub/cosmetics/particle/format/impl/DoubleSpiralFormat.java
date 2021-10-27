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

public class DoubleSpiralFormat extends ParticleFormatType {

    public DoubleSpiralFormat() {
        super(ParticleFormat.DOUBLE_SPIRAL);
    }

    @Override
    public void start(UUID uuid) {
        new BukkitRunnable() {

            int step;

            final int maxStep = 32;

            @Override
            public void run() {
                Player player = Bukkit.getPlayer(uuid);

                if(shouldCancel(player)) {
                    cancel();
                    return;
                }

                this.step = (this.step + 1) % this.maxStep;

                Location location = player.getLocation().clone().add(0, 1, 0);

                List<Location> particles = Lists.newLinkedList();

                double ring1 = Math.PI / (this.maxStep / 2D) * this.step;
                double ring2 = Math.PI / (this.maxStep / 2D) * (((this.step + this.maxStep / 2D) % this.maxStep));

                particles.add(location.clone().add(MathL.cos(ring1), MathL.sin(ring1), MathL.sin(ring1)));
                particles.add(location.clone().add(MathL.cos(ring1 + Math.PI), MathL.sin(ring1), MathL.sin(ring1 + Math.PI)));
                particles.add(location.clone().add(MathL.cos(ring2), MathL.sin(ring2), MathL.sin(ring2)));
                particles.add(location.clone().add(MathL.cos(ring2 + Math.PI), MathL.sin(ring2), MathL.sin(ring2 + Math.PI)));

                CosmeticPlayer cosmeticPlayer = Hub.getInstance().getCosmeticManager().getCosmeticPlayer(player);

                particles.forEach(particle ->
                        cosmeticPlayer.getParticleType().getEffect().display(0, 0, 0, 0, 1, particle, player));
            }
        }.runTaskTimerAsynchronously(Hub.getInstance(), 0L, 1L);
    }
}
