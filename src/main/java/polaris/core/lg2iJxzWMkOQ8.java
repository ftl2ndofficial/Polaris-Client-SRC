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


import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

@Ml5nP
@VaQXV
@nGBvL
@dtp3NYrM8Z
@SRt3sbY
public final class lg2iJxzWMkOQ8 {
   public static final double PI2 = Math.PI * 2;

   public lg2iJxzWMkOQ8() {
   }

   public static double getRandom(double var0, double var2) {
      if (var0 == var2) {
         return var0;
      }

      if (var0 > var2) {
         double var4 = var0;
         var0 = var2;
         var2 = var4;
      }

      return ThreadLocalRandom.current().nextDouble(var0, var2);
   }

   public static boolean inside(double var0, double var2, float var4, float var5, float var6, float var7) {
      return var0 >= var4 && var0 <= var4 + var6 && var2 >= var5 && var2 <= var5 + var7;
   }

   public static float interpolate(float var0, float var1) {
      return MathHelper.lerp(dklykPXyMRbF(), var0, var1);
   }

   public static double interpolate(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   public static int getRandom(int var0, int var1) {
      if (var0 == var1) {
         return var0;
      }

      if (var0 > var1) {
         int var2 = var0;
         var0 = var1;
         var1 = var2;
      }

      return ThreadLocalRandom.current().nextInt(var0, var1 + 1);
   }

   public static float dklykPXyMRbF() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      return var0 != null && var0.getRenderTickCounter() != null ? var0.getRenderTickCounter().getTickProgress(false) : 1.0F;
   }

   public static Vec3d interpolate(Entity var0) {
      return var0 == null
         ? Vec3d.ZERO
         : new Vec3d(
            interpolate(var0.lastX, var0.getX()),
            interpolate(var0.lastY, var0.getY()),
            interpolate(var0.lastZ, var0.getZ())
         );
   }

   public static float clamp(float var0, float var1, float var2) {
      return var0 < var1 ? var1 : Math.min(var0, var2);
   }

   public static float getRandom(float var0, float var1) {
      return (float)getRandom((double)var0, (double)var1);
   }

   public static String shortBind(BGQxgKlDWAZ9mTia var0) {
      return var0 != null && var0.isBound()
         ? var0.getDisplayName()
            .replace("MOUSE ", "M")
            .replace("L SHIFT", "LSH")
            .replace("R SHIFT", "RSH")
            .replace("L CTRL", "LCT")
            .replace("R CTRL", "RCT")
            .replace("SPACE", "SPC")
         : "...";
   }

   public static float interpolate(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   public static double computeGcd() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0 != null && var0.options != null) {
         double var1 = (Double)var0.options.getMouseSensitivity().getValue() * 0.6 + 0.2;
         return var1 * var1 * var1 * 1.2;
      } else {
         return 0.0;
      }
   }

   public static sKLQwTagTtoIZm createAnimation(int var0, lRPvEPWyeCfKmH var1) {
      sKLQwTagTtoIZm var2 = new sKLQwTagTtoIZm();
      var2.setMs(var0);
      var2.setValue(1.0);
      var2.setDirection(var1);
      var2.counter.setTime(System.currentTimeMillis() - var0 - 1L);
      return var2;
   }

   public static double interpolate(double var0, double var2) {
      return MathHelper.lerp(dklykPXyMRbF(), var0, var2);
   }

   public static Vec3d interpolate(Vec3d var0, Vec3d var1) {
      return var0 != null && var1 != null
         ? new Vec3d(
            interpolate(var0.x, var1.x), interpolate(var0.y, var1.y), interpolate(var0.z, var1.z)
         )
         : Vec3d.ZERO;
   }
}
