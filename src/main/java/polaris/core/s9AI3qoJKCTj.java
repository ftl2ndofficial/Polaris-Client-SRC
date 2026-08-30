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
import com.mojang.logging.LogUtils;
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;

@Ml5nP
@nGBvL
@SRt3sbY
public final class s9AI3qoJKCTj {
   public static GpuTextureView historyTextureView;
   public static GpuTexture sceneTexture;
   public static final Identifier PIPELINE_ID = Identifier.of("cataclysm", "pipeline/post/motionblur");
   public static int lastWidth = -1;
   public static RenderPipeline pipeline;
   public static GpuTexture historyTexture;
   public static final Identifier VERTEX_SHADER = Identifier.of("cataclysm", "post/motionblur/motionblur");
   public static final int FAILURE_LIMIT = 3;
   public static GpuBuffer dummyVertexBuffer;
   public static boolean disabledAfterError;
   public static final Identifier FRAGMENT_SHADER = Identifier.of("cataclysm", "post/motionblur/motionblur");
   public static int consecutiveFailures;
   public static GpuBuffer uniformBuffer;
   public static final Logger LOGGER = LogUtils.getLogger();
   public static final ByteBuffer DATA_BUFFER = MemoryUtil.memAlloc(16);
   public static int lastHeight = -1;
   public static final int UNIFORM_SIZE = 16;
   public static boolean historyValid;
   public static GpuTextureView sceneTextureView;

   public s9AI3qoJKCTj() {
   }

   public static void reset() {
      historyValid = false;
   }

   public static boolean isDisabledAfterError() {
      return disabledAfterError;
   }

   public static void VOkTfjo(int var0, int var1) {
      if (sceneTexture == null || historyTexture == null || var0 != lastWidth || var1 != lastHeight) {
         h67ZlcA();
         lastWidth = -1;
         lastHeight = -1;
         historyValid = false;
         sceneTexture = RenderSystem.getDevice().createTexture(() -> "cataclysm:motionblur_scene", 13, TextureFormat.RGBA8, var0, var1, 1, 1);
         sceneTextureView = RenderSystem.getDevice().createTextureView(sceneTexture);
         historyTexture = RenderSystem.getDevice().createTexture(() -> "cataclysm:motionblur_history", 13, TextureFormat.RGBA8, var0, var1, 1, 1);
         historyTextureView = RenderSystem.getDevice().createTextureView(historyTexture);
         lastWidth = var0;
         lastHeight = var1;
      }
   }

   public static boolean InVQFEfg() {
      if (pipeline != null) {
         return true;
      }

      try {
         pipeline = RenderPipelines.register(
            RenderPipeline.builder(new Snippet[0])
               .withLocation(PIPELINE_ID)
               .withVertexShader(VERTEX_SHADER)
               .withFragmentShader(FRAGMENT_SHADER)
               .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
               .withUniform("MotionBlurData", UniformType.UNIFORM_BUFFER)
               .withSampler("Sampler0")
               .withSampler("Sampler1")
               .withoutBlend()
               .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
               .withDepthWrite(false)
               .withCull(false)
               .build()
         );
         ByteBuffer var0 = MemoryUtil.memAlloc(4);

         try {
            var0.putInt(0);
            var0.flip();
            dummyVertexBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:motionblur_dummy_vertex", 40, var0);
         } finally {
            MemoryUtil.memFree(var0);
         }

         uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:motionblur_uniform", 136, 16L);
         return true;
      } catch (Throwable var5) {
         LOGGER.error("[Polaris] MotionBlur pipeline could not be built", var5);
         disabledAfterError = true;
         pipeline = null;
         return false;
      }
   }

   public static void apply(float var0, float var1) {
      if (!disabledAfterError && InVQFEfg()) {
         if (Float.isFinite(var0) && !(var0 <= 0.001F)) {
            MinecraftClient var2 = MinecraftClient.getInstance();
            if (var2 != null && var2.getFramebuffer() != null) {
               int var3 = var2.getFramebuffer().textureWidth;
               int var4 = var2.getFramebuffer().textureHeight;
               if (var3 > 0 && var4 > 0) {
                  try {
                     VOkTfjo(var3, var4);
                     GpuTexture var5 = var2.getFramebuffer().getColorAttachment();
                     if (!historyValid) {
                        RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(var5, historyTexture, 0, 0, 0, 0, 0, var3, var4);
                        historyValid = true;
                        return;
                     }

                     RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(var5, sceneTexture, 0, 0, 0, 0, 0, var3, var4);
                     DATA_BUFFER.clear();
                     DATA_BUFFER.putFloat(Math.clamp(var0, 0.0F, 0.95F));
                     DATA_BUFFER.putFloat(Math.max(0.001F, var1));
                     DATA_BUFFER.putFloat(0.0F);
                     DATA_BUFFER.putFloat(0.0F);
                     DATA_BUFFER.flip();
                     CommandEncoder var6 = RenderSystem.getDevice().createCommandEncoder();
                     var6.writeToBuffer(uniformBuffer.slice(), DATA_BUFFER);
                     GpuTextureView var7 = var2.getFramebuffer().getColorAttachmentView();
                     RenderPass var8 = var6.createRenderPass(() -> "cataclysm:motionblur_pass", var7, OptionalInt.empty());

                     try {
                        var8.setPipeline(pipeline);
                        var8.setVertexBuffer(0, dummyVertexBuffer);
                        var8.bindTexture("Sampler0", sceneTextureView, mxMIgaaD70e0s.linear());
                        var8.bindTexture("Sampler1", historyTextureView, mxMIgaaD70e0s.linear());
                        var8.setUniform("MotionBlurData", uniformBuffer.slice());
                        var8.draw(0, 6);
                     } catch (Throwable var12) {
                        if (var8 != null) {
                           try {
                              var8.close();
                           } catch (Throwable var11) {
                              var12.addSuppressed(var11);
                           }
                        }

                        throw var12;
                     }

                     if (var8 != null) {
                        var8.close();
                     }

                     RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(var5, historyTexture, 0, 0, 0, 0, 0, var3, var4);
                     consecutiveFailures = 0;
                  } catch (Throwable var13) {
                     historyValid = false;
                     consecutiveFailures++;
                     LOGGER.error("[Polaris] MotionBlur pass failed ({}/{})", new Object[]{consecutiveFailures, 3, var13});
                     if (consecutiveFailures >= 3) {
                        disabledAfterError = true;
                        LOGGER.error("[Polaris] MotionBlur disabled after {} consecutive failures", 3);
                     }
                  }
               }
            }
         } else {
            historyValid = false;
         }
      }
   }

   public static void clearError() {
      disabledAfterError = false;
      consecutiveFailures = 0;
      historyValid = false;
   }

   public static void h67ZlcA() {
      if (sceneTextureView != null) {
         sceneTextureView.close();
         sceneTextureView = null;
      }

      if (sceneTexture != null) {
         sceneTexture.close();
         sceneTexture = null;
      }

      if (historyTextureView != null) {
         historyTextureView.close();
         historyTextureView = null;
      }

      if (historyTexture != null) {
         historyTexture.close();
         historyTexture = null;
      }
   }
}
