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

@dtp3NYrM8Z
@VaQXV
@esYAbDw
public final class EnCaYyUvCCYwiK implements AutoCloseable {
   public boolean paramsDirty;
   public static final int MAX_RECTANGLES = 512;
   public static final int FLOATS_PER_PARAM = 4;
   public DrawContext activeGraphics;
   public final List<rRSjBaW9jH3s> preparedRectangles = new ArrayList<>(128);
   public static final int UNIFORM_BYTES = 49152;
   public static final RenderPipeline RECTANGLE_PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(LvD4EGvSw("pipeline/rect_default"))
      .withVertexShader(LvD4EGvSw("ui/shared/rect_quad"))
      .withFragmentShader(LvD4EGvSw("ui/rect_default/rect_default"))
      .withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .withUniform("RectangleParamsArray", UniformType.UNIFORM_BUFFER)
      .build();
   public static final int PARAMS_PER_RECTANGLE = 6;
   public GpuBuffer paramsBuffer;
   public static volatile EnCaYyUvCCYwiK instance;

   public EnCaYyUvCCYwiK() {
      this.paramsDirty = true;
   }

   public void beginGuiFrame() {
      this.preparedRectangles.clear();
      this.paramsDirty = false;
   }

   public GpuBuffer iGCjyAw() {
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.prepareBuffers();
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.VHikZXYRWA();
      MemoryStack var1 = MemoryStack.stackPush();

      GpuBuffer var3;
      try {
         ByteBuffer var2 = this.wiDNhDJ(var1, this.preparedRectangles);
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_rect_default_params", 128, var2);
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

   public boolean isRectanglePipeline(RenderPipeline var1) {
      return var1 == RECTANGLE_PIPELINE;
   }

   public rRSjBaW9jH3s eoN8THunpj(rRSjBaW9jH3s var1) {
      float var2 = Math.max(0.0F, Math.min(var1.width(), var1.height()) * 0.5F);
      float var3 = vRIYTUy(var1.radiusTopLeft(), 0.0F, var2);
      float var4 = vRIYTUy(var1.radiusTopRight(), 0.0F, var2);
      float var5 = vRIYTUy(var1.radiusBottomRight(), 0.0F, var2);
      float var6 = vRIYTUy(var1.radiusBottomLeft(), 0.0F, var2);
      float var7 = Math.max(var1.smoothness(), 0.5F);
      return var3 == var1.radiusTopLeft()
            && var4 == var1.radiusTopRight()
            && var5 == var1.radiusBottomRight()
            && var6 == var1.radiusBottomLeft()
            && var7 == var1.smoothness()
         ? var1
         : new rRSjBaW9jH3s(
            var1.x,
            var1.y,
            var1.width(),
            var1.height(),
            var3,
            var4,
            var5,
            var6,
            var1.colorTopLeft(),
            var1.colorTopRight(),
            var1.colorBottomRight(),
            var1.colorBottomLeft(),
            var7
         );
   }

   public static Identifier LvD4EGvSw(String var0) {
      return Identifier.of("cataclysm", var0);
   }

   public static EnCaYyUvCCYwiK getInstance() {
      EnCaYyUvCCYwiK var0 = instance;
      if (var0 == null) {
         synchronized (EnCaYyUvCCYwiK.class) {
            var0 = instance;
            if (var0 == null) {
               var0 = new EnCaYyUvCCYwiK();
               instance = var0;
            }
         }
      }

      return var0;
   }

   public static void hwabOmzOS(ByteBuffer var0, int var1, int var2) {
      var0.putFloat(var1, (var2 >>> 16 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 4, (var2 >>> 8 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 8, (var2 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 12, (var2 >>> 24 & 0xFF) / 255.0F);
   }

   public void prepareBuffers() {
      if (!this.preparedRectangles.isEmpty() && this.paramsDirty) {
         GpuBuffer var1 = this.WABdkwN4();
         if (var1 != null) {
            try {
               MemoryStack var2 = MemoryStack.stackPush();

               try {
                  ByteBuffer var3 = this.wiDNhDJ(var2, this.preparedRectangles);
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

   public void enqueue(rRSjBaW9jH3s var1) {
      this.U5FDs1Skc8b(this.activeGraphics, var1);
   }

   public void bindParams(RenderPass var1) {
      if (var1 != null && !this.preparedRectangles.isEmpty()) {
         GpuBuffer var2 = this.iGCjyAw();
         if (var2 != null) {
            var1.setUniform("RectangleParamsArray", var2);
         }
      }
   }

   public static float vRIYTUy(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public void U5FDs1Skc8b(DrawContext var1, rRSjBaW9jH3s var2) {
      if (var1 != null && var2 != null && var2.visible()) {
         try {
            rRSjBaW9jH3s var3 = this.eoN8THunpj(var2);
            Matrix3x2f var4 = kGFfU7tSDUVk.pose(var1);
            ((GuiGraphicsExtractorAccessor)var1).cataclysm$getGuiRenderState().addSimpleElement(new NOJt02lvxCC6(var4, var3, xIowZV9SYX0UZEsris.current()));
         } catch (RuntimeException var5) {
         }
      }
   }

   public GpuBuffer WABdkwN4() {
      if (this.paramsBuffer != null && !this.paramsBuffer.isClosed() && this.paramsBuffer.size() >= 49152L) {
         return this.paramsBuffer;
      }

      this.VHikZXYRWA();

      try {
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_rect_default_params", 136, 49152L);
         return this.paramsBuffer;
      } catch (RuntimeException var2) {
         return null;
      }
   }

   public void draw(DrawContext var1, rRSjBaW9jH3s var2) {
      this.beginFrame(var1);
      this.enqueue(var2);
      this.flush();
   }

   public static void closeInstance() {
      EnCaYyUvCCYwiK var0 = instance;
      if (var0 != null) {
         var0.close();
         instance = null;
      }
   }

   public void VHikZXYRWA() {
      if (this.paramsBuffer != null) {
         this.paramsBuffer.close();
         this.paramsBuffer = null;
      }
   }

   public void beginFrame(DrawContext var1) {
      this.activeGraphics = var1;
   }

   public boolean reserve(rRSjBaW9jH3s var1) {
      if (this.preparedRectangles.size() == 512) {
         return false;
      }

      this.preparedRectangles.add(var1);
      this.paramsDirty = true;
      return true;
   }

   @Override
   public void close() {
      this.preparedRectangles.clear();
      this.activeGraphics = null;
      this.VHikZXYRWA();
   }

   public void flush() {
      this.activeGraphics = null;
   }

   public ByteBuffer wiDNhDJ(MemoryStack var1, List<rRSjBaW9jH3s> var2) {
      int var3 = Math.max(1, var2.size()) * 6 * 4 * 4;
      ByteBuffer var4 = var1.calloc(var3);

      for (int var5 = 0; var5 < var2.size(); var5++) {
         rRSjBaW9jH3s var6 = (rRSjBaW9jH3s)var2.get(var5);
         int var7 = var5 * 6 * 4 * 4;
         var4.putFloat(var7, var6.radiusTopLeft());
         var4.putFloat(var7 + 4, var6.radiusTopRight());
         var4.putFloat(var7 + 8, var6.radiusBottomRight());
         var4.putFloat(var7 + 12, var6.radiusBottomLeft());
         var4.putFloat(var7 + 16, var6.width());
         var4.putFloat(var7 + 20, var6.height());
         var4.putFloat(var7 + 24, var6.smoothness());
         var4.putFloat(var7 + 28, 0.0F);
         hwabOmzOS(var4, var7 + 32, var6.colorTopLeft());
         hwabOmzOS(var4, var7 + 48, var6.colorTopRight());
         hwabOmzOS(var4, var7 + 64, var6.colorBottomRight());
         hwabOmzOS(var4, var7 + 80, var6.colorBottomLeft());
      }

      var4.position(0);
      return var4;
   }
}
