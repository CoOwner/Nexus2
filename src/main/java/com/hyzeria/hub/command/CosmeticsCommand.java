package com.hyzeria.hub.command;

import com.hyzeria.hub.cosmetics.CosmeticsMenu;
import com.hyzeria.nucleus.command.Command;
import org.bukkit.entity.Player;

public class CosmeticsCommand {

    @Command(names = {"cosmetics"}, permission = "", description = "Open cosmetics menu")
    public static void execute(Player player) {
        new CosmeticsMenu().openMenu(player);
    }
}
