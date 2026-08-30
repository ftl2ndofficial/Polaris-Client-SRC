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

@dtp3NYrM8Z
@VaQXV
@SRt3sbY
@esYAbDw
@nGBvL
public final class Cyi2qfEKNLjxgG implements SimpleGuiElementRenderState {
   public final Matrix3x2f pose;
   public final ScreenRect scissorArea;
   public final E4UobSXBPlTddH ripple;

   public Cyi2qfEKNLjxgG(Matrix3x2f var1, E4UobSXBPlTddH var2, ScreenRect var3) {
      this.pose = var1;
      this.ripple = var2;
      this.scissorArea = var3;
   }

   public ScreenRect bounds() {
      return new ScreenRect(Math.round(this.ripple.x), Math.round(this.ripple.y), Math.round(this.ripple.width()), Math.round(this.ripple.height()))
         .transformEachVertex(this.pose);
   }

   public ScreenRect scissorArea() {
      return this.scissorArea;
   }

   public void setupVertices(VertexConsumer var1) {
      if (zQO6ezf9ggnHiY.getInstance().reserve(this.ripple)) {
         var1.vertex(this.pose, this.ripple.x, this.ripple.y).texture(0.0F, 0.0F);
         var1.vertex(this.pose, this.ripple.x, this.ripple.y + this.ripple.height()).texture(0.0F, 1.0F);
         var1.vertex(this.pose, this.ripple.x + this.ripple.width(), this.ripple.y + this.ripple.height()).texture(1.0F, 1.0F);
         var1.vertex(this.pose, this.ripple.x + this.ripple.width(), this.ripple.y).texture(1.0F, 0.0F);
      }
   }

   public RenderPipeline pipeline() {
      return zQO6ezf9ggnHiY.RIPPLE_PIPELINE;
   }

   public TextureSetup textureSetup() {
      return TextureSetup.empty();
   }
}
