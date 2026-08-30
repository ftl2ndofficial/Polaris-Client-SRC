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


import java.awt.Color;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;

@Ml5nP
public final class EbNlkQHfM1ksoS extends RangeSetting<ModeSetting> {
   public EbNlkQHfM1ksoS(ModeSetting var1) {
      super(var1);
   }

   @Override
   public float height(XUkVOzMB6JtuxT7pO5 var1) {
      return 14.0F + this.descriptionOffset(var1, 132.0F);
   }

   @Override
   public int order() {
      return 3;
   }

   @Override
   public boolean mouseClicked(Click var1, boolean var2, XUkVOzMB6JtuxT7pO5 var3) {
      if (var1.button() == 0
         && var3.inside(var1.x(), var1.y(), this.state.rowX, this.state.rowY - 4.0F, this.state.rowWidth, this.state.rowHeight + 4.0F)) {
         this.setting.setValue(!this.setting.getValue());
         var3.activeColor = null;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void render(DrawContext var1, XUkVOzMB6JtuxT7pO5 var2, float var3, float var4, int var5, int var6) {
      this.markRow(var3, var4, this.height(var2));
      this.state.booleanAnimation.setDirection(this.setting.getValue() ? lRPvEPWyeCfKmH.FORWARDS : lRPvEPWyeCfKmH.BACKWARDS);
      float var7 = var2.clamp(this.state.booleanAnimation.getOutput().floatValue(), 0.0F, 1.0F);
      float var8 = var3 + 157.0F;
      float var9 = var4 + 1.0F;
      this.state.box(var8, var9, 12.5F, 12.5F);
      this.renderNameAndDescription(var1, var2, var3 + 10.0F, var4, 132.0F, 132.0F);
      GuiRenderUtil.rect(
         var8,
         var9,
         12.5F,
         12.5F,
         2.0F,
         var2.color(185, 185, 185, 50),
         var2.color(185, 185, 185, 50),
         var2.color(185, 185, 185, 50),
         var2.color(185, 185, 185, 50)
      );
      if (var7 > 0.01F) {
         GuiRenderUtil.rect(
            var8,
            var9,
            12.5F,
            12.5F,
            2.0F,
            var2.withAlpha(new Color(145, 115, 185, 250), var7),
            var2.withAlpha(new Color(195, 135, 195, 250), var7),
            var2.withAlpha(new Color(145, 115, 185, 250), var7),
            var2.withAlpha(new Color(125, 105, 145, 250), var7)
         );
      }

      int var10 = Math.round(128.0F + 127.0F * var7);
      GuiRenderUtil.text(FontFamily.MAINMENUSCREEN, "Z", var8 - 10.0F, var9 + 3.0F, 8.0F, var2.color(128, 128, 128, 255));
      GuiRenderUtil.text(FontFamily.MAINMENUSCREEN, "F", var8 + 2.5F, var9 + 3.0F, 8.0F, var2.color(var10, var10, var10, 255));
   }
}
