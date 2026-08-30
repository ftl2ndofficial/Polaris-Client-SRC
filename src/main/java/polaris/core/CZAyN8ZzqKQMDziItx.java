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

@SRt3sbY
@dtp3NYrM8Z
@Ml5nP
@esYAbDw
public final class CZAyN8ZzqKQMDziItx implements AutoCloseable {
   public static final int FLOATS_PER_PARAM = 4;
   public GpuBuffer paramsBuffer;
   public boolean paramsDirty;
   public final List<Ab3oKJKaoSsT4LuT> preparedZippy = new ArrayList<>(32);
   public static final int MAX_ZIPPY = 256;
   public DrawContext activeGraphics;
   public static volatile CZAyN8ZzqKQMDziItx instance;
   public static final int PARAMS_PER_ZIPPY = 3;
   public static final RenderPipeline ZIPPY_PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(bQSAcBs4yxk("pipeline/zippy"))
      .withVertexShader(bQSAcBs4yxk("ui/shared/halftone_zippy"))
      .withFragmentShader(bQSAcBs4yxk("ui/zippy/zippy"))
      .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .withUniform("ZippyParamsArray", UniformType.UNIFORM_BUFFER)
      .build();
   public static final int UNIFORM_BYTES = 12288;

   public CZAyN8ZzqKQMDziItx() {
      this.paramsDirty = true;
   }

   public static Identifier bQSAcBs4yxk(String var0) {
      return Identifier.of("cataclysm", var0);
   }

   @Override
   public void close() {
      this.preparedZippy.clear();
      this.activeGraphics = null;
      this.ywUOciOTQN6();
   }

   public Ab3oKJKaoSsT4LuT yCZdgprA9JO(Ab3oKJKaoSsT4LuT var1) {
      float var2 = Math.max(0.0F, Math.min(var1.width(), var1.height()) * 0.5F);
      float var3 = xhySb6(var1.radiusTopLeft(), 0.0F, var2);
      float var4 = xhySb6(var1.radiusTopRight(), 0.0F, var2);
      float var5 = xhySb6(var1.radiusBottomRight(), 0.0F, var2);
      float var6 = xhySb6(var1.radiusBottomLeft(), 0.0F, var2);
      float var7 = Math.max(var1.smoothness(), 0.5F);
      return var3 == var1.radiusTopLeft()
            && var4 == var1.radiusTopRight()
            && var5 == var1.radiusBottomRight()
            && var6 == var1.radiusBottomLeft()
            && var7 == var1.smoothness()
         ? var1
         : new Ab3oKJKaoSsT4LuT(var1.x, var1.y, var1.width(), var1.height(), var3, var4, var5, var6, var1.color(), var7, var1.timeOffset());
   }

   public void enqueue(Ab3oKJKaoSsT4LuT var1) {
      this.tE5hb3ZU(this.activeGraphics, var1);
   }

   public void ywUOciOTQN6() {
      if (this.paramsBuffer != null) {
         this.paramsBuffer.close();
         this.paramsBuffer = null;
      }
   }

   public GpuBuffer fdm3wSz() {
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.prepareBuffers();
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.ywUOciOTQN6();
      MemoryStack var1 = MemoryStack.stackPush();

      GpuBuffer var3;
      try {
         ByteBuffer var2 = this.l2P6oCKOW(var1, this.preparedZippy);
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_zippy_params", 128, var2);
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

   public void beginGuiFrame() {
      this.preparedZippy.clear();
      this.paramsDirty = false;
   }

   public static float xhySb6(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public static CZAyN8ZzqKQMDziItx getInstance() {
      CZAyN8ZzqKQMDziItx var0 = instance;
      if (var0 == null) {
         synchronized (CZAyN8ZzqKQMDziItx.class) {
            var0 = instance;
            if (var0 == null) {
               var0 = new CZAyN8ZzqKQMDziItx();
               instance = var0;
            }
         }
      }

      return var0;
   }

   public void tE5hb3ZU(DrawContext var1, Ab3oKJKaoSsT4LuT var2) {
      if (var1 != null && var2 != null && var2.visible()) {
         try {
            Ab3oKJKaoSsT4LuT var3 = this.yCZdgprA9JO(var2);
            Matrix3x2f var4 = kGFfU7tSDUVk.pose(var1);
            ((GuiGraphicsExtractorAccessor)var1).cataclysm$getGuiRenderState().addSimpleElement(new HG6STbNdiJSjlPFK(var4, var3, xIowZV9SYX0UZEsris.current()));
         } catch (RuntimeException var5) {
         }
      }
   }

   public void draw(DrawContext var1, Ab3oKJKaoSsT4LuT var2) {
      this.beginFrame(var1);
      this.enqueue(var2);
      this.flush();
   }

   public void prepareBuffers() {
      if (!this.preparedZippy.isEmpty() && this.paramsDirty) {
         GpuBuffer var1 = this.chskEWlUjl();
         if (var1 != null) {
            try {
               MemoryStack var2 = MemoryStack.stackPush();

               try {
                  ByteBuffer var3 = this.l2P6oCKOW(var2, this.preparedZippy);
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

   public static void closeInstance() {
      CZAyN8ZzqKQMDziItx var0 = instance;
      if (var0 != null) {
         var0.close();
         instance = null;
      }
   }

   public boolean isZippyPipeline(RenderPipeline var1) {
      return var1 == ZIPPY_PIPELINE;
   }

   public int reserve(Ab3oKJKaoSsT4LuT var1) {
      int var2 = this.preparedZippy.size();
      if (var2 == 256) {
         return -1;
      }

      this.preparedZippy.add(var1);
      this.paramsDirty = true;
      return var2;
   }

   public GpuBuffer chskEWlUjl() {
      if (this.paramsBuffer != null && !this.paramsBuffer.isClosed() && this.paramsBuffer.size() >= 12288L) {
         return this.paramsBuffer;
      }

      this.ywUOciOTQN6();

      try {
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_zippy_params", 136, 12288L);
         return this.paramsBuffer;
      } catch (RuntimeException var2) {
         return null;
      }
   }

   public static void vKghwDdaXS(ByteBuffer var0, int var1, int var2) {
      var0.putFloat(var1, (var2 >>> 16 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 4, (var2 >>> 8 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 8, (var2 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 12, (var2 >>> 24 & 0xFF) / 255.0F);
   }

   public ByteBuffer l2P6oCKOW(MemoryStack var1, List<Ab3oKJKaoSsT4LuT> var2) {
      int var3 = Math.max(1, var2.size()) * 3 * 4 * 4;
      ByteBuffer var4 = var1.calloc(var3);
      float var5 = (float)(System.currentTimeMillis() % 120000L) / 1000.0F;

      for (int var6 = 0; var6 < var2.size(); var6++) {
         Ab3oKJKaoSsT4LuT var7 = (Ab3oKJKaoSsT4LuT)var2.get(var6);
         int var8 = var6 * 3 * 4 * 4;
         var4.putFloat(var8, var7.radiusTopLeft());
         var4.putFloat(var8 + 4, var7.radiusTopRight());
         var4.putFloat(var8 + 8, var7.radiusBottomRight());
         var4.putFloat(var8 + 12, var7.radiusBottomLeft());
         var4.putFloat(var8 + 16, var7.width());
         var4.putFloat(var8 + 20, var7.height());
         var4.putFloat(var8 + 24, var7.smoothness());
         var4.putFloat(var8 + 28, var5 + var7.timeOffset());
         vKghwDdaXS(var4, var8 + 32, var7.color());
      }

      var4.position(0);
      return var4;
   }

   public void beginFrame(DrawContext var1) {
      this.activeGraphics = var1;
   }

   public void bindParams(RenderPass var1) {
      if (var1 != null && !this.preparedZippy.isEmpty()) {
         GpuBuffer var2 = this.fdm3wSz();
         if (var2 != null) {
            var1.setUniform("ZippyParamsArray", var2);
         }
      }
   }

   public void flush() {
      this.activeGraphics = null;
   }
}
