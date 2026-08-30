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
public final class d1Vwc9idovsWJcKuBk implements AutoCloseable {
   public static volatile d1Vwc9idovsWJcKuBk instance;
   public static final int FLOATS_PER_PARAM = 4;
   public GpuBuffer paramsBuffer;
   public static final int PARAMS_PER_ARC = 10;
   public static final RenderPipeline ARC_PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(tYJXpm("pipeline/arc"))
      .withVertexShader(tYJXpm("ui/shared/outline_quad"))
      .withFragmentShader(tYJXpm("ui/arc/arc"))
      .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .withUniform("ArcParamsArray", UniformType.UNIFORM_BUFFER)
      .build();
   public boolean paramsDirty;
   public static final int MAX_ARCS = 256;
   public final List<eha1DUGJERJ> preparedArcs = new ArrayList<>(64);
   public static final int UNIFORM_BYTES = 40960;
   public DrawContext activeGraphics;

   public d1Vwc9idovsWJcKuBk() {
      this.paramsDirty = true;
   }

   public void prepareBuffers() {
      if (!this.preparedArcs.isEmpty() && this.paramsDirty) {
         GpuBuffer var1 = this.BfRzSLe();
         if (var1 != null) {
            try {
               MemoryStack var2 = MemoryStack.stackPush();

               try {
                  ByteBuffer var3 = this.NwcykCaaM(var2, this.preparedArcs);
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

   public static Identifier tYJXpm(String var0) {
      return Identifier.of("cataclysm", var0);
   }

   public int reserve(eha1DUGJERJ var1) {
      int var2 = this.preparedArcs.size();
      if (var2 == 256) {
         return -1;
      }

      this.preparedArcs.add(var1);
      this.paramsDirty = true;
      return var2;
   }

   public void beginFrame(DrawContext var1) {
      this.activeGraphics = var1;
   }

   public eha1DUGJERJ oeqILwdk(eha1DUGJERJ var1) {
      float var2 = Math.max(0.0F, var1.size());
      float var3 = Math.max(0.0F, Math.min(var1.thickness(), var2));
      float var4 = Math.max(0.0F, Math.min(var1.degree(), 360.0F));
      return new eha1DUGJERJ(var1.x, var1.y, var2, var3, var4, var1.rotation(), var1.colors());
   }

   public void flush() {
      this.activeGraphics = null;
   }

   public GpuBuffer BfRzSLe() {
      if (this.paramsBuffer != null && !this.paramsBuffer.isClosed() && this.paramsBuffer.size() >= 40960L) {
         return this.paramsBuffer;
      }

      this.tcspLz();

      try {
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_arc_params", 136, 40960L);
         return this.paramsBuffer;
      } catch (RuntimeException var2) {
         return null;
      }
   }

   public void beginGuiFrame() {
      this.preparedArcs.clear();
      this.paramsDirty = false;
   }

   public boolean isArcPipeline(RenderPipeline var1) {
      return var1 == ARC_PIPELINE;
   }

   public void p3x2tiRclKie(DrawContext var1, eha1DUGJERJ var2) {
      if (var1 != null && var2 != null && var2.visible()) {
         try {
            eha1DUGJERJ var3 = this.oeqILwdk(var2);
            Matrix3x2f var4 = kGFfU7tSDUVk.pose(var1);
            ((GuiGraphicsExtractorAccessor)var1).cataclysm$getGuiRenderState().addSimpleElement(new HvYMMPEjk4eQ2WiZe(var4, var3, xIowZV9SYX0UZEsris.current()));
         } catch (RuntimeException var5) {
         }
      }
   }

   public GpuBuffer ttqPJC5y() {
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.prepareBuffers();
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.tcspLz();
      MemoryStack var1 = MemoryStack.stackPush();

      GpuBuffer var3;
      try {
         ByteBuffer var2 = this.NwcykCaaM(var1, this.preparedArcs);
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_arc_params", 128, var2);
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

   @Override
   public void close() {
      this.tcspLz();
   }

   public static void closeInstance() {
      d1Vwc9idovsWJcKuBk var0 = instance;
      if (var0 != null) {
         var0.close();
         instance = null;
      }
   }

   public void enqueue(eha1DUGJERJ var1) {
      this.p3x2tiRclKie(this.activeGraphics, var1);
   }

   public void bindParams(RenderPass var1) {
      if (var1 != null && !this.preparedArcs.isEmpty()) {
         GpuBuffer var2 = this.ttqPJC5y();
         if (var2 != null) {
            var1.setUniform("ArcParamsArray", var2);
         }
      }
   }

   public void tcspLz() {
      if (this.paramsBuffer != null) {
         this.paramsBuffer.close();
         this.paramsBuffer = null;
      }
   }

   public static d1Vwc9idovsWJcKuBk getInstance() {
      d1Vwc9idovsWJcKuBk var0 = instance;
      if (var0 == null) {
         synchronized (d1Vwc9idovsWJcKuBk.class) {
            var0 = instance;
            if (var0 == null) {
               var0 = new d1Vwc9idovsWJcKuBk();
               instance = var0;
            }
         }
      }

      return var0;
   }

   public void draw(DrawContext var1, eha1DUGJERJ var2) {
      this.beginFrame(var1);
      this.enqueue(var2);
      this.flush();
   }

   public ByteBuffer NwcykCaaM(MemoryStack var1, List<eha1DUGJERJ> var2) {
      int var3 = Math.max(1, var2.size()) * 10 * 4 * 4;
      ByteBuffer var4 = var1.calloc(var3);

      for (int var5 = 0; var5 < var2.size(); var5++) {
         eha1DUGJERJ var6 = (eha1DUGJERJ)var2.get(var5);
         int var7 = var5 * 10 * 4 * 4;
         var4.putFloat(var7, var6.size());
         var4.putFloat(var7 + 4, var6.thickness());
         var4.putFloat(var7 + 8, var6.degree());
         var4.putFloat(var7 + 12, var6.rotation());
         int[] var8 = var6.colors();

         for (int var9 = 0; var9 < 9; var9++) {
            this.WBWHTtc(var4, var7 + (var9 + 1) * 16, var8[var9]);
         }
      }

      var4.position(0);
      return var4;
   }

   public void WBWHTtc(ByteBuffer var1, int var2, int var3) {
      var1.putFloat(var2, (var3 >>> 16 & 0xFF) / 255.0F);
      var1.putFloat(var2 + 4, (var3 >>> 8 & 0xFF) / 255.0F);
      var1.putFloat(var2 + 8, (var3 & 0xFF) / 255.0F);
      var1.putFloat(var2 + 12, (var3 >>> 24 & 0xFF) / 255.0F);
   }
}
