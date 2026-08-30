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


import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import org.joml.Quaternionf;

@esYAbDw
@SRt3sbY
@VaQXV
public final class UCTs1ZDrLcLW1a {
   public static final int ANGLE_STEP = 2;
   public static final Identifier GLOW_TEXTURE = Identifier.of("cataclysm", "textures/particles/glow.png");
   public static final int LAYERS = 15;
   public static final float SPRITE_SIZE = 0.2F;
   public static float jelloMoving;

   public UCTs1ZDrLcLW1a() {
   }

   public static void endBatch(Immediate var0) {
      var0.draw(sSCEwTHGySxCdEGPB.WORLD_PARTICLES_GLOW.apply(GLOW_TEXTURE));
   }

   public static void reset() {
      jelloMoving = 0.0F;
   }

   public static int DsFtfN(RHIT19a1xBYS var0) {
      int var1 = var0.primaryColor() | 0xFF000000;
      float var2 = var0.hurtProgress();
      if (var2 > 0.0F) {
         float var3 = wyIFiDuO4oree.easeOutCubic(MathHelper.clamp(var2, 0.0F, 1.0F));
         int var4 = ColorUtil.rgba(255, 50, 50, 255);
         var1 = ColorUtil.lerpColor(var1, var4, var3);
      }

      return var1;
   }

   public static void render(MatrixStack var0, Immediate var1, RHIT19a1xBYS var2) {
      jelloMoving += 4.0F;
      float var3 = var2.alpha();
      if (!(var3 <= 0.0F)) {
         LivingEntity var4 = var2.target();
         float var5 = var4.getWidth() * 1.65F;
         float var6 = var4.getHeight() - 0.15F;
         float var7 = wyIFiDuO4oree.easeOutCubic(var3);
         float var8 = Math.max(0.5F, 0.7F - 0.2F * var7);
         int var9 = DsFtfN(var2);
         int var10 = var9 >> 16 & 0xFF;
         int var11 = var9 >> 8 & 0xFF;
         int var12 = var9 & 0xFF;
         Quaternionf var13 = MinecraftClient.getInstance().gameRenderer.getCamera().getRotation();
         VertexConsumer var14 = var1.getBuffer(sSCEwTHGySxCdEGPB.WORLD_PARTICLES_GLOW.apply(GLOW_TEXTURE));

         for (byte var15 = 0; var15 < 360; var15 += 2) {
            double var16 = Math.toRadians(var15 + jelloMoving);
            float var18 = (float)(Math.cos(var16) * var5 * var8);
            float var19 = (float)(Math.sin(var16) * var5 * var8);

            for (int var20 = 0; var20 < 15; var20++) {
               float var21 = var6 / 1.7F + var6 / 2.0F * (float)Math.cos(Math.toRadians(jelloMoving / 1.5F + var20 * 2.0F));
               int var22 = (int)(255.0F * var7 * (var20 / 15.0F) * 0.05F);
               mwls3nIVE2Z(var0, var14, var13, var18, var21, var19, 0.2F, var10, var11, var12, var22);
            }
         }

         for (byte var23 = 0; var23 < 360; var23 += 2) {
            double var24 = Math.toRadians(var23 + jelloMoving);
            float var25 = (float)(Math.cos(var24) * var5 * var8);
            float var26 = (float)(Math.sin(var24) * var5 * var8);
            float var27 = var6 / 1.75F + var6 / 2.0F * (float)Math.cos(Math.toRadians(jelloMoving / 1.5F + 30.0F));
            int var28 = (int)(255.0F * var7 * 0.2F);
            mwls3nIVE2Z(var0, var14, var13, var25, var27, var26, 0.2F, var10, var11, var12, var28);
         }
      }
   }

   public static void mwls3nIVE2Z(
      MatrixStack var0, VertexConsumer var1, Quaternionf var2, float var3, float var4, float var5, float var6, int var7, int var8, int var9, int var10
   ) {
      if (var10 > 0) {
         int var11 = ColorUtil.rgba(var7, var8, var9, MathHelper.clamp(var10, 0, 255));
         var0.push();
         var0.translate(var3, var4, var5);
         var0.multiply(var2);
         Entry var12 = var0.peek();
         float var13 = var6 / 2.0F;
         BatchRenderUtil.textured(var1, var12, -var13, -var13, 0.0F, 0.0F, 0.0F, var11);
         BatchRenderUtil.textured(var1, var12, var13, -var13, 0.0F, 1.0F, 0.0F, var11);
         BatchRenderUtil.textured(var1, var12, var13, var13, 0.0F, 1.0F, 1.0F, var11);
         BatchRenderUtil.textured(var1, var12, -var13, var13, 0.0F, 0.0F, 1.0F, var11);
         var0.pop();
      }
   }
}
