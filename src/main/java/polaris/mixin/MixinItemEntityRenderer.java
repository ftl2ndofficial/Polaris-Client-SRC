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


import polaris.module.visual.ItemPhysicsModule;
import java.util.HashMap;
import java.util.WeakHashMap;
import net.minecraft.client.render.entity.state.ItemEntityRenderState;
import net.minecraft.client.render.entity.state.ItemStackEntityRenderState;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.entity.ItemEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.render.entity.ItemEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemEntityRenderer.class)
public abstract class MixinItemEntityRenderer {
   @Unique
   private static final WeakHashMap<ItemEntityRenderState, Boolean> cataclysm$groundStateMap = new WeakHashMap<>();
   @Unique
   private static final HashMap<Integer, Integer> cataclysm$groundHoldMap = new HashMap<>();
   @Unique
   private ItemEntityRenderState cataclysm$currentState;

   @Inject(method = "updateRenderState(Lnet/minecraft/entity/ItemEntity;Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;F)V", at = @At("HEAD"), require = 0)
   private void cataclysm$captureGroundState(ItemEntity entity, ItemEntityRenderState state, float tickDelta, CallbackInfo ci) {
      cataclysm$groundStateMap.put(state, cataclysm$resolveGroundState(entity, entity.isOnGround()));
   }

   @Redirect(
      method = "render(Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/math/MatrixStack;translate(FFF)V", ordinal = 0),
      require = 0
   )
   private void cataclysm$translate(
      MatrixStack matrices, float x, float y, float z, ItemEntityRenderState state, MatrixStack matricesArg, OrderedRenderCommandQueue submitNodeCollector, CameraRenderState cameraRenderState
   ) {
      this.cataclysm$currentState = state;
      boolean enabled = cataclysm$isItemPhysicsEnabled();
      boolean stableGround = cataclysm$groundStateMap.getOrDefault(state, false);
      if (!enabled && !stableGround) {
         matrices.translate(x, y, z);
      } else {
         Box box = state.itemRenderState.getModelBoundingBox();
         matrices.translate(x, -((float)box.minY) + 0.0625F, z);
      }
   }

   @Redirect(
      method = "render(Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/entity/ItemEntityRenderer;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/client/render/entity/state/ItemStackEntityRenderState;Lnet/minecraft/util/math/random/Random;Lnet/minecraft/util/math/Box;)V"
      ),
      require = 0
   )
   private void cataclysm$renderPhysics(
      MatrixStack matrices, OrderedRenderCommandQueue submitNodeCollector, int light, ItemStackEntityRenderState stackState, Random random, Box box
   ) {
      if (cataclysm$isItemPhysicsEnabled() && this.cataclysm$currentState != null) {
         float age = this.cataclysm$currentState.age;
         float offset = this.cataclysm$currentState.uniqueOffset;
         boolean onGround = cataclysm$groundStateMap.getOrDefault(this.cataclysm$currentState, false);
         matrices.multiply(RotationAxis.POSITIVE_Y.rotation(-ItemEntity.getRotation(age, offset)));
         if (onGround) {
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90.0F));
            matrices.translate(0.0F, -((float)box.getLengthY() / 2.0F) + 0.0625F, 0.0F);
         } else {
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees((age * 15.0F + offset * 360.0F) % 360.0F));
         }
      }

      ItemEntityRenderer.render(matrices, submitNodeCollector, light, stackState, random, box);
   }

   @Unique
   private static boolean cataclysm$isItemPhysicsEnabled() {
      ItemPhysicsModule itemPhysics = ItemPhysicsModule.getInstance();
      return itemPhysics != null && itemPhysics.isEnabled();
   }

   @Unique
   private static boolean cataclysm$resolveGroundState(ItemEntity entity, boolean onGround) {
      int entityId = entity.getId();
      if (onGround) {
         cataclysm$groundHoldMap.put(entityId, 8);
         cataclysm$trimGroundMap();
         return true;
      }

      Integer holdTicks = cataclysm$groundHoldMap.get(entityId);
      if (holdTicks != null && holdTicks > 0) {
         Vec3d velocity = entity.getVelocity();
         boolean lowMotion = Math.abs(velocity.x) <= 0.08 && Math.abs(velocity.y) <= 0.08 && Math.abs(velocity.z) <= 0.08;
         if (!lowMotion) {
            cataclysm$groundHoldMap.remove(entityId);
            return false;
         }

         if (holdTicks == 1) {
            cataclysm$groundHoldMap.remove(entityId);
         } else {
            cataclysm$groundHoldMap.put(entityId, holdTicks - 1);
         }

         return true;
      } else {
         return false;
      }
   }

   @Unique
   private static void cataclysm$trimGroundMap() {
      if (cataclysm$groundHoldMap.size() > 4096) {
         cataclysm$groundHoldMap.clear();
      }
   }
}
