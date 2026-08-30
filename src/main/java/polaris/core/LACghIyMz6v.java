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
@VaQXV
public final class LACghIyMz6v implements AutoCloseable {
   public final List<ydTCNobvCE> preparedOutlines = new ArrayList<>(128);
   public GpuBuffer paramsBuffer;
   public static final RenderPipeline OUTLINE_PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(cew6VVKWb("pipeline/outline_default"))
      .withVertexShader(cew6VVKWb("ui/shared/outline_quad"))
      .withFragmentShader(cew6VVKWb("ui/outline_default/outline_default"))
      .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .withUniform("OutlineParamsArray", UniformType.UNIFORM_BUFFER)
      .build();
   public static final int FLOATS_PER_PARAM = 4;
   public DrawContext activeGraphics;
   public static final int UNIFORM_BYTES = 49152;
   public static final int MAX_OUTLINES = 512;
   public static volatile LACghIyMz6v instance;
   public boolean paramsDirty = true;
   public static final int PARAMS_PER_OUTLINE = 6;

   public LACghIyMz6v() {
   }

   public void bindParams(RenderPass var1) {
      if (var1 != null && !this.preparedOutlines.isEmpty()) {
         GpuBuffer var2 = this.QM5MiitCG();
         if (var2 != null) {
            var1.setUniform("OutlineParamsArray", var2);
         }
      }
   }

   @Override
   public void close() {
      this.preparedOutlines.clear();
      this.activeGraphics = null;
      this.Mdbx17mT();
   }

   public int reserve(ydTCNobvCE var1) {
      int var2 = this.preparedOutlines.size();
      if (var2 == 512) {
         return -1;
      }

      this.preparedOutlines.add(var1);
      this.paramsDirty = true;
      return var2;
   }

   public void beginGuiFrame() {
      this.preparedOutlines.clear();
      this.paramsDirty = false;
   }

   public void prepareBuffers() {
      if (!this.preparedOutlines.isEmpty() && this.paramsDirty) {
         GpuBuffer var1 = this.r6PdaDxU();
         if (var1 != null) {
            try {
               MemoryStack var2 = MemoryStack.stackPush();

               try {
                  ByteBuffer var3 = this.LTsoFHDCEp(var2, this.preparedOutlines);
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

   public static Identifier cew6VVKWb(String var0) {
      return Identifier.of("cataclysm", var0);
   }

   public GpuBuffer r6PdaDxU() {
      if (this.paramsBuffer != null && !this.paramsBuffer.isClosed() && this.paramsBuffer.size() >= 49152L) {
         return this.paramsBuffer;
      }

      this.Mdbx17mT();

      try {
         this.paramsBuffer = RenderSystem.getDevice()
            .createBuffer(() -> "cataclysm_outline_default_params", 136, 49152L);
         return this.paramsBuffer;
      } catch (RuntimeException var2) {
         return null;
      }
   }

   public static void closeInstance() {
      LACghIyMz6v var0 = instance;
      if (var0 != null) {
         var0.close();
         instance = null;
      }
   }

   public static void TPWJ3Ce(ByteBuffer var0, int var1, int var2) {
      var0.putFloat(var1, (var2 >>> 16 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 4, (var2 >>> 8 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 8, (var2 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 12, (var2 >>> 24 & 0xFF) / 255.0F);
   }

   public static float WSTxPH(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public void enqueue(ydTCNobvCE var1) {
      this.YZ0JJ7(this.activeGraphics, var1);
   }

   public void flush() {
      this.activeGraphics = null;
   }

   public GpuBuffer QM5MiitCG() {
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.prepareBuffers();
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.Mdbx17mT();
      MemoryStack var1 = MemoryStack.stackPush();

      GpuBuffer var3;
      try {
         ByteBuffer var2 = this.LTsoFHDCEp(var1, this.preparedOutlines);
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_outline_default_params", 128, var2);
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

   public ByteBuffer LTsoFHDCEp(MemoryStack var1, List<ydTCNobvCE> var2) {
      int var3 = Math.max(1, var2.size()) * 6 * 4 * 4;
      ByteBuffer var4 = var1.calloc(var3);

      for (int var5 = 0; var5 < var2.size(); var5++) {
         ydTCNobvCE var6 = (ydTCNobvCE)var2.get(var5);
         int var7 = var5 * 6 * 4 * 4;
         var4.putFloat(var7, var6.radiusTopLeft());
         var4.putFloat(var7 + 4, var6.radiusTopRight());
         var4.putFloat(var7 + 8, var6.radiusBottomRight());
         var4.putFloat(var7 + 12, var6.radiusBottomLeft());
         var4.putFloat(var7 + 16, var6.width());
         var4.putFloat(var7 + 20, var6.height());
         var4.putFloat(var7 + 24, var6.thickness());
         var4.putFloat(var7 + 28, var6.smoothness());
         TPWJ3Ce(var4, var7 + 32, var6.colorTopLeft());
         TPWJ3Ce(var4, var7 + 48, var6.colorTopRight());
         TPWJ3Ce(var4, var7 + 64, var6.colorBottomRight());
         TPWJ3Ce(var4, var7 + 80, var6.colorBottomLeft());
      }

      var4.position(0);
      return var4;
   }

   public void Mdbx17mT() {
      if (this.paramsBuffer != null) {
         this.paramsBuffer.close();
         this.paramsBuffer = null;
      }
   }

   public void YZ0JJ7(DrawContext var1, ydTCNobvCE var2) {
      if (var1 != null && var2 != null && var2.visible()) {
         try {
            ydTCNobvCE var3 = this.dPqzZwyPBGEj(var2);
            Matrix3x2f var4 = kGFfU7tSDUVk.pose(var1);
            ((GuiGraphicsExtractorAccessor)var1).cataclysm$getGuiRenderState().addSimpleElement(new mZEltlc3uajMw(var4, var3, xIowZV9SYX0UZEsris.current()));
         } catch (RuntimeException var5) {
         }
      }
   }

   public void draw(DrawContext var1, ydTCNobvCE var2) {
      this.beginFrame(var1);
      this.enqueue(var2);
      this.flush();
   }

   public static LACghIyMz6v getInstance() {
      LACghIyMz6v var0 = instance;
      if (var0 == null) {
         synchronized (LACghIyMz6v.class) {
            var0 = instance;
            if (var0 == null) {
               var0 = new LACghIyMz6v();
               instance = var0;
            }
         }
      }

      return var0;
   }

   public void beginFrame(DrawContext var1) {
      this.activeGraphics = var1;
   }

   public boolean isOutlinePipeline(RenderPipeline var1) {
      return var1 == OUTLINE_PIPELINE;
   }

   public ydTCNobvCE dPqzZwyPBGEj(ydTCNobvCE var1) {
      float var2 = Math.max(0.0F, Math.min(var1.width(), var1.height()) * 0.5F);
      float var3 = Math.max(0.0F, Math.min(var1.width(), var1.height()) * 0.5F);
      float var4 = WSTxPH(var1.radiusTopLeft(), 0.0F, var2);
      float var5 = WSTxPH(var1.radiusTopRight(), 0.0F, var2);
      float var6 = WSTxPH(var1.radiusBottomRight(), 0.0F, var2);
      float var7 = WSTxPH(var1.radiusBottomLeft(), 0.0F, var2);
      float var8 = WSTxPH(var1.thickness(), 0.0F, var3);
      float var9 = Math.max(var1.smoothness(), 0.5F);
      return var4 == var1.radiusTopLeft()
            && var5 == var1.radiusTopRight()
            && var6 == var1.radiusBottomRight()
            && var7 == var1.radiusBottomLeft()
            && var8 == var1.thickness()
            && var9 == var1.smoothness()
         ? var1
         : new ydTCNobvCE(
            var1.x,
            var1.y,
            var1.width(),
            var1.height(),
            var4,
            var5,
            var6,
            var7,
            var8,
            var1.colorTopLeft(),
            var1.colorTopRight(),
            var1.colorBottomRight(),
            var1.colorBottomLeft(),
            var9
         );
   }
}
