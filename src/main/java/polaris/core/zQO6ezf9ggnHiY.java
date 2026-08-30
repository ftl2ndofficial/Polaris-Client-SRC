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
@VaQXV
@Ml5nP
@esYAbDw
@dtp3NYrM8Z
public final class zQO6ezf9ggnHiY implements AutoCloseable {
   public static volatile zQO6ezf9ggnHiY instance;
   public static final int PARAMS_PER_RIPPLE = 5;
   public DrawContext activeGraphics;
   public static final int MAX_RIPPLES = 512;
   public static final int UNIFORM_BYTES = 40960;
   public boolean paramsDirty;
   public GpuBuffer paramsBuffer;
   public static final RenderPipeline RIPPLE_PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(qrlfwci("pipeline/ripple"))
      .withVertexShader(qrlfwci("ui/ripple/ripple"))
      .withFragmentShader(qrlfwci("ui/ripple/ripple"))
      .withVertexFormat(VertexFormats.POSITION_TEXTURE, DrawMode.QUADS)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .withUniform("RippleParamsArray", UniformType.UNIFORM_BUFFER)
      .build();
   public static final int FLOATS_PER_PARAM = 4;
   public final List<E4UobSXBPlTddH> preparedRipples = new ArrayList<>(128);

   public zQO6ezf9ggnHiY() {
      this.paramsDirty = true;
   }

   public void hJGXrT6Qx() {
      if (this.paramsBuffer != null) {
         this.paramsBuffer.close();
         this.paramsBuffer = null;
      }
   }

   public void flush() {
      this.activeGraphics = null;
   }

   public static void closeInstance() {
      zQO6ezf9ggnHiY var0 = instance;
      if (var0 != null) {
         var0.close();
         instance = null;
      }
   }

   public void beginGuiFrame() {
      this.preparedRipples.clear();
      this.paramsDirty = false;
   }

   public void bindParams(RenderPass var1) {
      if (var1 != null && !this.preparedRipples.isEmpty()) {
         GpuBuffer var2 = this.QBYQuZ0Edwr3();
         if (var2 != null) {
            var1.setUniform("RippleParamsArray", var2);
         }
      }
   }

   public void qx08uh6wp(DrawContext var1, E4UobSXBPlTddH var2) {
      if (var1 != null && var2 != null && var2.visible()) {
         try {
            Matrix3x2f var3 = kGFfU7tSDUVk.pose(var1);
            ((GuiGraphicsExtractorAccessor)var1).cataclysm$getGuiRenderState().addSimpleElement(new Cyi2qfEKNLjxgG(var3, var2, xIowZV9SYX0UZEsris.current()));
         } catch (RuntimeException var4) {
         }
      }
   }

   public void beginFrame(DrawContext var1) {
      this.activeGraphics = var1;
   }

   public boolean reserve(E4UobSXBPlTddH var1) {
      if (this.preparedRipples.size() == 512) {
         return false;
      }

      this.preparedRipples.add(var1);
      this.paramsDirty = true;
      return true;
   }

   public GpuBuffer QBYQuZ0Edwr3() {
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.prepareBuffers();
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.hJGXrT6Qx();
      MemoryStack var1 = MemoryStack.stackPush();

      GpuBuffer var3;
      try {
         ByteBuffer var2 = this.MBDJYo(var1, this.preparedRipples);
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_ripple_params", 128, var2);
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

   public static void HkMzqtO(ByteBuffer var0, int var1, int var2) {
      var0.putFloat(var1, (var2 >>> 16 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 4, (var2 >>> 8 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 8, (var2 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 12, (var2 >>> 24 & 0xFF) / 255.0F);
   }

   public void prepareBuffers() {
      if (!this.preparedRipples.isEmpty() && this.paramsDirty) {
         GpuBuffer var1 = this.BsBcfnydFFfp();
         if (var1 != null) {
            try {
               MemoryStack var2 = MemoryStack.stackPush();

               try {
                  ByteBuffer var3 = this.MBDJYo(var2, this.preparedRipples);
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

   public static zQO6ezf9ggnHiY getInstance() {
      zQO6ezf9ggnHiY var0 = instance;
      if (var0 == null) {
         synchronized (zQO6ezf9ggnHiY.class) {
            var0 = instance;
            if (var0 == null) {
               var0 = new zQO6ezf9ggnHiY();
               instance = var0;
            }
         }
      }

      return var0;
   }

   public ByteBuffer MBDJYo(MemoryStack var1, List<E4UobSXBPlTddH> var2) {
      int var3 = Math.max(1, var2.size()) * 5 * 4 * 4;
      ByteBuffer var4 = var1.calloc(var3);

      for (int var5 = 0; var5 < var2.size(); var5++) {
         E4UobSXBPlTddH var6 = (E4UobSXBPlTddH)var2.get(var5);
         int var7 = var5 * 5 * 4 * 4;
         var4.putFloat(var7, var6.radiusTopLeft());
         var4.putFloat(var7 + 4, var6.radiusTopRight());
         var4.putFloat(var7 + 8, var6.radiusBottomRight());
         var4.putFloat(var7 + 12, var6.radiusBottomLeft());
         var4.putFloat(var7 + 16, var6.width());
         var4.putFloat(var7 + 20, var6.height());
         var4.putFloat(var7 + 24, var6.smoothness());
         var4.putFloat(var7 + 28, var6.isTextured() ? 1.0F : 0.0F);
         var4.putFloat(var7 + 32, var6.centerX());
         var4.putFloat(var7 + 36, var6.centerY());
         var4.putFloat(var7 + 40, var6.rippleRadius());
         var4.putFloat(var7 + 44, var6.rippleSmoothness());
         HkMzqtO(var4, var7 + 48, var6.sourceColor());
         HkMzqtO(var4, var7 + 64, var6.targetColor());
      }

      var4.position(0);
      return var4;
   }

   @Override
   public void close() {
      this.preparedRipples.clear();
      this.activeGraphics = null;
      this.hJGXrT6Qx();
   }

   public boolean isRipplePipeline(RenderPipeline var1) {
      return var1 == RIPPLE_PIPELINE;
   }

   public GpuBuffer BsBcfnydFFfp() {
      if (this.paramsBuffer != null && !this.paramsBuffer.isClosed() && this.paramsBuffer.size() >= 40960L) {
         return this.paramsBuffer;
      }

      this.hJGXrT6Qx();

      try {
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_ripple_params", 136, 40960L);
         return this.paramsBuffer;
      } catch (RuntimeException var2) {
         return null;
      }
   }

   public static Identifier qrlfwci(String var0) {
      return Identifier.of("cataclysm", var0);
   }

   public void enqueue(E4UobSXBPlTddH var1) {
      this.qx08uh6wp(this.activeGraphics, var1);
   }
}
