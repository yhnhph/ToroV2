package dev.torori.event.impl;

import dev.torori.event.Event;
import net.minecraft.network.Packet;

public class EventSendPacket extends Event {
    public Packet<? extends Object> packet;
    
    public EventSendPacket(Packet<? extends Object> packet) {
        this.packet = packet;
    }

    public Packet<? extends Object> getPacket() {
        return packet;
    }
    
    public void setPacket(Packet<? extends Object> packet) {
        this.packet = packet;
    }

}