package com.hyzeria.hub.cosmetics;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.hyzeria.hub.cosmetics.armor.menu.ArmorMenu;
import com.hyzeria.hub.cosmetics.particle.menu.ParticleMenu;
import com.hyzeria.hub.cosmetics.pet.menu.PetMenu;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import rip.mine.spartan.menu.Button;
import rip.mine.spartan.menu.Menu;

import java.util.List;
import java.util.Map;

public class CosmeticsMenu extends Menu {

    @Override
    public String getTitle(Player player) {
        return "Cosmetics";
    }

    @Override
    public Map<Integer, Button> getButtons(Player player) {
        Map<Integer, Button> buttons = Maps.newHashMap();

        buttons.put(11, new Button() {
            @Override
            public String getName(Player player) {
                return ChatColor.AQUA + "Outfits";
            }

            @Override
            public List<String> getDescription(Player player) {
                return ImmutableList.of(
                        "",
                        ChatColor.GRAY + "Change your armor design.",
                        ChatColor.GOLD + "Click to browse armor!"
                );
            }

            @Override
            public Material getMaterial(Player player) {
                return Material.LEATHER_CHESTPLATE;
            }

            @Override
            public void clicked(Player player, int slot, ClickType clickType) {
                new ArmorMenu().openMenu(player);
            }
        });

        buttons.put(13, new Button() {
            @Override
            public String getName(Player player) {
                return ChatColor.AQUA + "Particles";
            }

            @Override
            public List<String> getDescription(Player player) {
                return ImmutableList.of(
                        ChatColor.GRAY + "A lot of different particles",
                        ChatColor.GRAY + "are spawning around you.",
                        "",
                        ChatColor.RED + ChatColor.BOLD.toString() + "WARNING!",
                        ChatColor.AQUA + "Make sure you have all",
                        ChatColor.AQUA + "particle settings enabled!",
                        "",
                        ChatColor.GOLD + "Click to browse particles."
                );
            }

            @Override
            public Material getMaterial(Player player) {
                return Material.BLAZE_POWDER;
            }

            @Override
            public void clicked(Player player, int slot, ClickType clickType) {
                new ParticleMenu().openMenu(player);
            }
        });

        buttons.put(15, new Button() {
            @Override
            public String getName(Player player) {
                return ChatColor.AQUA + "Pets";
            }

            @Override
            public List<String> getDescription(Player player) {
                return ImmutableList.of(
                        ChatColor.GRAY + "A lot of pets",
                        ChatColor.GRAY + "are spawning around you.",
                        "",
                        ChatColor.RED + ChatColor.BOLD.toString() + "WARNING!",
                        ChatColor.AQUA + "Make sure you have all",
                        ChatColor.AQUA + "pets enabled!",
                        "",
                        ChatColor.GOLD + "Click to browse pets."
                );
            }

            @Override
            public Material getMaterial(Player player) {
                return Material.PORK;
            }

            @Override
            public void clicked(Player player, int slot, ClickType clickType) {
                new PetMenu().openMenu(player);
            }
        });

        return buttons;
    }

    @Override
    public boolean isPlaceholder() {
        return true;
    }

    @Override
    public boolean isUpdateAfterClick() {
        return true;
    }

//    @Override
    public int size(Player player) {
        return 28;
    }
}
