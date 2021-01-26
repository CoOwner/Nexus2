package com.hyzeria.hub.cosmetics.armor.menu;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.hyzeria.hub.Hub;
import com.hyzeria.hub.cosmetics.CosmeticPlayer;
import com.hyzeria.hub.cosmetics.armor.ArmorOutfit;
import com.hyzeria.nucleus.menu.Button;
import com.hyzeria.nucleus.menu.pagination.PaginatedMenu;
import com.hyzeria.nucleus.util.ItemBuilder;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.Map;

public class ArmorsMenu extends PaginatedMenu {

    @Override
    public String getPrePaginatedTitle(Player player) {
        return "Outfits";
    }

    @Override
    public Map<Integer, Button> getAllPagesButtons(Player player) {
        Map<Integer, Button> buttons = Maps.newHashMap();

        int slot = 0;
        for(ArmorOutfit outfit : ArmorOutfit.values()) {
            buttons.put(slot++, new Button() {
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
                    return ItemBuilder.copyOf(outfit.getParts()[2].clone())
                            .name("&6" + outfit.getName())
                            .setLore(ImmutableList.of(
                                    "",
                                    player.hasPermission(outfit.getPermission()) ? "&aClick to select!" : "&cYou don't own this outfit!"
                            )).build();
                }

                @Override
                public void clicked(Player player, int slot, ClickType clickType) {
                    if(!player.hasPermission(outfit.getPermission())) {
                        player.sendMessage(ChatColor.RED + "You don't own this outfit!");
                        return;
                    }

                    CosmeticPlayer cosmeticPlayer = Hub.getInstance().getCosmeticManager().getCosmeticPlayer(player);

                    if(cosmeticPlayer.getArmorOutfit() == outfit) {
                        player.sendMessage(ChatColor.RED + outfit.getName() + " is already selected.");
                        return;
                    }

                    cosmeticPlayer.setArmorOutfit(outfit);
                    cosmeticPlayer.fillParts();

                    player.sendMessage(ChatColor.GREEN + "You've selected " + ChatColor.RESET + outfit.getName() + ChatColor.GREEN + " armor outfit.");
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

    @Override
    public boolean isAutoUpdate() {
        return true;
    }
}
