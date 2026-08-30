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
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.gui.ScreenRect;
import org.joml.Matrix3x2f;

@esYAbDw
@VaQXV
public final class Km79vIsTLrJi implements SimpleGuiElementRenderState {
   public final TextureSetup textureSetup;
   public float minX;
   public final Matrix3x2f pose;
   private float[] positions = new float[128];
   public int[] colors;
   public float maxX;
   public float minY;
   public float maxY;
   public final ScreenRect scissorArea;
   public final float distanceRange;
   private float[] uvs = new float[64];
   public int quadCount;

   public Km79vIsTLrJi(Matrix3x2f var1, TextureSetup var2, ScreenRect var3, float var4) {
      this.colors = new int[64];
      this.minX = Float.MAX_VALUE;
      this.minY = Float.MAX_VALUE;
      this.maxX = -Float.MAX_VALUE;
      this.maxY = -Float.MAX_VALUE;
      this.pose = var1;
      this.textureSetup = var2;
      this.scissorArea = var3;
      this.distanceRange = var4;
   }

   public int nFUxkHbYsV(int var1, float var2, boolean var3, boolean var4, float var5, float var6, float var7, float var8, float var9) {
      float var10 = 1.0F;
      if (var3) {
         float var11 = this.Yl8xF7AzJv(this.pjt1sjUN((var2 - var5) / var7, 0.0F, 1.0F));
         var10 = Math.min(var10, 1.0F - this.pjt1sjUN(var8, 0.0F, 1.0F) * (1.0F - var11));
      }

      if (var4) {
         float var12 = this.Yl8xF7AzJv(this.pjt1sjUN((var6 - var2) / var7, 0.0F, 1.0F));
         var10 = Math.min(var10, 1.0F - this.pjt1sjUN(var9, 0.0F, 1.0F) * (1.0F - var12));
      }

      int var13 = var1 >>> 24 & 0xFF;
      return Math.round(var13 * var10) << 24 | var1 & 16777215;
   }

   public float Yl8xF7AzJv(float var1) {
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   public void NaSDHnCL(VertexConsumer var1, float var2, float var3, float var4, float var5, int var6) {
      var1.vertex(this.pose, var2, var3).texture(var4, var5).color(var6).lineWidth(this.distanceRange);
   }

   public TextureSetup textureSetup() {
      return this.textureSetup;
   }

   public void add(float var1, float var2, float var3, float var4, YRrHRkfCwA2iE var5, int var6) {
      this.add(var1, var2, var3, var4, var5, var6, var6, var6, var6, 0.0F, var1, var2, false, false, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   public void sm4Uxttg(float var1, float var2) {
      this.minX = Math.min(this.minX, var1);
      this.minY = Math.min(this.minY, var2);
      this.maxX = Math.max(this.maxX, var1);
      this.maxY = Math.max(this.maxY, var2);
   }

   public void KuYPe9(int var1) {
      int var2 = this.colors.length / 4;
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

   public float CLJGNAuFDe(float var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = var1 - var3;
      float var8 = var2 - var4;
      return var3 + var7 * var6 - var8 * var5;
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
         this.NaSDHnCL(var1, this.positions[var3], this.positions[var3 + 1], var6, var7, this.colors[var5]);
         this.NaSDHnCL(var1, this.positions[var3 + 2], this.positions[var3 + 3], var6, var9, this.colors[var5 + 1]);
         this.NaSDHnCL(var1, this.positions[var3 + 4], this.positions[var3 + 5], var8, var9, this.colors[var5 + 2]);
         this.NaSDHnCL(var1, this.positions[var3 + 6], this.positions[var3 + 7], var8, var7, this.colors[var5 + 3]);
      }
   }

   public ScreenRect scissorArea() {
      return this.scissorArea;
   }

   public void add(
      float var1,
      float var2,
      float var3,
      float var4,
      YRrHRkfCwA2iE var5,
      int var6,
      int var7,
      int var8,
      int var9,
      float var10,
      float var11,
      float var12,
      boolean var13,
      boolean var14,
      float var15,
      float var16,
      float var17,
      float var18,
      float var19
   ) {
      this.KuYPe9(this.quadCount + 1);
      int var20 = this.quadCount * 8;
      int var21 = this.quadCount * 4;
      int var22 = this.quadCount * 4;
      float var23 = var1 + var3;
      float var24 = var2 + var4;
      float var25 = var1;
      float var26 = var2;
      float var27 = var1;
      float var28 = var24;
      float var29 = var23;
      float var30 = var24;
      float var31 = var23;
      float var32 = var2;
      if (Math.abs(var10) > 0.001F) {
         float var33 = (float)Math.toRadians(var10);
         float var34 = (float)Math.sin(var33);
         float var35 = (float)Math.cos(var33);
         var25 = this.CLJGNAuFDe(var1, var2, var11, var12, var34, var35);
         var26 = this.EJNtOuRq(var1, var2, var11, var12, var34, var35);
         var27 = this.CLJGNAuFDe(var1, var24, var11, var12, var34, var35);
         var28 = this.EJNtOuRq(var1, var24, var11, var12, var34, var35);
         var29 = this.CLJGNAuFDe(var23, var24, var11, var12, var34, var35);
         var30 = this.EJNtOuRq(var23, var24, var11, var12, var34, var35);
         var31 = this.CLJGNAuFDe(var23, var2, var11, var12, var34, var35);
         var32 = this.EJNtOuRq(var23, var2, var11, var12, var34, var35);
      }

      boolean var36 = (var13 || var14) && var17 > 0.0F && var16 > var15 && (var18 > 0.001F || var19 > 0.001F);
      this.positions[var20] = var25;
      this.positions[var20 + 1] = var26;
      this.positions[var20 + 2] = var27;
      this.positions[var20 + 3] = var28;
      this.positions[var20 + 4] = var29;
      this.positions[var20 + 5] = var30;
      this.positions[var20 + 6] = var31;
      this.positions[var20 + 7] = var32;
      this.uvs[var21] = var5.u0();
      this.uvs[var21 + 1] = var5.v0();
      this.uvs[var21 + 2] = var5.u1();
      this.uvs[var21 + 3] = var5.v1();
      this.colors[var22] = var36 ? this.nFUxkHbYsV(var6, var25, var13, var14, var15, var16, var17, var18, var19) : var6;
      this.colors[var22 + 1] = var36 ? this.nFUxkHbYsV(var9, var27, var13, var14, var15, var16, var17, var18, var19) : var9;
      this.colors[var22 + 2] = var36 ? this.nFUxkHbYsV(var8, var29, var13, var14, var15, var16, var17, var18, var19) : var8;
      this.colors[var22 + 3] = var36 ? this.nFUxkHbYsV(var7, var31, var13, var14, var15, var16, var17, var18, var19) : var7;
      this.quadCount++;
      this.sm4Uxttg(var25, var26);
      this.sm4Uxttg(var27, var28);
      this.sm4Uxttg(var29, var30);
      this.sm4Uxttg(var31, var32);
   }

   public float pjt1sjUN(float var1, float var2, float var3) {
      return Math.max(var2, Math.min(var3, var1));
   }

   public float EJNtOuRq(float var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = var1 - var3;
      float var8 = var2 - var4;
      return var4 + var7 * var5 + var8 * var6;
   }

   public RenderPipeline pipeline() {
      return UGRxFyFCOMW24x.MSDF_ICON_PIPELINE;
   }
}
