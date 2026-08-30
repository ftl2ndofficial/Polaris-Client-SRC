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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;

@nGBvL
@Ml5nP
@esYAbDw
@SRt3sbY
public final class f0Vub3o6JiZAF3Vx implements MinecraftInstance {
   public final StringSetting lifetime;
   public final StringSetting wingSize;
   public static final float UNIT = 0.0625F;
   public static final int TOTEM_EVENT_ID = 35;
   public static final int MAX_GHOSTS = 8;
   public final List<TZrwgKerKaveRzHwQE> ghosts;
   public final ListSetting color;
   public final ModeSetting enabled = new ModeSetting(
      "Totem Angel", "Angel ghost with wings on totem pop.", false
   );
   public final StringSetting riseHeight = new StringSetting(
      "Angel Rise Height",
      "How high the ghost floats.",
      3.2,
      0.5,
      6.0,
      0.1
   );
   private static final float[][] WING_SHAPE = new float[][]{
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

   public f0Vub3o6JiZAF3Vx() {
      this.lifetime = new StringSetting(
         "Angel Lifetime", "Ghost lifetime in seconds.", 3.2, 0.5, 7.0, 0.1
      );
      this.wingSize = new StringSetting(
         "Angel Wing Size", "Wing scale.", 1.15, 0.5, 2.0, 0.05
      );
      this.color = new ListSetting(
         "Angel Color", "Ghost color.", new Color(127, 242, 255, 200)
      );
      this.ghosts = new ArrayList<>();
      this.riseHeight.visibleWhen(this.enabled::getValue);
      this.lifetime.visibleWhen(this.enabled::getValue);
      this.wingSize.visibleWhen(this.enabled::getValue);
      this.color.visibleWhen(this.enabled::getValue);
   }

   public void suhOXkATz(
      Entry var1,
      VertexConsumer var2,
      int var3,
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
      float var15
   ) {
      var2.vertex(var1, var4, var5, var6).color(var3);
      var2.vertex(var1, var7, var8, var9).color(var3);
      var2.vertex(var1, var10, var11, var12).color(var3);
      var2.vertex(var1, var13, var14, var15).color(var3);
   }

   public float xrzVzTvAbWE3(float var1) {
      return this.guwgHFjIToi(MathHelper.clamp((var1 - 0.28F) / 0.55F, 0.0F, 1.0F));
   }

   public void onPacket(YTg1JxEMt7 var1) {
      try {
         if (!var1.isReceive() || mc.world == null) {
            return;
         }

         if (!(var1.getPacket() instanceof EntityStatusS2CPacket var2)) {
            return;
         }

         if (var2.getStatus() != 35) {
            return;
         }

         if (!(var2.getEntity(mc.world) instanceof PlayerEntity var4 && var4.isAlive())) {
            return;
         }

         if (this.ghosts.size() >= 8) {
            this.ghosts.remove(0);
         }

         float var5 = MathHelper.lerpAngleDegrees(1.0F, var4.lastBodyYaw, var4.bodyYaw);
         this.ghosts.add(new TZrwgKerKaveRzHwQE(var4.getX(), var4.getY(), var4.getZ(), var5, System.currentTimeMillis()));
      } catch (Throwable var6) {
      }
   }

   public void U9FEVPR(
      MatrixStack var1,
      VertexConsumer var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      int var10,
      int var11,
      int var12,
      int var13,
      int var14,
      int var15
   ) {
      var1.push();
      var1.translate((var4 + var7) * 0.0625F, (var5 + var8) * 0.0625F, (var6 + var9) * 0.0625F);
      this.PV7mwpjIWezv(var1.peek(), var2, var3, var10 * 0.0625F, var11 * 0.0625F, var12 * 0.0625F, var13 * 0.0625F, var14 * 0.0625F, var15 * 0.0625F);
      var1.pop();
   }

   public void onDisable() {
      this.ghosts.clear();
   }

   public float MfgUpwNPxuyS(float var1) {
      float var2 = MathHelper.clamp(var1, 0.0F, 1.0F);
      float var3 = this.guwgHFjIToi(MathHelper.clamp(var2 / 0.12F, 0.0F, 1.0F));
      float var4 = 1.0F - this.guwgHFjIToi(MathHelper.clamp((var2 - 0.4F) / 0.6F, 0.0F, 1.0F));
      return 0.78F * var3 * var4;
   }

   public List<Setting<?>> settings() {
      return List.of(this.enabled, this.riseHeight, this.lifetime, this.wingSize, this.color);
   }

   public float guwgHFjIToi(float var1) {
      return 1.0F - (float)Math.pow(1.0F - var1, 3.0);
   }

   public void eAqHxwZp(MatrixStack var1, VertexConsumer var2, float var3, float var4, int var5, int var6) {
      Entry var7 = var1.peek();

      for (int var8 = 0; var8 < WING_SHAPE.length; var8++) {
         float[] var9 = WING_SHAPE[var8];
         float[] var10 = WING_SHAPE[(var8 + 1) % WING_SHAPE.length];
         int var11 = ColorUtil.withAlpha(var6, MathHelper.clamp((int)(ColorUtil.getAlpha(var6) * var9[2]), 0, 255));
         int var12 = ColorUtil.withAlpha(var6, MathHelper.clamp((int)(ColorUtil.getAlpha(var6) * var10[2]), 0, 255));
         var2.vertex(var7, 0.0F, 0.0F, 0.0F).color(var5);
         var2.vertex(var7, var3 * var9[0] * var4, var9[1] * var4, 0.0F).color(var11);
         var2.vertex(var7, var3 * var10[0] * var4, var10[1] * var4, 0.0F).color(var12);
         var2.vertex(var7, var3 * var10[0] * var4, var10[1] * var4, 0.0F).color(var12);
      }
   }

   public void ELIRXYLv(MatrixStack var1, Immediate var2, TZrwgKerKaveRzHwQE var3, Vec3d var4, int var5, float var6) {
      double var7 = this.riseHeight.getValue() * this.XRk2fi7k2(Math.min(var6, 0.75F) / 0.75F);
      float var9 = this.MfgUpwNPxuyS(var6);
      if (!(var9 <= 0.01F)) {
         int var10 = ColorUtil.withAlpha(var5, (int)(var9 * 255.0F));
         int var11 = ColorUtil.withAlpha(var5, (int)(var9 * 210.0F));
         float var12 = MathHelper.sin(var6 * 14.0F) * 16.0F * (1.0F - var6 * 0.4F);
         float var13 = 18.0F + var12 + var6 * 22.0F;
         float var14 = var6 * 12.0F;
         float var15 = this.wingSize.getFloat() * (0.85F + 0.2F * (1.0F - var6));
         var1.push();
         var1.translate(var3.x - var4.x, var3.y - var4.y + var7, var3.z - var4.z);
         var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0F - var3.bodyYaw + var14));
         var1.scale(-1.0F, -1.0F, 1.0F);
         var1.translate(0.0, -1.501, 0.0);
         float var16 = this.xrzVzTvAbWE3(var6);
         float var17 = -7.0F * var16;
         float var18 = -4.0F * var16;
         float var19 = 6.0F * var16;
         float var20 = 4.0F * var16;
         float var21 = 2.5F * var16;
         VertexConsumer var22 = var2.getBuffer(sSCEwTHGySxCdEGPB.CRYSTAL_FILLED);
         this.U9FEVPR(var1, var22, var10, 0.0F, 0.0F, 0.0F, 0.0F, var17, 0.0F, -4, -8, -4, 4, 0, 4);
         this.U9FEVPR(var1, var22, var10, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -4, 0, -2, 4, 12, 2);
         this.U9FEVPR(var1, var22, var10, -5.0F, 2.0F, 0.0F, -var19, var18, 0.0F, -3, -2, -2, 1, 10, 2);
         this.U9FEVPR(var1, var22, var10, 5.0F, 2.0F, 0.0F, var19, var18, 0.0F, -1, -2, -2, 3, 10, 2);
         this.U9FEVPR(var1, var22, var10, -1.9F, 12.0F, 0.0F, -var21, var20, 0.0F, -2, 0, -2, 2, 12, 2);
         this.U9FEVPR(var1, var22, var10, 1.9F, 12.0F, 0.0F, var21, var20, 0.0F, -2, 0, -2, 2, 12, 2);
         var1.push();
         var1.translate(0.0F, 0.25F, 0.15625F);
         var1.scale(-1.0F, -1.0F, 1.0F);
         var1.scale(var15, var15, var15);
         int var23 = ColorUtil.lerpColor(var11, -1, 0.4F);
         int var24 = ColorUtil.lerpColor(var11, -1, 0.6F);
         this.nWRzxow(var1, var2, -1.0F, var13, var12, var11, var23, var24, var9);
         this.nWRzxow(var1, var2, 1.0F, var13, var12, var11, var23, var24, var9);
         var1.pop();
         var1.pop();
      }
   }

   public double XRk2fi7k2(double var1) {
      double var3 = MathHelper.clamp((float)var1, 0.0F, 1.0F);
      return 1.0 - Math.pow(1.0 - var3, 3.0);
   }

   public void PV7mwpjIWezv(Entry var1, VertexConsumer var2, int var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      this.suhOXkATz(var1, var2, var3, var4, var5, var9, var7, var5, var9, var7, var8, var9, var4, var8, var9);
      this.suhOXkATz(var1, var2, var3, var7, var5, var6, var4, var5, var6, var4, var8, var6, var7, var8, var6);
      this.suhOXkATz(var1, var2, var3, var4, var8, var6, var4, var8, var9, var7, var8, var9, var7, var8, var6);
      this.suhOXkATz(var1, var2, var3, var4, var5, var9, var4, var5, var6, var7, var5, var6, var7, var5, var9);
      this.suhOXkATz(var1, var2, var3, var7, var5, var9, var7, var5, var6, var7, var8, var6, var7, var8, var9);
      this.suhOXkATz(var1, var2, var3, var4, var5, var6, var4, var5, var9, var4, var8, var9, var4, var8, var6);
   }

   public boolean isOn() {
      return this.enabled.getValue();
   }

   public void onWorldRender(eCxp6c9nLhwvCfxAZ var1) {
      if (!this.ghosts.isEmpty() && mc.player != null && mc.world != null) {
         try {
            long var2 = System.currentTimeMillis();
            float var4 = this.lifetime.getFloat() * 1000.0F;
            Iterator var5 = this.ghosts.iterator();

            while (var5.hasNext()) {
               if ((float)(var2 - ((TZrwgKerKaveRzHwQE)var5.next()).startTime) >= var4) {
                  var5.remove();
               }
            }

            if (this.ghosts.isEmpty()) {
               return;
            }

            Vec3d var6 = mc.gameRenderer.getCamera().getCameraPos();
            MatrixStack var7 = var1.getStack();
            Immediate var8 = mc.getBufferBuilders().getEntityVertexConsumers();
            int var9 = this.color.getValue().getRGB();

            for (TZrwgKerKaveRzHwQE var11 : this.ghosts) {
               float var12 = (float)(var2 - var11.startTime) / var4;
               if (!(var12 < 0.0F) && !(var12 >= 1.0F)) {
                  this.ELIRXYLv(var7, var8, var11, var6, var9, var12);
               }
            }

            var8.draw(sSCEwTHGySxCdEGPB.CRYSTAL_GLOW);
            var8.draw(sSCEwTHGySxCdEGPB.CRYSTAL_FILLED);
         } catch (Throwable var13) {
            this.ghosts.clear();
         }
      }
   }

   public void nWRzxow(MatrixStack var1, Immediate var2, float var3, float var4, float var5, int var6, int var7, int var8, float var9) {
      var1.push();
      var1.translate(var3 * 0.07F, 0.0F, 0.04F);
      var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var3 * var4));
      var1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var3 * (-10.0F + var5 * 0.15F)));
      var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-4.0F + var5 * 0.2F * var3));
      VertexConsumer var10 = var2.getBuffer(sSCEwTHGySxCdEGPB.CRYSTAL_GLOW);
      this.eAqHxwZp(var1, var10, var3, 1.26F, ColorUtil.withAlpha(var7, (int)(55.0F * var9)), ColorUtil.withAlpha(var7, 0));
      var10 = var2.getBuffer(sSCEwTHGySxCdEGPB.CRYSTAL_GLOW);
      this.eAqHxwZp(var1, var10, var3, 0.9F, ColorUtil.withAlpha(var8, (int)(65.0F * var9)), ColorUtil.withAlpha(var8, 0));
      VertexConsumer var11 = var2.getBuffer(sSCEwTHGySxCdEGPB.CRYSTAL_FILLED);
      this.eAqHxwZp(var1, var11, var3, 1.0F, ColorUtil.withAlpha(var6, (int)(200.0F * var9)), ColorUtil.withAlpha(var6, (int)(12.0F * var9)));
      var1.pop();
   }
}
