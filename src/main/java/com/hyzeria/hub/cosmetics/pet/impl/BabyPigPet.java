package com.hyzeria.hub.cosmetics.pet.impl;

import com.hyzeria.hub.Hub;
import com.hyzeria.hub.cosmetics.pet.Pet;
import org.bukkit.Sound;
import org.bukkit.entity.*;

public class BabyPigPet extends Pet {

    public BabyPigPet() {
        super("baby_pig", "Baby Pig");
    }

    @Override
    public LivingEntity spawnPet(Player player) {
        Pig pig = (Pig) this.handlePetInitialization(player, EntityType.PIG);
        pig.setAgeLock(true);
        pig.setBaby();

        player.playSound(player.getLocation(), Sound.PIG_DEATH, 1F, 1F);
        Hub.getInstance().getPetManager().addSpawnedPet(player, pig);

        return pig;
    }

    @Override
    public void despawn(Player player) {

    }

    @Override
    public String getPermission() {
        return "pets.baby_pig";
    }

}
