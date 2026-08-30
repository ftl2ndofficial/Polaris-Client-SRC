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
@dtp3NYrM8Z
public final class npGOcoePGfzdYqu implements SimpleGuiElementRenderState {
   public final Matrix3x2f pose;
   public final ScreenRect scissorArea;
   public final qadKGVELvTAXwy rectangle;
   public final ScreenRect bounds;

   public npGOcoePGfzdYqu(Matrix3x2f var1, qadKGVELvTAXwy var2, ScreenRect var3) {
      this.rectangle = var2;
      this.pose = var1;
      this.scissorArea = var3;
      ScreenRect var4 = new ScreenRect(Math.round(var2.x), Math.round(var2.y), Math.round(var2.width()), Math.round(var2.height())).transformEachVertex(this.pose);
      this.bounds = var3 == null ? var4 : var3.intersection(var4);
   }

   public TextureSetup textureSetup() {
      return TextureSetup.empty();
   }

   public ScreenRect bounds() {
      return this.bounds;
   }

   public void OWlHEIh7(VertexConsumer var1, float var2, float var3, int var4, int var5, int var6) {
      var1.vertex(this.pose, var2, var3).color(var4, var5, 255, 255).lineWidth(var6 + 1);
   }

   public RenderPipeline pipeline() {
      return pwMSPGBvHbvpu.HALFTONE_RECTANGLE_PIPELINE;
   }

   public ScreenRect scissorArea() {
      return this.scissorArea;
   }

   public void setupVertices(VertexConsumer var1) {
      int var2 = pwMSPGBvHbvpu.getInstance().reserve(this.rectangle);
      if (var2 >= 0) {
         float var3 = this.rectangle.x;
         float var4 = this.rectangle.y;
         float var5 = this.rectangle.x + this.rectangle.width();
         float var6 = this.rectangle.y + this.rectangle.height();
         this.OWlHEIh7(var1, var3, var4, 0, 0, var2);
         this.OWlHEIh7(var1, var3, var6, 0, 255, var2);
         this.OWlHEIh7(var1, var5, var6, 255, 255, var2);
         this.OWlHEIh7(var1, var5, var4, 255, 0, var2);
      }
   }
}
