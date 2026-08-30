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


import java.awt.Color;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;

@dtp3NYrM8Z
@Ml5nP
public final class eCxwQbKURSpYP5gcI3 implements MinecraftInstance {
   public final ModeSetting self;
   public final ModeSetting players;
   public final ListSetting color;
   public final StringSetting flapStrength;
   public final ModeSetting enabled = new ModeSetting(
      "Wings", "Animated translucent wings behind the back.", false
   );
   public final Map<PlayerEntity, xkoOlmsPYczqEvsuS9> states;
   public final StringSetting flapSpeed;
   public final StringSetting size;
   private static final float[][] SHAPE = new float[][]{
      {0.06F, 0.08F, 0.95F},
      {0.22F, 0.38F, 0.88F},
      {0.48F, 0.78F, 0.72F},
      {0.78F, 0.42F, 0.62F},
      {1.06F, 0.58F, 0.5F},
      {1.28F, 0.22F, 0.38F},
      {1.18F, -0.08F, 0.34F},
      {1.32F, -0.48F, 0.26F},
      {1.02F, -0.38F, 0.28F},
      {0.96F, -0.86F, 0.18F},
      {0.66F, -0.62F, 0.22F},
      {0.42F, -1.08F, 0.14F},
      {0.18F, -0.48F, 0.22F},
      {0.08F, -0.12F, 0.55F}
   };

   public eCxwQbKURSpYP5gcI3() {
      this.self = new ModeSetting("Wing Self", "Render on yourself.", true);
      this.players = new ModeSetting(
         "Wing Players", "Render on other players.", false
      );
      this.size = new StringSetting("Wing Size", "Wing scale.", 1.0, 0.6, 1.6, 0.05);
      this.flapSpeed = new StringSetting(
         "Wing Flap Speed", "Wing flap speed.", 1.0, 0.2, 2.5, 0.05
      );
      this.flapStrength = new StringSetting(
         "Wing Flap Strength",
         "How wide the wings beat.",
         1.0,
         0.2,
         2.0,
         0.05
      );
      this.color = new ListSetting(
         "Wing Color", "Wing color.", new Color(127, 242, 255, 220)
      );
      this.states = new IdentityHashMap<>();
      this.self.visibleWhen(this.enabled::getValue);
      this.players.visibleWhen(this.enabled::getValue);
      this.size.visibleWhen(this.enabled::getValue);
      this.flapSpeed.visibleWhen(this.enabled::getValue);
      this.flapStrength.visibleWhen(this.enabled::getValue);
      this.color.visibleWhen(this.enabled::getValue);
   }

   public boolean FXOHHC(PlayerEntity var1) {
      return var1.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA);
   }

   public void onDisable() {
      this.states.clear();
   }

   public void yA4ZumIS86H(MatrixStack var1, VertexConsumer var2, float var3, float var4, int var5, int var6) {
      Entry var7 = var1.peek();

      for (int var8 = 0; var8 < SHAPE.length; var8++) {
         float[] var9 = SHAPE[var8];
         float[] var10 = SHAPE[(var8 + 1) % SHAPE.length];
         int var11 = this.YGuoKjJt(var6, var9[2]);
         int var12 = this.YGuoKjJt(var6, var10[2]);
         var2.vertex(var7, 0.0F, 0.0F, 0.0F).color(var5);
         var2.vertex(var7, var3 * var9[0] * var4, var9[1] * var4, 0.0F).color(var11);
         var2.vertex(var7, var3 * var10[0] * var4, var10[1] * var4, 0.0F).color(var12);
         var2.vertex(var7, var3 * var10[0] * var4, var10[1] * var4, 0.0F).color(var12);
      }
   }

   public int YGuoKjJt(int var1, float var2) {
      return ColorUtil.withAlpha(var1, MathHelper.clamp((int)(ColorUtil.getAlpha(var1) * var2), 0, 255));
   }

   public void j4WKxuS2JAVP(MatrixStack var1, Immediate var2, PlayerEntity var3, float var4, Vec3d var5) {
      xkoOlmsPYczqEvsuS9 var6 = this.states.computeIfAbsent(var3, var0 -> new xkoOlmsPYczqEvsuS9());
      var6.tick(var3, var4, this.flapSpeed.getFloat(), this.flapStrength.getFloat());
      double var7 = MathHelper.lerp(var4, var3.lastX, var3.getX()) - var5.x;
      double var9 = MathHelper.lerp(var4, var3.lastY, var3.getY()) - var5.y;
      double var11 = MathHelper.lerp(var4, var3.lastZ, var3.getZ()) - var5.z;
      int var13 = this.color.getValue().getRGB();
      int var14 = ColorUtil.lerpColor(var13, -1, 0.35F);
      int var15 = ColorUtil.lerpColor(var13, -1, 0.6F);
      float var16 = this.size.getFloat() * var6.scaleMul;
      var1.push();
      var1.translate(var7, var9, var11);
      var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0F - var6.bodyYaw));
      if (var6.pitch != 0.0F) {
         var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var6.pitch));
      }

      var1.translate(0.0F, var6.anchorY, var6.anchorZ);
      var1.scale(var16, var16, var16);
      this.GFVAHEkGWQCR(var1, var2, -1.0F, var6, var13, var14, var15);
      this.GFVAHEkGWQCR(var1, var2, 1.0F, var6, var13, var14, var15);
      var1.pop();
   }

   public void GFVAHEkGWQCR(MatrixStack var1, Immediate var2, float var3, xkoOlmsPYczqEvsuS9 var4, int var5, int var6, int var7) {
      var1.push();
      var1.translate(var3 * var4.sideOffset, 0.0F, 0.05F);
      var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var3 * var4.openAngle));
      var1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var3 * var4.roll));
      var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var4.sidePitch + var4.flapPitch * var3 * 0.15F));
      VertexConsumer var8 = var2.getBuffer(sSCEwTHGySxCdEGPB.CRYSTAL_GLOW);
      this.yA4ZumIS86H(var1, var8, var3, 1.28F, ColorUtil.withAlpha(var6, 48), ColorUtil.withAlpha(var6, 0));
      this.yA4ZumIS86H(var1, var8, var3, 0.92F, ColorUtil.withAlpha(var7, 58), ColorUtil.withAlpha(var7, 0));
      VertexConsumer var9 = var2.getBuffer(sSCEwTHGySxCdEGPB.CRYSTAL_FILLED);
      this.yA4ZumIS86H(var1, var9, var3, 1.0F, ColorUtil.withAlpha(var5, 210), ColorUtil.withAlpha(var5, 16));
      var1.translate(0.0F, 0.02F, -0.015F);
      this.yA4ZumIS86H(var1, var9, var3, 0.86F, ColorUtil.withAlpha(var5, 120), ColorUtil.withAlpha(var5, 8));
      var1.pop();
   }

   public void onWorldRender(eCxp6c9nLhwvCfxAZ var1) {
      if (mc.player != null && mc.world != null) {
         float var2 = var1.getPartialTicks();
         Vec3d var3 = mc.gameRenderer.getCamera().getCameraPos();
         MatrixStack var4 = var1.getStack();
         Immediate var5 = mc.getBufferBuilders().getEntityVertexConsumers();
         if (this.self.getValue() && !mc.options.getPerspective().isFirstPerson() && mc.player.isAlive() && !this.FXOHHC(mc.player)) {
            this.j4WKxuS2JAVP(var4, var5, mc.player, var2, var3);
         }

         if (this.players.getValue()) {
            for (PlayerEntity var7 : mc.world.getPlayers()) {
               if (var7 != mc.player && var7.isAlive() && !this.FXOHHC(var7)) {
                  this.j4WKxuS2JAVP(var4, var5, var7, var2, var3);
               }
            }
         }

         this.states.keySet().removeIf(var0 -> var0 == null || !var0.isAlive() || var0.isRemoved());
         var5.draw(sSCEwTHGySxCdEGPB.CRYSTAL_GLOW);
         var5.draw(sSCEwTHGySxCdEGPB.CRYSTAL_FILLED);
      }
   }

   public List<Setting<?>> settings() {
      return List.of(this.enabled, this.self, this.players, this.size, this.flapSpeed, this.flapStrength, this.color);
   }

   public boolean isOn() {
      return this.enabled.getValue();
   }
}
