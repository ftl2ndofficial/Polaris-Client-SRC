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
import polaris.module.visual.AmbienceModule;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.client.render.LightmapTextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LightmapTextureManager.class)
public class LightmapRenderStateExtractorMixin {
   @Redirect(method = "update(F)V", at = @At(value = "INVOKE", target = "Ljava/lang/Double;floatValue()F", ordinal = 1), require = 0)
   private float cataclysm$getBrightness(Double value) {
      float baseValue = value.floatValue();
      AmbienceModule ambience = AmbienceModule.getInstance();
      if (ambience != null && ambience.isEnabled()) {
         float gamma = ambience.getGammaOverride();
         if (gamma >= 0.0F) {
            return gamma;
         }

         float brightness = ambience.getBrightnessValue();
         return brightness >= 0.0F ? Math.max(baseValue, brightness * 10.0F) : Math.max(baseValue * (1.0F + brightness), 0.08F);
      } else {
         return baseValue;
      }
   }

   @Redirect(method = "update(F)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/dimension/DimensionType;ambientLight()F"), require = 0)
   private float cataclysm$getAmbientLight(DimensionType dimensionType) {
      float baseValue = dimensionType.ambientLight();
      AmbienceModule ambience = AmbienceModule.getInstance();
      if (ambience == null) {
         return baseValue;
      }

      float floor = ambience.getAmbientLightFloor();
      return floor >= 0.0F ? Math.max(baseValue, floor) : baseValue;
   }

   @Inject(method = "getDarkness(Lnet/minecraft/entity/LivingEntity;FF)F", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$removeDarkness(CallbackInfoReturnable<Float> cir) {
      if (NoRenderModule.isActive("Darkness")) {
         cir.setReturnValue(0.0F);
      }
   }
}
