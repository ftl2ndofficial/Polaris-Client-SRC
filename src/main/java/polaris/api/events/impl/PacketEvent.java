package polaris.api.events.impl;

import net.minecraft.network.packet.Packet;
import polaris.api.events.CancellableEvent;

public final class PacketEvent
extends CancellableEvent {
    private final Type type;
    private final Packet<?> packet;

    public PacketEvent(Type type, Packet<?> packet) {
        this.type = type;
        this.packet = packet;
    }

    public Type getType() {
        return this.type;
    }

    public Packet<?> getPacket() {
        return this.packet;
    }

    public boolean isSend() {
        return this.type == Type.SEND;
    }

    public boolean isReceive() {
        return this.type == Type.RECEIVE;
    }

    public static enum Type {
        SEND,
        RECEIVE;

    }
}

