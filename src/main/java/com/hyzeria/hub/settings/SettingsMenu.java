package com.hyzeria.hub.settings;

import com.google.common.collect.Maps;
import com.hyzeria.hub.settings.buttons.FlyButton;
import com.hyzeria.hub.settings.buttons.PrivateMessagesButton;
import com.hyzeria.hub.settings.buttons.PrivateSoundsButton;
import rip.mine.pivot.PivotConstants;
import rip.mine.spartan.menu.Button;

import org.bukkit.entity.Player;
import rip.mine.spartan.menu.Menu;

import java.util.Map;

public class SettingsMenu extends Menu {

    @Override
    public String getTitle(Player player) {
        return "Personal " + PivotConstants.SPLITTER + " Settings";
    }

    @Override
    public Map<Integer, Button> getButtons(Player player) {
        Map<Integer, Button> buttons = Maps.newHashMap();

        buttons.put(2, new PrivateMessagesButton());
        buttons.put(4, new PrivateSoundsButton());
        buttons.put(6, new FlyButton());

        return buttons;
    }

    @Override
    public boolean isUpdateAfterClick() {
        return true;
    }
}
