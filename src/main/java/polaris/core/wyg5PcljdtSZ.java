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
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

@esYAbDw
@SRt3sbY
@nGBvL
@VaQXV
@Ml5nP
public final class wyg5PcljdtSZ {
   public static int lookAwayHoldMs;
   public static int pointIndex;
   public static long nextSwitchMs;
   public static long lookAwayStart;
   public static int attackHold;
   public static int targetId = -1;
   public static boolean lookingAway;
   public static long nextLookAwayAt;

   public wyg5PcljdtSZ() {
   }

   public static Vec3d z7neqz6h(LivingEntity var0, Nxht0batnPKC var1, long var2) {
      Box var4 = var0.getBoundingBox();
      Vec3d var5;
      if (var1.items != null && !var1.items.isEmpty()) {
         var5 = aGVLBeN(var0, var4, var1, var2);
      } else {
         var5 = switch (var1.multipoint == null ? "Multipoint" : var1.multipoint) {
            case "Center" -> var4.getCenter();
            case "Eyes" -> new Vec3d(var0.getX(), var0.getEyeY(), var0.getZ());
            case "Closest" -> Tv1gXVUPjnp(var4, MinecraftClient.getInstance().player.getEyePos());
            default -> I6YK2DAhy5d6(var4);
         };
      }

      double var19 = Math.max(0.2, var1.floatValue11);
      double var8 = var1.floatValue9 * Math.sin(var2 / (250.0 / var19));
      double var10 = var1.floatValue10 * Math.cos(var2 / (520.0 / var19));
      double var12 = 0.0;
      double var14 = 0.0;
      if (var1.floatValue12 > 0.001F) {
         Vec3d var16 = CIajujZFepuK(var0);
         double var17 = var1.floatValue12 * Math.sin(var2 / 300.0);
         var12 = var16.x * var17;
         var14 = var16.z * var17;
      }

      Vec3d var20 = var5.add(var8 + var12, var10, var14);
      if (var1.floatValue19 > 0.001F) {
         Vec3d var21 = var0.getVelocity();
         var20 = var20.add(var21.x * var1.floatValue19 * 3.0, 0.0, var21.z * var1.floatValue19 * 3.0);
      }

      return var20;
   }

   public static boolean lMOmOW(LivingEntity var0) {
      AuraModule var1 = AuraModule.getInstance();
      if (var1 == null) {
         return false;
      }

      GQrheGCXjYl var2 = var1.getAttackHandlerRaw();
      boolean var3 = var2 != null
         && var2.canAttack(var1.getConfig(), 0)
         && MinecraftClient.getInstance().player != null
         && MinecraftClient.getInstance().player.distanceTo(var0) <= var1.attackDistance();
      if (var3) {
         attackHold = 2;
      }

      if (attackHold <= 0) {
         return false;
      }

      attackHold--;
      return true;
   }

   public static AoE3L6jZfsNi4Co aim(LivingEntity var0, AoE3L6jZfsNi4Co var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null && var2.world != null && var0 != null) {
         Nxht0batnPKC var3 = Nxht0batnPKC.resolve();
         long var4 = System.currentTimeMillis();
         if (targetId != var0.getId()) {
            targetId = var0.getId();
            attackHold = 0;
            pointIndex = 0;
            nextSwitchMs = 0L;
         }

         Vec3d var6 = z7neqz6h(var0, var3, var4);
         Vec3d var7 = var6.subtract(var2.player.getEyePos());
         if (var7.lengthSquared() < 1.0E-8) {
            return var1;
         }

         float var8 = (float)Math.toDegrees(Math.atan2(-var7.x, var7.z));
         float var9 = (float)MathHelper.clamp(-Math.toDegrees(Math.atan2(var7.y, Math.hypot(var7.x, var7.z))), -90.0, 90.0);
         if ("Static".equals(var3.smooth)) {
            var9 *= 0.4F;
         } else if ("Locked".equals(var3.smooth)) {
            var9 = 0.0F;
         }

         if (var3.flag2 && PISgvve(var4, var3)) {
            var9 = -var3.floatValue23;
         }

         float var10 = (float)(Math.cos(var4 / 40.0) * var3.floatValue7) + iskoiM4Y9z.getRandom(-var3.floatValue7, var3.floatValue7) * 0.5F;
         float var11 = (float)(Math.sin(var4 / 70.0) * var3.floatValue8) + iskoiM4Y9z.getRandom(-var3.floatValue8, var3.floatValue8) * 0.5F;
         float var12 = var8 + var3.floatValue15 + var10;
         float var13 = MathHelper.clamp(var9 + var3.floatValue16 + var11, var3.floatValue17, var3.floatValue18);
         var13 = MathHelper.clamp(var13, -90.0F, 90.0F);
         boolean var14 = lMOmOW(var0);
         float[] var15 = FyrXCyF(var3, var14);
         AoE3L6jZfsNi4Co var16 = var1 != null ? var1 : new AoE3L6jZfsNi4Co(var2.player.getYaw(), var2.player.getPitch());
         float var17 = MathHelper.wrapDegrees(var12 - var16.getYaw());
         float var18 = var13 - var16.getPitch();
         float var19 = MathHelper.clamp(var17, -var15[0], var15[0]);
         float var20 = MathHelper.clamp(var18, -var15[1], var15[1]);
         return new AoE3L6jZfsNi4Co(var16.getYaw() + var19, MathHelper.clamp(var16.getPitch() + var20, -90.0F, 90.0F));
      } else {
         return var1;
      }
   }

   public static Vec3d Tv1gXVUPjnp(Box var0, Vec3d var1) {
      return new Vec3d(
         MathHelper.clamp(var1.x, var0.minX, var0.maxX),
         MathHelper.clamp(var1.y, var0.minY, var0.maxY),
         MathHelper.clamp(var1.z, var0.minZ, var0.maxZ)
      );
   }

   public static void reset() {
      attackHold = 0;
      targetId = -1;
      pointIndex = 0;
      nextSwitchMs = 0L;
      lookingAway = false;
   }

   private static float[] FyrXCyF(Nxht0batnPKC var0, boolean var1) {
      float var2 = var1 ? var0.floatValue5 : eNRF5dDPEBT(var0.floatValue, var0.floatValue2);
      float var3 = var1 ? var0.floatValue6 : eNRF5dDPEBT(var0.floatValue3, var0.floatValue4);
      if ("Static".equals(var0.smooth)) {
         var3 *= 0.3F;
      }

      return new float[]{var2, var3};
   }

   public static boolean PISgvve(long var0, Nxht0batnPKC var2) {
      long var3 = (long)(var2.floatValue24 * 1000.0F);
      if (!lookingAway && var0 - nextLookAwayAt >= var3) {
         lookingAway = true;
         lookAwayStart = var0;
         lookAwayHoldMs = ThreadLocalRandom.current().nextInt(200, 320);
         nextLookAwayAt = var0;
      }

      if (lookingAway && var0 - lookAwayStart >= lookAwayHoldMs) {
         lookingAway = false;
      }

      return lookingAway;
   }

   public static float eNRF5dDPEBT(float var0, float var1) {
      if (var1 < var0) {
         float var2 = var0;
         var0 = var1;
         var1 = var2;
      }

      return var0 == var1 ? var0 : var0 + ThreadLocalRandom.current().nextFloat() * (var1 - var0);
   }

   public static Vec3d I6YK2DAhy5d6(Box var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      double var2 = MathHelper.clamp(var1.player.getEyeY() - var0.minY, 0.15, var0.getLengthY() * 0.85);
      Vec3d var4 = var0.getCenter();
      return new Vec3d(var4.x, var0.minY + var2, var4.z);
   }

   public static Vec3d CIajujZFepuK(LivingEntity var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      Vec3d var2 = var0.getEntityPos().subtract(var1.player.getEntityPos());
      double var3 = Math.hypot(var2.x, var2.z);
      return var3 < 1.0E-4 ? new Vec3d(1.0, 0.0, 0.0) : new Vec3d(-var2.z / var3, 0.0, var2.x / var3);
   }

   public static Vec3d Xfh6DwF7W8X(LivingEntity var0, Box var1, CoQ8qNdGxiR0ZEJf var2) {
      Vec3d var3 = CIajujZFepuK(var0);
      double var4 = (var1.minX + var1.maxX) * 0.5;
      double var6 = (var1.minZ + var1.maxZ) * 0.5;
      double var8 = var1.maxX - var1.minX;
      double var10 = var1.maxY - var1.minY;
      return new Vec3d(
         var4 + var3.x * (var2.floatValue * var8), var1.minY + var2.floatValue2 * var10, var6 + var3.z * (var2.floatValue * var8)
      );
   }

   public static Vec3d aGVLBeN(LivingEntity var0, Box var1, Nxht0batnPKC var2, long var3) {
      int var5 = var2.items.size();
      long var6 = (long)(var2.floatValue14 * 1000.0F / Math.max(0.1F, var2.floatValue22));
      if ("Cycle".equals(var2.cycle)) {
         if (var3 >= nextSwitchMs) {
            pointIndex = (pointIndex + 1) % var5;
            nextSwitchMs = var3 + var6;
         }

         return Xfh6DwF7W8X(var0, var1, var2.items.get(Math.min(pointIndex, var5 - 1)));
      } else if ("Random".equals(var2.cycle)) {
         if (var3 >= nextSwitchMs) {
            pointIndex = ThreadLocalRandom.current().nextInt(var5);
            nextSwitchMs = var3 + var6;
         }

         return Xfh6DwF7W8X(var0, var1, var2.items.get(Math.min(pointIndex, var5 - 1)));
      } else {
         Vec3d var8 = MinecraftClient.getInstance().player.getEyePos();
         Vec3d var9 = MinecraftClient.getInstance().player.getRotationVec(1.0F).normalize();
         Vec3d var10 = null;
         double var11 = Double.MAX_VALUE;

         for (CoQ8qNdGxiR0ZEJf var14 : var2.items) {
            Vec3d var15 = Xfh6DwF7W8X(var0, var1, var14);
            Vec3d var16 = var15.subtract(var8).normalize();
            double var17 = Math.acos(MathHelper.clamp(var9.dotProduct(var16), -1.0, 1.0));
            if (var17 < var11) {
               var11 = var17;
               var10 = var15;
            }
         }

         return var10 != null ? var10 : var1.getCenter();
      }
   }
}
