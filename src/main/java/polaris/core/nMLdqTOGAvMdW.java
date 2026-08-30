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
@VaQXV
public final class nMLdqTOGAvMdW implements AutoCloseable {
   public DrawContext activeGraphics;
   public boolean paramsDirty;
   public static final int PARAMS_PER_GLASS = 5;
   public static final RenderPipeline GLASS_PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(fRkHsMpDo4j("pipeline/glass"))
      .withVertexShader(fRkHsMpDo4j("ui/glass/glass"))
      .withFragmentShader(fRkHsMpDo4j("ui/glass/glass"))
      .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withSampler("Sampler0")
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .withUniform("GlassParamsArray", UniformType.UNIFORM_BUFFER)
      .withUniform("BlurRegion", UniformType.UNIFORM_BUFFER)
      .build();
   public static final int UNIFORM_BYTES = 40960;
   public static final int MAX_GLASSES = 512;
   public static volatile nMLdqTOGAvMdW instance;
   public static final int FLOATS_PER_PARAM = 4;
   public GpuBuffer paramsBuffer;
   public final List<CLEwIgl3PLJr> preparedGlasses = new ArrayList<>(64);

   public nMLdqTOGAvMdW() {
      this.paramsDirty = true;
   }

   public void beginFrame(DrawContext var1) {
      this.activeGraphics = var1;
   }

   public static void closeInstance() {
      nMLdqTOGAvMdW var0 = instance;
      if (var0 != null) {
         var0.close();
         instance = null;
      }
   }

   @Override
   public void close() {
      this.preparedGlasses.clear();
      this.activeGraphics = null;
      this.AUOUodM();
   }

   public void UFJMtGYsY(DrawContext var1, CLEwIgl3PLJr var2) {
      if (var1 != null && var2 != null && var2.visible()) {
         try {
            CLEwIgl3PLJr var3 = this.yBDF1xn5g(var2);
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
            ((GuiGraphicsExtractorAccessor)var1).cataclysm$getGuiRenderState().addSimpleElement(new vw8V0A5E1eDt3G(var4, var3, xIowZV9SYX0UZEsris.current()));
         } catch (RuntimeException var5) {
         }
      }
   }

   public int reserve(CLEwIgl3PLJr var1) {
      int var2 = this.preparedGlasses.size();
      if (var2 == 512) {
         return -1;
      }

      this.preparedGlasses.add(var1);
      this.paramsDirty = true;
      return var2;
   }

   public void prepareBuffers() {
      if (!this.preparedGlasses.isEmpty() && this.paramsDirty) {
         GpuBuffer var1 = this.kMvZhidbIyt();
         if (var1 != null) {
            try {
               MemoryStack var2 = MemoryStack.stackPush();

               try {
                  ByteBuffer var3 = this.eIRJwJh(var2, this.preparedGlasses);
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

   public boolean isGlassPipeline(RenderPipeline var1) {
      return var1 == GLASS_PIPELINE;
   }

   public GpuBuffer kMvZhidbIyt() {
      if (this.paramsBuffer != null && !this.paramsBuffer.isClosed() && this.paramsBuffer.size() >= 40960L) {
         return this.paramsBuffer;
      }

      this.AUOUodM();

      try {
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_glass_params", 136, 40960L);
         return this.paramsBuffer;
      } catch (RuntimeException var2) {
         return null;
      }
   }

   public static void EcLQhb(ByteBuffer var0, int var1, int var2) {
      var0.putFloat(var1, (var2 >>> 16 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 4, (var2 >>> 8 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 8, (var2 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 12, (var2 >>> 24 & 0xFF) / 255.0F);
   }

   public static nMLdqTOGAvMdW getInstance() {
      nMLdqTOGAvMdW var0 = instance;
      if (var0 == null) {
         synchronized (nMLdqTOGAvMdW.class) {
            var0 = instance;
            if (var0 == null) {
               var0 = new nMLdqTOGAvMdW();
               instance = var0;
            }
         }
      }

      return var0;
   }

   public static Identifier fRkHsMpDo4j(String var0) {
      return Identifier.of("cataclysm", var0);
   }

   public GpuBuffer XqY9Nmo() {
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.prepareBuffers();
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.AUOUodM();
      MemoryStack var1 = MemoryStack.stackPush();

      GpuBuffer var3;
      try {
         ByteBuffer var2 = this.eIRJwJh(var1, this.preparedGlasses);
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_glass_params", 128, var2);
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
      this.preparedGlasses.clear();
      this.paramsDirty = false;
   }

   public void AUOUodM() {
      if (this.paramsBuffer != null) {
         this.paramsBuffer.close();
         this.paramsBuffer = null;
      }
   }

   public CLEwIgl3PLJr yBDF1xn5g(CLEwIgl3PLJr var1) {
      float var2 = Math.max(0.0F, Math.min(var1.width(), var1.height()) * 0.5F);
      float var3 = Tqg4CIzI4j(var1.radiusTopLeft(), 0.0F, var2);
      float var4 = Tqg4CIzI4j(var1.radiusTopRight(), 0.0F, var2);
      float var5 = Tqg4CIzI4j(var1.radiusBottomRight(), 0.0F, var2);
      float var6 = Tqg4CIzI4j(var1.radiusBottomLeft(), 0.0F, var2);
      float var7 = Tqg4CIzI4j(var1.globalAlpha(), 0.0F, 1.0F);
      float var8 = Math.max(var1.fresnelPower(), 0.001F);
      float var9 = Tqg4CIzI4j(var1.baseAlpha(), 0.0F, 1.0F);
      float var10 = Tqg4CIzI4j(var1.fresnelMix(), 0.0F, 1.0F);
      float var11 = Math.max(var1.squirt(), 0.001F);
      return var3 == var1.radiusTopLeft()
            && var4 == var1.radiusTopRight()
            && var5 == var1.radiusBottomRight()
            && var6 == var1.radiusBottomLeft()
            && var7 == var1.globalAlpha()
            && var8 == var1.fresnelPower()
            && var9 == var1.baseAlpha()
            && var10 == var1.fresnelMix()
            && var11 == var1.squirt()
         ? var1
         : new CLEwIgl3PLJr(
            var1.x,
            var1.y,
            var1.width(),
            var1.height(),
            var3,
            var4,
            var5,
            var6,
            var1.color(),
            var7,
            var8,
            var1.fresnelColor(),
            var9,
            var1.fresnelInvert(),
            var10,
            var1.distortStrength(),
            var11,
            var1.z
         );
   }

   public ByteBuffer eIRJwJh(MemoryStack var1, List<CLEwIgl3PLJr> var2) {
      int var3 = Math.max(1, var2.size()) * 5 * 4 * 4;
      ByteBuffer var4 = var1.calloc(var3);

      for (int var5 = 0; var5 < var2.size(); var5++) {
         CLEwIgl3PLJr var6 = (CLEwIgl3PLJr)var2.get(var5);
         int var7 = var5 * 5 * 4 * 4;
         var4.putFloat(var7, var6.radiusTopLeft());
         var4.putFloat(var7 + 4, var6.radiusTopRight());
         var4.putFloat(var7 + 8, var6.radiusBottomRight());
         var4.putFloat(var7 + 12, var6.radiusBottomLeft());
         var4.putFloat(var7 + 16, var6.width());
         var4.putFloat(var7 + 20, var6.height());
         var4.putFloat(var7 + 24, 0.5F);
         var4.putFloat(var7 + 28, Math.max(var6.squirt(), 0.001F));
         var4.putFloat(var7 + 32, var6.globalAlpha());
         var4.putFloat(var7 + 36, var6.fresnelPower());
         var4.putFloat(var7 + 40, var6.baseAlpha());
         var4.putFloat(var7 + 44, var6.fresnelMix());
         EcLQhb(var4, var7 + 48, var6.fresnelColor());
         var4.putFloat(var7 + 64, var6.fresnelInvert() ? 1.0F : 0.0F);
         var4.putFloat(var7 + 68, var6.distortStrength());
         var4.putFloat(var7 + 72, var6.z);
         var4.putFloat(var7 + 76, 0.0F);
      }

      var4.position(0);
      return var4;
   }

   public void flush() {
      this.activeGraphics = null;
   }

   public static float Tqg4CIzI4j(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public void enqueue(CLEwIgl3PLJr var1) {
      this.UFJMtGYsY(this.activeGraphics, var1);
   }

   public void bindParams(RenderPass var1) {
      if (var1 != null && !this.preparedGlasses.isEmpty()) {
         GpuBuffer var2 = this.XqY9Nmo();
         if (var2 != null) {
            var1.setUniform("GlassParamsArray", var2);
         }

         hWZ4KGkjnAsD.getInstance().bindBlurRegion(var1);
      }
   }

   public void draw(DrawContext var1, CLEwIgl3PLJr var2) {
      this.beginFrame(var1);
      this.enqueue(var2);
      this.flush();
   }
}
