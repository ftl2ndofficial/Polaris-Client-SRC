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
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.system.MemoryUtil;

@SRt3sbY
@esYAbDw
@dtp3NYrM8Z
@VaQXV
public final class devxKshsN9Sw8 {
   public static boolean disabledAfterError;
   public static RenderPipeline compositePipeline;
   public static float flameWobble = 0.65F;
   public static final Identifier COMPOSITE_FRAGMENT_SHADER = Identifier.of("cataclysm", "effects/hands_flame/composite");
   public static final Identifier TRAIL_FRAGMENT_SHADER = Identifier.of("cataclysm", "effects/hands_flame/trail");
   public static GpuTexture beforeTexture;
   public static GpuBuffer uniformBuffer;
   public static ByteBuffer dataBuffer;
   public static float flameStrength = 0.85F;
   public static GpuTextureView sceneTextureView;
   public static GpuTextureView beforeTextureView;
   public static GpuTexture trailTextureA;
   public static float flameBrightness = 0.9F;
   public static int lastWidth = -1;
   public static boolean useTrailAAsHistory = true;
   public static GpuTexture trailTextureB;
   public static boolean flameItemsOnly;
   public static boolean flameEnabled;
   public static final Identifier TRAIL_PIPELINE_ID = Identifier.of("cataclysm", "pipeline/effects/hands_flame_trail");
   public static boolean capturedBeforeHands;
   public static final Identifier COMPOSITE_PIPELINE_ID = Identifier.of("cataclysm", "pipeline/effects/hands_flame_composite");
   public static GpuBuffer dummyVertexBuffer;
   public static float flameLength = 0.95F;
   public static GpuTexture sceneTexture;
   public static float flameRiseSpeed;
   public static RenderPipeline trailPipeline;
   public static final Identifier FULLSCREEN_VERTEX_SHADER = Identifier.of("cataclysm", "effects/hands_flame/fullscreen");
   public static int flameColorMode;
   public static final int UNIFORM_BYTES = 64;
   public static GpuTextureView trailTextureViewB;
   public static int lastHeight = -1;
   public static GpuTextureView trailTextureViewA;
   public static int flameColor = ColorUtil.rgba(255, 255, 255, 230);

   public devxKshsN9Sw8() {
   }

   public static void setFlameEnabled(boolean var0) {
      flameEnabled = var0;
      if (!var0) {
         resetTrail();
      }
   }

   public static boolean wHlsdmPqrzl(int var0, int var1) {
      if (trailPipeline == null || compositePipeline == null || uniformBuffer == null || dummyVertexBuffer == null || dataBuffer == null) {
         KVbaFBrN6();
      }

      rPctIwcB(var0, var1);
      return trailPipeline != null
         && compositePipeline != null
         && uniformBuffer != null
         && dummyVertexBuffer != null
         && dataBuffer != null
         && beforeTexture != null
         && sceneTexture != null
         && trailTextureA != null
         && trailTextureB != null
         && beforeTextureView != null
         && sceneTextureView != null
         && trailTextureViewA != null
         && trailTextureViewB != null;
   }

   public static void GiTwtN(CommandEncoder var0, Framebuffer var1) {
      RenderPass var2 = var0.createRenderPass(() -> "cataclysm:hands_flame_composite", var1.getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());

      try {
         var2.setPipeline(compositePipeline);
         var2.setVertexBuffer(0, dummyVertexBuffer);
         var2.bindTexture("SceneSampler", sceneTextureView, mxMIgaaD70e0s.linear());
         var2.bindTexture("BeforeSampler", beforeTextureView, mxMIgaaD70e0s.linear());
         var2.bindTexture("TrailSampler", vlMHkqip(), mxMIgaaD70e0s.linear());
         var2.bindTexture("DepthSampler", var1.getDepthAttachmentView(), mxMIgaaD70e0s.nearest());
         var2.setUniform("HandsFlameData", uniformBuffer.slice());
         var2.draw(0, 6);
      } catch (Throwable var6) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }

      if (var2 != null) {
         var2.close();
      }
   }

   public static boolean hasCapturedHands() {
      return capturedBeforeHands;
   }

   public static void renderCapturedHandsFlame() {
      if (capturedBeforeHands) {
         capturedBeforeHands = false;
         if (shouldRenderFlame()) {
            Framebuffer var0 = MinecraftClient.getInstance().getFramebuffer();
            if (xQfxUYjKEG(var0) && wHlsdmPqrzl(var0.textureWidth, var0.textureHeight)) {
               try {
                  xllJVWbahfEu(var0.textureWidth, var0.textureHeight);
                  CommandEncoder var1 = RenderSystem.getDevice().createCommandEncoder();
                  var1.writeToBuffer(uniformBuffer.slice(0L, dataBuffer.remaining()), dataBuffer);
                  rcsk7aRuqN6Q(var1, var0);
                  shaB6wiOG9bq();
                  var1.copyTextureToTexture(var0.getColorAttachment(), sceneTexture, 0, 0, 0, 0, 0, var0.textureWidth, var0.textureHeight);
                  GiTwtN(var1, var0);
               } catch (Throwable var2) {
                  SkOHkOeYWW(var2);
               }
            }
         }
      }
   }

   public static void rPctIwcB(int var0, int var1) {
      if (beforeTexture == null || var0 != lastWidth || var1 != lastHeight) {
         MSMMiQru();
         int var2 = var0;
         int var3 = var1;
         beforeTexture = liueb4Hj("cataclysm:hands_flame_before", var0, var1, 5);
         sceneTexture = liueb4Hj("cataclysm:hands_flame_scene", var0, var1, 5);
         trailTextureA = liueb4Hj("cataclysm:hands_flame_trail_a", var2, var3, 13);
         trailTextureB = liueb4Hj("cataclysm:hands_flame_trail_b", var2, var3, 13);
         beforeTextureView = RenderSystem.getDevice().createTextureView(beforeTexture);
         sceneTextureView = RenderSystem.getDevice().createTextureView(sceneTexture);
         trailTextureViewA = RenderSystem.getDevice().createTextureView(trailTextureA);
         trailTextureViewB = RenderSystem.getDevice().createTextureView(trailTextureB);
         CommandEncoder var4 = RenderSystem.getDevice().createCommandEncoder();
         var4.clearColorTexture(trailTextureA, 0);
         var4.clearColorTexture(trailTextureB, 0);
         useTrailAAsHistory = true;
         lastWidth = var0;
         lastHeight = var1;
      }
   }

   public static void shutdown() {
      MSMMiQru();
      if (uniformBuffer != null) {
         uniformBuffer.close();
      }

      if (dummyVertexBuffer != null) {
         dummyVertexBuffer.close();
      }

      if (dataBuffer != null) {
         MemoryUtil.memFree(dataBuffer);
      }

      uniformBuffer = null;
      dummyVertexBuffer = null;
      dataBuffer = null;
      trailPipeline = null;
      compositePipeline = null;
      capturedBeforeHands = false;
   }

   public static void rcsk7aRuqN6Q(CommandEncoder var0, Framebuffer var1) {
      RenderPass var2 = var0.createRenderPass(() -> "cataclysm:hands_flame_trail", u2gjolxC(), OptionalInt.empty(), null, OptionalDouble.empty());

      try {
         var2.setPipeline(trailPipeline);
         var2.setVertexBuffer(0, dummyVertexBuffer);
         var2.bindTexture("BeforeSampler", beforeTextureView, mxMIgaaD70e0s.linear());
         var2.bindTexture("AfterSampler", var1.getColorAttachmentView(), mxMIgaaD70e0s.linear());
         var2.bindTexture("PrevTrailSampler", vlMHkqip(), mxMIgaaD70e0s.linear());
         var2.bindTexture("DepthSampler", var1.getDepthAttachmentView(), mxMIgaaD70e0s.nearest());
         var2.setUniform("HandsFlameData", uniformBuffer.slice());
         var2.draw(0, 6);
      } catch (Throwable var6) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }

      if (var2 != null) {
         var2.close();
      }
   }

   public static void configure(float var0, float var1, float var2, float var3, float var4, int var5, int var6, boolean var7) {
      flameStrength = zewxpuwrAD(var0, 0.0F, 2.0F);
      flameRiseSpeed = zewxpuwrAD(var1, 0.0F, 2.0F);
      flameWobble = zewxpuwrAD(var2, 0.0F, 2.0F);
      flameLength = zewxpuwrAD(var3, 0.1F, 2.5F);
      flameBrightness = zewxpuwrAD(var4, 0.0F, 2.0F);
      flameColorMode = Math.max(0, Math.min(2, var5));
      flameColor = var6;
      flameItemsOnly = var7;
   }

   public static boolean xQfxUYjKEG(Framebuffer var0) {
      return var0 != null
         && var0.getColorAttachment() != null
         && var0.getColorAttachmentView() != null
         && var0.getDepthAttachmentView() != null
         && var0.textureWidth > 0
         && var0.textureHeight > 0;
   }

   public static void xllJVWbahfEu(int var0, int var1) {
      int var2 = flameColor;
      float var3 = ColorUtil.getAlpha(var2) / 255.0F;
      dataBuffer.clear();
      dataBuffer.putFloat(ColorUtil.getRed(var2) / 255.0F);
      dataBuffer.putFloat(ColorUtil.getGreen(var2) / 255.0F);
      dataBuffer.putFloat(ColorUtil.getBlue(var2) / 255.0F);
      dataBuffer.putFloat(var3);
      dataBuffer.putFloat(flameStrength);
      dataBuffer.putFloat(flameRiseSpeed);
      dataBuffer.putFloat(flameWobble);
      dataBuffer.putFloat(flameLength);
      dataBuffer.putFloat(flameBrightness);
      dataBuffer.putFloat(ypCsG5QGS5m());
      dataBuffer.putFloat(flameColorMode + (flameItemsOnly ? 10.0F : 0.0F));
      dataBuffer.putFloat(var3);
      dataBuffer.putFloat(var0);
      dataBuffer.putFloat(var1);
      dataBuffer.putFloat(1.0F / Math.max(var0, 1));
      dataBuffer.putFloat(1.0F / Math.max(var1, 1));
      dataBuffer.flip();
   }

   public static void captureBeforeHandRender() {
      capturedBeforeHands = false;
      if (shouldRenderFlame()) {
         Framebuffer var0 = MinecraftClient.getInstance().getFramebuffer();
         if (xQfxUYjKEG(var0)) {
            if (wHlsdmPqrzl(var0.textureWidth, var0.textureHeight)) {
               try {
                  RenderSystem.getDevice()
                     .createCommandEncoder()
                     .copyTextureToTexture(var0.getColorAttachment(), beforeTexture, 0, 0, 0, 0, 0, var0.textureWidth, var0.textureHeight);
                  capturedBeforeHands = true;
               } catch (Throwable var2) {
                  SkOHkOeYWW(var2);
               }
            }
         }
      }
   }

   public static void KVbaFBrN6() {
      try {
         trailPipeline = RenderPipeline.builder(new Snippet[0])
            .withLocation(TRAIL_PIPELINE_ID)
            .withVertexShader(FULLSCREEN_VERTEX_SHADER)
            .withFragmentShader(TRAIL_FRAGMENT_SHADER)
            .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
            .withUniform("HandsFlameData", UniformType.UNIFORM_BUFFER)
            .withSampler("BeforeSampler")
            .withSampler("AfterSampler")
            .withSampler("PrevTrailSampler")
            .withSampler("DepthSampler")
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .build();
         compositePipeline = RenderPipeline.builder(new Snippet[0])
            .withLocation(COMPOSITE_PIPELINE_ID)
            .withVertexShader(FULLSCREEN_VERTEX_SHADER)
            .withFragmentShader(COMPOSITE_FRAGMENT_SHADER)
            .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
            .withUniform("HandsFlameData", UniformType.UNIFORM_BUFFER)
            .withSampler("SceneSampler")
            .withSampler("BeforeSampler")
            .withSampler("TrailSampler")
            .withSampler("DepthSampler")
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .build();
         dataBuffer = MemoryUtil.memAlloc(64);
         uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:hands_flame_uniform", 136, 64L);
         ByteBuffer var0 = MemoryUtil.memAlloc(4);
         var0.putInt(0);
         var0.flip();
         dummyVertexBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:hands_flame_dummy_vertex", 40, var0);
         MemoryUtil.memFree(var0);
      } catch (Throwable var1) {
         SkOHkOeYWW(var1);
      }
   }

   public static float zewxpuwrAD(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public static GpuTextureView vlMHkqip() {
      return useTrailAAsHistory ? trailTextureViewA : trailTextureViewB;
   }

   public static void resetTrail() {
      capturedBeforeHands = false;
      if (trailTextureA != null && trailTextureB != null) {
         try {
            CommandEncoder var0 = RenderSystem.getDevice().createCommandEncoder();
            var0.clearColorTexture(trailTextureA, 0);
            var0.clearColorTexture(trailTextureB, 0);
         } catch (Throwable var1) {
            SkOHkOeYWW(var1);
         }
      }
   }

   public static GpuTextureView u2gjolxC() {
      return useTrailAAsHistory ? trailTextureViewB : trailTextureViewA;
   }

   public static boolean shouldRenderFlame() {
      if (flameEnabled && !disabledAfterError) {
         MinecraftClient var0 = MinecraftClient.getInstance();
         return var0 != null && var0.player != null && var0.world != null
            ? !flameItemsOnly || !var0.player.getMainHandStack().isEmpty() || !var0.player.getOffHandStack().isEmpty()
            : false;
      } else {
         return false;
      }
   }

   public static void SkOHkOeYWW(Throwable var0) {
      disabledAfterError = true;
      var0.printStackTrace();
      shutdown();
   }

   public static GpuTexture liueb4Hj(String var0, int var1, int var2, int var3) {
      return RenderSystem.getDevice().createTexture(() -> var0, var3, TextureFormat.RGBA8, var1, var2, 1, 1);
   }

   public static void MSMMiQru() {
      if (beforeTextureView != null) {
         beforeTextureView.close();
      }

      if (sceneTextureView != null) {
         sceneTextureView.close();
      }

      if (trailTextureViewA != null) {
         trailTextureViewA.close();
      }

      if (trailTextureViewB != null) {
         trailTextureViewB.close();
      }

      if (beforeTexture != null) {
         beforeTexture.close();
      }

      if (sceneTexture != null) {
         sceneTexture.close();
      }

      if (trailTextureA != null) {
         trailTextureA.close();
      }

      if (trailTextureB != null) {
         trailTextureB.close();
      }

      beforeTextureView = null;
      sceneTextureView = null;
      trailTextureViewA = null;
      trailTextureViewB = null;
      beforeTexture = null;
      sceneTexture = null;
      trailTextureA = null;
      trailTextureB = null;
      lastWidth = -1;
      lastHeight = -1;
   }

   public static float ypCsG5QGS5m() {
      return (float)(System.nanoTime() % 180000000000L) / 1.0E9F;
   }

   public static void shaB6wiOG9bq() {
      useTrailAAsHistory = !useTrailAAsHistory;
   }
}
