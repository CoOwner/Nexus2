package com.hyzeria.hub.cosmetics.particle;

import com.hyzeria.hub.cosmetics.particle.format.ParticleFormat;
import com.hyzeria.hub.util.ParticleEffect;
import lombok.Getter;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.material.Dye;
import org.bukkit.potion.PotionType;

import java.util.Arrays;

@Getter
public enum ParticleType {

    LOVE("Love Particle", ParticleEffect.HEART, new ItemStack(Material.RED_ROSE)),
    BROKEN_HEART("Heart Broken Particle", ParticleEffect.VILLAGER_ANGRY, new ItemStack(Material.DEAD_BUSH)),
    NOTE("Music Particle", ParticleEffect.NOTE, new ItemStack(Material.RECORD_9)),
    REDSTONE("Redstone Particle", ParticleEffect.REDSTONE, new ItemStack(Material.REDSTONE), ParticleFormat.CHROMA),
    CHROMA("Chroma Particle", ParticleEffect.REDSTONE, new ItemStack(Material.GLOWSTONE), ParticleFormat.CHROMA),
    HAPPY_VILLAGER("Crits Particle", ParticleEffect.VILLAGER_HAPPY, new ItemStack(Material.PUMPKIN_SEEDS)),
    SPARK("Spark Particle", ParticleEffect.FIREWORKS_SPARK, new ItemStack(Material.NETHER_STAR)),
    WITCH_SPELL("Witch Spell Particle", ParticleEffect.SPELL_WITCH, new ItemStack(Material.INK_SACK, DyeColor.PINK.getDyeData())),
    INSTANT_SPELL("Instant Spell Particle", ParticleEffect.SPELL_INSTANT, new ItemStack(Material.SUGAR)),
    SPELL("Spell Particle", ParticleEffect.SPELL, new ItemStack(Material.POTION, PotionType.SPEED.getDamageValue())),
    CLOUD_PARTICLE("Cloud Particle", ParticleEffect.CLOUD, new ItemStack(Material.INK_SACK, DyeColor.WHITE.getDyeData())),
    WATER_PARTICLE("Drip Water Particle", ParticleEffect.DRIP_WATER, new ItemStack(Material.WATER_BUCKET)),
    DripLAVA_PARTICLE("Drip Lava Particle", ParticleEffect.DRIP_LAVA, new ItemStack(Material.LAVA_BUCKET)),
    FLAME_PARTICLE("Flame Particle", ParticleEffect.FLAME, new ItemStack(Material.BLAZE_POWDER));


    private final String name;
    private final ParticleEffect effect;
    private final ItemStack item;
    private final ParticleFormat format;

    ParticleType(String name, ParticleEffect effect, ItemStack item) {
        this.name = name;
        this.effect = effect;
        this.item = item;
        this.format = null;
    }

    ParticleType(String name, ParticleEffect effect, ItemStack item, ParticleFormat format) {
        this.name = name;
        this.effect = effect;
        this.item = item;
        this.format = format;
    }

    public static ParticleType getType(String input) {
        return Arrays.stream(values())
                .filter(type -> type.name().equalsIgnoreCase(input))
                .findFirst().orElse(null);
    }

    public String getPermission() {
        return "particles." + this.name.toLowerCase();
    }
}
