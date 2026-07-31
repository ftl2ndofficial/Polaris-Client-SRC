package polaris.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.api.events.impl.CloseScreenEvent;
import polaris.api.events.impl.PlayerTravelEvent;
import polaris.api.events.impl.PushEvent;
import polaris.api.events.impl.UsingItemEvent;
import polaris.api.module.impl.combat.AuraModule;
import polaris.api.module.impl.combat.aura.AngleConnection;
import polaris.manager.Manager;
import polaris.utils.move.MoveUtil;

@Mixin(value={ClientPlayerEntity.class})
public abstract class ClientPlayerEntityMixin {
    @Shadow
    private float lastYawClient;
    @Shadow
    private float lastPitchClient;
    @Shadow
    @Final
    public ClientPlayNetworkHandler networkHandler;
    @Shadow
    @Final
    protected MinecraftClient client;
    @Unique
    private double cataclysm$prevX;
    @Unique
    private double cataclysm$prevZ;
    @Unique
    private float cataclysm$prevBodyYaw;

    @Shadow
    public abstract boolean isUsingItem();

    @Inject(method={"pushOutOfBlocks(DD)V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$pushOutOfBlocks(double x, double z, CallbackInfo ci) {
        PushEvent event = Manager.postEvent(new PushEvent(PushEvent.Type.BLOCK));
        if (event.isCancelled()) {
            ci.cancel();
        }
    }

    @Inject(method={"tickMovement()V"}, at={@At(value="INVOKE", target="Lnet/minecraft/Input;tick()V", shift=At.Shift.AFTER)}, require=0)
    private void cataclysm$onInputTick(CallbackInfo ci) {
        if (this.client.player != null) {
            Manager.postEvent(new PlayerTravelEvent(Vec3d.ZERO, false));
        }
    }

    @Redirect(method={"applyMovementSpeedFactors(Lnet/minecraft/Vec2f;)Lnet/minecraft/Vec2f;"}, at=@At(value="INVOKE", target="Lnet/minecraft/Vec2f;multiply(F)Lnet/minecraft/Vec2f;", ordinal=1), require=0)
    private Vec2f cataclysm$cancelItemSlowdown(Vec2f vec, float multiplier) {
        UsingItemEvent event = Manager.postEvent(new UsingItemEvent(0));
        ClientPlayerEntity player = (ClientPlayerEntity)this;
        if (event.isCancelled() && this.isUsingItem() && !player.hasVehicle()) {
            return vec.multiply(1.0f);
        }
        return vec.multiply(multiplier);
    }

    @Inject(method={"closeHandledScreen()V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$closeHandledScreenHook(CallbackInfo ci) {
        Screen screen = this.client.currentScreen;
        CloseScreenEvent event = Manager.postEvent(new CloseScreenEvent(screen));
        if (event.isCancelled()) {
            ci.cancel();
        }
    }

    @ModifyExpressionValue(method={"sendMovementPackets()V", "tick()V"}, at={@At(value="INVOKE", target="Lnet/minecraft/ClientPlayerEntity;getYaw()F")}, require=0)
    private float cataclysm$packetYaw(float original) {
        float bodyYaw;
        ClientPlayerEntity player = (ClientPlayerEntity)this;
        AngleConnection controller = AngleConnection.INSTANCE;
        if (!controller.shouldApplyPacketRotation()) {
            this.cataclysm$syncBodyYawCache(player, original);
            return original;
        }
        float yaw = controller.getPacketYaw();
        this.cataclysm$prevBodyYaw = bodyYaw = MoveUtil.calculateBodyYaw(yaw, this.cataclysm$prevBodyYaw, this.cataclysm$prevX, this.cataclysm$prevZ, player.getX(), player.getZ(), player.getHandSwingProgress(1.0f));
        this.cataclysm$prevX = player.getX();
        this.cataclysm$prevZ = player.getZ();
        player.setBodyYaw(bodyYaw);
        return yaw;
    }

    @Unique
    private void cataclysm$syncBodyYawCache(ClientPlayerEntity player, float yaw) {
        this.cataclysm$prevBodyYaw = yaw;
        this.cataclysm$prevX = player.getX();
        this.cataclysm$prevZ = player.getZ();
    }

    @ModifyExpressionValue(method={"sendMovementPackets()V", "tick()V"}, at={@At(value="INVOKE", target="Lnet/minecraft/ClientPlayerEntity;getPitch()F")}, require=0)
    private float cataclysm$packetPitch(float original) {
        AngleConnection controller = AngleConnection.INSTANCE;
        return controller.shouldApplyPacketRotation() ? controller.getPacketPitch() : original;
    }

    @Inject(method={"sendMovementPackets()V"}, at={@At(value="TAIL")})
    private void cataclysm$ensureSilentRotationPacket(CallbackInfo ci) {
        boolean rotationChanged;
        boolean queuedAuraAttack;
        AngleConnection controller = AngleConnection.INSTANCE;
        AuraModule aura = AuraModule.getInstance();
        boolean bl = queuedAuraAttack = aura != null && aura.hasQueuedAttack();
        if (!controller.shouldApplyPacketRotation()) {
            if (queuedAuraAttack) {
                aura.flushQueuedAttack();
            }
            return;
        }
        ClientPlayerEntity player = (ClientPlayerEntity)this;
        float yaw = controller.getPacketYaw();
        float pitch = controller.getPacketPitch();
        boolean bl2 = rotationChanged = Math.abs(yaw - this.lastYawClient) > 0.001f || Math.abs(pitch - this.lastPitchClient) > 0.001f;
        if (rotationChanged) {
            this.networkHandler.sendPacket((Packet)new PlayerMoveC2SPacket.LookAndOnGround(yaw, pitch, player.isOnGround(), player.horizontalCollision));
            this.lastYawClient = yaw;
            this.lastPitchClient = pitch;
        }
        if (queuedAuraAttack) {
            aura.flushQueuedAttack();
        }
    }
}

