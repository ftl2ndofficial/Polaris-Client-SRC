package polaris.module.movement;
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


import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

@esYAbDw
public final class TargetStrafeModule extends Module {
   public final StringSetting grimRadius;
   private final KeybindSetting mode = this.register(
      new KeybindSetting(
         "Mode",
         "Target strafe mode.",
         "Matrix",
         "Matrix",
         "Grim"
      )
   );
   public final KeybindSetting directionMode;
   public final BooleanSetting options;
   private final KeybindSetting type = this.register(
      new KeybindSetting(
         "Walk Point",
         "Target strafe walk point.",
         "Cube",
         "Cube",
         "Center",
         "Circle"
      )
   );
   public final StringSetting radius;
   public int grimPointIndex;
   public final StringSetting speed;
   private final KeybindSetting typeMatrix = this.register(
      new KeybindSetting(
         "Bypass Point",
         "Target strafe bypass point.",
         "Circle",
         "Cube",
         "Circle"
      )
   );

   public TargetStrafeModule() {
      super(
         "Target Strafe", "Strafes around Aura target.", Category.MOVEMENT
      );
      this.grimRadius = this.register(
         new StringSetting(
            "Walk Radius", "Target strafe walk radius.", 0.87, 0.1, 1.5, 0.01
         )
      );
      this.radius = this.register(
         new StringSetting("Radius", "Matrix strafe radius.", 2.5, 0.1, 7.0, 0.1)
      );
      this.speed = this.register(
         new StringSetting("Speed", "Matrix strafe speed.", 0.3, 0.1, 1.0, 0.01)
      );
      this.options = this.register(
         new BooleanSetting(
            "Options",
            "Target strafe options.",
            new String[]{
               "Auto Jump",
               "Only While Pressing",
               "Front",
               "Direction Mode"
            },
            "Auto Jump"
         )
      );
      this.directionMode = this.register(
         new KeybindSetting(
            "Direction",
            "Strafe direction.",
            "Clockwise",
            "Clockwise",
            "Counter Clockwise",
            "Random"
         )
      );
      this.type.visibleWhen(() -> this.mode.is("Grim"));
      this.typeMatrix.visibleWhen(() -> this.mode.is("Matrix"));
      this.grimRadius
         .visibleWhen(
            () -> this.mode.is("Grim")
               && (this.type.is("Cube") || this.type.is("Circle"))
         );
      this.radius.visibleWhen(() -> this.mode.is("Matrix"));
      this.speed.visibleWhen(() -> this.mode.is("Matrix"));
      this.directionMode.visibleWhen(() -> this.options.isSelected("Direction Mode"));
   }

   public void iLIUqKk(MinecraftClient var1, Vec3d var2, double var3, double var5) {
      float var7 = (float)Math.toDegrees(Math.atan2(var5 - var2.z, var3 - var2.x)) - 90.0F;
      double var8 = this.speed.getValue();
      var1.player.setVelocity(-Math.sin(Math.toRadians(var7)) * var8, var1.player.getVelocity().y, Math.cos(Math.toRadians(var7)) * var8);
   }

   @F2Bz9ynN4nZas
   public void hvJaOXTbTcSu(DgEtuYpTZlq var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null && var2.world != null && dnDbeO1iju1PmjV.isIdle()) {
         LivingEntity var3 = AuraModule.target;
         if (var3 != null && var3.isAlive() && this.mode.is("Grim")) {
            if (!this.options.isSelected("Only While Pressing") || this.Q02J5GId5RF(var2)) {
               Vec3d var4 = this.n9UztEI9K(var2, var3);
               this.BXCrisGw0(var2, var1, var4);
            }
         }
      }
   }

   public void VMuRgiGfeZ(MinecraftClient var1, Vec3d var2, Vec3d var3, double var4, int var6) {
      double var7 = Math.atan2(var2.z - var3.z, var2.x - var3.x);
      var7 += var6 * this.speed.getValue() / Math.max(var2.distanceTo(var3), var4);
      double var9 = var3.x + var4 * Math.cos(var7);
      double var11 = var3.z + var4 * Math.sin(var7);
      this.iLIUqKk(var1, var2, var9, var11);
   }

   public Vec3d n9UztEI9K(MinecraftClient var1, LivingEntity var2) {
      Vec3d var3 = var1.player.getEntityPos();
      Vec3d var4 = var2.getEntityPos();
      double var5 = this.grimRadius.getValue();
      int var7 = this.e4KMcU0vl();
      return this.options.isSelected("Front")
         ? this.bhwEK4o4uC1(var2, var4, var5, var7)
         : this.SqCbIF(var3, var4, var5, var7, this.type);
   }

   public void HMGDVUAa(MinecraftClient var1, Vec3d var2, Vec3d var3, double var4, int var6) {
      Vec3d var7 = this.SqCbIF(var2, var3, var4, var6, this.typeMatrix);
      this.iLIUqKk(var1, var2, var7.x, var7.z);
   }

   public Vec3d bhwEK4o4uC1(LivingEntity var1, Vec3d var2, double var3, int var5) {
      float var6 = var1.getYaw();
      if (this.type.is("Center")) {
         return var2.add(-Math.sin(Math.toRadians(var6)) * var3 * var5, 0.0, Math.cos(Math.toRadians(var6)) * var3 * var5);
      }

      double var7 = Math.cos(System.currentTimeMillis() / 500.0) * var3 * var5;
      return var2.add(
         -Math.sin(Math.toRadians(var6)) * var3 + Math.cos(Math.toRadians(var6)) * var7,
         0.0,
         Math.cos(Math.toRadians(var6)) * var3 + Math.sin(Math.toRadians(var6)) * var7
      );
   }

   public Vec3d SqCbIF(Vec3d var1, Vec3d var2, double var3, int var5, KeybindSetting var6) {
      if (var6.is("Cube")) {
         Vec3d[] var11 = new Vec3d[]{
            new Vec3d(var2.x - var3, var1.y, var2.z - var3),
            new Vec3d(var2.x - var3, var1.y, var2.z + var3),
            new Vec3d(var2.x + var3, var1.y, var2.z + var3),
            new Vec3d(var2.x + var3, var1.y, var2.z - var3)
         };
         if (var1.distanceTo(var11[this.grimPointIndex]) < 0.5) {
            this.grimPointIndex = (this.grimPointIndex + var5 + var11.length) % var11.length;
         }

         return var11[this.grimPointIndex];
      } else if (var6.is("Circle")) {
         double var7 = System.currentTimeMillis() % 3600L / 3600.0 * 4.0 * Math.PI;
         double var9 = var5 > 0 ? var7 : (Math.PI * 2) - var7;
         return new Vec3d(var2.x + Math.cos(var9) * var3, var1.y, var2.z + Math.sin(var9) * var3);
      } else {
         return new Vec3d(var2.x, var1.y, var2.z);
      }
   }

   public void BXCrisGw0(MinecraftClient var1, DgEtuYpTZlq var2, Vec3d var3) {
      Vec3d var4 = var3.subtract(var1.player.getEntityPos()).normalize();
      float var5 = RotationManager.INSTANCE.getRotation().getYaw();
      float var6 = (float)Math.toDegrees(Math.atan2(var4.z, var4.x)) - 90.0F;
      float var7 = MathHelper.wrapDegrees(var6 - var5);
      boolean var8 = false;
      boolean var9 = false;
      boolean var10 = false;
      boolean var11 = false;
      if (var7 >= -22.5F && var7 < 22.5F) {
         var8 = true;
      } else if (var7 >= 22.5F && var7 < 67.5F) {
         var8 = true;
         var11 = true;
      } else if (var7 >= 67.5F && var7 < 112.5F) {
         var11 = true;
      } else if (var7 >= 112.5F && var7 < 157.5F) {
         var9 = true;
         var11 = true;
      } else if (var7 >= -67.5F && var7 < -22.5F) {
         var8 = true;
         var10 = true;
      } else if (var7 >= -112.5F && var7 < -67.5F) {
         var10 = true;
      } else if (var7 >= -157.5F && var7 < -112.5F) {
         var9 = true;
         var10 = true;
      } else {
         var9 = true;
      }

      var2.setDirectionalLow(var8, var9, var10, var11);
      if (this.options.isSelected("Auto Jump") && var1.player.isOnGround()) {
         var2.setJumping(true);
      }
   }

   public boolean Q02J5GId5RF(MinecraftClient var1) {
      return var1.options.forwardKey.isPressed()
         || var1.options.backKey.isPressed()
         || var1.options.leftKey.isPressed()
         || var1.options.rightKey.isPressed();
   }

   @Override
   public void onEnable() {
      this.grimPointIndex = 0;
   }

   public void YZinJZeWA(MinecraftClient var1, LivingEntity var2, Vec3d var3, Vec3d var4, double var5, int var7) {
      float var8 = var2.getYaw();
      double var9 = var4.x - Math.sin(Math.toRadians(var8)) * var5 * var7;
      double var11 = var4.z + Math.cos(Math.toRadians(var8)) * var5 * var7;
      this.iLIUqKk(var1, var3, var9, var11);
   }

   @F2Bz9ynN4nZas
   public void PjfJmEKjn5L(TickEvent var1) {
      MinecraftClient var2 = var1.getClient();
      if (var2.player != null && var2.world != null && dnDbeO1iju1PmjV.isIdle()) {
         LivingEntity var3 = AuraModule.target;
         if (var3 != null && var3.isAlive() && this.mode.is("Matrix")) {
            if (!this.options.isSelected("Only While Pressing") || this.Q02J5GId5RF(var2)) {
               if (this.options.isSelected("Auto Jump") && var2.player.isOnGround()) {
                  var2.player.jump();
               }

               this.S1fYso(var2, var3);
            }
         }
      }
   }

   public void S1fYso(MinecraftClient var1, LivingEntity var2) {
      Vec3d var3 = var1.player.getEntityPos();
      Vec3d var4 = var2.getEntityPos();
      double var5 = this.radius.getValue();
      int var7 = this.e4KMcU0vl();
      if (this.options.isSelected("Front")) {
         this.YZinJZeWA(var1, var2, var3, var4, var5, var7);
      } else {
         if (this.typeMatrix.is("Cube")) {
            this.HMGDVUAa(var1, var3, var4, var5, var7);
         } else if (this.typeMatrix.is("Circle")) {
            this.VMuRgiGfeZ(var1, var3, var4, var5, var7);
         }
      }
   }

   public int e4KMcU0vl() {
      if (this.options.isSelected("Direction Mode")) {
         if (this.directionMode.is("Counter Clockwise")) {
            return -1;
         }

         if (this.directionMode.is("Random")) {
            return System.currentTimeMillis() / 3000L % 2L == 0L ? 1 : -1;
         }
      }

      return 1;
   }
}
