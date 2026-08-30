package polaris.module.visual;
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


import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;

@nGBvL
@SRt3sbY
@Ml5nP
@dtp3NYrM8Z
public final class PrismespModule extends Module {
   public final StringSetting spinSpeed;
   public final StringSetting limbFollow;
   public final StringSetting size;
   public final StringSetting range;
   public final ModeSetting lines;
   public final ModeSetting filled;
   private static final int[][] EDGES = new int[][]{{0, 2}, {0, 3}, {0, 4}, {0, 5}, {1, 2}, {1, 3}, {1, 4}, {1, 5}, {2, 5}, {5, 3}, {3, 4}, {4, 2}};
   public static PrismespModule instance;
   private static final int[][] FACES = new int[][]{{0, 2, 5}, {0, 5, 3}, {0, 3, 4}, {0, 4, 2}, {1, 5, 2}, {1, 3, 5}, {1, 4, 3}, {1, 2, 4}};
   public final ModeSetting hidePlayers;
   private final ListSetting color = this.register(
      new ListSetting("Color", "Crystal color.", new Color(80, 180, 255))
   );
   public final ModeSetting self;
   private static final float[][] OCT = new float[][]{
      {0.0F, 1.15F, 0.0F}, {0.0F, -1.15F, 0.0F}, {0.0F, 0.0F, 1.0F}, {0.0F, 0.0F, -1.0F}, {-1.0F, 0.0F, 0.0F}, {1.0F, 0.0F, 0.0F}
   };
   public final ModeSetting showGlow;
   public static final List<I7oZwApMuUovASm8> BODY_CRYSTALS = j53QA1();

   public PrismespModule() {
      super(
         "PrismESP",
         "Full-body animated crystal suit on players.",
         Category.VISUAL
      );
      this.size = this.register(
         new StringSetting("Size", "Crystal size multiplier.", 1.0, 0.4, 2.2, 0.05)
      );
      this.range = this.register(
         new StringSetting("Range", "Render range.", 64.0, 8.0, 256.0, 1.0)
      );
      this.spinSpeed = this.register(
         new StringSetting("Spin", "Crystal spin speed.", 1.0, 0.0, 5.0, 0.1)
      );
      this.limbFollow = this.register(
         new StringSetting(
            "Limb Follow",
            "How strongly limbs follow walk cycle.",
            1.0,
            0.0,
            2.0,
            0.05
         )
      );
      this.hidePlayers = this.register(
         new ModeSetting("Hide Players", "Hide original player models.", true)
      );
      this.filled = this.register(
         new ModeSetting("Filled", "Draw filled crystal faces.", true)
      );
      this.lines = this.register(new ModeSetting("Edges", "Draw crystal edges.", true));
      this.showGlow = this.register(new ModeSetting("Glow", "Show body glow.", true));
      this.self = this.register(
         new ModeSetting("Self", "Render on yourself (F5).", false)
      );
      instance = this;
   }

   @F2Bz9ynN4nZas
   public void Ta0SbnoJW(eCxp6c9nLhwvCfxAZ var1) {
      if (mc.player != null && mc.world != null) {
         float var2 = var1.getPartialTicks();
         Vec3d var3 = mc.gameRenderer.getCamera().getCameraPos();
         MatrixStack var4 = var1.getStack();
         Immediate var5 = mc.getBufferBuilders().getEntityVertexConsumers();
         float var6 = this.range.getFloat() * this.range.getFloat();
         int var7 = this.color.getValue().getRGB();
         float var8 = this.size.getFloat();
         float var9 = this.spinSpeed.getFloat();
         float var10 = this.limbFollow.getFloat();
         long var11 = System.currentTimeMillis();
         ArrayList var13 = new ArrayList();

         for (AbstractClientPlayerEntity var15 : mc.world.getPlayers()) {
            if ((var15 != mc.player || this.self.getValue())
               && (var15 != mc.player || !mc.options.getPerspective().isFirstPerson())
               && var15.isAlive()) {
               double var16 = var15.getX() - mc.player.getX();
               double var18 = var15.getY() - mc.player.getY();
               double var20 = var15.getZ() - mc.player.getZ();
               if (!(var16 * var16 + var18 * var18 + var20 * var20 > var6)) {
                  var13.add(var15);
               }
            }
         }

         if (!var13.isEmpty()) {
            if (this.filled.getValue()) {
               VertexConsumer var22 = var5.getBuffer(sSCEwTHGySxCdEGPB.CRYSTAL_FILLED);

               for (AbstractClientPlayerEntity var28 : (java.util.List<AbstractClientPlayerEntity>)(java.util.List<?>)var13) {
                  this.GzBYA7(var4, var22, null, null, var28, var3, var2, var7, var8, var9, var10, var11, true, false, false);
               }

               var5.draw(sSCEwTHGySxCdEGPB.CRYSTAL_FILLED);
            }

            if (this.lines.getValue()) {
               VertexConsumer var23 = var5.getBuffer(sSCEwTHGySxCdEGPB.WORLD_PARTICLES_LINES);

               for (AbstractClientPlayerEntity var29 : (java.util.List<AbstractClientPlayerEntity>)(java.util.List<?>)var13) {
                  this.GzBYA7(var4, null, var23, null, var29, var3, var2, var7, var8, var9, var10, var11, false, true, false);
               }

               var5.draw(sSCEwTHGySxCdEGPB.WORLD_PARTICLES_LINES);
            }

            if (this.showGlow.getValue()) {
               for (AbstractClientPlayerEntity var27 : (java.util.List<AbstractClientPlayerEntity>)(java.util.List<?>)var13) {
                  double var30 = MathHelper.lerp(var2, var27.lastX, var27.getX());
                  double var31 = MathHelper.lerp(var2, var27.lastY, var27.getY()) + 1.0;
                  double var32 = MathHelper.lerp(var2, var27.lastZ, var27.getZ());
                  xgx4sJ2AaVFMtbjRZ.begin();
                  xgx4sJ2AaVFMtbjRZ.glow(var30, var31 + 0.2, var32, 0.55F * var8, var7, 0.4F);
                  xgx4sJ2AaVFMtbjRZ.glow(var30, var31 - 0.3, var32, 0.4F * var8, var7, 0.25F);
                  xgx4sJ2AaVFMtbjRZ.end();
               }
            }
         }
      }
   }

   public void GzBYA7(
      MatrixStack var1,
      VertexConsumer var2,
      VertexConsumer var3,
      VertexConsumer var4,
      AbstractClientPlayerEntity var5,
      Vec3d var6,
      float var7,
      int var8,
      float var9,
      float var10,
      float var11,
      long var12,
      boolean var14,
      boolean var15,
      boolean var16
   ) {
      double var17 = MathHelper.lerp(var7, var5.lastX, var5.getX()) - var6.x;
      double var19 = MathHelper.lerp(var7, var5.lastY, var5.getY()) - var6.y;
      double var21 = MathHelper.lerp(var7, var5.lastZ, var5.getZ()) - var6.z;
      float var23 = MathHelper.lerpAngleDegrees(var7, var5.lastBodyYaw, var5.bodyYaw);
      float var24 = MathHelper.lerpAngleDegrees(var7, var5.lastHeadYaw, var5.headYaw);
      float var25 = MathHelper.lerp(var7, var5.lastPitch, var5.getPitch());
      float var26 = var5.limbAnimator.getAnimationProgress(var7);
      float var27 = MathHelper.clamp(var5.limbAnimator.getAmplitude(var7), 0.0F, 1.0F);
      float var28 = var26 * 0.6662F;
      float var29 = var27 * 1.4F * var11;
      boolean var30 = var5.isInSneakingPose();
      float var31 = var30 ? -0.18F : 0.0F;
      float var32 = MathHelper.wrapDegrees(var24 - var23);
      float var33 = MathHelper.cos(var28) * var29 * 48.0F;
      float var34 = MathHelper.cos(var28 + (float) Math.PI) * var29 * 48.0F;
      float var35 = MathHelper.cos(var28 + (float) Math.PI) * var29 * 42.0F;
      float var36 = MathHelper.cos(var28) * var29 * 42.0F;
      if (var5.handSwinging) {
         float var37 = var5.getHandSwingProgress(var7);
         var33 += -MathHelper.sin(var37 * (float) Math.PI) * 55.0F;
      }

      var1.push();
      var1.translate(var17, var19, var21);
      var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-var23));

      for (I7oZwApMuUovASm8 var38 : BODY_CRYSTALS) {
         float var39 = 0.0F;
         float var40 = 0.0F;
         float var41 = 0.0F;
         float var42 = 0.0F;
         float var43 = 0.0F;
         float var44 = 0.0F;
         switch (var38.limb) {
            case BODY:
               var43 = var30 ? 1.38F : 1.52F;
               var41 = var32;
               var39 = var25 * 0.55F;
               break;
            case ARM_L:
               var43 = var31;
               var39 = var30 ? 16.0F : 0.0F;
               break;
            case LEG_R:
               var42 = -0.32F;
               var43 = var30 ? 1.2F : 1.35F;
               var39 = var33;
               var40 = var27 * 5.0F;
               break;
            case ARM_R:
               var42 = 0.32F;
               var43 = var30 ? 1.2F : 1.35F;
               var39 = var34;
               var40 = -var27 * 5.0F;
               break;
            case LEG_L:
               var42 = -0.12F;
               var43 = var30 ? 0.55F : 0.7F;
               var39 = var35;
               break;
            case HEAD:
               var42 = 0.12F;
               var43 = var30 ? 0.55F : 0.7F;
               var39 = var36;
         }

         float var45 = var38.ox - var42;
         float var46 = var38.oy - var43 + (var38.limb != dU6vH0d9m19.BODY && var38.limb != dU6vH0d9m19.HEAD ? 0.0F : var31);
         float var47 = var38.oz - var44;
         if (var38.limb == dU6vH0d9m19.HEAD) {
            var45 = var38.ox;
            var46 = var38.oy - (var30 ? 1.38F : 1.52F) + var31 * 0.3F;
            var47 = var38.oz;
         }

         if (var38.limb == dU6vH0d9m19.BODY) {
            var45 = var38.ox;
            var46 = var38.oy + var31;
            var47 = var38.oz;
         }

         float var48 = MathHelper.sin((float)var12 * 0.0038F + var38.phase * 0.7F) * 0.012F;
         float var49 = 1.0F + MathHelper.sin((float)var12 * 0.0045F + var38.phase * 0.55F) * 0.05F;
         float var50 = (float)(var12 % 9000L) / 9000.0F * 360.0F * var10 + var38.phase * 17.0F;
         float var51 = MathHelper.sin((float)var12 * 0.0022F + var38.phase * 0.4F) * 10.0F;
         var1.push();
         if (var38.limb != dU6vH0d9m19.BODY) {
            var1.translate(var42, var43, var44);
            if (var38.limb == dU6vH0d9m19.HEAD) {
               var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-var41));
            }

            var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var39));
            var1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var40));
            var1.translate(var45, var46 + var48, var47);
         } else {
            var1.translate(var45, var46 + var48, var47);
            var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var39));
         }

         var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var50));
         var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var51));
         var1.scale(var38.sx * var9 * var49, var38.sy * var9 * var49, var38.sz * var9 * var49);
         Entry var52 = var1.peek();
         boolean var53 = var38.limb == dU6vH0d9m19.HEAD;
         int var54 = ColorUtil.withAlpha(var8, var53 ? 100 : 70);
         int var55 = ColorUtil.withAlpha(var8, var53 ? 255 : 200);
         if (var14 && var2 != null) {
            for (int[] var59 : FACES) {
               float[] var60 = OCT[var59[0]];
               float[] var61 = OCT[var59[1]];
               float[] var62 = OCT[var59[2]];
               var2.vertex(var52, var60[0], var60[1], var60[2]).color(var54);
               var2.vertex(var52, var61[0], var61[1], var61[2]).color(var54);
               var2.vertex(var52, var62[0], var62[1], var62[2]).color(var54);
               var2.vertex(var52, var62[0], var62[1], var62[2]).color(var54);
            }
         }

         if (var15 && var3 != null) {
            for (int[] var67 : EDGES) {
               float[] var68 = OCT[var67[0]];
               float[] var69 = OCT[var67[1]];
               var3.vertex(var52, var68[0], var68[1], var68[2]).color(var55);
               var3.vertex(var52, var69[0], var69[1], var69[2]).color(var55);
            }
         }

         var1.pop();
      }

      var1.pop();
   }

   public static PrismespModule getInstance() {
      return instance;
   }

   public static List<I7oZwApMuUovASm8> j53QA1() {
      ArrayList var0 = new ArrayList();
      int var1 = 0;
      var0.add(new I7oZwApMuUovASm8(0.0F, 1.72F, 0.0F, 0.2F, 0.22F, 0.2F, dU6vH0d9m19.HEAD, var1++));
      var0.add(new I7oZwApMuUovASm8(0.12F, 1.62F, 0.06F, 0.1F, 0.11F, 0.1F, dU6vH0d9m19.HEAD, var1++));
      var0.add(new I7oZwApMuUovASm8(-0.12F, 1.62F, 0.06F, 0.1F, 0.11F, 0.1F, dU6vH0d9m19.HEAD, var1++));
      var0.add(new I7oZwApMuUovASm8(0.0F, 1.58F, -0.1F, 0.11F, 0.12F, 0.11F, dU6vH0d9m19.HEAD, var1++));
      var0.add(new I7oZwApMuUovASm8(0.0F, 1.28F, 0.08F, 0.16F, 0.14F, 0.12F, dU6vH0d9m19.BODY, var1++));
      var0.add(new I7oZwApMuUovASm8(0.0F, 1.1F, 0.1F, 0.18F, 0.16F, 0.13F, dU6vH0d9m19.BODY, var1++));
      var0.add(new I7oZwApMuUovASm8(0.0F, 0.92F, 0.08F, 0.17F, 0.14F, 0.12F, dU6vH0d9m19.BODY, var1++));
      var0.add(new I7oZwApMuUovASm8(0.0F, 0.76F, 0.04F, 0.15F, 0.12F, 0.11F, dU6vH0d9m19.BODY, var1++));
      var0.add(new I7oZwApMuUovASm8(0.16F, 1.15F, 0.02F, 0.1F, 0.12F, 0.09F, dU6vH0d9m19.BODY, var1++));
      var0.add(new I7oZwApMuUovASm8(-0.16F, 1.15F, 0.02F, 0.1F, 0.12F, 0.09F, dU6vH0d9m19.BODY, var1++));
      var0.add(new I7oZwApMuUovASm8(0.14F, 0.95F, 0.02F, 0.09F, 0.11F, 0.08F, dU6vH0d9m19.BODY, var1++));
      var0.add(new I7oZwApMuUovASm8(-0.14F, 0.95F, 0.02F, 0.09F, 0.11F, 0.08F, dU6vH0d9m19.BODY, var1++));
      var0.add(new I7oZwApMuUovASm8(0.0F, 1.18F, -0.1F, 0.12F, 0.14F, 0.1F, dU6vH0d9m19.BODY, var1++));
      var0.add(new I7oZwApMuUovASm8(0.0F, 0.98F, -0.09F, 0.12F, 0.13F, 0.1F, dU6vH0d9m19.BODY, var1++));
      var0.add(new I7oZwApMuUovASm8(-0.36F, 1.38F, 0.0F, 0.11F, 0.12F, 0.11F, dU6vH0d9m19.ARM_R, var1++));
      var0.add(new I7oZwApMuUovASm8(-0.38F, 1.22F, 0.0F, 0.1F, 0.13F, 0.1F, dU6vH0d9m19.ARM_R, var1++));
      var0.add(new I7oZwApMuUovASm8(-0.4F, 1.05F, 0.0F, 0.09F, 0.12F, 0.09F, dU6vH0d9m19.ARM_R, var1++));
      var0.add(new I7oZwApMuUovASm8(-0.42F, 0.88F, 0.0F, 0.09F, 0.12F, 0.09F, dU6vH0d9m19.ARM_R, var1++));
      var0.add(new I7oZwApMuUovASm8(-0.43F, 0.72F, 0.0F, 0.08F, 0.1F, 0.08F, dU6vH0d9m19.ARM_R, var1++));
      var0.add(new I7oZwApMuUovASm8(0.36F, 1.38F, 0.0F, 0.11F, 0.12F, 0.11F, dU6vH0d9m19.ARM_L, var1++));
      var0.add(new I7oZwApMuUovASm8(0.38F, 1.22F, 0.0F, 0.1F, 0.13F, 0.1F, dU6vH0d9m19.ARM_L, var1++));
      var0.add(new I7oZwApMuUovASm8(0.4F, 1.05F, 0.0F, 0.09F, 0.12F, 0.09F, dU6vH0d9m19.ARM_L, var1++));
      var0.add(new I7oZwApMuUovASm8(0.42F, 0.88F, 0.0F, 0.09F, 0.12F, 0.09F, dU6vH0d9m19.ARM_L, var1++));
      var0.add(new I7oZwApMuUovASm8(0.43F, 0.72F, 0.0F, 0.08F, 0.1F, 0.08F, dU6vH0d9m19.ARM_L, var1++));
      var0.add(new I7oZwApMuUovASm8(-0.14F, 0.62F, 0.0F, 0.12F, 0.14F, 0.11F, dU6vH0d9m19.LEG_R, var1++));
      var0.add(new I7oZwApMuUovASm8(-0.14F, 0.42F, 0.0F, 0.11F, 0.14F, 0.1F, dU6vH0d9m19.LEG_R, var1++));
      var0.add(new I7oZwApMuUovASm8(-0.14F, 0.24F, 0.0F, 0.1F, 0.13F, 0.1F, dU6vH0d9m19.LEG_R, var1++));
      var0.add(new I7oZwApMuUovASm8(-0.14F, 0.08F, 0.02F, 0.11F, 0.1F, 0.12F, dU6vH0d9m19.LEG_R, var1++));
      var0.add(new I7oZwApMuUovASm8(0.14F, 0.62F, 0.0F, 0.12F, 0.14F, 0.11F, dU6vH0d9m19.LEG_L, var1++));
      var0.add(new I7oZwApMuUovASm8(0.14F, 0.42F, 0.0F, 0.11F, 0.14F, 0.1F, dU6vH0d9m19.LEG_L, var1++));
      var0.add(new I7oZwApMuUovASm8(0.14F, 0.24F, 0.0F, 0.1F, 0.13F, 0.1F, dU6vH0d9m19.LEG_L, var1++));
      var0.add(new I7oZwApMuUovASm8(0.14F, 0.08F, 0.02F, 0.11F, 0.1F, 0.12F, dU6vH0d9m19.LEG_L, var1++));
      return List.copyOf(var0);
   }

   public static boolean shouldHidePlayers() {
      return instance != null && instance.isEnabled() && instance.hidePlayers.getValue();
   }
}
