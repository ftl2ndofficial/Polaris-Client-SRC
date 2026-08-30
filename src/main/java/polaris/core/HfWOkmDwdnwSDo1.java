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


import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.model.ModelPart;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

@Ml5nP
@nGBvL
@dtp3NYrM8Z
public final class HfWOkmDwdnwSDo1 {
   public static final float CHESTPLATE_Y = -0.053125F;
   public static ModelPart vanillaCape;
   public static final float CHESTPLATE_Z = 0.06875F;

   public HfWOkmDwdnwSDo1() {
   }

   public static void sU2DpwHrF(MatrixStack var0, VertexConsumer var1, int var2) {
      float var3 = -0.3125F;
      float var4 = 0.3125F;
      float var5 = 0.0F;
      float var6 = 1.0F;
      float var7 = -0.0625F;
      float var8 = 0.0F;
      Matrix4f var9 = var0.peek().getPositionMatrix();
      Matrix3f var10 = var0.peek().getNormalMatrix();
      Vector3f var11 = sjJuNDK(var10, 0.0F, 0.0F, 1.0F);
      Vector3f var12 = sjJuNDK(var10, 0.0F, 0.0F, -1.0F);
      Vector3f var13 = sjJuNDK(var10, -1.0F, 0.0F, 0.0F);
      Vector3f var14 = sjJuNDK(var10, 1.0F, 0.0F, 0.0F);
      Vector3f var15 = sjJuNDK(var10, 0.0F, 1.0F, 0.0F);
      Vector3f var16 = sjJuNDK(var10, 0.0F, -1.0F, 0.0F);
      VoJXQmohJ4(
         var1, var9, var11, var3, var6, var8, 0.0F, 0.0F, var4, var6, var8, 1.0F, 0.0F, var4, var5, var8, 1.0F, 1.0F, var3, var5, var8, 0.0F, 1.0F, var2
      );
      VoJXQmohJ4(
         var1, var9, var12, var4, var6, var7, 0.0F, 0.0F, var3, var6, var7, 1.0F, 0.0F, var3, var5, var7, 1.0F, 1.0F, var4, var5, var7, 0.0F, 1.0F, var2
      );
      VoJXQmohJ4(
         var1, var9, var13, var3, var6, var7, 0.0F, 0.0F, var3, var6, var8, 1.0F, 0.0F, var3, var5, var8, 1.0F, 1.0F, var3, var5, var7, 0.0F, 1.0F, var2
      );
      VoJXQmohJ4(
         var1, var9, var14, var4, var6, var8, 0.0F, 0.0F, var4, var6, var7, 1.0F, 0.0F, var4, var5, var7, 1.0F, 1.0F, var4, var5, var8, 0.0F, 1.0F, var2
      );
      VoJXQmohJ4(
         var1, var9, var15, var3, var6, var7, 0.0F, 0.0F, var4, var6, var7, 1.0F, 0.0F, var4, var6, var8, 1.0F, 1.0F, var3, var6, var8, 0.0F, 1.0F, var2
      );
      VoJXQmohJ4(
         var1, var9, var16, var3, var5, var8, 0.0F, 0.0F, var4, var5, var8, 1.0F, 0.0F, var4, var5, var7, 1.0F, 1.0F, var3, var5, var7, 0.0F, 1.0F, var2
      );
   }

   public static void HeQXLRkYwpOX(VertexConsumer var0, Matrix4f var1, Vector3f var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      var0.vertex(var1, var3, var4, var5)
         .color(1.0F, 1.0F, 1.0F, 1.0F)
         .texture(var6, var7)
         .overlay(OverlayTexture.DEFAULT_UV)
         .light(var8)
         .normal(var2.x, var2.y, var2.z);
   }

   public static void VoJXQmohJ4(
      VertexConsumer var0,
      Matrix4f var1,
      Vector3f var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16,
      float var17,
      float var18,
      float var19,
      float var20,
      float var21,
      float var22,
      int var23
   ) {
      HeQXLRkYwpOX(var0, var1, var2, var3, var4, var5, var6, var7, var23);
      HeQXLRkYwpOX(var0, var1, var2, var8, var9, var10, var11, var12, var23);
      HeQXLRkYwpOX(var0, var1, var2, var13, var14, var15, var16, var17, var23);
      HeQXLRkYwpOX(var0, var1, var2, var18, var19, var20, var21, var22, var23);
   }

   public static boolean jQRVqJ(ItemStack var0) {
      return var0 != null && !var0.isEmpty() && !var0.isOf(Items.ELYTRA);
   }

   public static void render(Sw4DPrJGq22pEVn4y var0, MatrixStack var1, VertexConsumerProvider var2, int var3, PlayerEntityModel var4, PlayerEntityRenderState var5) {
      if (var0 != null && var0.getTextureId() != null && var4 != null && var4.body != null) {
         if (var5 == null || !g001SWH(var5.equippedChestStack)) {
            Identifier var6 = var0.getTextureId();
            VertexConsumer var7 = var2.getBuffer(RenderLayers.entityCutoutNoCull(var6));
            ModelPart var8 = sGZJzX6w9b();
            var1.push();
            var4.body.applyTransform(var1);
            if (var5 != null && jQRVqJ(var5.equippedChestStack)) {
               var1.translate(0.0F, -0.053125F, 0.06875F);
            }

            var1.translate(var0.getAdjustX(), var0.getAdjustY(), 0.0F);
            var8.resetTransform();
            var8.rotate(lwoJZzAb(var5));
            if (var0.isVanillaCapeAtlas()) {
               var8.render(var1, var7, var3, OverlayTexture.DEFAULT_UV);
            } else {
               var1.push();
               var8.applyTransform(var1);
               sU2DpwHrF(var1, var7, var3);
               var1.pop();
            }

            var1.pop();
         }
      }
   }

   public static Quaternionf lwoJZzAb(PlayerEntityRenderState var0) {
      float var1 = var0 != null ? var0.field_53536 : 0.0F;
      float var2 = var0 != null ? var0.field_53537 : 0.0F;
      float var3 = var0 != null ? var0.field_53538 : 0.0F;
      return new Quaternionf()
         .rotateY((float) -Math.PI)
         .rotateX((6.0F + var2 / 2.0F + var1) * (float) (Math.PI / 180.0))
         .rotateZ(var3 / 2.0F * (float) (Math.PI / 180.0))
         .rotateY((180.0F - var3 / 2.0F) * (float) (Math.PI / 180.0));
   }

   public static Vector3f sjJuNDK(Matrix3f var0, float var1, float var2, float var3) {
      Vector3f var4 = new Vector3f(var1, var2, var3);
      var0.transform(var4);
      if (var4.lengthSquared() > 0.0F) {
         var4.normalize();
      }

      return var4;
   }

   public static ModelPart sGZJzX6w9b() {
      if (vanillaCape == null) {
         ModelData var0 = new ModelData();
         ModelPartData var1 = var0.getRoot();
         var1.addChild(
            "cape",
            ModelPartBuilder.create().uv(0, 0).cuboid(-5.0F, 0.0F, -1.0F, 10.0F, 16.0F, 1.0F, Dilation.NONE, 1.0F, 0.5F),
            ModelTransform.of(0.0F, 0.0F, 2.0F, 0.0F, (float) Math.PI, 0.0F)
         );
         vanillaCape = TexturedModelData.of(var0, 64, 64).createModel().getChild("cape");
      }

      return vanillaCape;
   }

   public static boolean g001SWH(ItemStack var0) {
      return var0 != null && !var0.isEmpty() && var0.isOf(Items.ELYTRA);
   }
}
