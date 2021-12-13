package com.hyzeria.hub.cosmetics.particle;

import com.hyzeria.hub.cosmetics.particle.format.ParticleFormat;
import com.hyzeria.hub.util.ParticleEffect;
import lombok.Getter;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;

@Getter
public enum ParticleType {

//    WATER_SPLASH("Water Splash", ParticleEffect.WATER_SPLASH, new ItemStack(Material.WATER_BUCKET)),
//    ANGRY_VILLAGER("Angry Villager", ParticleEffect.VILLAGER_ANGRY, new ItemStack(Material.COAL)),
//    HAPPY_VILLAGER("Happy Villager", ParticleEffect.VILLAGER_HAPPY, new ItemStack(Material.EMERALD)),
//    HEART("Heart", ParticleEffect.HEART, new ItemStack(Material.RED_ROSE)),
//    FLAME("Flame", ParticleEffect.FLAME, new ItemStack(Material.BLAZE_POWDER)),
//    DRIP_LAVA("Drip Lava", ParticleEffect.DRIP_LAVA, new ItemStack(Material.LAVA_BUCKET)),
//    PORTAL("Portal", ParticleEffect.PORTAL, new ItemStack(Material.OBSIDIAN)),
//    SNOWBALL("Snowball", ParticleEffect.SNOWBALL, new ItemStack(Material.SNOW_BALL)),
//    REDSTONE("Redstone", ParticleEffect.REDSTONE, new ItemStack(Material.REDSTONE), ParticleFormat.CHROMA),
//    SLIME("Slime", ParticleEffect.SLIME, new ItemStack(Material.SLIME_BALL)),
//    SMOKE("Smoke", ParticleEffect.SMOKE_NORMAL, new ItemStack(Material.EYE_OF_ENDER)),
//    SPARK("Spark", ParticleEffect.FIREWORKS_SPARK, new ItemStack(Material.NETHER_STAR)),
//    EXPLOSION("Explosion", ParticleEffect.EXPLOSION_NORMAL, new ItemStack(Material.TNT)),
//    LARGE_EXPLOSION("Large Explosion", ParticleEffect.EXPLOSION_LARGE, new ItemStack(Material.SULPHUR)),
//    FOOTSTEP("Footstep", ParticleEffect.FOOTSTEP, new ItemStack(Material.LEATHER_BOOTS)),
//    CLOUD("Cloud", ParticleEffect.CLOUD, new ItemStack(Material.WEB)),
//    ENCHANT("Enchant", ParticleEffect.ENCHANTMENT_TABLE, new ItemStack(Material.ENCHANTED_BOOK)),
//    SPELL("Spell", ParticleEffect.SPELL_WITCH, new ItemStack(Material.ENCHANTMENT_TABLE)),
//    AURA("Aura", ParticleEffect.TOWN_AURA, new ItemStack(Material.BOOK)),
//    NOTE("Note", ParticleEffect.NOTE, new ItemStack(Material.NOTE_BLOCK)); SECkk

    REDSTONE("Redstone Particle", ParticleEffect.REDSTONE, new ItemStack(Material.REDSTONE)),
    CHROMA("Chroma Particle", ParticleEffect.REDSTONE, new ItemStack(Material.GLOWSTONE_DUST), ParticleFormat.CHROMA),
    MUSIC("Music Particle", ParticleEffect.NOTE, new ItemStack(Material.RECORD_9)),
    CRITS(" Particle", ParticleEffect.CRIT, new ItemStack(Material.PUMPKIN_SEEDS)),
    LOVE(" Particle", ParticleEffect.HEART, new ItemStack(Material.RED_ROSE)),
    SPARK(" Particle", ParticleEffect.FIREWORKS_SPARK, new ItemStack(Material.NETHER_STAR)),
    WITCH_SPELL(" Particle", ParticleEffect.SPELL_WITCH, new ItemStack(Material.INK_SACK)),
    INSTANT_SPELL(" Particle", ParticleEffect.SPELL_INSTANT, new ItemStack(Material.SUGAR)),
    SPELL(" Particle", ParticleEffect.SPELL, new ItemStack(Material.POTION)),
    CLOUD(" Particle", ParticleEffect.CLOUD, new ItemStack(Material.BONE)),
    VILLAGER(" Particle", ParticleEffect.VILLAGER_ANGRY, new ItemStack(Material.INK_SACK)),
    DRIP_WATER("Drip Water Particle", ParticleEffect.DRIP_WATER, new ItemStack(Material.WATER_BUCKET)),
    DRIP_LAVA("Drip Lava Particle", ParticleEffect.DRIP_LAVA, new ItemStack(Material.LAVA_BUCKET)),
    FLAME("Flame", ParticleEffect.FLAME, new ItemStack(Material.BLAZE_POWDER));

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
