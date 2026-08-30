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

@esYAbDw
@dtp3NYrM8Z
@SRt3sbY
public final class VuB8aDyBACmFVAD implements AutoCloseable {
   public static final int FLOATS_PER_PARAM = 4;
   public static final int MAX_OUTLINES = 512;
   public final List<cHjvutlevAVNxLYwVB> preparedOutlines = new ArrayList<>(128);
   public static final int PARAMS_PER_OUTLINE = 6;
   public static final int UNIFORM_BYTES = 49152;
   public GpuBuffer paramsBuffer;
   public boolean paramsDirty = true;
   public DrawContext activeGraphics;
   public static final RenderPipeline GLASS_OUTLINE_PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(kaNpSEgUE("pipeline/outline_glass"))
      .withVertexShader(kaNpSEgUE("ui/outline_glass/outline_glass"))
      .withFragmentShader(kaNpSEgUE("ui/outline_glass/outline_glass"))
      .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withSampler("Sampler0")
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .withUniform("GlassOutlineParamsArray", UniformType.UNIFORM_BUFFER)
      .withUniform("BlurRegion", UniformType.UNIFORM_BUFFER)
      .build();
   public static volatile VuB8aDyBACmFVAD instance;

   public VuB8aDyBACmFVAD() {
   }

   public static Identifier kaNpSEgUE(String var0) {
      return Identifier.of("cataclysm", var0);
   }

   public int reserve(cHjvutlevAVNxLYwVB var1) {
      int var2 = this.preparedOutlines.size();
      if (var2 == 512) {
         return -1;
      }

      this.preparedOutlines.add(var1);
      this.paramsDirty = true;
      return var2;
   }

   public boolean isGlassOutlinePipeline(RenderPipeline var1) {
      return var1 == GLASS_OUTLINE_PIPELINE;
   }

   public static VuB8aDyBACmFVAD getInstance() {
      VuB8aDyBACmFVAD var0 = instance;
      if (var0 == null) {
         synchronized (VuB8aDyBACmFVAD.class) {
            var0 = instance;
            if (var0 == null) {
               var0 = new VuB8aDyBACmFVAD();
               instance = var0;
            }
         }
      }

      return var0;
   }

   public void draw(DrawContext var1, cHjvutlevAVNxLYwVB var2) {
      this.beginFrame(var1);
      this.enqueue(var2);
      this.flush();
   }

   public void WvJUpX(DrawContext var1, cHjvutlevAVNxLYwVB var2) {
      if (var1 != null && var2 != null && var2.visible()) {
         try {
            cHjvutlevAVNxLYwVB var3 = this.DJiDZoRMJ(var2);
            Matrix3x2f var4 = kGFfU7tSDUVk.pose(var1);
            hWZ4KGkjnAsD.getInstance()
               .requestCapture(
                  var1,
                  new GKtZViVewNPta6(
                     var3.x,
                     var3.y,
                     var3.width(),
                     var3.height(),
                     var3.radiusTopLeft(),
                     var3.radiusTopRight(),
                     var3.radiusBottomRight(),
                     var3.radiusBottomLeft(),
                     1.0F,
                     30.0F,
                     ColorUtil.WHITE
                  )
               );
            ((GuiGraphicsExtractorAccessor)var1).cataclysm$getGuiRenderState().addSimpleElement(new cysOaKgbteNnp(var4, var3, xIowZV9SYX0UZEsris.current()));
         } catch (RuntimeException var5) {
         }
      }
   }

   public void prepareBuffers() {
      if (!this.preparedOutlines.isEmpty() && this.paramsDirty) {
         GpuBuffer var1 = this.lqCURHn();
         if (var1 != null) {
            try {
               MemoryStack var2 = MemoryStack.stackPush();

               try {
                  ByteBuffer var3 = this.BY1KqpMO(var2, this.preparedOutlines);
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

   public void beginGuiFrame() {
      this.preparedOutlines.clear();
      this.paramsDirty = false;
   }

   public void flush() {
      this.activeGraphics = null;
   }

   public GpuBuffer oPoLJBWf() {
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.prepareBuffers();
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.ChJ2cbPj();
      MemoryStack var1 = MemoryStack.stackPush();

      GpuBuffer var3;
      try {
         ByteBuffer var2 = this.BY1KqpMO(var1, this.preparedOutlines);
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_outline_glass_params", 128, var2);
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

   public static void closeInstance() {
      VuB8aDyBACmFVAD var0 = instance;
      if (var0 != null) {
         var0.close();
         instance = null;
      }
   }

   public static float t7UtbO7Ua(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public void beginFrame(DrawContext var1) {
      this.activeGraphics = var1;
   }

   public GpuBuffer lqCURHn() {
      if (this.paramsBuffer != null && !this.paramsBuffer.isClosed() && this.paramsBuffer.size() >= 49152L) {
         return this.paramsBuffer;
      }

      this.ChJ2cbPj();

      try {
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_outline_glass_params", 136, 49152L);
         return this.paramsBuffer;
      } catch (RuntimeException var2) {
         return null;
      }
   }

   public void enqueue(cHjvutlevAVNxLYwVB var1) {
      this.WvJUpX(this.activeGraphics, var1);
   }

   public ByteBuffer BY1KqpMO(MemoryStack var1, List<cHjvutlevAVNxLYwVB> var2) {
      int var3 = Math.max(1, var2.size()) * 6 * 4 * 4;
      ByteBuffer var4 = var1.calloc(var3);

      for (int var5 = 0; var5 < var2.size(); var5++) {
         cHjvutlevAVNxLYwVB var6 = (cHjvutlevAVNxLYwVB)var2.get(var5);
         int var7 = var5 * 6 * 4 * 4;
         var4.putFloat(var7, var6.radiusTopLeft());
         var4.putFloat(var7 + 4, var6.radiusTopRight());
         var4.putFloat(var7 + 8, var6.radiusBottomRight());
         var4.putFloat(var7 + 12, var6.radiusBottomLeft());
         var4.putFloat(var7 + 16, var6.width());
         var4.putFloat(var7 + 20, var6.height());
         var4.putFloat(var7 + 24, var6.thickness());
         var4.putFloat(var7 + 28, var6.smoothness());
         var4.putFloat(var7 + 32, var6.globalAlpha());
         var4.putFloat(var7 + 36, var6.fresnelPower());
         var4.putFloat(var7 + 40, var6.baseAlpha());
         var4.putFloat(var7 + 44, var6.fresnelMix());
         lNhwVIdYA8Q(var4, var7 + 48, var6.fresnelColor());
         var4.putFloat(var7 + 64, var6.fresnelInvert() ? 1.0F : 0.0F);
         var4.putFloat(var7 + 68, var6.distortStrength());
         var4.putFloat(var7 + 72, var6.z);
         var4.putFloat(var7 + 76, Math.max(var6.squirt(), 0.001F));
         lNhwVIdYA8Q(var4, var7 + 80, var6.color());
      }

      var4.position(0);
      return var4;
   }

   public static void lNhwVIdYA8Q(ByteBuffer var0, int var1, int var2) {
      var0.putFloat(var1, (var2 >>> 16 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 4, (var2 >>> 8 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 8, (var2 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 12, (var2 >>> 24 & 0xFF) / 255.0F);
   }

   @Override
   public void close() {
      this.preparedOutlines.clear();
      this.activeGraphics = null;
      this.ChJ2cbPj();
   }

   public void bindParams(RenderPass var1) {
      if (var1 != null && !this.preparedOutlines.isEmpty()) {
         GpuBuffer var2 = this.oPoLJBWf();
         if (var2 != null) {
            var1.setUniform("GlassOutlineParamsArray", var2);
         }

         hWZ4KGkjnAsD.getInstance().bindBlurRegion(var1);
      }
   }

   public cHjvutlevAVNxLYwVB DJiDZoRMJ(cHjvutlevAVNxLYwVB var1) {
      float var2 = Math.max(0.0F, Math.min(var1.width(), var1.height()) * 0.5F);
      float var3 = Math.max(0.0F, Math.min(var1.width(), var1.height()) * 0.5F);
      float var4 = t7UtbO7Ua(var1.radiusTopLeft(), 0.0F, var2);
      float var5 = t7UtbO7Ua(var1.radiusTopRight(), 0.0F, var2);
      float var6 = t7UtbO7Ua(var1.radiusBottomRight(), 0.0F, var2);
      float var7 = t7UtbO7Ua(var1.radiusBottomLeft(), 0.0F, var2);
      float var8 = t7UtbO7Ua(var1.thickness(), 0.0F, var3);
      float var9 = t7UtbO7Ua(var1.globalAlpha(), 0.0F, 1.0F);
      float var10 = Math.max(var1.fresnelPower(), 0.001F);
      float var11 = t7UtbO7Ua(var1.baseAlpha(), 0.0F, 1.0F);
      float var12 = t7UtbO7Ua(var1.fresnelMix(), 0.0F, 1.0F);
      float var13 = Math.max(var1.squirt(), 0.001F);
      float var14 = Math.max(var1.smoothness(), 0.5F);
      return var4 == var1.radiusTopLeft()
            && var5 == var1.radiusTopRight()
            && var6 == var1.radiusBottomRight()
            && var7 == var1.radiusBottomLeft()
            && var8 == var1.thickness()
            && var9 == var1.globalAlpha()
            && var10 == var1.fresnelPower()
            && var11 == var1.baseAlpha()
            && var12 == var1.fresnelMix()
            && var13 == var1.squirt()
            && var14 == var1.smoothness()
         ? var1
         : new cHjvutlevAVNxLYwVB(
            var1.x,
            var1.y,
            var1.width(),
            var1.height(),
            var4,
            var5,
            var6,
            var7,
            var8,
            var1.color(),
            var9,
            var10,
            var1.fresnelColor(),
            var11,
            var1.fresnelInvert(),
            var12,
            var1.distortStrength(),
            var13,
            var14,
            var1.z
         );
   }

   public void ChJ2cbPj() {
      if (this.paramsBuffer != null) {
         this.paramsBuffer.close();
         this.paramsBuffer = null;
      }
   }
}
