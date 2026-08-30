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


@esYAbDw
@VaQXV
@Ml5nP
public final class TJuIn0ghvgpnmemQ extends r7DHQIEpDxNakpKZ {
   public float mouseY;
   public final Runnable action;
   public int hoverBackground;
   public String label;
   public int textColor;
   public float textSize;
   public float radius;
   public boolean enabled;
   public float mouseX;
   public int background = ThemeColors.BACKGROUND_SURFACE_S;
   public float alpha;

   public TJuIn0ghvgpnmemQ(String var1, Runnable var2) {
      this.hoverBackground = ThemeColors.BACKGROUND_SURFACE_M;
      this.textColor = ThemeColors.TEXT_TITLE;
      this.radius = 8.0F;
      this.textSize = 12.0F;
      this.alpha = 1.0F;
      this.enabled = true;
      this.label = var1;
      this.action = var2 == null ? () -> {} : var2;
   }

   public TJuIn0ghvgpnmemQ label(String var1) {
      this.label = var1;
      return this;
   }

   public TJuIn0ghvgpnmemQ place(r7DHQIEpDxNakpKZ var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.attach(var1, var2, var3, var4, var5);
      this.mouseX = var6;
      this.mouseY = var7;
      return this;
   }

   public TJuIn0ghvgpnmemQ alpha(float var1) {
      this.alpha = var1;
      return this;
   }

   public TJuIn0ghvgpnmemQ textColor(int var1) {
      this.textColor = var1;
      return this;
   }

   public TJuIn0ghvgpnmemQ radius(float var1) {
      this.radius = var1;
      return this;
   }

   public TJuIn0ghvgpnmemQ textSize(float var1) {
      this.textSize = var1;
      return this;
   }

   public boolean handleClick(float var1, float var2) {
      if (this.enabled && this.contains(var1, var2)) {
         this.action.run();
         return true;
      } else {
         return false;
      }
   }

   public TJuIn0ghvgpnmemQ background(int var1, int var2) {
      this.background = var1;
      this.hoverBackground = var2;
      return this;
   }

   public void render(float var1, float var2) {
      this.mouseX = var1;
      this.mouseY = var2;
      boolean var3 = this.contains(var1, var2);
      int var4 = var3 ? this.hoverBackground : this.background;
      float var5 = this.alpha * (this.enabled ? 1.0F : 0.42F);
      GuiRenderUtil.rect(this.sx(this.x), this.sy(this.y), this.px(this.width), this.px(this.height), this.px(this.radius), ColorUtil.multAlpha(var4, var5));
      int var6 = var3 && this.enabled
         ? ColorUtil.multAlpha(AccentManager.getAccent(), var5 * 0.5F)
         : ColorUtil.multAlpha(ThemeColors.OUTLINES_SMALL, var5);
      GuiRenderUtil.outline(
         this.sx(this.x), this.sy(this.y), this.px(this.width), this.px(this.height), this.px(this.radius), Math.max(0.5F, this.px(0.5F)), var6
      );
      float var7 = this.centeredTextY(this.y + this.height / 2.0F, this.textSize);
      this.textCentered(this.x + this.width / 2.0F, var7, this.textSize, this.label, ColorUtil.multAlpha(this.textColor, var5), FontFamily.SF_PRO_MEDIUM);
   }

   public TJuIn0ghvgpnmemQ enabled(boolean var1) {
      this.enabled = var1;
      return this;
   }
}
