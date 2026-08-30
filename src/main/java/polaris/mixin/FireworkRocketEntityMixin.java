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


import polaris.core.BCZHafNpFA;
import polaris.manager.RotationManager;
import polaris.module.movement.SuperFireWorkModule;
import polaris.core.SEM94wVxyfftRmvERT;
import polaris.core.uwxDcxudgh;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FireworkRocketEntity.class)
public abstract class FireworkRocketEntityMixin extends Entity {
   @Shadow
   @Nullable
   private LivingEntity shooter;

   public FireworkRocketEntityMixin(World level) {
      super(EntityType.FIREWORK_ROCKET, level);
   }

   @WrapOperation(
      method = "tick()V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getRotationVector()Lnet/minecraft/util/math/Vec3d;"),
      require = 0
   )
   private Vec3d cataclysm$getRotationVectorHook(LivingEntity instance, Operation<Vec3d> original) {
      return this.cataclysm$shouldModifyFireworkBoost() && this.shooter == MinecraftClient.getInstance().player && this.shooter.isGliding()
         ? RotationManager.INSTANCE.getMoveRotation().toVector()
         : (Vec3d)original.call(new Object[]{instance});
   }

   @WrapOperation(
      method = "tick()V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;setVelocity(Lnet/minecraft/util/math/Vec3d;)V"),
      require = 0
   )
   private void cataclysm$setVelocityHook(LivingEntity instance, Vec3d velocity, Operation<Void> original) {
      if (this.cataclysm$shouldModifyFireworkBoost() && this.shooter == MinecraftClient.getInstance().player && this.shooter.isGliding()) {
         BCZHafNpFA event = SEM94wVxyfftRmvERT.postEvent(new BCZHafNpFA(velocity));
         original.call(new Object[]{instance, event.getVector()});
      } else {
         original.call(new Object[]{instance, velocity});
      }
   }

   @Unique
   private boolean cataclysm$shouldModifyFireworkBoost() {
      uwxDcxudgh modules = SEM94wVxyfftRmvERT.getModules();
      return modules != null && modules.isEnabled(SuperFireWorkModule.class);
   }
}
