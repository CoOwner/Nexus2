package com.hyzeria.hub.cosmetics.particle.format;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.Arrays;

@Getter
@RequiredArgsConstructor
public enum ParticleFormat {

    TRAIL("Trail"),
    SPIRAL("Spiral"),
    DOUBLE_SPIRAL("Double Spiral"),
    HALO("Halo"),
    WINGS("Angel Wings"),
    CHROMA("Chroma");

    private final String name;

    @Setter
    private ParticleFormatType particleFormatType;

    public ParticleFormat next() {
        ParticleFormat format = Arrays.stream(values())
                .filter(particle -> particle.ordinal() == this.ordinal() + 1)
                .findFirst().orElse(TRAIL);

        return format == CHROMA ? TRAIL : format;
    }

    public ParticleFormat previous() {
        ParticleFormat format = Arrays.stream(values())
                .filter(particle -> particle.ordinal() == this.ordinal() - 1)
                .findFirst().orElse(HALO);

        return format == CHROMA ? HALO : format;
    }

    public static ParticleFormat getFormat(String input) {
        return Arrays.stream(values())
                .filter(type -> type.name().equalsIgnoreCase(input))
                .findFirst().orElse(null);
    }
}
