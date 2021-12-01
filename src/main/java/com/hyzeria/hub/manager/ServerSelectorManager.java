package com.hyzeria.hub.manager;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.hyzeria.hub.Hub;
import lombok.Getter;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import rip.mine.pivot.server.ServerData;
import rip.mine.spartan.util.ItemBuilder;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.IntStream;

public class ServerSelectorManager {

    private final Hub plugin;

    @Getter
    private final Inventory inventory;

    private final Map<String, Consumer<Player>> inventoryJobs;

    public ServerSelectorManager(Hub plugin) {
        this.plugin = plugin;
        this.inventory = plugin.getServer().createInventory(null, 27, "Game Modes");
        this.inventoryJobs = Maps.newHashMap();

        this.setupUpdater();
        this.setupJobs();

        plugin.getServer().getPluginManager().registerEvents(new Listener() {

            @EventHandler
            public void onInventoryClick(InventoryClickEvent event) {
                event.setCancelled(true); // cancel totally the movement of items

                if(event.getClickedInventory() != null && event.getClickedInventory().getTitle().equals(inventory.getTitle())) {
                    ItemStack clickedItem = event.getCurrentItem();

                    if(clickedItem != null && clickedItem.hasItemMeta() && clickedItem.getItemMeta().hasDisplayName()) {
                        Optional.of(inventoryJobs.get(ChatColor.stripColor(clickedItem.getItemMeta().getDisplayName())))
                                .ifPresent(consumer -> consumer.accept((Player) event.getWhoClicked()));
                    }
                }
            }

        }, plugin);
    }

    private void setupUpdater() {
        // keep runTaskTimer since runTaskTimerAsynchronously is bugging items
        this.plugin.getServer().getScheduler().runTaskTimer(this.plugin, () -> {
//            this.inventory.setItem(3, this.getServerItem(
//                    "Rampage-NA", "NA Rampage", Material.DIAMOND_SWORD, 0,
//                    "&8Competitive",
//                    "&7&m----------------------------------",
//                    "&7Practice your pvp skills with a range",
//                    "&7of ladders to select, join events and",
//                    "&7have fun",
//                    "",
//                    "&7Includes...",
//                    "&7- Ranked & Unranked",
//                    "&7- &7Team Fighting",
//                    "&7- &7Hosted events",
//                    "&7- &7Tournaments",
//                    "&7&m-----------------------------------"
//            ));
            this.inventory.setItem(4, this.getServerItem(
                    "Bunkers", "Bunkers-Lobby", Material.GOLD_SWORD, 0,
                    "&8Competitive",
                        "&7&m-----------------------------------",
                        "&7HCF without that much grind,",
                        "&7mine, sell, buy to instantly",
                        "&7battle your enemies!",
                        "",
                        "&7Includes...",
                        "&7- Koth",
                        "&7- achievements",
                        "&7- Parties",
                        "&7&m-----------------------------------"
            ));
            this.inventory.setItem(12, this.getServerItem(
                    "Battlegrounds", "Battlegrounds", Material.DIAMOND_SWORD, 0,
                    "&8Competitive",
                    "&7&m-----------------------------------",
                    "&7Battlegrounds allows you to practice your",
                    "&7skills and aim for a spot on the",
                    "&7leaderboards.",
                    "",
                    "&7Includes...",
                    "&7- Kits",
                    "&7- Events",
                    "&7- Hosted events",
                    "&7- FFA",
                    "&7&m-----------------------------------"
            ));
            this.inventory.setItem(22, this.getServerItem(
                    "UHC", "Fortresses", Material.GOLDEN_APPLE, 0,
                    "&8UHC",
                    "&7&m-----------------------------------",
                    "&7Survive in a vast world",
                    "&7with a constantly shrinking",
                    "&7border and no natural",
                    "&7regeneration",
                    "",
                    "&7Includes...",
                    "&7- Kits",
                    "&7- Events",
                    "&7- Player hosted events",
                    "&7- FFA",
                    "&7&m-----------------------------------"
            ));
//            this.inventory.setItem(24, this.getServerItem(
//                    "PvPTactics", "PvPTactics", Material.BOW, 0,
//                    "&8Casual",
//                    "&c&lSoon"
//            ));
//                this.inventory.setItem(37, this.getServerItem(
//                    "Quarters-Lobby", "Quarters", Material.BEACON, 0,
//                    "&8Minigame",
//                        "&7&m-----------------------------------",
//                        "&7HCF without that much grind,",
//                        "&7mine, sell, buy to instantly",
//                        "&7battle your enemies!",
//                        "",
//                        "&7Includes...",
//                        "&7- Koth",
//                        "&7- achievements",
//                        "&7- Parties",
//                        "&7&m-----------------------------------"
//            ));
//            this.inventory.setItem(38, this.getServerItem(
//                    "HardcoreGames-Lobby", "Hardcore Games", Material.APPLE, 0,
//                        "&8Minigame",
//                    "&7&m-----------------------------------",
//                    "&7The Harcore Games is a brutal,",
//                    "&7all-out battle to the death",
//                    "&7Players spawn in the open countryside",
//                    "&7with no equipment, except for simple kits.",
//                    "&7Last man standing wins.",
//                    "",
//                    "&7Includes...",
//                    "&7- Soup Healing",
//                    "&7- mining",
//                    "&7- various kits",
//                    "&7&m-----------------------------------"
//            ));
//            this.inventory.setItem(39, this.getServerItem(
//                    "Simulator-Lobby", "UHC Simulator", Material.FISHING_ROD, 0,
//                    "&8Minigame",
//                    "&7&m-----------------------------------",
//                    "&7HCF without that much grind,",
//                    "&7mine, sell, buy to instantly",
//                    "&7battle your enemies!",
//                    "",
//                    "&7Includes...",
//                    "&7- Koth",
//                    "&7- achievements",
//                    "&7- Parties",
//                    "&7&m-----------------------------------"
//            ));
            this.inventory.setItem(14, this.getServerItem(
                    "SoupPvP", "Brawl", Material.MUSHROOM_SOUP, 0,
                    "&8Soup based PvP",
                    "&7&m-----------------------------------",
                    "&7Soup allows you to apply",
                    "&7your techniques with the abilities and",
                    "&7blocks in a magnificent fight.",
                    "",
                    "&7Includes...",
                    "&7- Soup Healing",
                    "&7- wide range of kits",
                    "&7- Player hosted events",
                    "&7- free kits weekends",//kk ill figure that out later, do the layout how u want it to look like tho ill be back later
                    "&7&m-----------------------------------"
            ));
//            this.inventory.setItem(41, this.getServerItem(
//                    "vaultbattle-lobby", "Vault Battle", Material.FISHING_ROD, 0,
//                    "&8Minigame",
//                    "&cError to read description"
//            ));
//            this.inventory.setItem(42, this.getServerItem(
//                    "warfare-lobby", "Warfare", Material.FISHING_ROD, 0,
//                    "&8Minigame",
//                    "&7&m-----------------------------------",
//                    "&7A skywars based gamemode exclusive",
//                    "&7to Hyzeria for the first time",
//                    "&7with UHC, PotPvP & traditional gamemodes",
//                    "",
//                    "&7Includes...",
//                    "&7- Parties",
//                    "&7- Ranked",
//                    "&7&m-----------------------------------"
//            ));
//            this.inventory.setItem(43, this.getServerItem(
//                    "eggwars-lobby", "Egg Wars", Material.FISHING_ROD, 0,
//                    "&8Minigame",
//                    "&7&m-----------------------------------",
//                    "&7Protect the egg at all costs as once it is destroyed,",
//                    "&7there's no respawning. Take out other teams eggs",
//                    "&7and be the last team standing to win.",
//                    "",
//                    "&7Includes...",
//                    "&7- Kits",
//                    "&7- 4v4v4v4",
//                    "&7- Grace Period",
//                    "&7&m-----------------------------------"
//            ));

            IntStream.range(0, this.inventory.getSize()).filter((i) -> this.inventory.getItem(i) == null).forEach((i) ->
                    this.inventory.setItem(i, ItemBuilder.of(Material.STAINED_GLASS_PANE).data((short) 15).build()));
        }, 20, 20L);
    }

    private void setupJobs() {
        this.inventoryJobs.put("NA Rampage", player -> player.chat("/joinqueue rampage-na"));
        this.inventoryJobs.put("Eu Rampage", player -> player.chat("/joinqueue rampage-eu"));
        this.inventoryJobs.put("Brawl", player -> player.chat("/joinqueue SoupPvP"));
        this.inventoryJobs.put("Fortresses", player -> player.chat("/joinqueue fortresses"));
        this.inventoryJobs.put("PvPTactics", player -> player.chat("/joinqueue pvptactics"));
        this.inventoryJobs.put("Quarters", player -> player.chat("/joinqueue quarters-lobby"));
        this.inventoryJobs.put("Hardcore Games", player -> player.chat("/joinqueue hardcoregames-lobby"));
        this.inventoryJobs.put("UHC Simulator", player -> player.chat("/joinqueue uhcsimulator-lobby"));
        this.inventoryJobs.put("SoupPvP", player -> player.chat("/joinqueue SoupPvP"));
        this.inventoryJobs.put("Vault Battle", player -> player.chat("/joinqueue vaultbattle-lobby"));
        this.inventoryJobs.put("Warfare", player -> player.chat("/joinqueue warfare-lobby"));
        this.inventoryJobs.put("Egg Wars", player -> player.chat("/joinqueue eggwars-lobby"));
    }

    private ItemStack getServerItem(String serverName, String niceName, Material material, int defaultDurability, String... description) {
//        ServerData serverData = rip.mine.pivot.server.ServerData.getByName(serverName);
        ServerData serverData = ServerData.getByName(serverName);

        Material type;
        String displayName;
        short durability;

        List<String> lore = Lists.newArrayList();

        lore.add("");

        for(String line : description) {
            lore.add("&7" + line);
        }

        if(
//                serverData == null || !serverData.isOnline()
                serverData == null || !serverData.isOnline()
                ) {
            // offline
            type = Material.REDSTONE_BLOCK;
            durability = 0;
            displayName = "&c&l" + niceName;

//            lore.add("");
            lore.add("&cThis server is offline.");
        } else if(serverData.isWhitelisted()) {
            // whitelisted
            type = Material.GOLD_BLOCK;
            durability = 0;
            displayName = "&e&l" + niceName;

//            lore.add(""); wait let me see something we should go for something like what XeHub does u can do that kid
            lore.add("&eThis server is whitelisted.");
            lore.add("&ePlayers: &f" + serverData.getOnlinePlayers() + "/" + serverData.getMaxPlayers());
        } else {
            // online
            type = material;
            durability = (short) defaultDurability;
            displayName = "&a&l" + niceName;

//            lore.add("");
            lore.add("&aPlayers: &f" + serverData.getOnlinePlayers() + "/" + serverData.getMaxPlayers());
        }

        return ItemBuilder.of(type)
                .name(displayName)
                .data(durability)
                .setLore(lore)
                .build();
    }
}
