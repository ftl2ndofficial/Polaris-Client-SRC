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
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.world.ClientWorld.Properties;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientWorld.class)
public abstract class ClientLevelMixin {
   @Shadow
   @Final
   private Properties clientWorldProperties;

   @Inject(method = "tickTime()V", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$tickTime(CallbackInfo ci) {
      AmbienceModule ambience = AmbienceModule.getInstance();
      if (ambience != null && ambience.isEnabled()) {
         ClientWorld level = (ClientWorld)(Object)this;
         long time = ambience.getInternalTime();
         this.clientWorldProperties.setTimeOfDay(time);
         ambience.syncWeather(level, this.clientWorldProperties);
         ci.cancel();
      }
   }

   @Inject(method = "addParticleClient(Lnet/minecraft/particle/ParticleEffect;DDDDDD)V", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$addParticle(
      ParticleEffect parameters, double x, double y, double z, double velocityX, double velocityY, double velocityZ, CallbackInfo ci
   ) {
      if (cataclysm$shouldCancelHitParticle(parameters)) {
         ci.cancel();
      }
   }

   @Inject(method = "addParticleClient(Lnet/minecraft/particle/ParticleEffect;ZZDDDDDD)V", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$addParticle(
      ParticleEffect parameters,
      boolean force,
      boolean canSpawnOnMinimal,
      double x,
      double y,
      double z,
      double velocityX,
      double velocityY,
      double velocityZ,
      CallbackInfo ci
   ) {
      if (cataclysm$shouldCancelHitParticle(parameters)) {
         ci.cancel();
      }
   }

   private static boolean cataclysm$shouldCancelHitParticle(ParticleEffect parameters) {
      return parameters != null && NoRenderModule.isActive("Hit Particles")
         ? parameters.getType() == ParticleTypes.DAMAGE_INDICATOR
            || parameters.getType() == ParticleTypes.CRIT
            || parameters.getType() == ParticleTypes.ENCHANTED_HIT
            || parameters.getType() == ParticleTypes.SWEEP_ATTACK
         : false;
   }
}
