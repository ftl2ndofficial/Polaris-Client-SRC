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
import java.util.OptionalInt;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.SimpleFramebuffer;
import org.lwjgl.system.MemoryStack;

@nGBvL
@dtp3NYrM8Z
@Ml5nP
public final class pCfJ30VBYaZE2khYWp {
   private static final SimpleFramebuffer[] upTargets = new SimpleFramebuffer[4];
   public static GpuTextureView depthCopyTextureView;
   public static GpuBuffer kawaseUniformBuffer;
   public static float fallbackBlue = 0.78F;
   public static final Identifier KAWASE_VERTEX = Identifier.of("cataclysm", "post/fogblur/kawase");
   public static final int COMPOSITE_UNIFORM_SIZE = 48;
   public static final int KAWASE_UNIFORM_SIZE = 48;
   private static final SimpleFramebuffer[] downTargets = new SimpleFramebuffer[4];
   public static float fallbackRed = 0.55F;
   public static final Identifier KAWASE_UP_PIPELINE_ID = Identifier.of("cataclysm", "pipeline/post/fogblur/kawase_up");
   public static int sceneWidth = -1;
   public static final int MAX_BLUR_ITERATIONS = 4;
   public static int sceneHeight = -1;
   public static GpuTextureView sceneCopyTextureView;
   public static final Identifier KAWASE_DOWN_PIPELINE_ID = Identifier.of("cataclysm", "pipeline/post/fogblur/kawase_down");
   public static boolean disabledAfterError;
   public static GpuBuffer compositeUniformBuffer;
   public static final Identifier COMPOSITE_PIPELINE_ID = Identifier.of("cataclysm", "pipeline/post/fogblur/composite");
   public static RenderPipeline compositePipeline;
   public static int blurWidth = -1;
   public static int allocatedPasses;
   public static GpuTexture depthCopyTexture;
   public static GpuTexture sceneCopyTexture;
   public static final Identifier COMPOSITE_SHADER = Identifier.of("cataclysm", "post/fogblur/composite");
   public static final Identifier KAWASE_DOWN_SHADER = Identifier.of("cataclysm", "ui/kawase/down");
   public static RenderPipeline kawaseDownPipeline;
   public static final Identifier KAWASE_UP_SHADER = Identifier.of("cataclysm", "ui/kawase/up");
   public static float fallbackGreen = 0.65F;
   public static RenderPipeline kawaseUpPipeline;
   public static int blurHeight = -1;

   public pCfJ30VBYaZE2khYWp() {
   }

   public static boolean isDisabledAfterError() {
      return disabledAfterError;
   }

   public static SimpleFramebuffer YdrzrHQ(SimpleFramebuffer var0, String var1, int var2, int var3) {
      if (var0 == null) {
         return new SimpleFramebuffer(var1, var2, var3, false);
      }

      if (var0.textureWidth != var2 || var0.textureHeight != var3) {
         var0.resize(var2, var3);
      }

      return var0;
   }

   public static float ofkq2KHx(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public static boolean qDlbUOe(int var0, int var1, float var2, int var3) {
      GpuDevice var4 = RenderSystem.tryGetDevice();
      if (var4 == null) {
         return false;
      }

      int var5 = Math.max(1, Math.round(var0 * ofkq2KHx(var2, 0.25F, 0.75F)));
      int var6 = Math.max(1, Math.round(var1 * ofkq2KHx(var2, 0.25F, 0.75F)));
      if (sceneCopyTexture != null
         && depthCopyTexture != null
         && sceneWidth == var0
         && sceneHeight == var1
         && blurWidth == var5
         && blurHeight == var6
         && allocatedPasses >= var3) {
         return true;
      }

      zjdqlhib90();
      sceneCopyTexture = var4.createTexture(() -> "cataclysm:fog_blur_scene_copy", 5, TextureFormat.RGBA8, var0, var1, 1, 1);
      sceneCopyTextureView = var4.createTextureView(sceneCopyTexture);
      depthCopyTexture = var4.createTexture(() -> "cataclysm:fog_blur_depth_copy", 5, TextureFormat.DEPTH32, var0, var1, 1, 1);
      depthCopyTextureView = var4.createTextureView(depthCopyTexture);
      int var7 = var5;
      int var8 = var6;

      for (int var9 = 0; var9 < var3; var9++) {
         downTargets[var9] = YdrzrHQ(downTargets[var9], "cataclysm_fog_blur_down_" + var9, var7, var8);
         if (var9 < var3 - 1) {
            upTargets[var9] = YdrzrHQ(upTargets[var9], "cataclysm_fog_blur_up_" + var9, var7, var8);
         }

         var7 = Math.max(var7 / 2, 1);
         var8 = Math.max(var8 / 2, 1);
      }

      sceneWidth = var0;
      sceneHeight = var1;
      blurWidth = var5;
      blurHeight = var6;
      allocatedPasses = var3;
      return true;
   }

   public static void WAbmnC1p() {
      if (compositeUniformBuffer != null) {
         compositeUniformBuffer.close();
         compositeUniformBuffer = null;
      }
   }

   public static void CnaAHvihsydy(
      RenderPipeline var0,
      GpuTextureView var1,
      int var2,
      int var3,
      SimpleFramebuffer var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      GpuSampler var10
   ) {
      if (var1 != null && var4 != null && var4.getColorAttachmentView() != null) {
         CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
         MemoryStack var12 = MemoryStack.stackPush();

         try {
            ByteBuffer var13 = var12.calloc(48);
            var13.putFloat(0, var6);
            var13.putFloat(4, var7);
            var13.putFloat(8, var8);
            var13.putFloat(12, var9);
            var13.putFloat(16, var5 / Math.max(var2, 1));
            var13.putFloat(20, var5 / Math.max(var3, 1));
            var13.putFloat(32, fallbackRed);
            var13.putFloat(36, fallbackGreen);
            var13.putFloat(40, fallbackBlue);
            var13.putFloat(44, 1.0F);
            var13.position(0);
            var11.writeToBuffer(kawaseUniformBuffer.slice(0L, 48L), var13);
            RenderPass var14 = var11.createRenderPass(() -> "cataclysm:fog_blur_kawase", var4.getColorAttachmentView(), OptionalInt.of(ColorUtil.TRANSPARENT));

            try {
               var14.setPipeline(var0);
               var14.bindTexture("Sampler0", var1, var10);
               var14.setUniform("KawaseParams", kawaseUniformBuffer);
               var14.draw(0, 6);
            } catch (Throwable var19) {
               if (var14 != null) {
                  try {
                     var14.close();
                  } catch (Throwable var18) {
                     var19.addSuppressed(var18);
                  }
               }

               throw var19;
            }

            if (var14 != null) {
               var14.close();
            }
         } catch (Throwable var20) {
            if (var12 != null) {
               try {
                  var12.close();
               } catch (Throwable var17) {
                  var20.addSuppressed(var17);
               }
            }

            throw var20;
         }

         if (var12 != null) {
            var12.close();
         }
      }
   }

   public static float tUBMKKFnhA5N() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      return var0 != null && var0.options != null ? Math.max(96.0F, ((Integer)var0.options.getViewDistance().getValue() + 1) * 16.0F) : 192.0F;
   }

   public static void wpvpyj() {
      if (kawaseUniformBuffer != null) {
         kawaseUniformBuffer.close();
         kawaseUniformBuffer = null;
      }
   }

   public static void zjdqlhib90() {
      if (sceneCopyTextureView != null) {
         sceneCopyTextureView.close();
         sceneCopyTextureView = null;
      }

      if (sceneCopyTexture != null) {
         sceneCopyTexture.close();
         sceneCopyTexture = null;
      }

      if (depthCopyTextureView != null) {
         depthCopyTextureView.close();
         depthCopyTextureView = null;
      }

      if (depthCopyTexture != null) {
         depthCopyTexture.close();
         depthCopyTexture = null;
      }

      for (int var0 = 0; var0 < 4; var0++) {
         if (downTargets[var0] != null) {
            downTargets[var0].delete();
            downTargets[var0] = null;
         }

         if (upTargets[var0] != null) {
            upTargets[var0].delete();
            upTargets[var0] = null;
         }
      }

      sceneWidth = -1;
      sceneHeight = -1;
      blurWidth = -1;
      blurHeight = -1;
      allocatedPasses = 0;
   }

   public static void GArhEjhnG(
      GpuTextureView var0, GpuTextureView var1, GpuTextureView var2, GpuTextureView var3, float var4, float var5, float var6, float var7
   ) {
      if (var0 != null && var1 != null && var2 != null && var3 != null && !(var4 <= 0.0F)) {
         CommandEncoder var8 = RenderSystem.getDevice().createCommandEncoder();
         UIgmGw(var8, 0.0F, 0.0F, 0.0F, var4, 0.05F, var5, var6, var7);
         RenderPass var9 = var8.createRenderPass(() -> "cataclysm:fog_blur_composite", var0, OptionalInt.empty());

         try {
            var9.setPipeline(compositePipeline);
            var9.setUniform("FogBlurData", compositeUniformBuffer);
            var9.bindTexture("SceneSampler", var1, mxMIgaaD70e0s.linear());
            var9.bindTexture("BlurSampler", var2, mxMIgaaD70e0s.linear());
            var9.bindTexture("DepthSampler", var3, mxMIgaaD70e0s.nearest());
            var9.draw(0, 6);
         } catch (Throwable var13) {
            if (var9 != null) {
               try {
                  var9.close();
               } catch (Throwable var12) {
                  var13.addSuppressed(var12);
               }
            }

            throw var13;
         }

         if (var9 != null) {
            var9.close();
         }
      }
   }

   public static void setFallbackColor(float var0, float var1, float var2) {
      if (Float.isFinite(var0) && Float.isFinite(var1) && Float.isFinite(var2)) {
         fallbackRed = ofkq2KHx(var0, 0.0F, 1.0F);
         fallbackGreen = ofkq2KHx(var1, 0.0F, 1.0F);
         fallbackBlue = ofkq2KHx(var2, 0.0F, 1.0F);
      }
   }

   public static GpuTextureView StlZzuJD(GpuTextureView var0, int var1, int var2, int var3, float var4) {
      if (var0 == null) {
         return null;
      }

      GpuTextureView var5 = var0;
      int var6 = var1;
      int var7 = var2;
      GpuSampler var8 = mxMIgaaD70e0s.linear();

      for (int var9 = 0; var9 < var3; var9++) {
         SimpleFramebuffer var10 = downTargets[var9];
         CnaAHvihsydy(kawaseDownPipeline, var5, var6, var7, var10, var4, 0.0F, 0.0F, 1.0F, 1.0F, var8);
         var5 = var10.getColorAttachmentView();
         var6 = var10.textureWidth;
         var7 = var10.textureHeight;
      }

      for (int var11 = var3 - 2; var11 >= 0; var11--) {
         SimpleFramebuffer var12 = upTargets[var11];
         CnaAHvihsydy(kawaseUpPipeline, var5, var6, var7, var12, var4, 0.0F, 0.0F, 1.0F, 1.0F, var8);
         var5 = var12.getColorAttachmentView();
         var6 = var12.textureWidth;
         var7 = var12.textureHeight;
      }

      return var5;
   }

   public static void Rrln9ZArpbH() {
      if (!disabledAfterError) {
         try {
            if (kawaseDownPipeline == null) {
               kawaseDownPipeline = RenderPipelines.register(
                  RenderPipeline.builder(new Snippet[0])
                     .withLocation(KAWASE_DOWN_PIPELINE_ID)
                     .withVertexShader(KAWASE_VERTEX)
                     .withFragmentShader(KAWASE_DOWN_SHADER)
                     .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                     .withUniform("KawaseParams", UniformType.UNIFORM_BUFFER)
                     .withSampler("Sampler0")
                     .withBlend(BlendFunction.TRANSLUCENT)
                     .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                     .withDepthWrite(false)
                     .withCull(false)
                     .build()
               );
            }

            if (kawaseUpPipeline == null) {
               kawaseUpPipeline = RenderPipelines.register(
                  RenderPipeline.builder(new Snippet[0])
                     .withLocation(KAWASE_UP_PIPELINE_ID)
                     .withVertexShader(KAWASE_VERTEX)
                     .withFragmentShader(KAWASE_UP_SHADER)
                     .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                     .withUniform("KawaseParams", UniformType.UNIFORM_BUFFER)
                     .withSampler("Sampler0")
                     .withBlend(BlendFunction.TRANSLUCENT)
                     .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                     .withDepthWrite(false)
                     .withCull(false)
                     .build()
               );
            }

            if (compositePipeline == null) {
               compositePipeline = RenderPipelines.register(
                  RenderPipeline.builder(new Snippet[0])
                     .withLocation(COMPOSITE_PIPELINE_ID)
                     .withVertexShader(Identifier.of("cataclysm", "post/fogblur/fogblur"))
                     .withFragmentShader(COMPOSITE_SHADER)
                     .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                     .withUniform("FogBlurData", UniformType.UNIFORM_BUFFER)
                     .withSampler("SceneSampler")
                     .withSampler("BlurSampler")
                     .withSampler("DepthSampler")
                     .withBlend(BlendFunction.TRANSLUCENT)
                     .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                     .withDepthWrite(false)
                     .withCull(false)
                     .build()
               );
            }

            if (compositeUniformBuffer == null || compositeUniformBuffer.isClosed() || compositeUniformBuffer.size() < 48L) {
               WAbmnC1p();
               compositeUniformBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:fog_blur_uniforms", 136, 48L);
            }

            if (kawaseUniformBuffer == null || kawaseUniformBuffer.isClosed() || kawaseUniformBuffer.size() < 48L) {
               wpvpyj();
               kawaseUniformBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:fog_blur_kawase_uniforms", 136, 48L);
            }
         } catch (Throwable var1) {
            disabledAfterError = true;
            var1.printStackTrace();
            kawaseDownPipeline = null;
            kawaseUpPipeline = null;
            compositePipeline = null;
            WAbmnC1p();
            wpvpyj();
         }
      }
   }

   public static void apply(Framebuffer var0, float var1, float var2, float var3, float var4, int var5) {
      if (!disabledAfterError && var0 != null && var0.getColorAttachment() != null && var0.getColorAttachmentView() != null && var0.getDepthAttachment() != null) {
         if (var0.textureWidth > 0 && var0.textureHeight > 0) {
            Rrln9ZArpbH();
            if (kawaseDownPipeline != null
               && kawaseUpPipeline != null
               && compositePipeline != null
               && compositeUniformBuffer != null
               && kawaseUniformBuffer != null) {
               int var6 = WGjev7oyefQS(var1, var5);
               if (qDlbUOe(var0.textureWidth, var0.textureHeight, var4, var6)) {
                  try {
                     CommandEncoder var7 = RenderSystem.getDevice().createCommandEncoder();
                     var7.copyTextureToTexture(var0.getColorAttachment(), sceneCopyTexture, 0, 0, 0, 0, 0, var0.textureWidth, var0.textureHeight);
                     var7.copyTextureToTexture(var0.getDepthAttachment(), depthCopyTexture, 0, 0, 0, 0, 0, var0.textureWidth, var0.textureHeight);
                     float var8 = ofkq2KHx(0.85F + var1 * 0.06F, 0.85F, 2.0F);
                     GpuTextureView var9 = StlZzuJD(sceneCopyTextureView, var0.textureWidth, var0.textureHeight, var6, var8);
                     float var10 = tUBMKKFnhA5N();
                     float var11 = Math.max(1.0F, var10 * 0.96F);
                     float var12 = ofkq2KHx(var2, 1.0F, var11);
                     float var13 = ofkq2KHx(32.0F + var1 * 1.8F, 36.0F, 72.0F);
                     float var14 = ofkq2KHx(var12 / var10, 0.0F, 0.995F);
                     float var15 = ofkq2KHx((var12 + var13) / var10, var14 + 0.002F, 1.0F);
                     float var16 = ofkq2KHx(var3 / 100.0F, 0.0F, 1.0F);
                     GArhEjhnG(var0.getColorAttachmentView(), sceneCopyTextureView, var9, depthCopyTextureView, var16, var10, var14, var15);
                  } catch (Throwable var17) {
                     disabledAfterError = true;
                     var17.printStackTrace();
                     zjdqlhib90();
                     WAbmnC1p();
                     wpvpyj();
                  }
               }
            }
         }
      }
   }

   public static GpuTextureView getGuiSourceTextureView(int var0, int var1) {
      if (disabledAfterError || sceneCopyTextureView == null) {
         return null;
      } else {
         return sceneWidth == var0 && sceneHeight == var1 ? sceneCopyTextureView : null;
      }
   }

   public static void clear() {
      zjdqlhib90();
   }

   public static int WGjev7oyefQS(float var0, int var1) {
      byte var2;
      if (var0 >= 14.0F) {
         var2 = 4;
      } else if (var0 >= 8.0F) {
         var2 = 3;
      } else if (var0 >= 3.0F) {
         var2 = 2;
      } else {
         var2 = 1;
      }

      return Math.clamp(var2, 1, Math.max(1, var1));
   }

   public static void UIgmGw(CommandEncoder var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      MemoryStack var9 = MemoryStack.stackPush();

      try {
         ByteBuffer var10 = var9.calloc(48);
         var10.putFloat(0, var1);
         var10.putFloat(4, var2);
         var10.putFloat(8, var3);
         var10.putFloat(12, var4);
         var10.putFloat(16, var5);
         var10.putFloat(20, var6);
         var10.putFloat(24, var7);
         var10.putFloat(28, var8);
         var10.putFloat(32, 0.0F);
         var10.putFloat(36, 0.0F);
         var10.putFloat(40, 0.0F);
         var10.putFloat(44, 0.0F);
         var10.position(0);
         var0.writeToBuffer(compositeUniformBuffer.slice(0L, 48L), var10);
      } catch (Throwable var13) {
         if (var9 != null) {
            try {
               var9.close();
            } catch (Throwable var12) {
               var13.addSuppressed(var12);
            }
         }

         throw var13;
      }

      if (var9 != null) {
         var9.close();
      }
   }
}
