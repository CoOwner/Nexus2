package com.hyzeria.hub.command;

import com.hyzeria.hub.cosmetics.CosmeticsMenu;
import org.bukkit.entity.Player;
import rip.mine.spartan.command.Command;

public class CosmeticsCommand {

    @Command(names = {"cosmetics"}, permission = "", description = "Open cosmetics menu")
    public static void execute(Player player) {
        new CosmeticsMenu().openMenu(player);
    }
}
