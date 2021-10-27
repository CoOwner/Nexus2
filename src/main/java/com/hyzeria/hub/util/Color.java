package com.hyzeria.hub.util;

import org.bukkit.ChatColor;

public class Color {

    public static String translate(String a) {
        return ChatColor.translateAlternateColorCodes('&', a);
    }
}
