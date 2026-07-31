package polaris.api.module.impl.player;

import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.KeepAliveC2SPacket;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.PacketEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.NumberSetting;

public final class FakePing
extends Module {
    private final NumberSetting pingDelay = this.register(new NumberSetting("Ping Delay", "Delays keep alive packets sent back to the server.", 1000.0, 0.0, 10000.0, 50.0));
    private final Deque<PendingKeepAlive> pendingKeepAlives = new ArrayDeque<PendingKeepAlive>();
    private boolean releasing;

    public FakePing() {
        super("Fake Ping", "Artificially delays keep alive packets.", ModuleCategory.PLAYER);
    }

    @Override
    protected void onEnable() {
        this.pendingKeepAlives.clear();
        this.releasing = false;
    }

    @Override
    protected void onDisable() {
        this.flushPendingKeepAlives();
        this.pendingKeepAlives.clear();
        this.releasing = false;
    }

    @SubscribeEvent
    private void onPacket(PacketEvent event) {
        if (!event.isSend() || this.releasing || FakePing.mc.player == null) {
            return;
        }
        if (event.getPacket() instanceof KeepAliveC2SPacket || event.getPacket() instanceof CommonPongC2SPacket) {
            this.queuePacket(event.getPacket());
            event.cancel();
        }
    }

    @SubscribeEvent
    private void onTick(TickEvent.Pre event) {
        if (FakePing.mc.player == null || mc.getNetworkHandler() == null) {
            this.pendingKeepAlives.clear();
            return;
        }
        long now = System.currentTimeMillis();
        while (!this.pendingKeepAlives.isEmpty() && this.pendingKeepAlives.peekFirst().sendAtMs() <= now) {
            this.sendQueuedPacket(this.pendingKeepAlives.removeFirst().packet());
        }
    }

    private void queuePacket(Packet<?> packet) {
        long sendAtMs = System.currentTimeMillis() + Math.max(0L, Math.round((Double)this.pingDelay.getValue()));
        this.pendingKeepAlives.addLast(new PendingKeepAlive(packet, sendAtMs));
    }

    private void flushPendingKeepAlives() {
        if (mc.getNetworkHandler() == null) {
            return;
        }
        while (!this.pendingKeepAlives.isEmpty()) {
            this.sendQueuedPacket(this.pendingKeepAlives.removeFirst().packet());
        }
    }

    private void sendQueuedPacket(Packet<?> packet) {
        this.releasing = true;
        try {
            mc.getNetworkHandler().sendPacket(packet);
        }
        finally {
            this.releasing = false;
        }
    }

    private record PendingKeepAlive(Packet<?> packet, long sendAtMs) {
    }
}

