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


import polaris.module.visual.EspModule;
import polaris.core.mrvEVcoJhv;
import polaris.core.ouiwqjRDQmwv18jFJ;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory.Context;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
public abstract class AvatarRendererMixin extends LivingEntityRenderer<PlayerLikeEntity, PlayerEntityRenderState, PlayerEntityModel> {
   public AvatarRendererMixin(Context context, PlayerEntityModel model, float shadowRadius) {
      super(context, model, shadowRadius);
   }

   @Inject(method = "<init>(Lnet/minecraft/client/render/entity/EntityRendererFactory$Context;Z)V", at = @At("TAIL"))
   private void cataclysm$addCosmeticFeatureRenderer(Context context, boolean slim, CallbackInfo ci) {
      this.addFeature(new mrvEVcoJhv(this));
   }

   @Inject(method = "updateRenderState(Lnet/minecraft/entity/PlayerLikeEntity;Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;F)V", at = @At("TAIL"), require = 0)
   private void cataclysm$hideEspAvatarLabels(PlayerLikeEntity entity, PlayerEntityRenderState state, float tickDelta, CallbackInfo ci) {
      if (state instanceof ouiwqjRDQmwv18jFJ access) {
         access.polaris$setLocalPlayer(entity == MinecraftClient.getInstance().player);
         access.polaris$setPlayerId(entity.getUuid());
      }

      if (EspModule.shouldHideVanillaName(entity)) {
         EspModule.captureServerHealth(entity, state.playerName);
         state.displayName = null;
         state.playerName = null;
      }

      mrvEVcoJhv.applyPreviewIsolation(state);
      if (mrvEVcoJhv.shouldHideVanillaCape(state)) {
         state.capeVisible = false;
      }
   }
}
