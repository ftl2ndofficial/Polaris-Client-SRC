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
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.entity.LivingEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.Pair;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import polaris.mixin.accessor.MixinRenderPipelines;

@SRt3sbY
@Ml5nP
@dtp3NYrM8Z
@esYAbDw
public final class U40czXlVcs implements MinecraftInstance {
   public static final List<vONkeGIUMVuF> LINE_DEPTH = new ArrayList<>();
   public static final List<ReZGghXDmy9pDoK> QUAD = new ArrayList<>();
   public static Quaternionf lastCameraRotation = new Quaternionf();
   public static final Matrix4f lastModMat = new Matrix4f();
   public static final List<vONkeGIUMVuF> LINE_OVERLAY = new ArrayList<>();
   public static final int TARGET_ESP_CIRCLE_SEGMENTS = 40;
   public static final List<EHGaPFfzN7MwJhkiL> GRADIENT_QUAD = new ArrayList<>();
   public static final RenderLayer cataclysm_lines_NO_DEPTH = hXLKEX5ok6BQVO.create(
      "rendertype/cataclysm_lines_no_depth",
      256,
      RenderPipeline.builder(new Snippet[]{U40czXlVcs.cataclysm_lines_SNIPPET})
         .withLocation("pipelines/cataclysm_lines_no_depth")
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .build()
   );
   public static float espSpeed = 1.0F;
   public static final Vector3f LINE_NORMAL = new Vector3f();
   public static final List<ReZGghXDmy9pDoK> QUAD_DEPTH = new ArrayList<>();
   public static float prevEspValue;
   public static final RenderLayer cataclysm_lines_OVERLAY = hXLKEX5ok6BQVO.create(
      "rendertype/cataclysm_lines_overlay",
      256,
      RenderPipeline.builder(new Snippet[]{U40czXlVcs.cataclysm_lines_SNIPPET})
         .withLocation("pipelines/cataclysm_lines_overlay")
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .build()
   );
   public static Entry lastWorldSpaceEntry = new MatrixStack().peek();
   public static final Matrix4f lastWorldSpaceMatrix = new Matrix4f();
   public static final Matrix4f lastProjMat = new Matrix4f();
   public static final double MAX_SAFE_COORD = 3.0E7;
   public static float lastTickDelta = 1.0F;
   public static final List<vONkeGIUMVuF> LINE = new ArrayList<>();
   public static final BlendFunction STANDARD_BLEND = new BlendFunction(
      SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ONE, DestFactor.ZERO
   );
   public static final Map<VoxelShape, List<Box>> SHAPE_BOXES = new HashMap<>();
   public static float espValue = 1.0F;
   public static final Snippet cataclysm_lines_SNIPPET = RenderPipeline.builder(new Snippet[]{MixinRenderPipelines.cataclysm$getLinesSnippet()})
      .withBlend(STANDARD_BLEND)
      .withDepthWrite(false)
      .withCull(false)
      .buildSnippet();
   public static double smoothY2 = 0.0;
   public static boolean flipSpeed;
   public static final RenderLayer cataclysm_filled_BOX_NO_DEPTH = hXLKEX5ok6BQVO.create(
      "rendertype/cataclysm_filled_box_no_depth",
      256,
      RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
         .withLocation("pipelines/cataclysm_filled_box_no_depth")
         .withBlend(STANDARD_BLEND)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .build()
   );
   public static float circleStep;
   public static final List<EHGaPFfzN7MwJhkiL> GRADIENT_QUAD_DEPTH = new ArrayList<>();
   public static final Map<VoxelShape, Pair<List<Box>, List<vONkeGIUMVuF>>> SHAPE_OUTLINES = new HashMap<>();
   public static Vec3d lastCameraPos = Vec3d.ZERO;
   public static double smoothY = 0.0;

   public U40czXlVcs() {
   }

   public static void render(eCxp6c9nLhwvCfxAZ var0) {
      onWorldRender(var0);
   }

   public static void capture(Matrix4fc var0, Matrix4fc var1, Vec3d var2) {
      if (var0 != null) {
         lastProjMat.set(var0);
      }

      if (var1 != null) {
         lastModMat.set(var1);
         lastWorldSpaceMatrix.set(var1);
      }

      if (var2 != null && nQ2Nr9Iyl(var2)) {
         lastCameraPos = var2;
      }
   }

   public static double MkYehs(double var0) {
      double var2 = (Math.sin(var0) + 1.0) / 2.0;
      return edDLMzunYa(var2);
   }

   public static float getPrevEspValue() {
      return prevEspValue;
   }

   public static void drawBox(Box var0, int var1, float var2) {
      drawBox(var0, var1, var2, true, true, false);
   }

   public static void drawShapeAlternative(BlockPos var0, VoxelShape var1, int var2, float var3, boolean var4, boolean var5) {
      Vec3d var6 = Vec3d.of(var0);
      Pair var7 = SHAPE_OUTLINES.computeIfAbsent(
         var1,
         var0x -> {
            ArrayList var1x = new ArrayList();
            var0x.forEachEdge(
               (var1xx, var3x, var5x, var7x, var9, var11) -> var1x.add(
                  new vONkeGIUMVuF(null, new Vec3d(var1xx, var3x, var5x), new Vec3d(var7x, var9, var11), 0, 0, 0.0F)
               )
            );
            return new Pair(var0x.getBoundingBoxes(), var1x);
         }
      );
      if (var4) {
         ((java.util.List<net.minecraft.util.math.Box>)var7.getLeft()).forEach(var4x -> drawBox(((net.minecraft.util.math.Box)var4x).offset(var6), var2, var3, false, true, var5));
      }

      ((java.util.List<vONkeGIUMVuF>)var7.getRight()).forEach(var4x -> drawLine(var4x.start.add(var6), var4x.end.add(var6), var2, var3, var5));
   }

   public static void drawLine(
      Entry var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13, float var14, boolean var15
   ) {
      drawLine(var0, new Vec3d(var1, var3, var5), new Vec3d(var7, var9, var11), var13, var13, var14, var15);
   }

   public static void drawLine(Entry var0, Vec3d var1, Vec3d var2, int var3, int var4, float var5, boolean var6) {
      if (nQ2Nr9Iyl(var1) && nQ2Nr9Iyl(var2)) {
         vONkeGIUMVuF var7 = new vONkeGIUMVuF(var0, var1, var2, var3, var4, ZGqoCmar(var5));
         if (var6) {
            LINE_DEPTH.add(var7);
         } else {
            LINE.add(var7);
         }
      }
   }

   public static void setLastWorldSpaceEntry(Entry var0) {
      if (var0 != null) {
         lastWorldSpaceEntry = var0;
      }
   }

   public static void drawLineOverlay(Vec3d var0, Vec3d var1, int var2, float var3) {
      drawLineOverlay(null, var0, var1, var2, var2, var3);
   }

   public static void drawRadiusCircle(Vec3d var0, float var1, int var2) {
      if (var0 != null && nQ2Nr9Iyl(var0) && Float.isFinite(var1) && !(var1 <= 0.0F)) {
         int var3 = Math.max(32, Math.min(96, Math.round(var1 * 10.0F)));
         double var4 = var0.y + 0.05;

         for (int var6 = 0; var6 < var3; var6++) {
            double var7 = (Math.PI * 2) * var6 / var3;
            double var9 = (Math.PI * 2) * (var6 + 1) / var3;
            Vec3d var11 = new Vec3d(var0.x + Math.cos(var7) * var1, var4, var0.z + Math.sin(var7) * var1);
            Vec3d var12 = new Vec3d(var0.x + Math.cos(var9) * var1, var4, var0.z + Math.sin(var9) * var1);
            drawLine(var11, var12, var2, 2.0F, false);
         }
      }
   }

   public static void XDxb2BJ2Lp(MatrixStack var0, VertexConsumer var1, ReZGghXDmy9pDoK var2, Vec3d var3) {
      if (var2 != null && nQ2Nr9Iyl(var3) && nQ2Nr9Iyl(var2.x) && nQ2Nr9Iyl(var2.y) && nQ2Nr9Iyl(var2.w) && nQ2Nr9Iyl(var2.z)) {
         Entry var4 = var2.entry != null ? var2.entry : var0.peek();
         float var5 = (float)(var2.x.x - var3.x);
         float var6 = (float)(var2.x.y - var3.y);
         float var7 = (float)(var2.x.z - var3.z);
         float var8 = (float)(var2.y.x - var3.x);
         float var9 = (float)(var2.y.y - var3.y);
         float var10 = (float)(var2.y.z - var3.z);
         float var11 = (float)(var2.w.x - var3.x);
         float var12 = (float)(var2.w.y - var3.y);
         float var13 = (float)(var2.w.z - var3.z);
         float var14 = (float)(var2.z.x - var3.x);
         float var15 = (float)(var2.z.y - var3.y);
         float var16 = (float)(var2.z.z - var3.z);
         var1.vertex(var4, var5, var6, var7).color(var2.color);
         var1.vertex(var4, var8, var9, var10).color(var2.color);
         var1.vertex(var4, var11, var12, var13).color(var2.color);
         var1.vertex(var4, var14, var15, var16).color(var2.color);
      }
   }

   public static void pjNfGRcX6x() {
      LINE_DEPTH.clear();
      LINE.clear();
      LINE_OVERLAY.clear();
      QUAD_DEPTH.clear();
      QUAD.clear();
      GRADIENT_QUAD.clear();
      GRADIENT_QUAD_DEPTH.clear();
   }

   public static float getCircleStep() {
      return circleStep;
   }

   public static void setLastCameraPos(Vec3d var0) {
      if (var0 != null && nQ2Nr9Iyl(var0)) {
         lastCameraPos = var0;
      }
   }

   public static void drawShapeOverlay(BlockPos var0, VoxelShape var1, int var2, float var3) {
      Vec3d var4 = Vec3d.of(var0);
      Pair var5 = SHAPE_OUTLINES.computeIfAbsent(
         var1,
         var0x -> {
            ArrayList var1x = new ArrayList();
            var0x.forEachEdge(
               (var1xx, var3x, var5x, var7, var9, var11) -> var1x.add(
                  new vONkeGIUMVuF(null, new Vec3d(var1xx, var3x, var5x), new Vec3d(var7, var9, var11), 0, 0, 0.0F)
               )
            );
            return new Pair(var0x.getBoundingBoxes(), var1x);
         }
      );
      ((java.util.List<vONkeGIUMVuF>)var5.getRight()).forEach(var3x -> drawLineOverlay(var3x.start.add(var4), var3x.end.add(var4), var2, var3));
   }

   public static boolean CbQSiMuU1(Box var0) {
      return var0 != null
         && nolno9dBsi(var0.minX)
         && nolno9dBsi(var0.minY)
         && nolno9dBsi(var0.minZ)
         && nolno9dBsi(var0.maxX)
         && nolno9dBsi(var0.maxY)
         && nolno9dBsi(var0.maxZ);
   }

   public static void drawBox(Entry var0, Box var1, int var2, float var3, boolean var4, boolean var5, boolean var6) {
      if (CbQSiMuU1(var1)) {
         double var7 = var1.minX;
         double var9 = var1.minY;
         double var11 = var1.minZ;
         double var13 = var1.maxX;
         double var15 = var1.maxY;
         double var17 = var1.maxZ;
         if (var5) {
            int var19 = ColorUtil.multAlpha(var2, 0.3F);
            drawQuad(
               var0,
               new Vec3d(var7, var9, var11),
               new Vec3d(var13, var9, var11),
               new Vec3d(var13, var9, var17),
               new Vec3d(var7, var9, var17),
               var19,
               var6
            );
            drawQuad(
               var0,
               new Vec3d(var7, var9, var11),
               new Vec3d(var7, var15, var11),
               new Vec3d(var13, var15, var11),
               new Vec3d(var13, var9, var11),
               var19,
               var6
            );
            drawQuad(
               var0,
               new Vec3d(var13, var9, var11),
               new Vec3d(var13, var15, var11),
               new Vec3d(var13, var15, var17),
               new Vec3d(var13, var9, var17),
               var19,
               var6
            );
            drawQuad(
               var0,
               new Vec3d(var7, var9, var17),
               new Vec3d(var13, var9, var17),
               new Vec3d(var13, var15, var17),
               new Vec3d(var7, var15, var17),
               var19,
               var6
            );
            drawQuad(
               var0,
               new Vec3d(var7, var9, var11),
               new Vec3d(var7, var9, var17),
               new Vec3d(var7, var15, var17),
               new Vec3d(var7, var15, var11),
               var19,
               var6
            );
            drawQuad(
               var0,
               new Vec3d(var7, var15, var11),
               new Vec3d(var7, var15, var17),
               new Vec3d(var13, var15, var17),
               new Vec3d(var13, var15, var11),
               var19,
               var6
            );
         }

         if (var4) {
            drawLine(var0, var7, var9, var11, var13, var9, var11, var2, var3, var6);
            drawLine(var0, var13, var9, var11, var13, var9, var17, var2, var3, var6);
            drawLine(var0, var13, var9, var17, var7, var9, var17, var2, var3, var6);
            drawLine(var0, var7, var9, var17, var7, var9, var11, var2, var3, var6);
            drawLine(var0, var7, var9, var17, var7, var15, var17, var2, var3, var6);
            drawLine(var0, var7, var9, var11, var7, var15, var11, var2, var3, var6);
            drawLine(var0, var13, var9, var17, var13, var15, var17, var2, var3, var6);
            drawLine(var0, var13, var9, var11, var13, var15, var11, var2, var3, var6);
            drawLine(var0, var7, var15, var11, var13, var15, var11, var2, var3, var6);
            drawLine(var0, var13, var15, var11, var13, var15, var17, var2, var3, var6);
            drawLine(var0, var13, var15, var17, var7, var15, var17, var2, var3, var6);
            drawLine(var0, var7, var15, var17, var7, var15, var11, var2, var3, var6);
         }
      }
   }

   public static void onWorldRender(eCxp6c9nLhwvCfxAZ var0) {
      if (mc.world != null && mc.player != null) {
         MatrixStack var1 = var0.getStack();
         Immediate var2 = mc.getBufferBuilders().getEntityVertexConsumers();
         Vec3d var3 = lastCameraPos;
         if (!nQ2Nr9Iyl(var3)) {
            pjNfGRcX6x();
         } else {
            UYuBEA(var1, var2, var3);
            otyIaDTXIXq(var1, var2, var3);
            dMUCBFmc60lR(var1, var2, var3);
            var2.draw();
         }
      } else {
         pjNfGRcX6x();
      }
   }

   public static void dMUCBFmc60lR(MatrixStack var0, Immediate var1, Vec3d var2) {
      if (!LINE.isEmpty() || !LINE_DEPTH.isEmpty() || !LINE_OVERLAY.isEmpty()) {
         try {
            Jh42cTvV(var0, var1, var2, LINE_DEPTH, RenderLayers.lines());
            Jh42cTvV(var0, var1, var2, LINE, cataclysm_lines_NO_DEPTH);
            Jh42cTvV(var0, var1, var2, LINE_OVERLAY, cataclysm_lines_OVERLAY);
         } finally {
            LINE.clear();
            LINE_DEPTH.clear();
            LINE_OVERLAY.clear();
         }
      }
   }

   public static Vector3f getNormal(Vector3f var0, Vector3f var1) {
      Vector3f var2 = new Vector3f(var0).sub(var1);
      float var3 = MathHelper.sqrt(var2.lengthSquared());
      return var3 < 1.0E-4F ? new Vector3f(0.0F, 1.0F, 0.0F) : var2.div(var3);
   }

   public static void drawBox(Box var0, int var1, float var2, boolean var3, boolean var4, boolean var5) {
      drawBox(null, var0, var1, var2, var3, var4, var5);
   }

   public static double edDLMzunYa(double var0) {
      return -(Math.cos(Math.PI * var0) - 1.0) / 2.0;
   }

   public static void drawQuad(Entry var0, Vec3d var1, Vec3d var2, Vec3d var3, Vec3d var4, int var5, boolean var6) {
      if (nQ2Nr9Iyl(var1) && nQ2Nr9Iyl(var2) && nQ2Nr9Iyl(var3) && nQ2Nr9Iyl(var4)) {
         ReZGghXDmy9pDoK var7 = new ReZGghXDmy9pDoK(var0, var1, var2, var3, var4, var5);
         if (var6) {
            QUAD_DEPTH.add(var7);
         } else {
            QUAD.add(var7);
         }
      }
   }

   public static void drawShape(BlockPos var0, VoxelShape var1, int var2, float var3, boolean var4, boolean var5) {
      List var6 = SHAPE_BOXES.computeIfAbsent(var1, VoxelShape::getBoundingBoxes);
      var6.forEach(var5x -> {
         Box var6x = ((net.minecraft.util.math.Box)var5x).offset(var0);
         drawBox(var6x, var2, var3, true, var4, var5);
      });
   }

   public static void drawQuad(Vec3d var0, Vec3d var1, Vec3d var2, Vec3d var3, int var4, boolean var5) {
      drawQuad(null, var0, var1, var2, var3, var4, var5);
   }

   public static void drawLine(Vec3d var0, Vec3d var1, int var2, float var3, boolean var4) {
      drawLine(null, var0, var1, var2, var2, var3, var4);
   }

   public static void lvXRlhIQ(MatrixStack var0, VertexConsumer var1, EHGaPFfzN7MwJhkiL var2, Vec3d var3) {
      if (var2 != null && nQ2Nr9Iyl(var3) && nQ2Nr9Iyl(var2.p1) && nQ2Nr9Iyl(var2.p2) && nQ2Nr9Iyl(var2.p3) && nQ2Nr9Iyl(var2.p4)) {
         Entry var4 = var0.peek();
         float var5 = (float)(var2.p1.x - var3.x);
         float var6 = (float)(var2.p1.y - var3.y);
         float var7 = (float)(var2.p1.z - var3.z);
         float var8 = (float)(var2.p2.x - var3.x);
         float var9 = (float)(var2.p2.y - var3.y);
         float var10 = (float)(var2.p2.z - var3.z);
         float var11 = (float)(var2.p3.x - var3.x);
         float var12 = (float)(var2.p3.y - var3.y);
         float var13 = (float)(var2.p3.z - var3.z);
         float var14 = (float)(var2.p4.x - var3.x);
         float var15 = (float)(var2.p4.y - var3.y);
         float var16 = (float)(var2.p4.z - var3.z);
         var1.vertex(var4, var5, var6, var7).color(var2.c1);
         var1.vertex(var4, var8, var9, var10).color(var2.c2);
         var1.vertex(var4, var11, var12, var13).color(var2.c3);
         var1.vertex(var4, var14, var15, var16).color(var2.c4);
      }
   }

   public static void otyIaDTXIXq(MatrixStack var0, Immediate var1, Vec3d var2) {
      if (!QUAD.isEmpty() || !QUAD_DEPTH.isEmpty()) {
         if (!QUAD_DEPTH.isEmpty()) {
            RenderLayer var3 = RenderLayers.debugFilledBox();
            VertexConsumer var4 = var1.getBuffer(var3);

            for (ReZGghXDmy9pDoK var6 : QUAD_DEPTH) {
               XDxb2BJ2Lp(var0, var4, var6, var2);
            }

            var1.draw(var3);
         }

         if (!QUAD.isEmpty()) {
            VertexConsumer var7 = var1.getBuffer(cataclysm_filled_BOX_NO_DEPTH);

            for (ReZGghXDmy9pDoK var9 : QUAD) {
               XDxb2BJ2Lp(var0, var7, var9, var2);
            }

            var1.draw(cataclysm_filled_BOX_NO_DEPTH);
         }

         QUAD.clear();
         QUAD_DEPTH.clear();
      }
   }

   public static void resetCircleSmoothing() {
      smoothY = 0.0;
      smoothY2 = 0.0;
   }

   public static float ZGqoCmar(float var0) {
      return !Float.isFinite(var0) ? 1.0F : Math.clamp(var0, 0.1F, 16.0F);
   }

   public static void UYuBEA(MatrixStack var0, Immediate var1, Vec3d var2) {
      if (!GRADIENT_QUAD.isEmpty() || !GRADIENT_QUAD_DEPTH.isEmpty()) {
         if (!GRADIENT_QUAD_DEPTH.isEmpty()) {
            RenderLayer var3 = RenderLayers.debugFilledBox();
            VertexConsumer var4 = var1.getBuffer(var3);

            for (EHGaPFfzN7MwJhkiL var6 : GRADIENT_QUAD_DEPTH) {
               lvXRlhIQ(var0, var4, var6, var2);
            }

            var1.draw(var3);
         }

         if (!GRADIENT_QUAD.isEmpty()) {
            VertexConsumer var7 = var1.getBuffer(cataclysm_filled_BOX_NO_DEPTH);

            for (EHGaPFfzN7MwJhkiL var9 : GRADIENT_QUAD) {
               lvXRlhIQ(var0, var7, var9, var2);
            }

            var1.draw(cataclysm_filled_BOX_NO_DEPTH);
         }

         GRADIENT_QUAD.clear();
         GRADIENT_QUAD_DEPTH.clear();
      }
   }

   public static void EezIzMN0v4(BlockPos var0, Vec3d var1, int var2, int var3, int var4, boolean var5) {
      Vec3d var6 = Vec3d.of(var0).add(var1);
      int var7 = ColorUtil.multAlpha(var2, 0.6F);
      ArrayList var8 = new ArrayList();
      float var9 = var5 ? var4 : -var4;
      Vec3d var10 = var6;
      var8.add(var10);
      var10 = var10.add(var9, 0.0, 0.0);
      var8.add(var10);

      for (int var11 = 0; var11 < 4; var11++) {
         Vec3d var17 = var10.add(0.0, 0.0, var4);
         var8.add(var17);
         var10 = var17.add(var9, 0.0, 0.0);
         var8.add(var10);
      }

      var10 = var10.add(0.0, 0.0, var4);
      var8.add(var10);
      var10 = var10.add(var9 * -2.0F, 0.0, 0.0);
      var8.add(var10);

      for (int var26 = 0; var26 < 3; var26++) {
         Vec3d var20 = var10.add(0.0, 0.0, var4 * -1);
         var8.add(var20);
         var10 = var20.add(var9 * -1.0F, 0.0, 0.0);
         var8.add(var10);
      }

      var10 = var10.add(0.0, 0.0, var4 * -2);
      var8.add(var10);

      for (int var27 = 0; var27 < var8.size() - 1; var27++) {
         Vec3d var12 = (Vec3d)var8.get(var27);
         Vec3d var13 = (Vec3d)var8.get(var27 + 1);
         drawLine(var12, var13, var2, 2.0F, false);
         drawLine(var12.add(0.0, 5.0, 0.0), var13.add(0.0, 5.0, 0.0), var2, 2.0F, false);
      }

      for (Vec3d var32 : (java.util.Collection<Vec3d>)(java.util.Collection<?>)var8) {
         drawLine(var32, var32.add(0.0, 5.0, 0.0), var2, 2.0F, false);
      }

      for (int var29 = 0; var29 < var8.size() - 1; var29++) {
         Vec3d var33 = (Vec3d)var8.get(var29);
         Vec3d var34 = (Vec3d)var8.get(var29 + 1);
         Vec3d var14 = var33.add(0.0, 5.0, 0.0);
         Vec3d var15 = var34.add(0.0, 5.0, 0.0);
         drawQuad(var33, var34, var15, var14, var3, false);
         drawQuad(var14, var15, var34, var33, var3, false);
         drawLine(var33, var15, var7, 1.6F, false);
         drawLine(var34, var14, var7, 1.6F, false);
      }

      var10 = var6;
      drawQuad(var10, var10.add(var9, 0.0, 0.0), var10.add(var9, 0.0, var4 * 2), var10.add(0.0, 0.0, var4 * 2), var3, false);
      drawQuad(var10.add(0.0, 0.0, var4 * 2), var10.add(var9, 0.0, var4 * 2), var10.add(var9, 0.0, 0.0), var10, var3, false);
      drawLine(var10, var10.add(var9, 0.0, var4 * 2), var7, 1.6F, false);
      drawLine(var10.add(var9, 0.0, 0.0), var10.add(0.0, 0.0, var4 * 2), var7, 1.6F, false);

      for (int var30 = 0; var30 < 3; var30++) {
         var10 = var10.add(var9, 0.0, var4);
         drawQuad(var10, var10.add(var9, 0.0, 0.0), var10.add(var9, 0.0, var4 * 2), var10.add(0.0, 0.0, var4 * 2), var3, false);
         drawQuad(var10.add(0.0, 0.0, var4 * 2), var10.add(var9, 0.0, var4 * 2), var10.add(var9, 0.0, 0.0), var10, var3, false);
         drawLine(var10, var10.add(var9, 0.0, var4 * 2), var7, 1.6F, false);
         drawLine(var10.add(var9, 0.0, 0.0), var10.add(0.0, 0.0, var4 * 2), var7, 1.6F, false);
      }

      var10 = var10.add(var9, 0.0, var4);
      drawQuad(var10, var10.add(var9, 0.0, 0.0), var10.add(var9, 0.0, var4), var10.add(0.0, 0.0, var4), var3, false);
      drawQuad(var10.add(0.0, 0.0, var4), var10.add(var9, 0.0, var4), var10.add(var9, 0.0, 0.0), var10, var3, false);
      drawLine(var10, var10.add(var9, 0.0, var4), var7, 1.6F, false);
      drawLine(var10.add(var9, 0.0, 0.0), var10.add(0.0, 0.0, var4), var7, 1.6F, false);
      var10 = var6.add(0.0, 5.0, 0.0);
      drawQuad(var10, var10.add(0.0, 0.0, var4 * 2), var10.add(var9, 0.0, var4 * 2), var10.add(var9, 0.0, 0.0), var3, false);
      drawQuad(var10.add(var9, 0.0, 0.0), var10.add(var9, 0.0, var4 * 2), var10.add(0.0, 0.0, var4 * 2), var10, var3, false);
      drawLine(var10, var10.add(var9, 0.0, var4 * 2), var7, 1.6F, false);
      drawLine(var10.add(var9, 0.0, 0.0), var10.add(0.0, 0.0, var4 * 2), var7, 1.6F, false);

      for (int var31 = 0; var31 < 3; var31++) {
         var10 = var10.add(var9, 0.0, var4);
         drawQuad(var10, var10.add(0.0, 0.0, var4 * 2), var10.add(var9, 0.0, var4 * 2), var10.add(var9, 0.0, 0.0), var3, false);
         drawQuad(var10.add(var9, 0.0, 0.0), var10.add(var9, 0.0, var4 * 2), var10.add(0.0, 0.0, var4 * 2), var10, var3, false);
         drawLine(var10, var10.add(var9, 0.0, var4 * 2), var7, 1.6F, false);
         drawLine(var10.add(var9, 0.0, 0.0), var10.add(0.0, 0.0, var4 * 2), var7, 1.6F, false);
      }

      var10 = var10.add(var9, 0.0, var4);
      drawQuad(var10, var10.add(0.0, 0.0, var4), var10.add(var9, 0.0, var4), var10.add(var9, 0.0, 0.0), var3, false);
      drawQuad(var10.add(var9, 0.0, 0.0), var10.add(var9, 0.0, var4), var10.add(0.0, 0.0, var4), var10, var3, false);
      drawLine(var10, var10.add(var9, 0.0, var4), var7, 1.6F, false);
      drawLine(var10.add(var9, 0.0, 0.0), var10.add(0.0, 0.0, var4), var7, 1.6F, false);
   }

   public static void updateTargetEsp() {
      updateTargetEsp(1.0F);
   }

   public static double BiQzwQYk5po(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   public static void setLastCameraRotation(Quaternionf var0) {
      if (var0 != null) {
         lastCameraRotation = var0;
      }
   }

   public static void drawPlastShape(BlockPos var0, Vec3d var1, int var2, int var3) {
      if (mc.player != null) {
         float var4 = MathHelper.wrapDegrees(mc.player.getYaw());
         if (Math.abs(mc.player.getPitch()) > 60.0F) {
            BlockPos var5 = var0.up().offset(mc.player.getFacing(), 3);
            Vec3d var6 = Vec3d.of(var5.east(3).south(3).down()).add(var1);
            Vec3d var7 = Vec3d.of(var5.west(2).north(2).up()).add(var1);
            drawBoxWithCrossFull(new Box(var6, var7), var2, var3, 3.0F);
         } else if (var4 <= -157.5F || var4 >= 157.5F) {
            BlockPos var11 = var0.north(3).up();
            Vec3d var15 = Vec3d.of(var11.down(2).east(3)).add(var1);
            Vec3d var19 = Vec3d.of(var11.up(3).west(2).south(2)).add(var1);
            drawBoxWithCrossFull(new Box(var15, var19), var2, var3, 3.0F);
         } else if (var4 <= -112.5F) {
            EezIzMN0v4(var0.east(5).south().down(), var1, var2, var3, -1, true);
         } else if (var4 <= -67.5F) {
            BlockPos var8 = var0.east(2).up();
            Vec3d var12 = Vec3d.of(var8.down(2).south(3)).add(var1);
            Vec3d var16 = Vec3d.of(var8.up(3).north(2).east(2)).add(var1);
            drawBoxWithCrossFull(new Box(var12, var16), var2, var3, 3.0F);
         } else if (var4 <= -22.5F) {
            EezIzMN0v4(var0.east(5).down(), var1, var2, var3, 1, false);
         } else if (var4 >= -22.5 && var4 <= 22.5) {
            BlockPos var10 = var0.south(2).up();
            Vec3d var14 = Vec3d.of(var10.down(2).east(3)).add(var1);
            Vec3d var18 = Vec3d.of(var10.up(3).west(2).south(2)).add(var1);
            drawBoxWithCrossFull(new Box(var14, var18), var2, var3, 3.0F);
         } else if (var4 <= 67.5F) {
            EezIzMN0v4(var0.west(4).down(), var1, var2, var3, 1, true);
         } else if (var4 <= 112.5F) {
            BlockPos var9 = var0.west(3).up();
            Vec3d var13 = Vec3d.of(var9.down(2).south(3)).add(var1);
            Vec3d var17 = Vec3d.of(var9.up(3).north(2).east(2)).add(var1);
            drawBoxWithCrossFull(new Box(var13, var17), var2, var3, 3.0F);
         } else if (var4 <= 157.5F) {
            EezIzMN0v4(var0.west(4).south().down(), var1, var2, var3, -1, false);
         }
      }
   }

   public static void drawCircle(MatrixStack var0, LivingEntity var1, float var2, float var3, int var4, int var5) {
      double var6 = lg2iJxzWMkOQ8.interpolate(circleStep - 0.17, circleStep);
      Vec3d var8 = lg2iJxzWMkOQ8.interpolate(var1);
      boolean var9 = mc.player != null && mc.player.canSee(var1);
      float var10 = Math.min(var3 * 2.0F, 1.0F);
      float var11 = 1.0F + (float)Math.sin(var10 * Math.PI) * 0.18F;
      byte var12 = 40;
      float var13 = var1.getWidth() * var11;
      float var14 = var1.getHeight();
      double var15 = MkYehs(var6) * var14;
      double var17 = MkYehs(var6 - 0.35) * var14;
      smoothY = BiQzwQYk5po(smoothY, var15, 0.12);
      smoothY2 = BiQzwQYk5po(smoothY2, var17, 0.1);
      int var19 = ColorUtil.multRed(var4, 1.0F + var3 * 125.0F);
      int var20 = ColorUtil.multRed(var5, 1.0F + var3 * 125.0F);
      float var21 = (float)((Math.PI * 2) / var12);
      float var22 = MathHelper.sin(var21);
      float var23 = MathHelper.cos(var21);
      float var24 = 0.0F;
      float var25 = 1.0F;

      for (int var26 = 0; var26 < var12; var26++) {
         float var27 = var24 * var23 + var25 * var22;
         float var28 = var25 * var23 - var24 * var22;
         float var29 = 0.5F - 0.5F * var25;
         float var30 = 0.5F - 0.5F * var28;
         int var31 = ColorUtil.lerpColor(var19, var20, var29);
         int var32 = ColorUtil.lerpColor(var19, var20, var30);
         int var33 = ColorUtil.multAlpha(var31, 0.8F * var2);
         int var34 = ColorUtil.multAlpha(var32, 0.8F * var2);
         int var35 = ColorUtil.multAlpha(var31, 0.0F);
         int var36 = ColorUtil.multAlpha(var32, 0.0F);
         Vec3d var37 = var8.add(var25 * var13, smoothY, -var24 * var13);
         Vec3d var38 = var8.add(var25 * var13, smoothY2, -var24 * var13);
         Vec3d var39 = var8.add(var28 * var13, smoothY, -var27 * var13);
         Vec3d var40 = var8.add(var28 * var13, smoothY2, -var27 * var13);
         drawGradientQuad(var37, var39, var40, var38, var33, var34, var36, var35, var9);
         drawGradientQuad(var38, var40, var39, var37, var35, var36, var34, var33, var9);
         int var41 = ColorUtil.multAlpha(var31, 0.15F * var2);
         int var42 = ColorUtil.multAlpha(var31, 0.0F);
         drawLineGradient(var37, var38, var41, var42, 6.0F, var9);
         int var43 = ColorUtil.multAlpha(var31, 1.0F * var2);
         int var44 = ColorUtil.multAlpha(var32, 1.0F * var2);
         drawLineGradient(var37, var39, var43, var44, 2.0F, var9);
         var24 = var27;
         var25 = var28;
      }
   }

   public static void setLastTickDelta(float var0) {
      lastTickDelta = Float.isFinite(var0) ? var0 : 1.0F;
   }

   public static boolean nQ2Nr9Iyl(Vec3d var0) {
      return var0 != null && nolno9dBsi(var0.x) && nolno9dBsi(var0.y) && nolno9dBsi(var0.z);
   }

   public static boolean nolno9dBsi(double var0) {
      return Double.isFinite(var0) && Math.abs(var0) <= 3.0E7;
   }

   public static void updateTargetEsp(float var0) {
      prevEspValue = espValue;
      espValue = espValue + espSpeed * var0;
      if (espSpeed > 25.0F) {
         flipSpeed = true;
      }

      if (espSpeed < -25.0F) {
         flipSpeed = false;
      }

      espSpeed = flipSpeed ? espSpeed - 0.5F * var0 : espSpeed + 0.5F * var0;
      circleStep += 0.06F * var0;
   }

   public static Vector3f DJ8NTkYksiGu(Vec3d var0, Vec3d var1) {
      float var2 = (float)(var0.x - var1.x);
      float var3 = (float)(var0.y - var1.y);
      float var4 = (float)(var0.z - var1.z);
      float var5 = MathHelper.sqrt(var2 * var2 + var3 * var3 + var4 * var4);
      return var5 < 1.0E-4F ? LINE_NORMAL.set(0.0F, 1.0F, 0.0F) : LINE_NORMAL.set(var2 / var5, var3 / var5, var4 / var5);
   }

   public static void drawBoxWithCrossFull(Box var0, int var1, int var2, float var3) {
      double var4 = var0.minX;
      double var6 = var0.minY;
      double var8 = var0.minZ;
      double var10 = var0.maxX;
      double var12 = var0.maxY;
      double var14 = var0.maxZ;
      drawQuad(
         new Vec3d(var4, var6, var8), new Vec3d(var10, var6, var8), new Vec3d(var10, var6, var14), new Vec3d(var4, var6, var14), var2, false
      );
      drawQuad(
         new Vec3d(var4, var6, var8), new Vec3d(var4, var12, var8), new Vec3d(var10, var12, var8), new Vec3d(var10, var6, var8), var2, false
      );
      drawQuad(
         new Vec3d(var10, var6, var8),
         new Vec3d(var10, var12, var8),
         new Vec3d(var10, var12, var14),
         new Vec3d(var10, var6, var14),
         var2,
         false
      );
      drawQuad(
         new Vec3d(var4, var6, var14),
         new Vec3d(var10, var6, var14),
         new Vec3d(var10, var12, var14),
         new Vec3d(var4, var12, var14),
         var2,
         false
      );
      drawQuad(
         new Vec3d(var4, var6, var8), new Vec3d(var4, var6, var14), new Vec3d(var4, var12, var14), new Vec3d(var4, var12, var8), var2, false
      );
      drawQuad(
         new Vec3d(var4, var12, var8),
         new Vec3d(var4, var12, var14),
         new Vec3d(var10, var12, var14),
         new Vec3d(var10, var12, var8),
         var2,
         false
      );
      drawQuad(
         new Vec3d(var4, var6, var14), new Vec3d(var10, var6, var14), new Vec3d(var10, var6, var8), new Vec3d(var4, var6, var8), var2, false
      );
      drawQuad(
         new Vec3d(var10, var6, var8), new Vec3d(var10, var12, var8), new Vec3d(var4, var12, var8), new Vec3d(var4, var6, var8), var2, false
      );
      drawQuad(
         new Vec3d(var10, var6, var14),
         new Vec3d(var10, var12, var14),
         new Vec3d(var10, var12, var8),
         new Vec3d(var10, var6, var8),
         var2,
         false
      );
      drawQuad(
         new Vec3d(var4, var12, var14),
         new Vec3d(var10, var12, var14),
         new Vec3d(var10, var6, var14),
         new Vec3d(var4, var6, var14),
         var2,
         false
      );
      drawQuad(
         new Vec3d(var4, var12, var8), new Vec3d(var4, var12, var14), new Vec3d(var4, var6, var14), new Vec3d(var4, var6, var8), var2, false
      );
      drawQuad(
         new Vec3d(var10, var12, var8),
         new Vec3d(var10, var12, var14),
         new Vec3d(var4, var12, var14),
         new Vec3d(var4, var12, var8),
         var2,
         false
      );
      drawLine(new Vec3d(var4, var6, var8), new Vec3d(var10, var6, var8), var1, var3, false);
      drawLine(new Vec3d(var10, var6, var8), new Vec3d(var10, var6, var14), var1, var3, false);
      drawLine(new Vec3d(var10, var6, var14), new Vec3d(var4, var6, var14), var1, var3, false);
      drawLine(new Vec3d(var4, var6, var14), new Vec3d(var4, var6, var8), var1, var3, false);
      drawLine(new Vec3d(var4, var6, var14), new Vec3d(var4, var12, var14), var1, var3, false);
      drawLine(new Vec3d(var4, var6, var8), new Vec3d(var4, var12, var8), var1, var3, false);
      drawLine(new Vec3d(var10, var6, var14), new Vec3d(var10, var12, var14), var1, var3, false);
      drawLine(new Vec3d(var10, var6, var8), new Vec3d(var10, var12, var8), var1, var3, false);
      drawLine(new Vec3d(var4, var12, var8), new Vec3d(var10, var12, var8), var1, var3, false);
      drawLine(new Vec3d(var10, var12, var8), new Vec3d(var10, var12, var14), var1, var3, false);
      drawLine(new Vec3d(var10, var12, var14), new Vec3d(var4, var12, var14), var1, var3, false);
      drawLine(new Vec3d(var4, var12, var14), new Vec3d(var4, var12, var8), var1, var3, false);
      int var16 = ColorUtil.multAlpha(var1, 0.6F);
      float var17 = var3 * 0.8F;
      drawLine(new Vec3d(var4, var6, var8), new Vec3d(var10, var6, var14), var16, var17, false);
      drawLine(new Vec3d(var10, var6, var8), new Vec3d(var4, var6, var14), var16, var17, false);
      drawLine(new Vec3d(var4, var12, var8), new Vec3d(var10, var12, var14), var16, var17, false);
      drawLine(new Vec3d(var10, var12, var8), new Vec3d(var4, var12, var14), var16, var17, false);
      drawLine(new Vec3d(var4, var6, var8), new Vec3d(var10, var12, var8), var16, var17, false);
      drawLine(new Vec3d(var10, var6, var8), new Vec3d(var4, var12, var8), var16, var17, false);
      drawLine(new Vec3d(var4, var6, var14), new Vec3d(var10, var12, var14), var16, var17, false);
      drawLine(new Vec3d(var10, var6, var14), new Vec3d(var4, var12, var14), var16, var17, false);
      drawLine(new Vec3d(var4, var6, var8), new Vec3d(var4, var12, var14), var16, var17, false);
      drawLine(new Vec3d(var4, var6, var14), new Vec3d(var4, var12, var8), var16, var17, false);
      drawLine(new Vec3d(var10, var6, var8), new Vec3d(var10, var12, var14), var16, var17, false);
      drawLine(new Vec3d(var10, var6, var14), new Vec3d(var10, var12, var8), var16, var17, false);
   }

   public static void Jh42cTvV(MatrixStack var0, Immediate var1, Vec3d var2, List<vONkeGIUMVuF> var3, RenderLayer var4) {
      if (!var3.isEmpty()) {
         VertexConsumer var5 = var1.getBuffer(var4);

         for (vONkeGIUMVuF var7 : var3) {
            uMKCptdNLw(var0, var5, var7, var2);
         }

         var1.draw(var4);
      }
   }

   public static void drawGradientQuad(Vec3d var0, Vec3d var1, Vec3d var2, Vec3d var3, int var4, int var5, int var6, int var7, boolean var8) {
      if (nQ2Nr9Iyl(var0) && nQ2Nr9Iyl(var1) && nQ2Nr9Iyl(var2) && nQ2Nr9Iyl(var3)) {
         EHGaPFfzN7MwJhkiL var9 = new EHGaPFfzN7MwJhkiL(var0, var1, var2, var3, var4, var5, var6, var7);
         if (var8) {
            GRADIENT_QUAD_DEPTH.add(var9);
         } else {
            GRADIENT_QUAD.add(var9);
         }
      }
   }

   public static void drawLineOverlay(Entry var0, Vec3d var1, Vec3d var2, int var3, int var4, float var5) {
      if (nQ2Nr9Iyl(var1) && nQ2Nr9Iyl(var2)) {
         LINE_OVERLAY.add(new vONkeGIUMVuF(var0, var1, var2, var3, var4, ZGqoCmar(var5)));
      }
   }

   public static void drawShape(BlockPos var0, VoxelShape var1, int var2, float var3) {
      drawShape(var0, var1, var2, var3, true, false);
   }

   public static void drawLineGradient(Vec3d var0, Vec3d var1, int var2, int var3, float var4, boolean var5) {
      if (nQ2Nr9Iyl(var0) && nQ2Nr9Iyl(var1)) {
         vONkeGIUMVuF var6 = new vONkeGIUMVuF(null, var0, var1, var2, var3, ZGqoCmar(var4));
         if (var5) {
            LINE_DEPTH.add(var6);
         } else {
            LINE.add(var6);
         }
      }
   }

   public static float getEspValue() {
      return espValue;
   }

   public static void drawBoxOverlay(Box var0, int var1, float var2) {
      if (CbQSiMuU1(var0)) {
         double var3 = var0.minX;
         double var5 = var0.minY;
         double var7 = var0.minZ;
         double var9 = var0.maxX;
         double var11 = var0.maxY;
         double var13 = var0.maxZ;
         drawLineOverlay(new Vec3d(var3, var5, var7), new Vec3d(var9, var5, var7), var1, var2);
         drawLineOverlay(new Vec3d(var9, var5, var7), new Vec3d(var9, var5, var13), var1, var2);
         drawLineOverlay(new Vec3d(var9, var5, var13), new Vec3d(var3, var5, var13), var1, var2);
         drawLineOverlay(new Vec3d(var3, var5, var13), new Vec3d(var3, var5, var7), var1, var2);
         drawLineOverlay(new Vec3d(var3, var11, var7), new Vec3d(var9, var11, var7), var1, var2);
         drawLineOverlay(new Vec3d(var9, var11, var7), new Vec3d(var9, var11, var13), var1, var2);
         drawLineOverlay(new Vec3d(var9, var11, var13), new Vec3d(var3, var11, var13), var1, var2);
         drawLineOverlay(new Vec3d(var3, var11, var13), new Vec3d(var3, var11, var7), var1, var2);
         drawLineOverlay(new Vec3d(var3, var5, var7), new Vec3d(var3, var11, var7), var1, var2);
         drawLineOverlay(new Vec3d(var9, var5, var7), new Vec3d(var9, var11, var7), var1, var2);
         drawLineOverlay(new Vec3d(var9, var5, var13), new Vec3d(var9, var11, var13), var1, var2);
         drawLineOverlay(new Vec3d(var3, var5, var13), new Vec3d(var3, var11, var13), var1, var2);
      }
   }

   public static void uMKCptdNLw(MatrixStack var0, VertexConsumer var1, vONkeGIUMVuF var2, Vec3d var3) {
      if (var2 != null && nQ2Nr9Iyl(var3) && nQ2Nr9Iyl(var2.start) && nQ2Nr9Iyl(var2.end)) {
         Entry var4 = var2.entry != null ? var2.entry : var0.peek();
         Vector3f var5 = DJ8NTkYksiGu(var2.start, var2.end);
         float var6 = ZGqoCmar(var2.width);
         float var7 = (float)(var2.start.x - var3.x);
         float var8 = (float)(var2.start.y - var3.y);
         float var9 = (float)(var2.start.z - var3.z);
         float var10 = (float)(var2.end.x - var3.x);
         float var11 = (float)(var2.end.y - var3.y);
         float var12 = (float)(var2.end.z - var3.z);
         var1.vertex(var4, var7, var8, var9).color(var2.colorStart).normal(var4, var5).lineWidth(var6);
         var1.vertex(var4, var10, var11, var12).color(var2.colorEnd).normal(var4, var5).lineWidth(var6);
      }
   }
}
