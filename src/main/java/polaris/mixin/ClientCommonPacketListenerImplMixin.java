package polaris.mixin;

import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.network.packet.s2c.common.KeepAliveS2CPacket;
import net.minecraft.network.packet.s2c.common.ResourcePackSendS2CPacket;
import net.minecraft.network.packet.s2c.common.CommonPingS2CPacket;
import net.minecraft.client.network.ClientCommonNetworkHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.api.events.impl.PacketEvent;
import polaris.api.module.ModuleManager;
import polaris.manager.Manager;

@Mixin(value={ClientCommonNetworkHandler.class})
public abstract class ClientCommonPacketListenerImplMixin {
    @Inject(method={"onResourcePackSend(Lnet/minecraft/ResourcePackSendS2CPacket;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void cataclysm$onResourcePackPush(ResourcePackSendS2CPacket packet, CallbackInfo ci) {
        boolean spoofed;
        PacketEvent event = Manager.postEvent(new PacketEvent(PacketEvent.Type.RECEIVE, (Packet<?>)packet));
        ModuleManager modules = Manager.getModules();
        boolean bl = spoofed = modules != null && modules.getServerRPSpoofer().map(spoofer -> spoofer.handleResourcePackPush((ClientCommonNetworkHandler)this, packet)).orElse(false) != false;
        if (event.isCancelled() || spoofed) {
            ci.cancel();
        }
    }

    @Inject(method={"onDisconnect(Lnet/minecraft/DisconnectS2CPacket;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void cataclysm$onDisconnect(DisconnectS2CPacket packet, CallbackInfo ci) {
        PacketEvent event = Manager.postEvent(new PacketEvent(PacketEvent.Type.RECEIVE, (Packet<?>)packet));
        if (event.isCancelled()) {
            ci.cancel();
        }
    }

    @Inject(method={"onKeepAlive(Lnet/minecraft/KeepAliveS2CPacket;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void cataclysm$onKeepAlive(KeepAliveS2CPacket packet, CallbackInfo ci) {
        PacketEvent event = Manager.postEvent(new PacketEvent(PacketEvent.Type.RECEIVE, (Packet<?>)packet));
        if (event.isCancelled()) {
            ci.cancel();
        }
    }

    @Inject(method={"onPing(Lnet/minecraft/CommonPingS2CPacket;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void cataclysm$onPing(CommonPingS2CPacket packet, CallbackInfo ci) {
        PacketEvent event = Manager.postEvent(new PacketEvent(PacketEvent.Type.RECEIVE, (Packet<?>)packet));
        if (event.isCancelled()) {
            ci.cancel();
        }
    }
}

