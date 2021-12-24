package com.hyzeria.hub;

import lombok.experimental.UtilityClass;
import org.bukkit.ChatColor;

/**
 * @author Emily
 * @since 11/9/2021
 */

@UtilityClass
public class HubConstants {

    public static final String CHAT_PREFIX = ChatColor.GOLD + ChatColor.BOLD.toString() + "Nexus " + ChatColor.GRAY + ChatColor.BOLD + "»" + " " + ChatColor.AQUA;

    public static final String SERVER_NAME = "MineRIP";
    public static final String RULES_PAGE = "mine.rip/rules";

    public static final String DID_NOT_RULE_AGREE = ChatColor.RED + "Please reconnect once you've agreed to our rules.";
    public static final String RULE_AGREED = ChatColor.GREEN + "Thanks for agreeing to our rules, have fun!";

}