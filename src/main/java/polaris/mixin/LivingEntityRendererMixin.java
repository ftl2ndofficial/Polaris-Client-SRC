package polaris.mixin;

import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.api.module.impl.combat.aura.AngleConnection;
import polaris.api.module.impl.visual.ESP;
import polaris.api.module.impl.visual.PrismESP;
import polaris.api.module.impl.visual.SeeInvisible;

@Mixin(value={LivingEntityRenderer.class})
public abstract class LivingEntityRendererMixin<S extends LivingEntityRenderState, M extends EntityModel<? super S>> {
    @Inject(method={"updateRenderState(Lnet/minecraft/LivingEntity;Lnet/minecraft/LivingEntityRenderState;F)V"}, at={@At(value="TAIL")}, require=0)
    private void updateRenderStateHook(LivingEntity entity, S state, float tickDelta, CallbackInfo ci) {
        if (PrismESP.shouldHidePlayers() && entity instanceof PlayerEntity && entity != MinecraftClient.getInstance().player) {
            ((LivingEntityRenderState)state).invisible = true;
            ((LivingEntityRenderState)state).invisibleToPlayer = true;
        }
        if (SeeInvisible.shouldRenderInvisible() && entity.isInvisible()) {
            ((LivingEntityRenderState)state).invisible = false;
            ((LivingEntityRenderState)state).invisibleToPlayer = false;
        }
        if (ESP.shouldHideVanillaName((Entity)entity)) {
            ((LivingEntityRenderState)state).displayName = null;
            if (state instanceof PlayerEntityRenderState) {
                PlayerEntityRenderState avatarState = (PlayerEntityRenderState)state;
                avatarState.playerName = null;
            }
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || entity != client.player || client.currentScreen instanceof HandledScreen) {
            return;
        }
        AngleConnection controller = AngleConnection.INSTANCE;
        if (controller.getFakeAngle() != null) {
            float prevHeadYaw = controller.getPreviousFakeRotation().getYaw();
            float currHeadYaw = controller.getFakeRotation().getYaw();
            float prevPitch = controller.getPreviousFakeRotation().getPitch();
            float currPitch = controller.getFakeRotation().getPitch();
            float prevBodyYaw = controller.getPreviousFakeBodyYaw();
            float currBodyYaw = controller.getFakeBodyYaw();
            float headYaw = MathHelper.lerpAngleDegrees((float)tickDelta, (float)prevHeadYaw, (float)currHeadYaw);
            float pitch = MathHelper.clamp((float)MathHelper.lerp((float)tickDelta, (float)prevPitch, (float)currPitch), (float)-90.0f, (float)90.0f);
            float bodyYaw = MathHelper.lerpAngleDegrees((float)tickDelta, (float)prevBodyYaw, (float)currBodyYaw);
            float maxHeadRotation = 52.0f;
            float headBodyDiff = MathHelper.wrapDegrees((float)(headYaw - bodyYaw));
            if (Math.abs(headBodyDiff) > maxHeadRotation) {
                bodyYaw = headYaw - (float)MathHelper.sign((double)headBodyDiff) * maxHeadRotation;
            }
            ((LivingEntityRenderState)state).bodyYaw = bodyYaw;
            ((LivingEntityRenderState)state).relativeHeadYaw = MathHelper.clamp((float)MathHelper.wrapDegrees((float)(headYaw - bodyYaw)), (float)(-maxHeadRotation), (float)maxHeadRotation);
            ((LivingEntityRenderState)state).pitch = pitch;
            return;
        }
        if (controller.getCurrentAngle() != null) {
            float headYaw = MathHelper.lerpAngleDegrees((float)tickDelta, (float)controller.getPreviousRotation().getYaw(), (float)controller.getRotation().getYaw());
            float pitch = MathHelper.lerp((float)tickDelta, (float)controller.getPreviousRotation().getPitch(), (float)controller.getRotation().getPitch());
            float maxHeadRotation = 52.0f;
            ((LivingEntityRenderState)state).relativeHeadYaw = MathHelper.clamp((float)MathHelper.wrapDegrees((float)(headYaw - ((LivingEntityRenderState)state).bodyYaw)), (float)(-maxHeadRotation), (float)maxHeadRotation);
            ((LivingEntityRenderState)state).pitch = MathHelper.clamp((float)pitch, (float)-90.0f, (float)90.0f);
        }
    }
}

