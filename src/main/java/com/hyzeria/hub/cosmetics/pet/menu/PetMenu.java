package com.hyzeria.hub.cosmetics.pet.menu;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.hyzeria.hub.Hub;
import com.hyzeria.hub.cosmetics.CosmeticPlayer;
import com.hyzeria.hub.cosmetics.CosmeticsMenu;
import com.hyzeria.hub.cosmetics.pet.Pet;
import rip.mine.pivot.PivotConstants;
import rip.mine.spartan.menu.Button;
import rip.mine.spartan.menu.Menu;
import rip.mine.spartan.menu.buttons.BackButton;
import rip.mine.spartan.util.ItemBuilder;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.Map;

public class PetMenu extends Menu {

    @Override
    public String getTitle(Player player) {
        return "Cosmetics " + PivotConstants.SPLITTER + " Pets";
    }

    @Override
    public Map<Integer, Button> getButtons(Player player) {
        Map<Integer, Button> buttons = Maps.newHashMap();
        buttons.put(0, new BackButton(new CosmeticsMenu()));

        CosmeticPlayer cosmeticPlayer = Hub.getInstance().getCosmeticManager().getCosmeticPlayer(player);

        int slot = 10;
        for(Pet pet : Hub.getInstance().getPetManager().getPets().values()) {
            buttons.put(slot, new Button() {
                @Override
                public String getName(Player player) {
                    return null;
                }

                @Override
                public List<String> getDescription(Player player) {
                    return null;
                }

                @Override
                public Material getMaterial(Player player) {
                    return null;
                }

                @Override
                public ItemStack getButtonItem(Player player) {
                    return ItemBuilder.of(Material.PAPER)
                            .name("&6" + pet.getDisplayName())
                            .setLore(ImmutableList.of(
                                    "",
                                    player.hasPermission(pet.getPermission()) ? "&aClick to select!" : "&cYou don't own this pet!"
                            )).build();
                }

                @Override
                public void clicked(Player player, int slot, ClickType clickType) {
                    if(!player.hasPermission(pet.getPermission())) {
                        player.sendMessage(ChatColor.RED + "You don't own this pet!");
                        return;
                    }

                    if(cosmeticPlayer.getActivePet() != null && cosmeticPlayer.getActivePet().getName().equals(pet.getName())) {
                        player.sendMessage(ChatColor.RED + pet.getDisplayName() + " is already selected.");
                        return;
                    }

                    Hub.getInstance().getPetManager().spawnPet(player, cosmeticPlayer, pet);

                    player.sendMessage(ChatColor.GREEN + "You've selected " + ChatColor.RESET + pet.getDisplayName() + ChatColor.GREEN + " pet.");
                }
            });

            slot += slot == 16 || slot == 25 || slot == 34 || slot == 43 || slot == 52 ? 3 : 1;
        }

        if(cosmeticPlayer.getActivePet() != null) {
            buttons.put(4, new Button() {
                @Override
                public String getName(Player player) {
                    return ChatColor.RED + ChatColor.BOLD.toString() + "Remove Current Particle";
                }

                @Override
                public List<String> getDescription(Player player) {
                    return null;
                }

                @Override
                public Material getMaterial(Player player) {
                    return Material.CAULDRON_ITEM;
                }

                @Override
                public void clicked(Player player, int slot, ClickType clickType) {
                    if(cosmeticPlayer.getActivePet() == null) {
                        player.sendMessage(ChatColor.RED + "You don't have any pet selected.");
                        return;
                    }

                    Hub.getInstance().getPetManager().despawnPet(player, cosmeticPlayer);

                    player.sendMessage(ChatColor.GREEN + "You've disabled your pet.");
                }
            });
        }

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
        return 27;
    }
}
