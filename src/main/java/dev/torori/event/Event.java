package dev.torori.event;

import dev.torori.Toro;

public class Event {
    public boolean cancelled = false;

    public boolean isCancelled() {
        return cancelled;
    }

    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    public void call() {
        Toro.featureManager.onEvent(this);
    }
}