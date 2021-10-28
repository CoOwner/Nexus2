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

public class PrivateMessagesButton extends Button {

    @Override
    public String getName(Player player) {
        return CC.translate("&6&lPrivate Sounds");
    }

    @Override
    public List<String> getDescription(Player player) {
        return ImmutableList.of(
                ChatColor.GRAY + PivotConstants.MENU_BAR,
                ChatColor.YELLOW + "Enables/Disables sound messages",
                ChatColor.YELLOW + "sent privately",
                ChatColor.GRAY + PivotConstants.MENU_BAR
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
