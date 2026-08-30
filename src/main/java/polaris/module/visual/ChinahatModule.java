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
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;

@Ml5nP
@VaQXV
@SRt3sbY
public final class ChinahatModule extends Module {
   public final StringSetting opacity;
   public final StringSetting bob;
   public final StringSetting height;
   public static final float HEAD_PIVOT = 1.501F;
   public final KeybindSetting colorMode;
   public final ModeSetting underside;
   public static final float BRIM_ABOVE_PIVOT = 0.503F;
   public final ModeSetting players;
   public final StringSetting spinSpeed;
   public final StringSetting lift;
   private final ModeSetting self = this.register(
      new ModeSetting("Self", "Render on yourself.", true)
   );
   public final StringSetting radius;
   public static final int SEGMENTS = 96;
   public static final float TIP_ALPHA = 0.58F;
   public final StringSetting ringPosition;
   private static final float[] RING_ALPHA = new float[]{0.68F, 0.42F};
   public static final String COLOR_CUSTOM = "Custom";
   public static final float CROUCH_DROP = 0.28F;
   public final ListSetting customColor;
   public static final String COLOR_THEME = "Theme";
   public final ModeSetting rings;
   private static final float[][] RING_BANDS = new float[][]{{0.0F, 0.07F}, {-0.13F, -0.08F}};

   public ChinahatModule() {
      super(
         "ChinaHat",
         "Conical hat above the head, in the theme colour.",
         Category.VISUAL
      );
      this.players = this.register(
         new ModeSetting("Players", "Render on other players.", true)
      );
      this.radius = this.register(
         new StringSetting("Radius", "Brim radius.", 0.56, 0.3, 1.0, 0.01)
      );
      this.height = this.register(
         new StringSetting("Height", "Cone height.", 0.27, 0.1, 0.7, 0.01)
      );
      this.lift = this.register(
         new StringSetting("Lift", "Extra height above the head.", 0.0, -0.2, 0.5, 0.01)
      );
      this.opacity = this.register(
         new StringSetting("Opacity", "Brim opacity (%).", 92.0, 10.0, 100.0, 1.0)
      );
      this.rings = this.register(
         new ModeSetting("Rings", "Decorative rings around the cone.", true)
      );
      this.ringPosition = this.register(
         new StringSetting(
            "Ring Position",
            "Where the rings sit: 0 = tip, 1 = brim.",
            0.86,
            0.15,
            1.0,
            0.01
         )
      );
      this.underside = this.register(
         new ModeSetting("Underside", "Fill the hat from below.", true)
      );
      this.spinSpeed = this.register(
         new StringSetting(
            "Spin", "Rotation speed (0 = static).", 0.0, 0.0, 120.0, 1.0
         )
      );
      this.bob = this.register(
         new StringSetting(
            "Bob", "Floating amplitude (0 = off).", 0.0, 0.0, 0.12, 0.005
         )
      );
      this.colorMode = this.register(
         new KeybindSetting(
            "Color",
            "Where the hat takes its colour from.",
            "Theme",
            "Theme",
            "Custom"
         )
      );
      this.customColor = this.register(
         new ListSetting("Custom Color", "Hat colour.", new Color(255, 120, 90))
      );
      this.customColor.visibleWhen(() -> this.colorMode.is("Custom"));
      this.ringPosition.visibleWhen(this.rings::getValue);
   }

   @F2Bz9ynN4nZas
   public void imtbzMYtb(eCxp6c9nLhwvCfxAZ var1) {
      if (mc.player != null && mc.world != null) {
         float var2 = var1.getPartialTicks();
         Vec3d var3 = mc.gameRenderer.getCamera().getCameraPos();
         MatrixStack var4 = var1.getStack();
         Immediate var5 = mc.getBufferBuilders().getEntityVertexConsumers();
         if (this.self.getValue() && !mc.options.getPerspective().isFirstPerson() && this.BAddS24(mc.player)) {
            this.UZzSs8upJWth(var4, var5, mc.player, var2, var3);
         }

         if (this.players.getValue()) {
            for (PlayerEntity var7 : mc.world.getPlayers()) {
               if (var7 != mc.player && this.BAddS24(var7)) {
                  this.UZzSs8upJWth(var4, var5, var7, var2, var3);
               }
            }
         }

         var5.draw(sSCEwTHGySxCdEGPB.CRYSTAL_GLOW);
         var5.draw(sSCEwTHGySxCdEGPB.CRYSTAL_FILLED);
      }
   }

   public boolean BAddS24(PlayerEntity var1) {
      return var1 != null && var1.isAlive() && !var1.isSpectator() && !var1.isInvisible();
   }

   public void MDnKCjT9(MatrixStack var1, VertexConsumer var2, float var3, float var4, float var5, float var6, int var7) {
      Entry var8 = var1.peek();
      float var9 = 0.06544985F;
      float var10 = var3 * var5;
      float var11 = var3 * var6;
      float var12 = var4 * (1.0F - var5) + 0.002F;
      float var13 = var4 * (1.0F - var6) + 0.002F;

      for (int var14 = 0; var14 < 96; var14++) {
         float var15 = var14 * var9;
         float var16 = (var14 + 1) * var9;
         float var17 = MathHelper.cos(var15);
         float var18 = MathHelper.sin(var15);
         float var19 = MathHelper.cos(var16);
         float var20 = MathHelper.sin(var16);
         var2.vertex(var8, var17 * var10, var12, var18 * var10).color(var7);
         var2.vertex(var8, var17 * var11, var13, var18 * var11).color(var7);
         var2.vertex(var8, var19 * var11, var13, var20 * var11).color(var7);
         var2.vertex(var8, var19 * var10, var12, var20 * var10).color(var7);
      }
   }

   public int HNffwNnSyZ() {
      return this.colorMode.is("Custom") ? this.customColor.getValue().getRGB() : HQYMOA2zFW.current().accentColor;
   }

   public void UZzSs8upJWth(MatrixStack var1, Immediate var2, PlayerEntity var3, float var4, Vec3d var5) {
      double var6 = MathHelper.lerp(var4, var3.lastX, var3.getX()) - var5.x;
      double var8 = MathHelper.lerp(var4, var3.lastY, var3.getY()) - var5.y;
      double var10 = MathHelper.lerp(var4, var3.lastZ, var3.getZ()) - var5.z;
      float var12 = 1.501F + (var3.isInSneakingPose() ? -0.28F : 0.0F);
      float var13 = (float)(System.currentTimeMillis() % 3600000L) / 1000.0F;
      float var14 = this.bob.getFloat() <= 1.0E-4F ? 0.0F : (float)Math.sin(var13 * 1.7F) * this.bob.getFloat();
      var1.push();
      var1.translate(var6, var8 + var12, var10);
      float var15 = MathHelper.lerpAngleDegrees(var4, var3.lastHeadYaw, var3.headYaw);
      float var16 = MathHelper.lerp(var4, var3.lastPitch, var3.getPitch());
      var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-var15));
      var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var16));
      var1.translate(0.0F, 0.503F + this.lift.getFloat() + var14, 0.0F);
      if (this.spinSpeed.getFloat() > 0.01F) {
         var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var13 * this.spinSpeed.getFloat() % 360.0F));
      }

      int var17 = this.HNffwNnSyZ();
      int var18 = Math.round(255.0F * MathHelper.clamp(this.opacity.getFloat() / 100.0F, 0.0F, 1.0F));
      int var19 = ColorUtil.withAlpha(var17, var18);
      int var20 = ColorUtil.withAlpha(ColorUtil.lerpColor(var17, ColorUtil.WHITE, 0.35F), Math.round(var18 * 0.58F));
      float var21 = this.radius.getFloat();
      float var22 = this.height.getFloat();
      VertexConsumer var23 = var2.getBuffer(sSCEwTHGySxCdEGPB.CRYSTAL_FILLED);
      this.pEbN053sRuY(var1, var23, var21, var22, var20, var19, false);
      if (this.underside.getValue()) {
         this.pEbN053sRuY(
            var1,
            var23,
            var21 * 0.995F,
            var22 * 0.98F,
            ColorUtil.withAlpha(var20, Math.round(var18 * 0.35F)),
            ColorUtil.withAlpha(var19, Math.round(var18 * 0.6F)),
            true
         );
      }

      if (this.rings.getValue()) {
         VertexConsumer var24 = var2.getBuffer(sSCEwTHGySxCdEGPB.CRYSTAL_GLOW);
         int var25 = ColorUtil.lerpColor(var17, ColorUtil.WHITE, 0.55F);
         float var26 = this.ringPosition.getFloat();

         for (int var27 = 0; var27 < RING_BANDS.length; var27++) {
            float var28 = MathHelper.clamp(var26 + RING_BANDS[var27][0], 0.05F, 1.0F);
            float var29 = MathHelper.clamp(var26 + RING_BANDS[var27][1], 0.05F, 1.0F);
            if (!(var29 - var28 < 0.005F)) {
               this.MDnKCjT9(var1, var24, var21, var22, var28, var29, ColorUtil.withAlpha(var25, Math.round(var18 * RING_ALPHA[var27])));
            }
         }
      }

      var1.pop();
   }

   public void pEbN053sRuY(MatrixStack var1, VertexConsumer var2, float var3, float var4, int var5, int var6, boolean var7) {
      Entry var8 = var1.peek();
      float var9 = 0.06544985F;

      for (int var10 = 0; var10 < 96; var10++) {
         float var11 = (var7 ? 96 - var10 : var10) * var9;
         float var12 = (var7 ? 96 - var10 - 1 : var10 + 1) * var9;
         float var13 = MathHelper.cos(var11) * var3;
         float var14 = MathHelper.sin(var11) * var3;
         float var15 = MathHelper.cos(var12) * var3;
         float var16 = MathHelper.sin(var12) * var3;
         var2.vertex(var8, 0.0F, var4, 0.0F).color(var5);
         var2.vertex(var8, var13, 0.0F, var14).color(var6);
         var2.vertex(var8, var15, 0.0F, var16).color(var6);
         var2.vertex(var8, var15, 0.0F, var16).color(var6);
      }
   }
}
