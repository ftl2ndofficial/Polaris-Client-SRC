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

@nGBvL
@Ml5nP
@SRt3sbY
@dtp3NYrM8Z
@VaQXV
public final class naHzQcngHZu extends r7DHQIEpDxNakpKZ {
   public static final int ICON_SIZE = 16;
   public boolean focused;
   public boolean selected;
   public final Supplier<String> suggestionSupplier;
   public static final int TEXT_SIZE = 12;
   public static final int GAP = 10;
   public static final int PADDING_X = 16;
   public float mouseY;
   public static final String PLACEHOLDER = "Start typing to search...";
   public float alpha = 1.0F;
   public float mouseX;
   public final Supplier<String> querySupplier;

   public naHzQcngHZu(Supplier<String> var1, Supplier<String> var2) {
      this.querySupplier = var1;
      this.suggestionSupplier = var2;
   }

   public naHzQcngHZu selected(boolean var1) {
      this.selected = var1;
      return this;
   }

   public naHzQcngHZu focused(boolean var1) {
      this.focused = var1;
      return this;
   }

   public naHzQcngHZu place(r7DHQIEpDxNakpKZ var1, int var2, int var3, int var4, int var5, float var6, float var7) {
      this.attach(var1, var2, var3, var4, var5);
      this.mouseX = var6;
      this.mouseY = var7;
      return this;
   }

   public void render(float var1, float var2) {
      this.mouseX = var1;
      this.mouseY = var2;
      String var3 = this.querySupplier.get();
      if (var3 == null) {
         var3 = "";
      }

      String var4 = this.suggestionSupplier.get();
      if (var4 == null || var3.isEmpty()) {
         var4 = "";
      }

      boolean var5 = !var3.isEmpty();
      boolean var6 = this.focused || !var5 && this.contains(var1, var2);
      int var7 = var6 ? ThemeColors.OUTLINES_LARGE : ThemeColors.OUTLINES_MEDIUM;
      int var8 = var6 ? ThemeColors.OUTLINES_LARGE : ThemeColors.OUTLINES_SMALL;
      FontFamily var9 = var5 ? FontFamily.SF_PRO_MEDIUM : FontFamily.SF_PRO_REGULAR;
      String var10 = var5 ? var3 : (this.focused ? "" : "Start typing to search...");
      float var11 = this.px(12.0F);
      float var12 = this.x + 16.0F + 16.0F + 10.0F;
      float var13 = Math.max(1.0F, this.width - 58.0F);
      float var14 = GuiRenderUtil.textWidth(var9, var10, var11);
      float var15 = var4.isEmpty() ? 0.0F : GuiRenderUtil.textWidth(var9, var4, var11);
      float var16 = var5 && !var4.isEmpty() ? var11 * 0.02F : 0.0F;
      float var17 = var14 + var16 + var15;
      float var18 = var17 > this.px(var13) ? var12 - (var17 - this.px(var13)) / this.scale : var12;
      float var19 = this.y + (this.height - 16.0F) / 2.0F;
      float var20 = this.centeredTextY(this.y + this.height / 2.0F, 12.0F);
      GuiRenderUtil.rect(
         this.sx(this.x),
         this.sy(this.y),
         this.px(this.width),
         this.px(this.height),
         this.px(Math.max(1.0F, this.height / 2.0F)),
         ColorUtil.multAlpha(var7, this.alpha)
      );
      GuiRenderUtil.outline(
         this.sx(this.x),
         this.sy(this.y),
         this.px(this.width),
         this.px(this.height),
         this.px(Math.max(1.0F, this.height / 2.0F)),
         Math.max(0.5F, this.px(0.5F)),
         ColorUtil.multAlpha(var8, this.alpha)
      );
      String var21 = QJfrKsqUBj.get("icons/menu/new/search.png", this.px(16.0F), this.px(16.0F)).toString();
      GuiRenderUtil.image(
         var21, this.sx(this.x + 16.0F), this.sy(var19), this.px(16.0F), this.px(16.0F), 0.0F, ColorUtil.multAlpha(ThemeColors.ICON, this.alpha)
      );
      GuiRenderUtil.pushScissor(null, this.sx(var12), this.sy(this.y + 8.0F), this.px(var13), this.px(Math.max(1.0F, this.height - 16.0F)));
      if (this.focused && this.selected && var5) {
         GuiRenderUtil.rect(
            this.sx(var18),
            this.sy(this.y + 10.0F),
            var14,
            this.px(Math.max(1.0F, this.height - 20.0F)),
            this.px(2.0F),
            ColorUtil.multAlpha(AccentManager.getAccent(), this.alpha * 0.55F)
         );
      }

      GuiRenderUtil.text(
         var9, var10, this.sx(var18), this.sy(var20), var11, ColorUtil.multAlpha(var5 ? ThemeColors.TEXT_TITLE : ThemeColors.ICON, this.alpha)
      );
      if (!var4.isEmpty()) {
         GuiRenderUtil.text(var9, var4, this.sx(var18) + var14 + var16, this.sy(var20), var11, ColorUtil.multAlpha(ThemeColors.ICON, this.alpha));
      }

      if (this.focused && !this.selected && System.currentTimeMillis() / 500L % 2L == 0L) {
         float var22 = var18 + var14 / this.scale + 2.0F;
         GuiRenderUtil.rect(
            this.sx(var22),
            this.sy(this.centeredTextY(this.y + this.height / 2.0F, 12.0F)),
            Math.max(1.0F, this.px(1.0F)),
            this.px(12.0F),
            ColorUtil.multAlpha(ThemeColors.TEXT_TITLE, this.alpha)
         );
      }

      GuiRenderUtil.popScissor(null);
   }

   public naHzQcngHZu alpha(float var1) {
      this.alpha = var1;
      return this;
   }
}
