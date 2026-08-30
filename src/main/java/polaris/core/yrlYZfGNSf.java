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
@VaQXV
@Ml5nP
@dtp3NYrM8Z
public final class yrlYZfGNSf implements AutoCloseable {
   public GpuBuffer paramsBuffer;
   public static final int FLOATS_PER_PARAM = 4;
   public static final int PARAMS_PER_ARC_OUTLINE = 4;
   public boolean paramsDirty;
   public static final RenderPipeline ARC_OUTLINE_PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(msuuJKY("pipeline/arc_outline"))
      .withVertexShader(msuuJKY("ui/shared/outline_quad"))
      .withFragmentShader(msuuJKY("ui/arc/arc_outline"))
      .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .withUniform("ArcOutlineParamsArray", UniformType.UNIFORM_BUFFER)
      .build();
   public final List<gn2ASRHbbOqb> preparedOutlines = new ArrayList<>(64);
   public static final int MAX_ARC_OUTLINES = 256;
   public static volatile yrlYZfGNSf instance;
   public DrawContext activeGraphics;
   public static final int UNIFORM_BYTES = 16384;

   public yrlYZfGNSf() {
      this.paramsDirty = true;
   }

   public void draw(DrawContext var1, gn2ASRHbbOqb var2) {
      this.beginFrame(var1);
      this.enqueue(var2);
      this.flush();
   }

   public int reserve(gn2ASRHbbOqb var1) {
      int var2 = this.preparedOutlines.size();
      if (var2 == 256) {
         return -1;
      }

      this.preparedOutlines.add(var1);
      this.paramsDirty = true;
      return var2;
   }

   public void vgLnCGgf0EgG() {
      if (this.paramsBuffer != null) {
         this.paramsBuffer.close();
         this.paramsBuffer = null;
      }
   }

   @Override
   public void close() {
      this.vgLnCGgf0EgG();
   }

   public gn2ASRHbbOqb xv6NncE7J3W(gn2ASRHbbOqb var1) {
      float var2 = Math.max(0.0F, var1.size());
      float var3 = Math.max(0.0F, Math.min(var1.arcThickness(), var2));
      float var4 = Math.max(0.0F, Math.min(var1.degree(), 360.0F));
      float var5 = Math.max(0.0F, Math.min(var1.outlineThickness(), var3 * 0.5F));
      return new gn2ASRHbbOqb(var1.x, var1.y, var2, var3, var4, var1.rotation(), var5, var1.fillColor(), var1.outlineColor());
   }

   public void beginGuiFrame() {
      this.preparedOutlines.clear();
      this.paramsDirty = false;
   }

   public boolean isArcOutlinePipeline(RenderPipeline var1) {
      return var1 == ARC_OUTLINE_PIPELINE;
   }

   public GpuBuffer egurKFq5Q() {
      if (this.paramsBuffer != null && !this.paramsBuffer.isClosed() && this.paramsBuffer.size() >= 16384L) {
         return this.paramsBuffer;
      }

      this.vgLnCGgf0EgG();

      try {
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_arc_outline_params", 136, 16384L);
         return this.paramsBuffer;
      } catch (RuntimeException var2) {
         return null;
      }
   }

   public static void closeInstance() {
      yrlYZfGNSf var0 = instance;
      if (var0 != null) {
         var0.close();
         instance = null;
      }
   }

   public static yrlYZfGNSf getInstance() {
      yrlYZfGNSf var0 = instance;
      if (var0 == null) {
         synchronized (yrlYZfGNSf.class) {
            var0 = instance;
            if (var0 == null) {
               var0 = new yrlYZfGNSf();
               instance = var0;
            }
         }
      }

      return var0;
   }

   public ByteBuffer AxzyZIdC4(MemoryStack var1, List<gn2ASRHbbOqb> var2) {
      int var3 = Math.max(1, var2.size()) * 4 * 4 * 4;
      ByteBuffer var4 = var1.calloc(var3);

      for (int var5 = 0; var5 < var2.size(); var5++) {
         gn2ASRHbbOqb var6 = (gn2ASRHbbOqb)var2.get(var5);
         int var7 = var5 * 4 * 4 * 4;
         var4.putFloat(var7, var6.size());
         var4.putFloat(var7 + 4, var6.arcThickness());
         var4.putFloat(var7 + 8, var6.degree());
         var4.putFloat(var7 + 12, var6.rotation());
         var4.putFloat(var7 + 16, var6.outlineThickness());
         var4.putFloat(var7 + 20, 0.0F);
         var4.putFloat(var7 + 24, 0.0F);
         var4.putFloat(var7 + 28, 0.0F);
         this.KcpKAzZ(var4, var7 + 32, var6.fillColor());
         this.KcpKAzZ(var4, var7 + 48, var6.outlineColor());
      }

      var4.position(0);
      return var4;
   }

   public void beginFrame(DrawContext var1) {
      this.activeGraphics = var1;
   }

   public void xwQAr2Wk0Z(DrawContext var1, gn2ASRHbbOqb var2) {
      if (var1 != null && var2 != null && var2.visible()) {
         try {
            gn2ASRHbbOqb var3 = this.xv6NncE7J3W(var2);
            Matrix3x2f var4 = kGFfU7tSDUVk.pose(var1);
            ((GuiGraphicsExtractorAccessor)var1).cataclysm$getGuiRenderState().addSimpleElement(new S3FJk6QUjdeF(var4, var3, xIowZV9SYX0UZEsris.current()));
         } catch (RuntimeException var5) {
         }
      }
   }

   public void flush() {
      this.activeGraphics = null;
   }

   public GpuBuffer DOt4IO() {
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.prepareBuffers();
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.vgLnCGgf0EgG();
      MemoryStack var1 = MemoryStack.stackPush();

      GpuBuffer var3;
      try {
         ByteBuffer var2 = this.AxzyZIdC4(var1, this.preparedOutlines);
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_arc_outline_params", 128, var2);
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

   public void KcpKAzZ(ByteBuffer var1, int var2, int var3) {
      var1.putFloat(var2, (var3 >>> 16 & 0xFF) / 255.0F);
      var1.putFloat(var2 + 4, (var3 >>> 8 & 0xFF) / 255.0F);
      var1.putFloat(var2 + 8, (var3 & 0xFF) / 255.0F);
      var1.putFloat(var2 + 12, (var3 >>> 24 & 0xFF) / 255.0F);
   }

   public void bindParams(RenderPass var1) {
      if (var1 != null && !this.preparedOutlines.isEmpty()) {
         GpuBuffer var2 = this.DOt4IO();
         if (var2 != null) {
            var1.setUniform("ArcOutlineParamsArray", var2);
         }
      }
   }

   public void prepareBuffers() {
      if (!this.preparedOutlines.isEmpty() && this.paramsDirty) {
         GpuBuffer var1 = this.egurKFq5Q();
         if (var1 != null) {
            try {
               MemoryStack var2 = MemoryStack.stackPush();

               try {
                  ByteBuffer var3 = this.AxzyZIdC4(var2, this.preparedOutlines);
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

   public static Identifier msuuJKY(String var0) {
      return Identifier.of("cataclysm", var0);
   }

   public void enqueue(gn2ASRHbbOqb var1) {
      this.xwQAr2Wk0Z(this.activeGraphics, var1);
   }
}
