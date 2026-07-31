package polaris.api.module.impl.misc;

import java.util.UUID;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.common.ResourcePackSendS2CPacket;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientCommonNetworkHandler;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.aura.util.StopWatch;

public final class ServerRPSpoofer
extends Module {
    private final StopWatch counter = new StopWatch();
    private ResourcePackAction currentAction = ResourcePackAction.WAIT;
    private UUID resourcePackId;
    private ClientCommonNetworkHandler resourcePackListener;

    public ServerRPSpoofer() {
        super("Server RP Spoof", "Spoofs server resource pack acceptance.", ModuleCategory.MISC);
    }

    @Override
    protected void onDisable() {
        this.reset();
    }

    public boolean handleResourcePackPush(ClientCommonNetworkHandler listener, ResourcePackSendS2CPacket packet) {
        if (!this.isEnabled() || listener == null || packet == null) {
            return false;
        }
        this.resourcePackListener = listener;
        this.resourcePackId = packet.comp_2158();
        this.currentAction = ResourcePackAction.ACCEPT;
        this.processResourcePackAction();
        return true;
    }

    @SubscribeEvent(receiveCancelled=true)
    private void onTick(TickEvent event) {
        this.processResourcePackAction();
    }

    private void processResourcePackAction() {
        ClientPlayNetworkHandler playConnection;
        ClientCommonNetworkHandler connection = this.resourcePackListener;
        if (connection == null && (playConnection = mc.getNetworkHandler()) != null) {
            connection = playConnection;
        }
        if (connection == null || this.resourcePackId == null) {
            return;
        }
        if (this.currentAction == ResourcePackAction.ACCEPT) {
            connection.sendPacket((Packet)new ResourcePackStatusC2SPacket(this.resourcePackId, ResourcePackStatusC2SPacket.Status.ACCEPTED));
            this.currentAction = ResourcePackAction.SEND;
            this.counter.reset();
            return;
        }
        if (this.currentAction == ResourcePackAction.SEND && this.counter.finished(300.0)) {
            connection.sendPacket((Packet)new ResourcePackStatusC2SPacket(this.resourcePackId, ResourcePackStatusC2SPacket.Status.SUCCESSFULLY_LOADED));
            this.reset();
        }
    }

    private void reset() {
        this.currentAction = ResourcePackAction.WAIT;
        this.resourcePackId = null;
        this.resourcePackListener = null;
    }

    private static enum ResourcePackAction {
        ACCEPT,
        SEND,
        WAIT;

    }
}

