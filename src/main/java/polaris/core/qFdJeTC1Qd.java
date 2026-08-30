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


import java.util.Random;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;

@nGBvL
@dtp3NYrM8Z
public final class qFdJeTC1Qd {
   private static final float[] pitchPhase = new float[3];
   public static boolean redOnHit = true;
   public static final Random RANDOM = new Random();
   public static final int LAYERS = 3;
   public static LivingEntity seededFor;
   public static final Identifier TEXTURE_VORTEX = Identifier.of("cataclysm", "textures/features/targetesp/vortex.png");
   public static float sizeMul = 1.2F;
   public static float speedMul = 1.0F;
   public static final long MODULE_START_MS = System.currentTimeMillis();
   public static final Identifier TEXTURE_BRACKETS = Identifier.of("cataclysm", "textures/features/targetesp/brackets.png");
   private static final float[] yawBase = new float[3];
   private static final float[] rotSpeed = new float[3];
   private static final float[] pitchSpeed = new float[3];
   public static Identifier activeTexture = TEXTURE_VORTEX;

   public qFdJeTC1Qd() {
   }

   public static void configure(float var0, float var1, boolean var2, Identifier var3) {
      sizeMul = MathHelper.clamp(var0, 0.3F, 3.0F);
      speedMul = MathHelper.clamp(var1, 0.0F, 4.0F);
      redOnHit = var2;
      activeTexture = var3 != null ? var3 : TEXTURE_VORTEX;
   }

   public static void reset() {
      seededFor = null;
   }

   public static void configure(float var0, float var1, boolean var2) {
      configure(var0, var1, var2, TEXTURE_VORTEX);
   }

   public static void pxecoBiKJ(LivingEntity var0) {
      seededFor = var0;

      for (int var1 = 0; var1 < 3; var1++) {
         rotSpeed[var1] = 0.75F + RANDOM.nextFloat() * 0.5F;
         pitchSpeed[var1] = 0.8F + RANDOM.nextFloat() * 0.8F;
         pitchPhase[var1] = RANDOM.nextFloat() * (float) (Math.PI * 2);
      }

      for (int var5 = 0; var5 < 64; var5++) {
         for (int var2 = 0; var2 < 3; var2++) {
            yawBase[var2] = -30.0F + RANDOM.nextFloat() * 60.0F;
         }

         boolean var6 = true;

         for (int var3 = 0; var3 < 3 && var6; var3++) {
            for (int var4 = var3 + 1; var4 < 3; var4++) {
               if (Math.abs(yawBase[var3] - yawBase[var4]) < 22.0F) {
                  var6 = false;
                  break;
               }
            }
         }

         if (var6) {
            return;
         }
      }

      yawBase[0] = -30.0F + RANDOM.nextFloat() * 4.0F;
      yawBase[1] = -2.0F + RANDOM.nextFloat() * 4.0F;
      yawBase[2] = 30.0F - RANDOM.nextFloat() * 4.0F;
   }

   public static void render(MatrixStack var0, Immediate var1, RHIT19a1xBYS var2) {
      LivingEntity var3 = var2.target();
      if (var3 != null) {
         if (seededFor != var3) {
            pxecoBiKJ(var3);
         }

         float var4 = (float)(System.currentTimeMillis() - MODULE_START_MS) / 1000.0F;
         float var5 = speedMul;
         float var6 = var3.getHeight();
         float var7 = Math.max(var3.getWidth(), var3.getWidth()) * 2.5F * sizeMul;
         float var8 = var6 * 0.62F - 0.006F;
         float var9 = redOnHit ? MathHelper.clamp(var2.hurtProgress(), 0.0F, 1.0F) : 0.0F;
         int var10 = ColorUtil.lerpColor(var2.primaryColor(), -50630, var9);
         float[] var11 = new float[3];
         float[] var12 = new float[3];
         float[] var13 = new float[3];

         for (int var14 = 0; var14 < 3; var14++) {
            float var15 = (MathHelper.sin(var4 * var5 * 3.4F + var14 * (float) (Math.PI * 2.0 / 3.0)) + 1.0F) * 0.5F;
            var11[var14] = MathHelper.lerp(var15, 0.35F, 1.0F);
            var12[var14] = -var4 * 140.0F * var5 * rotSpeed[var14] + yawBase[var14];
            var13[var14] = MathHelper.sin(var4 * pitchSpeed[var14] + pitchPhase[var14]) * 30.0F;
         }

         Identifier var18 = activeTexture;
         VertexConsumer var19 = var1.getBuffer(sSCEwTHGySxCdEGPB.ROMB_ESP.apply(var18));

         for (int var16 = 0; var16 < 3; var16++) {
            int var17 = ColorUtil.withAlpha(var10, (int)(255.0F * var2.alpha() * var11[var16]));
            rlMwDU3o6e(var0, var19, var7, var8 + 0.006F * var16, var12[var16], var13[var16], var17);
         }

         for (int var20 = 0; var20 < 3; var20++) {
            int var21 = ColorUtil.withAlpha(var10, (int)(255.0F * var2.alpha() * var11[var20] * 0.85F));
            rlMwDU3o6e(var0, var19, var7, var8 + 0.006F * var20, var12[var20], var13[var20], var21);
         }
      }
   }

   public static void endBatch(Immediate var0) {
      var0.draw(sSCEwTHGySxCdEGPB.ROMB_ESP.apply(activeTexture));
   }

   public static void rlMwDU3o6e(MatrixStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, int var6) {
      var0.push();
      var0.translate(0.0F, var3, 0.0F);
      var0.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(90.0F + var4));
      var0.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var5));
      Entry var7 = var0.peek();
      var1.vertex(var7, -var2, 0.0F, -var2).texture(0.0F, 0.0F).color(var6);
      var1.vertex(var7, -var2, 0.0F, var2).texture(0.0F, 1.0F).color(var6);
      var1.vertex(var7, var2, 0.0F, var2).texture(1.0F, 1.0F).color(var6);
      var1.vertex(var7, var2, 0.0F, -var2).texture(1.0F, 0.0F).color(var6);
      var0.pop();
   }
}
