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


import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.render.RawProjectionMatrix;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.Camera;
import org.joml.Matrix4f;

@nGBvL
@SRt3sbY
public final class CGVRFZQvwbk {
   public static final float CLOSE_STEP = 0.08F;
   public static final float NEAR_PLANE = 0.05F;
   public static boolean renderingDetached;
   public static final float WORLD_SCALE = 0.016F;
   public static RawProjectionMatrix projectionBuffer;
   public static GpuBufferSlice projectionOverride;
   public static final float GUI_RENDERER_Z_OFFSET = 11000.0F;
   public static llKMWBJrPmW state;
   public static final double DISTANCE = 7.5;

   public CGVRFZQvwbk() {
   }

   public static void stop() {
      state = null;
      renderingDetached = false;
      projectionOverride = null;
   }

   public static GpuBufferSlice QuiIrLKhZP04(Matrix4f var0) {
      if (projectionBuffer == null) {
         projectionBuffer = new RawProjectionMatrix("cataclysm_modern_ui_world");
      }

      return projectionBuffer.set(var0);
   }

   public static float TVl4TTh6H(Vec3d var0, float var1, float var2, float var3, float var4) {
      float var5 = var3 * 0.5F;
      float var6 = var4 * 0.5F;
      Vec3d var7 = U40czXlVcs.lastCameraPos;
      float var8 = (float)(var0.x - var7.x);
      float var9 = (float)(var0.y - var7.y);
      float var10 = (float)(var0.z - var7.z);
      Matrix4f var11 = new Matrix4f(U40czXlVcs.lastProjMat)
         .mul(U40czXlVcs.lastModMat)
         .mul(
            new Matrix4f()
               .translate(var8, var9, var10)
               .rotateY((float)Math.toRadians(-var1 + 180.0F))
               .rotateX((float)Math.toRadians(-var2 + 180.0F))
               .translate(-var5, -var6, 0.0F)
         );
      uaoiPQ3YqaiWkDVKY var12 = new uaoiPQ3YqaiWkDVKY(var11, var3, var4);
      hYvHIE8xmwDZ var13 = var12.project(0.0F, var6);
      hYvHIE8xmwDZ var14 = var12.project(var3, var6);
      hYvHIE8xmwDZ var15 = var12.project(var5, 0.0F);
      hYvHIE8xmwDZ var16 = var12.project(var5, var4);
      float var17 = Float.NaN;
      if (var13 != null && var14 != null) {
         var17 = var3 / Math.max(1.0E-4F, Math.abs(var14.x - var13.x));
      }

      float var18 = Float.NaN;
      if (var15 != null && var16 != null) {
         var18 = var4 / Math.max(1.0E-4F, Math.abs(var16.y - var15.y));
      }

      float var19 = 0.0F;
      int var20 = 0;
      if (Float.isFinite(var17) && var17 > 0.0F) {
         var19 += var17;
         var20++;
      }

      if (Float.isFinite(var18) && var18 > 0.0F) {
         var19 += var18;
         var20++;
      }

      return var20 == 0 ? 0.016F : var19 / var20;
   }

   public static float AC0bpCDQl3(float var0) {
      float var1 = 1.70158F;
      float var2 = var0 - 1.0F;
      return 1.0F + (var1 + 1.0F) * var2 * var2 * var2 + var1 * var2 * var2;
   }

   public static boolean hvcbXu5OlY(uaoiPQ3YqaiWkDVKY var0, float var1, float var2) {
      return var0.project(0.0F, 0.0F) != null || var0.project(var1, 0.0F) != null || var0.project(var1, var2) != null || var0.project(0.0F, var2) != null;
   }

   public static boolean isRenderingDetached() {
      return renderingDetached;
   }

   public static GpuBufferSlice projectionOverride() {
      return projectionOverride;
   }

   public static Matrix4f IQxOaViksBk(llKMWBJrPmW var0, float var1, float var2, float var3) {
      float var4 = FAuJdQhJhti(var1);
      if (var4 <= 0.001F) {
         return null;
      }

      Vec3d var5 = U40czXlVcs.lastCameraPos;
      float var6 = var2 * 0.5F;
      float var7 = var3 * 0.5F;
      float var8 = (float)(var0.anchor.x - var5.x);
      float var9 = (float)(var0.anchor.y - var5.y);
      float var10 = (float)(var0.anchor.z - var5.z);
      Matrix4f var11 = new Matrix4f()
         .translate(var8, var9, var10)
         .rotateY((float)Math.toRadians(-var0.yaw + 180.0F))
         .rotateX((float)Math.toRadians(-var0.pitch + 180.0F))
         .scale(var0.worldScale, var0.worldScale, var0.worldScale)
         .scale(var4, var4, 1.0F)
         .translate(-var6, -var7, 0.0F);
      return new Matrix4f(U40czXlVcs.lastProjMat).mul(U40czXlVcs.lastModMat).mul(var11);
   }

   public static void start(bgMsCViEcAFH var0, float var1, float var2) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var3 != null && var3.world != null && var3.player != null && var0 != null) {
         Camera var4 = var3.gameRenderer.getCamera();
         float var5 = var4.getYaw();
         float var6 = var4.getPitch();
         Vec3d var7 = NTUoQY8Ysx(var5, var6);
         double var8 = 7.5 * var3.getWindow().getFramebufferHeight() / 1080.0;
         Vec3d var10 = var4.getCameraPos().add(var7.x * var8, var7.y * var8, var7.z * var8);
         float var11 = GuiRenderUtil.getFixedScaledWidth();
         float var12 = GuiRenderUtil.getFixedScaledHeight();
         state = new llKMWBJrPmW(var0, var10, var5, var6, TVl4TTh6H(var10, var5, var6, var11, var12), cCbJnFY(var1), cCbJnFY(var2), true);
      } else {
         stop();
      }
   }

   public static void render(GuiRenderer var0, DrawContext var1, GpuBufferSlice var2, float var3) {
      llKMWBJrPmW var4 = state;
      if (var4 != null && var0 != null) {
         MinecraftClient var5 = MinecraftClient.getInstance();
         if (var5 == null || var5.world == null || var5.player == null || var5.options.hudHidden) {
            stop();
         } else if (var5.currentScreen != null) {
            stop();
         } else {
            float var6 = GuiRenderUtil.getFixedScaledWidth();
            float var7 = GuiRenderUtil.getFixedScaledHeight();
            float var8 = HlFaQWWlR(var4.previousValue, var4.value, var3);
            Matrix4f var9 = IQxOaViksBk(var4, var8, var6, var7);
            if (var9 != null) {
               uaoiPQ3YqaiWkDVKY var10 = new uaoiPQ3YqaiWkDVKY(var9, var6, var7);
               if (hvcbXu5OlY(var10, var6, var7)) {
                  var4.screen.renderDetachedBackground(var1, var8, var6, var7);
                  var0.render(var2);
                  renderingDetached = true;
                  projectionOverride = QuiIrLKhZP04(new Matrix4f(var9).translate(0.0F, 0.0F, 11000.0F));
                  RenderSystem.backupProjectionMatrix();

                  try {
                     GuiRenderUtil.withProjection(var9, var10, () -> var4.screen.renderDetached(var1, var3));
                     var0.render(var2);
                  } finally {
                     RenderSystem.restoreProjectionMatrix();
                     projectionOverride = null;
                     renderingDetached = false;
                  }
               }
            }
         }
      }
   }

   public static float HlFaQWWlR(float var0, float var1, float var2) {
      float var3 = cCbJnFY(var2);
      return var0 + (var1 - var0) * var3;
   }

   public static void tick() {
      llKMWBJrPmW var0 = state;
      if (var0 != null) {
         var0.previousValue = var0.value;
         if (var0.skipNextTick) {
            var0.skipNextTick = false;
         } else {
            var0.value = Math.max(0.0F, var0.value - 0.08F);
            if (var0.value == 0.0F && var0.previousValue == 0.0F) {
               stop();
            }
         }
      }
   }

   public static float cCbJnFY(float var0) {
      return Math.max(0.0F, Math.min(1.0F, var0));
   }

   public static Vec3d NTUoQY8Ysx(float var0, float var1) {
      double var2 = Math.toRadians(var0);
      double var4 = Math.toRadians(var1);
      double var6 = Math.cos(var4);
      return new Vec3d(-Math.sin(var2) * var6, -Math.sin(var4), Math.cos(var2) * var6);
   }

   public static boolean isActive() {
      return state != null;
   }

   public static float FAuJdQhJhti(float var0) {
      return Math.max(0.001F, AC0bpCDQl3(cCbJnFY(var0)));
   }
}
