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


import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;

@dtp3NYrM8Z
@nGBvL
public final class fY4yFOYLGph2XjCE6M extends RangeSetting<ColorSetting> {
   public fY4yFOYLGph2XjCE6M(ColorSetting var1) {
      super(var1);
   }

   @Override
   public int order() {
      return 7;
   }

   @Override
   public void render(DrawContext var1, XUkVOzMB6JtuxT7pO5 var2, float var3, float var4, int var5, int var6) {
      this.markRow(var3, var4, this.height(var2));
      float var7 = var3 + 141.0F;
      float var8 = var4 - 2.5F;
      float var9 = 28.5F;
      float var10 = 12.5F;
      this.state.box(var7, var8, var9, var10);
      this.renderNameAndDescription(var1, var2, var3 + 10.0F, var4, 126.0F, 126.0F);
      GuiRenderUtil.rect(
         var7,
         var8,
         var9,
         var10,
         2.0F,
         var2.color(185, 185, 185, 50),
         var2.color(185, 185, 185, 50),
         var2.color(185, 185, 185, 50),
         var2.color(185, 185, 185, 50)
      );
      float var11 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, "Click", 6.0F);
      GuiRenderUtil.text(
         FontFamily.SEMIBOLD, "Click", var7 + (var9 - var11) * 0.5F, var4 + 2.5F, 6.0F, var2.color(225, 225, 225, 255)
      );
   }

   @Override
   public float height(XUkVOzMB6JtuxT7pO5 var1) {
      return 15.5F + this.descriptionOffset(var1, 126.0F);
   }

   @Override
   public boolean mouseClicked(Click var1, boolean var2, XUkVOzMB6JtuxT7pO5 var3) {
      if (var1.button() == 0
         && var3.inside(var1.x(), var1.y(), this.state.boxX, this.state.boxY, this.state.boxWidth, this.state.boxHeight)) {
         this.setting.press();
         var3.activeColor = null;
         return true;
      } else {
         return false;
      }
   }
}
