package com.hyzeria.hub.settings.buttons;

import com.google.common.collect.ImmutableList;
import org.bukkit.ChatColor;
import rip.mine.pivot.PivotConstants;
import rip.mine.pivot.util.CC;
import rip.mine.spartan.menu.Button;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;

import java.util.List;

public class MusicButton extends Button {

    @Override
    public String getName(Player player) {
        return CC.translate("&6&lRadio");
    }

    @Override
    public List<String> getDescription(Player player) {
        return ImmutableList.of(
                ChatColor.GRAY + PivotConstants.MENU_BAR,
                ChatColor.YELLOW + "Enables/Disables hub music",
                ChatColor.GRAY + PivotConstants.MENU_BAR
        );
    }

    @Override
    public Material getMaterial(Player player) {
        return Material.NOTE_BLOCK;
    }

    @Override
    public void clicked(Player player, int slot, ClickType clickType) {
        player.chat("/radio ");
    }
}