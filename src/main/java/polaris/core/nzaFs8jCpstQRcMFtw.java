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
import java.util.List;

@nGBvL
@Ml5nP
@VaQXV
public final class nzaFs8jCpstQRcMFtw extends KegLeDw92puhRVbx {
   public final yieVMzgF77FtF8m scroll = new yieVMzgF77FtF8m();
   public static final int CARD_PAD = 14;
   public static final int ROW_STEP = 100;
   public static final int TEXT_X = 76;
   public static final int COLUMNS = 3;
   public static final int CARD_WIDTH = 320;
   public static final int MODAL_HEIGHT = 270;
   public static final int ACTION_HEIGHT = 24;
   public static final int SWATCH = 14;
   public static final int RESET_WIDTH = 95;
   public float scrollOffset;
   public int customColor;
   public String customThemeName = "";
   public boolean creatorOpen;
   public final QxQthfsCdicsicMd nameField;
   public static final int DELETE_ICON = 16;
   public static final int GUTTER = 16;
   private static final int[] CREATOR_PALETTE = new int[]{
      ColorUtil.rgba(21, 154, 242, 255),
      ColorUtil.rgba(103, 71, 232, 255),
      ColorUtil.rgba(155, 67, 228, 255),
      ColorUtil.rgba(213, 68, 199, 255),
      ColorUtil.rgba(242, 77, 114, 255),
      ColorUtil.rgba(255, 108, 87, 255),
      ColorUtil.rgba(255, 141, 80, 255),
      ColorUtil.rgba(255, 219, 101, 255),
      ColorUtil.rgba(143, 208, 93, 255),
      ColorUtil.rgba(0, 230, 118, 255),
      ColorUtil.rgba(0, 242, 254, 255),
      ColorUtil.rgba(0, 145, 255, 255),
      ColorUtil.rgba(255, 42, 133, 255),
      ColorUtil.rgba(237, 106, 95, 255),
      ColorUtil.rgba(127, 90, 240, 255),
      ColorUtil.rgba(240, 240, 240, 255)
   };
   public final R7Cjmp5wMG creatorColorPicker;
   public static final int ACTION_WIDTH = 86;
   public static final int CARD_HEIGHT = 84;
   public static final int MODAL_WIDTH = 380;
   public static final int MODAL_PAD = 16;
   public static final int SWATCH_GAP = 4;
   public static final int CREATE_WIDTH = 145;

   public nzaFs8jCpstQRcMFtw() {
      this.customColor = ColorUtil.rgba(21, 154, 242, 255);
      this.creatorColorPicker = new R7Cjmp5wMG(() -> this.customColor, var1 -> this.customColor = var1);
      this.nameField = new QxQthfsCdicsicMd(() -> this.customThemeName, var1 -> this.customThemeName = var1)
         .placeholder("Название вашей темы...")
         .filter(var0 -> var0.length() <= 24);
   }

   public float KrxBb9bpepjU(int var1) {
      return 16 + var1 % 3 * 336;
   }

   @Override
   public boolean handleClick(int var1, int var2) {
      if (!this.contentContains(var1, var2)) {
         return false;
      }

      if (this.creatorOpen) {
         return this.TnqoGf(var1, var2);
      }

      short var3 = 863;
      int var4 = var3 - 8 - 95;
      if (this.hit(var1, var2, var3, 104.0F, 145.0F, 36.0F)) {
         this.c3Ip1XvamxJ8();
         return true;
      }

      if (this.hit(var1, var2, var4, 104.0F, 95.0F, 36.0F)) {
         this.oLRplYv(mxTJbLZB2KW.get().builtins().get(0));
         return true;
      }

      if (var2 < this.sy(188.0F)) {
         return true;
      }

      List var5 = HLURhkf();

      for (int var6 = 0; var6 < var5.size(); var6++) {
         Y94RGUqEsnEYi22n var7 = (Y94RGUqEsnEYi22n)var5.get(var6);
         float var8 = this.KrxBb9bpepjU(var6);
         float var9 = this.qYbmkbz(var6);
         if (this.hit(var1, var2, var8, var9, 320.0F, 84.0F)) {
            if (!var7.builtIn() && this.hit(var1, var2, var8 + 320.0F - 14.0F - 16.0F, var9 + 12.0F, 16.0F, 16.0F)) {
               mxTJbLZB2KW.get().deleteCustom(var7.id());
               return true;
            }

            this.oLRplYv(var7);
            return true;
         }
      }

      return true;
   }

   public static List<Y94RGUqEsnEYi22n> HLURhkf() {
      return mxTJbLZB2KW.get().allPresets();
   }

   @Override
   public void onLayout() {
      this.scrollOffset = this.scroll.update(this.LZPLGzMY());
   }

   @Override
   public void handleScroll(int var1, int var2, double var3) {
      if (!this.creatorOpen && this.contains(var1, var2) && !(var2 < this.sy(188.0F))) {
         this.scroll.scroll(var3, this.LZPLGzMY());
      }
   }

   public void EJMhuLzE() {
      mxTJbLZB2KW var1 = mxTJbLZB2KW.get();
      if (var1.active() != null) {
         int var2 = this.customColor & 16777215;
         var1.setActive(var1.active().withAccent(new Color(var2)));
         var1.saveCustom(this.customThemeName.trim());
         this.NCBEdRKkY();
         this.DVGEcw();
      }
   }

   public boolean kocBRjEqI(Y94RGUqEsnEYi22n var1) {
      return var1.id().equals(mxTJbLZB2KW.get().activePresetId());
   }

   @Override
   public boolean handleKey(int var1) {
      if (!this.creatorOpen) {
         return false;
      } else if (var1 == 257 || var1 == 335) {
         this.EJMhuLzE();
         return true;
      } else if (var1 == 256) {
         this.DVGEcw();
         return true;
      } else {
         return this.nameField.handleKey(var1);
      }
   }

   public void hFxyhgGMTSI(float var1, float var2, Hxln0SaBJctaQpUMy var3) {
      byte var4 = 8;
      float var5 = var4 * 20 + (var4 - 1) * 8;
      float var6 = var1 + (380.0F - var5) / 2.0F;

      for (int var7 = 0; var7 < CREATOR_PALETTE.length; var7++) {
         var3.visit(var6 + var7 % var4 * 28, var2 + 164.0F + var7 / var4 * 28, CREATOR_PALETTE[var7]);
      }
   }

   public void kntXHmJ6o(float var1, float var2, float var3, String var4, String var5, boolean var6) {
      this.rect(var1, var2, var3, 36.0F, var6 ? ThemeColors.SURFACE_HOVER : ThemeColors.CARD, 8.0F, this.progress);
      this.outline(var1, var2, var3, 36.0F, ThemeColors.OUTLINES_SMALL, 8.0F, 0.5F, this.progress);
      this.texture(var1 + 12.0F, var2 + 11.0F, 14.0F, var5, ThemeColors.TEXT_TITLE, this.progress);
      this.text(
         var1 + 12.0F + 14.0F + 8.0F, this.centeredTextY(var2 + 18.0F, 12.0F), 12.0F, var4, ThemeColors.TEXT_TITLE, this.progress, FontFamily.SF_PRO_MEDIUM
      );
   }

   public void GxYNNl1vDNyz(float var1, float var2, Color var3) {
      int var4 = ColorUtil.rgba(var3.getRed(), var3.getGreen(), var3.getBlue(), 255);
      this.rect(var1, var2, 14.0F, 14.0F, var4, 7.0F, this.progress);
      this.outline(var1, var2, 14.0F, 14.0F, ThemeColors.OUTLINES_MEDIUM, 7.0F, 0.5F, this.progress);
   }

   public int LZPLGzMY() {
      int var1 = (HLURhkf().size() + 3 - 1) / 3;
      return Math.max(0, 188 + var1 * 100 - 16 - 624);
   }

   public float qYbmkbz(int var1) {
      return 188 + var1 / 3 * 100 - this.scrollOffset;
   }

   public void NCBEdRKkY() {
      AccentManager.syncAccentIndexFromClient();
      fxR1msAm9BAe7.save(var0 -> var0.addProperty("accentIndex", AccentManager.accentIndex()));
   }

   @Override
   public void render(float var1, float var2) {
      if (!(this.progress <= 0.001F)) {
         this.pageHeader(
            "Редактор и палитра тем",
            Ft3UY90Zn.eVPuvuk5pfa(
               "OIZaEwa25/DcUkkiiNb6QObuYTPAc0Zywnqi7G0xFgyGpNSHvg6NvvcThZWz/V28BhFPUEU5Z/8oyQ/0V4mvwDLEu13oq/TheMUKt4ZHF5hXry9PBUJ+321OabGtXj55pjsj49dVMTIbDVNMjk7gEog0vYpIiFuVi5fQGj4="
            )
         );
         short var3 = 863;
         int var4 = var3 - 8 - 95;
         this.kntXHmJ6o(
            var4,
            104.0F,
            95.0F,
            "Сбросить",
            "icons/menu/new/progress.png",
            this.hit(var1, var2, var4, 104.0F, 95.0F, 36.0F)
         );
         this.kntXHmJ6o(
            var3,
            104.0F,
            145.0F,
            "+ Создать тему",
            "icons/menu/new/plus.png",
            this.hit(var1, var2, var3, 104.0F, 145.0F, 36.0F)
         );
         List var5 = HLURhkf();
         GuiRenderUtil.pushScissor(null, this.sx(0.0F), this.sy(188.0F), this.px(this.width()), this.px(this.height() - 188.0F));

         for (int var6 = 0; var6 < var5.size(); var6++) {
            float var7 = this.qYbmkbz(var6);
            if (!(var7 + 84.0F < 188.0F) && !(var7 > 624.0F)) {
               this.qZQeteNs((Y94RGUqEsnEYi22n)var5.get(var6), var6, var1, var2);
            }
         }

         GuiRenderUtil.popScissor(null);
         if (this.creatorOpen) {
            this.HjMOmR4(var1, var2);
         }
      }
   }

   public void HjMOmR4(float var1, float var2) {
      this.rect(0.0F, 0.0F, 1024.0F, 640.0F, ColorUtil.rgba(0, 0, 0, 160), 0.0F, this.progress);
      float var3 = 322.0F;
      float var4 = 185.0F;
      this.glassPanel(this.sx(var3), this.sy(var4), this.px(380.0F), this.px(270.0F), this.px(8.0F), this.px(20.0F), this.progress);
      this.text(
         var3 + 16.0F,
         var4 + 16.0F,
         15.0F,
         "Создание кастомной темы",
         ThemeColors.TEXT_TITLE,
         this.progress,
         FontFamily.SF_PRO_SEMIBOLD
      );
      this.texture(var3 + 380.0F - 16.0F - 16.0F, var4 + 16.0F, 16.0F, "icons/menu/new/cross.png", ThemeColors.ICON, this.progress);
      this.text(
         var3 + 16.0F,
         var4 + 52.0F,
         12.0F,
         "Название темы:",
         ThemeColors.SECONDARY,
         this.progress,
         FontFamily.SF_PRO_REGULAR
      );
      this.nameField.place(this, Math.round(var3 + 16.0F), Math.round(var4 + 70.0F), 348, 26, var1, var2).alpha(this.progress);
      this.nameField.render(var1, var2);
      this.text(
         var3 + 16.0F,
         var4 + 112.0F,
         12.0F,
         "Кастомный цвет акцента:",
         ThemeColors.SECONDARY,
         this.progress,
         FontFamily.SF_PRO_REGULAR
      );
      this.creatorColorPicker.place(this, Math.round(var3 + 380.0F - 16.0F - 128.0F), Math.round(var4 + 108.0F), 128, 22).alpha(this.progress);
      this.creatorColorPicker.render(var1, var2);
      this.text(
         var3 + 16.0F,
         var4 + 144.0F,
         12.0F,
         "Быстрые пресеты:",
         ThemeColors.SECONDARY,
         this.progress,
         FontFamily.SF_PRO_REGULAR
      );
      this.hFxyhgGMTSI(var3, var4, (var1x, var2x, var3x) -> {
         this.rect(var1x, var2x, 20.0F, 20.0F, var3x, 5.0F, this.progress);
         if (var3x == this.customColor) {
            this.outline(var1x - 1.0F, var2x - 1.0F, 22.0F, 22.0F, ColorUtil.WHITE, 6.0F, 1.0F, this.progress);
         }
      });
      float var5 = 140.0F;
      float var6 = 30.0F;
      float var7 = var3 + 380.0F - 16.0F - var5;
      float var8 = var4 + 270.0F - 16.0F - var6;
      boolean var9 = this.hit(var1, var2, var7, var8, var5, var6);
      this.rect(var7, var8, var5, var6, var9 ? ThemeColors.SURFACE_HOVER : this.customColor, 6.0F, this.progress);
      this.outline(var7, var8, var5, var6, ThemeColors.OUTLINES_SMALL, 6.0F, 0.5F, this.progress);
      float var10 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, "Сохранить тему", this.px(12.0F));
      GuiRenderUtil.text(
         FontFamily.SF_PRO_MEDIUM,
         "Сохранить тему",
         this.sx(var7 + var5 / 2.0F) - var10 / 2.0F,
         this.sy(this.centeredTextY(var8 + var6 / 2.0F, 12.0F)),
         this.px(12.0F),
         this.alpha(ColorUtil.WHITE, this.progress)
      );
      if (this.creatorColorPicker.isOpen()) {
         this.creatorColorPicker.renderOverlay();
      }
   }

   @Override
   public boolean handleCharacter(int var1) {
      return this.creatorOpen && this.nameField.handleCharacter(var1);
   }

   public void oLRplYv(Y94RGUqEsnEYi22n var1) {
      mxTJbLZB2KW.get().applyPreset(var1.id());
      this.NCBEdRKkY();
   }

   public void qZQeteNs(Y94RGUqEsnEYi22n var1, int var2, float var3, float var4) {
      float var5 = this.KrxBb9bpepjU(var2);
      float var6 = this.qYbmkbz(var2);
      boolean var7 = this.kocBRjEqI(var1);
      boolean var8 = this.hit(var3, var4, var5, var6, 320.0F, 84.0F);
      this.rect(var5, var6, 320.0F, 84.0F, var8 ? ThemeColors.CARD_HOVER : ThemeColors.CARD, 8.0F, this.progress);
      this.outline(var5, var6, 320.0F, 84.0F, var7 ? AccentManager.getAccent() : ThemeColors.OUTLINES_SMALL, 8.0F, var7 ? 1.0F : 0.5F, this.progress);
      float var9 = var6 + 12.0F;
      this.GxYNNl1vDNyz(var5 + 14.0F, var9, var1.state().accent);
      this.GxYNNl1vDNyz(var5 + 14.0F + 14.0F + 4.0F, var9, var1.state().outline);
      this.GxYNNl1vDNyz(var5 + 14.0F + 36.0F, var9, var1.state().background);
      float var10 = 206.0F;
      this.text(
         var5 + 76.0F,
         var6 + 12.0F,
         14.0F,
         ellipsize(FontFamily.SF_PRO_SEMIBOLD, var1.name(), this.px(var10), this.px(14.0F)),
         ThemeColors.TEXT_TITLE,
         this.progress,
         FontFamily.SF_PRO_SEMIBOLD
      );
      float var11 = 198.0F;
      String var12 = var1.builtIn()
         ? "Встроенная тема"
         : "Пользовательская тема";
      this.text(
         var5 + 14.0F,
         var6 + 40.0F,
         11.0F,
         ellipsize(FontFamily.SF_PRO_REGULAR, var12, this.px(var11), this.px(11.0F)),
         ThemeColors.SECONDARY,
         this.progress,
         FontFamily.SF_PRO_REGULAR
      );
      if (!var1.builtIn()) {
         float var13 = var5 + 320.0F - 14.0F - 16.0F;
         boolean var14 = this.hit(var3, var4, var13, var6 + 12.0F, 16.0F, 16.0F);
         this.texture(var13, var6 + 12.0F, 16.0F, "icons/menu/new/trash.png", var14 ? ThemeColors.SYSTEM_RED : ThemeColors.ICON, this.progress);
      }

      float var18 = var5 + 320.0F - 14.0F - 86.0F;
      float var19 = var6 + 84.0F - 14.0F - 24.0F;
      boolean var15 = this.hit(var3, var4, var18, var19, 86.0F, 24.0F);
      this.rect(
         var18, var19, 86.0F, 24.0F, var7 ? AccentManager.getAccent() : (var15 ? ThemeColors.SURFACE_HOVER : ThemeColors.CONTROL), 6.0F, this.progress
      );
      String var16 = var7 ? "Активна" : "Применить";
      float var17 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, var16, this.px(11.0F));
      GuiRenderUtil.text(
         FontFamily.SF_PRO_MEDIUM,
         var16,
         this.sx(var18 + 43.0F) - var17 / 2.0F,
         this.sy(this.centeredTextY(var19 + 12.0F, 11.0F)),
         this.px(11.0F),
         this.alpha(var7 ? ColorUtil.WHITE : ThemeColors.TEXT_TITLE, this.progress)
      );
   }

   public void DVGEcw() {
      this.creatorColorPicker.closeImmediately();
      this.creatorOpen = false;
   }

   public boolean TnqoGf(int var1, int var2) {
      float var3 = 322.0F;
      float var4 = 185.0F;
      if (this.creatorColorPicker.isOpen() && this.creatorColorPicker.handlePopupClick(var1, var2)) {
         return true;
      }

      if (!this.hit(var1, var2, var3, var4, 380.0F, 270.0F)) {
         this.DVGEcw();
         return true;
      }

      if (this.hit(var1, var2, var3 + 380.0F - 16.0F - 16.0F, var4 + 16.0F, 16.0F, 16.0F)) {
         this.DVGEcw();
         return true;
      }

      if (!this.nameField.handleClick(var1, var2) && !this.creatorColorPicker.handleClick(var1, var2)) {
         int[] var5 = new int[]{0};
         this.hFxyhgGMTSI(var3, var4, (var4x, var5x, var6x) -> {
            if (this.hit(var1, var2, var4x, var5x, 20.0F, 20.0F)) {
               this.customColor = var6x;
               var5[0] = 1;
            }
         });
         if (var5[0] == 1) {
            return true;
         }

         float var6 = 140.0F;
         float var7 = 30.0F;
         if (this.hit(var1, var2, var3 + 380.0F - 16.0F - var6, var4 + 270.0F - 16.0F - var7, var6, var7)) {
            this.EJMhuLzE();
         }

         return true;
      } else {
         return true;
      }
   }

   public void c3Ip1XvamxJ8() {
      this.customThemeName = "";
      this.customColor = AccentManager.getAccent();
      this.creatorOpen = true;
   }
}
