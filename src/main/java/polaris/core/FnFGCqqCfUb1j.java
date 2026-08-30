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
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.render.item.KeyedItemRenderState;
import net.minecraft.item.ItemStack;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.util.math.Direction;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.Vector2f;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.render.model.json.Transformation;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.client.render.item.ItemRenderState.Glint;
import net.minecraft.client.render.item.ItemRenderState.LayerRenderState;
import org.joml.Matrix3x2f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.lwjgl.system.MemoryStack;
import polaris.mixin.accessor.ItemLayerRenderStateAccessor;
import polaris.mixin.accessor.ItemStackRenderStateAccessor;

@VaQXV
@dtp3NYrM8Z
public final class FnFGCqqCfUb1j implements AutoCloseable {
   public static final float SHADE_SIDE_LIGHT = 0.9F;
   public static final VertexFormat ITEM_VERTEX_FORMAT = VertexFormat.builder()
      .add("Position", VertexFormatElement.POSITION)
      .add("UV0", VertexFormatElement.UV0)
      .add("Color", VertexFormatElement.COLOR)
      .add("LineWidth", VertexFormatElement.LINE_WIDTH)
      .build();
   public int preparedQuadCount;
   public static final float PRESERVED_MODEL_DEPTH_EPSILON = 0.02F;
   public boolean paramsDirty;
   public lnQpg1K5UPfqnpBpa lastServerCacheKey;
   public final Map<oS5VWzn6hFsu9K4k, jla5cT5kKz> frameBatches;
   public DrawContext activeGraphics;
   public final Map<Ue7oErft6t6xM0m, VMA7JBDKFdEZ8L> geometryCache;
   public GpuBuffer paramsBuffer;
   public static final float SHADE_UP = 0.98F;
   public static final float SHADE_SIDE = 0.84F;
   public static final float SHADE_DOWN = 0.72F;
   public static final int UNIFORM_BYTES = 32768;
   public static final int MAX_GEOMETRY_CACHE_ENTRIES = 512;
   public static final int FLOATS_PER_PARAM = 4;
   public static final float PRESERVED_MODEL_SCALE_CAP = 1.08F;
   public static volatile FnFGCqqCfUb1j instance;
   public static final RenderPipeline ITEM_PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(POLVXX("pipeline/item"))
      .withVertexShader(POLVXX("ui/item/item"))
      .withFragmentShader(POLVXX("ui/item/item"))
      .withVertexFormat(ITEM_VERTEX_FORMAT, DrawMode.QUADS)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withSampler("Sampler0")
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .withUniform("ItemParamsArray", UniformType.UNIFORM_BUFFER)
      .build();
   public static final int MAX_ITEM_QUADS = 2048;
   public static final float MIN_VISIBLE_AREA = 2.0E-6F;
   public final float[] preparedGlints;
   public static final float SHADE_SIDE_DARK = 0.78F;
   public static final float MIN_BOUNDS_SPAN = 1.0E-4F;
   public final Map<Identifier, lSLpFixyiqdi> textures = new HashMap<>();

   public FnFGCqqCfUb1j() {
      this.geometryCache = new LinkedHashMap<Ue7oErft6t6xM0m, VMA7JBDKFdEZ8L>(256, 0.75F, true) {
         @Override
         public boolean removeEldestEntry(Entry<Ue7oErft6t6xM0m, VMA7JBDKFdEZ8L> var1) {
            return this.size() > 512;
         }
      };
      this.frameBatches = new LinkedHashMap<>(32);
      this.preparedGlints = new float[2048];
   }

   public static boolean aNhTmInF0lyW(BakedQuad var0) {
      return var0 != null && var0.sprite() != null && var0.sprite().getContents() != null && var0.sprite().getContents().getId() != null
         ? "minecraft:item/potion_overlay".equals(var0.sprite().getContents().getId().toString())
         : false;
   }

   public static Vector3f oyCy6aR(Vector3fc var0, Matrix4f var1) {
      return new Vector3f(var0).mulPosition(var1);
   }

   public void IeaOXczjh() {
      if (this.paramsBuffer != null) {
         this.paramsBuffer.close();
         this.paramsBuffer = null;
      }
   }

   public static boolean VZiYuHW4(ItemStack var0) {
      return var0 != null && !var0.isEmpty() && var0.contains(DataComponentTypes.POTION_CONTENTS);
   }

   public static Identifier POLVXX(String var0) {
      return Identifier.of("cataclysm", var0);
   }

   public void yBpyLK(DrawContext var1, juVToqnB3l3FffU var2) {
      if (var1 != null && var2 != null && var2.visible()) {
         MinecraftClient var3 = MinecraftClient.getInstance();
         if (var3 != null && var3.getItemModelManager() != null) {
            this.Ya3fzJlaIoa(var3);

            try {
               this.Dus3oqNl(var1, var2);
            } catch (RuntimeException var5) {
            }
         }
      }
   }

   public int reserve(float var1) {
      int var2 = this.preparedQuadCount;
      if (var2 == 2048) {
         return -1;
      }

      this.preparedGlints[var2] = var1;
      this.preparedQuadCount++;
      this.paramsDirty = true;
      return var2;
   }

   public void bindParams(RenderPass var1) {
      if (var1 != null && this.preparedQuadCount != 0) {
         GpuBuffer var2 = this.qpan6mDmpOpS();
         if (var2 != null) {
            var1.setUniform("ItemParamsArray", var2);
         }
      }
   }

   public static float KbSNuwcONNP(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      return Math.abs(BwLdf0m(var0, var1, var2, var3) + BwLdf0m(var2, var3, var4, var5) + BwLdf0m(var4, var5, var6, var7) + BwLdf0m(var6, var7, var0, var1))
         * 0.5F;
   }

   @Override
   public void close() {
      this.frameBatches.clear();
      this.preparedQuadCount = 0;
      this.geometryCache.clear();
      this.textures.clear();
      this.activeGraphics = null;
      this.IeaOXczjh();
   }

   public GpuBuffer jUTegS2i2ra() {
      if (this.paramsBuffer != null && !this.paramsBuffer.isClosed() && this.paramsBuffer.size() >= 32768L) {
         return this.paramsBuffer;
      }

      this.IeaOXczjh();

      try {
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_item_params", 136, 32768L);
         return this.paramsBuffer;
      } catch (RuntimeException var2) {
         return null;
      }
   }

   public static float BwLdf0m(float var0, float var1, float var2, float var3) {
      return var0 * var3 - var2 * var1;
   }

   public static int FKtyBW(BakedQuad var0, int[] var1, ItemStack var2) {
      int var3 = -1;
      if (var0.hasTint()) {
         int var4 = var0.tintIndex();
         if (var4 >= 0 && var4 < var1.length) {
            var3 = MmLaDMx6HPF(var1[var4]);
         }

         if (VZiYuHW4(var2) && !aNhTmInF0lyW(var0)) {
            return -1;
         }

         if (NGcq7rO(var3) && aNhTmInF0lyW(var0)) {
            var3 = mQISgmg(var2, var3);
         }
      }

      return var3;
   }

   public c2LjOoCglxWpiJJ K7VkPcXq5qGl(BakedQuad var1, Matrix4f var2, int var3, boolean var4, boolean var5) {
      Vector3fc var6 = var1.position0();
      Vector3fc var7 = var1.position1();
      Vector3fc var8 = var1.position2();
      Vector3fc var9 = var1.position3();
      Vector3f var10 = oyCy6aR(var6, var2);
      Vector3f var11 = oyCy6aR(var7, var2);
      Vector3f var12 = oyCy6aR(var8, var2);
      Vector3f var13 = oyCy6aR(var9, var2);
      long var14 = var1.packedUV0();
      long var16 = var1.packedUV1();
      long var18 = var1.packedUV2();
      long var20 = var1.packedUV3();
      float var22 = (var10.z + var11.z + var12.z + var13.z) * 0.25F;
      int var23 = var5 ? zsdcitiBZXE(var3, OxcZkobGNZZ(var1.face())) : var3;
      return new c2LjOoCglxWpiJJ(
         var1.sprite().getAtlasId(),
         var10.x,
         var10.y,
         Vector2f.getX(var14),
         Vector2f.getY(var14),
         var11.x,
         var11.y,
         Vector2f.getX(var16),
         Vector2f.getY(var16),
         var12.x,
         var12.y,
         Vector2f.getX(var18),
         Vector2f.getY(var18),
         var13.x,
         var13.y,
         Vector2f.getX(var20),
         Vector2f.getY(var20),
         var23,
         var4,
         var22,
         KbSNuwcONNP(var10.x, var10.y, var11.x, var11.y, var12.x, var12.y, var13.x, var13.y),
         var10.z,
         var11.z,
         var12.z,
         var13.z
      );
   }

   public xjlvkvxv1s38xjMet pKjHzLrYmGou(Identifier var1) {
      if (var1 == null) {
         return null;
      }

      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 == null) {
         return null;
      }

      TextureManager var3 = var2.getTextureManager();
      if (var3 == null) {
         return null;
      }

      AbstractTexture var4 = var3.getTexture(var1);
      if (var4 != null && var4.getGlTextureView() != null) {
         lSLpFixyiqdi var5 = this.textures.get(var1);
         if (var5 != null && var5.texture() == var4) {
            return var5.value();
         }

         TextureSetup var6 = TextureSetup.of(var4.getGlTextureView(), RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
         xjlvkvxv1s38xjMet var7 = new xjlvkvxv1s38xjMet(var1, var6);
         this.textures.put(var1, new lSLpFixyiqdi(var4, var7));
         return var7;
      } else {
         return null;
      }
   }

   public void Ni5XL9t(List<c2LjOoCglxWpiJJ> var1, RE9rcb2JsUBSM6k var2, LayerRenderState var3, ItemStack var4) {
      if (var3 != null) {
         List var5 = var3.getQuads();
         if (!var5.isEmpty()) {
            ItemLayerRenderStateAccessor var6 = (ItemLayerRenderStateAccessor)var3;
            Glint var7 = var6.cataclysm$getFoilType();
            boolean var8 = var7 != Glint.NONE;
            int[] var9 = rOjUbQvanV9(var3, var6, bRMu5qskEbS(var5));
            Matrix4f var10 = this.S1goNau(var6);
            boolean var11 = var6.cataclysm$getUsesBlockLight();
            if (var11) {
               var2.GVX7c0UvBS();
            }

            for (BakedQuad var13 : (List<BakedQuad>)(List<?>)var5) {
               c2LjOoCglxWpiJJ var14 = this.K7VkPcXq5qGl(var13, var10, FKtyBW(var13, var9, var4), var8, var11);
               if (!(var14.area() < 2.0E-6F)) {
                  var2.BG1TdDTnPgbo(var14.x0(), var14.y0(), var14.z0());
                  var2.BG1TdDTnPgbo(var14.x1(), var14.y1(), var14.z1());
                  var2.BG1TdDTnPgbo(var14.x2(), var14.y2(), var14.z2());
                  var2.BG1TdDTnPgbo(var14.x3(), var14.y3(), var14.z3());
                  var1.add(var14);
               }
            }
         }
      }
   }

   public ByteBuffer srnQ7g6TD(MemoryStack var1) {
      int var2 = Math.max(1, this.preparedQuadCount) * 4 * 4;
      ByteBuffer var3 = var1.calloc(var2);
      float var4 = (float)(System.nanoTime() % 30000000000L) / 1.0E9F;

      for (int var5 = 0; var5 < this.preparedQuadCount; var5++) {
         int var6 = var5 * 4 * 4;
         var3.putFloat(var6, this.preparedGlints[var5]);
         var3.putFloat(var6 + 4, var4);
         var3.putFloat(var6 + 8, 0.0F);
         var3.putFloat(var6 + 12, 0.0F);
      }

      var3.position(0);
      return var3;
   }

   public void qvJuFY8(
      GuiRenderState var1,
      int var2,
      Matrix3x2f var3,
      qhnvhok6sdLxIhIWU var4,
      xjlvkvxv1s38xjMet var5,
      wdvbOZyZuft1fOlxF var6,
      float var7,
      float var8,
      float var9,
      int var10,
      float var11
   ) {
      oS5VWzn6hFsu9K4k var12 = new oS5VWzn6hFsu9K4k(var1, var2, var5.id(), var4);
      jla5cT5kKz var13 = this.frameBatches.get(var12);
      if (var13 == null) {
         var13 = new jla5cT5kKz(var3, var5);
         var13.add(var6, var7, var8, var9, var10, var11);
         this.frameBatches.put(var12, var13);
         var1.addSimpleElement(var13);
      } else {
         var13.add(var6, var7, var8, var9, var10, var11);
      }
   }

   public KeyedItemRenderState H8wM7adVAIUg(MinecraftClient var1, ItemStack var2, int var3) {
      KeyedItemRenderState var4 = new KeyedItemRenderState();
      var1.getItemModelManager().clearAndUpdate(var4, var2, ItemDisplayContext.GUI, var1.world, var1.player, var3);
      return var4;
   }

   public static int bRMu5qskEbS(List<BakedQuad> var0) {
      int var1 = 0;

      for (BakedQuad var3 : var0) {
         if (var3.hasTint()) {
            var1 = Math.max(var1, var3.tintIndex() + 1);
         }
      }

      return var1;
   }

   public wdvbOZyZuft1fOlxF LXwZJCV(c2LjOoCglxWpiJJ var1, CIuNkE2UvyGuQpdqlQ var2) {
      return new wdvbOZyZuft1fOlxF(
         var1.atlas(),
         var2.bpNSo7AUakD(var1.x0()),
         var2.ZQcmFcXduMs(var1.y0()),
         var1.u0(),
         var1.v0(),
         var2.bpNSo7AUakD(var1.x1()),
         var2.ZQcmFcXduMs(var1.y1()),
         var1.u1(),
         var1.v1(),
         var2.bpNSo7AUakD(var1.x2()),
         var2.ZQcmFcXduMs(var1.y2()),
         var1.u2(),
         var1.v2(),
         var2.bpNSo7AUakD(var1.x3()),
         var2.ZQcmFcXduMs(var1.y3()),
         var1.u3(),
         var1.v3(),
         var1.tint(),
         var1.foil()
      );
   }

   public void prepareBuffers() {
      if (this.preparedQuadCount != 0 && this.paramsDirty) {
         GpuBuffer var1 = this.jUTegS2i2ra();
         if (var1 != null) {
            try {
               MemoryStack var2 = MemoryStack.stackPush();

               try {
                  ByteBuffer var3 = this.srnQ7g6TD(var2);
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

   public static int zsdcitiBZXE(int var0, float var1) {
      var0 = MmLaDMx6HPF(var0);
      int var2 = var0 >>> 24 & 0xFF;
      int var3 = yi2AbzVksmlw(Math.round((var0 >>> 16 & 0xFF) * var1), 0, 255);
      int var4 = yi2AbzVksmlw(Math.round((var0 >>> 8 & 0xFF) * var1), 0, 255);
      int var5 = yi2AbzVksmlw(Math.round((var0 & 0xFF) * var1), 0, 255);
      return var2 << 24 | var3 << 16 | var4 << 8 | var5;
   }

   public static void closeInstance() {
      FnFGCqqCfUb1j var0 = instance;
      if (var0 != null) {
         var0.close();
         instance = null;
      }
   }

   public static boolean NGcq7rO(int var0) {
      return MmLaDMx6HPF(var0) == -1;
   }

   public static int yi2AbzVksmlw(int var0, int var1, int var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public VMA7JBDKFdEZ8L naKu3dXo(MinecraftClient var1, juVToqnB3l3FffU var2) {
      KeyedItemRenderState var3 = this.H8wM7adVAIUg(var1, var2.stack(), var2.seed());
      Ue7oErft6t6xM0m var4 = Ue7oErft6t6xM0m.of(var2.stack(), var2.seed(), var3.getModelKey());
      VMA7JBDKFdEZ8L var5 = this.geometryCache.get(var4);
      if (var5 != null) {
         return var5;
      }

      VMA7JBDKFdEZ8L var6 = this.Y7lxeRGFS(var2.stack(), var3);
      if (!var6.animated()) {
         this.geometryCache.put(var4, var6);
      }

      return var6;
   }

   public void beginFrame(DrawContext var1) {
      if (this.activeGraphics != var1) {
         this.frameBatches.clear();
      }

      this.activeGraphics = var1;
   }

   public static float OxcZkobGNZZ(Direction var0) {
      if (var0 == null) {
         return 0.84F;
      }

      return switch (var0) {
         case UP -> 0.98F;
         case DOWN -> 0.72F;
         case NORTH -> 0.9F;
         case SOUTH -> 0.84F;
         case EAST, WEST -> 0.78F;
         default -> throw new MatchException(null, null);
      };
   }

   public void Ya3fzJlaIoa(MinecraftClient var1) {
      lnQpg1K5UPfqnpBpa var2 = lnQpg1K5UPfqnpBpa.of(var1);
      if (!var2.equals(this.lastServerCacheKey)) {
         this.geometryCache.clear();
         this.textures.clear();
         this.lastServerCacheKey = var2;
      }
   }

   public Matrix4f S1goNau(ItemLayerRenderStateAccessor var1) {
      net.minecraft.client.util.math.MatrixStack.Entry var2 = new net.minecraft.client.util.math.MatrixStack().peek();
      Transformation var3 = var1.cataclysm$getItemTransform();
      if (var3 == null) {
         var3 = Transformation.IDENTITY;
      }

      var3.apply(false, var2);
      return new Matrix4f(var2.getPositionMatrix());
   }

   public void Dus3oqNl(DrawContext var1, juVToqnB3l3FffU var2) {
      float var3 = var2.size() / 16.0F;
      if (!(var3 <= 0.0F)) {
         var1.getMatrices().pushMatrix();

         try {
            var1.getMatrices().translate(var2.x, var2.y);
            var1.getMatrices().scale(var3);
            var1.drawItem(var2.stack(), 0, 0, var2.seed());
         } finally {
            var1.getMatrices().popMatrix();
         }
      }
   }

   public static int WbfJUbW(int var0, int var1, float var2) {
      var0 = MmLaDMx6HPF(var0);
      var1 = MmLaDMx6HPF(var1);
      int var3 = Math.round((var0 >>> 24 & 0xFF) * ((var1 >>> 24 & 0xFF) / 255.0F) * var2);
      int var4 = (var0 >>> 16 & 0xFF) * (var1 >>> 16 & 0xFF) / 255;
      int var5 = (var0 >>> 8 & 0xFF) * (var1 >>> 8 & 0xFF) / 255;
      int var6 = (var0 & 0xFF) * (var1 & 0xFF) / 255;
      return yi2AbzVksmlw(var3, 0, 255) << 24 | var4 << 16 | var5 << 8 | var6;
   }

   public void flush() {
      this.activeGraphics = null;
      this.frameBatches.clear();
   }

   public VMA7JBDKFdEZ8L Y7lxeRGFS(ItemStack var1, ItemRenderState var2) {
      ItemStackRenderStateAccessor var3 = (ItemStackRenderStateAccessor)var2;
      LayerRenderState[] var4 = var3.cataclysm$getLayers();
      int var5 = Math.min(var3.cataclysm$getActiveLayerCount(), var4.length);

      for (int var6 = 0; var6 < var5; var6++) {
         if (this.zMeOlMkxGWM(var4[var6])) {
            return new VMA7JBDKFdEZ8L(List.of(), var2.isAnimated(), true);
         }
      }

      ArrayList var12 = new ArrayList(Math.max(8, var5 * 8));
      RE9rcb2JsUBSM6k var7 = new RE9rcb2JsUBSM6k();

      for (int var8 = 0; var8 < var5; var8++) {
         this.Ni5XL9t(var12, var7, var4[var8], var1);
      }

      var12.sort(Comparator.comparingDouble(c2LjOoCglxWpiJJ::depth));
      CIuNkE2UvyGuQpdqlQ var13 = CIuNkE2UvyGuQpdqlQ.tAbrMBm(var7);
      ArrayList var9 = new ArrayList(var12.size());

      for (c2LjOoCglxWpiJJ var11 : (List<c2LjOoCglxWpiJJ>)(List<?>)var12) {
         var9.add(this.LXwZJCV(var11, var13));
      }

      return new VMA7JBDKFdEZ8L(List.copyOf(var9), var2.isAnimated(), false);
   }

   public static int MmLaDMx6HPF(int var0) {
      return (var0 & 0xFF000000) == 0 && (var0 & 16777215) != 0 ? var0 | 0xFF000000 : var0;
   }

   public void enqueue(juVToqnB3l3FffU var1) {
      this.yBpyLK(this.activeGraphics, var1);
   }

   public void clearCaches() {
      this.geometryCache.clear();
      this.textures.clear();
   }

   public static FnFGCqqCfUb1j getInstance() {
      FnFGCqqCfUb1j var0 = instance;
      if (var0 == null) {
         synchronized (FnFGCqqCfUb1j.class) {
            var0 = instance;
            if (var0 == null) {
               var0 = new FnFGCqqCfUb1j();
               instance = var0;
            }
         }
      }

      return var0;
   }

   public boolean isItemPipeline(RenderPipeline var1) {
      return var1 == ITEM_PIPELINE;
   }

   public static int mQISgmg(ItemStack var0, int var1) {
      if (var0 != null && !var0.isEmpty()) {
         PotionContentsComponent var2 = (PotionContentsComponent)var0.get(DataComponentTypes.POTION_CONTENTS);
         return var2 == null ? var1 : 0xFF000000 | var2.getColor() & 16777215;
      } else {
         return var1;
      }
   }

   public boolean zMeOlMkxGWM(LayerRenderState var1) {
      if (var1 == null) {
         return false;
      }

      ItemLayerRenderStateAccessor var2 = (ItemLayerRenderStateAccessor)var1;
      return var2.cataclysm$getSpecialRenderer() != null;
   }

   public GpuBuffer qpan6mDmpOpS() {
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.prepareBuffers();
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.IeaOXczjh();
      MemoryStack var1 = MemoryStack.stackPush();

      GpuBuffer var3;
      try {
         ByteBuffer var2 = this.srnQ7g6TD(var1);
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_item_params", 128, var2);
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

   private static int[] rOjUbQvanV9(LayerRenderState var0, ItemLayerRenderStateAccessor var1, int var2) {
      int[] var3 = var1.cataclysm$getTintLayers();
      if (var3 == null || var3.length < var2) {
         var3 = var0.initTints(var2);
      }

      return var3;
   }

   public void beginGuiFrame() {
      this.preparedQuadCount = 0;
      this.paramsDirty = false;
   }
}
