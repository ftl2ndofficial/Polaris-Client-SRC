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


import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.OptionalInt;
import net.minecraft.client.gl.UniformType;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

@VaQXV
@esYAbDw
@nGBvL
@Ml5nP
public final class RvjVEzPn9DsBllFpDv {
   public static final Matrix4f inverseProjectionScratch = new Matrix4f();
   public static final Matrix4f projectionScratch = new Matrix4f();
   public static final Identifier FRAGMENT_SHADER = Identifier.of("cataclysm", "effects/frag_effect_scan/frag_effect_scan");
   public static final float BASE_GROWTH_DURATION = 6400.0F;
   public static boolean disabledAfterError;
   public static RenderPipeline pipeline;
   public static final float FLICK_DURATION_MULTIPLIER = 0.5F;
   public static GpuBuffer uniformBuffer;
   public static final Identifier PIPELINE_ID = Identifier.of("cataclysm", "pipeline/effects/frag_effect_scan");
   public static final ArrayDeque<MR6apJd6E99KEBt> activeWaves = new ArrayDeque<>();
   public static final MinecraftClient MINECRAFT = MinecraftClient.getInstance();
   public static final Matrix4f inverseViewScratch = new Matrix4f();
   public static GpuTexture depthCopyTexture;
   public static final Matrix4f viewScratch = new Matrix4f();
   public static final int UNIFORM_SIZE = 256;
   public static final float INITIAL_RADIUS = 1.0F;
   public static GpuTextureView depthCopyTextureView;
   public static int depthCopyWidth = -1;
   public static int depthCopyHeight = -1;
   public static final int MAX_ACTIVE_WAVES = 4;
   public static final Identifier VERTEX_SHADER = Identifier.of("cataclysm", "effects/frag_effect_scan/frag_effect_scan");

   public RvjVEzPn9DsBllFpDv() {
   }

   public static void wwnKwzTI() {
      if (depthCopyTextureView != null) {
         depthCopyTextureView.close();
         depthCopyTextureView = null;
      }

      if (depthCopyTexture != null) {
         depthCopyTexture.close();
         depthCopyTexture = null;
      }

      depthCopyWidth = -1;
      depthCopyHeight = -1;
   }

   public static void iqVijRC(
      CommandEncoder var0,
      GpuTextureView var1,
      GpuTextureView var2,
      Matrix4f var3,
      Matrix4f var4,
      Vec3d var5,
      Vec3d var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      int var12,
      int var13,
      int var14,
      int var15
   ) {
      GpuBuffer var16 = wWRjXLE3DyPnnQC.getOrCreate();
      if (var1 != null && var2 != null && var16 != null) {
         ByteBuffer var17 = MemoryUtil.memAlloc(256);

         try {
            nrzT3VPNK(var17, var3);
            nrzT3VPNK(var17, var4);
            EZUgikj0KX(var17, (float)var5.x, (float)var5.y, (float)var5.z, var7);
            EZUgikj0KX(var17, (float)var6.x, (float)var6.y, (float)var6.z, Math.max(var8, 1.0E-4F));
            XuAytUSl0oJ(var17, var12);
            XuAytUSl0oJ(var17, var13);
            XuAytUSl0oJ(var17, var14);
            XuAytUSl0oJ(var17, var15);
            EZUgikj0KX(var17, var9, var10, var11, 0.0F);

            while (var17.position() < 256) {
               var17.put((byte)0);
            }

            var17.flip();
            var0.writeToBuffer(uniformBuffer.slice(), var17);
            RenderPass var18 = var0.createRenderPass(() -> "cataclysm:frag_effect_scan", var1, OptionalInt.empty());

            try {
               var18.setPipeline(pipeline);
               var18.setVertexBuffer(0, var16);
               var18.setUniform("Uniforms", uniformBuffer);
               var18.bindTexture("DepthSampler", var2, mxMIgaaD70e0s.nearest());
               var18.draw(0, 6);
            } catch (Throwable var26) {
               if (var18 != null) {
                  try {
                     var18.close();
                  } catch (Throwable var25) {
                     var26.addSuppressed(var25);
                  }
               }

               throw var26;
            }

            if (var18 != null) {
               var18.close();
            }
         } finally {
            MemoryUtil.memFree(var17);
         }
      }
   }

   public static void clearMenuWaves() {
      activeWaves.removeIf(var0 -> var0.menuOnly);
      if (activeWaves.isEmpty()) {
         wwnKwzTI();
      }
   }

   public static float TJjb8M() {
      return Math.max(96.0F, ((Integer)MINECRAFT.options.getViewDistance().getValue() + 1) * 16.0F);
   }

   public static int CGPFCEPZMtuQ(int var0, float var1) {
      float var2 = Math.clamp(var1, 0.0F, 1.0F);
      return ColorUtil.rgba(
         Math.round(ColorUtil.getRed(var0) * var2),
         Math.round(ColorUtil.getGreen(var0) * var2),
         Math.round(ColorUtil.getBlue(var0) * var2),
         Math.round(255.0F * var2)
      );
   }

   public static void nrzT3VPNK(ByteBuffer var0, Matrix4f var1) {
      var0.putFloat(var1.m00()).putFloat(var1.m01()).putFloat(var1.m02()).putFloat(var1.m03());
      var0.putFloat(var1.m10()).putFloat(var1.m11()).putFloat(var1.m12()).putFloat(var1.m13());
      var0.putFloat(var1.m20()).putFloat(var1.m21()).putFloat(var1.m22()).putFloat(var1.m23());
      var0.putFloat(var1.m30()).putFloat(var1.m31()).putFloat(var1.m32()).putFloat(var1.m33());
   }

   public static void clear() {
      activeWaves.clear();
      wwnKwzTI();
   }

   public static boolean hasActiveWaves() {
      return activeWaves.isEmpty() ? false : UQCF2xaGxIH();
   }

   public static float ZGiOwr(long var0, float var2, float var3) {
      float var4 = yoWci4chSkrUFYggVQ.expoInOut(hdscPWach1(var0, var2 * var3));
      return 1.0F + (TJjb8M() - 1.0F) * var4;
   }

   public static void EZUgikj0KX(ByteBuffer var0, float var1, float var2, float var3, float var4) {
      var0.putFloat(var1).putFloat(var2).putFloat(var3).putFloat(var4);
   }

   public static float e7PRhNMwznI(float var0, float var1) {
      float var2 = Math.clamp(var1, 0.25F, 2.0F);
      return Math.max(280.0F, var0 / var2);
   }

   public static boolean UQCF2xaGxIH() {
      Iterator var0 = activeWaves.iterator();
      long var1 = System.currentTimeMillis();

      while (var0.hasNext()) {
         MR6apJd6E99KEBt var3 = (MR6apJd6E99KEBt)var0.next();
         float var4 = e7PRhNMwznI(6400.0F, var3.speedMultiplier) * var3.durationScale;
         if ((float)(var1 - var3.startedAt) >= var4) {
            var0.remove();
         }
      }

      return !activeWaves.isEmpty();
   }

   public static void pingMenuOpen(Vec3d var0) {
      activeWaves.removeIf(var0x -> var0x.menuOnly);
      ping(var0, 2.0F, 0.28F, true);
   }

   public static float pUTNhcP(long var0, float var2) {
      float var3 = yoWci4chSkrUFYggVQ.quintOut(hdscPWach1(var0, var2));
      return 1.0F + (TJjb8M() - 1.0F) * var3;
   }

   public static void ping(Vec3d var0, float var1, float var2, boolean var3) {
      if (var0 != null) {
         while (activeWaves.size() >= 4) {
            activeWaves.removeFirst();
         }

         activeWaves.addLast(new MR6apJd6E99KEBt(var0, System.currentTimeMillis(), Math.clamp(var1, 0.25F, 2.0F), Math.clamp(var2, 0.08F, 1.0F), var3));
      }
   }

   public static void UHUEIRQ() {
      try {
         pipeline = RenderPipeline.builder(new Snippet[0])
            .withLocation(PIPELINE_ID)
            .withVertexShader(VERTEX_SHADER)
            .withFragmentShader(FRAGMENT_SHADER)
            .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
            .withUniform("Uniforms", UniformType.UNIFORM_BUFFER)
            .withSampler("DepthSampler")
            .withBlend(BlendFunction.ADDITIVE)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withDepthWrite(false)
            .build();
         uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:frag_effect_scan_uniforms", 136, 256L);
      } catch (Throwable var1) {
         disabledAfterError = true;
         var1.printStackTrace();
         pipeline = null;
         uniformBuffer = null;
      }
   }

   public static float hdscPWach1(long var0, float var2) {
      return Math.clamp((float)(System.currentTimeMillis() - var0) / var2, 0.0F, 1.0F);
   }

   public static boolean CxWncUsyM2sG(int var0, int var1) {
      if (var0 <= 0 || var1 <= 0) {
         return false;
      }

      if (depthCopyTexture != null && depthCopyTextureView != null && depthCopyWidth == var0 && depthCopyHeight == var1) {
         return true;
      }

      wwnKwzTI();
      GpuDevice var2 = RenderSystem.tryGetDevice();
      if (var2 == null) {
         return false;
      }

      depthCopyTexture = var2.createTexture(() -> "cataclysm:frag_effect_depth_copy", 5, TextureFormat.DEPTH32, var0, var1, 1, 1);
      depthCopyTextureView = var2.createTextureView(depthCopyTexture);
      depthCopyWidth = var0;
      depthCopyHeight = var1;
      return true;
   }

   public static boolean isDisabledAfterError() {
      return disabledAfterError;
   }

   public static float toe64KrWsTaz(float var0) {
      float var1 = Math.clamp(var0, 0.0F, 1.0F);
      return var1 > 0.5F ? (1.0F - var1) * 2.0F : var1 * 2.0F;
   }

   public static void ping(Vec3d var0, float var1) {
      ping(var0, var1, 1.0F, false);
   }

   public static void XuAytUSl0oJ(ByteBuffer var0, int var1) {
      var0.putFloat(ColorUtil.getRed(var1) / 255.0F);
      var0.putFloat(ColorUtil.getGreen(var1) / 255.0F);
      var0.putFloat(ColorUtil.getBlue(var1) / 255.0F);
      var0.putFloat(ColorUtil.getAlpha(var1) / 255.0F);
   }

   public static void render(
      Framebuffer var0,
      Matrix4f var1,
      Matrix4f var2,
      Vec3d var3,
      float var4,
      int var5,
      int var6,
      int var7,
      int var8,
      int var9,
      int var10,
      int var11,
      int var12
   ) {
      if (!disabledAfterError && !activeWaves.isEmpty()) {
         if (UQCF2xaGxIH()) {
            if (pipeline == null) {
               UHUEIRQ();
            }

            if (pipeline != null && uniformBuffer != null) {
               if (var0 != null && var0.getColorAttachmentView() != null && var0.getDepthAttachment() != null) {
                  if (CxWncUsyM2sG(var0.textureWidth, var0.textureHeight)) {
                     try {
                        Matrix4f var13 = projectionScratch.set(var1);
                        Matrix4f var14 = viewScratch.set(var2);
                        Matrix4f var15 = inverseProjectionScratch.set(var13).invert();
                        Matrix4f var16 = inverseViewScratch.set(var14).invert();
                        CommandEncoder var17 = RenderSystem.getDevice().createCommandEncoder();
                        var17.copyTextureToTexture(var0.getDepthAttachment(), depthCopyTexture, 0, 0, 0, 0, 0, var0.textureWidth, var0.textureHeight);

                        for (MR6apJd6E99KEBt var19 : activeWaves) {
                           float var20 = e7PRhNMwznI(6400.0F, var19.speedMultiplier) * var19.durationScale;
                           float var21 = pUTNhcP(var19.startedAt, var20);
                           float var22 = ZGiOwr(var19.startedAt, var20, 0.5F);
                           float var23 = hdscPWach1(var19.startedAt, var20);
                           float var24 = 1.0F - var23;
                           float var25 = Math.min(toe64KrWsTaz(var24) * 1.75F, 1.0F);
                           iqVijRC(
                              var17,
                              var0.getColorAttachmentView(),
                              depthCopyTextureView,
                              var15,
                              var16,
                              var3,
                              var19.center,
                              var21,
                              var21,
                              30.0F,
                              var23,
                              0.0F,
                              CGPFCEPZMtuQ(var5, var25),
                              CGPFCEPZMtuQ(var6, var25),
                              CGPFCEPZMtuQ(var7, var25),
                              CGPFCEPZMtuQ(var8, var25)
                           );
                           float var26 = hdscPWach1(var19.startedAt, var20 * 0.5F);
                           float var27 = 1.0F - var26;
                           float var28 = Math.min(toe64KrWsTaz(var27) * 2.0F, 1.0F);
                           iqVijRC(
                              var17,
                              var0.getColorAttachmentView(),
                              depthCopyTextureView,
                              var15,
                              var16,
                              var3,
                              var19.center,
                              var22,
                              var22 / 1.5F,
                              40.0F,
                              var26,
                              1.0F,
                              CGPFCEPZMtuQ(var9, var27),
                              CGPFCEPZMtuQ(var10, var28),
                              CGPFCEPZMtuQ(var11, var28),
                              CGPFCEPZMtuQ(var12, var28)
                           );
                        }
                     } catch (Throwable var29) {
                        disabledAfterError = true;
                        var29.printStackTrace();
                        wwnKwzTI();
                     }
                  }
               }
            }
         }
      }
   }
}
