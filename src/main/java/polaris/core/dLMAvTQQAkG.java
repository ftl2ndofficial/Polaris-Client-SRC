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

@VaQXV
@nGBvL
public final class dLMAvTQQAkG implements SimpleGuiElementRenderState {
   public final List<BVpXhoEa8k> icons = new ArrayList<>(16);
   public final Matrix3x2f pose;
   public float maxY;
   public float minY;
   public final ScreenRect scissorArea;
   public final LcXFTm0dhBo1Tj texture;
   public float maxX;
   public float minX = Float.MAX_VALUE;

   public dLMAvTQQAkG(Matrix3x2f var1, LcXFTm0dhBo1Tj var2, ScreenRect var3) {
      this.minY = Float.MAX_VALUE;
      this.maxX = -Float.MAX_VALUE;
      this.maxY = -Float.MAX_VALUE;
      this.pose = var1;
      this.texture = var2;
      this.scissorArea = var3;
   }

   public void add(BVpXhoEa8k var1) {
      this.icons.add(var1);
      this.minX = Math.min(this.minX, var1.x);
      this.minY = Math.min(this.minY, var1.y);
      this.maxX = Math.max(this.maxX, var1.x + var1.size());
      this.maxY = Math.max(this.maxY, var1.y + var1.size());
   }

   public ScreenRect scissorArea() {
      return this.scissorArea;
   }

   public void setupVertices(VertexConsumer var1) {
      for (BVpXhoEa8k var3 : this.icons) {
         float var4 = var3.x;
         float var5 = var3.y;
         float var6 = var3.x + var3.size();
         float var7 = var3.y + var3.size();
         int var8 = var3.color();
         this.BjQkMey8(var1, var4, var5, var3.u0(), var3.v0(), var8);
         this.BjQkMey8(var1, var4, var7, var3.u0(), var3.v1(), var8);
         this.BjQkMey8(var1, var6, var7, var3.u1(), var3.v1(), var8);
         this.BjQkMey8(var1, var6, var5, var3.u1(), var3.v0(), var8);
      }
   }

   public TextureSetup textureSetup() {
      return this.texture.setup();
   }

   public RenderPipeline pipeline() {
      return JxqMiiynCHO.EFFECT_ICON_PIPELINE;
   }

   public void BjQkMey8(VertexConsumer var1, float var2, float var3, float var4, float var5, int var6) {
      var1.vertex(this.pose, var2, var3).texture(var4, var5).color(var6);
   }

   public ScreenRect bounds() {
      if (this.icons.isEmpty()) {
         return new ScreenRect(0, 0, 1, 1);
      }

      int var1 = (int)Math.floor(this.minX);
      int var2 = (int)Math.floor(this.minY);
      int var3 = Math.max(1, (int)Math.ceil(this.maxX - this.minX));
      int var4 = Math.max(1, (int)Math.ceil(this.maxY - this.minY));
      return new ScreenRect(var1, var2, var3, var4).transformEachVertex(this.pose);
   }
}
