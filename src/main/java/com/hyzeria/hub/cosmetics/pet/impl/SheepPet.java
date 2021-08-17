package com.hyzeria.hub.cosmetics.pet.impl;

import com.hyzeria.hub.Hub;
import com.hyzeria.hub.cosmetics.pet.Pet;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.*;
import org.bukkit.inventory.ItemStack;

public class SheepPet extends Pet {

    public SheepPet() {
        super("sheep", "Sheep");
    }

    @Override
    public LivingEntity spawnPet(Player player) {
        Sheep sheep = (Sheep) this.handlePetInitialization(player, EntityType.SHEEP);
        sheep.setColor(DyeColor.BLUE);
        sheep.setAdult();

        player.playSound(player.getLocation(), Sound.SHEEP_WALK, 1F, 1F);
        Hub.getInstance().getPetManager().addSpawnedPet(player, sheep);

        return sheep;
    }

    @Override
    public void despawn(Player player) {

    }

    @Override
    public String getPermission() {
        return "pets.sheep";
    }

}
