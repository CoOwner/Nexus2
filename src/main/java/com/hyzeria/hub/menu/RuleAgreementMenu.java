package com.hyzeria.hub.menu;

import com.hyzeria.hub.util.builder.ItemBuilder;
import com.hyzeria.hub.util.external.Button;
import com.hyzeria.hub.util.external.Menu;
import com.hyzeria.hub.HubConstants;
import com.hyzeria.hub.Hub;
import com.hyzeria.hub.player.impl.PersistentNexusPlayer;
import lombok.RequiredArgsConstructor;
import me.lucko.helper.Schedulers;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;


@RequiredArgsConstructor
public class RuleAgreementMenu extends Menu {

    private final Hub plugin;

    @Override
    public String getTitle(Player player) {
        return "Welcome to " + HubConstants.SERVER_NAME;
    }

    @Override
    public Map<Integer, Button> getButtons(Player player) {
        final Map<Integer, Button> buttonMap = new HashMap<>();
        final PersistentNexusPlayer pearPlayer = this.plugin.getPersistentPlayerCache().getByPlayer(player);

        buttonMap.put(2, new ItemBuilder(Material.CARPET)
                .setDisplayName(ChatColor.GREEN + "Yes")
                .setDurability(5)
                .toButton((player1, clickType) -> {
                    pearPlayer.setRuleAgreed(true);
                    pearPlayer.save();

                    player1.closeInventory();
                    player1.sendMessage(HubConstants.RULE_AGREED);
                })
        );

        buttonMap.put(4, new ItemBuilder(Material.BOOK)
                .setDisplayName(ChatColor.GOLD + HubConstants.SERVER_NAME + " Rules")
                .addLore(
                        ChatColor.GRAY + "Before you can play on",
                        ChatColor.GRAY + "our server, do you",
                        ChatColor.GRAY + "agree with our rules?",
                        "",
                        ChatColor.GRAY + "Network Guidelines:",
                        ChatColor.WHITE + HubConstants.RULES_PAGE,
                        "",
                        ChatColor.YELLOW + "[Click one of the buttons]"
                )
                .toButton()
        );

        buttonMap.put(6, new ItemBuilder(Material.CARPET)
                .setDisplayName(ChatColor.RED + "No")
                .setDurability(14)
                .toButton((player1, clickType) -> {
                    player1.kickPlayer(HubConstants.DID_NOT_RULE_AGREE);
                })
        );

        for (int i = 0; i <= 8; i++) {
            buttonMap.putIfAbsent(i, Hub.GLASS);
        }

        return buttonMap;
    }

    @Override
    public void onClose(Player player) {
        final PersistentNexusPlayer pearPlayer = this.plugin.getPersistentPlayerCache().getByPlayer(player);

        if (!pearPlayer.isRuleAgreed()) {
            Schedulers.sync().runLater(() -> {
                new RuleAgreementMenu(this.plugin).openMenu(player);
            }, 1L);
        }
    }
}