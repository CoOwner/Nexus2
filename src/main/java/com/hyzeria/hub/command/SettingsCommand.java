package com.hyzeria.hub.command;

import com.hyzeria.hub.settings.SettingsMenu;
import com.hyzeria.nucleus.command.Command;
import org.bukkit.entity.Player;

public class SettingsCommand {

    @Command(names = {"settings", "personalsettings", "options"}, permission = "", description = "Open personal settings menu")
    public static void execute(Player player) {
        new SettingsMenu().openMenu(player);
    }
}
