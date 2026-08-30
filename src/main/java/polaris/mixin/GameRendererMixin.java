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


import polaris.core.CGVRFZQvwbk;
import polaris.module.visual.AspectRatioModule;
import polaris.module.visual.HandtweakerModule;
import polaris.module.player.NoEntityTraceModule;
import polaris.core.WXd8WYDVZT8aKHy6OO;
import polaris.module.visual.KillEffectModule;
import polaris.module.visual.MotionblurModule;
import polaris.core.rmQUkw6BvfSi;
import polaris.module.visual.NoRenderModule;
import polaris.core.rttXtkWFxriGeurv;
import polaris.module.visual.AmbienceModule;
import polaris.core.yMuiXdKFYIGLG;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.HitResult;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
   @Shadow
   @Final
   private MinecraftClient client;
   @Shadow
   @Final
   private GuiRenderState guiState;

   @Inject(
      method = "render(Lnet/minecraft/client/render/RenderTickCounter;Z)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/render/GuiRenderer;render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V", shift = Shift.BEFORE),
      require = 0
   )
   private void cataclysm$renderGuiOverlay(RenderTickCounter deltaTracker, boolean tick, CallbackInfo ci) {
      try {
         MotionblurModule.applyIfActive();
         this.cataclysm$applyWorldSaturation();
         WXd8WYDVZT8aKHy6OO.renderBackdrop();
         if (!rttXtkWFxriGeurv.shouldRender(this.client)) {
            return;
         }

         Screen screen = this.client.currentScreen;
         if (screen != null && !(screen instanceof rmQUkw6BvfSi) && !(screen instanceof ChatScreen)) {
            return;
         }

         if (screen instanceof ChatScreen) {
            rttXtkWFxriGeurv.renderChatOverlay(this.client, this.cataclysm$newGuiGraphics(), deltaTracker.getTickProgress(false));
            return;
         }

         rttXtkWFxriGeurv.renderGameHud(this.client, this.cataclysm$newGuiGraphics(), deltaTracker.getTickProgress(false));
         if (!rmQUkw6BvfSi.shouldRenderOverlay()) {
            return;
         }

         DrawContext graphics = this.cataclysm$newGuiGraphics();
         rmQUkw6BvfSi.renderPanels(graphics, this.client.getWindow().getScaledWidth(), this.client.getWindow().getScaledHeight());
      } catch (Throwable var6) {
      }
   }

   @Inject(
      method = "render(Lnet/minecraft/client/render/RenderTickCounter;Z)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/Screen;renderWithTooltip(Lnet/minecraft/client/gui/DrawContext;IIF)V", shift = Shift.BEFORE),
      require = 0
   )
   private void cataclysm$renderHudBehindScreen(RenderTickCounter deltaTracker, boolean tick, CallbackInfo ci) {
      if (rttXtkWFxriGeurv.shouldRender(this.client)) {
         Screen screen = this.client.currentScreen;
         if (screen != null && !(screen instanceof ChatScreen) && !(screen instanceof rmQUkw6BvfSi)) {
            rttXtkWFxriGeurv.renderScreenBackground(this.client, this.cataclysm$newGuiGraphics(), deltaTracker.getTickProgress(false));
         }
      }
   }

   @Inject(
      method = "render(Lnet/minecraft/client/render/RenderTickCounter;Z)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/InGameHud;render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V", shift = Shift.BEFORE),
      require = 0
   )
   private void cataclysm$renderDrawLayerBelowVanillaHud(RenderTickCounter deltaTracker, boolean tick, CallbackInfo ci) {
      if (rttXtkWFxriGeurv.shouldRender(this.client)) {
         rttXtkWFxriGeurv.renderGameDrawEvents(this.cataclysm$newGuiGraphics(), deltaTracker.getTickProgress(false));
      }
   }

   private DrawContext cataclysm$newGuiGraphics() {
      int mouseX = this.client.mouse != null && this.client.getWindow() != null
         ? (int)Math.round(this.client.mouse.getScaledX(this.client.getWindow()))
         : 0;
      int mouseY = this.client.mouse != null && this.client.getWindow() != null
         ? (int)Math.round(this.client.mouse.getScaledY(this.client.getWindow()))
         : 0;
      return new DrawContext(this.client, this.guiState, mouseX, mouseY);
   }

   @WrapOperation(
      method = "render(Lnet/minecraft/client/render/RenderTickCounter;Z)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/render/GuiRenderer;render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V")
   )
   private void cataclysm$renderModernWorldAnimation(
      GuiRenderer renderer, GpuBufferSlice fogBuffer, Operation<Void> original, RenderTickCounter deltaTracker, boolean tick
   ) {
      original.call(new Object[]{renderer, fogBuffer});
      if (this.client.currentScreen == null && CGVRFZQvwbk.isActive()) {
         CGVRFZQvwbk.render(renderer, this.cataclysm$newGuiGraphics(), fogBuffer, deltaTracker.getTickProgress(false));
      }
   }

   @Inject(method = "renderHand(FZLorg/joml/Matrix4f;)V", at = @At("HEAD"), require = 0)
   private void cataclysm$captureHandProjection(float partialTick, boolean sleeping, Matrix4f projectionMatrix, CallbackInfo ci) {
      HandtweakerModule.captureProjection(projectionMatrix);
   }

   private void cataclysm$applyWorldSaturation() {
      if (this.client != null && this.client.player != null && this.client.world != null) {
         float saturation = KillEffectModule.getWorldSaturationMultiplier();
         AmbienceModule ambience = AmbienceModule.getInstance();
         if (ambience != null && ambience.isEnabled()) {
            saturation *= ambience.getSaturationFactor();
         }

         if (Float.isFinite(saturation) && !(Math.abs(saturation - 1.0F) <= 5.0E-4F)) {
            yMuiXdKFYIGLG.applyWithCopy(Math.clamp(saturation, 0.0F, 2.0F));
         }
      }
   }

   @WrapOperation(
      method = "updateCrosshairTarget(F)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;method_76762(FLnet/minecraft/entity/Entity;)Lnet/minecraft/util/hit/HitResult;"),
      require = 0
   )
   private HitResult cataclysm$noEntityTracePick(ClientPlayerEntity player, float tickProgress, Entity cameraEntity, Operation<HitResult> original) {
      NoEntityTraceModule noEntityTrace = NoEntityTraceModule.getInstance();
      if (noEntityTrace != null && noEntityTrace.shouldIgnoreEntityTrace() && cameraEntity != null && this.client.player != null) {
         double range = Math.max(player.getBlockInteractionRange(), player.getEntityInteractionRange());
         return cameraEntity.raycast(range, tickProgress, false);
      } else {
         return (HitResult)original.call(new Object[]{player, tickProgress, cameraEntity});
      }
   }

   @Inject(method = "getBasicProjectionMatrix(F)Lorg/joml/Matrix4f;", at = @At("TAIL"), cancellable = true)
   private void cataclysm$aspectRatio(float fovDegrees, CallbackInfoReturnable<Matrix4f> cir) {
      if (this.client != null && this.client.getWindow() != null) {
         int width = this.client.getWindow().getFramebufferWidth();
         int height = this.client.getWindow().getFramebufferHeight();
         if (width > 0 && height > 0) {
            float adjustedWidth = AspectRatioModule.resolveRatio(width, height);
            if (!(Math.abs(adjustedWidth - width) <= 1.0E-4F)) {
               float currentAspect = (float)width / height;
               float targetAspect = adjustedWidth / height;
               if (!(targetAspect <= 1.0E-4F)) {
                  Matrix4f matrix = new Matrix4f((Matrix4fc)cir.getReturnValue());
                  matrix.m00(matrix.m00() * (currentAspect / targetAspect));
                  cir.setReturnValue(matrix);
               }
            }
         }
      }
   }

   @Inject(method = "tiltViewWhenHurt(Lnet/minecraft/client/util/math/MatrixStack;F)V", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$noHurtBob(MatrixStack stack, float tickDelta, CallbackInfo ci) {
      if (NoRenderModule.isActive("Damage")) {
         ci.cancel();
      }
   }

   @Inject(method = "showFloatingItem(Lnet/minecraft/item/ItemStack;)V", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$noItemActivation(ItemStack stack, CallbackInfo ci) {
      if (NoRenderModule.isActive("Totem Animation")) {
         ci.cancel();
      }
   }
}
