package com.hyzeria.hub.command;

import com.hyzeria.hub.settings.SettingsMenu;
import org.bukkit.entity.Player;
import rip.mine.spartan.command.Command;

public class SettingsCommand {

    @Command(names = {"settings", "personalsettings", "options"}, permission = "", description = "Open personal settings menu")
    public static void execute(Player player) {
        new SettingsMenu().openMenu(player);
    }
}
