package polaris.mixin;
import polaris.module.misc.auction.*;
import polaris.module.misc.auction.AuctionItem;
import polaris.module.misc.auction.AuctionCategory;

import polaris.module.Module;
import polaris.event.Event;
import polaris.setting.Setting;


import polaris.module.*;
import polaris.module.combat.*;
import polaris.module.movement.*;
import polaris.module.visual.*;
import polaris.module.player.*;
import polaris.module.misc.*;
import polaris.setting.*;
import polaris.gui.*;
import polaris.event.*;
import polaris.render.*;
import polaris.manager.*;
import polaris.util.*;
import polaris.core.*;


import polaris.manager.RotationManager;
import polaris.module.visual.EspModule;
import polaris.module.visual.SeeInvisibleModule;
import polaris.module.visual.PrismespModule;
import polaris.core.ouiwqjRDQmwv18jFJ;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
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

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin<S extends LivingEntityRenderState, M extends EntityModel<? super S>> {
   @Inject(method = "updateRenderState(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;F)V", at = @At("TAIL"), require = 0)
   private void updateRenderStateHook(LivingEntity entity, S state, float tickDelta, CallbackInfo ci) {
      if (PrismespModule.shouldHidePlayers() && entity instanceof PlayerEntity && entity != MinecraftClient.getInstance().player) {
         state.invisible = true;
         state.invisibleToPlayer = true;
      }

      if (SeeInvisibleModule.shouldRenderInvisible() && entity.isInvisible()) {
         state.invisible = false;
         state.invisibleToPlayer = false;
      }

      if (EspModule.shouldHideVanillaName(entity)) {
         state.displayName = null;
         if (state instanceof PlayerEntityRenderState avatarState) {
            avatarState.playerName = null;
         }
      }

      MinecraftClient client = MinecraftClient.getInstance();
      if (state instanceof ouiwqjRDQmwv18jFJ access) {
         access.polaris$setLocalPlayer(entity == client.player);
         access.polaris$setPlayerId(entity.getUuid());
      }

      if (client.player != null && entity == client.player && !(client.currentScreen instanceof HandledScreen)) {
         RotationManager controller = RotationManager.INSTANCE;
         if (controller.getFakeAngle() != null) {
            float prevHeadYaw = controller.getPreviousFakeRotation().getYaw();
            float currHeadYaw = controller.getFakeRotation().getYaw();
            float prevPitch = controller.getPreviousFakeRotation().getPitch();
            float currPitch = controller.getFakeRotation().getPitch();
            float prevBodyYaw = controller.getPreviousFakeBodyYaw();
            float currBodyYaw = controller.getFakeBodyYaw();
            float headYaw = MathHelper.lerpAngleDegrees(tickDelta, prevHeadYaw, currHeadYaw);
            float pitch = MathHelper.clamp(MathHelper.lerp(tickDelta, prevPitch, currPitch), -90.0F, 90.0F);
            float bodyYaw = MathHelper.lerpAngleDegrees(tickDelta, prevBodyYaw, currBodyYaw);
            float maxHeadRotation = 52.0F;
            float headBodyDiff = MathHelper.wrapDegrees(headYaw - bodyYaw);
            if (Math.abs(headBodyDiff) > maxHeadRotation) {
               bodyYaw = headYaw - MathHelper.sign(headBodyDiff) * maxHeadRotation;
            }

            state.bodyYaw = bodyYaw;
            state.relativeHeadYaw = MathHelper.clamp(MathHelper.wrapDegrees(headYaw - bodyYaw), -maxHeadRotation, maxHeadRotation);
            state.pitch = pitch;
         } else {
            if (controller.getCurrentAngle() != null) {
               float headYaw = MathHelper.lerpAngleDegrees(tickDelta, controller.getPreviousRotation().getYaw(), controller.getRotation().getYaw());
               float pitch = MathHelper.lerp(tickDelta, controller.getPreviousRotation().getPitch(), controller.getRotation().getPitch());
               float maxHeadRotation = 52.0F;
               state.relativeHeadYaw = MathHelper.clamp(MathHelper.wrapDegrees(headYaw - state.bodyYaw), -maxHeadRotation, maxHeadRotation);
               state.pitch = MathHelper.clamp(pitch, -90.0F, 90.0F);
            }
         }
      }
   }
}
