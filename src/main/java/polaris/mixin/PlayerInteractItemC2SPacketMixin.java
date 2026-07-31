package polaris.mixin;

import net.minecraft.util.Hand;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.api.module.impl.combat.aura.AngleConnection;

@Mixin(value={PlayerInteractItemC2SPacket.class})
public abstract class PlayerInteractItemC2SPacketMixin {
    @Mutable
    @Shadow
    @Final
    private float yaw;
    @Mutable
    @Shadow
    @Final
    private float pitch;

    @Inject(method={"<init>(Lnet/minecraft/Hand;IFF)V"}, at={@At(value="RETURN")}, require=0)
    private void cataclysm$modifyUseItemRotation(Hand hand, int sequence, float yaw, float pitch, CallbackInfo ci) {
        AngleConnection controller = AngleConnection.INSTANCE;
        if (controller.shouldApplyPacketRotation()) {
            this.yaw = controller.getPacketYaw();
            this.pitch = controller.getPacketPitch();
        }
    }
}

