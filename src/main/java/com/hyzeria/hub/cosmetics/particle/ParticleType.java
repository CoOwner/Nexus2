package com.hyzeria.hub.cosmetics.particle;

import com.hyzeria.hub.cosmetics.particle.format.ParticleFormat;
import com.hyzeria.hub.util.ParticleEffect;
import lombok.Getter;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;

@Getter
public enum ParticleType {

    WATER_SPLASH("Water Splash", ParticleEffect.WATER_SPLASH, new ItemStack(Material.WATER_BUCKET)),
    ANGRY_VILLAGER("Angry Villager", ParticleEffect.VILLAGER_ANGRY, new ItemStack(Material.APPLE)),
    HAPPY_VILLAGER("Happy Villager", ParticleEffect.VILLAGER_HAPPY, new ItemStack(Material.APPLE)),
    HEART("Heart", ParticleEffect.HEART, new ItemStack(Material.APPLE)),
    FLAME("Flame", ParticleEffect.FLAME, new ItemStack(Material.APPLE)),
    DRIP_LAVA("Drip Lava", ParticleEffect.DRIP_LAVA, new ItemStack(Material.APPLE)),
    PORTAL("Portal", ParticleEffect.PORTAL, new ItemStack(Material.APPLE)),
    SNOWBALL("Snowball", ParticleEffect.SNOWBALL, new ItemStack(Material.APPLE)),
    REDSTONE("Redstone", ParticleEffect.REDSTONE, new ItemStack(Material.APPLE), ParticleFormat.CHROMA),
    SLIME("Slime", ParticleEffect.SLIME, new ItemStack(Material.APPLE)),
    SMOKE("Smoke", ParticleEffect.SMOKE_NORMAL, new ItemStack(Material.APPLE)),
    SPARK("Spark", ParticleEffect.FIREWORKS_SPARK, new ItemStack(Material.APPLE)),
    EXPLOSION("Explosion", ParticleEffect.EXPLOSION_NORMAL, new ItemStack(Material.APPLE)),
    LARGE_EXPLOSION("Large Explosion", ParticleEffect.EXPLOSION_LARGE, new ItemStack(Material.APPLE)),
    FOOTSTEP("Footstep", ParticleEffect.FOOTSTEP, new ItemStack(Material.APPLE)),
    CLOUD("Cloud", ParticleEffect.CLOUD, new ItemStack(Material.APPLE)),
    ENCHANT("Enchant", ParticleEffect.ENCHANTMENT_TABLE, new ItemStack(Material.APPLE)),
    SPELL("Spell", ParticleEffect.SPELL_WITCH, new ItemStack(Material.APPLE)),
    AURA("Aura", ParticleEffect.TOWN_AURA, new ItemStack(Material.APPLE)),
    NOTE("Note", ParticleEffect.NOTE, new ItemStack(Material.APPLE));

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
