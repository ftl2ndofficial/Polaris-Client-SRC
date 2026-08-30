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


@VaQXV
@dtp3NYrM8Z
public final class BP2gxPFFhOxVq extends r7DHQIEpDxNakpKZ {
   public float mouseY;
   public String label;
   public float mouseX;
   public float textSize = 11.0F;
   public int textColor;
   public int hoverBackground;
   public float alpha;
   public final Runnable action;
   public int idleBackground = ThemeColors.CONTROL;

   public BP2gxPFFhOxVq(String var1, Runnable var2) {
      this.hoverBackground = ThemeColors.SURFACE_HOVER;
      this.textColor = ThemeColors.SECONDARY;
      this.alpha = 1.0F;
      this.label = var1;
      this.action = var2 == null ? () -> {} : var2;
   }

   public BP2gxPFFhOxVq label(String var1) {
      this.label = var1;
      return this;
   }

   public boolean handleClick(float var1, float var2) {
      if (!this.contains(var1, var2)) {
         return false;
      }

      this.action.run();
      return true;
   }

   public BP2gxPFFhOxVq place(r7DHQIEpDxNakpKZ var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.attach(var1, var2, var3, var4, var5);
      this.mouseX = var6;
      this.mouseY = var7;
      return this;
   }

   public void render(float var1, float var2) {
      this.mouseX = var1;
      this.mouseY = var2;
      boolean var3 = this.contains(var1, var2);
      GuiRenderUtil.rect(
         this.sx(this.x),
         this.sy(this.y),
         this.px(this.width),
         this.px(this.height),
         this.px(6.0F),
         ColorUtil.multAlpha(var3 ? this.hoverBackground : this.idleBackground, this.alpha)
      );
      GuiRenderUtil.outline(
         this.sx(this.x),
         this.sy(this.y),
         this.px(this.width),
         this.px(this.height),
         this.px(6.0F),
         0.5F,
         ColorUtil.multAlpha(ThemeColors.OUTLINES_MEDIUM, this.alpha)
      );
      float var4 = this.centeredTextY(this.y + this.height / 2.0F, this.textSize);
      this.textCentered(
         this.x + this.width / 2.0F, var4, this.textSize, this.label, ColorUtil.multAlpha(this.textColor, this.alpha), FontFamily.SF_PRO_MEDIUM
      );
   }

   public BP2gxPFFhOxVq colors(int var1, int var2, int var3) {
      this.idleBackground = var1;
      this.hoverBackground = var2;
      this.textColor = var3;
      return this;
   }

   public BP2gxPFFhOxVq alpha(float var1) {
      this.alpha = var1;
      return this;
   }

   public BP2gxPFFhOxVq textSize(float var1) {
      this.textSize = var1;
      return this;
   }
}
