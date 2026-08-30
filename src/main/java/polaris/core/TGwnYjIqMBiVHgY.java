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
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.util.Identifier;
import net.minecraft.client.gui.DrawContext;
import org.joml.Matrix3x2f;
import org.lwjgl.system.MemoryStack;
import polaris.mixin.accessor.GuiGraphicsExtractorAccessor;

@VaQXV
@esYAbDw
public final class TGwnYjIqMBiVHgY implements AutoCloseable {
   public static final VertexFormat POSITION_TEX_COLOR_LINE_WIDTH = VertexFormat.builder()
      .add("Position", VertexFormatElement.POSITION)
      .add("UV0", VertexFormatElement.UV0)
      .add("Color", VertexFormatElement.COLOR)
      .add("LineWidth", VertexFormatElement.LINE_WIDTH)
      .build();
   public boolean paramsDirty;
   public static volatile TGwnYjIqMBiVHgY instance;
   public final List<qCHsAQoEVFvsL3deKc> preparedRectangles = new ArrayList<>(32);
   public static final int MAX_ICON_ROWS = 96;
   public static final int MAX_RECTANGLES = 256;
   public static final RenderPipeline HALF_ICON_RECTANGLE_PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(FPkEzK("pipeline/rect_half_icon"))
      .withVertexShader(FPkEzK("ui/rect_half_icon/rect_half_icon"))
      .withFragmentShader(FPkEzK("ui/rect_half_icon/rect_half_icon"))
      .withVertexFormat(POSITION_TEX_COLOR_LINE_WIDTH, DrawMode.QUADS)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withSampler("Sampler0")
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .withUniform("RectHalfIconParamsArray", UniformType.UNIFORM_BUFFER)
      .build();
   public static final int UNIFORM_BYTES = 12288;
   public GpuBuffer paramsBuffer;
   public static final int MAX_ICON_COLUMNS = 96;
   public static final int FLOATS_PER_PARAM = 4;
   public DrawContext activeGraphics;
   public static final int PARAMS_PER_RECTANGLE = 3;
   public final Map<zMly4moA29wyD, JwXPmHedV7L22OkB> frameBatches = new LinkedHashMap<>(32);

   public TGwnYjIqMBiVHgY() {
      this.paramsDirty = true;
   }

   public qCHsAQoEVFvsL3deKc OuVsbTL(qCHsAQoEVFvsL3deKc var1) {
      float var2 = Math.max(0.0F, Math.min(var1.width(), var1.height()) * 0.5F);
      float var3 = Math.max(var1.iconSize(), 1.0F);
      float var4 = DgOCwRKqHRDj(var1.radiusTopLeft(), 0.0F, var2);
      float var5 = DgOCwRKqHRDj(var1.radiusTopRight(), 0.0F, var2);
      float var6 = DgOCwRKqHRDj(var1.radiusBottomRight(), 0.0F, var2);
      float var7 = DgOCwRKqHRDj(var1.radiusBottomLeft(), 0.0F, var2);
      float var8 = Math.max(var1.smoothness(), 0.5F);
      float var9 = Math.max(var1.spacingX(), var3);
      float var10 = Math.max(var1.spacingY(), var3);
      float var11 = Math.max(var1.paddingX(), 0.0F);
      float var12 = Math.max(var1.paddingY(), 0.0F);
      float var13 = Math.max(var1.jitterX(), 0.0F);
      float var14 = Math.max(var1.jitterY(), 0.0F);
      float var15 = DgOCwRKqHRDj(var1.rotationMaxDegrees(), 0.0F, 90.0F);
      return var4 == var1.radiusTopLeft()
            && var5 == var1.radiusTopRight()
            && var6 == var1.radiusBottomRight()
            && var7 == var1.radiusBottomLeft()
            && var8 == var1.smoothness()
            && var3 == var1.iconSize()
            && var9 == var1.spacingX()
            && var10 == var1.spacingY()
            && var11 == var1.paddingX()
            && var12 == var1.paddingY()
            && var13 == var1.jitterX()
            && var14 == var1.jitterY()
            && var15 == var1.rotationMaxDegrees()
         ? var1
         : new qCHsAQoEVFvsL3deKc(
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
            var1.fontName(),
            var1.icon(),
            var3,
            var1.iconColor(),
            var9,
            var10,
            var11,
            var12,
            var13,
            var14,
            var15,
            var1.seed()
         );
   }

   public void flush() {
      this.activeGraphics = null;
      this.frameBatches.clear();
   }

   public boolean isHalfIconRectanglePipeline(RenderPipeline var1) {
      return var1 == HALF_ICON_RECTANGLE_PIPELINE;
   }

   public static void closeInstance() {
      TGwnYjIqMBiVHgY var0 = instance;
      if (var0 != null) {
         var0.close();
         instance = null;
      }
   }

   public List<yHbNojJ46UMsCSLJ> H6ct7kvzXv(qCHsAQoEVFvsL3deKc var1, ljoH388M0JbQVpu var2, T6vV4BYfCRya var3) {
      ArrayList var4 = new ArrayList(64);
      float var5 = Math.max(var1.spacingX(), Math.max(var2.width(), 1.0F));
      float var6 = Math.max(var1.spacingY(), Math.max(var2.height(), 1.0F));
      float var7 = var1.x + var1.paddingX() + var2.width() * 0.5F;
      float var8 = var1.y + var1.paddingY() + var2.height() * 0.5F;
      float var9 = var1.x + var1.width() - var1.paddingX() - var2.width() * 0.5F;
      float var10 = var1.y + var1.height() - var1.paddingY() - var2.height() * 0.5F;
      if (!(var9 < var7) && !(var10 < var8)) {
         int var11 = Math.min(96, Math.max(1, (int)Math.floor((var10 - var8) / var6) + 1));
         int var12 = Math.min(96, Math.max(1, (int)Math.floor((var9 - var7) / var5) + 1));

         for (int var13 = 0; var13 < var11; var13++) {
            for (int var14 = 0; var14 < var12; var14++) {
               float var15 = var7 + var14 * var5 + i8skkfAb(var1.seed(), var14, var13, 1) * var1.jitterX();
               float var16 = var8 + var13 * var6 + i8skkfAb(var1.seed(), var14, var13, 2) * var1.jitterY();
               float var17 = (float)Math.toRadians(i8skkfAb(var1.seed(), var14, var13, 3) * var1.rotationMaxDegrees());
               float var18 = (float)Math.sin(var17);
               float var19 = (float)Math.cos(var17);
               float var20 = var15 - var2.width() * 0.5F;
               float var21 = var16 - var2.height() * 0.5F;
               int var22 = REfVaG(var1.iconColor(), 1.0F - DgOCwRKqHRDj((var16 - var1.y) / Math.max(var1.height(), 1.0F), 0.0F, 1.0F) * 0.92F);

               for (nkvpP0SIhx6 var24 : var3.glyphs()) {
                  float var25 = var20 + var24.x0();
                  float var26 = var21 + var24.y0();
                  float var27 = var20 + var24.x1();
                  float var28 = var21 + var24.y1();
                  eZ2kgiCcPFn var29 = SHLQ8gR8(var25, var26, var15, var16, var18, var19);
                  eZ2kgiCcPFn var30 = SHLQ8gR8(var25, var28, var15, var16, var18, var19);
                  eZ2kgiCcPFn var31 = SHLQ8gR8(var27, var28, var15, var16, var18, var19);
                  eZ2kgiCcPFn var32 = SHLQ8gR8(var27, var26, var15, var16, var18, var19);
                  var4.add(
                     new yHbNojJ46UMsCSLJ(
                        var29.x,
                        var29.y,
                        var24.u0(),
                        var24.v0(),
                        var30.x,
                        var30.y,
                        var24.u0(),
                        var24.v1(),
                        var31.x,
                        var31.y,
                        var24.u1(),
                        var24.v1(),
                        var32.x,
                        var32.y,
                        var24.u1(),
                        var24.v0(),
                        var22
                     )
                  );
               }
            }
         }

         return var4;
      } else {
         return List.of();
      }
   }

   public void HCDWMOkMH() {
      if (this.paramsBuffer != null) {
         this.paramsBuffer.close();
         this.paramsBuffer = null;
      }
   }

   public void beginGuiFrame() {
      this.preparedRectangles.clear();
      this.paramsDirty = false;
   }

   public static Identifier FPkEzK(String var0) {
      return Identifier.of("cataclysm", var0);
   }

   public static int REfVaG(int var0, float var1) {
      int var2 = Math.round((var0 >>> 24 & 0xFF) * DgOCwRKqHRDj(var1, 0.0F, 1.0F));
      return var2 << 24 | var0 & 16777215;
   }

   public void beginFrame(DrawContext var1) {
      if (this.activeGraphics != var1) {
         this.frameBatches.clear();
      }

      this.activeGraphics = var1;
   }

   public GpuBuffer xmMSTQVUqMuG() {
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.prepareBuffers();
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.HCDWMOkMH();
      MemoryStack var1 = MemoryStack.stackPush();

      GpuBuffer var3;
      try {
         ByteBuffer var2 = this.JBXJiOkzZov(var1, this.preparedRectangles);
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_rect_half_icon_params", 128, var2);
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

   public GpuBuffer PnXwfHP0YbUN() {
      if (this.paramsBuffer != null && !this.paramsBuffer.isClosed() && this.paramsBuffer.size() >= 12288L) {
         return this.paramsBuffer;
      }

      this.HCDWMOkMH();

      try {
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_rect_half_icon_params", 136, 12288L);
         return this.paramsBuffer;
      } catch (RuntimeException var2) {
         return null;
      }
   }

   public ByteBuffer JBXJiOkzZov(MemoryStack var1, List<qCHsAQoEVFvsL3deKc> var2) {
      int var3 = Math.max(1, var2.size()) * 3 * 4 * 4;
      ByteBuffer var4 = var1.calloc(var3);

      for (int var5 = 0; var5 < var2.size(); var5++) {
         qCHsAQoEVFvsL3deKc var6 = (qCHsAQoEVFvsL3deKc)var2.get(var5);
         int var7 = var5 * 3 * 4 * 4;
         var4.putFloat(var7, var6.x);
         var4.putFloat(var7 + 4, var6.y);
         var4.putFloat(var7 + 8, var6.width());
         var4.putFloat(var7 + 12, var6.height());
         var4.putFloat(var7 + 16, var6.radiusTopLeft());
         var4.putFloat(var7 + 20, var6.radiusTopRight());
         var4.putFloat(var7 + 24, var6.radiusBottomRight());
         var4.putFloat(var7 + 28, var6.radiusBottomLeft());
         var4.putFloat(var7 + 32, var6.smoothness());
         var4.putFloat(var7 + 36, 0.0F);
         var4.putFloat(var7 + 40, 0.0F);
         var4.putFloat(var7 + 44, 0.0F);
      }

      var4.position(0);
      return var4;
   }

   public static eZ2kgiCcPFn SHLQ8gR8(float var0, float var1, float var2, float var3, float var4, float var5) {
      float var6 = var0 - var2;
      float var7 = var1 - var3;
      return new eZ2kgiCcPFn(var2 + var6 * var5 - var7 * var4, var3 + var6 * var4 + var7 * var5);
   }

   public int reserve(qCHsAQoEVFvsL3deKc var1) {
      int var2 = this.preparedRectangles.size();
      if (var2 == 256) {
         return -1;
      }

      this.preparedRectangles.add(var1);
      this.paramsDirty = true;
      return var2;
   }

   public void enqueue(qCHsAQoEVFvsL3deKc var1) {
      this.wUDMAzyoebdv(this.activeGraphics, var1);
   }

   public void draw(DrawContext var1, qCHsAQoEVFvsL3deKc var2) {
      this.beginFrame(var1);
      this.enqueue(var2);
      this.flush();
   }

   public static float i8skkfAb(long var0, int var2, int var3, int var4) {
      long var5 = var0 ^ var2 * -7046029254386353131L ^ var3 * -4658895280553007687L ^ var4 * -7723592293110705685L;
      var5 ^= var5 >>> 30;
      var5 *= -4658895280553007687L;
      var5 ^= var5 >>> 27;
      var5 *= -7723592293110705685L;
      var5 ^= var5 >>> 31;
      return (float)(var5 & 16777215L) / 1.6777215E7F * 2.0F - 1.0F;
   }

   public static float DgOCwRKqHRDj(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public void bindParams(RenderPass var1) {
      if (var1 != null && !this.preparedRectangles.isEmpty()) {
         GpuBuffer var2 = this.xmMSTQVUqMuG();
         if (var2 != null) {
            var1.setUniform("RectHalfIconParamsArray", var2);
         }
      }
   }

   public void prepareBuffers() {
      if (!this.preparedRectangles.isEmpty() && this.paramsDirty) {
         GpuBuffer var1 = this.PnXwfHP0YbUN();
         if (var1 != null) {
            try {
               MemoryStack var2 = MemoryStack.stackPush();

               try {
                  ByteBuffer var3 = this.JBXJiOkzZov(var2, this.preparedRectangles);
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

   @Override
   public void close() {
      this.preparedRectangles.clear();
      this.frameBatches.clear();
      this.activeGraphics = null;
      this.HCDWMOkMH();
   }

   public static TGwnYjIqMBiVHgY getInstance() {
      TGwnYjIqMBiVHgY var0 = instance;
      if (var0 == null) {
         synchronized (TGwnYjIqMBiVHgY.class) {
            var0 = instance;
            if (var0 == null) {
               var0 = new TGwnYjIqMBiVHgY();
               instance = var0;
            }
         }
      }

      return var0;
   }

   public void wUDMAzyoebdv(DrawContext var1, qCHsAQoEVFvsL3deKc var2) {
      if (var1 != null && var2 != null && var2.iconsVisible()) {
         try {
            qCHsAQoEVFvsL3deKc var3 = this.OuVsbTL(var2);
            ljoH388M0JbQVpu var4 = PgDfGHilKnQuaCiVvD.getInstance().glyphLayout(var3.fontName(), var3.icon(), var3.iconSize());
            if (var4.empty()) {
               return;
            }

            Matrix3x2f var5 = kGFfU7tSDUVk.pose(var1);
            GuiRenderState var6 = ((GuiGraphicsExtractorAccessor)var1).cataclysm$getGuiRenderState();
            int var7 = ((SMCD3SUYxlPMfQX)var6).cataclysm$getLayerSerial();
            lFX2eMzedQRU4C9mR var8 = lFX2eMzedQRU4C9mR.of(var5);

            for (T6vV4BYfCRya var10 : var4.pages()) {
               if (!var10.glyphs().isEmpty()) {
                  List var11 = this.H6ct7kvzXv(var3, var4, var10);
                  if (!var11.isEmpty()) {
                     zMly4moA29wyD var12 = new zMly4moA29wyD(var6, var7, var10.textureSetup(), var8);
                     JwXPmHedV7L22OkB var13 = this.frameBatches.get(var12);
                     if (var13 == null) {
                        var13 = new JwXPmHedV7L22OkB(var5, var10.textureSetup(), xIowZV9SYX0UZEsris.current());
                        var13.add(var3, var11);
                        this.frameBatches.put(var12, var13);
                        var6.addSimpleElement(var13);
                     } else {
                        var13.add(var3, var11);
                     }
                  }
               }
            }
         } catch (RuntimeException var14) {
         }
      }
   }
}
