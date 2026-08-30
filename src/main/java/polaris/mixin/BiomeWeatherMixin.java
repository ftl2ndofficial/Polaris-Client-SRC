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


import polaris.module.visual.AmbienceModule;
import net.minecraft.world.biome.Biome;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome.Precipitation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Biome.class)
public abstract class BiomeWeatherMixin {
   @Inject(method = "hasPrecipitation()Z", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$hasPrecipitation(CallbackInfoReturnable<Boolean> cir) {
      AmbienceModule ambience = AmbienceModule.getInstance();
      Precipitation precipitation = ambience != null ? ambience.getForcedPrecipitation() : null;
      if (precipitation != null) {
         cir.setReturnValue(precipitation != Precipitation.NONE);
      }
   }

   @Inject(method = "getPrecipitation(Lnet/minecraft/util/math/BlockPos;I)Lnet/minecraft/world/biome/Biome$Precipitation;", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$getPrecipitationAt(BlockPos pos, int seaLevel, CallbackInfoReturnable<Precipitation> cir) {
      AmbienceModule ambience = AmbienceModule.getInstance();
      Precipitation precipitation = ambience != null ? ambience.getForcedPrecipitation() : null;
      if (precipitation != null) {
         cir.setReturnValue(precipitation);
      }
   }

   @Inject(method = "isCold(Lnet/minecraft/util/math/BlockPos;I)Z", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$coldEnoughToSnow(BlockPos pos, int seaLevel, CallbackInfoReturnable<Boolean> cir) {
      AmbienceModule ambience = AmbienceModule.getInstance();
      Precipitation precipitation = ambience != null ? ambience.getForcedPrecipitation() : null;
      if (precipitation == Precipitation.SNOW) {
         cir.setReturnValue(true);
      } else if (precipitation == Precipitation.RAIN || precipitation == Precipitation.NONE) {
         cir.setReturnValue(false);
      }
   }

   @Inject(method = "doesNotSnow(Lnet/minecraft/util/math/BlockPos;I)Z", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$warmEnoughToRain(BlockPos pos, int seaLevel, CallbackInfoReturnable<Boolean> cir) {
      AmbienceModule ambience = AmbienceModule.getInstance();
      Precipitation precipitation = ambience != null ? ambience.getForcedPrecipitation() : null;
      if (precipitation == Precipitation.SNOW) {
         cir.setReturnValue(false);
      } else if (precipitation == Precipitation.RAIN) {
         cir.setReturnValue(true);
      }
   }
}
