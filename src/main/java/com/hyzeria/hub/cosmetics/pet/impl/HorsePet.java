package com.hyzeria.hub.cosmetics.pet.impl;

import com.hyzeria.hub.Hub;
import com.hyzeria.hub.cosmetics.pet.Pet;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.*;
import org.bukkit.inventory.ItemStack;

public class HorsePet extends Pet {

    public HorsePet() {
        super("horse", "Horse");
    }

    @Override
    public LivingEntity spawnPet(Player player) {
        Horse horse = (Horse) this.handlePetInitialization(player, EntityType.HORSE);
        horse.getInventory().setArmor(new ItemStack(Material.GOLD_BARDING));
        horse.getInventory().setSaddle(new ItemStack(Material.SADDLE));
        horse.setAdult();

        player.playSound(player.getLocation(), Sound.HORSE_JUMP, 1F, 1F);
        Hub.getInstance().getPetManager().addSpawnedPet(player, horse);

        return horse;
    }

    @Override
    public void despawn(Player player) {

    }

    @Override
    public String getPermission() {
        return "pets.horse";
    }

}
