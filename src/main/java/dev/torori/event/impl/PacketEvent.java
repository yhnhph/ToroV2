package dev.torori.event.impl;

import dev.torori.event.Event;
import net.minecraft.network.Packet;

public class PacketEvent extends Event {
    private final Packet<? extends Object> packet;

    public PacketEvent(Packet<? extends Object> packet) {
        this.packet = packet;
    }
    
    public Packet<?> getPacket() {
        return packet;
    }
}