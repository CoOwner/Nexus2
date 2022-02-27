package com.hyzeria.hub.listener;

import com.google.common.collect.Lists;
import com.hyzeria.hub.Hub;
import com.hyzeria.hub.cosmetics.CosmeticPlayer;
import com.hyzeria.hub.util.Utils;
import com.hyzeria.hub.util.file.ConfigFile;
import io.papermc.lib.PaperLib;
import lombok.RequiredArgsConstructor;
import me.lucko.helper.Schedulers;
import org.apache.commons.lang.StringUtils;
import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockBurnEvent;
import org.bukkit.event.block.BlockFormEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.player.*;
import org.bukkit.event.server.ServerCommandEvent;
import org.bukkit.event.weather.ThunderChangeEvent;
import org.bukkit.event.weather.WeatherChangeEvent;
import com.hyzeria.hub.menu.RuleAgreementMenu;
import com.hyzeria.hub.player.impl.PersistentNexusPlayer;
import rip.mine.pivot.Pivot;
import rip.mine.pivot.PivotConstants;
import rip.mine.pivot.player.PlayerData;
import rip.mine.pivot.util.CC;
import rip.mine.pivot.util.Clickable;
import rip.mine.pivot.util.ServerUtil;
import rip.mine.pivot.util.StringUtil;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
public class PlayerListener implements Listener {



    private static final String[] JOIN_MESSAGE = {
            "&7&m" + StringUtils.repeat("-", 38),
            "&fWelcome to &6&lMineRIP&f!",
            "&7Enjoy your stay!",
            "",
            "&a■ Store: &f" + StringUtil.STORE_LINK,
            "&d■ Website: &f" + StringUtil.WEBSITE,
            "&9■ Discord: &f" + StringUtil.DISCORD,
            "&b■ Twitter: &f" + StringUtil.TWITTER,
            "",
            "&7&oUse the compass to navigate around.",
            "&7&m" + StringUtils.repeat("-", 38)
    };

    private final Hub plugin;

    private final List<UUID> jumpingUsers = Lists.newArrayList();

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onAsyncPlayerPreLogin(AsyncPlayerPreLoginEvent event) {
        this.plugin.getCosmeticManager().createData(event.getUniqueId());
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        //Chat Clear on Join
//        for (int lines = 0; lines < 250; lines++) { //it can be bypassed, no need.
//            event.getPlayer().sendMessage("  ");
//        }

        Player player = event.getPlayer();

        event.setJoinMessage(null);

        player.getInventory().clear();
        player.setHealth(20);
        player.setFoodLevel(20);
        player.setGameMode(GameMode.ADVENTURE);
//        player.teleport(this.plugin.getSpawnLocation());

        player.setWalkSpeed(0.5F);

        if (this.plugin.getSettingsProcessor().getSpawnLocation() != null) {
            PaperLib.teleportAsync(player, this.plugin.getSettingsProcessor().getSpawnLocation());
        } else {
            if (player.isOp()) {
                player.sendMessage(CC.B_PRIMARY + "[Nexus] " + CC.SECONDARY + "Hey! You should set the spawn location via /nexus setup.");
            }
        }



        
//        final PersistentNexusPlayer nexusPlayer = this.plugin.getPersistentPlayerCache().getByPlayer(player);
//
//        if (!nexusPlayer.isRuleAgreed()) {
//            Schedulers.sync().runLater(() -> {
//                new RuleAgreementMenu(this.plugin).openMenu(player);
//            }, 1L);
//        }
//


//        Arrays.stream(JOIN_MESSAGE)
//                .map(msg -> ChatColor.translateAlternateColorCodes('&', msg))
//                .forEach(player::sendMessage);

//        player.playSound(player.getLocation(), Sound.LEVEL_UP, 1F, 1F); //annoying if player joined.

//        if (!player.hasPermission(PivotConstants.STAFF_PERMISSION)) {
//            player.sendMessage(ChatColor.BLUE + ChatColor.BOLD.toString() + "VATIC" + ChatColor.GRAY + " ➜ " + ChatColor.YELLOW + "Anything that may give you an" +
//                    " Unfair Advantage over other players is not tolerated on our server. This includes autoclickers, minimaps and any other cheats. You have been warned.");
//        }

        World world = this.plugin.getServer().getWorlds().get(0);
        if(world != null && world.getSpawnLocation() != null) {
            player.teleport(player.getWorld().getSpawnLocation());
        }

        this.plugin.getItemManager().handleJoin(player);

        CosmeticPlayer cosmeticPlayer = this.plugin.getCosmeticManager().getCosmeticPlayer(player);
        if(cosmeticPlayer != null) {
            if(cosmeticPlayer.getParticleType() != null && cosmeticPlayer.getParticleFormat() != null) {
                cosmeticPlayer.getParticleFormat().getParticleFormatType().start(player.getUniqueId());
            }

            if(cosmeticPlayer.getActivePet() != null) {
                this.plugin.getPetManager().spawnPet(player, cosmeticPlayer, cosmeticPlayer.getActivePet());
            }
        }
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        CosmeticPlayer cosmeticPlayer = this.plugin.getCosmeticManager().removeData(event.getPlayer());

        //save cosmetics
        if(cosmeticPlayer != null) {
            cosmeticPlayer.save();
            Hub.getInstance().logConsole("Saved CosmeticPlayer for " + event.getPlayer().getName());
        }
    }

    @EventHandler
    public void onPlayerToggleFlight(PlayerToggleFlightEvent event) {
        Player player = event.getPlayer();

        if(player.getGameMode() != GameMode.CREATIVE && !player.isFlying()) {
            event.setCancelled(true);

            player.playSound(player.getLocation(), Sound.EXPLODE, 20, 20);
            player.setVelocity(player.getLocation().getDirection()
                    .multiply(1.5)
                    .setY(0.8));

            player.setFlying(false);
            player.setAllowFlight(false);

            this.jumpingUsers.add(player.getUniqueId());
        }
    }

    @EventHandler
    public void onPlayerToggleSneak(PlayerToggleSneakEvent event) {
        Player player = event.getPlayer();

        if(this.jumpingUsers.remove(player.getUniqueId())) {
            player.setVelocity(player.getLocation().getDirection().multiply(3.0));
        }
    }

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();

        if(player.isOnGround()) {
            this.jumpingUsers.remove(player.getUniqueId());
            player.setAllowFlight(true);
        }
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        if(!event.getPlayer().hasMetadata("build") && event.getPlayer().getGameMode() != (GameMode.CREATIVE)) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        if(!event.getPlayer().hasMetadata("build") && event.getPlayer().getGameMode() != (GameMode.CREATIVE)) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onPlayerBucketEmpty(PlayerBucketEmptyEvent event) {
        if(!event.getPlayer().hasMetadata("build") && event.getPlayer().getGameMode() != (GameMode.CREATIVE)) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onPlayerBucketFill(PlayerBucketFillEvent event) {
        if(!event.getPlayer().hasMetadata("build") && event.getPlayer().getGameMode() != (GameMode.CREATIVE)) {
            event.setCancelled(true);
        }
    }

//    @EventHandler
//    public void onWeatherChange(WeatherChangeEvent event) {
//        if(event.toWeatherState()) {
//            event.setCancelled(true);
//        }
//    }
//
//    @EventHandler
//    public void onThunderChange(ThunderChangeEvent event) {
//        if(event.toThunderState()) {
//            event.setCancelled(true);
//        }
//    }
    @EventHandler
    public void onHunger(FoodLevelChangeEvent event) {
        event.setCancelled(true);
    }

//    @EventHandler
//    public void onWeather(WeatherChangeEvent event) {
//        event.setCancelled(true);
//    }

    @EventHandler
    public void onDrop(PlayerDropItemEvent event) {
        if(!event.getPlayer().hasMetadata("build") && event.getPlayer().getGameMode() != (GameMode.CREATIVE)) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onPickup(PlayerPickupItemEvent event) {
        if(!event.getPlayer().hasMetadata("build") && event.getPlayer().getGameMode() != (GameMode.CREATIVE)) {
            event.setCancelled(true);
        }
    }

//    @EventHandler
//    public void onplayer(AsyncPlayerChatEvent e) {
//        Player player = e.getPlayer();
//            e.setCancelled(true);
//            player.sendMessage(ChatColor.RED + "You cant talk in hub!");
//    }

    @EventHandler
    public void onFoodLevelChange(FoodLevelChangeEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onEntityDamage(EntityDamageEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onEntityDamageByEntity(EntityDamageByEntityEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onCreatureSpawn(CreatureSpawnEvent event) {
        event.setCancelled(true);
    }



    @EventHandler
    public void onPlayerDropItem(PlayerDropItemEvent event) {
        if(!event.getPlayer().hasMetadata("build") && event.getPlayer().getGameMode() != (GameMode.CREATIVE)) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onBlockBurn(BlockBurnEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onBlockForm(BlockFormEvent event) {
        event.setCancelled(true);
    }
}
