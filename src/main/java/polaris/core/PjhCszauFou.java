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
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import org.lwjgl.system.MemoryUtil;

@nGBvL
@dtp3NYrM8Z
public final class PjhCszauFou {
   public static int lastW = -1;
   public static GpuTextureView sceneView;
   public static RenderPipeline pipeline;
   public static long lastNanos = -1L;
   public static GpuBuffer dummyVertexBuffer;
   public static boolean disabledAfterError;
   public static final int UNIFORM_BYTES = 112;
   public static ByteBuffer dataBuffer;
   public static GpuBuffer uniformBuffer;
   public static int lastH = -1;
   public static float animTime;
   public static final Identifier FS = Identifier.of("cataclysm", "post/shaderfog/composite");
   public static final Identifier VS = Identifier.of("cataclysm", "post/shaderfog/fullscreen");
   public static float realTime;
   public static GpuTexture sceneCopy;
   public static final Identifier PIPELINE_ID = Identifier.of("cataclysm", "pipeline/post/shaderfog_composite");

   public PjhCszauFou() {
   }

   public static void c5O6SOHr() {
      try {
         pipeline = RenderPipeline.builder(new Snippet[0])
            .withLocation(PIPELINE_ID)
            .withVertexShader(VS)
            .withFragmentShader(FS)
            .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
            .withUniform("ShaderFogData", UniformType.UNIFORM_BUFFER)
            .withSampler("InSampler")
            .withSampler("DepthSampler")
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .build();
         dataBuffer = MemoryUtil.memAlloc(112);
         uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:shaderfog_uniform", 136, 112L);
         ByteBuffer var0 = MemoryUtil.memAlloc(4);
         var0.putInt(0);
         var0.flip();
         dummyVertexBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:shaderfog_dummy_vb", 40, var0);
         MemoryUtil.memFree(var0);
      } catch (Throwable var1) {
         disabledAfterError = true;
         var1.printStackTrace();
      }
   }

   public static void BJkDyBQSLc(int var0) {
      dataBuffer.putFloat((var0 >> 16 & 0xFF) / 255.0F);
      dataBuffer.putFloat((var0 >> 8 & 0xFF) / 255.0F);
      dataBuffer.putFloat((var0 & 0xFF) / 255.0F);
      dataBuffer.putFloat((var0 >> 24 & 0xFF) / 255.0F);
   }

   public static void clear() {
      lastNanos = -1L;
      animTime = 0.0F;
      realTime = 0.0F;
   }

   public static void bpRV8J98(
      int var0, float var1, float var2, float var3, float var4, float var5, Vec3d var6, int var7, int var8, int var9, float var10, float var11, float var12
   ) {
      dataBuffer.clear();
      BJkDyBQSLc(var7);
      BJkDyBQSLc(var8);
      BJkDyBQSLc(var9);
      dataBuffer.putFloat((float)var6.x);
      dataBuffer.putFloat((float)var6.y);
      dataBuffer.putFloat((float)var6.z);
      dataBuffer.putFloat(0.0F);
      dataBuffer.putFloat(var1);
      dataBuffer.putFloat(animTime);
      dataBuffer.putFloat(var2);
      dataBuffer.putFloat(var3);
      dataBuffer.putFloat(var4);
      dataBuffer.putFloat(var5);
      dataBuffer.putFloat(var0);
      dataBuffer.putFloat(0.0F);
      dataBuffer.putFloat(Math.max(0.0F, var12));
      dataBuffer.putFloat(Math.max(0.5F, var11));
      dataBuffer.putFloat(Math.max(0.0F, var10));
      dataBuffer.putFloat(realTime);
      dataBuffer.flip();
   }

   public static boolean OxByuvuaULB5(int var0, int var1) {
      if (pipeline == null || uniformBuffer == null || dummyVertexBuffer == null || dataBuffer == null) {
         c5O6SOHr();
      }

      SJPhVdKE(var0, var1);
      return pipeline != null && uniformBuffer != null && dummyVertexBuffer != null && dataBuffer != null && sceneCopy != null && sceneView != null;
   }

   public static void SJPhVdKE(int var0, int var1) {
      if (sceneCopy == null || lastW != var0 || lastH != var1) {
         if (sceneView != null) {
            sceneView.close();
         }

         if (sceneCopy != null) {
            sceneCopy.close();
         }

         sceneView = null;
         sceneCopy = null;

         try {
            byte var2 = 5;
            sceneCopy = RenderSystem.getDevice().createTexture(() -> "cataclysm:shaderfog_scene", var2, TextureFormat.RGBA8, var0, var1, 1, 1);
            sceneView = RenderSystem.getDevice().createTextureView(sceneCopy);
            lastW = var0;
            lastH = var1;
         } catch (Throwable var3) {
            disabledAfterError = true;
            var3.printStackTrace();
         }
      }
   }

   public static void apply(Framebuffer var0, int var1, float var2, float var3, int var4, int var5, int var6, float var7, float var8, float var9) {
      if (!disabledAfterError && var0 != null && var0.getColorAttachment() != null) {
         MinecraftClient var10 = MinecraftClient.getInstance();
         if (var10 != null && var10.player != null && var10.world != null && var10.gameRenderer != null) {
            if (OxByuvuaULB5(var0.textureWidth, var0.textureHeight)) {
               try {
                  Glxk2PzKg(var3);
                  Camera var11 = var10.gameRenderer.getCamera();
                  float var12 = ((Integer)var10.options.getFov().getValue()).floatValue();
                  float var13 = (float)Math.tan(Math.toRadians(var12) * 0.5);
                  float var14 = var0.textureWidth / Math.max(1.0F, var0.textureHeight);
                  float var15 = (float)Math.toRadians(var11.getPitch());
                  float var16 = (float)(Math.PI - Math.toRadians(var11.getYaw()));
                  Vec3d var17 = var11.getCameraPos();
                  bpRV8J98(var1, var2, var15, var16, var13, var14, var17, var4, var5, var6, var7, var8, var9);
                  CommandEncoder var18 = RenderSystem.getDevice().createCommandEncoder();
                  var18.writeToBuffer(uniformBuffer.slice(0L, dataBuffer.remaining()), dataBuffer);
                  var18.copyTextureToTexture(var0.getColorAttachment(), sceneCopy, 0, 0, 0, 0, 0, var0.textureWidth, var0.textureHeight);
                  RenderPass var19 = var18.createRenderPass(() -> "cataclysm:shaderfog", var0.getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());

                  try {
                     var19.setPipeline(pipeline);
                     var19.bindTexture("InSampler", sceneView, mxMIgaaD70e0s.linear());
                     var19.bindTexture("DepthSampler", var0.getDepthAttachmentView(), mxMIgaaD70e0s.nearest());
                     var19.setUniform("ShaderFogData", uniformBuffer.slice());
                     var19.setVertexBuffer(0, dummyVertexBuffer);
                     var19.draw(0, 6);
                  } catch (Throwable var23) {
                     if (var19 != null) {
                        try {
                           var19.close();
                        } catch (Throwable var22) {
                           var23.addSuppressed(var22);
                        }
                     }

                     throw var23;
                  }

                  if (var19 != null) {
                     var19.close();
                  }
               } catch (Throwable var24) {
                  disabledAfterError = true;
                  var24.printStackTrace();
               }
            }
         }
      }
   }

   public static boolean isDisabledAfterError() {
      return disabledAfterError;
   }

   public static void Glxk2PzKg(float var0) {
      long var1 = System.nanoTime();
      if (lastNanos < 0L) {
         lastNanos = var1;
      } else {
         float var3 = Math.min((float)(var1 - lastNanos) / 1.0E9F, 0.1F);
         lastNanos = var1;
         animTime = (animTime + var3 * Math.max(0.0F, var0)) % 10000.0F;
         realTime = (realTime + var3) % 10000.0F;
      }
   }
}
