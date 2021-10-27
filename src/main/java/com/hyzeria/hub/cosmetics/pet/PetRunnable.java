package com.hyzeria.hub.cosmetics.pet;

import com.hyzeria.hub.Hub;
import com.hyzeria.hub.cosmetics.CosmeticPlayer;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

import java.util.UUID;

@RequiredArgsConstructor
public class PetRunnable implements Runnable {

    private final Hub plugin;

    @Override
    public void run() {
        for(UUID uuid : this.plugin.getPetManager().getSpawnedPets().keySet()) {
            LivingEntity entity = this.plugin.getPetManager().getSpawnedPets().get(uuid);
            Player player = this.plugin.getServer().getPlayer(uuid);

            if(entity == null || player == null) {
                continue;
            }

            if(entity.getWorld().getName().equals(player.getWorld().getName())) {
                // Call the run method for every pet

                CosmeticPlayer cosmeticPlayer = this.plugin.getCosmeticManager().getCosmeticPlayer(player);
                if(cosmeticPlayer != null && cosmeticPlayer.getActivePet() != null) {
                    cosmeticPlayer.getActivePet().run(player, entity);
                }
            }
        }
    }
}
