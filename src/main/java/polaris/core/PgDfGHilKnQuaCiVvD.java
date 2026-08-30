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


import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import org.joml.Matrix3x2f;
import polaris.mixin.accessor.GuiGraphicsExtractorAccessor;

@dtp3NYrM8Z
@esYAbDw
public final class PgDfGHilKnQuaCiVvD implements AutoCloseable {
   public final Map<RYyN9i9OFYpDylp, UDZQskZQFityEn> frameBatches;
   public DrawContext activeGraphics;
   public final DbcRMbzvVlAps fontManager = new DbcRMbzvVlAps();
   public static final RenderPipeline TEXT_PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(tUdVBzsRCM("pipeline/text_atlas"))
      .withVertexShader(tUdVBzsRCM("ui/shared/text_atlas"))
      .withFragmentShader(tUdVBzsRCM("ui/text_atlas/text_atlas"))
      .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withSampler("Sampler0")
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .build();
   public static final RenderPipeline TEXT_FADE_PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(tUdVBzsRCM("pipeline/text_atlas_fade"))
      .withVertexShader(tUdVBzsRCM("ui/shared/text_atlas"))
      .withFragmentShader(tUdVBzsRCM("ui/text_atlas_fade/text_atlas_fade"))
      .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withSampler("Sampler0")
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .build();
   public static volatile PgDfGHilKnQuaCiVvD instance;

   public PgDfGHilKnQuaCiVvD() {
      this.frameBatches = new LinkedHashMap<>(64);
   }

   @Override
   public void close() {
      this.activeGraphics = null;
      this.frameBatches.clear();
      this.fontManager.close();
   }

   public void beginFrame(DrawContext var1) {
      if (this.activeGraphics != var1) {
         this.frameBatches.clear();
      }

      this.activeGraphics = var1;
   }

   public void flush() {
      this.activeGraphics = null;
      this.frameBatches.clear();
      this.fontManager.closeEvicted();
   }

   public static PgDfGHilKnQuaCiVvD getInstance() {
      PgDfGHilKnQuaCiVvD var0 = instance;
      if (var0 == null) {
         synchronized (PgDfGHilKnQuaCiVvD.class) {
            var0 = instance;
            if (var0 == null) {
               var0 = new PgDfGHilKnQuaCiVvD();
               instance = var0;
            }
         }
      }

      return var0;
   }

   public static Identifier tUdVBzsRCM(String var0) {
      return Identifier.of("cataclysm", var0);
   }

   public void enqueue(grmaxNqYkNnPQYQ7FG var1) {
      this.BDAhbP(this.activeGraphics, var1);
   }

   public float width(String var1, String var2, float var3) {
      return var2 != null && !var2.isEmpty() ? this.fontManager.strike(var1, var3).width(var2) : 0.0F;
   }

   public void BDAhbP(DrawContext var1, grmaxNqYkNnPQYQ7FG var2) {
      if (var1 != null && var2 != null) {
         grmaxNqYkNnPQYQ7FG var3 = var2;
         if (var3.visible()) {
            try {
               eHzhmzCQ5qiZAhhAdQ var4 = this.fontManager.strike(var3.fontName(), var3.size());
               Matrix3x2f var5 = kGFfU7tSDUVk.pose(var1);
               zcTAuUqSLuUeDQXWQF var6 = var4.layout(var3.text());
               if (var6.empty()) {
                  return;
               }

               var4.uploadDirtyPages();
               GuiRenderState var7 = ((GuiGraphicsExtractorAccessor)var1).cataclysm$getGuiRenderState();
               int var8 = ((SMCD3SUYxlPMfQX)var7).cataclysm$getLayerSerial();
               cRp4F7m1hgkzdk var9 = cRp4F7m1hgkzdk.of(var5);
               ScreenRect var10 = xIowZV9SYX0UZEsris.current();
               RenderPipeline var11 = var3.hasHorizontalFade() ? TEXT_FADE_PIPELINE : TEXT_PIPELINE;

               for (gtPjuhqYDbW8Tz var13 : var6.pages()) {
                  if (!var13.glyphs().isEmpty()) {
                     RYyN9i9OFYpDylp var14 = new RYyN9i9OFYpDylp(var7, var8, var13.page(), var9, var10, var11);
                     UDZQskZQFityEn var15 = this.frameBatches.get(var14);
                     if (var15 == null) {
                        var15 = new UDZQskZQFityEn(var5, var13.page(), var10, var11);
                        this.frameBatches.put(var14, var15);
                        var7.addPreparedTextElement(var15);
                     }

                     var15.add(
                        var13.glyphs(),
                        var3.x,
                        var3.y,
                        var3.colorTopLeft(),
                        var3.colorTopRight(),
                        var3.colorBottomRight(),
                        var3.colorBottomLeft(),
                        var3.rotationDegrees(),
                        var3.rotationOriginX(),
                        var3.rotationOriginY(),
                        var3.fadeLeft(),
                        var3.fadeRight(),
                        var3.fadeLeftX(),
                        var3.fadeRightX(),
                        var3.fadeWidth(),
                        var3.fadeLeftStrength(),
                        var3.fadeRightStrength()
                     );
                  }
               }
            } catch (RuntimeException var16) {
            }
         }
      }
   }

   public static void closeInstance() {
      PgDfGHilKnQuaCiVvD var0 = instance;
      if (var0 != null) {
         var0.close();
         instance = null;
      }
   }

   public void draw(DrawContext var1, grmaxNqYkNnPQYQ7FG var2) {
      this.beginFrame(var1);
      this.enqueue(var2);
      this.flush();
   }

   public ljoH388M0JbQVpu glyphLayout(String var1, String var2, float var3) {
      if (var2 != null && !var2.isEmpty() && !(var3 <= 0.0F)) {
         try {
            eHzhmzCQ5qiZAhhAdQ var4 = this.fontManager.strike(var1, var3);
            zcTAuUqSLuUeDQXWQF var5 = var4.layout(var2);
            if (var5.empty()) {
               return ljoH388M0JbQVpu.EMPTY;
            }

            var4.uploadDirtyPages();
            ArrayList var6 = new ArrayList(var5.pages().size());

            for (gtPjuhqYDbW8Tz var8 : var5.pages()) {
               ArrayList var9 = new ArrayList(var8.glyphs().size());

               for (LntBFtxDDkr38Q var11 : var8.glyphs()) {
                  var9.add(new nkvpP0SIhx6(var11.x0(), var11.y0(), var11.x1(), var11.y1(), var11.u0(), var11.v0(), var11.u1(), var11.v1()));
               }

               var6.add(new T6vV4BYfCRya(var8.page().textureSetup(), var9));
            }

            return new ljoH388M0JbQVpu(var6, var5.width(), var5.height());
         } catch (RuntimeException var12) {
            return ljoH388M0JbQVpu.EMPTY;
         }
      } else {
         return ljoH388M0JbQVpu.EMPTY;
      }
   }
}
