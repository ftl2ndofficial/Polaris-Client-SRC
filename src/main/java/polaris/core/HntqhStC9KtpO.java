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


import java.util.Objects;
import java.util.function.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

@nGBvL
@Ml5nP
@esYAbDw
@VaQXV
@SRt3sbY
public final class HntqhStC9KtpO {
   public HntqhStC9KtpO() {
   }

   public static EntityHitResult raytraceEntity(double var0, AoE3L6jZfsNi4Co var2, Predicate<Entity> var3) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      ClientPlayerEntity var5 = var4.player;
      if (var5 == null) {
         return null;
      }

      Vec3d var6 = var5.getCameraPosVec(1.0F);
      Vec3d var7 = var2.toVector();
      Vec3d var8 = var6.add(var7.x * var0, var7.y * var0, var7.z * var0);
      Box var9 = var5.getBoundingBox().stretch(var7.multiply(var0)).expand(1.0, 1.0, 1.0);
      return ProjectileUtil.raycast(var5, var6, var8, var9, var1 -> !var1.isSpectator() && var3.test(var1), var0 * var0);
   }

   public static boolean rayTrace(Vec3d var0, double var1, Box var3) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      Vec3d var5 = Objects.requireNonNull(var4.player).getEyePos();
      return var3 != null && (var3.contains(var5) || var3.raycast(var5, var5.add(var0.multiply(var1))).isPresent());
   }

   public static BlockHitResult raycast(Vec3d var0, Vec3d var1, ShapeType var2, FluidHandling var3, Entity var4) {
      MinecraftClient var5 = MinecraftClient.getInstance();
      ClientWorld var6 = var5.world;
      return var6 == null ? null : var6.raycast(new RaycastContext(var0, var1, var2, var3, var4));
   }

   public static BlockHitResult raycast(double var0, AoE3L6jZfsNi4Co var2, boolean var3) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      return raycast(Objects.requireNonNull(var4.player).getCameraPosVec(1.0F), var0, var2, var3);
   }

   public static boolean rayTrace(dfXqvxoeXrTPX var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      return var1.player != null && var0.getTarget() != null && var1.player.isGliding() && var0.getTarget().isGliding()
         ? true
         : rayTrace(RotationManager.INSTANCE.getRotation().toVector(), var0.getMaximumRange() - 0.25F, var0.getBox());
   }

   public static BlockHitResult raycast(Vec3d var0, double var1, AoE3L6jZfsNi4Co var3, boolean var4) {
      MinecraftClient var5 = MinecraftClient.getInstance();
      Entity var6 = var5.getCameraEntity();
      if (var6 != null && var5.world != null) {
         Vec3d var7 = var3.toVector();
         Vec3d var8 = var0.add(var7.x * var1, var7.y * var1, var7.z * var1);
         FluidHandling var9 = var4 ? FluidHandling.ANY : FluidHandling.NONE;
         return var5.world.raycast(new RaycastContext(var0, var8, ShapeType.OUTLINE, var9, var6));
      } else {
         return null;
      }
   }

   public static boolean rayTrace(double var0, Box var2) {
      return rayTrace(RotationManager.INSTANCE.getRotation().toVector(), var0 - 0.25, var2);
   }

   public static BlockHitResult raycast(Vec3d var0, Vec3d var1, ShapeType var2) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      return raycast(var0, var1, var2, FluidHandling.NONE, var3.player);
   }
}
