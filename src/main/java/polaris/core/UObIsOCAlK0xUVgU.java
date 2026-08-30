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


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;

@SRt3sbY
@esYAbDw
@Ml5nP
@dtp3NYrM8Z
public final class UObIsOCAlK0xUVgU {
   public static final float HALF = 0.46F;
   public static final UObIsOCAlK0xUVgU INSTANCE = new UObIsOCAlK0xUVgU();

   public UObIsOCAlK0xUVgU() {
   }

   @F2Bz9ynN4nZas
   public void AidiHX(eCxp6c9nLhwvCfxAZ var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var2.world != null && var2.player != null) {
         HashMap var3 = new HashMap();

         for (TxymchKsJp1UvFe var5 : (java.util.Collection<TxymchKsJp1UvFe>)(java.util.Collection<?>)soinFbHLQvKvW.stamps()) {
            if (soinFbHLQvKvW.matchesDimension(var5, var2.world) && !var2.world.getBlockState(var5.pos()).isAir()) {
               Identifier var6 = zWpzjkb6W1vIMhg.texture(var5.graffitiId());
               if (var6 != null) {
                  ((java.util.List<TxymchKsJp1UvFe>)var3.computeIfAbsent(var6, var0 -> new ArrayList<>())).add(var5);
               }
            }
         }

         TxymchKsJp1UvFe var15 = soinFbHLQvKvW.preview();
         Identifier var16 = var15 != null && soinFbHLQvKvW.matchesDimension(var15, var2.world) ? zWpzjkb6W1vIMhg.texture(var15.graffitiId()) : null;
         Vec3d var17 = var2.gameRenderer.getCamera().getCameraPos();
         MatrixStack var7 = var1.getStack();
         Immediate var8 = var2.getBufferBuilders().getEntityVertexConsumers();

         for (java.util.Map.Entry var10 : ((java.util.Map<?,?>)var3).entrySet()) {
            Identifier var11 = (Identifier)var10.getKey();
            VertexConsumer var12 = var8.getBuffer(sSCEwTHGySxCdEGPB.GRAFFITI_DECAL.apply(var11));

            for (TxymchKsJp1UvFe var14 : (java.util.Collection<TxymchKsJp1UvFe>)(java.util.Collection<?>)(List)var10.getValue()) {
               ktzqxNQVLcge(var7, var12, var17, var14, ColorUtil.WHITE);
            }

            var8.draw(sSCEwTHGySxCdEGPB.GRAFFITI_DECAL.apply(var11));
         }

         if (var15 != null && var16 != null) {
            VertexConsumer var18 = var8.getBuffer(sSCEwTHGySxCdEGPB.GRAFFITI_DECAL.apply(var16));
            ktzqxNQVLcge(var7, var18, var17, var15, ColorUtil.rgba(255, 255, 255, 140));
            var8.draw(sSCEwTHGySxCdEGPB.GRAFFITI_DECAL.apply(var16));
         }
      }
   }

   public static void ktzqxNQVLcge(MatrixStack var0, VertexConsumer var1, Vec3d var2, TxymchKsJp1UvFe var3, int var4) {
      BlockPos var5 = var3.pos();
      Direction var6 = var3.face();
      float var7 = var5.getX() + 0.5F;
      float var8 = var5.getY() + 0.5F;
      float var9 = var5.getZ() + 0.5F;
      float var10 = 0.012F;
      var0.push();
      var0.translate(var7 - var2.x, var8 - var2.y, var9 - var2.z);
      float[][] var11 = UpWWX9tPw(var6, var3.rotation(), var10);
      MatrixStack.Entry var12 = var0.peek();
      MwxFgTo1L(var1, var12, var11, var4, false);
      MwxFgTo1L(var1, var12, var11, var4, true);
      var0.pop();
   }

   private static float[][] UpWWX9tPw(Direction var0, int var1, float var2) {
      float var3 = 0.46F;

      return switch (var0) {
         case NORTH -> new float[][]{
            {-var3, var3, -0.5F - var2, 0.0F, 0.0F},
            {var3, var3, -0.5F - var2, 1.0F, 0.0F},
            {var3, -var3, -0.5F - var2, 1.0F, 1.0F},
            {-var3, -var3, -0.5F - var2, 0.0F, 1.0F}
         };
         case SOUTH -> new float[][]{
            {var3, var3, 0.5F + var2, 0.0F, 0.0F},
            {-var3, var3, 0.5F + var2, 1.0F, 0.0F},
            {-var3, -var3, 0.5F + var2, 1.0F, 1.0F},
            {var3, -var3, 0.5F + var2, 0.0F, 1.0F}
         };
         case WEST -> new float[][]{
            {-0.5F - var2, var3, var3, 0.0F, 0.0F},
            {-0.5F - var2, var3, -var3, 1.0F, 0.0F},
            {-0.5F - var2, -var3, -var3, 1.0F, 1.0F},
            {-0.5F - var2, -var3, var3, 0.0F, 1.0F}
         };
         case EAST -> new float[][]{
            {0.5F + var2, var3, -var3, 0.0F, 0.0F},
            {0.5F + var2, var3, var3, 1.0F, 0.0F},
            {0.5F + var2, -var3, var3, 1.0F, 1.0F},
            {0.5F + var2, -var3, -var3, 0.0F, 1.0F}
         };
         case UP -> E3KftM(
            new float[][]{
               {-var3, 0.5F + var2, -var3, 0.0F, 0.0F},
               {var3, 0.5F + var2, -var3, 1.0F, 0.0F},
               {var3, 0.5F + var2, var3, 1.0F, 1.0F},
               {-var3, 0.5F + var2, var3, 0.0F, 1.0F}
            },
            var1
         );
         case DOWN -> E3KftM(
            new float[][]{
               {-var3, -0.5F - var2, var3, 0.0F, 0.0F},
               {var3, -0.5F - var2, var3, 1.0F, 0.0F},
               {var3, -0.5F - var2, -var3, 1.0F, 1.0F},
               {-var3, -0.5F - var2, -var3, 0.0F, 1.0F}
            },
            var1
         );
         default -> throw new MatchException(null, null);
      };
   }

   public static void mAxyaXZ(VertexConsumer var0, MatrixStack.Entry var1, float[] var2, int var3) {
      var0.vertex(var1, var2[0], var2[1], var2[2]).texture(var2[3], var2[4]).color(var3);
   }

   public static void MwxFgTo1L(VertexConsumer var0, MatrixStack.Entry var1, float[][] var2, int var3, boolean var4) {
      if (var4) {
         mAxyaXZ(var0, var1, var2[0], var3);
         mAxyaXZ(var0, var1, var2[3], var3);
         mAxyaXZ(var0, var1, var2[2], var3);
         mAxyaXZ(var0, var1, var2[1], var3);
      } else {
         mAxyaXZ(var0, var1, var2[0], var3);
         mAxyaXZ(var0, var1, var2[1], var3);
         mAxyaXZ(var0, var1, var2[2], var3);
         mAxyaXZ(var0, var1, var2[3], var3);
      }
   }

   public static UObIsOCAlK0xUVgU getInstance() {
      return INSTANCE;
   }

   private static float[][] E3KftM(float[][] var0, int var1) {
      int var2 = var1 & 3;
      if (var2 == 0) {
         return var0;
      }

      float[][] var3 = new float[4][5];

      for (int var4 = 0; var4 < 4; var4++) {
         float var5 = var0[var4][0];
         float var6 = var0[var4][1];
         float var7 = var0[var4][2];

         for (int var8 = 0; var8 < var2; var8++) {
            float var9 = -var7;
            float var10 = var5;
            var5 = var9;
            var7 = var10;
         }

         var3[var4][0] = var5;
         var3[var4][1] = var6;
         var3[var4][2] = var7;
         var3[var4][3] = var0[var4][3];
         var3[var4][4] = var0[var4][4];
      }

      return var3;
   }
}
