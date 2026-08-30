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

@nGBvL
@dtp3NYrM8Z
public final class pwMSPGBvHbvpu implements AutoCloseable {
   public boolean paramsDirty;
   public static final RenderPipeline HALFTONE_RECTANGLE_PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(gPbCEd4sOzvb("pipeline/rect_halftone"))
      .withVertexShader(gPbCEd4sOzvb("ui/shared/halftone_zippy"))
      .withFragmentShader(gPbCEd4sOzvb("ui/rect_halftone/rect_halftone"))
      .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .withUniform("HalftoneRectangleParamsArray", UniformType.UNIFORM_BUFFER)
      .build();
   public static final int UNIFORM_BYTES = 49152;
   public static volatile pwMSPGBvHbvpu instance;
   public GpuBuffer paramsBuffer;
   public static final int MAX_RECTANGLES = 384;
   public final List<qadKGVELvTAXwy> preparedRectangles = new ArrayList<>(64);
   public static final int FLOATS_PER_PARAM = 4;
   public DrawContext activeGraphics;
   public static final int PARAMS_PER_RECTANGLE = 8;

   public pwMSPGBvHbvpu() {
      this.paramsDirty = true;
   }

   public void flush() {
      this.activeGraphics = null;
   }

   public void beginFrame(DrawContext var1) {
      this.activeGraphics = var1;
   }

   public void bindParams(RenderPass var1) {
      if (var1 != null && !this.preparedRectangles.isEmpty()) {
         GpuBuffer var2 = this.UuZUQgA5xAGt();
         if (var2 != null) {
            var1.setUniform("HalftoneRectangleParamsArray", var2);
         }
      }
   }

   public static float HLNt7sz1p(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public static void C7GUypJ(ByteBuffer var0, int var1, int var2) {
      var0.putFloat(var1, (var2 >>> 16 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 4, (var2 >>> 8 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 8, (var2 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 12, (var2 >>> 24 & 0xFF) / 255.0F);
   }

   public static void closeInstance() {
      pwMSPGBvHbvpu var0 = instance;
      if (var0 != null) {
         var0.close();
         instance = null;
      }
   }

   public GpuBuffer UuZUQgA5xAGt() {
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.prepareBuffers();
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.b3hILns();
      MemoryStack var1 = MemoryStack.stackPush();

      GpuBuffer var3;
      try {
         ByteBuffer var2 = this.ghkPJKDyAj(var1, this.preparedRectangles);
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_rect_halftone_params", 128, var2);
         this.paramsDirty = false;
         var3 = this.paramsBuffer;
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

      return var3;
   }

   public static Identifier gPbCEd4sOzvb(String var0) {
      return Identifier.of("cataclysm", var0);
   }

   public void enqueue(qadKGVELvTAXwy var1) {
      this.F7qKIKZrJ7uh(this.activeGraphics, var1);
   }

   public GpuBuffer OakQbB() {
      if (this.paramsBuffer != null && !this.paramsBuffer.isClosed() && this.paramsBuffer.size() >= 49152L) {
         return this.paramsBuffer;
      }

      this.b3hILns();

      try {
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_rect_halftone_params", 136, 49152L);
         return this.paramsBuffer;
      } catch (RuntimeException var2) {
         return null;
      }
   }

   public void b3hILns() {
      if (this.paramsBuffer != null) {
         this.paramsBuffer.close();
         this.paramsBuffer = null;
      }
   }

   public void F7qKIKZrJ7uh(DrawContext var1, qadKGVELvTAXwy var2) {
      if (var1 != null && var2 != null && var2.visible()) {
         try {
            qadKGVELvTAXwy var3 = this.BHJVRK(var2);
            Matrix3x2f var4 = kGFfU7tSDUVk.pose(var1);
            ((GuiGraphicsExtractorAccessor)var1).cataclysm$getGuiRenderState().addSimpleElement(new npGOcoePGfzdYqu(var4, var3, xIowZV9SYX0UZEsris.current()));
         } catch (RuntimeException var5) {
         }
      }
   }

   public ByteBuffer ghkPJKDyAj(MemoryStack var1, List<qadKGVELvTAXwy> var2) {
      int var3 = Math.max(1, var2.size()) * 8 * 4 * 4;
      ByteBuffer var4 = var1.calloc(var3);

      for (int var5 = 0; var5 < var2.size(); var5++) {
         qadKGVELvTAXwy var6 = (qadKGVELvTAXwy)var2.get(var5);
         int var7 = var5 * 8 * 4 * 4;
         var4.putFloat(var7, var6.radiusTopLeft());
         var4.putFloat(var7 + 4, var6.radiusTopRight());
         var4.putFloat(var7 + 8, var6.radiusBottomRight());
         var4.putFloat(var7 + 12, var6.radiusBottomLeft());
         var4.putFloat(var7 + 16, var6.width());
         var4.putFloat(var7 + 20, var6.height());
         var4.putFloat(var7 + 24, var6.smoothness());
         var4.putFloat(var7 + 28, var6.dotSize());
         C7GUypJ(var4, var7 + 32, var6.colorTopLeft());
         C7GUypJ(var4, var7 + 48, var6.colorTopRight());
         C7GUypJ(var4, var7 + 64, var6.colorBottomRight());
         C7GUypJ(var4, var7 + 80, var6.colorBottomLeft());
         C7GUypJ(var4, var7 + 96, var6.dotColor());
         var4.putFloat(var7 + 112, var6.dotSpacing());
         var4.putFloat(var7 + 116, 0.0F);
         var4.putFloat(var7 + 120, 0.0F);
         var4.putFloat(var7 + 124, 0.0F);
      }

      var4.position(0);
      return var4;
   }

   @Override
   public void close() {
      this.preparedRectangles.clear();
      this.activeGraphics = null;
      this.b3hILns();
   }

   public boolean isHalftoneRectanglePipeline(RenderPipeline var1) {
      return var1 == HALFTONE_RECTANGLE_PIPELINE;
   }

   public static pwMSPGBvHbvpu getInstance() {
      pwMSPGBvHbvpu var0 = instance;
      if (var0 == null) {
         synchronized (pwMSPGBvHbvpu.class) {
            var0 = instance;
            if (var0 == null) {
               var0 = new pwMSPGBvHbvpu();
               instance = var0;
            }
         }
      }

      return var0;
   }

   public void beginGuiFrame() {
      this.preparedRectangles.clear();
      this.paramsDirty = false;
   }

   public int reserve(qadKGVELvTAXwy var1) {
      int var2 = this.preparedRectangles.size();
      if (var2 == 384) {
         return -1;
      }

      this.preparedRectangles.add(var1);
      this.paramsDirty = true;
      return var2;
   }

   public qadKGVELvTAXwy BHJVRK(qadKGVELvTAXwy var1) {
      float var2 = Math.max(0.0F, Math.min(var1.width(), var1.height()) * 0.5F);
      float var3 = Math.max(Math.min(var1.width(), var1.height()), 0.0F);
      float var4 = HLNt7sz1p(var1.radiusTopLeft(), 0.0F, var2);
      float var5 = HLNt7sz1p(var1.radiusTopRight(), 0.0F, var2);
      float var6 = HLNt7sz1p(var1.radiusBottomRight(), 0.0F, var2);
      float var7 = HLNt7sz1p(var1.radiusBottomLeft(), 0.0F, var2);
      float var8 = Math.max(var1.smoothness(), 0.5F);
      float var9 = HLNt7sz1p(var1.dotSize(), 0.0F, var3);
      float var10 = Math.max(var1.dotSpacing(), 0.0F);
      return var4 == var1.radiusTopLeft()
            && var5 == var1.radiusTopRight()
            && var6 == var1.radiusBottomRight()
            && var7 == var1.radiusBottomLeft()
            && var8 == var1.smoothness()
            && var9 == var1.dotSize()
            && var10 == var1.dotSpacing()
         ? var1
         : new qadKGVELvTAXwy(
            var1.x,
            var1.y,
            var1.width(),
            var1.height(),
            var4,
            var5,
            var6,
            var7,
            var1.colorTopLeft(),
            var1.colorTopRight(),
            var1.colorBottomRight(),
            var1.colorBottomLeft(),
            var8,
            var1.dotColor(),
            var9,
            var10
         );
   }

   public void prepareBuffers() {
      if (!this.preparedRectangles.isEmpty() && this.paramsDirty) {
         GpuBuffer var1 = this.OakQbB();
         if (var1 != null) {
            try {
               MemoryStack var2 = MemoryStack.stackPush();

               try {
                  ByteBuffer var3 = this.ghkPJKDyAj(var2, this.preparedRectangles);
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

   public void draw(DrawContext var1, qadKGVELvTAXwy var2) {
      this.beginFrame(var1);
      this.enqueue(var2);
      this.flush();
   }
}
