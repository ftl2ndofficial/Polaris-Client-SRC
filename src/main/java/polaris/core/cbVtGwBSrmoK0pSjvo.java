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


import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

@nGBvL
@Ml5nP
@esYAbDw
@SRt3sbY
public final class cbVtGwBSrmoK0pSjvo {
   private static final int[][] AABB_EDGES = new int[][]{{0, 1}, {0, 2}, {0, 4}, {1, 3}, {1, 5}, {2, 3}, {2, 6}, {3, 7}, {4, 5}, {4, 6}, {5, 7}, {6, 7}};
   public static final double MAX_SAFE_COORD = 3.0E7;
   public static final double NEAR_PLANE = 0.05;

   public cbVtGwBSrmoK0pSjvo() {
   }

   public static boolean U3E1vZl(j3vDeeXg4AL8wrx var0, TbqiMNfauA var1) {
      if (var0 != null && !(var0.z < 0.0) && !(var0.z > 1.0)) {
         double var2 = var1.screenWidth() * 0.5;
         double var4 = var1.screenHeight() * 0.5;
         return var0.x >= -var2 && var0.x <= var1.screenWidth() + var2 && var0.y >= -var4 && var0.y <= var1.screenHeight() + var4;
      } else {
         return false;
      }
   }

   public static MSZlWfR5yBABhhWr resolveTopAnchor(Vec3d var0, double var1, double var3, TbqiMNfauA var5, rS0YRGISU1peLIMR var6) {
      if (!isFinite(var0)) {
         return var6 != null ? new MSZlWfR5yBABhhWr(var6.centerX(), var6.minY()) : null;
      } else {
         j3vDeeXg4AL8wrx var7 = ASvrrQ4(var0.x, var0.y + var1 + var3, var0.z, var5);
         if (U3E1vZl(var7, var5)) {
            double var8 = var5.screenWidth() * 0.45;
            double var10 = var5.screenHeight() * 0.45;
            return new MSZlWfR5yBABhhWr(
               MathHelper.clamp(var7.x, -var8, var5.screenWidth() + var8), MathHelper.clamp(var7.y, -var10, var5.screenHeight() + var10)
            );
         } else {
            return var6 != null ? new MSZlWfR5yBABhhWr(var6.centerX(), var6.minY()) : null;
         }
      }
   }

   public static boolean isOnScreen(rS0YRGISU1peLIMR var0, TbqiMNfauA var1) {
      double var2 = var1.screenWidth() * 0.35;
      double var4 = var1.screenHeight() * 0.35;
      return var0.maxX() >= -var2 && var0.minX() <= var1.screenWidth() + var2 && var0.maxY() >= -var4 && var0.minY() <= var1.screenHeight() + var4;
   }

   public static boolean XHFv8OuBzFl(float var0, float var1, float var2, TbqiMNfauA var3, double[] var4) {
      Vector4f var5 = var3.projection().transform(var3.clipScratch4().set(var0, var1, var2, 1.0F));
      if (var5.w <= 1.0E-6F) {
         return false;
      }

      float var6 = 1.0F / var5.w;
      float var7 = var5.x * var6;
      float var8 = var5.y * var6;
      float var9 = var5.z * var6;
      if (!Float.isFinite(var7) || !Float.isFinite(var8) || !Float.isFinite(var9)) {
         return false;
      }

      if (!(var9 < -1.0F) && !(var9 > 1.0F)) {
         double var10 = (var7 * 0.5 + 0.5) * var3.screenWidth();
         double var12 = (1.0 - (var8 * 0.5 + 0.5)) * var3.screenHeight();
         if (Double.isFinite(var10) && Double.isFinite(var12)) {
            cMTeaJ8b9M2(var4, var10, var12, var3.screenWidth(), var3.screenHeight());
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static void yPzlnOTlI(Box var0, TbqiMNfauA var1) {
      JjcBxTkg(var0.minX, var0.minY, var0.minZ, var1, var1.corners()[0]);
      JjcBxTkg(var0.maxX, var0.minY, var0.minZ, var1, var1.corners()[1]);
      JjcBxTkg(var0.minX, var0.maxY, var0.minZ, var1, var1.corners()[2]);
      JjcBxTkg(var0.maxX, var0.maxY, var0.minZ, var1, var1.corners()[3]);
      JjcBxTkg(var0.minX, var0.minY, var0.maxZ, var1, var1.corners()[4]);
      JjcBxTkg(var0.maxX, var0.minY, var0.maxZ, var1, var1.corners()[5]);
      JjcBxTkg(var0.minX, var0.maxY, var0.maxZ, var1, var1.corners()[6]);
      JjcBxTkg(var0.maxX, var0.maxY, var0.maxZ, var1, var1.corners()[7]);
   }

   public static j3vDeeXg4AL8wrx projectWorldToScreenSpace(Vec3d var0, TbqiMNfauA var1) {
      return !isFinite(var0) ? null : projectWorldToScreenSpace(var0.x, var0.y, var0.z, var1);
   }

   public static int ulmcs3J(double[] var0, Vector3f var1, Vector3f var2, TbqiMNfauA var3) {
      boolean var4 = tPmRHwoxv(var1);
      boolean var5 = tPmRHwoxv(var2);
      if (var4 == var5) {
         return 0;
      } else {
         Vector3f var6 = vAxCXanHdCP(var1, var2, var3.clipScratch());
         if (var6 == null) {
            return 0;
         } else {
            return XHFv8OuBzFl(var6.x, var6.y, var6.z, var3, var0) ? 1 : 0;
         }
      }
   }

   public static int rFKrZU(double[] var0, Vector3f var1, TbqiMNfauA var2) {
      if (!tPmRHwoxv(var1)) {
         return 0;
      } else {
         return XHFv8OuBzFl(var1.x, var1.y, var1.z, var2, var0) ? 1 : 0;
      }
   }

   public static Vector3f vAxCXanHdCP(Vector3f var0, Vector3f var1, Vector3f var2) {
      float var3 = var1.z - var0.z;
      if (Math.abs(var3) <= 1.0E-6F) {
         return null;
      }

      float var4 = -0.05F;
      float var5 = (var4 - var0.z) / var3;
      return Float.isFinite(var5) && !(var5 < 0.0F) && !(var5 > 1.0F)
         ? var2.set(MathHelper.lerp(var5, var0.x, var1.x), MathHelper.lerp(var5, var0.y, var1.y), var4 - 0.001F)
         : null;
   }

   public static boolean tPmRHwoxv(Vector3f var0) {
      return var0 != null && Float.isFinite(var0.x) && Float.isFinite(var0.y) && Float.isFinite(var0.z) && -var0.z > 0.05;
   }

   public static j3vDeeXg4AL8wrx projectWorldToScreenSpace(double var0, double var2, double var4, TbqiMNfauA var6) {
      return var6 == null ? null : ASvrrQ4(var0, var2, var4, var6);
   }

   public static boolean isFinite(Vec3d var0) {
      return var0 != null
         && Double.isFinite(var0.x)
         && Double.isFinite(var0.y)
         && Double.isFinite(var0.z)
         && Math.abs(var0.x) < 3.0E7
         && Math.abs(var0.y) < 3.0E7
         && Math.abs(var0.z) < 3.0E7;
   }

   public static Box interpolatedBox(Entity var0, float var1) {
      Vec3d var2 = var0.getLerpedPos(var1);
      return var0.getDimensions(var0.getPose()).getBoxAt(var2.x, var2.y, var2.z);
   }

   private static Vector3f[] uP4JoMknZT() {
      Vector3f[] var0 = new Vector3f[8];

      for (int var1 = 0; var1 < var0.length; var1++) {
         var0[var1] = new Vector3f();
      }

      return var0;
   }

   public static j3vDeeXg4AL8wrx ASvrrQ4(double var0, double var2, double var4, TbqiMNfauA var6) {
      Vector3f var7 = JjcBxTkg(var0, var2, var4, var6, var6.pointScratch());
      if (!tPmRHwoxv(var7)) {
         return null;
      } else {
         Vector4f var8 = var6.projection().transform(var6.clipScratch4().set(var7.x, var7.y, var7.z, 1.0F));
         if (var8.w <= 1.0E-6F) {
            return null;
         } else {
            float var9 = 1.0F / var8.w;
            float var10 = var8.x * var9;
            float var11 = var8.y * var9;
            float var12 = var8.z * var9;
            if (Float.isFinite(var10) && Float.isFinite(var11) && Float.isFinite(var12)) {
               double var13 = (var10 * 0.5 + 0.5) * var6.screenWidth();
               double var15 = (1.0 - (var11 * 0.5 + 0.5)) * var6.screenHeight();
               double var17 = var12 * 0.5 + 0.5;
               return Double.isFinite(var13) && Double.isFinite(var15) && Double.isFinite(var17) ? new j3vDeeXg4AL8wrx(var13, var15, var17) : null;
            } else {
               return null;
            }
         }
      }
   }

   public static Vector3f JjcBxTkg(double var0, double var2, double var4, TbqiMNfauA var6, Vector3f var7) {
      var7.set((float)(var0 - var6.cameraPos().x), (float)(var2 - var6.cameraPos().y), (float)(var4 - var6.cameraPos().z));
      var6.viewRotation().transform(var7);
      return var7;
   }

   public static void cMTeaJ8b9M2(double[] var0, double var1, double var3, float var5, float var6) {
      double var7 = MathHelper.clamp(var1, -var5, var5 * 2.0);
      double var9 = MathHelper.clamp(var3, -var6, var6 * 2.0);
      var0[0] = Math.min(var0[0], var7);
      var0[1] = Math.min(var0[1], var9);
      var0[2] = Math.max(var0[2], var7);
      var0[3] = Math.max(var0[3], var9);
   }

   public static rS0YRGISU1peLIMR projectEntityBox(Entity var0, TbqiMNfauA var1) {
      Box var2 = interpolatedBox(var0, var1.tickDelta()).expand(0.025, 0.0, 0.025);
      var2 = new Box(var2.minX, var2.minY, var2.minZ, var2.maxX, var2.maxY + 0.05, var2.maxZ);
      return projectBox(var2, var1);
   }

   public static MSZlWfR5yBABhhWr resolveTopAnchor(Entity var0, TbqiMNfauA var1, rS0YRGISU1peLIMR var2) {
      Vec3d var3 = var0.getLerpedPos(var1.tickDelta());
      double var4 = var0.getDimensions(var0.getPose()).height();
      double var6 = var0 instanceof PlayerEntity ? 0.38 : 0.06;
      return resolveTopAnchor(var3, var4, var6, var1, var2);
   }

   public static TbqiMNfauA createProjectionContext(MinecraftClient var0, float var1) {
      if (var0.gameRenderer != null && var0.getWindow() != null) {
         Camera var2 = var0.gameRenderer.getCamera();
         if (var2 != null && var2.isReady()) {
            Vec3d var3 = isFinite(U40czXlVcs.lastCameraPos) ? U40czXlVcs.lastCameraPos : var2.getCameraPos();
            float var4 = Float.isFinite(var1) ? var1 : U40czXlVcs.lastTickDelta;
            MatrixStack var5 = new MatrixStack();
            var5.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var2.getPitch()));
            var5.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var2.getYaw() + 180.0F));
            return new TbqiMNfauA(
               var3,
               new Matrix4f(U40czXlVcs.lastProjMat),
               new Matrix3f(var5.peek().getPositionMatrix()),
               var0.getWindow().getScaledWidth(),
               var0.getWindow().getScaledHeight(),
               var4,
               uP4JoMknZT(),
               new Vector3f(),
               new Vector3f(),
               new Vector4f(),
               new double[4]
            );
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static rS0YRGISU1peLIMR projectBox(Box var0, TbqiMNfauA var1) {
      if (var0 != null && var1 != null) {
         yPzlnOTlI(var0, var1);
         double[] var2 = var1.bounds();
         var2[0] = Double.POSITIVE_INFINITY;
         var2[1] = Double.POSITIVE_INFINITY;
         var2[2] = Double.NEGATIVE_INFINITY;
         var2[3] = Double.NEGATIVE_INFINITY;
         int var3 = 0;

         for (Vector3f var7 : var1.corners()) {
            var3 += rFKrZU(var2, var7, var1);
         }

         for (int[] var17 : AABB_EDGES) {
            var3 += ulmcs3J(var2, var1.corners()[var17[0]], var1.corners()[var17[1]], var1);
         }

         if (var3 <= 0) {
            return null;
         } else {
            double var13 = var2[0];
            double var16 = var2[1];
            double var8 = var2[2];
            double var10 = var2[3];
            if (Double.isFinite(var13) && Double.isFinite(var16) && Double.isFinite(var8) && Double.isFinite(var10)) {
               return !(var8 <= var13) && !(var10 <= var16) && !(var8 - var13 < 1.0) && !(var10 - var16 < 1.0)
                  ? new rS0YRGISU1peLIMR(var13, var16, var8, var10)
                  : null;
            } else {
               return null;
            }
         }
      } else {
         return null;
      }
   }
}
