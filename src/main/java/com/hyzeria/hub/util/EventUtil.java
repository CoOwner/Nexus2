package com.hyzeria.hub.util;


import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import rip.mine.pivot.Pivot;

public class EventUtil extends Event {

    private static HandlerList handlers = new HandlerList();

    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

    public void call() {
        Pivot.INSTANCE.getServer().getPluginManager().callEvent(this);
    }
}
