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


import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.util.math.RotationAxis;

@SRt3sbY
@nGBvL
@Ml5nP
public final class eJQBvggV9RlYLtDMK {
   public final ModelPart tail;
   public final ModelPart leftBackLeg;
   public final ModelPart body;
   public final ModelPart head;
   public final ModelPart frontLeftLeg;
   public final ModelPart frontRightLeg;
   public final ModelPart rightBackLeg;
   public final ModelPart neck;

   public eJQBvggV9RlYLtDMK() {
      ModelPart var1 = sXkGg2o();
      this.head = var1.getChild("head");
      this.neck = var1.getChild("neck");
      this.body = var1.getChild("body");
      this.frontLeftLeg = var1.getChild("front_left_leg");
      this.frontRightLeg = var1.getChild("front_right_leg");
      this.leftBackLeg = var1.getChild("left_back_leg");
      this.rightBackLeg = var1.getChild("right_back_leg");
      this.tail = var1.getChild("tail");
   }

   public static ModelPart sXkGg2o() {
      ModelData var0 = new ModelData();
      ModelPartData var1 = var0.getRoot();
      ModelPartData var2 = var1.addChild(
         "head",
         ModelPartBuilder.create()
            .uv(0, 0)
            .cuboid(-3.0F, -3.0F, -4.0F, 6.0F, 6.0F, 4.0F)
            .uv(21, 0)
            .cuboid(-1.5F, 0.0F, -7.0F, 3.0F, 3.0F, 3.0F),
         ModelTransform.origin(0.0F, 10.5F, -6.8F)
      );
      var2.addChild(
         "left_ear",
         ModelPartBuilder.create()
            .uv(32, 4)
            .cuboid(0.0F, -5.0F, -1.5F, 1.0F, 3.0F, 3.0F)
            .uv(34, 1)
            .cuboid(0.0F, -5.5F, -0.75F, 1.0F, 1.0F, 1.5F),
         ModelTransform.origin(3.0F, 3.0F, -2.0F)
      );
      var2.addChild(
         "right_ear",
         ModelPartBuilder.create()
            .uv(32, 4)
            .cuboid(-1.0F, -5.0F, -1.5F, 1.0F, 3.0F, 3.0F)
            .uv(34, 1)
            .cuboid(-1.0F, -5.5F, -0.75F, 1.0F, 1.0F, 1.5F),
         ModelTransform.origin(-3.0F, 3.0F, -2.0F)
      );
      var1.addChild(
         "neck",
         ModelPartBuilder.create().uv(15, 7).cuboid(-2.95F, -1.0F, -4.0F, 5.9F, 5.0F, 6.0F),
         ModelTransform.of(0.0F, 10.5F, -5.0F, -0.43633232F, 0.0F, 0.0F)
      );
      ModelPartData var3 = var1.addChild("body", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 13.5F, -5.0F));
      var3.addChild(
         "chest", ModelPartBuilder.create().uv(32, 13).cuboid(-4.0F, -3.5F, -3.0F, 8.0F, 7.0F, 6.0F), ModelTransform.origin(0.0F, 0.0F, 3.0F)
      );
      var3.addChild(
         "back", ModelPartBuilder.create().uv(3, 19).cuboid(-3.0F, -3.0F, -0.5F, 6.0F, 6.0F, 11.0F), ModelTransform.origin(0.0F, -0.5F, 5.5F)
      );
      var1.addChild(
         "front_left_leg",
         ModelPartBuilder.create().uv(42, 0).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F),
         ModelTransform.origin(1.5F, 16.0F, -3.0F)
      );
      var1.addChild(
         "front_right_leg",
         ModelPartBuilder.create().mirrored().uv(42, 0).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F),
         ModelTransform.origin(-1.5F, 16.0F, -3.0F)
      );
      var1.addChild(
         "left_back_leg",
         ModelPartBuilder.create().uv(52, 0).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F),
         ModelTransform.origin(1.5F, 16.0F, 9.0F)
      );
      var1.addChild(
         "right_back_leg",
         ModelPartBuilder.create().mirrored().uv(52, 0).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F),
         ModelTransform.origin(-1.5F, 16.0F, 9.0F)
      );
      var1.addChild(
         "tail",
         ModelPartBuilder.create().uv(2, 12).cuboid(-1.0F, 2.0F, -1.0F, 2.0F, 8.0F, 2.0F),
         ModelTransform.of(0.0F, 9.0F, 10.0F, (float) (Math.PI / 8), 0.0F, 0.0F)
      );
      return TexturedModelData.of(var0, 60, 36).createModel();
   }

   public void setupAnim(float var1, KkFqGNasYgvVnABdYU var2) {
      this.head.yaw = var2.getYaw() * (float) (Math.PI / 180.0);
      this.head.pitch = var2.getPitch() * (float) (Math.PI / 180.0);
      float var3 = var2.limbSwing * 0.6662F;
      float var4 = var2.limbSwingAmount;
      this.frontLeftLeg.pitch = MathHelper.cos(var3) * 1.4F * var4;
      this.frontRightLeg.pitch = MathHelper.cos(var3 + (float) Math.PI) * 1.4F * var4;
      this.leftBackLeg.pitch = MathHelper.cos(var3 + (float) Math.PI) * 1.4F * var4;
      this.rightBackLeg.pitch = MathHelper.cos(var3) * 1.4F * var4;
      if (var2.isLay()) {
         this.frontLeftLeg.pitch = (float)Math.toRadians(-90.0);
         this.frontRightLeg.pitch = (float)Math.toRadians(-90.0);
         this.leftBackLeg.pitch = (float)Math.toRadians(90.0);
         this.rightBackLeg.pitch = (float)Math.toRadians(90.0);
         this.frontLeftLeg.yaw = (float)Math.toRadians(-22.0);
         this.frontRightLeg.yaw = (float)Math.toRadians(22.0);
         this.leftBackLeg.yaw = (float)Math.toRadians(22.0);
         this.rightBackLeg.yaw = (float)Math.toRadians(-22.0);
      } else {
         this.frontLeftLeg.yaw = this.frontRightLeg.yaw = this.leftBackLeg.yaw = this.rightBackLeg.yaw = 0.0F;
      }

      this.tail.pitch = (float)Math.toRadians(var2.isLay() ? 45.0 : 22.0);
      this.tail.roll = (float)(Math.toRadians(-22.5) + (float) (Math.PI / 8) + MathHelper.cos(var1 * 0.15F) * 0.3F);
   }

   public void render(MatrixStack var1, VertexConsumer var2, int var3, int var4, KkFqGNasYgvVnABdYU var5) {
      var1.push();
      var1.translate(0.0F, 1.2F - (var5.isLay() ? 0.3F : 0.0F), 0.0F);
      var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(180.0F));
      var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var5.getBody()));
      this.head.render(var1, var2, var3, var4);
      this.neck.render(var1, var2, var3, var4);
      this.body.render(var1, var2, var3, var4);
      this.frontLeftLeg.render(var1, var2, var3, var4);
      this.frontRightLeg.render(var1, var2, var3, var4);
      this.leftBackLeg.render(var1, var2, var3, var4);
      this.rightBackLeg.render(var1, var2, var3, var4);
      this.tail.render(var1, var2, var3, var4);
      var1.pop();
   }
}
