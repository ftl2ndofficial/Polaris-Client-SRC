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

@nGBvL
@Ml5nP
public final class LXMPnJjbJZ8p84lqJ implements SimpleGuiElementRenderState {
   public final ScreenRect scissorArea;
   public final Matrix3x2f pose;
   public final bMRVQiGTxQKF12o shine;

   public LXMPnJjbJZ8p84lqJ(Matrix3x2f var1, bMRVQiGTxQKF12o var2, ScreenRect var3) {
      this.pose = var1;
      this.shine = var2;
      this.scissorArea = var3;
   }

   public ScreenRect scissorArea() {
      return this.scissorArea;
   }

   public RenderPipeline pipeline() {
      return ZFGJlKWoCkHWfYKiZF.SHINE_PIPELINE;
   }

   public TextureSetup textureSetup() {
      return TextureSetup.empty();
   }

   public ScreenRect bounds() {
      return new ScreenRect(Math.round(this.shine.x), Math.round(this.shine.y), Math.round(this.shine.width()), Math.round(this.shine.height()))
         .transformEachVertex(this.pose);
   }

   public void setupVertices(VertexConsumer var1) {
      if (ZFGJlKWoCkHWfYKiZF.getInstance().reserve(this.shine)) {
         var1.vertex(this.pose, this.shine.x, this.shine.y).texture(0.0F, 0.0F);
         var1.vertex(this.pose, this.shine.x, this.shine.y + this.shine.height()).texture(0.0F, 1.0F);
         var1.vertex(this.pose, this.shine.x + this.shine.width(), this.shine.y + this.shine.height()).texture(1.0F, 1.0F);
         var1.vertex(this.pose, this.shine.x + this.shine.width(), this.shine.y).texture(1.0F, 0.0F);
      }
   }
}
