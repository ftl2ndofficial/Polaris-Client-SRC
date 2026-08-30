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


import polaris.core.LJxSQlCZbhXeRqHNVT;
import polaris.module.visual.EspModule;
import polaris.module.visual.AmbienceModule;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.entity.EntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin<S extends EntityRenderState> {
   @Inject(method = "updateRenderState(Lnet/minecraft/entity/Entity;Lnet/minecraft/client/render/entity/state/EntityRenderState;F)V", at = @At("TAIL"), require = 0)
   private void cataclysm$hideEspNameTags(Entity entity, S state, float tickDelta, CallbackInfo ci) {
      if (EspModule.shouldHideVanillaName(entity)) {
         state.displayName = null;
      }

      int chamsColor = LJxSQlCZbhXeRqHNVT.maskColor(entity);
      if (chamsColor != 0) {
         state.outlineColor = chamsColor;
      }
   }

   @Inject(method = "shouldRender(Lnet/minecraft/entity/Entity;Lnet/minecraft/client/render/Frustum;DDD)Z", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$hideEspServerTagEntities(Entity entity, Frustum frustum, double x, double y, double z, CallbackInfoReturnable<Boolean> cir) {
      if (EspModule.shouldSuppressServerTagEntity(entity)) {
         cir.setReturnValue(false);
      }
   }

   @Inject(method = "getLight(Lnet/minecraft/entity/Entity;F)I", at = @At("RETURN"), cancellable = true, require = 0)
   private void cataclysm$torchLight(Entity entity, float tickDelta, CallbackInfoReturnable<Integer> cir) {
      if (AmbienceModule.isTorchLightActive()) {
         int extra = AmbienceModule.torchLightAt(entity.getX(), entity.getY() + entity.getHeight() * 0.5, entity.getZ());
         if (extra > 0) {
            int packed = cir.getReturnValueI();
            if (extra > LightmapTextureManager.getBlockLightCoordinates(packed)) {
               cir.setReturnValue(LightmapTextureManager.pack(extra, LightmapTextureManager.getSkyLightCoordinates(packed)));
            }
         }
      }
   }
}
