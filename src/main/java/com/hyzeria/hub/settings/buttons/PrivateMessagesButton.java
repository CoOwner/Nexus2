package com.hyzeria.hub.settings.buttons;

import com.google.common.collect.ImmutableList;
import com.hyzeria.nucleus.menu.Button;
import com.hyzeria.pivot.PivotConstants;
import com.hyzeria.pivot.util.CC;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;

import java.util.List;

public class PrivateMessagesButton extends Button {

    @Override
    public String getName(Player player) {
        return CC.translate("&6&lPrivate Messages");
    }

    @Override
    public List<String> getDescription(Player player) {
        return ImmutableList.of(
                ChatColor.GRAY + PivotConstants.MENU_BAR,
                ChatColor.YELLOW + "Enables/Disables messages",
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
