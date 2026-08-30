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
import org.joml.Vector3f;

@VaQXV
@dtp3NYrM8Z
public final class mzvp3YNrvFowvc7XY {
   public static final float CRYSTAL_SIZE = 0.1F;
   private static final int[][] FACES = new int[][]{{0, 2, 4}, {0, 4, 3}, {0, 3, 5}, {0, 5, 2}, {1, 4, 2}, {1, 3, 4}, {1, 5, 3}, {1, 2, 5}};
   private static final float[] FACE_BRIGHTNESS = new float[]{1.0F, 0.8F, 0.6F, 0.9F, 0.7F, 0.5F, 0.4F, 0.6F};
   public static final float BLOOM_SIZE = 1.0F;
   private static final Vector3f[] VERTICES = new Vector3f[]{
      new Vector3f(0.0F, 1.5F, 0.0F),
      new Vector3f(0.0F, -1.5F, 0.0F),
      new Vector3f(1.0F, 0.0F, 0.0F),
      new Vector3f(-1.0F, 0.0F, 0.0F),
      new Vector3f(0.0F, 0.0F, 1.0F),
      new Vector3f(0.0F, 0.0F, -1.0F)
   };
   public static final Identifier BLOOM = Identifier.of("cataclysm", "textures/bloom.png");

   public mzvp3YNrvFowvc7XY() {
   }

   public static void ExaODW03rRYc(MatrixStack var0, VertexConsumer var1, float var2, int var3) {
      var0.push();
      var0.scale(var2, var2, var2);
      Entry var4 = var0.peek();

      for (int var5 = 0; var5 < FACES.length; var5++) {
         int[] var6 = FACES[var5];
         int var7 = sb5RW8(var3, FACE_BRIGHTNESS[var5]);
         Vector3f var8 = VERTICES[var6[0]];
         Vector3f var9 = VERTICES[var6[1]];
         Vector3f var10 = VERTICES[var6[2]];
         var1.vertex(var4, var8.x, var8.y, var8.z).color(var7);
         var1.vertex(var4, var9.x, var9.y, var9.z).color(var7);
         var1.vertex(var4, var10.x, var10.y, var10.z).color(var7);
      }

      var0.pop();
   }

   public static int sb5RW8(int var0, float var1) {
      int var2 = var0 >> 24 & 0xFF;
      int var3 = Math.min(255, Math.max(0, (int)((var0 >> 16 & 0xFF) * var1)));
      int var4 = Math.min(255, Math.max(0, (int)((var0 >> 8 & 0xFF) * var1)));
      int var5 = Math.min(255, Math.max(0, (int)((var0 & 0xFF) * var1)));
      return var2 << 24 | var3 << 16 | var4 << 8 | var5;
   }

   public static void endBatch(Immediate var0) {
   }

   public static void render(MatrixStack var0, Immediate var1, RHIT19a1xBYS var2) {
      LivingEntity var3 = var2.target();
      float var4 = MathHelper.clamp(var2.alpha(), 0.0F, 1.0F);
      if (!(var4 <= 0.01F) && var3 != null) {
         float var5 = (float)(var2.frameTimeMs() % 100000L) * 0.2F;
         float var6 = var3.getWidth() * 1.5F;
         float var7 = var3.getHeight();
         int var8 = var2.primaryColor() | 0xFF000000;
         int var9 = ColorUtil.withAlpha(var8, Math.round(255.0F * var4));
         int var10 = ColorUtil.withAlpha(var8, Math.round(255.0F * var4 * 0.2F));
         VertexConsumer var11 = var1.getBuffer(sSCEwTHGySxCdEGPB.CRYSTAL_FILLED_TRIANGLES);

         for (byte var12 = 0; var12 < 360; var12 += 20) {
            float var13 = 1.2F - 0.5F * var4;
            float var14 = (float)Math.toRadians(var12 + var5 * 0.3F);
            float var15 = (float)(Math.sin(var14) * var6 * var13);
            float var16 = (float)(Math.cos(var14) * var6 * var13);
            float var17 = 0.1F + var7 * Math.abs((float)Math.sin(var12));
            var0.push();
            var0.translate(var15, var17, var16);
            Vector3f var18 = new Vector3f(-var15, var7 * 0.5F - 1.0F, -var16);
            if (var18.lengthSquared() < 1.0E-8F) {
               var18.set(0.0F, 1.0F, 0.0F);
            } else {
               var18.normalize();
            }

            var0.multiply(new Quaternionf().rotationTo(new Vector3f(0.0F, 1.0F, 0.0F), var18));
            ExaODW03rRYc(var0, var11, 0.1F, var9);
            var0.pop();
         }

         var1.draw(sSCEwTHGySxCdEGPB.CRYSTAL_FILLED_TRIANGLES);
         VertexConsumer var22 = var1.getBuffer(sSCEwTHGySxCdEGPB.BLOOM_ESP.apply(BLOOM));
         Quaternionf var23 = MinecraftClient.getInstance().gameRenderer.getCamera().getRotation();
         float var24 = 0.5F;

         for (byte var25 = 0; var25 < 360; var25 += 20) {
            float var26 = 1.2F - 0.5F * var4;
            float var27 = (float)Math.toRadians(var25 + var5 * 0.3F);
            float var28 = (float)(Math.sin(var27) * var6 * var26);
            float var19 = (float)(Math.cos(var27) * var6 * var26);
            float var20 = 0.1F + var7 * Math.abs((float)Math.sin(var25));
            var0.push();
            var0.translate(var28, var20, var19);
            var0.multiply(var23);
            Entry var21 = var0.peek();
            BatchRenderUtil.textured(var22, var21, -var24, -var24, 0.0F, 0.0F, 0.0F, var10);
            BatchRenderUtil.textured(var22, var21, var24, -var24, 0.0F, 1.0F, 0.0F, var10);
            BatchRenderUtil.textured(var22, var21, var24, var24, 0.0F, 1.0F, 1.0F, var10);
            BatchRenderUtil.textured(var22, var21, -var24, var24, 0.0F, 0.0F, 1.0F, var10);
            var0.pop();
         }

         var1.draw(sSCEwTHGySxCdEGPB.BLOOM_ESP.apply(BLOOM));
      }
   }
}
