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

@dtp3NYrM8Z
@nGBvL
@VaQXV
public final class JwXPmHedV7L22OkB implements SimpleGuiElementRenderState {
   public final ScreenRect scissorArea;
   public float minY;
   public final Matrix3x2f pose;
   public float maxX;
   public float maxY;
   public float minX;
   public final List<IGEyHpsw1gJmtLE> batches = new ArrayList<>(8);
   public final TextureSetup textureSetup;

   public JwXPmHedV7L22OkB(Matrix3x2f var1, TextureSetup var2, ScreenRect var3) {
      this.minX = Float.MAX_VALUE;
      this.minY = Float.MAX_VALUE;
      this.maxX = -Float.MAX_VALUE;
      this.maxY = -Float.MAX_VALUE;
      this.pose = var1;
      this.textureSetup = var2;
      this.scissorArea = var3;
   }

   public TextureSetup textureSetup() {
      return this.textureSetup;
   }

   public void hvYYN4(VertexConsumer var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      var1.vertex(this.pose, var2, var3).texture(var4, var5).color(var6).lineWidth(var7 + 1);
   }

   public boolean empty() {
      return this.batches.isEmpty();
   }

   public RenderPipeline pipeline() {
      return TGwnYjIqMBiVHgY.HALF_ICON_RECTANGLE_PIPELINE;
   }

   public ScreenRect scissorArea() {
      return this.scissorArea;
   }

   public void add(qCHsAQoEVFvsL3deKc var1, List<yHbNojJ46UMsCSLJ> var2) {
      if (!var2.isEmpty()) {
         this.batches.add(new IGEyHpsw1gJmtLE(var1, var2));
         this.minX = Math.min(this.minX, var1.x);
         this.minY = Math.min(this.minY, var1.y);
         this.maxX = Math.max(this.maxX, var1.x + var1.width());
         this.maxY = Math.max(this.maxY, var1.y + var1.height());
      }
   }

   public ScreenRect bounds() {
      return this.batches.isEmpty()
         ? new ScreenRect(0, 0, 1, 1)
         : new ScreenRect(
               (int)Math.floor(this.minX),
               (int)Math.floor(this.minY),
               Math.max(1, (int)Math.ceil(this.maxX - this.minX)),
               Math.max(1, (int)Math.ceil(this.maxY - this.minY))
            )
            .transformEachVertex(this.pose);
   }

   public void setupVertices(VertexConsumer var1) {
      for (IGEyHpsw1gJmtLE var3 : this.batches) {
         int var4 = TGwnYjIqMBiVHgY.getInstance().reserve(var3.rectangle());
         if (var4 >= 0) {
            for (yHbNojJ46UMsCSLJ var6 : var3.quads()) {
               this.hvYYN4(var1, var6.x0(), var6.y0(), var6.u0(), var6.v0(), var6.color(), var4);
               this.hvYYN4(var1, var6.x1(), var6.y1(), var6.u1(), var6.v1(), var6.color(), var4);
               this.hvYYN4(var1, var6.x2(), var6.y2(), var6.u2(), var6.v2(), var6.color(), var4);
               this.hvYYN4(var1, var6.x3(), var6.y3(), var6.u3(), var6.v3(), var6.color(), var4);
            }
         }
      }
   }
}
