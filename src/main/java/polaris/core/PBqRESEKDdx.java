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
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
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
@dtp3NYrM8Z
@Ml5nP
@esYAbDw
public final class PBqRESEKDdx {
   public static ByteBuffer dataBuffer;
   public static final int UNIFORM_BYTES = 96;
   public static float animTime;
   public static GpuBuffer uniformBuffer;
   public static GpuBuffer dummyVertexBuffer;
   public static RenderPipeline pipeline;
   public static final Identifier PIPELINE_ID = Identifier.of("cataclysm", "pipeline/post/shaderchams_composite");
   public static final Identifier VS = Identifier.of("cataclysm", "post/shaderchams/fullscreen");
   public static long lastNanos = -1L;
   public static boolean disabledAfterError;
   public static final Identifier FS = Identifier.of("cataclysm", "post/shaderchams/composite");

   public PBqRESEKDdx() {
   }

   public static void clear() {
      lastNanos = -1L;
      animTime = 0.0F;
   }

   public static boolean isDisabledAfterError() {
      return disabledAfterError;
   }

   public static void c0j3gGPtQr01(int var0, int var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10) {
      dataBuffer.clear();
      zY1s8jl(var1);
      zY1s8jl(var2);
      zY1s8jl(var3);
      dataBuffer.putFloat(var0);
      dataBuffer.putFloat(animTime);
      dataBuffer.putFloat(var4);
      dataBuffer.putFloat(var5);
      dataBuffer.putFloat(var7);
      dataBuffer.putFloat(var6);
      dataBuffer.putFloat(1.0F / Math.max(1, var9));
      dataBuffer.putFloat(1.0F / Math.max(1, var10));
      dataBuffer.putFloat(var8);
      dataBuffer.putFloat(0.0F);
      dataBuffer.putFloat(0.0F);
      dataBuffer.putFloat(0.0F);
      dataBuffer.flip();
   }

   public static void zY1s8jl(int var0) {
      dataBuffer.putFloat((var0 >> 16 & 0xFF) / 255.0F);
      dataBuffer.putFloat((var0 >> 8 & 0xFF) / 255.0F);
      dataBuffer.putFloat((var0 & 0xFF) / 255.0F);
      dataBuffer.putFloat((var0 >> 24 & 0xFF) / 255.0F);
   }

   public static void DxosPkkHd0ZF(float var0) {
      long var1 = System.nanoTime();
      if (lastNanos < 0L) {
         lastNanos = var1;
      } else {
         float var3 = Math.min((float)(var1 - lastNanos) / 1.0E9F, 0.1F);
         lastNanos = var1;
         animTime = (animTime + var3 * Math.max(0.0F, var0)) % 10000.0F;
      }
   }

   public static boolean IAVBUEhE() {
      if (pipeline == null || uniformBuffer == null || dummyVertexBuffer == null || dataBuffer == null) {
         LaqqIpE6();
      }

      return pipeline != null && uniformBuffer != null && dummyVertexBuffer != null && dataBuffer != null;
   }

   public static void LaqqIpE6() {
      try {
         pipeline = RenderPipeline.builder(new Snippet[0])
            .withLocation(PIPELINE_ID)
            .withVertexShader(VS)
            .withFragmentShader(FS)
            .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
            .withUniform("ShaderChamsData", UniformType.UNIFORM_BUFFER)
            .withSampler("MaskSampler")
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .build();
         dataBuffer = MemoryUtil.memAlloc(96);
         uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:shaderchams_uniform", 136, 96L);
         ByteBuffer var0 = MemoryUtil.memAlloc(4);
         var0.putInt(0);
         var0.flip();
         dummyVertexBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:shaderchams_dummy_vb", 40, var0);
         MemoryUtil.memFree(var0);
      } catch (Throwable var1) {
         disabledAfterError = true;
         var1.printStackTrace();
      }
   }

   public static void apply(
      Framebuffer var0, Framebuffer var1, int var2, float var3, int var4, int var5, int var6, float var7, float var8, float var9, float var10, float var11
   ) {
      if (!disabledAfterError && var0 != null && var0.getColorAttachment() != null && var1 != null && var1.getColorAttachment() != null) {
         MinecraftClient var12 = MinecraftClient.getInstance();
         if (var12 != null && var12.player != null && var12.world != null) {
            if (IAVBUEhE()) {
               try {
                  DxosPkkHd0ZF(var3);
                  c0j3gGPtQr01(var2, var4, var5, var6, var7, var8, var9, var10, var11, var1.textureWidth, var1.textureHeight);
                  CommandEncoder var13 = RenderSystem.getDevice().createCommandEncoder();
                  var13.writeToBuffer(uniformBuffer.slice(0L, dataBuffer.remaining()), dataBuffer);
                  RenderPass var14 = var13.createRenderPass(
                     () -> "cataclysm:shaderchams", var0.getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty()
                  );

                  try {
                     var14.setPipeline(pipeline);
                     var14.bindTexture("MaskSampler", var1.getColorAttachmentView(), mxMIgaaD70e0s.linear());
                     var14.setUniform("ShaderChamsData", uniformBuffer.slice());
                     var14.setVertexBuffer(0, dummyVertexBuffer);
                     var14.draw(0, 6);
                  } catch (Throwable var18) {
                     if (var14 != null) {
                        try {
                           var14.close();
                        } catch (Throwable var17) {
                           var18.addSuppressed(var17);
                        }
                     }

                     throw var18;
                  }

                  if (var14 != null) {
                     var14.close();
                  }
               } catch (Throwable var19) {
                  disabledAfterError = true;
                  var19.printStackTrace();
               }
            }
         }
      }
   }
}
