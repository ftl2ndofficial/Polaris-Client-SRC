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

@VaQXV
@nGBvL
@Ml5nP
@esYAbDw
@dtp3NYrM8Z
public final class jla5cT5kKz implements SimpleGuiElementRenderState {
   public int quadCount;
   public float minX;
   private float[] quads = new float[256];
   public float maxX;
   public float maxY;
   private int[] colors = new int[16];
   public final xjlvkvxv1s38xjMet texture;
   public final Matrix3x2f pose;
   private float[] glints = new float[16];
   public float minY;
   public static final int FLOATS_PER_QUAD = 16;

   public jla5cT5kKz(Matrix3x2f var1, xjlvkvxv1s38xjMet var2) {
      this.minX = Float.MAX_VALUE;
      this.minY = Float.MAX_VALUE;
      this.maxX = -Float.MAX_VALUE;
      this.maxY = -Float.MAX_VALUE;
      this.pose = new Matrix3x2f(var1);
      this.texture = var2;
   }

   public void mS81GvMIpN(float var1, float var2) {
      this.minX = Math.min(this.minX, var1);
      this.minY = Math.min(this.minY, var2);
      this.maxX = Math.max(this.maxX, var1);
      this.maxY = Math.max(this.maxY, var2);
   }

   public void QSWDBNmeRyxb(int var1) {
      if (var1 > this.colors.length) {
         int var2 = Math.max(var1, this.colors.length * 2);
         float[] var3 = new float[var2 * 16];
         int[] var4 = new int[var2];
         float[] var5 = new float[var2];
         System.arraycopy(this.quads, 0, var3, 0, this.quadCount * 16);
         System.arraycopy(this.colors, 0, var4, 0, this.quadCount);
         System.arraycopy(this.glints, 0, var5, 0, this.quadCount);
         this.quads = var3;
         this.colors = var4;
         this.glints = var5;
      }
   }

   public RenderPipeline pipeline() {
      return FnFGCqqCfUb1j.ITEM_PIPELINE;
   }

   public void setupVertices(VertexConsumer var1) {
      for (int var2 = 0; var2 < this.quadCount; var2++) {
         int var3 = FnFGCqqCfUb1j.getInstance().reserve(this.glints[var2]);
         if (var3 >= 0) {
            int var4 = var2 * 16;
            int var5 = this.colors[var2];
            this.dLcljWZT(var1, this.quads[var4], this.quads[var4 + 1], this.quads[var4 + 2], this.quads[var4 + 3], var5, var3);
            this.dLcljWZT(var1, this.quads[var4 + 4], this.quads[var4 + 5], this.quads[var4 + 6], this.quads[var4 + 7], var5, var3);
            this.dLcljWZT(var1, this.quads[var4 + 8], this.quads[var4 + 9], this.quads[var4 + 10], this.quads[var4 + 11], var5, var3);
            this.dLcljWZT(var1, this.quads[var4 + 12], this.quads[var4 + 13], this.quads[var4 + 14], this.quads[var4 + 15], var5, var3);
         }
      }
   }

   public ScreenRect scissorArea() {
      return null;
   }

   public ScreenRect bounds() {
      if (this.quadCount == 0) {
         return new ScreenRect(0, 0, 1, 1);
      }

      int var1 = (int)Math.floor(this.minX);
      int var2 = (int)Math.floor(this.minY);
      int var3 = Math.max(1, (int)Math.ceil(this.maxX - this.minX));
      int var4 = Math.max(1, (int)Math.ceil(this.maxY - this.minY));
      return new ScreenRect(var1, var2, var3, var4).transformEachVertex(this.pose);
   }

   public void dLcljWZT(VertexConsumer var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      var1.vertex(this.pose, var2, var3).texture(var4, var5).color(var6).lineWidth(var7 + 1);
   }

   public void add(wdvbOZyZuft1fOlxF var1, float var2, float var3, float var4, int var5, float var6) {
      this.QSWDBNmeRyxb(this.quadCount + 1);
      int var7 = this.quadCount * 16;
      float var8 = var2 + var1.x0() * var4;
      float var9 = var3 + var1.y0() * var4;
      float var10 = var2 + var1.x1() * var4;
      float var11 = var3 + var1.y1() * var4;
      float var12 = var2 + var1.x2() * var4;
      float var13 = var3 + var1.y2() * var4;
      float var14 = var2 + var1.x3() * var4;
      float var15 = var3 + var1.y3() * var4;
      this.quads[var7] = var8;
      this.quads[var7 + 1] = var9;
      this.quads[var7 + 2] = var1.u0();
      this.quads[var7 + 3] = var1.v0();
      this.quads[var7 + 4] = var10;
      this.quads[var7 + 5] = var11;
      this.quads[var7 + 6] = var1.u1();
      this.quads[var7 + 7] = var1.v1();
      this.quads[var7 + 8] = var12;
      this.quads[var7 + 9] = var13;
      this.quads[var7 + 10] = var1.u2();
      this.quads[var7 + 11] = var1.v2();
      this.quads[var7 + 12] = var14;
      this.quads[var7 + 13] = var15;
      this.quads[var7 + 14] = var1.u3();
      this.quads[var7 + 15] = var1.v3();
      this.colors[this.quadCount] = var5;
      this.glints[this.quadCount] = var6;
      this.quadCount++;
      this.mS81GvMIpN(var8, var9);
      this.mS81GvMIpN(var10, var11);
      this.mS81GvMIpN(var12, var13);
      this.mS81GvMIpN(var14, var15);
   }

   public TextureSetup textureSetup() {
      return this.texture.setup();
   }
}
