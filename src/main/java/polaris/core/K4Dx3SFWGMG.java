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

@nGBvL
public final class K4Dx3SFWGMG extends RangeSetting<BindSetting> {
   public K4Dx3SFWGMG(BindSetting var1) {
      super(var1);
   }

   @Override
   public void render(DrawContext var1, XUkVOzMB6JtuxT7pO5 var2, float var3, float var4, int var5, int var6) {
      this.markRow(var3, var4, this.height(var2));
      float var7 = var3 + 147.0F;
      float var8 = var4 + 1.5F;
      float var9 = 22.5F;
      float var10 = 12.5F;
      this.state.box(var7, var8, var9, var10);
      this.renderNameAndDescription(var1, var2, var3 + 10.0F, var4, 122.0F, 122.0F);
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
      GuiRenderUtil.outline(
         var7,
         var8,
         var9,
         var10,
         2.0F,
         0.15F,
         var2.color(255, 255, 255, 255),
         var2.color(255, 255, 255, 50),
         var2.color(255, 255, 255, 255),
         var2.color(255, 255, 255, 50)
      );
      boolean var11 = this.setting.getValue() != null && this.setting.getValue().isBound();
      String var12 = var2.listeningBind == this.setting
         ? "..."
         : (var11 ? lg2iJxzWMkOQ8.shortBind(this.setting.getValue()) : "n/a");
      int var13 = !var11 && var2.listeningBind != this.setting ? var2.color(128, 128, 128, 255) : var2.color(225, 225, 225, 255);
      float var14 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var12, 6.0F);
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var12, var7 + (var9 - var14) * 0.5F, var4 + 4.5F, 6.0F, var13);
      GuiRenderUtil.text(FontFamily.GUI_ICONS, "L", var7 - 10.0F, var4 + 4.0F, 9.0F, var2.color(128, 128, 128, 255));
   }

   @Override
   public int order() {
      return 5;
   }

   @Override
   public float height(XUkVOzMB6JtuxT7pO5 var1) {
      return 15.5F + this.descriptionOffset(var1, 122.0F);
   }

   @Override
   public boolean mouseClicked(Click var1, boolean var2, XUkVOzMB6JtuxT7pO5 var3) {
      if (!var3.inside(var1.x(), var1.y(), this.state.boxX, this.state.boxY, this.state.boxWidth, this.state.boxHeight)) {
         return false;
      }

      if (var1.button() == 1) {
         this.setting.setValue(BGQxgKlDWAZ9mTia.NONE);
      } else {
         var3.listeningBind = this.setting;
      }

      var3.activeColor = null;
      return true;
   }
}
