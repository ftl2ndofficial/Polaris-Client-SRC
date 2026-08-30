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
import com.mojang.blaze3d.systems.RenderSystem.ShapeIndexBuffer;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.util.Window;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.render.BuiltBuffer;
import org.joml.Matrix3x2f;
import org.lwjgl.system.MemoryStack;
import polaris.mixin.accessor.GuiGraphicsExtractorAccessor;

@Ml5nP
@esYAbDw
@SRt3sbY
@VaQXV
@nGBvL
public final class hWZ4KGkjnAsD implements AutoCloseable {
   public int regionWidth;
   public boolean paramsDirty;
   public final SimpleFramebuffer[] downTargets;
   public int regionY;
   public static final float MIN_BLUR_RENDER_SCALE = 0.4F;
   public SimpleFramebuffer blurTarget;
   public GpuBuffer kawaseParamsBuffer;
   public static final float MEDIUM_BLUR_RENDER_SCALE = 0.44F;
   public static float skyFallbackBlue = 0.78F;
   public final List<RSMAXIKPtIffGilGGI> pendingBlurs = new ArrayList<>(32);
   public static final RenderPipeline KAWASE_UP_PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(BdQEBQkzl("pipeline/kawase_up"))
      .withVertexShader(BdQEBQkzl("ui/kawase/down"))
      .withFragmentShader(BdQEBQkzl("ui/kawase/up"))
      .withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withSampler("Sampler0")
      .withUniform("KawaseParams", UniformType.UNIFORM_BUFFER)
      .build();
   public GpuBuffer fullscreenQuadBuffer;
   public static final int REGION_UNIFORM_BYTES = 16;
   public int regionHeight;
   public boolean regionDirty;
   public static volatile hWZ4KGkjnAsD instance;
   public static final int KAWASE_UNIFORM_BYTES = 48;
   public static float skyFallbackRed = 0.55F;
   public static final int UNIFORM_BYTES = 32768;
   public DrawContext activeGraphics;
   public GpuBuffer regionBuffer;
   public final SimpleFramebuffer[] upTargets;
   public static final int PARAMS_PER_RECT = 2;
   public static float skyFallbackGreen = 0.65F;
   public static final RenderPipeline BATCHED_BLUR_PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(BdQEBQkzl("pipeline/batched_blur"))
      .withVertexShader(BdQEBQkzl("ui/batched_blur/batched_blur"))
      .withFragmentShader(BdQEBQkzl("ui/batched_blur/batched_blur"))
      .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withSampler("Sampler0")
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .withUniform("BlurParamsArray", UniformType.UNIFORM_BUFFER)
      .withUniform("BlurRegion", UniformType.UNIFORM_BUFFER)
      .build();
   public TextureSetup blurTextureSetup;
   public float maxBlurRadius;
   public boolean captureRequested;
   public int regionX;
   public final List<GKtZViVewNPta6> preparedBlurs = new ArrayList<>(32);
   public static final int MAX_BLUR_RECTS = 1024;
   public static final RenderPipeline KAWASE_DOWN_PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(BdQEBQkzl("pipeline/kawase_down"))
      .withVertexShader(BdQEBQkzl("ui/kawase/down"))
      .withFragmentShader(BdQEBQkzl("ui/kawase/down"))
      .withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withSampler("Sampler0")
      .withUniform("KawaseParams", UniformType.UNIFORM_BUFFER)
      .build();
   public static final float MAX_BLUR_RENDER_SCALE = 0.5F;
   public GpuBuffer paramsBuffer;
   public static final int MAX_BLUR_ITERATIONS = 4;
   public int preparedIterations;
   public static final int FLOATS_PER_PARAM = 4;

   public hWZ4KGkjnAsD() {
      this.downTargets = new SimpleFramebuffer[4];
      this.upTargets = new SimpleFramebuffer[4];
      this.blurTextureSetup = TextureSetup.empty();
      this.paramsDirty = true;
      this.regionDirty = true;
   }

   public void flush() {
      this.activeGraphics = null;
   }

   public float fUEiUOSwTJM(float var1, int var2, int var3) {
      int var4 = Math.max(var2, 1) * Math.max(var3, 1);
      if (var1 >= 30.0F || var4 >= 220000) {
         return 0.4F;
      } else {
         return !(var1 >= 18.0F) && var4 < 120000 ? 0.5F : 0.44F;
      }
   }

   public void prepareBuffers() {
      if (!this.preparedBlurs.isEmpty() && this.paramsDirty) {
         GpuBuffer var1 = this.quUVodwWQXs();
         if (var1 != null) {
            try {
               MemoryStack var2 = MemoryStack.stackPush();

               try {
                  ByteBuffer var3 = this.soecEj(var2, this.preparedBlurs);
                  RenderSystem.getDevice().createCommandEncoder().writeToBuffer(var1.slice(0L, var3.remaining()), var3);
                  this.paramsDirty = false;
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
            } catch (RuntimeException var7) {
               this.paramsDirty = true;
            }
         }
      }
   }

   public boolean tjtc5K(MinecraftClient var1, Framebuffer var2) {
      Window var3 = var1.getWindow();
      int var4 = Math.max(var3.getScaledWidth(), 1);
      int var5 = Math.max(var3.getScaledHeight(), 1);
      float var6 = (float)var2.textureWidth / var4;
      float var7 = (float)var2.textureHeight / var5;
      float var8 = var4;
      float var9 = var5;
      float var10 = 0.0F;
      float var11 = 0.0F;
      this.maxBlurRadius = 0.0F;
      boolean var12 = false;

      for (RSMAXIKPtIffGilGGI var14 : this.pendingBlurs) {
         GKtZViVewNPta6 var15 = var14.blur();
         float var16 = kGFfU7tSDUVk.toGui(Math.max(16.0F, var15.blurRadius() * 2.0F));
         ScreenRect var17 = new ScreenRect(Math.round(var15.x), Math.round(var15.y), Math.round(var15.width()), Math.round(var15.height()))
            .transformEachVertex(var14.pose());
         if (var14.scissorArea() != null) {
            var17 = var14.scissorArea().intersection(var17);
            if (var17 == null) {
               continue;
            }
         }

         var8 = Math.min(var8, var17.getLeft() - var16);
         var9 = Math.min(var9, var17.getTop() - var16);
         var10 = Math.max(var10, var17.getRight() + var16);
         var11 = Math.max(var11, var17.getBottom() + var16);
         this.maxBlurRadius = Math.max(this.maxBlurRadius, var15.blurRadius());
         var12 = true;
      }

      if (!var12) {
         return false;
      }

      var8 = fQEksjWIaaF(var8, 0.0F, var4);
      var9 = fQEksjWIaaF(var9, 0.0F, var5);
      var10 = fQEksjWIaaF(var10, var8 + 1.0F, var4);
      var11 = fQEksjWIaaF(var11, var9 + 1.0F, var5);
      int var22 = cwQmvi((int)Math.floor(var8 * var6), 0, var2.textureWidth - 1);
      int var23 = cwQmvi((int)Math.ceil(var10 * var6), var22 + 1, var2.textureWidth);
      int var24 = cwQmvi((int)Math.floor((var5 - var11) * var7), 0, var2.textureHeight - 1);
      int var25 = cwQmvi((int)Math.ceil((var5 - var9) * var7), var24 + 1, var2.textureHeight);
      this.regionX = var22;
      this.regionY = var24;
      this.regionWidth = Math.max(var23 - var22, 1);
      this.regionHeight = Math.max(var25 - var24, 1);
      return this.regionWidth > 0 && this.regionHeight > 0;
   }

   public void tJFFCRUUgP() {
      GpuBuffer var1 = this.Z96nOv2a4u5d();
      if (var1 != null) {
         try {
            MemoryStack var2 = MemoryStack.stackPush();

            try {
               ByteBuffer var3 = this.b0ikaSAzP(var2);
               RenderSystem.getDevice().createCommandEncoder().writeToBuffer(var1.slice(0L, 16L), var3);
               this.regionDirty = false;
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
         } catch (RuntimeException var7) {
         }
      }
   }

   public SimpleFramebuffer vtQGZQio(SimpleFramebuffer var1, String var2, int var3, int var4) {
      if (var1 == null) {
         return new SimpleFramebuffer(var2, var3, var4, false);
      }

      if (var1.textureWidth != var3 || var1.textureHeight != var4) {
         var1.resize(var3, var4);
      }

      return var1;
   }

   public void qlONXt() {
      if (this.regionBuffer != null) {
         this.regionBuffer.close();
         this.regionBuffer = null;
      }
   }

   public void requestCapture(DrawContext var1, GKtZViVewNPta6 var2) {
      if (var1 != null && var2 != null && var2.visible()) {
         try {
            GKtZViVewNPta6 var3 = this.ZBF8qPZQ(var2);
            Matrix3x2f var4 = kGFfU7tSDUVk.pose(var1);
            this.pendingBlurs.add(new RSMAXIKPtIffGilGGI(var3, var4, xIowZV9SYX0UZEsris.current()));
         } catch (RuntimeException var5) {
         }
      }
   }

   public void CyAMaDl(Framebuffer var1, GpuTextureView var2) {
      if (this.blurTarget != null) {
         int var3 = this.preparedIterations > 0 ? this.preparedIterations : this.MIHOQsVMNha(this.maxBlurRadius);
         float var4 = fQEksjWIaaF(this.maxBlurRadius / 18.0F, 0.85F, 2.0F);
         GpuSampler var5 = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
         GpuTextureView var6 = var2 != null ? var2 : var1.getColorAttachmentView();
         int var7 = var1.textureWidth;
         int var8 = var1.textureHeight;
         float var9 = (float)this.regionX / Math.max(var1.textureWidth, 1);
         float var10 = (float)this.regionY / Math.max(var1.textureHeight, 1);
         float var11 = (float)this.regionWidth / Math.max(var1.textureWidth, 1);
         float var12 = (float)this.regionHeight / Math.max(var1.textureHeight, 1);

         for (int var13 = 0; var13 < var3; var13++) {
            SimpleFramebuffer var14 = this.downTargets[var13];
            this.mmIS6g(KAWASE_DOWN_PIPELINE, var6, var7, var8, var14, var4, var9, var10, var11, var12, var5);
            var6 = var14.getColorAttachmentView();
            var7 = var14.textureWidth;
            var8 = var14.textureHeight;
            var9 = 0.0F;
            var10 = 0.0F;
            var11 = 1.0F;
            var12 = 1.0F;
         }

         for (int var15 = var3 - 2; var15 >= 0; var15--) {
            SimpleFramebuffer var16 = this.upTargets[var15];
            this.mmIS6g(KAWASE_UP_PIPELINE, var6, var7, var8, var16, var4, 0.0F, 0.0F, 1.0F, 1.0F, var5);
            var6 = var16.getColorAttachmentView();
            var7 = var16.textureWidth;
            var8 = var16.textureHeight;
         }

         this.mmIS6g(KAWASE_UP_PIPELINE, var6, var7, var8, this.blurTarget, var4, 0.0F, 0.0F, 1.0F, 1.0F, var5);
      }
   }

   public GpuBuffer quUVodwWQXs() {
      if (this.paramsBuffer != null && !this.paramsBuffer.isClosed() && this.paramsBuffer.size() >= 32768L) {
         return this.paramsBuffer;
      }

      this.QFKBIECl8D();

      try {
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_blur_params", 136, 32768L);
         return this.paramsBuffer;
      } catch (RuntimeException var2) {
         return null;
      }
   }

   public GpuBuffer qoAiGLeShD() {
      GpuBuffer var1 = this.quUVodwWQXs();
      if (var1 == null) {
         return null;
      }

      if (!this.paramsDirty) {
         return var1;
      }

      try {
         MemoryStack var2 = MemoryStack.stackPush();

         try {
            ByteBuffer var3 = this.soecEj(var2, this.preparedBlurs);
            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(var1.slice(0L, var3.remaining()), var3);
            this.paramsDirty = false;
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
      } catch (RuntimeException var7) {
         this.paramsDirty = true;
      }

      return var1;
   }

   public GpuBuffer xJ2rf0x() {
      if (this.fullscreenQuadBuffer != null) {
         return this.fullscreenQuadBuffer;
      }

      BufferAllocator var1 = new BufferAllocator(4 * VertexFormats.POSITION.getVertexSize());

      GpuBuffer var3;
      try {
         BuiltBuffer var2 = this.gpb6b8kkSb(var1);

         try {
            this.fullscreenQuadBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_blur_fullscreen_quad", 32, var2.getBuffer());
            var3 = this.fullscreenQuadBuffer;
         } catch (Throwable var7) {
            if (var2 != null) {
               try {
                  var2.close();
               } catch (Throwable var6) {
                  var7.addSuppressed(var6);
               }
            }

            throw var7;
         }

         if (var2 != null) {
            var2.close();
         }
      } catch (Throwable var8) {
         try {
            var1.close();
         } catch (Throwable var5) {
            var8.addSuppressed(var5);
         }

         throw var8;
      }

      var1.close();
      return var3;
   }

   public static void closeInstance() {
      hWZ4KGkjnAsD var0 = instance;
      if (var0 != null) {
         var0.close();
         instance = null;
      }
   }

   public void t0q7Ow(DrawContext var1, GKtZViVewNPta6 var2) {
      if (var2 != null && var2.visible()) {
         if (var1 != null) {
            try {
               GKtZViVewNPta6 var3 = this.ZBF8qPZQ(var2);
               Matrix3x2f var4 = kGFfU7tSDUVk.pose(var1);
               ScreenRect var5 = xIowZV9SYX0UZEsris.current();
               this.pendingBlurs.add(new RSMAXIKPtIffGilGGI(var3, var4, var5));
               ((GuiGraphicsExtractorAccessor)var1).cataclysm$getGuiRenderState().addSimpleElement(new NkyFApPjvcHf1eYG(var4, var3, var5));
            } catch (RuntimeException var6) {
            }
         }
      }
   }

   public void preparePending() {
      if (!this.pendingBlurs.isEmpty()) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1 == null) {
            this.pendingBlurs.clear();
         } else {
            Framebuffer var2 = var1.getFramebuffer();
            if (var2 != null && var2.getColorAttachment() != null && this.tjtc5K(var1, var2)) {
               this.preparedIterations = this.MIHOQsVMNha(this.maxBlurRadius);
               this.FeP7Idc(
                  this.regionWidth, this.regionHeight, this.fUEiUOSwTJM(this.maxBlurRadius, this.regionWidth, this.regionHeight), this.preparedIterations
               );
               if (this.blurTarget != null && this.blurTarget.getColorAttachmentView() != null) {
                  TextureSetup var3 = TextureSetup.of(this.blurTarget.getColorAttachmentView(), RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
                  this.blurTextureSetup = var3;
                  this.captureRequested = true;
                  this.regionDirty = true;
                  this.tJFFCRUUgP();
                  this.pendingBlurs.clear();
               } else {
                  this.pendingBlurs.clear();
               }
            } else {
               this.pendingBlurs.clear();
            }
         }
      }
   }

   public void JqSDXPA() {
      if (this.kawaseParamsBuffer != null) {
         this.kawaseParamsBuffer.close();
         this.kawaseParamsBuffer = null;
      }
   }

   public TextureSetup textureSetup() {
      return this.blurTextureSetup;
   }

   public void draw(DrawContext var1, GKtZViVewNPta6 var2) {
      this.beginFrame(var1);
      this.enqueue(var2);
      this.flush();
   }

   public GpuBuffer Z96nOv2a4u5d() {
      if (this.regionBuffer != null && !this.regionBuffer.isClosed() && this.regionBuffer.size() >= 16L) {
         return this.regionBuffer;
      }

      this.qlONXt();

      try {
         this.regionBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_blur_region", 136, 16L);
         return this.regionBuffer;
      } catch (RuntimeException var2) {
         return null;
      }
   }

   public BuiltBuffer gpb6b8kkSb(BufferAllocator var1) {
      BufferBuilder var2 = new BufferBuilder(var1, DrawMode.QUADS, VertexFormats.POSITION);
      var2.vertex(-1.0F, -1.0F, 0.0F);
      var2.vertex(-1.0F, 1.0F, 0.0F);
      var2.vertex(1.0F, 1.0F, 0.0F);
      var2.vertex(1.0F, -1.0F, 0.0F);
      return var2.end();
   }

   public boolean isBlurPipeline(RenderPipeline var1) {
      return var1 == BATCHED_BLUR_PIPELINE;
   }

   public static void setSkyFallbackColor(float var0, float var1, float var2) {
      if (Float.isFinite(var0) && Float.isFinite(var1) && Float.isFinite(var2)) {
         skyFallbackRed = fQEksjWIaaF(var0, 0.0F, 1.0F);
         skyFallbackGreen = fQEksjWIaaF(var1, 0.0F, 1.0F);
         skyFallbackBlue = fQEksjWIaaF(var2, 0.0F, 1.0F);
      }
   }

   public void prepareGuiDraw() {
      if (this.captureRequested && this.regionWidth > 0 && this.regionHeight > 0) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1 != null) {
            Framebuffer var2 = var1.getFramebuffer();
            if (var2 != null && var2.getColorAttachmentView() != null) {
               GpuTextureView var3 = this.xQxrL7Ddyh(var1) ? null : pCfJ30VBYaZE2khYWp.getGuiSourceTextureView(var2.textureWidth, var2.textureHeight);
               this.CyAMaDl(var2, var3);
            }
         }
      }
   }

   public void bindBlurRegion(RenderPass var1) {
      if (var1 != null) {
         GpuBuffer var2 = this.qPOyXL();
         if (var2 != null) {
            var1.setUniform("BlurRegion", var2);
         }
      }
   }

   public void enqueue(GKtZViVewNPta6 var1) {
      this.t0q7Ow(this.activeGraphics, var1);
   }

   public void mmIS6g(
      RenderPipeline var1,
      GpuTextureView var2,
      int var3,
      int var4,
      SimpleFramebuffer var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      GpuSampler var11
   ) {
      if (var2 != null && var5 != null) {
         GpuBuffer var12 = this.xJ2rf0x();
         if (var12 != null) {
            CommandEncoder var13 = RenderSystem.getDevice().createCommandEncoder();
            ShapeIndexBuffer var14 = RenderSystem.getSequentialBuffer(DrawMode.QUADS);
            GpuBuffer var15 = var14.getIndexBuffer(6);
            MemoryStack var16 = MemoryStack.stackPush();

            label71: {
               try {
                  ByteBuffer var17 = var16.calloc(48);
                  var17.putFloat(0, var7);
                  var17.putFloat(4, var8);
                  var17.putFloat(8, var9);
                  var17.putFloat(12, var10);
                  var17.putFloat(16, var6 / Math.max(var3, 1));
                  var17.putFloat(20, var6 / Math.max(var4, 1));
                  var17.putFloat(32, skyFallbackRed);
                  var17.putFloat(36, skyFallbackGreen);
                  var17.putFloat(40, skyFallbackBlue);
                  var17.putFloat(44, 1.0F);
                  var17.position(0);
                  GpuBuffer var18 = this.TSYebPCD9wDj();
                  if (var18 == null) {
                     break label71;
                  }

                  var13.writeToBuffer(var18.slice(0L, 48L), var17);
                  RenderPass var19 = var13.createRenderPass(
                     () -> "cataclysm_kawase_blur", var5.getColorAttachmentView(), OptionalInt.of(ColorUtil.TRANSPARENT), null, OptionalDouble.empty()
                  );

                  try {
                     var19.setPipeline(var1);
                     var19.bindTexture("Sampler0", var2, var11);
                     var19.setUniform("KawaseParams", var18);
                     var19.setVertexBuffer(0, var12);
                     var19.setIndexBuffer(var15, var14.getIndexType());
                     var19.drawIndexed(0, 0, 6, 1);
                  } catch (Throwable var24) {
                     if (var19 != null) {
                        try {
                           var19.close();
                        } catch (Throwable var23) {
                           var24.addSuppressed(var23);
                        }
                     }

                     throw var24;
                  }

                  if (var19 != null) {
                     var19.close();
                  }
               } catch (Throwable var25) {
                  if (var16 != null) {
                     try {
                        var16.close();
                     } catch (Throwable var22) {
                        var25.addSuppressed(var22);
                     }
                  }

                  throw var25;
               }

               if (var16 != null) {
                  var16.close();
               }

               return;
            }

            if (var16 != null) {
               var16.close();
            }
         }
      }
   }

   public ByteBuffer soecEj(MemoryStack var1, List<GKtZViVewNPta6> var2) {
      int var3 = Math.max(1, var2.size()) * 2 * 4 * 4;
      ByteBuffer var4 = var1.calloc(var3);

      for (int var5 = 0; var5 < var2.size(); var5++) {
         GKtZViVewNPta6 var6 = (GKtZViVewNPta6)var2.get(var5);
         int var7 = var5 * 2 * 4 * 4;
         var4.putFloat(var7, var6.radiusTopLeft());
         var4.putFloat(var7 + 4, var6.radiusTopRight());
         var4.putFloat(var7 + 8, var6.radiusBottomRight());
         var4.putFloat(var7 + 12, var6.radiusBottomLeft());
         var4.putFloat(var7 + 16, var6.width());
         var4.putFloat(var7 + 20, var6.height());
         var4.putFloat(var7 + 24, var6.smoothness());
         var4.putFloat(var7 + 28, var6.blurRadius());
      }

      var4.position(0);
      return var4;
   }

   public static float fQEksjWIaaF(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public boolean xQxrL7Ddyh(MinecraftClient var1) {
      if (CGVRFZQvwbk.isActive()) {
         return true;
      }

      if (var1.currentScreen == null) {
         return false;
      }

      String var2 = var1.currentScreen.getClass().getName();
      return var2.endsWith(".ClickGuiScreen")
         || var2.contains(".modernui.ClickGuiScreen");
   }

   public void QFKBIECl8D() {
      if (this.paramsBuffer != null) {
         this.paramsBuffer.close();
         this.paramsBuffer = null;
      }
   }

   public void beginFrame(DrawContext var1) {
      this.activeGraphics = var1;
   }

   public GpuBuffer qPOyXL() {
      if (this.regionDirty) {
         this.qlONXt();
         MemoryStack var1 = MemoryStack.stackPush();

         try {
            ByteBuffer var2 = this.b0ikaSAzP(var1);
            this.regionBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_blur_region", 136, var2);
         } catch (Throwable var5) {
            if (var1 != null) {
               try {
                  var1.close();
               } catch (Throwable var4) {
                  var5.addSuppressed(var4);
               }
            }

            throw var5;
         }

         if (var1 != null) {
            var1.close();
         }

         this.regionDirty = false;
         return this.regionBuffer;
      } else {
         if (this.regionBuffer == null || this.regionBuffer.isClosed() || this.regionBuffer.size() < 16L) {
            this.qlONXt();
            this.regionBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_blur_region", 136, 16L);
         }

         return this.regionBuffer;
      }
   }

   public GKtZViVewNPta6 ZBF8qPZQ(GKtZViVewNPta6 var1) {
      float var2 = Math.max(0.0F, Math.min(var1.width(), var1.height()) * 0.5F);
      float var3 = fQEksjWIaaF(var1.radiusTopLeft(), 0.0F, var2);
      float var4 = fQEksjWIaaF(var1.radiusTopRight(), 0.0F, var2);
      float var5 = fQEksjWIaaF(var1.radiusBottomRight(), 0.0F, var2);
      float var6 = fQEksjWIaaF(var1.radiusBottomLeft(), 0.0F, var2);
      float var7 = Math.max(0.0F, var1.smoothness());
      float var8 = Math.max(0.0F, var1.blurRadius());
      return var3 == var1.radiusTopLeft()
            && var4 == var1.radiusTopRight()
            && var5 == var1.radiusBottomRight()
            && var6 == var1.radiusBottomLeft()
            && var7 == var1.smoothness()
            && var8 == var1.blurRadius()
         ? var1
         : new GKtZViVewNPta6(
            var1.x,
            var1.y,
            var1.width(),
            var1.height(),
            var3,
            var4,
            var5,
            var6,
            var7,
            var8,
            var1.colorTopLeft(),
            var1.colorTopRight(),
            var1.colorBottomRight(),
            var1.colorBottomLeft()
         );
   }

   public void FeP7Idc(int var1, int var2, float var3, int var4) {
      if (var1 > 0 && var2 > 0) {
         int var5 = Math.max(Math.round(var1 * var3), 1);
         int var6 = Math.max(Math.round(var2 * var3), 1);
         if (this.blurTarget == null) {
            this.blurTarget = new SimpleFramebuffer("cataclysm_blur_result", var5, var6, false);
         } else if (this.blurTarget.textureWidth != var5 || this.blurTarget.textureHeight != var6) {
            this.blurTarget.resize(var5, var6);
         }

         int var7 = var5;
         int var8 = var6;

         for (int var9 = 0; var9 < var4; var9++) {
            this.downTargets[var9] = this.vtQGZQio(this.downTargets[var9], "cataclysm_blur_down_" + var9, var7, var8);
            if (var9 < var4 - 1) {
               this.upTargets[var9] = this.vtQGZQio(this.upTargets[var9], "cataclysm_blur_up_" + var9, var7, var8);
            }

            var7 = Math.max(var7 / 2, 1);
            var8 = Math.max(var8 / 2, 1);
         }
      }
   }

   public static Identifier BdQEBQkzl(String var0) {
      return Identifier.of("cataclysm", var0);
   }

   public void beginGuiFrame() {
      this.preparedBlurs.clear();
      this.captureRequested = false;
      this.paramsDirty = false;
      this.regionDirty = false;
      this.regionWidth = 0;
      this.regionHeight = 0;
      this.preparedIterations = 0;
      this.maxBlurRadius = 0.0F;
      this.blurTextureSetup = TextureSetup.empty();
   }

   public static hWZ4KGkjnAsD getInstance() {
      hWZ4KGkjnAsD var0 = instance;
      if (var0 == null) {
         synchronized (hWZ4KGkjnAsD.class) {
            var0 = instance;
            if (var0 == null) {
               var0 = new hWZ4KGkjnAsD();
               instance = var0;
            }
         }
      }

      return var0;
   }

   public void bindBlurParams(RenderPass var1) {
      if (var1 != null && !this.preparedBlurs.isEmpty()) {
         GpuBuffer var2 = this.qoAiGLeShD();
         if (var2 != null) {
            var1.setUniform("BlurParamsArray", var2);
         }

         GpuBuffer var3 = this.qPOyXL();
         if (var3 != null) {
            var1.setUniform("BlurRegion", var3);
         }
      }
   }

   @Override
   public void close() {
      this.pendingBlurs.clear();
      this.preparedBlurs.clear();
      this.activeGraphics = null;
      this.captureRequested = false;
      this.blurTextureSetup = TextureSetup.empty();
      this.QFKBIECl8D();
      this.qlONXt();
      this.JqSDXPA();
      if (this.blurTarget != null) {
         this.blurTarget.delete();
         this.blurTarget = null;
      }

      for (int var1 = 0; var1 < 4; var1++) {
         if (this.downTargets[var1] != null) {
            this.downTargets[var1].delete();
            this.downTargets[var1] = null;
         }

         if (this.upTargets[var1] != null) {
            this.upTargets[var1].delete();
            this.upTargets[var1] = null;
         }
      }

      if (this.fullscreenQuadBuffer != null) {
         this.fullscreenQuadBuffer.close();
         this.fullscreenQuadBuffer = null;
      }
   }

   public static int cwQmvi(int var0, int var1, int var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public ByteBuffer b0ikaSAzP(MemoryStack var1) {
      ByteBuffer var2 = var1.calloc(16);
      var2.putFloat(0, this.regionX);
      var2.putFloat(4, this.regionY);
      var2.putFloat(8, this.regionWidth);
      var2.putFloat(12, this.regionHeight);
      var2.position(0);
      return var2;
   }

   public GpuBuffer TSYebPCD9wDj() {
      if (this.kawaseParamsBuffer == null || this.kawaseParamsBuffer.isClosed() || this.kawaseParamsBuffer.size() < 48L) {
         this.JqSDXPA();
         this.kawaseParamsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_kawase_params", 136, 48L);
      }

      return this.kawaseParamsBuffer;
   }

   public int MIHOQsVMNha(float var1) {
      if (var1 >= 52.0F) {
         return 4;
      } else {
         return var1 >= 36.0F ? 3 : 2;
      }
   }

   public int reserve(GKtZViVewNPta6 var1) {
      int var2 = this.preparedBlurs.size();
      if (var2 == 1024) {
         return -1;
      }

      this.preparedBlurs.add(var1);
      this.paramsDirty = true;
      this.maxBlurRadius = Math.max(this.maxBlurRadius, var1.blurRadius());
      return var2;
   }
}
