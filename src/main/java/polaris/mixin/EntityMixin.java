package polaris.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import polaris.api.events.impl.PlayerVelocityStrafeEvent;
import polaris.api.events.impl.PushEvent;
import polaris.api.module.impl.combat.HitBoxModule;
import polaris.api.module.impl.combat.aura.AngleConnection;
import polaris.api.module.impl.visual.NoRender;
import polaris.manager.Manager;
import polaris.utils.player.BaritoneMovementHelper;

@Mixin(value={Entity.class})
public abstract class EntityMixin {
    @Inject(method={"getBoundingBox()Lnet/minecraft/Box;"}, at={@At(value="RETURN")}, cancellable=true)
    private void cataclysm$expandCombatHitBox(CallbackInfoReturnable<Box> cir) {
        EntityMixin entityMixin = this;
        if (entityMixin instanceof LivingEntity) {
            LivingEntity living = (LivingEntity)entityMixin;
            cir.setReturnValue((Object)HitBoxModule.apply(living, (Box)cir.getReturnValue()));
        }
    }

    @Inject(method={"isGlowing()Z"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$disableGlow(CallbackInfoReturnable<Boolean> cir) {
        if (NoRender.shouldHideGlow() && this instanceof PlayerEntity) {
            cir.setReturnValue((Object)false);
        }
    }

    @Inject(method={"pushAwayFrom(Lnet/minecraft/Entity;)V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$handleEntityPush(Entity entity, CallbackInfo ci) {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        Entity self = (Entity)this;
        if (player == null || self != player && entity != player) {
            return;
        }
        PushEvent event = Manager.postEvent(new PushEvent(PushEvent.Type.COLLISION));
        if (event.isCancelled()) {
            ci.cancel();
        }
    }

    @Inject(method={"isPushedByFluids()Z"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$handleFluidPush(CallbackInfoReturnable<Boolean> cir) {
        if (!this.cataclysm$isLocalPlayer()) {
            return;
        }
        PushEvent event = Manager.postEvent(new PushEvent(PushEvent.Type.WATER));
        if (event.isCancelled()) {
            cir.setReturnValue((Object)false);
        }
    }

    @Redirect(method={"updateVelocity(FLnet/minecraft/Vec3d;)V"}, at=@At(value="INVOKE", target="Lnet/minecraft/Entity;movementInputToVelocity(Lnet/minecraft/Vec3d;FF)Lnet/minecraft/Vec3d;"), require=0)
    private Vec3d cataclysm$fixMoveRelative(Vec3d movementInput, float speed, float yaw) {
        if (this.cataclysm$isLocalPlayer()) {
            ClientPlayerEntity player = MinecraftClient.getInstance().player;
            if (BaritoneMovementHelper.isMovementControlled(player)) {
                return EntityMixin.cataclysm$getInputVector(movementInput, speed, yaw);
            }
            PlayerVelocityStrafeEvent event = Manager.postEvent(new PlayerVelocityStrafeEvent(movementInput, speed, yaw, EntityMixin.cataclysm$getInputVector(movementInput, speed, yaw)));
            return event.getVelocity();
        }
        return EntityMixin.cataclysm$getInputVector(movementInput, speed, yaw);
    }

    @ModifyVariable(method={"getRotationVector(FF)Lnet/minecraft/Vec3d;"}, at=@At(value="HEAD"), ordinal=0, argsOnly=true)
    private float cataclysm$packetPitch(float pitch) {
        if (this.cataclysm$isLocalPlayer() && AngleConnection.INSTANCE.shouldApplyPacketRotation()) {
            return AngleConnection.INSTANCE.getPacketPitch();
        }
        return pitch;
    }

    @ModifyVariable(method={"getRotationVector(FF)Lnet/minecraft/Vec3d;"}, at=@At(value="HEAD"), ordinal=1, argsOnly=true)
    private float cataclysm$packetYaw(float yaw) {
        if (this.cataclysm$isLocalPlayer() && AngleConnection.INSTANCE.shouldApplyPacketRotation()) {
            return AngleConnection.INSTANCE.getPacketYaw();
        }
        return yaw;
    }

    @Unique
    private boolean cataclysm$isLocalPlayer() {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        return player != null && this == player;
    }

    @Unique
    private static Vec3d cataclysm$getInputVector(Vec3d movementInput, float speed, float yaw) {
        double length = movementInput.lengthSquared();
        if (length < 1.0E-7) {
            return Vec3d.ZERO;
        }
        Vec3d scaled = (length > 1.0 ? movementInput.normalize() : movementInput).multiply((double)speed);
        float sin = MathHelper.sin((double)(yaw * ((float)Math.PI / 180)));
        float cos = MathHelper.cos((double)(yaw * ((float)Math.PI / 180)));
        return new Vec3d(scaled.x * (double)cos - scaled.z * (double)sin, scaled.y, scaled.z * (double)cos + scaled.x * (double)sin);
    }
}

