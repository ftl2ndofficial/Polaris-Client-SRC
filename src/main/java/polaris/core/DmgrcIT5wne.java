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

@nGBvL
@esYAbDw
@SRt3sbY
public final class DmgrcIT5wne {
   public static int lastHeight = -1;
   public static final Identifier FRAGMENT_SHADER = Identifier.of("cataclysm", "post/holoblur/holoblur");
   public static GpuTextureView sceneTextureView;
   public static final Identifier PIPELINE_ID = Identifier.of("cataclysm", "pipeline/post/holoblur");
   public static int lastWidth = -1;
   public static final int UNIFORM_SIZE = 80;
   public static final ByteBuffer DATA_BUFFER = MemoryUtil.memAlloc(80);
   public static boolean disabledAfterError;
   public static GpuBuffer dummyVertexBuffer;
   public static final Identifier VERTEX_SHADER = Identifier.of("cataclysm", "post/holoblur/holoblur");
   public static RenderPipeline pipeline;
   public static GpuTexture sceneTexture;
   public static GpuBuffer uniformBuffer;
   public static final int UNIFORM_FLOATS = 19;

   public DmgrcIT5wne() {
   }

   public static void apply(float var0, float var1, float var2, float var3, float var4, float var5, float[] var6) {
      if (!disabledAfterError && var6 != null && var6.length >= 11 && IFDunzbq()) {
         MinecraftClient var7 = MinecraftClient.getInstance();
         if (var7 != null && var7.getFramebuffer() != null) {
            int var8 = var7.getFramebuffer().textureWidth;
            int var9 = var7.getFramebuffer().textureHeight;
            if (var8 > 0 && var9 > 0) {
               try {
                  Qp5FIBk(var8, var9);
                  RenderSystem.getDevice()
                     .createCommandEncoder()
                     .copyTextureToTexture(var7.getFramebuffer().getColorAttachment(), sceneTexture, 0, 0, 0, 0, 0, var8, var9);
                  DATA_BUFFER.clear();
                  DATA_BUFFER.putFloat(var8);
                  DATA_BUFFER.putFloat(var9);
                  DATA_BUFFER.putFloat(var5);
                  DATA_BUFFER.putFloat(kA6e1RYd(var0));
                  DATA_BUFFER.putFloat(kA6e1RYd(var1));
                  DATA_BUFFER.putFloat(kA6e1RYd(var6[0]));
                  DATA_BUFFER.putFloat(Math.max(0.0F, var6[1]));
                  DATA_BUFFER.putFloat(kA6e1RYd(var6[2]));
                  DATA_BUFFER.putFloat(Math.max(0.0F, var6[3]));
                  DATA_BUFFER.putFloat(Math.max(0.5F, var6[4]));
                  DATA_BUFFER.putFloat(var6[5]);
                  DATA_BUFFER.putFloat(Math.max(0.05F, var6[6]));
                  DATA_BUFFER.putFloat(kA6e1RYd(var6[7]));
                  DATA_BUFFER.putFloat(kA6e1RYd(var6[8]));
                  DATA_BUFFER.putFloat(kA6e1RYd(var6[9]));
                  DATA_BUFFER.putFloat(kA6e1RYd(var6[10]));
                  DATA_BUFFER.putFloat(kA6e1RYd(var2));
                  DATA_BUFFER.putFloat(kA6e1RYd(var3));
                  DATA_BUFFER.putFloat(kA6e1RYd(var4));

                  while (DATA_BUFFER.position() < 80) {
                     DATA_BUFFER.putFloat(0.0F);
                  }

                  DATA_BUFFER.flip();
                  CommandEncoder var10 = RenderSystem.getDevice().createCommandEncoder();
                  var10.writeToBuffer(uniformBuffer.slice(), DATA_BUFFER);
                  GpuTextureView var11 = var7.getFramebuffer().getColorAttachmentView();
                  RenderPass var12 = var10.createRenderPass(() -> "cataclysm:holoblur_pass", var11, OptionalInt.empty());

                  try {
                     var12.setPipeline(pipeline);
                     var12.setVertexBuffer(0, dummyVertexBuffer);
                     var12.bindTexture("Sampler0", sceneTextureView, mxMIgaaD70e0s.linear());
                     var12.setUniform("HoloData", uniformBuffer.slice());
                     var12.draw(0, 6);
                  } catch (Throwable var16) {
                     if (var12 != null) {
                        try {
                           var12.close();
                        } catch (Throwable var15) {
                           var16.addSuppressed(var15);
                        }
                     }

                     throw var16;
                  }

                  if (var12 != null) {
                     var12.close();
                  }
               } catch (Throwable var17) {
                  var17.printStackTrace();
                  disabledAfterError = true;
               }
            }
         }
      }
   }

   public static float kA6e1RYd(float var0) {
      return !Float.isFinite(var0) ? 0.0F : Math.max(0.0F, Math.min(1.0F, var0));
   }

   public static boolean IFDunzbq() {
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
               .withUniform("HoloData", UniformType.UNIFORM_BUFFER)
               .withSampler("Sampler0")
               .withBlend(BlendFunction.TRANSLUCENT)
               .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
               .withDepthWrite(false)
               .withCull(false)
               .build()
         );
         ByteBuffer var0 = MemoryUtil.memAlloc(4);

         try {
            var0.putInt(0);
            var0.flip();
            dummyVertexBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:holoblur_dummy_vertex", 40, var0);
         } finally {
            MemoryUtil.memFree(var0);
         }

         uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:holoblur_uniform", 136, 80L);
         return true;
      } catch (Throwable var5) {
         var5.printStackTrace();
         disabledAfterError = true;
         pipeline = null;
         return false;
      }
   }

   public static boolean isDisabledAfterError() {
      return disabledAfterError;
   }

   public static void Qp5FIBk(int var0, int var1) {
      if (sceneTexture == null || var0 != lastWidth || var1 != lastHeight) {
         if (sceneTextureView != null) {
            sceneTextureView.close();
            sceneTextureView = null;
         }

         if (sceneTexture != null) {
            sceneTexture.close();
            sceneTexture = null;
         }

         lastWidth = -1;
         lastHeight = -1;
         sceneTexture = RenderSystem.getDevice().createTexture(() -> "cataclysm:holoblur_scene", 13, TextureFormat.RGBA8, var0, var1, 1, 1);
         sceneTextureView = RenderSystem.getDevice().createTextureView(sceneTexture);
         lastWidth = var0;
         lastHeight = var1;
      }
   }
}
