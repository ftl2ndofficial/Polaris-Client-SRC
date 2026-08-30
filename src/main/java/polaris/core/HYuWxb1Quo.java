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
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import org.joml.Matrix3x2f;
import org.lwjgl.system.MemoryStack;
import polaris.mixin.accessor.GuiGraphicsExtractorAccessor;

@VaQXV
@Ml5nP
public final class HYuWxb1Quo implements AutoCloseable {
   public static final int PARAMS_PER_IMAGE = 3;
   public static volatile HYuWxb1Quo instance;
   public DrawContext activeGraphics;
   public static final VertexFormat IMAGE_VERTEX_FORMAT = VertexFormat.builder()
      .add("Position", VertexFormatElement.POSITION)
      .add("UV0", VertexFormatElement.UV0)
      .add("Color", VertexFormatElement.COLOR)
      .add("LineWidth", VertexFormatElement.LINE_WIDTH)
      .build();
   public boolean paramsDirty;
   public static final RenderPipeline IMAGE_PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(MTAS9Sg("pipeline/image"))
      .withVertexShader(MTAS9Sg("ui/image/image"))
      .withFragmentShader(MTAS9Sg("ui/image/image"))
      .withVertexFormat(IMAGE_VERTEX_FORMAT, DrawMode.QUADS)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withSampler("Sampler0")
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .withUniform("ImageParamsArray", UniformType.UNIFORM_BUFFER)
      .build();
   public final List<lnvMizHDMnPD2k> preparedImages;
   public static final int FLOATS_PER_PARAM = 4;
   public static final int UNIFORM_BYTES = 49152;
   public GpuBuffer paramsBuffer;
   public static final int MAX_IMAGES = 1024;
   public final Map<ofNYTqgTSV, dBCUmzGiwBl4> textures = new HashMap<>();
   public final Map<Nd9TrRhskSpqv0, rJjHFvabrgDEasSkqC> frameBatches = new LinkedHashMap<>(32);

   public HYuWxb1Quo() {
      this.preparedImages = new ArrayList<>(128);
   }

   public ByteBuffer aETaBBK(MemoryStack var1) {
      int var2 = Math.max(1, this.preparedImages.size()) * 3 * 4 * 4;
      ByteBuffer var3 = var1.calloc(var2);

      for (int var4 = 0; var4 < this.preparedImages.size(); var4++) {
         lnvMizHDMnPD2k var5 = this.preparedImages.get(var4);
         int var6 = var4 * 3 * 4 * 4;
         var3.putFloat(var6, var5.radius());
         var3.putFloat(var6 + 4, var5.radius());
         var3.putFloat(var6 + 8, var5.radius());
         var3.putFloat(var6 + 12, var5.radius());
         var3.putFloat(var6 + 16, var5.width());
         var3.putFloat(var6 + 20, var5.height());
         var3.putFloat(var6 + 24, var5.smoothness());
         var3.putFloat(var6 + 28, 0.0F);
         var3.putFloat(var6 + 32, var5.u0());
         var3.putFloat(var6 + 36, var5.v0());
         var3.putFloat(var6 + 40, var5.u1());
         var3.putFloat(var6 + 44, var5.v1());
      }

      var3.position(0);
      return var3;
   }

   public vD3LvPFHHSq2 C6FIcaek(String var1, boolean var2) {
      Identifier var3 = this.WpVbO8ISNL(var1);
      if (var3 == null) {
         return null;
      } else {
         MinecraftClient var4 = MinecraftClient.getInstance();
         if (var4 == null) {
            return null;
         } else {
            TextureManager var5 = var4.getTextureManager();
            if (var5 == null) {
               return null;
            } else {
               AbstractTexture var6 = var5.getTexture(var3);
               if (var6 != null && var6.getGlTextureView() != null && var6.getGlTexture() != null) {
                  int var7 = Math.max(1, var6.getGlTexture().getWidth(0));
                  int var8 = Math.max(1, var6.getGlTexture().getHeight(0));
                  TextureSetup var9 = TextureSetup.of(
                     var6.getGlTextureView(), RenderSystem.getSamplerCache().get(var2 ? FilterMode.NEAREST : FilterMode.LINEAR)
                  );
                  vD3LvPFHHSq2 var10 = new vD3LvPFHHSq2(var3, var9, var2, var7, var8);
                  ofNYTqgTSV var11 = new ofNYTqgTSV(var3, var2);
                  this.textures.put(var11, new dBCUmzGiwBl4(var6, var10));
                  return var10;
               } else {
                  return null;
               }
            }
         }
      }
   }

   public void beginGuiFrame() {
      this.preparedImages.clear();
      this.paramsDirty = false;
   }

   public void beginFrame(DrawContext var1) {
      if (this.activeGraphics != var1) {
         this.frameBatches.clear();
      }

      this.activeGraphics = var1;
   }

   public GpuBuffer vxPQQqjo() {
      if (this.paramsBuffer != null && !this.paramsBuffer.isClosed() && this.paramsBuffer.size() >= 49152L) {
         return this.paramsBuffer;
      }

      this.hjHePDCD2i();

      try {
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_image_params", 136, 49152L);
         return this.paramsBuffer;
      } catch (RuntimeException var2) {
         return null;
      }
   }

   @Override
   public void close() {
      this.frameBatches.clear();
      this.preparedImages.clear();
      this.textures.clear();
      this.activeGraphics = null;
      this.hjHePDCD2i();
   }

   public static float IwMfFuxO13oW(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public static HYuWxb1Quo getInstance() {
      HYuWxb1Quo var0 = instance;
      if (var0 == null) {
         synchronized (HYuWxb1Quo.class) {
            var0 = instance;
            if (var0 == null) {
               var0 = new HYuWxb1Quo();
               instance = var0;
            }
         }
      }

      return var0;
   }

   public static void invalidateTexture(Identifier var0) {
      if (var0 != null) {
         HYuWxb1Quo var1 = getInstance();
         var1.textures.entrySet().removeIf(var1x -> var0.equals(var1x.getKey().id()));
      }
   }

   public int reserve(lnvMizHDMnPD2k var1) {
      int var2 = this.preparedImages.size();
      if (var2 == 1024) {
         return -1;
      }

      this.preparedImages.add(var1);
      this.paramsDirty = true;
      return var2;
   }

   public void barrier() {
      this.frameBatches.clear();
   }

   public void prepareBuffers() {
      if (!this.preparedImages.isEmpty() && this.paramsDirty) {
         GpuBuffer var1 = this.vxPQQqjo();
         if (var1 != null) {
            try {
               MemoryStack var2 = MemoryStack.stackPush();

               try {
                  ByteBuffer var3 = this.aETaBBK(var2);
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

   public void bindParams(RenderPass var1) {
      if (var1 != null && !this.preparedImages.isEmpty()) {
         GpuBuffer var2 = this.DO5oxvTxbqk();
         if (var2 != null) {
            var1.setUniform("ImageParamsArray", var2);
         }
      }
   }

   public boolean isImagePipeline(RenderPipeline var1) {
      return var1 == IMAGE_PIPELINE;
   }

   public static Identifier MTAS9Sg(String var0) {
      return Identifier.of("cataclysm", var0);
   }

   public Identifier WpVbO8ISNL(String var1) {
      if (var1 != null && !var1.isBlank()) {
         String var2 = var1.trim().replace('\\', '/');
         if (var2.startsWith("/")) {
            var2 = var2.substring(1);
         }

         if (var2.startsWith("assets/")) {
            var2 = var2.substring("assets/".length());
            int var3 = var2.indexOf(47);
            if (var3 >= 0) {
               String var4 = var2.substring(0, var3);
               String var5 = var2.substring(var3 + 1);
               if (var5.startsWith("textures/")) {
                  var5 = var5.substring("textures/".length());
               }

               return Identifier.of(var4, var5);
            }
         }

         if (var2.indexOf(58) >= 0) {
            return Identifier.tryParse(var2);
         }

         if (var2.startsWith("textures/")) {
            var2 = var2.substring("textures/".length());
         }

         if (!var2.startsWith("images/")
            && !var2.startsWith("icons/")
            && !var2.startsWith("clickgui/")
            && !var2.startsWith("ui/")
            && !var2.startsWith("features/")
            && !var2.startsWith("world/")) {
            var2 = "images/" + var2;
         }

         if (!var2.contains(".")) {
            var2 = var2 + ".png";
         }

         return Identifier.of("cataclysm", var2);
      } else {
         return null;
      }
   }

   public void D0gwZKzBoS23(DrawContext var1, PNvNPtqsmPoQxZdf var2) {
      if (var1 != null && var2 != null && var2.visible()) {
         vD3LvPFHHSq2 var3 = this.C6FIcaek(var2.texture(), var2.nearestFilter());
         if (var3 != null) {
            float var4 = var2.hasExplicitDimensions() ? var2.explicitWidth() : var3.drawWidth(var2.size());
            float var5 = var2.hasExplicitDimensions() ? var2.explicitHeight() : var3.drawHeight(var2.size());
            if (!(var4 <= 0.0F) && !(var5 <= 0.0F)) {
               float var6 = Math.max(0.0F, Math.min(var4, var5) * 0.5F);
               float var7 = var2.rotationDegrees();
               float var8 = (float)Math.toRadians(var7);
               lnvMizHDMnPD2k var9 = new lnvMizHDMnPD2k(
                  var2.x,
                  var2.y,
                  var4,
                  var5,
                  IwMfFuxO13oW(var2.radius(), 0.0F, var6),
                  Math.max(0.001F, var2.smoothness()),
                  var7,
                  var2.rotationOriginX(),
                  var2.rotationOriginY(),
                  (float)Math.cos(var8),
                  (float)Math.sin(var8),
                  IwMfFuxO13oW(var2.u0(), 0.0F, 1.0F),
                  IwMfFuxO13oW(var2.v0(), 0.0F, 1.0F),
                  IwMfFuxO13oW(var2.u1(), 0.0F, 1.0F),
                  IwMfFuxO13oW(var2.v1(), 0.0F, 1.0F),
                  OsDOxo(var2.colorTopLeft()),
                  OsDOxo(var2.colorTopRight()),
                  OsDOxo(var2.colorBottomRight()),
                  OsDOxo(var2.colorBottomLeft())
               );

               try {
                  GuiRenderState var10 = ((GuiGraphicsExtractorAccessor)var1).cataclysm$getGuiRenderState();
                  int var11 = ((SMCD3SUYxlPMfQX)var10).cataclysm$getLayerSerial();
                  Matrix3x2f var12 = kGFfU7tSDUVk.pose(var1);
                  ScreenRect var13 = xIowZV9SYX0UZEsris.current();
                  Nd9TrRhskSpqv0 var14 = new Nd9TrRhskSpqv0(var10, var11, var3.id(), var3.nearestFilter(), NH5PxLYYHirpv2.of(var12), var13);
                  rJjHFvabrgDEasSkqC var15 = this.frameBatches.get(var14);
                  if (var15 == null) {
                     var15 = new rJjHFvabrgDEasSkqC(var12, var3, var13);
                     var15.add(var9);
                     this.frameBatches.put(var14, var15);
                     var10.addSimpleElement(var15);
                  } else {
                     var15.add(var9);
                  }
               } catch (RuntimeException var16) {
               }
            }
         }
      }
   }

   public void flush() {
      this.activeGraphics = null;
      this.frameBatches.clear();
   }

   public GpuBuffer DO5oxvTxbqk() {
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.prepareBuffers();
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.hjHePDCD2i();
      MemoryStack var1 = MemoryStack.stackPush();

      GpuBuffer var3;
      try {
         ByteBuffer var2 = this.aETaBBK(var1);
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_image_params", 128, var2);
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

   public static int OsDOxo(int var0) {
      return (var0 & 0xFF000000) == 0 && (var0 & 16777215) != 0 ? var0 | 0xFF000000 : var0;
   }

   public void enqueue(PNvNPtqsmPoQxZdf var1) {
      this.D0gwZKzBoS23(this.activeGraphics, var1);
   }

   public void hjHePDCD2i() {
      if (this.paramsBuffer != null) {
         this.paramsBuffer.close();
         this.paramsBuffer = null;
      }
   }

   public static void closeInstance() {
      HYuWxb1Quo var0 = instance;
      if (var0 != null) {
         var0.close();
         instance = null;
      }
   }
}
