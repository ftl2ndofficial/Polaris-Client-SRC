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
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.gui.ScreenRect;
import org.joml.Matrix3x2f;

@nGBvL
@Ml5nP
@esYAbDw
public final class rJjHFvabrgDEasSkqC implements SimpleGuiElementRenderState {
   public float maxX;
   public final Matrix3x2f pose;
   public final ScreenRect scissorArea;
   public float minY;
   public final List<lnvMizHDMnPD2k> images = new ArrayList<>(16);
   public float maxY;
   public final vD3LvPFHHSq2 texture;
   public float minX = Float.MAX_VALUE;

   public rJjHFvabrgDEasSkqC(Matrix3x2f var1, vD3LvPFHHSq2 var2, ScreenRect var3) {
      this.minY = Float.MAX_VALUE;
      this.maxX = -Float.MAX_VALUE;
      this.maxY = -Float.MAX_VALUE;
      this.pose = var1;
      this.texture = var2;
      this.scissorArea = var3;
   }

   public ScreenRect scissorArea() {
      return this.scissorArea;
   }

   public void ODvPJKz(lnvMizHDMnPD2k var1, float var2, float var3) {
      float var4 = REtONzMk4b(var1, var2, var3);
      float var5 = mhWB4J1(var1, var2, var3);
      this.minX = Math.min(this.minX, var4);
      this.minY = Math.min(this.minY, var5);
      this.maxX = Math.max(this.maxX, var4);
      this.maxY = Math.max(this.maxY, var5);
   }

   public TextureSetup textureSetup() {
      return this.texture.setup();
   }

   public RenderPipeline pipeline() {
      return HYuWxb1Quo.IMAGE_PIPELINE;
   }

   public static float REtONzMk4b(lnvMizHDMnPD2k var0, float var1, float var2) {
      float var3 = var0.rotationDegrees();
      if (var3 == 0.0F) {
         return var1;
      }

      float var4 = var1 - var0.rotationOriginX();
      float var5 = var2 - var0.rotationOriginY();
      return var0.rotationOriginX() + var4 * var0.rotationCos() - var5 * var0.rotationSin();
   }

   public ScreenRect bounds() {
      if (this.images.isEmpty()) {
         return new ScreenRect(0, 0, 1, 1);
      }

      int var1 = (int)Math.floor(this.minX);
      int var2 = (int)Math.floor(this.minY);
      int var3 = Math.max(1, (int)Math.ceil(this.maxX - this.minX));
      int var4 = Math.max(1, (int)Math.ceil(this.maxY - this.minY));
      ScreenRect var5 = new ScreenRect(var1, var2, var3, var4).transformEachVertex(this.pose);
      return this.scissorArea == null ? var5 : this.scissorArea.intersection(var5);
   }

   public void P44zBnR4iJM(VertexConsumer var1, lnvMizHDMnPD2k var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      var1.vertex(this.pose, REtONzMk4b(var2, var3, var4), mhWB4J1(var2, var3, var4)).texture(var5, var6).color(var7).lineWidth(var8 + 1);
   }

   public void add(lnvMizHDMnPD2k var1) {
      this.images.add(var1);
      this.ODvPJKz(var1, var1.x, var1.y);
      this.ODvPJKz(var1, var1.x, var1.y + var1.height());
      this.ODvPJKz(var1, var1.x + var1.width(), var1.y + var1.height());
      this.ODvPJKz(var1, var1.x + var1.width(), var1.y);
   }

   public static float mhWB4J1(lnvMizHDMnPD2k var0, float var1, float var2) {
      float var3 = var0.rotationDegrees();
      if (var3 == 0.0F) {
         return var2;
      }

      float var4 = var1 - var0.rotationOriginX();
      float var5 = var2 - var0.rotationOriginY();
      return var0.rotationOriginY() + var4 * var0.rotationSin() + var5 * var0.rotationCos();
   }

   public void setupVertices(VertexConsumer var1) {
      for (lnvMizHDMnPD2k var3 : this.images) {
         int var4 = HYuWxb1Quo.getInstance().reserve(var3);
         if (var4 >= 0) {
            float var5 = var3.x;
            float var6 = var3.y;
            float var7 = var3.x + var3.width();
            float var8 = var3.y + var3.height();
            this.P44zBnR4iJM(var1, var3, var5, var6, 0.0F, 0.0F, var3.colorTopLeft(), var4);
            this.P44zBnR4iJM(var1, var3, var5, var8, 0.0F, 1.0F, var3.colorBottomLeft(), var4);
            this.P44zBnR4iJM(var1, var3, var7, var8, 1.0F, 1.0F, var3.colorBottomRight(), var4);
            this.P44zBnR4iJM(var1, var3, var7, var6, 1.0F, 0.0F, var3.colorTopRight(), var4);
         }
      }
   }
}
