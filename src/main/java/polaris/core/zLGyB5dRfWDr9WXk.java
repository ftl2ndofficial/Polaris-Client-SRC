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


import java.util.function.Supplier;

@SRt3sbY
@VaQXV
@esYAbDw
@Ml5nP
public abstract class zLGyB5dRfWDr9WXk extends r7DHQIEpDxNakpKZ {
   public boolean open;
   public static final int WARNING_ICON_GAP = 5;
   public int valueColor;
   public static final int WARNING_ICON_SIZE = 12;
   public Integer warningColor;
   public float alpha;
   public final Supplier<String> valueSupplier;
   public final HlZ4tQfWYOT valueText;
   public dUjw1zGo8EOQHgTKdg style = dUjw1zGo8EOQHgTKdg.VALUE;

   public zLGyB5dRfWDr9WXk(Supplier<String> var1) {
      this.valueColor = ThemeColors.ICON;
      this.alpha = 1.0F;
      this.valueSupplier = var1;
      this.valueText = new HlZ4tQfWYOT(this::displayValue);
   }

   public zLGyB5dRfWDr9WXk alpha(float var1) {
      this.alpha = var1;
      return this;
   }

   public String displayValue() {
      return this.valueSupplier.get();
   }

   public void render(float var1, float var2) {
      if (this.style == dUjw1zGo8EOQHgTKdg.PILL) {
         this.ZENksX9();
      } else {
         this.p2PEnDPfg7IR(var1, var2);
      }
   }

   public String value() {
      return this.valueSupplier.get();
   }

   public void p2PEnDPfg7IR(float var1, float var2) {
      boolean var3 = this.contains(var1, var2);
      int var4 = var3 ? ThemeColors.SURFACE_HOVER : ThemeColors.BACKGROUND_SURFACE_S;
      int var5 = !var3 && !this.open
         ? ColorUtil.multAlpha(ThemeColors.OUTLINES_SMALL, this.alpha)
         : ColorUtil.multAlpha(AccentManager.getAccent(), this.alpha * 0.6F);
      GuiRenderUtil.rect(this.sx(this.x), this.sy(this.y), this.px(this.width), this.px(this.height), this.px(6.0F), ColorUtil.multAlpha(var4, this.alpha));
      GuiRenderUtil.outline(this.sx(this.x), this.sy(this.y), this.px(this.width), this.px(this.height), this.px(6.0F), Math.max(0.5F, this.px(0.5F)), var5);
      float var6 = 12.0F;
      float var7 = this.x + 8.0F;
      float var8 = this.y + (this.height - var6) / 2.0F;
      String var9 = QJfrKsqUBj.get("icons/menu/new/property.png", this.px(var6), this.px(var6)).toString();
      GuiRenderUtil.image(var9, this.sx(var7), this.sy(var8), this.px(var6), this.px(var6), 0.0F, ColorUtil.multAlpha(ThemeColors.SECONDARY, this.alpha));
      float var10 = 10.0F;
      float var11 = this.x + this.width - 8.0F - var10;
      float var12 = this.y + (this.height - var10) / 2.0F;
      String var13 = QJfrKsqUBj.get("icons/menu/new/fold.png", this.px(var10), this.px(var10)).toString();
      GuiRenderUtil.image(
         var13,
         this.sx(var11),
         this.sy(var12),
         this.px(var10),
         this.px(var10),
         0.0F,
         ColorUtil.multAlpha(!var3 && !this.open ? ThemeColors.SECONDARY : ThemeColors.TEXT_TITLE, this.alpha)
      );
      float var14 = var7 + var6 + 6.0F;
      float var15 = Math.max(1.0F, var11 - var14 - 4.0F);
      int var16 = !var3 && !this.open ? ThemeColors.TEXT_TEXT : ThemeColors.TEXT_TITLE;
      this.valueText
         .place(this, var14, this.y, var15, this.height, var1, var2)
         .style(11.0F, FontFamily.SF_PRO_MEDIUM, var16, this.alpha)
         .align(CZRuTBcxjY0Dfg.LEFT)
         .render(var1, var2);
   }

   public static float pillWidth(r7DHQIEpDxNakpKZ var0, String var1) {
      float var2 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, var1 == null ? "" : var1, var0.px(14.0F));
      return Math.max(48, Math.round(var2) + 44);
   }

   public boolean handleClick(float var1, float var2) {
      return this.contains(var1, var2);
   }

   public zLGyB5dRfWDr9WXk color(int var1) {
      this.valueColor = var1;
      return this;
   }

   public zLGyB5dRfWDr9WXk place(r7DHQIEpDxNakpKZ var1, int var2, int var3, int var4, int var5) {
      this.attach(var1, var2, var3, var4, var5);
      return this;
   }

   public zLGyB5dRfWDr9WXk setOpen(boolean var1) {
      this.open = var1;
      return this;
   }

   public zLGyB5dRfWDr9WXk warning(Integer var1) {
      this.warningColor = var1;
      return this;
   }

   public zLGyB5dRfWDr9WXk style(dUjw1zGo8EOQHgTKdg var1) {
      this.style = var1 == null ? dUjw1zGo8EOQHgTKdg.VALUE : var1;
      return this;
   }

   public void ZENksX9() {
      float var1 = 12.0F;
      float var2 = this.x + this.width() - 8.0F - var1;
      float var3 = this.x + 16.0F;
      float var4 = 14.0F;
      float var5 = this.centeredTextY(this.y + this.height() / 2.0F, var4);
      GuiRenderUtil.rect(
         this.sx(this.x), this.sy(this.y), this.px(this.width), this.px(this.height), this.px(6.0F), ColorUtil.multAlpha(ThemeColors.CARD, this.alpha)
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
      GuiRenderUtil.text(
         FontFamily.SF_PRO_MEDIUM, this.value(), this.sx(var3), this.sy(var5), this.px(var4), ColorUtil.multAlpha(ThemeColors.TEXT_TITLE, this.alpha)
      );
      String var6 = QJfrKsqUBj.get("icons/menu/new/slider.png", this.px(var1), this.px(var1)).toString();
      GuiRenderUtil.image(
         var6,
         this.sx(var2),
         this.sy(this.y + (this.height() - var1) / 2.0F),
         this.px(var1),
         this.px(var1),
         0.0F,
         ColorUtil.multAlpha(ThemeColors.ICON, this.alpha)
      );
   }
}
