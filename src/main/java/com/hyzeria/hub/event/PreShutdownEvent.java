package com.hyzeria.hub.event;

import com.hyzeria.hub.util.EventUtil;
import org.bukkit.event.Cancellable;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PreShutdownEvent extends EventUtil implements Cancellable {
    private boolean cancelled;
}

