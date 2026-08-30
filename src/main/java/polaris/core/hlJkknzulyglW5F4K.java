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
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.system.MemoryUtil;

@esYAbDw
@Ml5nP
public final class hlJkknzulyglW5F4K {
   public static long lastNanos = -1L;
   public static GpuBuffer dummyVertexBuffer;
   public static final int UNIFORM_USED_BYTES = 48;
   public static float handMotionX = 0.72F;
   public static GpuTextureView sceneView;
   public static final Identifier VERTEX_SHADER = Identifier.of("cataclysm", "effects/shaderhand/fullscreen");
   public static ByteBuffer dataBuffer;
   public static boolean animate = true;
   private static final RenderPipeline[] PIPELINES = new RenderPipeline[UQRVzWVCNjYDE.count()];
   public static int consecutiveErrors;
   public static float timeSpeed = 1.0F;
   public static boolean enabled;
   public static int lastHeight = -1;
   public static GpuBuffer uniformBuffer;
   public static float handMotionY = 0.22F;
   public static GpuTexture sceneTexture;
   public static float shift = 1.6F;
   public static UQRVzWVCNjYDE mode = UQRVzWVCNjYDE.AQUA;
   public static int lastWidth = -1;
   public static float effectAlpha = 1.0F;
   public static boolean armed;
   public static final int UNIFORM_BYTES = 64;
   public static float patternSpeed = 1.0F;
   public static float animTime;

   public hlJkknzulyglW5F4K() {
   }

   public static void jSo3dgQfcz() {
      if (uniformBuffer != null) {
         uniformBuffer.close();
         uniformBuffer = null;
      }

      if (dummyVertexBuffer != null) {
         dummyVertexBuffer.close();
         dummyVertexBuffer = null;
      }

      if (dataBuffer != null) {
         MemoryUtil.memFree(dataBuffer);
         dataBuffer = null;
      }
   }

   public static float PJFxGU(float var0) {
      return Math.max(0.0F, Math.min(1.0F, var0));
   }

   public static boolean k6k0xKZIw(int var0, int var1) {
      if (uniformBuffer == null || dummyVertexBuffer == null || dataBuffer == null) {
         sMjtymr4M();
      }

      GPoEptYft(var0, var1);
      return uniformBuffer != null && dummyVertexBuffer != null && dataBuffer != null && sceneTexture != null && sceneView != null;
   }

   public static void setEnabled(boolean var0) {
      enabled = var0;
      consecutiveErrors = 0;
      if (!var0) {
         armed = false;
      }
   }

   public static void renderAfterHands() {
      if (armed) {
         armed = false;
         if (shouldRender()) {
            Framebuffer var0 = MinecraftClient.getInstance().getFramebuffer();
            if (GHbpApzXVKi(var0)) {
               try {
                  RenderPipeline var1 = f0RE3tTHGV(mode);
                  if (var1 == null || !k6k0xKZIw(var0.textureWidth, var0.textureHeight)) {
                     return;
                  }

                  HwE0S5XMWfb();
                  TQgcwdKj2x(var0.textureWidth, var0.textureHeight);
                  CommandEncoder var2 = RenderSystem.getDevice().createCommandEncoder();
                  var2.writeToBuffer(uniformBuffer.slice(0L, dataBuffer.remaining()), dataBuffer);
                  var2.copyTextureToTexture(var0.getColorAttachment(), sceneTexture, 0, 0, 0, 0, 0, var0.textureWidth, var0.textureHeight);
                  MEs4nHZkByk(var2, var0, var1);
                  consecutiveErrors = Math.max(0, consecutiveErrors - 1);
               } catch (Throwable var3) {
                  Uxyly2L(var3);
               }
            }
         }
      }
   }

   public static boolean shouldRender() {
      if (enabled && consecutiveErrors <= 20) {
         MinecraftClient var0 = MinecraftClient.getInstance();
         return var0 != null && var0.player != null && var0.world != null;
      } else {
         return false;
      }
   }

   public static void HwE0S5XMWfb() {
      long var0 = System.nanoTime();
      if (lastNanos < 0L) {
         lastNanos = var0;
      } else {
         float var2 = Math.min((float)(var0 - lastNanos) / 1.0E9F, 0.1F);
         lastNanos = var0;
         if (animate) {
            animTime = (animTime + var2 * timeSpeed) % 100000.0F;
         }
      }
   }

   public static boolean isArmed() {
      return armed;
   }

   public static void armForHandRender() {
      armed = shouldRender();
   }

   public static void GPoEptYft(int var0, int var1) {
      if (sceneTexture == null || lastWidth != var0 || lastHeight != var1) {
         khYBZUr9();

         try {
            sceneTexture = RenderSystem.getDevice().createTexture(() -> "cataclysm:shaderhand_scene", 5, TextureFormat.RGBA8, var0, var1, 1, 1);
            sceneView = RenderSystem.getDevice().createTextureView(sceneTexture);
            lastWidth = var0;
            lastHeight = var1;
         } catch (Throwable var3) {
            Uxyly2L(var3);
            khYBZUr9();
         }
      }
   }

   public static RenderPipeline f0RE3tTHGV(UQRVzWVCNjYDE var0) {
      int var1 = var0.ordinal();
      if (PIPELINES[var1] != null) {
         return PIPELINES[var1];
      }

      try {
         PIPELINES[var1] = RenderPipeline.builder(new Snippet[0])
            .withLocation(var0.pipelineId())
            .withVertexShader(VERTEX_SHADER)
            .withFragmentShader(var0.fragmentShader())
            .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
            .withUniform("ShaderHandData", UniformType.UNIFORM_BUFFER)
            .withSampler("ColorTexture")
            .withSampler("DepthTexture")
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .build();
      } catch (Throwable var3) {
         Uxyly2L(var3);
         PIPELINES[var1] = null;
      }

      return PIPELINES[var1];
   }

   public static void TQgcwdKj2x(int var0, int var1) {
      float var2 = mode.isPatterned() ? patternSpeed : 1.0F;
      dataBuffer.clear();
      dataBuffer.putFloat(Math.max(1.0F, var0));
      dataBuffer.putFloat(Math.max(1.0F, var1));
      dataBuffer.putFloat(handMotionX);
      dataBuffer.putFloat(handMotionY);
      dataBuffer.putFloat(var2);
      dataBuffer.putFloat(var2);
      dataBuffer.putFloat(0.0F);
      dataBuffer.putFloat(0.0F);
      dataBuffer.putFloat(animTime);
      dataBuffer.putFloat(shift);
      dataBuffer.putFloat(effectAlpha);
      dataBuffer.putFloat(0.0F);
      dataBuffer.flip();
   }

   public static void MEs4nHZkByk(CommandEncoder var0, Framebuffer var1, RenderPipeline var2) {
      RenderPass var3 = var0.createRenderPass(() -> "cataclysm:shaderhand", var1.getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());

      try {
         var3.setPipeline(var2);
         var3.bindTexture("ColorTexture", sceneView, mxMIgaaD70e0s.linear());
         var3.bindTexture("DepthTexture", var1.getDepthAttachmentView(), mxMIgaaD70e0s.nearest());
         var3.setUniform("ShaderHandData", uniformBuffer.slice());
         var3.setVertexBuffer(0, dummyVertexBuffer);
         var3.draw(0, 6);
      } catch (Throwable var7) {
         if (var3 != null) {
            try {
               var3.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }
         }

         throw var7;
      }

      if (var3 != null) {
         var3.close();
      }
   }

   public static void Uxyly2L(Throwable var0) {
      consecutiveErrors++;
      armed = false;
      if (consecutiveErrors <= 3) {
         var0.printStackTrace();
      }
   }

   public static void sMjtymr4M() {
      jSo3dgQfcz();

      try {
         dataBuffer = MemoryUtil.memAlloc(48);
         uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:shaderhand_uniform", 136, 64L);
         ByteBuffer var0 = MemoryUtil.memAlloc(4);
         var0.putInt(0);
         var0.flip();
         dummyVertexBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:shaderhand_dummy_vb", 40, var0);
         MemoryUtil.memFree(var0);
      } catch (Throwable var1) {
         Uxyly2L(var1);
         jSo3dgQfcz();
      }
   }

   public static void khYBZUr9() {
      if (sceneView != null) {
         sceneView.close();
         sceneView = null;
      }

      if (sceneTexture != null) {
         sceneTexture.close();
         sceneTexture = null;
      }

      lastWidth = -1;
      lastHeight = -1;
   }

   public static boolean GHbpApzXVKi(Framebuffer var0) {
      return var0 != null
         && var0.getColorAttachment() != null
         && var0.getColorAttachmentView() != null
         && var0.getDepthAttachmentView() != null
         && var0.textureWidth > 0
         && var0.textureHeight > 0;
   }

   public static void configure(int var0, boolean var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      mode = UQRVzWVCNjYDE.byIndex(var0);
      animate = var1;
      timeSpeed = Math.max(0.0F, var2);
      effectAlpha = PJFxGU(var3 / 100.0F);
      patternSpeed = Math.max(0.0F, var4);
      shift = Math.max(0.0F, var5);
      handMotionX = var6;
      handMotionY = var7;
   }
}
