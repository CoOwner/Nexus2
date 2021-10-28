package com.hyzeria.hub.settings.buttons;

import com.google.common.collect.ImmutableList;
//import com.hyzeria.nucleus.menu.Button;
//import com.hyzeria.pivot.PivotConstants;
//import com.hyzeria.pivot.util.CC;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import rip.mine.pivot.PivotConstants;
import rip.mine.pivot.util.CC;
import rip.mine.spartan.menu.Button;

import java.util.List;

public class FlyButton extends Button {

    @Override
    public String getName(Player player) {
        return CC.translate("&a&lFly Ability");
    }

    @Override
    public List<String> getDescription(Player player) {
        return ImmutableList.of(
                ChatColor.GRAY + PivotConstants.MENU_BAR,
                ChatColor.YELLOW + "Enables/Disables the",
                ChatColor.YELLOW + "ability to fly",
                ChatColor.GRAY + PivotConstants.MENU_BAR
        );
    }

    @Override
    public Material getMaterial(Player player) {
        return Material.FEATHER;
    }

    @Override
    public void clicked(Player player, int slot, ClickType clickType) {

        if (player.hasPermission("donator")) {
            player.setAllowFlight(!player.getAllowFlight());
        }
    }
}
