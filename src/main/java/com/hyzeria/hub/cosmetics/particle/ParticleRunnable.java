package com.hyzeria.hub.cosmetics.particle;

import com.hyzeria.hub.Hub;
import com.hyzeria.hub.cosmetics.CosmeticPlayer;
import org.bukkit.Location;

import static java.lang.Math.cos;
import static java.lang.Math.sin;

public class ParticleRunnable implements Runnable {

    private final Hub plugin;

    public ParticleRunnable(Hub plugin) {
        this.plugin = plugin;

        ParticleFormat.CHROMA.setEffectBiConsumer((player, effect) -> {
            Location location = player.getLocation();
            double angle = (double) ParticleFormat.CHROMA.getTicks() * 0.19634954084;

            for (double t = 0; t <= 2 * Math.PI; t += Math.PI / 16) {
                for (double i = 0; i <= 1; i += 1) {
                    Location cone = location.clone().add(0.4 * (2 * Math.PI - t) * 0.5 * cos(t + angle + i * Math.PI), 0.5 * t, 0.4 * (2 * Math.PI - t) * 0.5 * sin(t + angle + i * Math.PI));

                    effect.display(0, 0, 0, 0, 1, cone, 256);
                }
            }
        });
    }

    @Override
    public void run() {
        ParticleFormat chroma = ParticleFormat.CHROMA;
        if(chroma.getTicks() >= 32) {
            chroma.setTicks(-1);
        }

        chroma.setTicks(chroma.getTicks() + 1);

        this.plugin.getServer().getOnlinePlayers().forEach(player -> {
            CosmeticPlayer cosmeticPlayer = this.plugin.getCosmeticManager().getCosmeticPlayer(player);

            if(cosmeticPlayer != null) {
                ParticleType type = cosmeticPlayer.getParticleType();
                ParticleFormat format = cosmeticPlayer.getParticleFormat();

                if(type != null && format != null) {
                    format.getEffectBiConsumer().accept(player, type.getEffect());
                }
            }
        });
    }
}
