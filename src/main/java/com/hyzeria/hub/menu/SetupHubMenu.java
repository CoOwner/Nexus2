package com.hyzeria.hub.menu;

import com.hyzeria.hub.Hub;
import com.hyzeria.hub.HubConstants;
import com.hyzeria.hub.util.builder.ItemBuilder;
import com.hyzeria.hub.util.external.Button;
import com.hyzeria.hub.util.external.Menu;

import lombok.RequiredArgsConstructor;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

@RequiredArgsConstructor
public class SetupHubMenu extends Menu {

    private final Hub plugin;

    @Override
    public String getTitle(Player player) {
        return "Nexus Manager » Main";
    }

    @Override
    public Map<Integer, Button> getButtons(Player player) {
        final Map<Integer, Button> buttonMap = new HashMap<>();

        buttonMap.put(0, new ItemBuilder(Material.INK_SACK, 8)
                .setDisplayName(ChatColor.GREEN + "Set Spawn")
                .addLore(
                        ChatColor.GRAY + "Modify the spawn location.",
                        "",
                        ChatColor.YELLOW + "[Click to set the spawn]"
                ).toButton((player1, clickType) -> {
                    this.plugin.getSettingsProcessor().setSpawnLocation(player1.getLocation());

                    player1.closeInventory();
                    player1.sendMessage(HubConstants.CHAT_PREFIX + ChatColor.GREEN + "You've set the hub spawn location.");
                })
        );


        return buttonMap;
    }
}