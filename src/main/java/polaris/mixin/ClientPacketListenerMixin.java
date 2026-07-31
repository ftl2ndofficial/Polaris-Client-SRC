package polaris.mixin;

import net.minecraft.util.Formatting;
import net.minecraft.text.Text;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.GameStateChangeS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ItemPickupAnimationS2CPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.text.MutableText;
import net.minecraft.network.packet.s2c.play.DeathMessageS2CPacket;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.api.events.impl.ChatEvent;
import polaris.api.events.impl.PacketEvent;
import polaris.manager.Manager;
import polaris.utils.network.Network;
import polaris.utils.sounds.SoundManager;

@Mixin(value={ClientPlayNetworkHandler.class})
public abstract class ClientPacketListenerMixin {
    @Inject(method={"sendChatMessage(Ljava/lang/String;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void cataclysm$onSendChat(String message, CallbackInfo ci) {
        ChatEvent event = Manager.postEvent(new ChatEvent(message));
        if (event.isCancelled()) {
            ci.cancel();
        }
    }

    @Inject(method={"onPlayerPositionLook(Lnet/minecraft/PlayerPositionLookS2CPacket;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void cataclysm$onMovePlayer(PlayerPositionLookS2CPacket packet, CallbackInfo ci) {
        PacketEvent event = Manager.postEvent(new PacketEvent(PacketEvent.Type.RECEIVE, (Packet<?>)packet));
        if (event.isCancelled()) {
            ci.cancel();
        }
    }

    @Inject(method={"onWorldTimeUpdate(Lnet/minecraft/WorldTimeUpdateS2CPacket;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void cataclysm$onSetTime(WorldTimeUpdateS2CPacket packet, CallbackInfo ci) {
        if (!MinecraftClient.getInstance().isOnThread()) {
            return;
        }
        Network.handleTimePacket();
        PacketEvent event = Manager.postEvent(new PacketEvent(PacketEvent.Type.RECEIVE, (Packet<?>)packet));
        if (event.isCancelled()) {
            ci.cancel();
        }
    }

    @Inject(method={"onEntityVelocityUpdate(Lnet/minecraft/EntityVelocityUpdateS2CPacket;)V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$onSetEntityMotion(EntityVelocityUpdateS2CPacket packet, CallbackInfo ci) {
        PacketEvent event = Manager.postEvent(new PacketEvent(PacketEvent.Type.RECEIVE, (Packet<?>)packet));
        if (event.isCancelled()) {
            ci.cancel();
        }
    }

    @Inject(method={"onGameMessage(Lnet/minecraft/GameMessageS2CPacket;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void cataclysm$onSystemChat(GameMessageS2CPacket packet, CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (!mc.isOnThread()) {
            return;
        }
        PacketEvent event = Manager.postEvent(new PacketEvent(PacketEvent.Type.RECEIVE, (Packet<?>)packet));
        if (event.isCancelled()) {
            ci.cancel();
            return;
        }
        if (mc.player == null) {
            return;
        }
        String msg = packet.comp_763().getString();
        String name = mc.player.getName().getString();
        if (name.isEmpty()) {
            return;
        }
        int idx = msg.toLowerCase().indexOf(name.toLowerCase());
        if (idx < 0) {
            return;
        }
        SoundManager.playSoundDirect(SoundManager.ACCOUNTSWITCH, 1.0f, 1.0f);
        String before = msg.substring(0, idx);
        String namePart = msg.substring(idx, idx + name.length());
        String after = msg.substring(idx + name.length());
        MutableText colored = Text.empty();
        if (!before.isEmpty()) {
            colored.append((Text)Text.literal((String)before));
        }
        colored.append((Text)Text.literal((String)namePart).formatted(Formatting.GOLD));
        if (!after.isEmpty()) {
            colored.append((Text)Text.literal((String)after));
        }
        ci.cancel();
        if (mc.inGameHud != null && mc.inGameHud.getChatHud() != null) {
            mc.inGameHud.getChatHud().addMessage((Text)colored);
        }
    }

    @Inject(method={"onDeathMessage(Lnet/minecraft/DeathMessageS2CPacket;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void cataclysm$onPlayerCombatKill(DeathMessageS2CPacket packet, CallbackInfo ci) {
        PacketEvent event = Manager.postEvent(new PacketEvent(PacketEvent.Type.RECEIVE, (Packet<?>)packet));
        if (event.isCancelled()) {
            ci.cancel();
        }
    }

    @Inject(method={"onItemPickupAnimation(Lnet/minecraft/ItemPickupAnimationS2CPacket;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void cataclysm$onTakeItemEntity(ItemPickupAnimationS2CPacket packet, CallbackInfo ci) {
        PacketEvent event = Manager.postEvent(new PacketEvent(PacketEvent.Type.RECEIVE, (Packet<?>)packet));
        if (event.isCancelled()) {
            ci.cancel();
        }
    }

    @Inject(method={"onScreenHandlerSlotUpdate(Lnet/minecraft/ScreenHandlerSlotUpdateS2CPacket;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void cataclysm$onContainerSetSlot(ScreenHandlerSlotUpdateS2CPacket packet, CallbackInfo ci) {
        PacketEvent event = Manager.postEvent(new PacketEvent(PacketEvent.Type.RECEIVE, (Packet<?>)packet));
        if (event.isCancelled()) {
            ci.cancel();
        }
    }

    @Inject(method={"onChunkDeltaUpdate(Lnet/minecraft/ChunkDeltaUpdateS2CPacket;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void cataclysm$onChunkBlocksUpdate(ChunkDeltaUpdateS2CPacket packet, CallbackInfo ci) {
        PacketEvent event = Manager.postEvent(new PacketEvent(PacketEvent.Type.RECEIVE, (Packet<?>)packet));
        if (event.isCancelled()) {
            ci.cancel();
        }
    }

    @Inject(method={"onOpenScreen(Lnet/minecraft/OpenScreenS2CPacket;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void cataclysm$onOpenScreen(OpenScreenS2CPacket packet, CallbackInfo ci) {
        PacketEvent event = Manager.postEvent(new PacketEvent(PacketEvent.Type.RECEIVE, (Packet<?>)packet));
        if (event.isCancelled()) {
            ci.cancel();
        }
    }

    @Inject(method={"onGameStateChange(Lnet/minecraft/GameStateChangeS2CPacket;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void cataclysm$onGameEvent(GameStateChangeS2CPacket packet, CallbackInfo ci) {
        PacketEvent event = Manager.postEvent(new PacketEvent(PacketEvent.Type.RECEIVE, (Packet<?>)packet));
        if (event.isCancelled()) {
            ci.cancel();
        }
    }

    @Inject(method={"onEntityStatus(Lnet/minecraft/EntityStatusS2CPacket;)V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$onEntityEvent(EntityStatusS2CPacket packet, CallbackInfo ci) {
        PacketEvent event = Manager.postEvent(new PacketEvent(PacketEvent.Type.RECEIVE, (Packet<?>)packet));
        if (event.isCancelled()) {
            ci.cancel();
        }
    }
}

