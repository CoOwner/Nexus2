package com.hyzeria.hub.command;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.CommandHelp;
import co.aikar.commands.annotation.*;
import com.hyzeria.hub.Hub;
import com.hyzeria.hub.command.annotation.Service;
import com.hyzeria.hub.menu.SetupHubMenu;
import com.hyzeria.hub.util.file.DispatchFile;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Service
@CommandAlias("nexus")
@RequiredArgsConstructor
@CommandPermission("pivot.admin")
public class NexusCommand extends BaseCommand {

    private final Hub plugin;

    @Default
    @HelpCommand
    @Syntax("[page]")
    public void onHelp(CommandHelp help) {
        help.showHelp();
    }

    @Subcommand("setup")
    @Description("Launch the hub setup panel.")
    @CommandPermission("pear.command.pear.subcommand.setup")
    public void onSetup(Player sender) {
        new SetupHubMenu(this.plugin).openMenu(sender);
    }



//    @Subcommand("reload")
//    @Description("Reload the plugin.")
//    @CommandPermission("pear.command.pear.subcommand.reload")
//    public void onReload(Player sender) {
//        this.plugin.reload();
//        sender.sendMessage("§aReloaded the plugin.");
//    }
}
