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
import java.util.OptionalInt;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.system.MemoryUtil;

@VaQXV
@Ml5nP
@SRt3sbY
@dtp3NYrM8Z
@nGBvL
public class yMuiXdKFYIGLG {
   public static boolean disabledAfterError;
   public static final ByteBuffer DATA_BUFFER = MemoryUtil.memAlloc(16);
   public static GpuBuffer uniformBuffer;
   public static int lastHeight = -1;
   public static final Identifier FRAGMENT_SHADER = Identifier.of("cataclysm", "post/saturation/saturation");
   public static GpuTextureView tempTextureView;
   public static RenderPipeline pipeline;
   public static GpuBuffer dummyVertexBuffer;
   public static int lastWidth = -1;
   public static final Identifier PIPELINE_ID = Identifier.of("cataclysm", "pipeline/post/saturation");
   public static GpuTexture tempTexture;
   public static final Identifier VERTEX_SHADER = Identifier.of("cataclysm", "post/saturation/saturation");

   public static void yzmjmOUcuY(GpuTextureView var0, GpuTextureView var1, float var2) {
      DATA_BUFFER.clear();
      DATA_BUFFER.putFloat(var2);
      DATA_BUFFER.flip();
      CommandEncoder var3 = RenderSystem.getDevice().createCommandEncoder();
      var3.writeToBuffer(uniformBuffer.slice(), DATA_BUFFER);
      RenderPass var4 = var3.createRenderPass(() -> "cataclysm:saturation_pass", var0, OptionalInt.empty());

      try {
         var4.setPipeline(pipeline);
         var4.setVertexBuffer(0, dummyVertexBuffer);
         var4.bindTexture("Sampler0", var1, mxMIgaaD70e0s.linear());
         var4.setUniform("SaturationData", uniformBuffer.slice());
         var4.draw(0, 6);
      } catch (Throwable var8) {
         if (var4 != null) {
            try {
               var4.close();
            } catch (Throwable var7) {
               var8.addSuppressed(var7);
            }
         }

         throw var8;
      }

      if (var4 != null) {
         var4.close();
      }
   }

   public static void applyWithCopy(float var0) {
      if (!disabledAfterError && f0l2nIV0()) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1.getFramebuffer() != null) {
            if (Float.isFinite(var0)) {
               float var2 = Math.clamp(var0, 0.0F, 2.0F);
               if (!(Math.abs(var2 - 1.0F) <= 5.0E-4F)) {
                  int var3 = var1.getFramebuffer().textureWidth;
                  int var4 = var1.getFramebuffer().textureHeight;
                  if (var3 > 0 && var4 > 0) {
                     vGJdVIV1C(var3, var4);

                     try {
                        CommandEncoder var5 = RenderSystem.getDevice().createCommandEncoder();
                        var5.copyTextureToTexture(var1.getFramebuffer().getColorAttachment(), tempTexture, 0, 0, 0, 0, 0, var3, var4);
                        yzmjmOUcuY(var1.getFramebuffer().getColorAttachmentView(), tempTextureView, var2);
                     } catch (Throwable var6) {
                        disabledAfterError = true;
                     }
                  }
               }
            }
         }
      }
   }

   public static void vGJdVIV1C(int var0, int var1) {
      if (tempTexture == null || var0 != lastWidth || var1 != lastHeight) {
         if (tempTextureView != null) {
            tempTextureView.close();
            tempTextureView = null;
         }

         if (tempTexture != null) {
            tempTexture.close();
            tempTexture = null;
         }

         lastWidth = -1;
         lastHeight = -1;
         tempTexture = RenderSystem.getDevice().createTexture(() -> "cataclysm:saturation_temp", 13, TextureFormat.RGBA8, var0, var1, 1, 1);
         tempTextureView = RenderSystem.getDevice().createTextureView(tempTexture);
         lastWidth = var0;
         lastHeight = var1;
      }
   }

   public static boolean f0l2nIV0() {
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
               .withUniform("SaturationData", UniformType.UNIFORM_BUFFER)
               .withSampler("Sampler0")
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
            dummyVertexBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:saturation_dummy_vertex", 40, var0);
         } finally {
            MemoryUtil.memFree(var0);
         }

         uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:saturation_uniform", 136, 16L);
         return true;
      } catch (Throwable var5) {
         var5.printStackTrace();
         disabledAfterError = true;
         pipeline = null;
         return false;
      }
   }
}
