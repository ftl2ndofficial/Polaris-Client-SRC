package polaris.core;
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


import net.minecraft.util.PlayerInput;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.input.Input;

@Ml5nP
@SRt3sbY
@VaQXV
@esYAbDw
public class c3dfV5AmE0KHwTinf extends Input {
   public PlayerInput keyPresses;
   public float movementSideways;
   public float movementForward;
   public static final double MAX_WALKING_SPEED = 0.121;
   public boolean forceSafeWalk = false;

   public c3dfV5AmE0KHwTinf(PlayerInput var1) {
      this.keyPresses = var1;
   }

   public void update() {
      if (this.keyPresses.forward() != this.keyPresses.backward()) {
         this.movementForward = this.keyPresses.forward() ? 1.0F : -1.0F;
      } else {
         this.movementForward = 0.0F;
      }

      if (this.keyPresses.left() == this.keyPresses.right()) {
         this.movementSideways = 0.0F;
      } else {
         this.movementSideways = this.keyPresses.left() ? 1.0F : -1.0F;
      }

      if (this.keyPresses.sneak()) {
         this.movementSideways *= 0.3F;
         this.movementForward *= 0.3F;
      }
   }

   public static c3dfV5AmE0KHwTinf guessInput(PlayerEntity var0) {
      Vec3d var1 = var0.getEntityPos().subtract(new Vec3d(var0.lastX, var0.lastY, var0.lastZ));
      double var2 = var1.horizontalLengthSquared();
      PlayerInput var4 = new PlayerInput(false, false, false, false, !var0.isOnGround(), var0.isSneaking(), var2 >= 0.014641);
      if (var2 > 0.0025000000000000005) {
         double var5 = qivZ0AmtpvWKgoI.getDegreesRelativeToView(var1, var0.getYaw());
         double var7 = MathHelper.wrapDegrees(var5);
         var4 = qivZ0AmtpvWKgoI.getDirectionalInputForDegrees(var4, var7);
      }

      return new c3dfV5AmE0KHwTinf(var4);
   }

   public static c3dfV5AmE0KHwTinf fromClientPlayer(PlayerInput var0) {
      return new c3dfV5AmE0KHwTinf(var0);
   }

   public String toString() {
      return "SimulatedPlayerInput(forwards={"
         + this.keyPresses.forward()
         + "}, backwards={"
         + this.keyPresses.backward()
         + "}, left={"
         + this.keyPresses.left()
         + "}, right={"
         + this.keyPresses.right()
         + "}, jumping={"
         + this.keyPresses.jump()
         + "}, sprinting="
         + this.keyPresses.sprint()
         + ", slowDown="
         + this.keyPresses.sneak()
         + ")";
   }
}
