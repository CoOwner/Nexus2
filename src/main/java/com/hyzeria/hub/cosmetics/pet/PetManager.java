package com.hyzeria.hub.cosmetics.pet;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.hyzeria.hub.Hub;
import com.hyzeria.hub.cosmetics.CosmeticPlayer;
import com.hyzeria.hub.cosmetics.pet.impl.BabyPigPet;
import com.hyzeria.hub.cosmetics.pet.impl.HorsePet;
import com.hyzeria.hub.cosmetics.pet.impl.SheepPet;
import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityPortalEnterEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.HorseInventory;
import org.bukkit.scheduler.BukkitTask;
import org.spigotmc.event.entity.EntityMountEvent;

import java.util.Map;
import java.util.UUID;

@Getter
public class PetManager implements Listener {

    private final Hub plugin;
    private final Map<String, Pet> pets;
    private final Map<UUID, LivingEntity> spawnedPets;

    public PetManager(Hub plugin) {
        this.plugin = plugin;
        this.pets = Maps.newLinkedHashMap();
        this.spawnedPets = Maps.newHashMap();

        ImmutableList.of(
                new BabyPigPet(),
                new HorsePet(),
                new SheepPet()
        ).forEach(pet -> this.pets.put(pet.getName(), pet));

        plugin.getServer().getScheduler().runTaskTimer(plugin, new PetRunnable(plugin), 20L, 5);

        plugin.getServer().getPluginManager().registerEvents(new Listener() {

            @EventHandler
            public void onPlayerInteractEntity(PlayerInteractEntityEvent event) {
                if(event.getRightClicked().hasMetadata("pet_owner")) {
                    UUID uuid = UUID.fromString(event.getRightClicked().getMetadata("pet_owner").get(0).asString());
                    Player owner = Bukkit.getPlayer(uuid);

                    if(owner != null && event.getPlayer().getUniqueId().equals(owner.getUniqueId())) {
                        return;
                    }

                    float pitch = event.getPlayer().getLocation().getPitch();
                    float yaw = event.getPlayer().getLocation().getYaw();

                    event.setCancelled(true);

                    Location loc = event.getPlayer().getLocation();
                    loc.setPitch(pitch);
                    loc.setYaw(yaw);

                    event.getPlayer().teleport(loc);
                }
            }

            @EventHandler
            public void onEntityMount(EntityMountEvent event) {
                if(event.getMount().hasMetadata("pet_owner")) {
                    UUID uuid = UUID.fromString(event.getMount().getMetadata("pet_owner").get(0).asString());
                    Player owner = Bukkit.getPlayer(uuid);

                    if(owner != null && event.getEntity().getUniqueId().equals(owner.getUniqueId())) {
                        return;
                    }

                    event.setCancelled(true);
                }
            }

            @EventHandler
            public void onEntityChangeBlock(EntityChangeBlockEvent event) {
                if (isPet(event.getEntity()) && event.getEntity() instanceof Sheep
                        && (event.getTo() == Material.DIRT || event.getTo() == Material.AIR)) {
                    event.setCancelled(true);
                }
            }

            @EventHandler
            public void onEntityPortalEnter(EntityPortalEnterEvent event) {
                if(isPet(event.getEntity())) {
                    event.getEntity().teleport(Bukkit.getPlayerExact(event.getEntity().getMetadata("pet_owner").get(0)
                            .value().toString()).getLocation());
                }
            }

            @EventHandler
            public void onEntityDamage(EntityDamageEvent event) {
                if(isPet(event.getEntity())) {
                    event.setDamage(0D);
                    event.setCancelled(true);
                }
            }

            @EventHandler(priority = EventPriority.MONITOR)
            public void onCreatureSpawn(CreatureSpawnEvent event) {
                if (event.getSpawnReason() == CreatureSpawnEvent.SpawnReason.CUSTOM) {
                    event.setCancelled(false);
                }
            }

            @EventHandler
            public void onInventoryClick(InventoryClickEvent event) {
                if(event.getClickedInventory() instanceof HorseInventory) {
                    Horse horse = ((Horse) event.getClickedInventory().getHolder());

                    if(isPet(horse)) {
                        event.setCancelled(true);
                    }
                }
            }

            @EventHandler
            public void onPlayerQuit(PlayerQuitEvent event) {
                // Remove a pet if they have one out
                despawnPet(event.getPlayer(), null);
            }
        }, plugin);
    }

    public Pet getPet(String name) {
        Pet pet = this.pets.get(name);

        if(pet != null) {
            return pet;
        }

        return this.pets.values().stream()
                .filter(p -> p.getName().equalsIgnoreCase(name) || p.getDisplayName().equalsIgnoreCase(name))
                .findFirst().orElse(null);
    }

    public boolean isPet(String name) {
        return this.pets.get(name) != null;
    }

    public boolean isPet(Entity entity) {
        return entity.hasMetadata("pet_owner");
    }

    public void spawnPet(Player player, CosmeticPlayer profile, Pet pet) {
        profile.setActivePet(pet);

        if(profile.getActivePet() != null) {
            this.despawnPet(player, null);
        }

        pet.spawnPet(player);
    }

    public void despawnPet(Player player, CosmeticPlayer cosmeticPlayer) {
        despawnPet(player, cosmeticPlayer, false);
    }

    public void despawnPet(Player player, CosmeticPlayer cosmeticPlayer, boolean shuttingDown) {
        LivingEntity entity;

        if(shuttingDown) {
            entity = this.spawnedPets.get(player.getUniqueId());
        } else {
            entity = this.spawnedPets.remove(player.getUniqueId());
        }

        if (entity != null) {
            getPet(entity.getMetadata("pet_name").get(0).value().toString()).despawn(player);

            // Cancel task if exists
            if (entity.hasMetadata("pet_task")) {
                ((BukkitTask) entity.getMetadata("pet_task").get(0).value()).cancel();
            }

            entity.remove();

            if (cosmeticPlayer != null) {
                cosmeticPlayer.setActivePet(null);
            }
        }


    }

    public void addSpawnedPet(Player player, LivingEntity entity) {
        this.spawnedPets.put(player.getUniqueId(), entity);
    }
}
