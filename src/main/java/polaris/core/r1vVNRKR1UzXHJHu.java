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


import java.util.List;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.AbstractClientPlayerEntity;

@esYAbDw
@dtp3NYrM8Z
@Ml5nP
@SRt3sbY
public final class r1vVNRKR1UzXHJHu {
   public r1vVNRKR1UzXHJHu() {
   }

   public static void draw2DBox(rS0YRGISU1peLIMR var0, int var1, float var2) {
      float var3 = nvD4bBKkKPx((float)var0.minX());
      float var4 = nvD4bBKkKPx((float)var0.minY());
      float var5 = Math.max(2.0F, nvD4bBKkKPx((float)var0.width()));
      float var6 = Math.max(2.0F, nvD4bBKkKPx((float)var0.height()));
      float var7 = Math.max(5.0F, Math.min(Math.min(var5 * 0.34F, var6 * 0.22F), 18.0F));
      Omss1UJ6ZI3U(var3, var4, var5, var6, var7, 3.1F, ColorUtil.rgba(0, 0, 0, Math.round(155.0F * var2)));
      Omss1UJ6ZI3U(var3, var4, var5, var6, var7, 1.35F, ColorUtil.multAlpha(var1, var2));
   }

   public static void wBJfgI(Vec3d var0, Vec3d var1, int var2, float var3) {
      U40czXlVcs.drawLineOverlay(var0, var1, var2, var3);
   }

   public static void drawTagFrame(
      PlayerEntity var0, List<q682VXU8lImpKOsoCc> var1, ItemStack var2, boolean var3, rS0YRGISU1peLIMR var4, MSZlWfR5yBABhhWr var5, float var6, DrawContext var7
   ) {
      boolean var8 = var0 != null;
      float var9 = 6.0F;
      float var10 = 0.0F;

      for (q682VXU8lImpKOsoCc var12 : var1) {
         var10 += GuiRenderUtil.textWidth(var12.font(), var12.text(), var9);
      }

      boolean var34 = !var2.isEmpty();
      boolean var35 = var8;
      float var13 = var35 ? 8.0F : 0.0F;
      float var14 = var35 && !var1.isEmpty() ? 3.2F : 0.0F;
      float var15 = var34 ? 9.0F : 0.0F;
      float var16 = var34 ? var15 + 3.0F : 0.0F;
      float var17 = var34 && !var1.isEmpty() ? 2.8F : 0.0F;
      float var18 = 3.2F;
      float var19 = 1.8F;
      float var20 = Math.max(var9 + var19 * 2.0F + 1.0F, Math.max(var34 ? var16 + 2.0F : 0.0F, var35 ? var13 + 2.0F : 0.0F));
      float var21 = var10 + var13 + var14 + var16 + var17;
      double var22 = var5 != null ? var5.x : var4.centerX();
      double var24 = var5 != null ? var5.y : var4.minY();
      float var26 = (float)(var22 - var21 * 0.5F);
      float var27 = (float)var24 - var20 - 1.0F + 0.0F;
      float var28 = var26 - (var34 && var1.isEmpty() ? 0.0F : var18);
      float var29 = var21 + (var34 && var1.isEmpty() ? 0.0F : var18 * 2.0F);
      GuiRenderUtil.rect(var28, var27 - 1.0F, var29, var20 + 2.0F, 3.0F, ColorUtil.rgba(0, 0, 0, Math.round(185.0F * var6)));
      float var30 = var26;
      if (var35) {
         uIxIFycsi(var7, var0, var30, var27 + (var20 - var13) * 0.5F + 0.0F, var13, var6);
         var30 += var13 + var14;
      }

      if (var34) {
         float var31 = var30;
         float var32 = var27 + (var20 - var16) * 0.5F + 0.0F;
         if (var3) {
            GuiRenderUtil.rect(var31, var32, var16, var16, var16 * 0.5F, ColorUtil.rgba(22, 22, 22, Math.round(170.0F * var6)));
         }

         hZGBvzNjAA4.item(var2, var31 + 1.5F, var32 + 1.5F, var15, cpvUlEyKyAsTTX.noDecorations(var6));
         var30 += var16 + var17;
      }

      float var36 = var27 + (var20 - var9) * 0.5F - 0.75F;

      for (q682VXU8lImpKOsoCc var33 : var1) {
         GuiRenderUtil.text(var33.font(), var33.text(), var30, var36 + 0.0F + var33.yOffset(), var9, ColorUtil.multAlpha(var33.color(), var6));
         var30 += GuiRenderUtil.textWidth(var33.font(), var33.text(), var9);
      }
   }

   public static void drawCompactItemTag(List<WCfuqQITOFm> var0, double var1, double var3, float var5, DrawContext var6) {
      if (var0 != null && !var0.isEmpty()) {
         float var7 = 6.2F;
         float var8 = 11.0F;
         float var9 = 8.5F;
         float var10 = 3.0F;
         float var11 = 4.2F;
         float var12 = 3.0F;
         float var13 = 4.0F;
         float var14 = 0.0F;
         float var15 = 0.0F;

         for (WCfuqQITOFm var17 : var0) {
            var14 = Math.max(var14, GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var17.name(), var7));
            var15 = Math.max(var15, GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, uSU8bFq(var17.count()), var7));
         }

         float var29 = var11 * 2.0F + var9 + var10 + var14 + var13 + var15;
         float var30 = var12 * 2.0F + var0.size() * var8;
         float var18 = (float)var1 - var29 * 0.5F;
         float var19 = (float)var3 - var30 - 2.0F + 0.0F;
         GuiRenderUtil.rect(var18, var19, var29, var30, 3.0F, ColorUtil.rgba(0, 0, 0, Math.round(185.0F * var5)));
         cpvUlEyKyAsTTX var20 = cpvUlEyKyAsTTX.noDecorations(var5);
         float var21 = var19 + var12;

         for (WCfuqQITOFm var23 : var0) {
            float var24 = var21 + (var8 - var9) * 0.5F;
            hZGBvzNjAA4.item(var23.stack(), var18 + var11, var24, var9, var20);
            float var25 = var21 + (var8 - var7) * 0.5F - 0.65F;
            float var26 = var18 + var11 + var9 + var10;
            GuiRenderUtil.text(FontFamily.SEMIBOLD, var23.name(), var26, var25, var7, ColorUtil.rgba(245, 245, 245, Math.round(255.0F * var5)));
            String var27 = uSU8bFq(var23.count());
            float var28 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var27, var7);
            GuiRenderUtil.text(
               FontFamily.SEMIBOLD, var27, var18 + var29 - var11 - var28, var25, var7, ColorUtil.rgba(165, 165, 165, Math.round(245.0F * var5))
            );
            var21 += var8;
         }
      }
   }

   public static float V1A5hzall7vc(ItemStack var0, float var1, float var2, cpvUlEyKyAsTTX var3) {
      if (!var0.isEmpty()) {
         hZGBvzNjAA4.item(var0, var1, var2, 8.0F, var3);
         return var1 + 11.4F;
      } else {
         return var1;
      }
   }

   public static void draw3DCornerBox(Box var0, int var1, float var2) {
      double var3 = Math.max(0.08, Math.min(var0.getLengthX() * 0.38, 0.34));
      double var5 = Math.max(0.18, Math.min(var0.getLengthY() * 0.22, 0.48));
      double var7 = Math.max(0.08, Math.min(var0.getLengthZ() * 0.38, 0.34));
      int var9 = ColorUtil.multAlpha(var1, 0.92F);

      for (int var10 = 0; var10 < 2; var10++) {
         for (int var11 = 0; var11 < 2; var11++) {
            for (int var12 = 0; var12 < 2; var12++) {
               double var13 = var10 == 0 ? var0.minX : var0.maxX;
               double var15 = var11 == 0 ? var0.minY : var0.maxY;
               double var17 = var12 == 0 ? var0.minZ : var0.maxZ;
               double var19 = var10 == 0 ? var3 : -var3;
               double var21 = var11 == 0 ? var5 : -var5;
               double var23 = var12 == 0 ? var7 : -var7;
               Vec3d var25 = new Vec3d(var13, var15, var17);
               U40czXlVcs.drawLineOverlay(var25, new Vec3d(var13 + var19, var15, var17), var9, var2);
               U40czXlVcs.drawLineOverlay(var25, new Vec3d(var13, var15 + var21, var17), var9, var2);
               U40czXlVcs.drawLineOverlay(var25, new Vec3d(var13, var15, var17 + var23), var9, var2);
            }
         }
      }
   }

   public static void Omss1UJ6ZI3U(float var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      float var7 = var0 + var2;
      float var8 = var1 + var3;
      float var9 = var5 * 0.5F;
      GuiRenderUtil.rect(var0 - var9, var1 - var9, var4, var5, 0.0F, var6);
      GuiRenderUtil.rect(var0 - var9, var1 - var9, var5, var4, 0.0F, var6);
      GuiRenderUtil.rect(var7 - var4 + var9, var1 - var9, var4, var5, 0.0F, var6);
      GuiRenderUtil.rect(var7 - var9, var1 - var9, var5, var4, 0.0F, var6);
      GuiRenderUtil.rect(var0 - var9, var8 - var9, var4, var5, 0.0F, var6);
      GuiRenderUtil.rect(var0 - var9, var8 - var4 + var9, var5, var4, 0.0F, var6);
      GuiRenderUtil.rect(var7 - var4 + var9, var8 - var9, var4, var5, 0.0F, var6);
      GuiRenderUtil.rect(var7 - var9, var8 - var4 + var9, var5, var4, 0.0F, var6);
   }

   public static void drawSkeleton(LivingEntity var0, float var1, int var2, float var3) {
      if (var0 != null) {
         double var4 = MathHelper.lerp(var1, var0.lastRenderX, var0.getX());
         double var6 = MathHelper.lerp(var1, var0.lastRenderY, var0.getY());
         double var8 = MathHelper.lerp(var1, var0.lastRenderZ, var0.getZ());
         float var10 = MathHelper.lerpAngleDegrees(var1, var0.lastBodyYaw, var0.bodyYaw);
         float var11 = MathHelper.lerpAngleDegrees(var1, var0.lastHeadYaw, var0.headYaw);
         float var12 = MathHelper.lerp(var1, var0.lastPitch, var0.getPitch());
         float var13 = (float)Math.toRadians(var10);
         float var14 = (float)Math.toRadians(var11);
         float var15 = (float)Math.toRadians(var12);
         boolean var16 = var0 instanceof PlayerEntity;
         PlayerEntity var17 = var16 ? (PlayerEntity)var0 : null;
         boolean var18 = var17 != null && var17.isGliding();
         boolean var19 = var0.isSwimming() || var17 != null && var17.isTouchingWater() && var17.isSprinting();
         boolean var20 = var0.isInSneakingPose();
         float var21 = var0.limbAnimator.getAnimationProgress(var1);
         float var22 = var0.limbAnimator.getAmplitude(var1);
         float var23 = var0.getHandSwingProgress(var1);
         Vec3d var24 = new Vec3d(var4, var6, var8);
         if (!var18 && !var19) {
            float var70 = var0.getHeight();
            float var72 = var70 * 0.88F;
            float var73 = var70 * 0.72F;
            float var74 = var70 * 0.5F;
            float var75 = var70 * 0.38F;
            if (var20) {
               var72 -= 0.25F;
               var73 -= 0.25F;
               var74 -= 0.2F;
               var75 -= 0.15F;
            }

            double var76 = -Math.sin(var13);
            double var77 = Math.cos(var13);
            Vec3d var78 = new Vec3d(var76, 0.0, var77).normalize();
            Vec3d var79 = new Vec3d(var77, 0.0, -var76).normalize();
            double var80 = -Math.sin(var14) * Math.cos(var15);
            double var81 = -Math.sin(var15);
            double var82 = Math.cos(var14) * Math.cos(var15);
            Vec3d var83 = new Vec3d(var80, var81, var82).normalize();
            Vec3d var84 = var24.add(0.0, var72, 0.0).add(var83.multiply(0.12));
            Vec3d var85 = var24.add(0.0, var73, 0.0);
            Vec3d var86 = var24.add(0.0, var74, 0.0);
            Vec3d var87 = var24.add(0.0, var75, 0.0);
            if (var20) {
               var85 = var85.add(var78.multiply(0.15));
               var86 = var86.add(var78.multiply(0.1));
            }

            float var88 = 0.28F;
            Vec3d var48 = var85.add(var79.multiply(var88));
            Vec3d var49 = var85.subtract(var79.multiply(var88));
            float var50 = MathHelper.sin(var21 * 0.6662F) * 1.4F * var22;
            float var51 = -var50;
            if (var23 > 0.0F) {
               var51 -= MathHelper.sin(var23 * (float) Math.PI) * 1.5F;
            }

            Vec3d var52 = new Vec3d(-Math.sin(var13) * Math.sin(var50), -Math.cos(var50), Math.cos(var13) * Math.sin(var50));
            Vec3d var53 = new Vec3d(-Math.sin(var13) * Math.sin(var51), -Math.cos(var51), Math.cos(var13) * Math.sin(var51));
            Vec3d var54 = var48.add(var52.multiply(0.3));
            Vec3d var55 = var54.add(var52.multiply(0.3));
            Vec3d var56 = var49.add(var53.multiply(0.3));
            Vec3d var57 = var56.add(var53.multiply(0.3));
            float var58 = 0.18F;
            Vec3d var59 = var87.add(var79.multiply(var58));
            Vec3d var60 = var87.subtract(var79.multiply(var58));
            float var61 = MathHelper.sin(var21 * 0.6662F) * 1.4F * var22;
            float var62 = -var61;
            Vec3d var63 = new Vec3d(-Math.sin(var13) * Math.sin(var61), -Math.cos(var61), Math.cos(var13) * Math.sin(var61));
            Vec3d var64 = new Vec3d(-Math.sin(var13) * Math.sin(var62), -Math.cos(var62), Math.cos(var13) * Math.sin(var62));
            float var65 = var20 ? 0.3F : 0.38F;
            Vec3d var66 = var59.add(var63.multiply(var65));
            Vec3d var67 = var66.add(var63.multiply(var65));
            Vec3d var68 = var60.add(var64.multiply(var65));
            Vec3d var69 = var68.add(var64.multiply(var65));
            YoFHTtIPC(var84, var85, var2, var3);
            wBJfgI(var85, var86, var2, var3);
            wBJfgI(var86, var87, var2, var3);
            wBJfgI(var85, var48, var2, var3);
            wBJfgI(var48, var54, var2, var3);
            wBJfgI(var54, var55, var2, var3);
            wBJfgI(var85, var49, var2, var3);
            wBJfgI(var49, var56, var2, var3);
            wBJfgI(var56, var57, var2, var3);
            wBJfgI(var87, var59, var2, var3);
            wBJfgI(var59, var66, var2, var3);
            wBJfgI(var66, var67, var2, var3);
            wBJfgI(var87, var60, var2, var3);
            wBJfgI(var60, var68, var2, var3);
            wBJfgI(var68, var69, var2, var3);
         } else {
            Vec3d var25 = var0.getRotationVec(var1).normalize();
            Vec3d var26 = new Vec3d(0.0, 1.0, 0.0);
            Vec3d var27 = var25.crossProduct(var26).normalize();
            if (var27.lengthSquared() < 0.001) {
               var27 = new Vec3d(1.0, 0.0, 0.0);
            }

            var26 = var27.crossProduct(var25).normalize();
            Vec3d var28 = var24.add(0.0, 0.4, 0.0);
            Vec3d var29 = var28.add(var25.multiply(0.35));
            Vec3d var30 = var28.subtract(var25.multiply(0.45));
            Vec3d var31 = var30.subtract(var25.multiply(0.45));
            float var32 = 0.28F;
            Vec3d var33 = var28.add(var27.multiply(var32));
            Vec3d var34 = var28.subtract(var27.multiply(var32));
            float var35 = (float)Math.sin(var21 * 0.6662F) * 0.4F * var22;
            Vec3d var36 = var33.subtract(var25.multiply(0.3)).add(var26.multiply(var35 * 0.2));
            Vec3d var37 = var36.subtract(var25.multiply(0.3));
            Vec3d var38 = var34.subtract(var25.multiply(0.3)).subtract(var26.multiply(var35 * 0.2));
            Vec3d var39 = var38.subtract(var25.multiply(0.3));
            float var40 = 0.18F;
            Vec3d var41 = var31.add(var27.multiply(var40));
            Vec3d var42 = var31.subtract(var27.multiply(var40));
            float var43 = (float)Math.sin(var21 * 0.6662F) * 0.5F * var22;
            Vec3d var44 = var41.subtract(var25.multiply(0.35)).add(var26.multiply(var43 * 0.2));
            Vec3d var45 = var44.subtract(var25.multiply(0.35));
            Vec3d var46 = var42.subtract(var25.multiply(0.35)).subtract(var26.multiply(var43 * 0.2));
            Vec3d var47 = var46.subtract(var25.multiply(0.35));
            YoFHTtIPC(var29, var28, var2, var3);
            wBJfgI(var28, var30, var2, var3);
            wBJfgI(var30, var31, var2, var3);
            wBJfgI(var28, var33, var2, var3);
            wBJfgI(var33, var36, var2, var3);
            wBJfgI(var36, var37, var2, var3);
            wBJfgI(var28, var34, var2, var3);
            wBJfgI(var34, var38, var2, var3);
            wBJfgI(var38, var39, var2, var3);
            wBJfgI(var31, var41, var2, var3);
            wBJfgI(var41, var44, var2, var3);
            wBJfgI(var44, var45, var2, var3);
            wBJfgI(var31, var42, var2, var3);
            wBJfgI(var42, var46, var2, var3);
            wBJfgI(var46, var47, var2, var3);
         }
      }
   }

   public static void YoFHTtIPC(Vec3d var0, Vec3d var1, int var2, float var3) {
      Vec3d var4 = MinecraftClient.getInstance().gameRenderer.getCamera().getCameraPos();
      Vec3d var5 = var0.subtract(var4).normalize();
      Vec3d var6 = var5.crossProduct(new Vec3d(0.0, 1.0, 0.0)).normalize();
      if (var6.lengthSquared() < 0.001) {
         var6 = new Vec3d(1.0, 0.0, 0.0);
      }

      Vec3d var7 = var6.crossProduct(var5).normalize();
      float var8 = 0.18F;
      byte var9 = 24;
      Vec3d var10 = null;

      for (int var11 = 0; var11 <= var9; var11++) {
         double var12 = var11 % var9 * ((Math.PI * 2) / var9);
         Vec3d var14 = var0.add(var6.multiply(Math.cos(var12) * var8)).add(var7.multiply(Math.sin(var12) * var8));
         if (var10 != null) {
            wBJfgI(var10, var14, var2, var3);
         }

         var10 = var14;
      }

      wBJfgI(var0.subtract(var7.multiply(var8)), var1, var2, var3);
   }

   public static void drawHealthBar(rS0YRGISU1peLIMR var0, LivingEntity var1, float var2, ResEP8QfBXPg var3) {
      float var4 = var3.resolveDisplayHealth(var1);
      float var5 = Math.max(1.0F, var1.getMaxHealth() + var1.getAbsorptionAmount());
      var5 = Math.max(var5, var4);
      float var6 = Math.clamp(var4 / var5, 0.0F, 1.0F);
      float var7 = (float)var0.minX() - 4.6F;
      float var8 = (float)var0.minY();
      float var9 = (float)var0.height();
      float var10 = Math.max(1.0F, var9 * var6);
      int var11 = ColorUtil.lerpColor(ColorUtil.rgba(255, 70, 70, 240), ColorUtil.rgba(80, 255, 120, 240), var6);
      GuiRenderUtil.rect(var7, var8, 2.1F, var9, 1.0F, ColorUtil.rgba(0, 0, 0, Math.round(135.0F * var2)));
      GuiRenderUtil.rect(var7, var8 + var9 - var10, 2.1F, var10, 1.0F, ColorUtil.multAlpha(var11, var2));
   }

   public static void drawPotions(LivingEntity var0, rS0YRGISU1peLIMR var1, float var2) {
      if (!var0.getStatusEffects().isEmpty()) {
         float var3 = (float)var1.maxX() + 4.0F;
         float var4 = (float)var1.minY() + 1.0F;
         int var5 = 0;

         for (StatusEffectInstance var7 : var0.getStatusEffects()) {
            if (var5 >= 5) {
               break;
            }

            GuiRenderUtil.effectIcon(var7, var3, var4 - 0.4F, 7.0F, ColorUtil.rgba(255, 255, 255, Math.round(235.0F * var2)));
            GuiRenderUtil.text(
               FontFamily.SEMIBOLD, PxXJM6iosb(var7), var3 + 8.2F, var4 + 0.1F, 5.8F, ColorUtil.rgba(235, 235, 235, Math.round(230.0F * var2))
            );
            var4 += 8.5F;
            var5++;
         }
      }
   }

   public static void uIxIFycsi(DrawContext var0, PlayerEntity var1, float var2, float var3, float var4, float var5) {
      if (var0 != null && var1 instanceof AbstractClientPlayerEntity var6 && !(var4 <= 0.0F) && !(var5 <= 0.0F)) {
         Identifier var7 = var6.getSkin().body().texturePath();
         String var8 = var7.toString();
         int var9 = ColorUtil.rgba(255, 255, 255, Math.round(255.0F * Math.clamp(var5, 0.0F, 1.0F)));
         GuiRenderUtil.imageUvNearest(var8, var2, var3, var4, var4, 2.0F, 1.0F, 0.125F, 0.125F, 0.25F, 0.25F, var9);
         GuiRenderUtil.imageUvNearest(var8, var2, var3, var4, var4, 2.0F, 1.0F, 0.625F, 0.125F, 0.75F, 0.25F, var9);
      }
   }

   public static String RBh3Ev(int var0) {
      if (var0 >= 0 && var0 < 72000) {
         int var1 = Math.max(0, var0 / 20);
         return var1 / 60 + ":" + (var1 % 60 < 10 ? "0" : "") + var1 % 60;
      } else {
         return "**:**";
      }
   }

   public static void drawEquipment(PlayerEntity var0, rS0YRGISU1peLIMR var1, MSZlWfR5yBABhhWr var2, float var3) {
      ItemStack var4 = var0.getOffHandStack();
      ItemStack var5 = var0.getEquippedStack(EquipmentSlot.HEAD);
      ItemStack var6 = var0.getEquippedStack(EquipmentSlot.CHEST);
      ItemStack var7 = var0.getEquippedStack(EquipmentSlot.LEGS);
      ItemStack var8 = var0.getEquippedStack(EquipmentSlot.FEET);
      ItemStack var9 = var0.getMainHandStack();
      int var10 = fXaHT3GSsG(var4, var5, var6, var7, var8, var9);
      if (var10 != 0) {
         float var11 = var10 * 10.0F + (var10 - 1) * 1.4F;
         double var12 = var2 != null ? var2.x : var1.centerX();
         double var14 = var2 != null ? var2.y : var1.minY();
         float var16 = (float)(var12 - var11 * 0.5F);
         float var17 = (float)var14 - 27.0F;
         cpvUlEyKyAsTTX var18 = cpvUlEyKyAsTTX.decorated(var3);
         var16 = V1A5hzall7vc(var4, var16, var17, var18);
         var16 = V1A5hzall7vc(var5, var16, var17, var18);
         var16 = V1A5hzall7vc(var6, var16, var17, var18);
         var16 = V1A5hzall7vc(var7, var16, var17, var18);
         var16 = V1A5hzall7vc(var8, var16, var17, var18);
         V1A5hzall7vc(var9, var16, var17, var18);
      }
   }

   public static String PxXJM6iosb(StatusEffectInstance var0) {
      String var1 = ((StatusEffect)var0.getEffectType().value()).getName().getString();
      int var2 = var0.getAmplifier() + 1;
      return var1 + (var2 > 1 ? " " + var2 : "") + " " + RBh3Ev(var0.getDuration());
   }

   public static float resolve3DLineWidth(MinecraftClient var0, Box var1) {
      double var2 = var0.gameRenderer.getCamera().getCameraPos().distanceTo(var1.getCenter());
      return (float)MathHelper.clamp(2.4 - var2 * 0.012, 1.05, 2.4);
   }

   public static int fXaHT3GSsG(ItemStack var0, ItemStack var1, ItemStack var2, ItemStack var3, ItemStack var4, ItemStack var5) {
      int var6 = 0;
      if (!var0.isEmpty()) {
         var6++;
      }

      if (!var1.isEmpty()) {
         var6++;
      }

      if (!var2.isEmpty()) {
         var6++;
      }

      if (!var3.isEmpty()) {
         var6++;
      }

      if (!var4.isEmpty()) {
         var6++;
      }

      if (!var5.isEmpty()) {
         var6++;
      }

      return var6;
   }

   public static String uSU8bFq(int var0) {
      return var0 > 1 ? "x" + var0 : "x1";
   }

   public static float nvD4bBKkKPx(float var0) {
      return Math.round(var0 * 2.0F) / 2.0F;
   }

   public static int healthTextColor(LivingEntity var0, ResEP8QfBXPg var1) {
      float var2 = var1.resolveDisplayHealth(var0);
      float var3 = Math.max(1.0F, var0.getMaxHealth() + var0.getAbsorptionAmount());
      var3 = Math.max(var3, var2);
      return ColorUtil.lerpColor(ColorUtil.rgba(255, 70, 70, 255), ColorUtil.rgba(70, 255, 115, 255), Math.clamp(var2 / var3, 0.0F, 1.0F));
   }
}
