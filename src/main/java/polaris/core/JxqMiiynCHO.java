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
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.util.Atlases;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.DrawContext;
import org.joml.Matrix3x2f;
import polaris.mixin.accessor.GuiGraphicsExtractorAccessor;

@esYAbDw
@VaQXV
@SRt3sbY
public final class JxqMiiynCHO implements AutoCloseable {
   public static volatile JxqMiiynCHO instance;
   public final Map<GwfQtg3gtqITu1mv, dLMAvTQQAkG> frameBatches;
   public static final VertexFormat EFFECT_ICON_VERTEX_FORMAT = VertexFormat.builder()
      .add("Position", VertexFormatElement.POSITION)
      .add("UV0", VertexFormatElement.UV0)
      .add("Color", VertexFormatElement.COLOR)
      .build();
   public DrawContext activeGraphics;
   public final Map<Identifier, KKhNLp5Pu2Y4tPjKgh> textures = new HashMap<>();
   public static final RenderPipeline EFFECT_ICON_PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(Ebe7zFbg5vy("pipeline/effect_icon"))
      .withVertexShader(Ebe7zFbg5vy("ui/effect_icon/effect_icon"))
      .withFragmentShader(Ebe7zFbg5vy("ui/effect_icon/effect_icon"))
      .withVertexFormat(EFFECT_ICON_VERTEX_FORMAT, DrawMode.QUADS)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withSampler("Sampler0")
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .build();

   public JxqMiiynCHO() {
      this.frameBatches = new LinkedHashMap<>(16);
   }

   public void HCfRQ8y0(DrawContext var1, JkPaotQpjMX7JIRV var2) {
      if (var1 != null && var2 != null && var2.visible()) {
         Sprite var3 = this.lQFF3p(var2);
         if (var3 != null) {
            LcXFTm0dhBo1Tj var4 = this.g0jAQMc(var3.getAtlasId());
            if (var4 != null) {
               BVpXhoEa8k var5 = new BVpXhoEa8k(
                  var2.x, var2.y, var2.size(), var3.getMinU(), var3.getMinV(), var3.getMaxU(), var3.getMaxV(), SRvm54U(var2.color())
               );

               try {
                  GuiRenderState var6 = ((GuiGraphicsExtractorAccessor)var1).cataclysm$getGuiRenderState();
                  int var7 = ((SMCD3SUYxlPMfQX)var6).cataclysm$getLayerSerial();
                  Matrix3x2f var8 = kGFfU7tSDUVk.pose(var1);
                  GwfQtg3gtqITu1mv var9 = new GwfQtg3gtqITu1mv(var6, var7, var4.id(), pvXucrN1GHmPSvm.of(var8));
                  dLMAvTQQAkG var10 = this.frameBatches.get(var9);
                  if (var10 == null) {
                     var10 = new dLMAvTQQAkG(var8, var4, xIowZV9SYX0UZEsris.current());
                     var10.add(var5);
                     this.frameBatches.put(var9, var10);
                     var6.addSimpleElement(var10);
                  } else {
                     var10.add(var5);
                  }
               } catch (RuntimeException var11) {
               }
            }
         }
      }
   }

   @Override
   public void close() {
      this.frameBatches.clear();
      this.textures.clear();
      this.activeGraphics = null;
   }

   public static void closeInstance() {
      JxqMiiynCHO var0 = instance;
      if (var0 != null) {
         var0.close();
         instance = null;
      }
   }

   public static Identifier Ebe7zFbg5vy(String var0) {
      return Identifier.of("cataclysm", var0);
   }

   public void barrier() {
      this.frameBatches.clear();
   }

   public Sprite lQFF3p(JkPaotQpjMX7JIRV var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var1.effect() != null) {
         SpriteAtlasTexture var3 = var2.getAtlasManager().getAtlasTexture(Atlases.GUI);
         Identifier var4 = InGameHud.getEffectTexture(var1.effect());
         return var3.getSprite(var4);
      } else {
         return null;
      }
   }

   public void enqueue(JkPaotQpjMX7JIRV var1) {
      this.HCfRQ8y0(this.activeGraphics, var1);
   }

   public void beginFrame(DrawContext var1) {
      if (this.activeGraphics != var1) {
         this.frameBatches.clear();
      }

      this.activeGraphics = var1;
   }

   public static JxqMiiynCHO getInstance() {
      JxqMiiynCHO var0 = instance;
      if (var0 == null) {
         synchronized (JxqMiiynCHO.class) {
            var0 = instance;
            if (var0 == null) {
               var0 = new JxqMiiynCHO();
               instance = var0;
            }
         }
      }

      return var0;
   }

   public static int SRvm54U(int var0) {
      return (var0 & 0xFF000000) == 0 && (var0 & 16777215) != 0 ? var0 | 0xFF000000 : var0;
   }

   public LcXFTm0dhBo1Tj g0jAQMc(Identifier var1) {
      if (var1 == null) {
         return null;
      }

      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var2.getTextureManager() != null) {
         AbstractTexture var3 = var2.getTextureManager().getTexture(var1);
         if (var3 != null && var3.getGlTextureView() != null) {
            KKhNLp5Pu2Y4tPjKgh var4 = this.textures.get(var1);
            if (var4 != null && var4.texture() == var3) {
               return var4.value();
            }

            TextureSetup var5 = TextureSetup.of(var3.getGlTextureView(), RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
            LcXFTm0dhBo1Tj var6 = new LcXFTm0dhBo1Tj(var1, var5);
            this.textures.put(var1, new KKhNLp5Pu2Y4tPjKgh(var3, var6));
            return var6;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public void flush() {
      this.activeGraphics = null;
      this.frameBatches.clear();
   }
}
