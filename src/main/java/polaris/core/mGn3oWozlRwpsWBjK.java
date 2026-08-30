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


import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;

@SRt3sbY
@VaQXV
@esYAbDw
public final class mGn3oWozlRwpsWBjK {
   public static final Identifier CHAIN_TEXTURE = Identifier.of("cataclysm", "textures/features/targetesp/chain.png");

   public mGn3oWozlRwpsWBjK() {
   }

   public static void aKxykDT1(
      MatrixStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, float var10, float var11
   ) {
      var0.push();
      var0.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var4));
      var0.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var5));
      Entry var12 = var0.peek();
      float var13 = -var3 * 0.5F;
      float var14 = var3 * 0.5F;
      byte var15 = 64;
      float var16 = 4.0F;

      for (int var17 = 0; var17 < var15; var17++) {
         float var18 = (float)var17 / var15;
         float var19 = (float)(var17 + 1) / var15;
         float var20 = var18 * 360.0F + var6;
         float var21 = var19 * 360.0F + var6;
         float var22 = var20 * (float) (Math.PI / 180.0);
         float var23 = var21 * (float) (Math.PI / 180.0);
         float var24 = MathHelper.sin(var22) * var2;
         float var25 = MathHelper.cos(var22) * var2;
         float var26 = MathHelper.sin(var23) * var2;
         float var27 = MathHelper.cos(var23) * var2;
         float var28 = MathHelper.sin(var18 * (float) (Math.PI * 2) + var6 * 0.05F) * (0.06F * var11);
         float var29 = MathHelper.sin(var19 * (float) (Math.PI * 2) + var6 * 0.05F) * (0.06F * var11);
         int var30 = ColorUtil.scaleAlpha(ColorUtil.lerpColor(var8, var9, var18), var7);
         int var31 = ColorUtil.scaleAlpha(ColorUtil.lerpColor(var8, var9, var19), var7);
         float var32 = var18 * var16 + var10;
         float var33 = var19 * var16 + var10;
         var1.vertex(var12, var24, var13 + var28, var25).texture(var32, 0.0F).color(var30);
         var1.vertex(var12, var26, var13 + var29, var27).texture(var33, 0.0F).color(var31);
         var1.vertex(var12, var26, var14 + var29, var27).texture(var33, 1.0F).color(var31);
         var1.vertex(var12, var24, var14 + var28, var25).texture(var32, 1.0F).color(var30);
      }

      var0.pop();
   }

   public static void endBatch(Immediate var0) {
      var0.draw(sSCEwTHGySxCdEGPB.CHAIN_ESP.apply(CHAIN_TEXTURE));
   }

   public static void render(MatrixStack var0, Immediate var1, RHIT19a1xBYS var2) {
      VertexConsumer var3 = var1.getBuffer(sSCEwTHGySxCdEGPB.CHAIN_ESP.apply(CHAIN_TEXTURE));
      float var4 = 1.0F;
      float var5 = 1.0F;
      float var6 = (var2.target().age + var2.partialTicks()) * var5;
      float var7 = wyIFiDuO4oree.easeOutCubic(var2.chainImpactProgress());
      float var8 = var2.target().getWidth() * 1.35F * var4;
      float var9 = Math.max(0.9F, var2.target().getHeight() * 0.54F * var4);
      float var10 = var8 * (1.0F - var7 * 0.18F);
      float var11 = var9 * (1.0F - var7 * 0.08F);
      float var12 = var9 * 0.8F * (1.0F - var7 * 0.12F);
      float var13 = MathHelper.sin(var6 * 0.22F) * 18.0F;
      float var14 = MathHelper.cos(var6 * 0.18F) * 18.0F;
      float var15 = var6 * 5.0F;
      int var16 = ColorUtil.tintForDamage(var2.primaryColor(), var2.hurtProgress());
      int var17 = ColorUtil.tintForDamage(var2.secondaryColor(), var2.hurtProgress());
      var0.push();
      var0.translate(0.0F, var2.target().getHeight() * 0.52F, 0.0F);
      aKxykDT1(var0, var3, var10 * 0.9F, var11, var13, var14, var15, var2.alpha(), var16, var17, 0.0F, var5);
      aKxykDT1(var0, var3, var10 * 0.98F, var12, -var13, -var14, -var15 * 0.92F, var2.alpha() * 0.92F, var17, var16, 0.38F, var5);
      var0.pop();
   }
}
