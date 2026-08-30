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
@dtp3NYrM8Z
public final class NkyFApPjvcHf1eYG implements SimpleGuiElementRenderState {
   public final GKtZViVewNPta6 blur;
   public final Matrix3x2f pose;
   public final ScreenRect bounds;
   public final ScreenRect scissorArea;

   public NkyFApPjvcHf1eYG(Matrix3x2f var1, GKtZViVewNPta6 var2, ScreenRect var3) {
      this.blur = var2;
      this.pose = var1;
      this.scissorArea = var3;
      ScreenRect var4 = new ScreenRect(Math.round(var2.x), Math.round(var2.y), Math.round(var2.width()), Math.round(var2.height())).transformEachVertex(this.pose);
      this.bounds = var3 == null ? var4 : var3.intersection(var4);
   }

   public TextureSetup textureSetup() {
      return hWZ4KGkjnAsD.getInstance().textureSetup();
   }

   public RenderPipeline pipeline() {
      return hWZ4KGkjnAsD.BATCHED_BLUR_PIPELINE;
   }

   public void mAtTdjLmFp(VertexConsumer var1, float var2, float var3, int var4, int var5) {
      var1.vertex(this.pose, var2, var3).color(var4).lineWidth(var5 + 1);
   }

   public ScreenRect scissorArea() {
      return this.scissorArea;
   }

   public ScreenRect bounds() {
      return this.bounds;
   }

   public void setupVertices(VertexConsumer var1) {
      int var2 = hWZ4KGkjnAsD.getInstance().reserve(this.blur);
      if (var2 >= 0) {
         float var3 = this.blur.x;
         float var4 = this.blur.y;
         float var5 = this.blur.x + this.blur.width();
         float var6 = this.blur.y + this.blur.height();
         this.mAtTdjLmFp(var1, var3, var4, this.blur.colorTopLeft(), var2);
         this.mAtTdjLmFp(var1, var3, var6, this.blur.colorBottomLeft(), var2);
         this.mAtTdjLmFp(var1, var5, var6, this.blur.colorBottomRight(), var2);
         this.mAtTdjLmFp(var1, var5, var4, this.blur.colorTopRight(), var2);
      }
   }
}
