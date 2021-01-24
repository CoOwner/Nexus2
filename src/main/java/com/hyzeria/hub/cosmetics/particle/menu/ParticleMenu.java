package com.hyzeria.hub.cosmetics.particle.menu;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.hyzeria.hub.Hub;
import com.hyzeria.hub.cosmetics.CosmeticPlayer;
import com.hyzeria.hub.cosmetics.CosmeticsMenu;
import com.hyzeria.hub.cosmetics.particle.ParticleFormat;
import com.hyzeria.hub.cosmetics.particle.ParticleType;
import com.hyzeria.hub.util.ParticleEffect;
import com.hyzeria.nucleus.menu.Button;
import com.hyzeria.nucleus.menu.Menu;
import com.hyzeria.nucleus.menu.buttons.BackButton;
import com.hyzeria.nucleus.util.ItemBuilder;
import org.apache.commons.lang.StringUtils;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.Map;

public class ParticleMenu extends Menu {

    @Override
    public String getTitle(Player player) {
        return "Particles";
    }

    @Override
    public Map<Integer, Button> getButtons(Player player) {
        Map<Integer, Button> buttons = Maps.newHashMap();
        buttons.put(0, new BackButton(new CosmeticsMenu()));

        CosmeticPlayer cosmeticPlayer = Hub.getInstance().getCosmeticManager().getCosmeticPlayer(player);

        int slot = 10;
        for(ParticleType type : ParticleType.values()) {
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
                    return ItemBuilder.copyOf(type.getItem().clone())
                            .name("&6" + type.getName())
                            .setLore(ImmutableList.of(
                                    "",
                                    player.hasPermission(type.getPermission()) ? "&aClick to select!" : "&cYou don't own this outfit!"
                            )).build();
                }

                @Override
                public void clicked(Player player, int slot, ClickType clickType) {
                    if(!player.hasPermission(type.getPermission())) {
                        player.sendMessage(ChatColor.RED + "You don't own this outfit!");
                        return;
                    }

                    CosmeticPlayer cosmeticPlayer = Hub.getInstance().getCosmeticManager().getCosmeticPlayer(player);

                    if(cosmeticPlayer.getParticleType() == type) {
                        player.sendMessage(ChatColor.RED + type.getName() + " is already selected.");
                        return;
                    }

                    cosmeticPlayer.setParticleType(type);
                    cosmeticPlayer.setParticleFormat(ParticleFormat.TRAIL);

                    player.sendMessage(ChatColor.GREEN + "You've selected " + ChatColor.RESET + type.getName() + ChatColor.GREEN + " particle.");
                }
            });

            slot += slot == 17 || slot == 26 || slot == 35 || slot == 44 || slot == 53 ? 3 : 1;
        }

        buttons.put(31, new Button() {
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
                ParticleFormat format = cosmeticPlayer.getParticleFormat();

                return ItemBuilder.of(Material.ITEM_FRAME)
                        .name("&aChange Format")
                        .setLore(ImmutableList.of(
                                "&7&m" + StringUtils.repeat("-", 30),
                                "&7Formats:",
                                (format == ParticleFormat.TRAIL ? "&9" : "&7") + "➜ &fTrail",
                                (format == ParticleFormat.SPIRAL ? "&9" : "&7") + "➜ &fSpiral",
                                (format == ParticleFormat.DOUBLE_SPIRAL ? "&9" : "&7") + "➜ &fDouble Spiral",
                                (format == ParticleFormat.HALO ? "&9" : "&7") + "➜ &fHalo",
                                (format == ParticleFormat.CHROMA ? "&9" : "&7") + "➜ &fChroma",
                                "&7Left-Click to select next format.",
                                "&7Right-Click to select previous format.",
                                "&eClick to change particles format.",
                                "&7&m" + StringUtils.repeat("-", 30)
                        )).build();
            }

            @Override
            public void clicked(Player player, int slot, ClickType clickType) {
                if(cosmeticPlayer.getParticleType() == null) {
                    player.sendMessage(ChatColor.RED + "Particle must be selected to change a format.");
                    return;
                }

                cosmeticPlayer.setParticleFormat(clickType.isLeftClick() ? cosmeticPlayer.getParticleFormat().next() : cosmeticPlayer.getParticleFormat().previous());
                player.sendMessage(ChatColor.GREEN + "You've changed particle format to " + ChatColor.RESET + cosmeticPlayer.getParticleFormat().getName() + ChatColor.GREEN + '!');
            }
        });

        return buttons;
    }

    @Override
    public boolean isUpdateAfterClick() {
        return true;
    }

    @Override
    public int size(Player player) {
        return 36;
    }
}
