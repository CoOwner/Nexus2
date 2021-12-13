package com.hyzeria.hub.cosmetics.armor;

import com.hyzeria.hub.util.GameProfileUtil;
import rip.mine.spartan.util.ItemBuilder;
import lombok.Getter;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Getter
public enum ArmorOutfit {

    CHROMA("Chroma", Color.PURPLE, "outfits.chroma", true),
    DOG_SUIT("Dog", Color.fromRGB(201, 188, 169), "outfits.dog", false),
    HAMBURGER_SUIT("Hamburger", Color.fromRGB(243, 145, 44), "outfits.hamburger", false),
    PENGUIN_SUIT("Penguin", Color.fromRGB(255, 217, 204), "outfits.penguin", false),
    SQUIRREL_SUIT("Squirrel", Color.fromRGB(127, 116, 116), "outfits.squirrel", false),
    NINJA_TURTLE_SUIT("Ninja Turtle RED", Color.fromRGB(206, 31, 31), "outfits.ninja", false),
    NINJA_TURTLE_SUIT2("Ninja Turtle ORANGE", Color.fromRGB(183, 113, 6), "outfits.ninja", false),
    NINJA_TURTLE_SUIT3("Ninja Turtle PURPLE", Color.fromRGB(161, 14, 225), "outfits.ninja", false),
    NINJA_TURTLE_SUIT4("Ninja Turtle BLUE", Color.fromRGB(15, 93, 228), "outfits.ninja", false),
    DEADPOOL_SUIT("Deadpool", Color.fromRGB(233, 14, 14), "outfits.deadpool", false),
    PINK_PANTHER_SUIT("Pink Panther", Color.fromRGB(255, 0, 247), "outfits.pink_panther", false),
    SPONGEBOB_SUIT("Spongebob", Color.fromRGB(205, 255, 0), "outfits.spongebob", false),
    GARFIELD_SUIT("Garfield", Color.fromRGB(255, 179, 0), "outfits.garfield", false),
    FROG("Frog", Color.fromRGB(8, 215, 8), "outfits.frog", false);

    public static final List<Color> CHROMA_COMBINATIONS = new ArrayList<>();

    static {
        for(int r = 0; r < 100; r++) CHROMA_COMBINATIONS.add(Color.fromRGB(r * 255 / 100, 255, 0));
        for(int g = 100; g > 0; g--) CHROMA_COMBINATIONS.add(Color.fromRGB(255, g * 255 / 100, 0));
        for(int b = 0; b < 100; b++) CHROMA_COMBINATIONS.add(Color.fromRGB(255, 0, b * 255 / 100));
        for(int r = 100; r > 0; r--) CHROMA_COMBINATIONS.add(Color.fromRGB(r * 255 / 100, 0, 255));
        for(int g = 0; g < 100; g++) CHROMA_COMBINATIONS.add(Color.fromRGB(0, g * 255 / 100, 255));
        for(int b = 100; b > 0; b--) CHROMA_COMBINATIONS.add(Color.fromRGB(0, 255, b * 255 / 100));

        CHROMA_COMBINATIONS.add(Color.fromRGB(0, 255, 0));
    }

    private final ItemStack[] parts = new ItemStack[4];

    private final String name;
    private final Color color;
    private final String permission;
    private final boolean update;

    private int r, g, b, helper;
    private boolean reverse;
    private Runnable runnable;

    ArmorOutfit(String name, Color color, String permission, boolean update) {
        this.name = name;
        this.color = color;
        this.permission = permission;
        this.update = update;

        this.r = color.getRed();
        this.g = color.getGreen();
        this.b = color.getBlue();
    }

    public static ArmorOutfit getOutfit(String name) {
        return Arrays.stream(values())
                .filter(outfit -> outfit.name().equalsIgnoreCase(name))
                .findFirst().orElse(null);
    }

    public static void setup() {
        ArmorOutfit.CHROMA.runnable = () -> {
            ArmorOutfit outfit = ArmorOutfit.CHROMA;

            if(outfit.parts[0] == null) {
                outfit.parts[3] = ItemBuilder.of(Material.LEATHER_HELMET).color(outfit.color).build();
                outfit.parts[2] = ItemBuilder.of(Material.LEATHER_CHESTPLATE).color(outfit.color).build();
                outfit.parts[1] = ItemBuilder.of(Material.LEATHER_LEGGINGS).color(outfit.color).build();
                outfit.parts[0] = ItemBuilder.of(Material.LEATHER_BOOTS).color(outfit.color).build();
            }

            if (outfit.helper >= 600) {
                outfit.reverse = true;
            } else if (outfit.helper <= 0) {
                outfit.reverse = false;
            }

            if (outfit.reverse) {
                outfit.helper -= 2;
            } else {
                outfit.helper += 2;
            }

            Color color = CHROMA_COMBINATIONS.get(outfit.helper);

            if(color != null) {
                outfit.r = color.getRed();
                outfit.g = color.getGreen();
                outfit.b = color.getBlue();
            }
        };

        ArmorOutfit.DOG_SUIT.runnable = () -> {
            ArmorOutfit outfit = ArmorOutfit.DOG_SUIT;

            outfit.parts[3] = GameProfileUtil.getHead("DreamzyB");
            outfit.parts[2] = ItemBuilder.of(Material.LEATHER_CHESTPLATE).color(outfit.color).build();
            outfit.parts[1] = ItemBuilder.of(Material.LEATHER_LEGGINGS).color(outfit.color).build();
            outfit.parts[0] = ItemBuilder.of(Material.LEATHER_BOOTS).color(outfit.color).build();
        };

        ArmorOutfit.HAMBURGER_SUIT.runnable = () -> {
            ArmorOutfit outfit = ArmorOutfit.HAMBURGER_SUIT;

            outfit.parts[3] = GameProfileUtil.getHead("Bilsk");
            outfit.parts[2] = ItemBuilder.of(Material.LEATHER_CHESTPLATE).color(outfit.color).build();
            outfit.parts[1] = ItemBuilder.of(Material.LEATHER_LEGGINGS).color(outfit.color).build();
            outfit.parts[0] = ItemBuilder.of(Material.LEATHER_BOOTS).color(outfit.color).build();
        };

        ArmorOutfit.PENGUIN_SUIT.runnable = () -> {
            ArmorOutfit outfit = ArmorOutfit.PENGUIN_SUIT;

            outfit.parts[3] = GameProfileUtil.getHead("Penguin");
            outfit.parts[2] = ItemBuilder.of(Material.LEATHER_CHESTPLATE).color(outfit.color).build();
            outfit.parts[1] = ItemBuilder.of(Material.LEATHER_LEGGINGS).color(outfit.color).build();
            outfit.parts[0] = ItemBuilder.of(Material.LEATHER_BOOTS).color(outfit.color).build();
        };

        ArmorOutfit.SQUIRREL_SUIT.runnable = () -> {
            ArmorOutfit outfit = ArmorOutfit.SQUIRREL_SUIT;

            outfit.parts[3] = GameProfileUtil.getHead("Charlie_Chipmunk");
            outfit.parts[2] = ItemBuilder.of(Material.LEATHER_CHESTPLATE).color(outfit.color).build();
            outfit.parts[1] = ItemBuilder.of(Material.LEATHER_LEGGINGS).color(outfit.color).build();
            outfit.parts[0] = ItemBuilder.of(Material.LEATHER_BOOTS).color(outfit.color).build();
        };

        ArmorOutfit.NINJA_TURTLE_SUIT.runnable = () -> {
            ArmorOutfit outfit = ArmorOutfit.NINJA_TURTLE_SUIT;

            outfit.parts[3] = GameProfileUtil.getHead("MojangLang");
            outfit.parts[2] = ItemBuilder.of(Material.LEATHER_CHESTPLATE).color(outfit.color).build();
            outfit.parts[1] = ItemBuilder.of(Material.LEATHER_LEGGINGS).color(outfit.color).build();
            outfit.parts[0] = ItemBuilder.of(Material.LEATHER_BOOTS).color(outfit.color).build();
        };

        ArmorOutfit.NINJA_TURTLE_SUIT2.runnable = () -> {
            ArmorOutfit outfit = ArmorOutfit.NINJA_TURTLE_SUIT2;

            outfit.parts[3] = GameProfileUtil.getHead("MojangLang");
            outfit.parts[2] = ItemBuilder.of(Material.LEATHER_CHESTPLATE).color(outfit.color).build();
            outfit.parts[1] = ItemBuilder.of(Material.LEATHER_LEGGINGS).color(outfit.color).build();
            outfit.parts[0] = ItemBuilder.of(Material.LEATHER_BOOTS).color(outfit.color).build();
        };

        ArmorOutfit.NINJA_TURTLE_SUIT3.runnable = () -> {
            ArmorOutfit outfit = ArmorOutfit.NINJA_TURTLE_SUIT3;

            outfit.parts[3] = GameProfileUtil.getHead("MojangLang");
            outfit.parts[2] = ItemBuilder.of(Material.LEATHER_CHESTPLATE).color(outfit.color).build();
            outfit.parts[1] = ItemBuilder.of(Material.LEATHER_LEGGINGS).color(outfit.color).build();
            outfit.parts[0] = ItemBuilder.of(Material.LEATHER_BOOTS).color(outfit.color).build();
        };

        ArmorOutfit.NINJA_TURTLE_SUIT4.runnable = () -> {
            ArmorOutfit outfit = ArmorOutfit.NINJA_TURTLE_SUIT4;

            outfit.parts[3] = GameProfileUtil.getHead("MojangLang");
            outfit.parts[2] = ItemBuilder.of(Material.LEATHER_CHESTPLATE).color(outfit.color).build();
            outfit.parts[1] = ItemBuilder.of(Material.LEATHER_LEGGINGS).color(outfit.color).build();
            outfit.parts[0] = ItemBuilder.of(Material.LEATHER_BOOTS).color(outfit.color).build();
        };

        ArmorOutfit.DEADPOOL_SUIT.runnable = () -> {
            ArmorOutfit outfit = ArmorOutfit.DEADPOOL_SUIT;

            outfit.parts[3] = GameProfileUtil.getHead("Jblakeeeeeeeeee");
            outfit.parts[2] = ItemBuilder.of(Material.LEATHER_CHESTPLATE).color(outfit.color).build();
            outfit.parts[1] = ItemBuilder.of(Material.LEATHER_LEGGINGS).color(outfit.color).build();
            outfit.parts[0] = ItemBuilder.of(Material.LEATHER_BOOTS).color(outfit.color).build();
        };

        ArmorOutfit.PINK_PANTHER_SUIT.runnable = () -> {
            ArmorOutfit outfit = ArmorOutfit.PINK_PANTHER_SUIT;

            outfit.parts[3] = GameProfileUtil.getHead("Dapexqk");
            outfit.parts[2] = ItemBuilder.of(Material.LEATHER_CHESTPLATE).color(outfit.color).build();
            outfit.parts[1] = ItemBuilder.of(Material.LEATHER_LEGGINGS).color(outfit.color).build();
            outfit.parts[0] = ItemBuilder.of(Material.LEATHER_BOOTS).color(outfit.color).build();
        };

        ArmorOutfit.SPONGEBOB_SUIT.runnable = () -> {
            ArmorOutfit outfit = ArmorOutfit.SPONGEBOB_SUIT;

            outfit.parts[3] = GameProfileUtil.getHead("GrosNounours555");
            outfit.parts[2] = ItemBuilder.of(Material.LEATHER_CHESTPLATE).color(outfit.color).build();
            outfit.parts[1] = ItemBuilder.of(Material.LEATHER_LEGGINGS).color(outfit.color).build();
            outfit.parts[0] = ItemBuilder.of(Material.LEATHER_BOOTS).color(outfit.color).build();
        };

        ArmorOutfit.GARFIELD_SUIT.runnable = () -> {
            ArmorOutfit outfit = ArmorOutfit.GARFIELD_SUIT;

            outfit.parts[3] = GameProfileUtil.getHead("MerakiisMagic");
            outfit.parts[2] = ItemBuilder.of(Material.LEATHER_CHESTPLATE).color(outfit.color).build();
            outfit.parts[1] = ItemBuilder.of(Material.LEATHER_LEGGINGS).color(outfit.color).build();
            outfit.parts[0] = ItemBuilder.of(Material.LEATHER_BOOTS).color(outfit.color).build();
        };

        ArmorOutfit.FROG.runnable = () -> {
            ArmorOutfit outfit = ArmorOutfit.FROG;

            outfit.parts[3] = GameProfileUtil.getHead("vMario");
            outfit.parts[2] = ItemBuilder.of(Material.LEATHER_CHESTPLATE).color(outfit.color).build();
            outfit.parts[1] = ItemBuilder.of(Material.LEATHER_LEGGINGS).color(outfit.color).build();
            outfit.parts[0] = ItemBuilder.of(Material.LEATHER_BOOTS).color(outfit.color).build();
        };

        Arrays.stream(values())
                .map(ArmorOutfit::getRunnable)
                .forEach(Runnable::run);
    }
}
