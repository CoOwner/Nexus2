package com.hyzeria.hub.cosmetics.armor;

import com.hyzeria.hub.util.GameProfileUtil;
import com.hyzeria.nucleus.util.ItemBuilder;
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
    PENGUIN_SUIT("Penguin", Color.fromRGB(255, 217, 204), "outfits.penguin", false);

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

        Arrays.stream(values())
                .map(ArmorOutfit::getRunnable)
                .forEach(Runnable::run);
    }
}
