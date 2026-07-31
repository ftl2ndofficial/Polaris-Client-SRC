package polaris.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import polaris.api.events.impl.JumpEvent;
import polaris.api.events.impl.SwingDurationEvent;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.AngleConnection;
import polaris.api.module.impl.combat.aura.AngleConstructor;
import polaris.manager.Manager;

@Mixin(value={LivingEntity.class})
public abstract class LivingEntityMixin {
    @Shadow
    protected abstract double getEffectiveGravity();

    @ModifyExpressionValue(method={"jump()V"}, at={@At(value="INVOKE", target="Lnet/minecraft/LivingEntity;getYaw()F")}, require=0)
    private float cataclysm$jumpYaw(float original) {
        Angle angle;
        if (this == MinecraftClient.getInstance().player && AngleConnection.INSTANCE.isMoveCorrectionActive() && (angle = AngleConnection.INSTANCE.getMoveRotation()) != null) {
            return angle.getYaw();
        }
        return original;
    }

    @Inject(method={"jump()V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$jumpEvent(CallbackInfo ci) {
        ClientPlayerEntity player;
        JumpEvent event;
        LivingEntityMixin livingEntityMixin = this;
        if (livingEntityMixin instanceof ClientPlayerEntity && (event = Manager.postEvent(new JumpEvent((PlayerEntity)(player = (ClientPlayerEntity)livingEntityMixin)))).isCancelled()) {
            ci.cancel();
        }
    }

    @Inject(method={"getHandSwingDuration()I"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$swingDuration(CallbackInfoReturnable<Integer> cir) {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null || this != player) {
            return;
        }
        SwingDurationEvent event = Manager.postEvent(new SwingDurationEvent());
        if (!event.isCancelled()) {
            return;
        }
        float animation = event.getAnimation();
        animation = StatusEffectUtil.hasHaste((LivingEntity)player) ? (animation *= (float)(6 - (1 + StatusEffectUtil.getHasteAmplifier((LivingEntity)player)))) : (animation *= player.hasStatusEffect(StatusEffects.MINING_FATIGUE) ? (float)(6 + (1 + player.getStatusEffect(StatusEffects.MINING_FATIGUE).getAmplifier()) * 2) : 6.0f);
        cir.setReturnValue((Object)Math.max(1, (int)animation));
    }

    @Inject(method={"calcGlidingVelocity(Lnet/minecraft/Vec3d;)Lnet/minecraft/Vec3d;"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$fallFlyingMovement(Vec3d oldVelocity, CallbackInfoReturnable<Vec3d> cir) {
        if (this != MinecraftClient.getInstance().player) {
            return;
        }
        AngleConnection rotationManager = AngleConnection.INSTANCE;
        Angle rotation = rotationManager.getRotation();
        AngleConstructor plan = rotationManager.getCurrentRotationPlan();
        if (rotation == null || plan == null || !plan.isMoveCorrection() || plan.isChangeLook()) {
            return;
        }
        Vec3d look = rotation.toVector();
        float pitchRadians = rotation.getPitch() * ((float)Math.PI / 180);
        double lookHorizontal = Math.sqrt(look.x * look.x + look.z * look.z);
        double velocityHorizontal = oldVelocity.horizontalLength();
        double gravity = this.getEffectiveGravity();
        double pitchCosSq = MathHelper.square((double)Math.cos(pitchRadians));
        oldVelocity = oldVelocity.add(0.0, gravity * (-1.0 + pitchCosSq * 0.75), 0.0);
        if (oldVelocity.y < 0.0 && lookHorizontal > 0.0) {
            double fallPull = oldVelocity.y * -0.1 * pitchCosSq;
            oldVelocity = oldVelocity.add(look.x * fallPull / lookHorizontal, fallPull, look.z * fallPull / lookHorizontal);
        }
        if (pitchRadians < 0.0f && lookHorizontal > 0.0) {
            double lift = velocityHorizontal * (double)(-MathHelper.sin((double)pitchRadians)) * 0.04;
            oldVelocity = oldVelocity.add(-look.x * lift / lookHorizontal, lift * 3.2, -look.z * lift / lookHorizontal);
        }
        if (lookHorizontal > 0.0) {
            oldVelocity = oldVelocity.add((look.x / lookHorizontal * velocityHorizontal - oldVelocity.x) * 0.1, 0.0, (look.z / lookHorizontal * velocityHorizontal - oldVelocity.z) * 0.1);
        }
        cir.setReturnValue((Object)oldVelocity.multiply((double)0.99f, (double)0.98f, (double)0.99f));
        cir.cancel();
    }
}

