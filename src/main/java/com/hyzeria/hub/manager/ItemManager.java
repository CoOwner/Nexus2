package com.hyzeria.hub.manager;

import com.google.common.collect.Maps;
import com.hyzeria.hub.Hub;
//import com.hyzeria.nucleus.util.ItemBuilder;
//import com.hyzeria.nucleus.util.PlayerUtils;
//import com.hyzeria.pivot.util.CC;
import com.hyzeria.hub.cosmetics.CosmeticsMenu;
import com.hyzeria.hub.settings.SettingsMenu;
import org.bukkit.*;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import rip.mine.pivot.util.CC;
import rip.mine.spartan.util.ItemBuilder;
import rip.mine.spartan.util.PlayerUtils;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.function.BiConsumer;

public class ItemManager {

    private final Hub plugin;

    private final Map<String, BiConsumer<Player, PlayerInteractEvent>> itemJobs;

    private final Map<UUID, Integer> visibilityModes;

    private ItemStack
            personalSettingsItem, cosmeticsItem, serverNavigatorItem,
            snowBallItem, bowItem, arrowItem,
            playerVisibilityAllItem, playerVisibilityDonatorsItem, playerVisibilityOffItem;

    public ItemManager(Hub plugin) {
        this.plugin = plugin;
        this.itemJobs = Maps.newHashMap();
        this.visibilityModes = Maps.newHashMap();

        this.setupItems();
        this.setupJobs();

        plugin.getServer().getPluginManager().registerEvents(new Listener() {

            @EventHandler
            public void onPlayerInteract(PlayerInteractEvent event) {
                ItemStack item = event.getItem();

                if(item != null && item.hasItemMeta() && item.getItemMeta().hasDisplayName()) {
                    Optional.of(itemJobs.get(item.getItemMeta().getDisplayName())).ifPresent(biConsumer -> {
                        event.setCancelled(true);

                        biConsumer.accept(event.getPlayer(), event);
                    });
                }
            }

            @EventHandler
            public void onProjectileHit(ProjectileHitEvent event) {
                if(event.getEntity() instanceof Arrow && event.getEntity().getShooter() instanceof Player) {
                    Player player = (Player) event.getEntity().getShooter();

                    Location location = event.getEntity().getLocation().clone().add(0, 0.5, 0);
                    location.setPitch(player.getLocation().getPitch());
                    location.setYaw(player.getLocation().getYaw());

                    player.teleport(location);
                    event.getEntity().remove();
                }
            }

            @EventHandler
            public void onPlayerQuit(PlayerQuitEvent event) {
                visibilityModes.remove(event.getPlayer().getUniqueId());
            }
        }, plugin);
    }

    private void setupItems() {
        this.personalSettingsItem = ItemBuilder.of(Material.DIODE)
                .name("&ePlayer Settings &7(Right Click)")
                .build();

        this.cosmeticsItem = ItemBuilder.of(Material.CHEST)
                .name("&6Gadgets &7(Right Click)")
                .build();

        this.serverNavigatorItem = ItemBuilder.of(Material.COMPASS)
                .name("&aGame Selector &7(Right Click)")
                .build();

        this.snowBallItem = ItemBuilder.of(Material.SNOW_BALL)
                .name("&6Snowball &7(Right Click)")
                .build();

        this.bowItem = ItemBuilder.of(Material.BOW)
                .name("&6Bow Teleporter &7(Left Click to return)")
                .enchant(Enchantment.ARROW_INFINITE, 1)
                .setUnbreakable(true)
                .build(); // infinity 1

        this.arrowItem = new ItemStack(Material.ARROW);

        this.playerVisibilityAllItem = ItemBuilder.of(Material.INK_SACK)
                .name("&fPlayer Visiblity &7(&aEnabled&7)")
                .data(DyeColor.LIME.getDyeData())
                .build();

        this.playerVisibilityDonatorsItem = ItemBuilder.of(Material.INK_SACK)
                .name("&fPlayer Visiblity &7(&dDonators&7)")
                .data(DyeColor.PINK.getDyeData())
                .build();

        this.playerVisibilityOffItem = ItemBuilder.of(Material.INK_SACK)
                .name("&fPlayer Visiblity &7(&cDisabled&7)")
                .data(DyeColor.RED.getDyeData())
                .build();
    }

    private void setupJobs() {
        this.itemJobs.put(this.personalSettingsItem.getItemMeta().getDisplayName(), (player, event) ->new SettingsMenu().openMenu(player));
        this.itemJobs.put(this.cosmeticsItem.getItemMeta().getDisplayName(), (player, event) -> new CosmeticsMenu().openMenu(player));
        this.itemJobs.put(this.serverNavigatorItem.getItemMeta().getDisplayName(), (player, event) -> player.openInventory(this.plugin.getServerSelectorManager().getInventory()));

        this.itemJobs.put(this.snowBallItem.getItemMeta().getDisplayName(), (player, event) -> {
            if(event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK) {
                player.setVelocity(player.getLocation().getDirection().multiply(5.5D).setY(1D));
                player.playSound(player.getLocation(), Sound.NOTE_STICKS, 1f, 1f);
            } else {
                player.sendMessage(ChatColor.GOLD + "Switched to bow teleporter.");
                player.sendMessage(ChatColor.GRAY + "To return to snowball puncher, shift and left-click");

                player.getInventory().setItem(7, this.bowItem);
                player.getInventory().setItem(9, this.arrowItem);
            }

            player.updateInventory();
        });

        this.itemJobs.put(this.bowItem.getItemMeta().getDisplayName(), (player, event) -> {
            if(event.getAction() == Action.LEFT_CLICK_AIR || event.getAction() == Action.LEFT_CLICK_BLOCK) {
                player.sendMessage(ChatColor.GOLD + "Switched back to snowball.");
                player.sendMessage(ChatColor.GRAY + "To return to Bow teleporter, shift and left-click");
                player.getInventory().setItem(7, this.snowBallItem);
                player.getInventory().setItem(9, null);
                player.updateInventory();
            } else {
                event.setCancelled(false); // allow bow
            }
        });

        this.itemJobs.put(this.playerVisibilityAllItem.getItemMeta().getDisplayName(), (player, event) -> {
            if (player.hasPermission("hub.donators") || player.hasMetadata("PRIME")) {
                player.sendMessage(CC.translate("&ePlayer visibility is now set to &ddonators only"));
            } else {
                player.sendMessage(CC.translate("&ePlayer visibility is now set to &ddonators only"));
                player.sendMessage(CC.translate("&cTo be able to turn off everyone, you must have a donator rank."));
                player.sendMessage(CC.translate("&c&lINFO: &7Visit our store at: &dshop.mine.rip"));
            }
            player.getInventory().setItem(8, this.playerVisibilityDonatorsItem);
            player.updateInventory();

            this.visibilityModes.put(player.getUniqueId(), 1);
            this.handleVisibilityLogic(player, null);
        });

        this.itemJobs.put(this.playerVisibilityDonatorsItem.getItemMeta().getDisplayName(), (player, event) -> {
            if(player.hasPermission("hub.donator")) {
                this.visibilityModes.put(player.getUniqueId(), 2);
                this.handleVisibilityLogic(player, null);

                player.sendMessage(CC.translate("&cPlayer visibility is now disabled."));
                player.getInventory().setItem(8, this.playerVisibilityOffItem);
            } else {
                this.visibilityModes.remove(player.getUniqueId());
                this.handleVisibilityLogic(player, null);

                player.sendMessage(CC.translate("&aPlayer visibility is now enabled."));
                player.getInventory().setItem(8, this.playerVisibilityAllItem);
            }

            player.updateInventory();
        });

        this.itemJobs.put(this.playerVisibilityOffItem.getItemMeta().getDisplayName(), (player, event) -> {
            this.visibilityModes.remove(player.getUniqueId());
            this.handleVisibilityLogic(player, null);

            player.sendMessage(CC.translate("&aPlayer visibility is now enabled."));
            player.getInventory().setItem(8, this.playerVisibilityAllItem);
            player.updateInventory();
        });
    }

    public void handleJoin(Player player) {
        this.setupInventory(player);

        this.plugin.getServer().getOnlinePlayers().stream()
                .filter(o -> o.getUniqueId().equals(player.getUniqueId()))
                .forEach(o -> this.handleVisibilityLogic(player, o));
    }

    private void setupInventory(Player player) {
        PlayerUtils.resetInventory(player);

        PlayerInventory inventory = player.getInventory();
        inventory.setHeldItemSlot(4);
        inventory.setItem(0, this.personalSettingsItem);
        inventory.setItem(1, this.cosmeticsItem);
        inventory.setItem(4, this.serverNavigatorItem);
        inventory.setItem(7, this.snowBallItem);
        inventory.setItem(8, this.playerVisibilityAllItem);

        player.updateInventory();
    }

    private void handleVisibilityLogic(Player player, Player other) {
        int mode = this.visibilityModes.getOrDefault(player.getUniqueId(), -1);

        if(other != null) {
            if(mode == 1) {
                if(other.hasPermission("hub.donator")) {
                    player.showPlayer(other);
                } else {
                    player.hidePlayer(other);
                }
            } else if(mode == 2) {
                player.hidePlayer(other);
            } else {
                player.showPlayer(other);
            }
        } else {
            if(mode == 1) {
                this.plugin.getServer().getOnlinePlayers().stream()
                        .filter(o -> !o.getUniqueId().equals(player.getUniqueId()))
                        .forEach(o -> {
                            if(o.hasPermission("hub.donator")) {
                                player.showPlayer(o);
                            } else {
                                player.hidePlayer(o);
                            }
                        });
            } else if(mode == 2) {
                this.plugin.getServer().getOnlinePlayers().forEach(player::hidePlayer);
            } else {
                this.plugin.getServer().getOnlinePlayers().forEach(player::showPlayer);
            }
        }
    }
}
