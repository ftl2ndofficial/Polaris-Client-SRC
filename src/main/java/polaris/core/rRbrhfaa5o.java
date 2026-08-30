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

@SRt3sbY
@Ml5nP
@nGBvL
@esYAbDw
public final class rRbrhfaa5o implements SimpleGuiElementRenderState {
   public final ScreenRect bounds;
   public final ScreenRect scissorArea;
   public final AiISD8BPsMaR outline;
   public final Matrix3x2f pose;

   public rRbrhfaa5o(Matrix3x2f var1, AiISD8BPsMaR var2, ScreenRect var3) {
      this.outline = var2;
      this.pose = var1;
      this.scissorArea = var3;
      ScreenRect var4 = new ScreenRect(Math.round(var2.x), Math.round(var2.y), Math.round(var2.width()), Math.round(var2.height())).transformEachVertex(this.pose);
      this.bounds = var3 == null ? var4 : var3.intersection(var4);
   }

   public ScreenRect scissorArea() {
      return this.scissorArea;
   }

   public void setupVertices(VertexConsumer var1) {
      int var2 = RYBxVaWKzq7svcH.getInstance().reserve(this.outline);
      if (var2 >= 0) {
         float var3 = this.outline.x;
         float var4 = this.outline.y;
         float var5 = this.outline.x + this.outline.width();
         float var6 = this.outline.y + this.outline.height();
         this.PV4XZDZl(var1, var3, var4, 0, 0, var2);
         this.PV4XZDZl(var1, var3, var6, 0, 255, var2);
         this.PV4XZDZl(var1, var5, var6, 255, 255, var2);
         this.PV4XZDZl(var1, var5, var4, 255, 0, var2);
      }
   }

   public void PV4XZDZl(VertexConsumer var1, float var2, float var3, int var4, int var5, int var6) {
      var1.vertex(this.pose, var2, var3).color(var4, var5, 255, 255).lineWidth(var6 + 1);
   }

   public TextureSetup textureSetup() {
      return TextureSetup.empty();
   }

   public ScreenRect bounds() {
      return this.bounds;
   }

   public RenderPipeline pipeline() {
      return RYBxVaWKzq7svcH.OUTLINE_360_PIPELINE;
   }
}
