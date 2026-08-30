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


import polaris.core.devxKshsN9Sw8;
import polaris.core.hlJkknzulyglW5F4K;
import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.client.render.BufferBuilderStorage;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class GameRendererHandsMixin {
   @Shadow
   @Final
   private RenderDispatcher entityRenderDispatcher;
   @Shadow
   @Final
   private BufferBuilderStorage buffers;

   @Inject(
      method = "renderHand(FZLorg/joml/Matrix4f;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V"
      ),
      require = 0
   )
   private void cataclysm$captureHandsScene(float partialTicks, boolean renderBlockOutline, Matrix4f projectionMatrix, CallbackInfo ci) {
      devxKshsN9Sw8.captureBeforeHandRender();
      hlJkknzulyglW5F4K.armForHandRender();
   }

   @Inject(
      method = "renderWorld(Lnet/minecraft/client/render/RenderTickCounter;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/InGameOverlayRenderer;renderOverlays(ZFLnet/minecraft/client/render/command/OrderedRenderCommandQueue;)V"),
      require = 0
   )
   private void cataclysm$renderHandsFlameBeforeScreenEffects(RenderTickCounter deltaTracker, CallbackInfo ci) {
      boolean flame = devxKshsN9Sw8.hasCapturedHands();
      boolean shaderHand = hlJkknzulyglW5F4K.isArmed();
      if (flame || shaderHand) {
         this.entityRenderDispatcher.render();
         this.buffers.getEntityVertexConsumers().draw();
         if (shaderHand) {
            hlJkknzulyglW5F4K.renderAfterHands();
         } else if (flame) {
            devxKshsN9Sw8.renderCapturedHandsFlame();
         }
      }
   }
}
