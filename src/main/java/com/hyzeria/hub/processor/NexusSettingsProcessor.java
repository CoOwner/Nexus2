package com.hyzeria.hub.processor;

import lombok.Data;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Location;
import xyz.mkotb.configapi.comment.Comment;


import java.util.Arrays;
import java.util.List;


@Data
public class NexusSettingsProcessor {



    @Comment("Should we block players from griefing the server?")
    private boolean antiGrief = true;


    private Location spawnLocation = null;



}