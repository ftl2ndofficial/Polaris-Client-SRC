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
@nGBvL
public final class NOJt02lvxCC6 implements SimpleGuiElementRenderState {
   public final ScreenRect scissorArea;
   public final rRSjBaW9jH3s rectangle;
   public final Matrix3x2f pose;
   public final ScreenRect bounds;

   public NOJt02lvxCC6(Matrix3x2f var1, rRSjBaW9jH3s var2, ScreenRect var3) {
      this.rectangle = var2;
      this.pose = var1;
      this.scissorArea = var3;
      ScreenRect var4 = new ScreenRect(Math.round(var2.x), Math.round(var2.y), Math.round(var2.width()), Math.round(var2.height())).transformEachVertex(this.pose);
      this.bounds = var3 == null ? var4 : var3.intersection(var4);
   }

   public ScreenRect bounds() {
      return this.bounds;
   }

   public RenderPipeline pipeline() {
      return EnCaYyUvCCYwiK.RECTANGLE_PIPELINE;
   }

   public ScreenRect scissorArea() {
      return this.scissorArea;
   }

   public void setupVertices(VertexConsumer var1) {
      if (EnCaYyUvCCYwiK.getInstance().reserve(this.rectangle)) {
         float var2 = this.rectangle.x;
         float var3 = this.rectangle.y;
         float var4 = this.rectangle.x + this.rectangle.width();
         float var5 = this.rectangle.y + this.rectangle.height();
         this.pUHoJEc(var1, var2, var3);
         this.pUHoJEc(var1, var2, var5);
         this.pUHoJEc(var1, var4, var5);
         this.pUHoJEc(var1, var4, var3);
      }
   }

   public void pUHoJEc(VertexConsumer var1, float var2, float var3) {
      var1.vertex(this.pose, var2, var3);
   }

   public TextureSetup textureSetup() {
      return TextureSetup.empty();
   }
}
