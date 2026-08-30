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


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.Resource;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import org.joml.Matrix3x2f;
import polaris.mixin.accessor.GuiGraphicsExtractorAccessor;

@SRt3sbY
@nGBvL
@dtp3NYrM8Z
@VaQXV
public final class UGRxFyFCOMW24x implements AutoCloseable {
   public static final int MAX_WIDTH_CACHE = 512;
   public final Map<String, mHq1VGiHAK> atlases = new HashMap<>();
   public DrawContext activeGraphics;
   public static volatile UGRxFyFCOMW24x instance;
   public static final RenderPipeline MSDF_ICON_PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(WAqtFfJlA("pipeline/msdf_icon"))
      .withVertexShader(WAqtFfJlA("ui/msdf_icon/msdf_icon"))
      .withFragmentShader(WAqtFfJlA("ui/msdf_icon/msdf_icon"))
      .withVertexFormat(UGRxFyFCOMW24x.MSDF_ICON_VERTEX_FORMAT, DrawMode.QUADS)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withSampler("Sampler0")
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .build();
   public final Map<ys8esEGpmoIlCZbg, Km79vIsTLrJi> frameBatches = new LinkedHashMap<>(32);
   public final Map<A1dXKJ2dtRM, Float> widthCache = new LinkedHashMap<A1dXKJ2dtRM, Float>(128, 0.75F, true) {
      @Override
      public boolean removeEldestEntry(Entry<A1dXKJ2dtRM, Float> var1) {
         return this.size() > 512;
      }
   };
   public static final VertexFormat MSDF_ICON_VERTEX_FORMAT = VertexFormat.builder()
      .add("Position", VertexFormatElement.POSITION)
      .add("UV0", VertexFormatElement.UV0)
      .add("Color", VertexFormatElement.COLOR)
      .add("LineWidth", VertexFormatElement.LINE_WIDTH)
      .build();

   public UGRxFyFCOMW24x() {
   }

   public static int ykCOaWAjxu(int... var0) {
      int var1 = 0;

      for (int var5 : var0) {
         var1 = Math.max(var1, e2T3XaiP(var5));
      }

      return var1;
   }

   public static float jhslsFBIdj(JsonObject var0, String var1, float var2) {
      return var0 != null && var0.has(var1) ? var0.get(var1).getAsFloat() : var2;
   }

   public static int vzUA8J0t4nb(int var0) {
      return var0;
   }

   public static int e2T3XaiP(int var0) {
      return var0 >>> 24 & 0xFF;
   }

   @Override
   public void close() {
      this.atlases.clear();
      this.frameBatches.clear();
      this.widthCache.clear();
      this.activeGraphics = null;
   }

   public static float lCUOqcD(float var0) {
      return Math.max(1.0F, Math.min(512.0F, Math.round(var0 * 4.0F) / 4.0F));
   }

   public mHq1VGiHAK UBUFhzUck(FontFamily var1) {
      HashMap var2 = new HashMap();
      YRrHRkfCwA2iE[] var3 = new YRrHRkfCwA2iE[128];
      MinecraftClient var4 = MinecraftClient.getInstance();
      if (var4 != null && var4.getResourceManager() != null) {
         Identifier var5 = Identifier.of("cataclysm", "ui/msdf/" + var1.path() + ".json");
         Optional var6 = var4.getResourceManager().getResource(var5);
         if (var6.isEmpty()) {
            return new mHq1VGiHAK(var1.path(), var2, var3, null, 96.0F, 8.0F);
         }

         float var7 = 96.0F;
         float var8 = 8.0F;

         try (
            InputStream var9 = ((Resource)var6.get()).getInputStream();
            InputStreamReader var10 = new InputStreamReader(var9, StandardCharsets.UTF_8);
         ) {
            JsonObject var11 = JsonParser.parseReader(var10).getAsJsonObject();
            JsonObject var12 = var11.getAsJsonObject("atlas");
            float var13 = jhslsFBIdj(var12, "width", 4096.0F);
            float var14 = jhslsFBIdj(var12, "height", 4096.0F);
            var7 = jhslsFBIdj(var12, "size", 96.0F);
            var8 = Math.max(1.0F, jhslsFBIdj(var12, "distanceRange", 8.0F));
            boolean var15 = var12.has("yOrigin")
               && "bottom".equalsIgnoreCase(var12.get("yOrigin").getAsString());

            for (JsonElement var17 : var11.getAsJsonArray("glyphs")) {
               JsonObject var18 = var17.getAsJsonObject();
               if (var18.has("unicode")) {
                  int var19 = var18.get("unicode").getAsInt();
                  YRrHRkfCwA2iE var20;
                  if (var18.has("atlasBounds") && var18.has("planeBounds")) {
                     JsonObject var21 = var18.getAsJsonObject("atlasBounds");
                     JsonObject var22 = var18.getAsJsonObject("planeBounds");
                     float var23 = jhslsFBIdj(var21, "left", 0.0F);
                     float var24 = jhslsFBIdj(var21, "bottom", 0.0F);
                     float var25 = jhslsFBIdj(var21, "right", 0.0F);
                     float var26 = jhslsFBIdj(var21, "top", 0.0F);
                     float var27 = var15 ? var14 - var26 : var24;
                     float var28 = jhslsFBIdj(var22, "left", 0.0F);
                     float var29 = jhslsFBIdj(var22, "bottom", 0.0F);
                     float var30 = jhslsFBIdj(var22, "right", 0.0F);
                     float var31 = jhslsFBIdj(var22, "top", 0.0F);
                     float var32 = 0.95F;
                     var20 = new YRrHRkfCwA2iE(
                        var28 * var7,
                        (var32 - var31) * var7,
                        (var30 - var28) * var7,
                        (var31 - var29) * var7,
                        jhslsFBIdj(var18, "advance", 1.0F) * var7,
                        var23 / var13,
                        var27 / var14,
                        var25 / var13,
                        (var27 + var26 - var24) / var14
                     );
                  } else {
                     var20 = new YRrHRkfCwA2iE(0.0F, 0.0F, 0.0F, 0.0F, jhslsFBIdj(var18, "advance", 1.0F) * var7, 0.0F, 0.0F, 0.0F, 0.0F);
                  }

                  var2.put(var19, var20);
                  if (var19 >= 0 && var19 < var3.length) {
                     var3[var19] = var20;
                  }
               }
            }
         } catch (Exception var37) {
            var2.clear();
            Arrays.fill(var3, null);
         }

         return new mHq1VGiHAK(var1.path(), var2, var3, null, var7, var8);
      } else {
         return new mHq1VGiHAK(var1.path(), var2, var3, null, 96.0F, 8.0F);
      }
   }

   public boolean canRender(FontFamily var1, String var2) {
      if (var1 != null && var2 != null && !var2.isEmpty()) {
         mHq1VGiHAK var3 = this.XLXI1tMT(var1);
         if (!var3.mhXFEQFB()) {
            return false;
         }

         int var4 = 0;

         while (var4 < var2.length()) {
            int var5 = var2.codePointAt(var4);
            var4 += Character.charCount(var5);
            if (Character.isISOControl(var5)) {
               return false;
            }

            if (OJrwxi(var3, var5) == null) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public mHq1VGiHAK XLXI1tMT(FontFamily var1) {
      return this.atlases.computeIfAbsent(var1.fontName(), var2 -> this.UBUFhzUck(var1));
   }

   public TextureSetup ZbA0sIZS(FontFamily var1, mHq1VGiHAK var2) {
      if (var2.textureSetup() != null) {
         return var2.textureSetup();
      }

      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var3 != null && var3.getTextureManager() != null) {
         Identifier var4 = Identifier.of("cataclysm", "ui/msdf/" + var1.path() + ".png");
         AbstractTexture var5 = var3.getTextureManager().getTexture(var4);
         if (var5 != null && var5.getGlTextureView() != null) {
            TextureSetup var6 = TextureSetup.of(var5.getGlTextureView(), RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
            this.atlases.put(var1.fontName(), var2.SOwENHYENm(var6));
            return var6;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public void draw(
      FontFamily var1,
      String var2,
      float var3,
      float var4,
      float var5,
      int var6,
      int var7,
      int var8,
      int var9,
      float var10,
      float var11,
      float var12,
      boolean var13,
      boolean var14,
      float var15,
      float var16,
      float var17,
      float var18,
      float var19
   ) {
      if (this.activeGraphics != null && var1 != null && var2 != null && !var2.isEmpty() && !(var5 <= 0.0F) && ykCOaWAjxu(var6, var7, var8, var9) > 0) {
         mHq1VGiHAK var20 = this.XLXI1tMT(var1);
         TextureSetup var21 = this.ZbA0sIZS(var1, var20);
         if (var21 != null) {
            try {
               GuiRenderState var22 = ((GuiGraphicsExtractorAccessor)this.activeGraphics).cataclysm$getGuiRenderState();
               int var23 = ((SMCD3SUYxlPMfQX)var22).cataclysm$getLayerSerial();
               Matrix3x2f var24 = kGFfU7tSDUVk.pose(this.activeGraphics);
               ScreenRect var25 = xIowZV9SYX0UZEsris.current();
               ys8esEGpmoIlCZbg var26 = new ys8esEGpmoIlCZbg(var22, var23, gqShJmIXzgyvdzy.of(var24), var25, var21);
               Km79vIsTLrJi var27 = this.frameBatches.get(var26);
               if (var27 == null) {
                  var27 = new Km79vIsTLrJi(var24, var21, var25, var20.distanceRange());
                  this.frameBatches.put(var26, var27);
                  var22.addPreparedTextElement(var27);
               }

               float var28 = var3;
               float var29 = var5 / var20.fontSize();
               int var30 = 0;

               while (var30 < var2.length()) {
                  int var31 = var2.codePointAt(var30);
                  var30 += Character.charCount(var31);
                  YRrHRkfCwA2iE var32 = OJrwxi(var20, var31);
                  if (var32 != null) {
                     if (var32.drawable()) {
                        float var33 = var28 + var32.xOffset() * var29;
                        float var34 = var4 + var32.yOffset() * var29;
                        float var35 = var32.width() * var29;
                        float var36 = var32.height() * var29;
                        var27.add(
                           var33,
                           var34,
                           var35,
                           var36,
                           var32,
                           vzUA8J0t4nb(var6),
                           vzUA8J0t4nb(var7),
                           vzUA8J0t4nb(var8),
                           vzUA8J0t4nb(var9),
                           var10,
                           var11,
                           var12,
                           var13,
                           var14,
                           var15,
                           var16,
                           var17,
                           var18,
                           var19
                        );
                     }

                     var28 += var32.advance() * var29;
                  }
               }
            } catch (RuntimeException var37) {
            }
         }
      }
   }

   public static Identifier WAqtFfJlA(String var0) {
      return Identifier.of("cataclysm", var0);
   }

   public void beginFrame(DrawContext var1) {
      if (this.activeGraphics != var1) {
         this.frameBatches.clear();
      }

      this.activeGraphics = var1;
   }

   public static UGRxFyFCOMW24x getInstance() {
      UGRxFyFCOMW24x var0 = instance;
      if (var0 == null) {
         synchronized (UGRxFyFCOMW24x.class) {
            var0 = instance;
            if (var0 == null) {
               var0 = new UGRxFyFCOMW24x();
               instance = var0;
            }
         }
      }

      return var0;
   }

   public void draw(FontFamily var1, String var2, float var3, float var4, float var5, int var6) {
      this.draw(var1, var2, var3, var4, var5, var6, var6, var6, var6, 0.0F, var3, var4, false, false, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   public static void closeInstance() {
      UGRxFyFCOMW24x var0 = instance;
      if (var0 != null) {
         var0.close();
         instance = null;
      }
   }

   public void flush() {
      this.activeGraphics = null;
      this.frameBatches.clear();
   }

   public float width(FontFamily var1, String var2, float var3) {
      if (var1 != null && var2 != null && !var2.isEmpty() && !(var3 <= 0.0F)) {
         mHq1VGiHAK var4 = this.XLXI1tMT(var1);
         if (!var4.mhXFEQFB()) {
            return 0.0F;
         }

         if (var2.codePointCount(0, var2.length()) == 1) {
            YRrHRkfCwA2iE var12 = OJrwxi(var4, var2.codePointAt(0));
            return var12 == null ? 0.0F : var12.advance() * (var3 / var4.fontSize());
         }

         A1dXKJ2dtRM var5 = new A1dXKJ2dtRM(var1.fontName(), var2, lCUOqcD(var3));
         Float var6 = this.widthCache.get(var5);
         if (var6 != null) {
            return var6;
         }

         float var7 = var3 / var4.fontSize();
         float var8 = 0.0F;
         int var9 = 0;

         while (var9 < var2.length()) {
            int var10 = var2.codePointAt(var9);
            var9 += Character.charCount(var10);
            YRrHRkfCwA2iE var11 = OJrwxi(var4, var10);
            if (var11 != null) {
               var8 += var11.advance() * var7;
            }
         }

         this.widthCache.put(var5, var8);
         return var8;
      } else {
         return 0.0F;
      }
   }

   public static YRrHRkfCwA2iE OJrwxi(mHq1VGiHAK var0, int var1) {
      return var1 >= 0 && var1 < var0.asciiGlyphs().length ? var0.asciiGlyphs()[var1] : var0.glyphs().get(var1);
   }
}
