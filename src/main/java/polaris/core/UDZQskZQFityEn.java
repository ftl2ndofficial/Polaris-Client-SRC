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


import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.List;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.gui.ScreenRect;
import org.joml.Matrix3x2f;

@Ml5nP
@esYAbDw
@dtp3NYrM8Z
public final class UDZQskZQFityEn implements SimpleGuiElementRenderState {
   public final rv7aPxym0rygnGWTwz page;
   public float[] uvs;
   private float[] positions = new float[1024];
   public float maxY;
   public final ScreenRect scissorArea;
   public float minX;
   public float minY;
   public int quadCount;
   public final Matrix3x2f pose;
   public final RenderPipeline pipeline;
   public int[] colors;
   public float maxX;

   public UDZQskZQFityEn(Matrix3x2f var1, rv7aPxym0rygnGWTwz var2, ScreenRect var3, RenderPipeline var4) {
      this.uvs = new float[512];
      this.colors = new int[512];
      this.minX = Float.MAX_VALUE;
      this.minY = Float.MAX_VALUE;
      this.maxX = -Float.MAX_VALUE;
      this.maxY = -Float.MAX_VALUE;
      this.pose = var1;
      this.page = var2;
      this.scissorArea = var3;
      this.pipeline = var4;
   }

   public void KGpUap(VertexConsumer var1, float var2, float var3, float var4, float var5, int var6) {
      var1.vertex(this.pose, var2, var3).texture(var4, var5).color(var6);
   }

   public float bHU50LC(float var1, float var2, float var3) {
      return Math.max(var2, Math.min(var3, var1));
   }

   public int k9EP0k54(int var1, float var2, boolean var3, boolean var4, float var5, float var6, float var7, float var8, float var9) {
      if ((var3 || var4) && !(var7 <= 0.0F) && !(var6 <= var5) && (!(var8 <= 0.001F) || !(var9 <= 0.001F))) {
         float var10 = 1.0F;
         if (var3) {
            float var11 = this.kgfOTeMugKyh(this.bHU50LC((var2 - var5) / var7, 0.0F, 1.0F));
            var10 = Math.min(var10, 1.0F - this.bHU50LC(var8, 0.0F, 1.0F) * (1.0F - var11));
         }

         if (var4) {
            float var12 = this.kgfOTeMugKyh(this.bHU50LC((var6 - var2) / var7, 0.0F, 1.0F));
            var10 = Math.min(var10, 1.0F - this.bHU50LC(var9, 0.0F, 1.0F) * (1.0F - var12));
         }

         int var13 = var1 >>> 24 & 0xFF;
         return Math.round(var13 * var10) << 24 | var1 & 16777215;
      } else {
         return var1;
      }
   }

   public float neU1N2CgYhC(float var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = var1 - var3;
      float var8 = var2 - var4;
      return var4 + var7 * var5 + var8 * var6;
   }

   public void setupVertices(VertexConsumer var1) {
      for (int var2 = 0; var2 < this.quadCount; var2++) {
         int var3 = var2 * 8;
         int var4 = var2 * 4;
         int var5 = var2 * 4;
         float var6 = this.uvs[var4];
         float var7 = this.uvs[var4 + 1];
         float var8 = this.uvs[var4 + 2];
         float var9 = this.uvs[var4 + 3];
         this.KGpUap(var1, this.positions[var3], this.positions[var3 + 1], var6, var7, this.colors[var5]);
         this.KGpUap(var1, this.positions[var3 + 2], this.positions[var3 + 3], var6, var9, this.colors[var5 + 1]);
         this.KGpUap(var1, this.positions[var3 + 4], this.positions[var3 + 5], var8, var9, this.colors[var5 + 2]);
         this.KGpUap(var1, this.positions[var3 + 6], this.positions[var3 + 7], var8, var7, this.colors[var5 + 3]);
      }
   }

   public float kgfOTeMugKyh(float var1) {
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   public ScreenRect scissorArea() {
      return this.scissorArea;
   }

   public float daGVXtiPenJ(float var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = var1 - var3;
      float var8 = var2 - var4;
      return var3 + var7 * var6 - var8 * var5;
   }

   public void MRHMuwZBwI(int var1) {
      int var2 = this.positions.length / 8;
      if (var1 > var2) {
         int var3 = var2;

         while (var3 < var1) {
            var3 *= 2;
         }

         float[] var4 = new float[var3 * 8];
         float[] var5 = new float[var3 * 4];
         int[] var6 = new int[var3 * 4];
         System.arraycopy(this.positions, 0, var4, 0, this.quadCount * 8);
         System.arraycopy(this.uvs, 0, var5, 0, this.quadCount * 4);
         System.arraycopy(this.colors, 0, var6, 0, this.quadCount * 4);
         this.positions = var4;
         this.uvs = var5;
         this.colors = var6;
      }
   }

   public void ZgaHVX(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      int var13,
      int var14,
      int var15,
      int var16
   ) {
      this.MRHMuwZBwI(this.quadCount + 1);
      int var17 = this.quadCount * 8;
      int var18 = this.quadCount * 4;
      int var19 = this.quadCount * 4;
      this.positions[var17] = var1;
      this.positions[var17 + 1] = var2;
      this.positions[var17 + 2] = var3;
      this.positions[var17 + 3] = var4;
      this.positions[var17 + 4] = var5;
      this.positions[var17 + 5] = var6;
      this.positions[var17 + 6] = var7;
      this.positions[var17 + 7] = var8;
      this.uvs[var18] = var9;
      this.uvs[var18 + 1] = var10;
      this.uvs[var18 + 2] = var11;
      this.uvs[var18 + 3] = var12;
      this.colors[var19] = var13;
      this.colors[var19 + 1] = var16;
      this.colors[var19 + 2] = var15;
      this.colors[var19 + 3] = var14;
      this.fdgNfDIv(var1, var2);
      this.fdgNfDIv(var3, var4);
      this.fdgNfDIv(var5, var6);
      this.fdgNfDIv(var7, var8);
      this.quadCount++;
   }

   public RenderPipeline pipeline() {
      return this.pipeline;
   }

   public ScreenRect bounds() {
      if (this.quadCount == 0) {
         return new ScreenRect(0, 0, 1, 1);
      }

      int var1 = (int)Math.floor(this.minX);
      int var2 = (int)Math.floor(this.minY);
      int var3 = Math.max(1, (int)Math.ceil(this.maxX - this.minX));
      int var4 = Math.max(1, (int)Math.ceil(this.maxY - this.minY));
      ScreenRect var5 = new ScreenRect(var1, var2, var3, var4).transformEachVertex(this.pose);
      return this.scissorArea == null ? var5 : this.scissorArea.intersection(var5);
   }

   public TextureSetup textureSetup() {
      return this.page.textureSetup();
   }

   public void fdgNfDIv(float var1, float var2) {
      this.minX = Math.min(this.minX, var1);
      this.minY = Math.min(this.minY, var2);
      this.maxX = Math.max(this.maxX, var1);
      this.maxY = Math.max(this.maxY, var2);
   }

   public void add(
      List<LntBFtxDDkr38Q> var1,
      float var2,
      float var3,
      int var4,
      int var5,
      int var6,
      int var7,
      float var8,
      float var9,
      float var10,
      boolean var11,
      boolean var12,
      float var13,
      float var14,
      float var15,
      float var16,
      float var17
   ) {
      boolean var18 = Math.abs(var8) > 0.001F;
      boolean var19 = (var11 || var12) && var15 > 0.0F && var14 > var13 && (var16 > 0.001F || var17 > 0.001F);
      float var20 = 0.0F;
      float var21 = 1.0F;
      if (var18) {
         float var22 = (float)Math.toRadians(var8);
         var20 = (float)Math.sin(var22);
         var21 = (float)Math.cos(var22);
      }

      for (LntBFtxDDkr38Q var23 : var1) {
         float var24 = var23.x0() + var2;
         float var25 = var23.y0() + var3;
         float var26 = var23.x1() + var2;
         float var27 = var23.y1() + var3;
         float var28 = var24;
         float var29 = var25;
         float var30 = var24;
         float var31 = var27;
         float var32 = var26;
         float var33 = var27;
         float var34 = var26;
         float var35 = var25;
         if (var18) {
            var28 = this.daGVXtiPenJ(var24, var25, var9, var10, var20, var21);
            var29 = this.neU1N2CgYhC(var24, var25, var9, var10, var20, var21);
            var30 = this.daGVXtiPenJ(var24, var27, var9, var10, var20, var21);
            var31 = this.neU1N2CgYhC(var24, var27, var9, var10, var20, var21);
            var32 = this.daGVXtiPenJ(var26, var27, var9, var10, var20, var21);
            var33 = this.neU1N2CgYhC(var26, var27, var9, var10, var20, var21);
            var34 = this.daGVXtiPenJ(var26, var25, var9, var10, var20, var21);
            var35 = this.neU1N2CgYhC(var26, var25, var9, var10, var20, var21);
         }

         this.ZgaHVX(
            var28,
            var29,
            var30,
            var31,
            var32,
            var33,
            var34,
            var35,
            var23.u0(),
            var23.v0(),
            var23.u1(),
            var23.v1(),
            var19 ? this.k9EP0k54(var4, var28, var11, var12, var13, var14, var15, var16, var17) : var4,
            var19 ? this.k9EP0k54(var5, var34, var11, var12, var13, var14, var15, var16, var17) : var5,
            var19 ? this.k9EP0k54(var6, var32, var11, var12, var13, var14, var15, var16, var17) : var6,
            var19 ? this.k9EP0k54(var7, var30, var11, var12, var13, var14, var15, var16, var17) : var7
         );
      }
   }
}
