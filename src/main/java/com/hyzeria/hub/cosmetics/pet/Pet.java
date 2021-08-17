package com.hyzeria.hub.cosmetics.pet;

import com.hyzeria.hub.Hub;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.minecraft.server.v1_7_R4.EntityInsentient;
import net.minecraft.server.v1_7_R4.EntityLiving;
import org.apache.commons.lang.WordUtils;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_7_R4.entity.CraftLivingEntity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;
import rip.mine.falcon.Falcon;
import rip.mine.falcon.profile.Profile;

@Getter
@RequiredArgsConstructor
public abstract class Pet {

    private final String name;
    private final String displayName;

    protected LivingEntity handlePetInitialization(Player player, EntityType entityType) {
        LivingEntity livingEntity = (LivingEntity) player.getWorld().spawnEntity(player.getLocation().add(0, 2, 0), entityType);

        livingEntity.setMetadata("pet_owner", new FixedMetadataValue(Hub.getInstance(), player.getUniqueId().toString()));
        livingEntity.setMetadata("pet_name", new FixedMetadataValue(Hub.getInstance(), this.name));

        Profile profile = Falcon.getInstance().getProfileHandler().getCache().get(player.getUniqueId());

        livingEntity.setCustomName(profile.getFancyName() + CC.RESET + "'s " + WordUtils.capitalizeFully(entityType.name().replaceAll("_", " ").toLowerCase()));
        livingEntity.setCustomNameVisible(true);

        return livingEntity;
    }

    public abstract LivingEntity spawnPet(Player player);

    public abstract void despawn(Player player);

    public abstract String getPermission();

    public void run(Player player, LivingEntity entity) {
        if(player.getLocation().distance(entity.getLocation()) >= 16) {
            entity.teleport(player);
        } else if(player.getLocation().distance(entity.getLocation()) >= 2) {
            this.walkTo(entity, player.getLocation().getX(), player.getLocation().getY(),
                    player.getLocation().getZ(), 2.0D);
        }
    }

    protected void walkTo(LivingEntity entity, double x, double y, double z, double speed) {
        Location to = new Location(entity.getWorld(), x, y, z);

        if(entity.getLocation().distance(to) >= 20) {
            // If they are too far away, just TP the entity
            entity.teleport(to);
        } else {
            // Otherwise just make the entity walk there
            this.walkToUtil(entity, x, y, z, speed);
        }
    }

    private void walkToUtil(LivingEntity livingEntity, double x, double y, double z, double speed) {
        EntityLiving entityLiving = ((CraftLivingEntity) livingEntity).getHandle();

        if(entityLiving instanceof EntityInsentient) {
            ((EntityInsentient) entityLiving).getNavigation().a(x, y, z, speed);
        }
    }
}
