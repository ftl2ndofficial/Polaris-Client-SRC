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


import polaris.core.AoE3L6jZfsNi4Co;
import polaris.manager.RotationManager;
import polaris.core.DgEtuYpTZlq;
import polaris.module.movement.InventoryMoveModule;
import polaris.core.Rpm0VAQxLVn7;
import polaris.core.SEM94wVxyfftRmvERT;
import polaris.core.dnDbeO1iju1PmjV;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.util.PlayerInput;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.input.KeyboardInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(KeyboardInput.class)
public abstract class KeyboardInputMixin {
   @ModifyExpressionValue(method = "tick()V", at = @At(value = "NEW", target = "(ZZZZZZZ)Lnet/minecraft/util/PlayerInput;"))
   private PlayerInput cataclysm$tickHook(PlayerInput original) {
      DgEtuYpTZlq event = SEM94wVxyfftRmvERT.postEvent(new DgEtuYpTZlq(original));
      dnDbeO1iju1PmjV.input(event);
      return this.cataclysm$transformInput(event.getInput());
   }

   @Unique
   private PlayerInput cataclysm$transformInput(PlayerInput input) {
      MinecraftClient client = MinecraftClient.getInstance();
      RotationManager rotationController = RotationManager.INSTANCE;
      AoE3L6jZfsNi4Co angle = rotationController.getCurrentAngle();
      Rpm0VAQxLVn7 plan = rotationController.getCurrentRotationPlan();
      if (client.player != null
         && !this.cataclysm$shouldPreserveInventoryMovement()
         && angle != null
         && plan != null
         && plan.isMoveCorrection()
         && plan.isFreeCorrection()) {
         float deltaYaw = client.player.getYaw() - angle.getYaw();
         float z = this.cataclysm$getMovementMultiplier(input.forward(), input.backward());
         float x = this.cataclysm$getMovementMultiplier(input.left(), input.right());
         float radians = deltaYaw * (float) (Math.PI / 180.0);
         float cos = MathHelper.cos(radians);
         float sin = MathHelper.sin(radians);
         float newX = x * cos - z * sin;
         float newZ = z * cos + x * sin;
         int movementSideways = Math.round(newX);
         int movementForward = Math.round(newZ);
         return new PlayerInput(
            movementForward > 0, movementForward < 0, movementSideways > 0, movementSideways < 0, input.jump(), input.sneak(), input.sprint()
         );
      } else {
         return input;
      }
   }

   @Unique
   private boolean cataclysm$shouldPreserveInventoryMovement() {
      InventoryMoveModule inventoryMove = InventoryMoveModule.getInstance();
      return inventoryMove != null && inventoryMove.shouldPreserveInventoryMovementInput();
   }

   @Unique
   private float cataclysm$getMovementMultiplier(boolean positive, boolean negative) {
      if (positive == negative) {
         return 0.0F;
      } else {
         return positive ? 1.0F : -1.0F;
      }
   }
}
