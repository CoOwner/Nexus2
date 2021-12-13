package com.hyzeria.hub.cosmetics.armor.menu;

import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.hyzeria.hub.Hub;
import com.hyzeria.hub.cosmetics.CosmeticPlayer;
import com.hyzeria.hub.cosmetics.armor.ArmorOutfit;
import com.hyzeria.hub.cosmetics.armor.ArmorPart;
import org.apache.commons.lang.WordUtils;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import rip.mine.pivot.PivotConstants;
import rip.mine.spartan.menu.Button;
import rip.mine.spartan.menu.Menu;
import rip.mine.spartan.util.ItemBuilder;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ArmorMenu extends Menu {

    private static final List<int[]> SLOTS = Arrays.asList(
            new int[] {13, 3},
            new int[] {22, 2},
            new int[] {31, 1},
            new int[] {40, 0}
    );

    @Override
    public String getTitle(Player player) {
        return "Cosmetics " + PivotConstants.SPLITTER + "Armor Editor";
    }

    @Override
    public Map<Integer, Button> getButtons(Player player) {
        Map<Integer, Button> buttons = Maps.newHashMap();

        buttons.put(4, new Button() {
            @Override
            public String getName(Player player) {
                return ChatColor.AQUA + ChatColor.BOLD.toString() + "Outfits";
            }

            @Override
            public List<String> getDescription(Player player) {
                return null;
            }

            @Override
            public Material getMaterial(Player player) {
                return Material.CHEST;
            }

            @Override
            public void clicked(Player player, int slot, ClickType clickType) {
                new ArmorsMenu().openMenu(player);
            }
        });

        CosmeticPlayer cosmeticPlayer = Hub.getInstance().getCosmeticManager().getCosmeticPlayer(player);
        ArmorOutfit outfit = cosmeticPlayer.getArmorOutfit();

        for(int[] values : SLOTS) {
            int slot = values[0];

            if(outfit == null) {
                buttons.put(slot, new Button() {
                    @Override
                    public String getName(Player player) {
                        return ChatColor.LIGHT_PURPLE + "Click me to equip armor";
                    }

                    @Override
                    public List<String> getDescription(Player player) {
                        return null;
                    }

                    @Override
                    public Material getMaterial(Player player) {
                        return Material.STAINED_GLASS_PANE;
                    }

                    @Override
                    public byte getDamageValue(Player player) {
                        return 6;
                    }

                    @Override
                    public void clicked(Player player, int slot, ClickType clickType) {
                        player.sendMessage(ChatColor.RED + "Outfit must be selected.");
                    }
                });

                continue;
            }

            int playerInventorySlot = values[1];
            ArmorPart part = cosmeticPlayer.getParts()[playerInventorySlot];

            Material type = outfit.getParts()[playerInventorySlot].getType();
            String partName = type == Material.SKULL_ITEM ? "Head" : WordUtils.capitalizeFully(type.name()
                    .replaceAll("_", " ").toLowerCase().replace("leather ", ""));

            if(part.isValue()) {
                ItemBuilder builder = ItemBuilder.copyOf(outfit.getParts()[playerInventorySlot].clone());

                if(part.isEnchanted()) {
                    builder.enchant(Enchantment.DURABILITY, 1);
                } else {
                    builder.unenchant(Enchantment.DURABILITY);
                }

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
                        return builder
                                .name(ChatColor.GREEN + ChatColor.BOLD.toString() + partName)
                                .setLore(ImmutableList.of(
                                        "",
                                        ChatColor.GREEN + "Enchanted: " + ChatColor.RESET + (part.isEnchanted() ? "Yes" : "No"),
                                        "",
                                        ChatColor.GREEN + "Left click to disable!",
                                        ChatColor.GREEN + "Right click to enchant!"
                                )).build();
                    }

                    @Override
                    public void clicked(Player player, int slot, ClickType clickType) {
                        if(clickType.isRightClick()) {
                            part.setEnchanted(!part.isEnchanted());
                            player.sendMessage(part.isEnchanted() ? ChatColor.GREEN + partName + " will now be enchanted." : ChatColor.RED + partName + " will no longer be enchanted.");
                        } else {
                            part.setValue(false);
                            player.sendMessage(ChatColor.RED + "You've disabled " + ChatColor.RESET + partName + ChatColor.RED + '!');
                        }
                    }
                });
            } else {
                buttons.put(slot, new Button() {
                    @Override
                    public String getName(Player player) {
                        return ChatColor.LIGHT_PURPLE + "Click me to equip armor";
                    }

                    @Override
                    public List<String> getDescription(Player player) {
                        return null;
                    }

                    @Override
                    public Material getMaterial(Player player) {
                        return Material.STAINED_GLASS_PANE;
                    }

                    @Override
                    public byte getDamageValue(Player player) {
                        return 6;
                    }

                    @Override
                    public void clicked(Player player, int slot, ClickType clickType) {
                        part.setValue(true);
                        player.sendMessage(ChatColor.GREEN + "You've enabled " + ChatColor.RESET + partName + ChatColor.GREEN + '!');
                    }
                });
            }
        }

        buttons.put(49, new Button() {
            @Override
            public String getName(Player player) {
                return ChatColor.RED + ChatColor.BOLD.toString() + "Remove Equipped Armour";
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
                if(cosmeticPlayer.getArmorOutfit() == null) {
                    player.sendMessage(ChatColor.RED + "You don't wear any outfit.");
                    return;
                }

                cosmeticPlayer.setArmorOutfit(null);
                cosmeticPlayer.fillParts();
                player.getInventory().setArmorContents(null);
                player.updateInventory();

                player.sendMessage(ChatColor.GREEN + "You've disabled your outfit.");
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

    @Override
    public boolean isAutoUpdate() {
        return true;
    }
}
