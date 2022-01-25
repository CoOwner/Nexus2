package com.hyzeria.hub.settings;

import com.google.common.collect.Maps;
import com.hyzeria.hub.settings.buttons.FlyButton;
import com.hyzeria.hub.settings.buttons.MusicButton;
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

        buttons.put(1, new PrivateMessagesButton());
        buttons.put(3, new PrivateSoundsButton());
        buttons.put(5, new FlyButton());
        buttons.put(7, new MusicButton());

        return buttons;
    }

    @Override
    public boolean isUpdateAfterClick() {
        return true;
    }
}
