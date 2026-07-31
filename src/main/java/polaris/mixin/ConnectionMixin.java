package polaris.mixin;

import io.netty.channel.ChannelFutureListener;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.Packet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.api.events.impl.PacketEvent;
import polaris.manager.Manager;

@Mixin(value={ClientConnection.class})
public abstract class ConnectionMixin {
    @Inject(method={"sendImmediately(Lnet/minecraft/Packet;Lio/netty/channel/ChannelFutureListener;Z)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void cataclysm$onSendPacket(Packet<?> packet, ChannelFutureListener listener, boolean flush, CallbackInfo ci) {
        try {
            PacketEvent event = Manager.postEvent(new PacketEvent(PacketEvent.Type.SEND, packet));
            if (event.isCancelled()) {
                ci.cancel();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

