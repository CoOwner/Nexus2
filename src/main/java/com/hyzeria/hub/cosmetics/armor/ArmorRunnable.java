package com.hyzeria.hub.cosmetics.armor;

import com.hyzeria.hub.Hub;
import com.hyzeria.hub.cosmetics.CosmeticPlayer;
import com.hyzeria.nucleus.util.ItemBuilder;
import org.bukkit.Color;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

import java.util.Arrays;

public class ArmorRunnable implements Runnable {

    private final Hub plugin;

    public ArmorRunnable(Hub plugin) {
        this.plugin = plugin;

        ArmorOutfit.setup();
    }

    @Override
    public void run() {
        Arrays.stream(ArmorOutfit.values())
                .filter(ArmorOutfit::isUpdate)
                .forEach(outfit -> {
                    outfit.getRunnable().run();

                    Color color = Color.fromRGB(outfit.getR(), outfit.getG(), outfit.getB());
                    Arrays.stream(outfit.getParts()).forEach(part -> ItemBuilder.copyOf(part).color(color));
                });

        this.plugin.getServer().getOnlinePlayers().forEach(player -> {
            CosmeticPlayer cosmeticPlayer = this.plugin.getCosmeticManager().getCosmeticPlayer(player);

            if(cosmeticPlayer != null && cosmeticPlayer.getArmorOutfit() != null) {
                ArmorOutfit type = cosmeticPlayer.getArmorOutfit();
                PlayerInventory inventory = player.getInventory();

                for(int index = 0; index < cosmeticPlayer.getParts().length; index++) {
                    ArmorPart part = cosmeticPlayer.getParts()[index];

                    if(!part.isValue()) {
                        inventory.setItem(inventory.getSize() + index, null);
                        continue;
                    }

                    ItemStack itemPart = type.getParts()[index];

                    if(part.isEnchanted()) {
                        itemPart = itemPart.clone();
                        ItemBuilder.copyOf(itemPart).enchant(Enchantment.DURABILITY, 1);
                    }

                    inventory.setItem(inventory.getSize() + index, itemPart);
                }

                player.updateInventory();
            }
        });
    }
}