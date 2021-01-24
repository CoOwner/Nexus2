package com.hyzeria.hub.settings.buttons;

import com.google.common.collect.ImmutableList;
import com.hyzeria.nucleus.menu.Button;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;

import java.util.List;

public class PrivateMessagesButton extends Button {

    @Override
    public String getName(Player player) {
        return "&6&lPrivate Messages";
    }

    @Override
    public List<String> getDescription(Player player) {
        return ImmutableList.of(
                "",
                "&7Some description",
                "&7BlA BLA",
                "",
                "&6Status: &aEnabled&7/&cDisabled"
        );
    }

    @Override
    public Material getMaterial(Player player) {
        return Material.BOOK_AND_QUILL;
    }

    @Override
    public void clicked(Player player, int slot, ClickType clickType) {
        player.chat("/tpm");
    }
}
