package com.hyzeria.hub.cosmetics.particle;

import com.hyzeria.hub.util.ParticleEffect;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.function.BiConsumer;

@Getter
@RequiredArgsConstructor
public enum ParticleFormat {

    TRAIL("Trail", (player, effect) -> effect.display(0, 0, 0, 0, 1, player.getLocation(), 256)),
    SPIRAL("Spiral", (player, effect) -> {
        Location loc = player.getLocation().clone();

        int radius = 2;
        for(double y = 0; y <= 50; y += 0.05) {
            double x = radius * Math.cos(y);
            double z = radius * Math.sin(y);

            loc.setX((float) (loc.getX() + x));
            loc.setY((float) (loc.getY() + y));
            loc.setZ((float) (loc.getZ() + z));

            effect.display(0, 0, 0, 0, 1, loc, 256);
        }
    }),
    DOUBLE_SPIRAL("Double Spiral", (player, effect) -> {
        int degree = 0;
        degree = degree + 5;
        double radian1 = Math.toRadians(degree);
        double radian2 = Math.toRadians(degree + 120);
        double radian3 = Math.toRadians(degree + 240);

        Location loc = player.getLocation().clone();
        loc.add(Math.cos(radian1) * 2, 0, Math.sin(radian1) * 2);
        effect.display(0, 0, 0, 0, 1, loc, 256);

        loc.subtract(Math.cos(radian1) * 2, 0, Math.sin(radian1) * 2);
        loc.add(Math.cos(radian2) * 2, 0, Math.sin(radian2) * 2);

        effect.display(0, 0, 0, 0, 1, loc, 256);

        loc.subtract(Math.cos(radian2) * 2, 0, Math.sin(radian2) * 2);
        loc.add(Math.cos(radian3) * 2, 0, Math.sin(radian3) * 2);

        effect.display(0, 0, 0, 0, 1, loc, 256);

        loc.subtract(Math.cos(radian3) * 2, 0, Math.sin(radian3) * 2);
    }),
    HALO("Halo", (player, effect) -> {
        Location location = player.getLocation().clone();
        double slice = 6.283185307179586 / 16;
        for (int i = 0; i < 16; ++i) {
            double angle = slice * i;
            double dx = 0.65 * Math.cos(angle);
            double dy = 1.5;
            double dz = 0.65 * Math.sin(angle);

            effect.display(0, 0, 0, 0, 1, location.add(dx, dy, dz), 256);
        }
    }),
    CHROMA("Chroma", null);

    private final String name;

    @Setter
    private BiConsumer<Player, ParticleEffect> effectBiConsumer;

    ParticleFormat(String name, BiConsumer<Player, ParticleEffect> effectBiConsumer) {
        this.name = name;
        this.effectBiConsumer = effectBiConsumer;
    }

    @Getter @Setter
    private int ticks;

    public ParticleFormat next() {
        return Arrays.stream(values())
                .filter(particle -> particle.ordinal() == this.ordinal() + 1)
                .findFirst().orElse(TRAIL);
    }

    public ParticleFormat previous() {
        return Arrays.stream(values())
                .filter(particle -> particle.ordinal() == this.ordinal() - 1)
                .findFirst().orElse(HALO);
    }

    public static ParticleFormat getFormat(String input) {
        return Arrays.stream(values())
                .filter(type -> type.name().equalsIgnoreCase(input))
                .findFirst().orElse(null);
    }
}
