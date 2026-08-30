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


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.DrawContext;

@SRt3sbY
@Ml5nP
public final class auzDzmkHf0 extends KegLeDw92puhRVbx {
   public static final float SWITCH_H = 16.0F;
   public static final float PAGE_BOTTOM = 16.0F;
   public static final float CARD_GAP = 12.0F;
   public String hovered;
   public final dIG1YuuDeak1jT enableToggle = new dIG1YuuDeak1jT(() -> {
      CustomSwordModule var0 = CustomSwordModule.getInstance();
      return var0 != null && var0.isEnabled();
   }, () -> {
      CustomSwordModule var0 = CustomSwordModule.getInstance();
      if (var0 != null) {
         var0.toggle();
      }
   }, SZfjzdrDeTfpfA.SWITCH, ThemeColors.CONTROL_STRONG, AccentManager.getAccent());
   public final Map<String, ItemStack> previews = new HashMap<>();
   public static final float NAME_H = 22.0F;
   public static final float BODY_H = 436.0F;
   public final List<mwjXhsJKJcv> visible = new ArrayList<>();
   public static final float CARD_H = 158.0F;
   public double targetScroll;
   public static final float GRID_HEADER = 36.0F;
   public static final int COLUMNS = 5;
   public static final float PAGE_PAD = 16.0F;
   public float scrollOffset;
   public static final float CARD_W = 188.8F;
   public static final float CARD_PAD = 8.0F;
   public static final float SWITCH_W = 30.0F;
   public static final float GRID_W = 992.0F;

   public float eEKHSt(int var1) {
      return this.DhvLjDxPrfHZ() + var1 / 5 * 170.0F - this.scrollOffset;
   }

   public void TNvaDw(float var1, float var2) {
      CustomSwordModule var3 = CustomSwordModule.getInstance();
      boolean var4 = var3 != null && var3.isEnabled();
      String var5 = var4 ? "Включено" : "Выключено";
      float var6 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, var5, this.px(12.0F)) / Math.max(0.001F, this.scale);
      float var7 = 978.0F;
      this.text(
         var7 - 10.0F - var6,
         this.centeredTextY(122.0F, 12.0F),
         12.0F,
         var5,
         var4 ? AccentManager.getAccent() : ThemeColors.SECONDARY,
         this.progress,
         FontFamily.SF_PRO_MEDIUM
      );
      this.enableToggle.render(var1, var2);
   }

   public void xaqFR8(float var1, float var2, CustomSwordModule var3, String[] var4, float var5) {
      for (int var6 = 0; var6 < var4.length; var6++) {
         float var7 = this.Z3aqXbnQM(var6);
         float var8 = this.eEKHSt(var6);
         if (!(var8 + 158.0F < var5) && !(var8 > 624.0F)) {
            boolean var9 = this.hit(var1, var2, var7, var8, 188.8F, 158.0F) && var2 >= this.sy(var5) && var2 <= this.sy(624.0F);
            boolean var10 = var3 != null && var3.isSelected(var4[var6]);
            if (var9) {
               this.hovered = var4[var6];
            }

            this.visible.add(new mwjXhsJKJcv(var4[var6], var7, var8, var9, var10));
         }
      }
   }

   public void wKOMWHjNIf(DrawContext var1, mwjXhsJKJcv var2) {
      float var3 = var2.x + 8.0F;
      float var4 = var2.y + 8.0F;
      float var5 = 172.8F;
      float var6 = 120.0F;
      float var7 = Math.min(var5, var6) - 20.0F;
      GuiRenderUtil.pushScissor(var1, this.sx(var3), this.sy(var4), this.px(var5), this.px(var6));
      hZGBvzNjAA4.item(this.TdXKYr(var2.model()), this.sx(var3 + (var5 - var7) / 2.0F), this.sy(var4 + (var6 - var7) / 2.0F), this.px(var7), this.progress);
      GuiRenderUtil.popScissor(var1);
   }

   private static String[] w6lsGRgfqRdN() {
      return CustomSwordModule.models();
   }

   @Override
   public void render(float var1, float var2) {
      if (!(this.progress <= 0.001F)) {
         float var3 = (float)(this.targetScroll - this.scrollOffset);
         if (Math.abs(var3) < 0.05F) {
            this.scrollOffset = (float)this.targetScroll;
         } else {
            this.scrollOffset += var3 * 0.25F;
         }

         this.pageHeader("Custom Sword", "Click a cell to choose a sword model.");
         this.TNvaDw(var1, var2);
         this.miWGDkTEL(var1, var2);
         if (this.hovered != null) {
            this.lfEeHySS9eZ(this.hovered, var1, var2);
         }
      }
   }

   public void miWGDkTEL(float var1, float var2) {
      this.hovered = null;
      this.visible.clear();
      CustomSwordModule var3 = CustomSwordModule.getInstance();
      String[] var4 = w6lsGRgfqRdN();
      DrawContext var5 = oDPBJrLzlTnpTJ.currentGuiGraphics;
      float var6 = this.DhvLjDxPrfHZ();
      this.rect(16.0F, 188.0F, 992.0F, 436.0F, ThemeColors.CARD, 12.0F, this.progress);
      this.outline(16.0F, 188.0F, 992.0F, 436.0F, ThemeColors.OUTLINES_SMALL, 12.0F, 0.5F, this.progress);
      this.text(30.0F, 200.0F, 13.0F, "Модели", ThemeColors.TEXT_TITLE, this.progress, FontFamily.SF_PRO_SEMIBOLD);
      this.text(102.0F, 202.0F, 11.0F, String.valueOf(var4.length), ThemeColors.SECONDARY, this.progress, FontFamily.SF_PRO_REGULAR);
      this.xaqFR8(var1, var2, var3, var4, var6);
      GuiRenderUtil.pushScissor(var5, this.sx(20.0F), this.sy(var6), this.px(984.0F), this.px(this.YLUy6AJCzAT9()));

      for (mwjXhsJKJcv var8 : this.visible) {
         this.Ujrr9Zv9nbCH(var8);
      }

      GuiRenderUtil.popScissor(var5);
      GuiRenderUtil.flush();
      if (var5 != null) {
         GuiRenderUtil.beginFrame(var5);
      }

      GuiRenderUtil.pushScissor(var5, this.sx(20.0F), this.sy(var6), this.px(984.0F), this.px(this.YLUy6AJCzAT9()));

      for (mwjXhsJKJcv var11 : this.visible) {
         this.wKOMWHjNIf(var5, var11);
      }

      GuiRenderUtil.popScissor(var5);
      GuiRenderUtil.pushScissor(var5, this.sx(20.0F), this.sy(var6), this.px(984.0F), this.px(this.YLUy6AJCzAT9()));

      for (mwjXhsJKJcv var12 : this.visible) {
         this.aIOFeCwON(var12);
      }

      GuiRenderUtil.popScissor(var5);
   }

   @Override
   public boolean handleMouseButton(int var1, int var2, int var3) {
      return var3 == 0 && this.handleClick(var1, var2);
   }

   public ItemStack TdXKYr(String var1) {
      CustomSwordModule var2 = CustomSwordModule.getInstance();
      return var2 == null ? ItemStack.EMPTY : this.previews.computeIfAbsent(var1, var2::previewStack);
   }

   public void aIOFeCwON(mwjXhsJKJcv var1) {
      float var2 = 172.8F;
      String var3 = ellipsize(FontFamily.SF_PRO_MEDIUM, var1.model(), var2, 11.0F);
      float var4 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, var3, this.px(11.0F)) / Math.max(0.001F, this.scale);
      this.text(
         var1.x + (188.8F - var4) / 2.0F,
         var1.y + 158.0F - 22.0F + 4.0F,
         11.0F,
         var3,
         var1.selected() ? ThemeColors.TEXT_TITLE : ThemeColors.SECONDARY,
         this.progress,
         FontFamily.SF_PRO_MEDIUM
      );
   }

   public void lfEeHySS9eZ(String var1, float var2, float var3) {
      float var4 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, var1, this.px(11.0F));
      float var5 = Math.min(1008.0F - var4 - 20.0F, Math.max(16.0F, this.designX(var2) + 14.0F));
      float var6 = Math.max(188.0F, this.designY(var3) - 28.0F);
      this.rect(var5, var6, var4 + 16.0F, 22.0F, ThemeColors.PANEL, 6.0F, this.progress);
      this.outline(var5, var6, var4 + 16.0F, 22.0F, ThemeColors.OUTLINES_SMALL, 6.0F, 0.5F, this.progress);
      this.text(var5 + 8.0F, this.centeredTextY(var6 + 11.0F, 11.0F), 11.0F, var1, ThemeColors.TEXT_TITLE, this.progress, FontFamily.SF_PRO_MEDIUM);
   }

   public float DhvLjDxPrfHZ() {
      return 224.0F;
   }

   public float YLUy6AJCzAT9() {
      return 392.0F;
   }

   @Override
   public boolean handleClick(int var1, int var2) {
      if (!this.contentContains(var1, var2)) {
         return false;
      }

      if (this.enableToggle.handleClick(var1, var2)) {
         return true;
      }

      String var3 = this.K6CCqO5c1(var1, var2);
      if (var3 == null) {
         return false;
      }

      CustomSwordModule var4 = CustomSwordModule.getInstance();
      if (var4 != null) {
         var4.selectModel(var3);
      }

      return true;
   }

   public String K6CCqO5c1(int var1, int var2) {
      float var3 = this.DhvLjDxPrfHZ();
      if (!(var2 < this.sy(var3)) && !(var2 > this.sy(624.0F))) {
         String[] var4 = w6lsGRgfqRdN();

         for (int var5 = 0; var5 < var4.length; var5++) {
            if (this.hit(var1, var2, this.Z3aqXbnQM(var5), this.eEKHSt(var5), 188.8F, 158.0F)) {
               return var4[var5];
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public void Ujrr9Zv9nbCH(mwjXhsJKJcv var1) {
      int var2 = var1.selected()
         ? ColorUtil.multAlpha(AccentManager.getAccent(), var1.hover() ? 0.28F : 0.16F)
         : (var1.hover() ? ThemeColors.CARD_HOVER : ThemeColors.BACKGROUND_SURFACE_S);
      int var3 = !var1.selected() && !var1.hover() ? ThemeColors.OUTLINES_SMALL : AccentManager.getAccent();
      this.rect(var1.x, var1.y, 188.8F, 158.0F, var2, 12.0F, this.progress);
      this.outline(var1.x, var1.y, 188.8F, 158.0F, var3, 12.0F, var1.selected() ? 1.0F : 0.55F, this.progress);
      float var4 = var1.x + 8.0F;
      float var5 = var1.y + 8.0F;
      float var6 = 172.8F;
      float var7 = 120.0F;
      this.rect(var4, var5, var6, var7, ThemeColors.BACKGROUND_SURFACE_S, 8.0F, this.progress);
      this.outline(var4, var5, var6, var7, ThemeColors.OUTLINES_SMALL, 8.0F, 0.4F, this.progress);
   }

   @Override
   public void handleScroll(int var1, int var2, double var3) {
      if (this.contains(var1, var2)
         && !(var2 < this.sy(this.DhvLjDxPrfHZ()))
         && !(var2 > this.sy(624.0F))
         && !(var1 < this.sx(16.0F))
         && !(var1 > this.sx(1008.0F))) {
         String[] var5 = w6lsGRgfqRdN();
         int var6 = (var5.length + 5 - 1) / 5;
         float var7 = var6 * 170.0F - 12.0F;
         float var8 = Math.max(0.0F, var7 - this.YLUy6AJCzAT9());
         this.targetScroll = Math.max(0.0, Math.min(var8, this.targetScroll - var3 * 40.0));
      }
   }

   @Override
   public void onLayout() {
      float var1 = 978.0F;
      float var2 = 114.0F;
      this.enableToggle
         .place(this, Math.round(var1), Math.round(var2), Math.round(30.0F), Math.round(16.0F))
         .style(SZfjzdrDeTfpfA.SWITCH, ThemeColors.CONTROL_STRONG, AccentManager.getAccent())
         .alpha(this.progress);
   }

   public float Z3aqXbnQM(int var1) {
      return 16.0F + var1 % 5 * 200.8F;
   }
}
