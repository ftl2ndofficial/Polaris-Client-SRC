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


import polaris.module.visual.NoRenderModule;
import net.minecraft.client.texture.Sprite;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.util.math.random.Random;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameOverlayRenderer.class)
public abstract class ScreenEffectRendererMixin {
   @Inject(
      method = "renderFireOverlay(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;Lnet/minecraft/client/texture/Sprite;)V",
      at = @At("HEAD"),
      cancellable = true,
      require = 0
   )
   private static void cataclysm$renderFire(MatrixStack matrices, VertexConsumerProvider vertexConsumers, Sprite sprite, CallbackInfo ci) {
      if (NoRenderModule.isActive("Fire")) {
         ci.cancel();
      }
   }

   @Inject(
      method = "renderInWallOverlay(Lnet/minecraft/client/texture/Sprite;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;)V",
      at = @At("HEAD"),
      cancellable = true,
      require = 0
   )
   private static void cataclysm$renderBlockOverlay(Sprite sprite, MatrixStack matrices, VertexConsumerProvider vertexConsumers, CallbackInfo ci) {
      if (NoRenderModule.isActive("Block Overlay") || NoRenderModule.isActive("Lava")) {
         ci.cancel();
      }
   }

   @Inject(method = "setFloatingItem(Lnet/minecraft/item/ItemStack;Lnet/minecraft/util/math/random/Random;)V", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$displayItemActivation(ItemStack floatingItem, Random random, CallbackInfo ci) {
      if (floatingItem != null && floatingItem.isOf(Items.TOTEM_OF_UNDYING) && NoRenderModule.isActive("Totem Animation")) {
         ci.cancel();
      }
   }
}
