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


import net.minecraft.util.math.Vec3d;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import org.joml.Matrix4f;

@SRt3sbY
@esYAbDw
@dtp3NYrM8Z
public final class WXd8WYDVZT8aKHy6OO {
   public static final float SCAN_SPEED = 2.0F;
   public static float backdropCenterY = 0.5F;
   public static final float OPEN_SCALE_START = 0.5F;
   public static final int DARKNESS_MAX_ALPHA = 128;
   public static float backdropProgress;
   public static long backdropFrameMs;
   public static float backdropCenterX = 0.5F;
   public static final float CAMERA_MODIFIER = 4.0F;

   public WXd8WYDVZT8aKHy6OO() {
   }

   public static boolean moduleAppearEnabled() {
      return true;
   }

   public static void renderDarkness(float var0, float var1, float var2) {
      int var3 = darknessAlpha(var0);
      if (hologramBackdropActive()) {
         var3 = Math.round(14.0F * Jd025Ft8Eu(var0));
      }

      if (var3 > 1) {
         GuiRenderUtil.rect(-5.0F, -5.0F, var1 + 10.0F, var2 + 10.0F, 0.0F, ColorUtil.rgba(0, 0, 0, var3));
      }
   }

   public static float cameraOffsetX(float var0) {
      if (!openCameraEnabled()) {
         return 0.0F;
      }

      MinecraftClient var1 = MinecraftClient.getInstance();
      ClientPlayerEntity var2 = var1 != null ? var1.player : null;
      return var2 == null ? 0.0F : (var0 - var2.getYaw()) * 4.0F;
   }

   public static float cameraOffsetY(float var0) {
      if (!openCameraEnabled()) {
         return 0.0F;
      }

      MinecraftClient var1 = MinecraftClient.getInstance();
      ClientPlayerEntity var2 = var1 != null ? var1.player : null;
      return var2 == null ? 0.0F : (var0 - var2.getPitch()) * 4.0F;
   }

   public static boolean openScanEnabled() {
      return true;
   }

   public static int darknessAlpha(float var0) {
      if (!openDarknessEnabled()) {
         return 0;
      }

      float var1 = Jd025Ft8Eu(var0);
      float var2 = var1 * var1 * (3.0F - 2.0F * var1);
      return Math.round(128.0F * var2);
   }

   public static int lwOZJlLTr5(int var0, float var1) {
      float var2 = Math.max(0.0F, Math.min(1.0F, var1));
      int var3 = ColorUtil.getRed(var0);
      int var4 = ColorUtil.getGreen(var0);
      int var5 = ColorUtil.getBlue(var0);
      return ColorUtil.rgba(Math.round(var3 + (255 - var3) * var2), Math.round(var4 + (255 - var4) * var2), Math.round(var5 + (255 - var5) * var2), 255);
   }

   public static int MfqQeZ(int var0, float var1) {
      float var2 = Math.max(0.0F, Math.min(1.0F, var1));
      return ColorUtil.rgba(
         Math.round(ColorUtil.getRed(var0) * (1.0F - var2)),
         Math.round(ColorUtil.getGreen(var0) * (1.0F - var2)),
         Math.round(ColorUtil.getBlue(var0) * (1.0F - var2)),
         255
      );
   }

   public static void captureBackdropCenter() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0 != null && var0.getWindow() != null && var0.mouse != null) {
         int var1 = var0.getWindow().getWidth();
         int var2 = var0.getWindow().getHeight();
         backdropCenterX = var1 <= 0 ? 0.5F : Jd025Ft8Eu((float)(var0.mouse.getX() / var1));
         backdropCenterY = var2 <= 0 ? 0.5F : Jd025Ft8Eu((float)(var0.mouse.getY() / var2));
      } else {
         backdropCenterX = 0.5F;
         backdropCenterY = 0.5F;
      }
   }

   public static void renderBackdrop() {
      if (!DmgrcIT5wne.isDisabledAfterError() && System.currentTimeMillis() - backdropFrameMs <= 120L && !(backdropProgress <= 0.01F)) {
         MinecraftClient var0 = MinecraftClient.getInstance();
         if (var0 != null && var0.getWindow() != null && var0.mouse != null) {
            int var1 = var0.getWindow().getWidth();
            int var2 = var0.getWindow().getHeight();
            float var3 = var1 <= 0 ? 0.5F : Jd025Ft8Eu((float)(var0.mouse.getX() / var1));
            float var4 = var2 <= 0 ? 0.5F : Jd025Ft8Eu((float)(var0.mouse.getY() / var2));
            float var5 = (float)(System.currentTimeMillis() % 3600000L) / 1000.0F;
            float[] var6 = new float[]{backdropProgress, 1.0F, 0.5F, 0.5F, 0.0F, 0.0F, 0.0F, 0.0F};
            DmgrcIT5wne.apply(var3, var4, backdropProgress, backdropCenterX, backdropCenterY, var5, var6);
         }
      }
   }

   public static void onGuiClosing() {
      RvjVEzPn9DsBllFpDv.clearMenuWaves();
   }

   public static float Jd025Ft8Eu(float var0) {
      if (var0 < 0.0F) {
         return 0.0F;
      } else {
         return var0 > 1.0F ? 1.0F : var0;
      }
   }

   public static boolean openDarknessEnabled() {
      return true;
   }

   public static float[] captureLook() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      ClientPlayerEntity var1 = var0 != null ? var0.player : null;
      return var1 == null ? new float[]{0.0F, 0.0F} : new float[]{var1.getYaw(), var1.getPitch()};
   }

   public static void reportBackdrop(float var0) {
      backdropProgress = Jd025Ft8Eu(var0);
      backdropFrameMs = System.currentTimeMillis();
   }

   public static void renderScanIfNeeded(Framebuffer var0, Matrix4f var1, Matrix4f var2, Vec3d var3) {
      if (!WiOGBcsT4VFTbov.shouldDisableFragEffectScanShader() && !RvjVEzPn9DsBllFpDv.isDisabledAfterError()) {
         if (RvjVEzPn9DsBllFpDv.hasActiveWaves()) {
            int var4 = HQYMOA2zFW.current().accentColor;
            int var5 = lwOZJlLTr5(var4, 0.45F);
            int var6 = lwOZJlLTr5(var4, 0.18F);
            int var7 = MfqQeZ(var4, 0.18F);
            int var8 = lwOZJlLTr5(var4, 0.6F);
            int var9 = lwOZJlLTr5(var4, 0.7F);
            int var10 = ColorUtil.interpolateColor(var4, ColorUtil.WHITE, 0.28F);
            int var11 = MfqQeZ(var4, 0.08F);
            int var12 = MfqQeZ(var4, 0.35F);
            RvjVEzPn9DsBllFpDv.render(var0, var1, var2, var3, 2.0F, var5, var6, var7, var8, var9, var10, var11, var12);
         }
      }
   }

   public static void onGuiOpening() {
      if (openScanEnabled()) {
         MinecraftClient var0 = MinecraftClient.getInstance();
         ClientPlayerEntity var1 = var0 != null ? var0.player : null;
         if (var1 != null && !WiOGBcsT4VFTbov.shouldDisableFragEffectScanShader() && !RvjVEzPn9DsBllFpDv.isDisabledAfterError()) {
            Vec3d var2 = var1.getEntityPos().add(0.0, 0.12, 0.0);
            RvjVEzPn9DsBllFpDv.pingMenuOpen(var2);
         }
      } else {
         RvjVEzPn9DsBllFpDv.clearMenuWaves();
      }
   }

   public static float openScale(float var0) {
      float var1 = Jd025Ft8Eu(var0);
      return !openScaleEnabled() ? 1.0F : 0.5F + 0.5F * var1;
   }

   public static boolean openScaleEnabled() {
      return true;
   }

   public static double unprojectY(double var0, float var2, float var3, float var4) {
      float var5 = var4 <= 1.0E-4F ? 1.0F : var4;
      return (var0 - var2 - var3) / var5 + var3;
   }

   public static boolean hologramBackdropActive() {
      return !DmgrcIT5wne.isDisabledAfterError() && backdropProgress > 0.01F;
   }

   public static boolean openCameraEnabled() {
      return true;
   }

   public static double unprojectX(double var0, float var2, float var3, float var4) {
      float var5 = var4 <= 1.0E-4F ? 1.0F : var4;
      return (var0 - var2 - var3) / var5 + var3;
   }
}
