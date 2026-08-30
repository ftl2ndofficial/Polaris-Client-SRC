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


import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

@Ml5nP
@VaQXV
@nGBvL
public final class m6GHiKl7dwD {
   public static final HoHb6zipGTKw POINT_TIMER = new HoHb6zipGTKw();
   public static final Random RANDOM = new Random();
   public static final List<Vec3d> CACHED_OFFSETS = new ArrayList<>();
   public static int currentPointIndex;
   public static final HoHb6zipGTKw UPDATE_TIMER = new HoHb6zipGTKw();

   public m6GHiKl7dwD() {
   }

   public static Vec3d custom(Entity var0, int var1, float var2) {
      if (var0 == null) {
         return Vec3d.ZERO;
      }

      if (UPDATE_TIMER.every(1000.0) || CACHED_OFFSETS.isEmpty()) {
         BisXMMKVW3(var0, var1);
         currentPointIndex = 0;
         POINT_TIMER.reset();
      }

      if (POINT_TIMER.finished(var2)) {
         currentPointIndex = (currentPointIndex + 1) % CACHED_OFFSETS.size();
         POINT_TIMER.reset();
      }

      return CACHED_OFFSETS.isEmpty() ? var0.getEntityPos() : var0.getEntityPos().add(CACHED_OFFSETS.get(currentPointIndex));
   }

   public static Vec3d brain(Entity var0, float var1, float var2) {
      double var3 = MinecraftClient.getInstance().player.getEntityPos().distanceTo(var0.getEntityPos());
      double var5 = MathHelper.clamp((var3 - var1) / (var2 - var1), 0.0, 1.0);
      double var7 = 0.2 + 0.6000000000000001 * var5;
      return new Vec3d(var0.getX(), var0.getY() + var0.getHeight() * var7, var0.getZ());
   }

   public static Vec3d closest(Entity var0) {
      if (var0 == null) {
         return Vec3d.ZERO;
      }

      Vec3d var1 = MinecraftClient.getInstance().player.getEyePos();
      double var2 = MathHelper.clamp(var1.x, var0.getBoundingBox().minX, var0.getBoundingBox().maxX);
      double var4 = MathHelper.clamp(var1.y, var0.getBoundingBox().minY, var0.getBoundingBox().maxY);
      double var6 = MathHelper.clamp(var1.z, var0.getBoundingBox().minZ, var0.getBoundingBox().maxZ);
      return new Vec3d(var2, var4, var6);
   }

   public static Vec3d getBestPoint(Vec3d var0, Entity var1) {
      return var1 == null
         ? Vec3d.ZERO
         : new Vec3d(
            MathHelper.clamp(var0.x, var1.getBoundingBox().minX, var1.getBoundingBox().maxX),
            MathHelper.clamp(var0.y, var1.getBoundingBox().minY, var1.getBoundingBox().maxY),
            MathHelper.clamp(var0.z, var1.getBoundingBox().minZ, var1.getBoundingBox().maxZ)
         );
   }

   public static Vec3d hitbox(Entity var0, float var1, float var2, float var3, float var4) {
      MinecraftClient var5 = MinecraftClient.getInstance();
      double var6 = var0.getWidth() / var4;
      double var8 = MathHelper.clamp(var0.getEyeY() - var0.getY(), 0.0, var0.getHeight());
      double var10 = MathHelper.clamp(var5.player.getX() - var0.getX(), -var6, var6);
      double var12 = MathHelper.clamp(var5.player.getZ() - var0.getZ(), -var6, var6);
      return new Vec3d(var0.getX() + var10 / var1, var0.getY() + var8 / var2, var0.getZ() + var12 / var3);
   }

   public static void BisXMMKVW3(Entity var0, int var1) {
      CACHED_OFFSETS.clear();
      double var2 = var0.getWidth();
      double var4 = var0.getHeight();

      for (int var6 = 0; var6 < var1; var6++) {
         CACHED_OFFSETS.add(new Vec3d((RANDOM.nextDouble() - 0.5) * var2, RANDOM.nextDouble() * var4, (RANDOM.nextDouble() - 0.5) * var2));
      }
   }
}
