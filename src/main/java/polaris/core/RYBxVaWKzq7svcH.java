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
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.gui.DrawContext;
import org.joml.Matrix3x2f;
import org.lwjgl.system.MemoryStack;
import polaris.mixin.accessor.GuiGraphicsExtractorAccessor;

@Ml5nP
public final class RYBxVaWKzq7svcH implements AutoCloseable {
   public static volatile RYBxVaWKzq7svcH instance;
   public static final int FLOATS_PER_PARAM = 4;
   public static final int MAX_OUTLINES = 256;
   public static final int OUTLINE_UNIFORM_BYTES = 16384;
   public GpuBuffer rangesBuffer;
   public static final int PARAMS_PER_OUTLINE = 4;
   public boolean paramsDirty;
   public static final int MAX_RANGES = 1024;
   public static final int RANGE_UNIFORM_BYTES = 32768;
   public GpuBuffer paramsBuffer;
   public final List<AiISD8BPsMaR> preparedOutlines = new ArrayList<>(64);
   public DrawContext activeGraphics;
   public static final int PARAMS_PER_RANGE = 2;
   public static final RenderPipeline OUTLINE_360_PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(i3GSVUouukIw("pipeline/outline_360"))
      .withVertexShader(i3GSVUouukIw("ui/shared/outline_quad"))
      .withFragmentShader(i3GSVUouukIw("ui/outline_360/outline_360"))
      .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .withUniform("Outline360ParamsArray", UniformType.UNIFORM_BUFFER)
      .withUniform("Outline360RangesArray", UniformType.UNIFORM_BUFFER)
      .build();

   public RYBxVaWKzq7svcH() {
      this.paramsDirty = true;
   }

   public void bindParams(RenderPass var1) {
      if (var1 != null && !this.preparedOutlines.isEmpty()) {
         this.UCXYvNye8();
         if (this.paramsBuffer != null) {
            var1.setUniform("Outline360ParamsArray", this.paramsBuffer);
         }

         if (this.rangesBuffer != null) {
            var1.setUniform("Outline360RangesArray", this.rangesBuffer);
         }
      }
   }

   public static Identifier i3GSVUouukIw(String var0) {
      return Identifier.of("cataclysm", var0);
   }

   public boolean isOutline360Pipeline(RenderPipeline var1) {
      return var1 == OUTLINE_360_PIPELINE;
   }

   public void enqueue(AiISD8BPsMaR var1) {
      this.fGF8as(this.activeGraphics, var1);
   }

   public void BsPgBWQXYxy() {
      if (this.paramsBuffer != null) {
         this.paramsBuffer.close();
         this.paramsBuffer = null;
      }

      if (this.rangesBuffer != null) {
         this.rangesBuffer.close();
         this.rangesBuffer = null;
      }
   }

   public static void closeInstance() {
      RYBxVaWKzq7svcH var0 = instance;
      if (var0 != null) {
         var0.close();
         instance = null;
      }
   }

   public void flush() {
      this.activeGraphics = null;
   }

   public static void EJvYiC(ByteBuffer var0, int var1, int var2) {
      var0.putFloat(var1, (var2 >>> 16 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 4, (var2 >>> 8 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 8, (var2 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 12, (var2 >>> 24 & 0xFF) / 255.0F);
   }

   public AiISD8BPsMaR yB8lpI(AiISD8BPsMaR var1) {
      float var2 = Math.max(0.0F, Math.min(var1.width(), var1.height()) * 0.5F);
      float var3 = Math.max(0.0F, Math.min(var1.width(), var1.height()) * 0.5F);
      float var4 = f9Ngvhfjjw(var1.radiusTopLeft(), 0.0F, var2);
      float var5 = f9Ngvhfjjw(var1.radiusTopRight(), 0.0F, var2);
      float var6 = f9Ngvhfjjw(var1.radiusBottomRight(), 0.0F, var2);
      float var7 = f9Ngvhfjjw(var1.radiusBottomLeft(), 0.0F, var2);
      float var8 = f9Ngvhfjjw(var1.thickness(), 0.0F, var3);
      float var9 = Math.max(var1.smoothness(), 0.5F);
      float var10 = Math.max(var1.blendDegrees(), 0.0F);
      return var4 == var1.radiusTopLeft()
            && var5 == var1.radiusTopRight()
            && var6 == var1.radiusBottomRight()
            && var7 == var1.radiusBottomLeft()
            && var8 == var1.thickness()
            && var9 == var1.smoothness()
            && var10 == var1.blendDegrees()
         ? var1
         : new AiISD8BPsMaR(
            var1.x,
            var1.y,
            var1.width(),
            var1.height(),
            var4,
            var5,
            var6,
            var7,
            var8,
            var1.defaultColor(),
            var9,
            var10,
            var1.angleOffsetDegrees(),
            var1.ranges()
         );
   }

   @Override
   public void close() {
      this.preparedOutlines.clear();
      this.activeGraphics = null;
      this.BsPgBWQXYxy();
   }

   public int reserve(AiISD8BPsMaR var1) {
      int var2 = this.preparedOutlines.size();
      if (var2 == 256) {
         return -1;
      }

      this.preparedOutlines.add(var1);
      this.paramsDirty = true;
      return var2;
   }

   public void prepareBuffers() {
      if (!this.preparedOutlines.isEmpty() && this.paramsDirty) {
         if (this.IMJUDyn7nr()) {
            try {
               MemoryStack var1 = MemoryStack.stackPush();

               try {
                  ByteBuffer var2 = var1.calloc(this.bdPFag8YVpth(this.preparedOutlines));
                  ByteBuffer var3 = var1.calloc(this.Aarbhzp5xyA(this.preparedOutlines));
                  this.VSdwunWdvLNW(var2, var3, this.preparedOutlines);
                  RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.paramsBuffer.slice(0L, var2.remaining()), var2);
                  RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.rangesBuffer.slice(0L, var3.remaining()), var3);
                  this.paramsDirty = false;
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
            } catch (RuntimeException var6) {
               this.paramsDirty = true;
            }
         }
      }
   }

   public void beginFrame(DrawContext var1) {
      this.activeGraphics = var1;
   }

   public void fGF8as(DrawContext var1, AiISD8BPsMaR var2) {
      if (var1 != null && var2 != null && var2.visible()) {
         try {
            AiISD8BPsMaR var3 = this.yB8lpI(var2);
            Matrix3x2f var4 = kGFfU7tSDUVk.pose(var1);
            ((GuiGraphicsExtractorAccessor)var1).cataclysm$getGuiRenderState().addSimpleElement(new rRbrhfaa5o(var4, var3, xIowZV9SYX0UZEsris.current()));
         } catch (RuntimeException var5) {
         }
      }
   }

   public void beginGuiFrame() {
      this.preparedOutlines.clear();
      this.paramsDirty = false;
   }

   public void draw(DrawContext var1, AiISD8BPsMaR var2) {
      this.beginFrame(var1);
      this.enqueue(var2);
      this.flush();
   }

   public static float f9Ngvhfjjw(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public boolean IMJUDyn7nr() {
      boolean var1 = this.paramsBuffer != null && !this.paramsBuffer.isClosed() && this.paramsBuffer.size() >= 16384L;
      boolean var2 = this.rangesBuffer != null && !this.rangesBuffer.isClosed() && this.rangesBuffer.size() >= 32768L;
      if (var1 && var2) {
         return true;
      }

      this.BsPgBWQXYxy();

      try {
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_outline_360_params", 136, 16384L);
         this.rangesBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_outline_360_ranges", 136, 32768L);
         return true;
      } catch (RuntimeException var4) {
         this.BsPgBWQXYxy();
         return false;
      }
   }

   public void VSdwunWdvLNW(ByteBuffer var1, ByteBuffer var2, List<AiISD8BPsMaR> var3) {
      int var4 = 0;

      for (int var5 = 0; var5 < var3.size(); var5++) {
         AiISD8BPsMaR var6 = (AiISD8BPsMaR)var3.get(var5);
         int var7 = var5 * 4 * 4 * 4;
         int var8 = Math.min(var6.ranges().size(), 1024 - var4);
         var1.putFloat(var7, var6.radiusTopLeft());
         var1.putFloat(var7 + 4, var6.radiusTopRight());
         var1.putFloat(var7 + 8, var6.radiusBottomRight());
         var1.putFloat(var7 + 12, var6.radiusBottomLeft());
         var1.putFloat(var7 + 16, var6.width());
         var1.putFloat(var7 + 20, var6.height());
         var1.putFloat(var7 + 24, var6.thickness());
         var1.putFloat(var7 + 28, var6.smoothness());
         EJvYiC(var1, var7 + 32, var6.defaultColor());
         var1.putFloat(var7 + 48, var4);
         var1.putFloat(var7 + 52, var8);
         var1.putFloat(var7 + 56, var6.blendDegrees());
         var1.putFloat(var7 + 60, var6.angleOffsetDegrees());

         for (int var9 = 0; var9 < var8; var9++) {
            TcG1IgJNvbF var10 = var6.ranges().get(var9);
            int var11 = (var4 + var9) * 2 * 4 * 4;
            var2.putFloat(var11, var10.startDegrees());
            var2.putFloat(var11 + 4, var10.endDegrees());
            var2.putFloat(var11 + 8, 0.0F);
            var2.putFloat(var11 + 12, 0.0F);
            EJvYiC(var2, var11 + 16, var10.color());
         }

         var4 += var8;
      }

      var1.position(0);
      var2.position(0);
   }

   public int Aarbhzp5xyA(List<AiISD8BPsMaR> var1) {
      int var2 = 0;

      for (AiISD8BPsMaR var4 : var1) {
         var2 += Math.min(var4.ranges().size(), 1024 - var2);
         if (var2 == 1024) {
            break;
         }
      }

      return Math.max(1, var2) * 2 * 4 * 4;
   }

   public int bdPFag8YVpth(List<AiISD8BPsMaR> var1) {
      return Math.max(1, var1.size()) * 4 * 4 * 4;
   }

   public static RYBxVaWKzq7svcH getInstance() {
      RYBxVaWKzq7svcH var0 = instance;
      if (var0 == null) {
         synchronized (RYBxVaWKzq7svcH.class) {
            var0 = instance;
            if (var0 == null) {
               var0 = new RYBxVaWKzq7svcH();
               instance = var0;
            }
         }
      }

      return var0;
   }

   public void UCXYvNye8() {
      if (this.paramsDirty || this.paramsBuffer == null || this.rangesBuffer == null) {
         this.prepareBuffers();
         if (this.paramsDirty || this.paramsBuffer == null || this.rangesBuffer == null) {
            this.BsPgBWQXYxy();
            MemoryStack var1 = MemoryStack.stackPush();

            try {
               ByteBuffer var2 = var1.calloc(this.bdPFag8YVpth(this.preparedOutlines));
               ByteBuffer var3 = var1.calloc(this.Aarbhzp5xyA(this.preparedOutlines));
               this.VSdwunWdvLNW(var2, var3, this.preparedOutlines);
               this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_outline_360_params", 128, var2);
               this.rangesBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_outline_360_ranges", 128, var3);
               this.paramsDirty = false;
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
         }
      }
   }
}
