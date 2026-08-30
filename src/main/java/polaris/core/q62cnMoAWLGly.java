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


import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;

@dtp3NYrM8Z
@nGBvL
public final class q62cnMoAWLGly extends r7DHQIEpDxNakpKZ {
   public float popupHeight;
   public float profileY;
   public float popupWidth;
   public int screenHeight;
   public static final int PROFILE_POPUP_AVATAR_RADIUS = 10;
   public float popupY;
   public static final int PROFILE_POPUP_BADGE_HEIGHT = 14;
   public final rVPhvpaDibGQ searchButton = new rVPhvpaDibGQ("icons/menu/new/search.png", 0.0F, null)
      .radius(8.0F)
      .tint(ThemeColors.ICON, ThemeColors.ICON)
      .activeTint(ColorUtil.WHITE)
      .hoverBackground(ThemeColors.SURFACE_HOVER)
      .activeBackground(ThemeColors.SURFACE_ACTIVE, ThemeColors.SURFACE_ACTIVE);
   public int animatedAccentTarget;
   public final HPkqEGBOZT categoryIndicatorAnimation;
   public static final int PROFILE_HIT_HEIGHT = 24;
   public static final float CATEGORY_DOCK_BORDER_WIDTH = 0.5F;
   public int focusedAction;
   public String username;
   public static final int CATEGORY_DOCK_PADDING = 8;
   public static final int PROFILE_POPUP_PADDING = 12;
   public static final int PROFILE_POPUP_HEIGHT = 143;
   public static final int CATEGORY_DOCK_RADIUS = 12;
   public static final int PROFILE_POPUP_BADGE_RADIUS = 65;
   public int mouseY;
   public static final int PROFILE_POPUP_WIDTH = 185;
   public float profileX;
   public static final int PROFILE_POPUP_HEADER_HEIGHT = 32;
   public bFutm7QPJaeThOWev state;
   public static final int CONTENT_RIGHT_EDGE = 1008;
   public static final long ACCENT_ANIMATION_MS = 180L;
   public final HPkqEGBOZT accentAnimation;
   public static final int PROFILE_POPUP_AVATAR_SIZE = 32;
   public static final int CATEGORY_ICON_SIZE = 14;
   public float animatedCategoryTarget;
   public final rVPhvpaDibGQ chevronRightButton;
   public int mouseX;
   public static final long POPUP_ANIMATION_MS = 150L;
   private static final VQqTBtrwqhLuwJ7nGK[] ACTION_PAGES = new VQqTBtrwqhLuwJ7nGK[]{
      VQqTBtrwqhLuwJ7nGK.SETTINGS,
      VQqTBtrwqhLuwJ7nGK.FRIENDS,
      VQqTBtrwqhLuwJ7nGK.ACCOUNTS,
      VQqTBtrwqhLuwJ7nGK.CONFIGS,
      VQqTBtrwqhLuwJ7nGK.THEMES,
      VQqTBtrwqhLuwJ7nGK.COSMETICS,
      VQqTBtrwqhLuwJ7nGK.SWORDS,
      VQqTBtrwqhLuwJ7nGK.AUTOBUY,
      VQqTBtrwqhLuwJ7nGK.COLLECTOR
   };
   public float popupX;
   public boolean profilePopupOpen;
   public final HPkqEGBOZT profilePopupAnimation;
   public static final int ACTION_DIVIDER_GAP = 8;
   public static final int CATEGORY_DOCK_GAP = 8;
   public float profileWidth;
   public static final int PROFILE_HIT_PADDING_X = 6;
   public static final int CATEGORY_DOCK_BUTTON_SIZE = 28;
   public static final int PROFILE_POPUP_SWATCH_SIZE = 12;
   public static final int PROFILE_POPUP_SWATCH_GAP = 4;
   public static final int PROFILE_POPUP_INFO_HEIGHT = 16;
   public static final long CATEGORY_INDICATOR_MS = 180L;
   private static final String[] ACTION_TEXTURES = new String[]{
      "icons/menu/new/property.png",
      "icons/menu/new/staff.png",
      "icons/menu/new/smile.png",
      "icons/menu/new/tabs/configs.png",
      "icons/menu/new/tabs/themes.png",
      "icons/menu/new/spark.png",
      "icons/menu/new/tabs/combat.png",
      "icons/menu/new/wand_sparkle.png",
      "icons/menu/new/folder_fill.png"
   };
   public float profileHeight;
   public VQqTBtrwqhLuwJ7nGK activePage;
   public static final int CATEGORY_DOCK_BUTTON_RADIUS = 8;
   public static final int PROFILE_POPUP_GAP = 8;
   public static final int PROFILE_DIVIDER_GAP = 20;
   public static final int ACTION_BUTTON_GAP = 8;
   public static final int CATEGORY_DOCK_HEIGHT = 44;
   public static final int PROFILE_POPUP_RADIUS = 16;
   public final rVPhvpaDibGQ chevronLeftButton = new rVPhvpaDibGQ("clickguinew/menu/header/chevron_left.svg", 0.0F, null)
      .tint(ThemeColors.ICON, ThemeColors.ICON);

   public q62cnMoAWLGly() {
      this.chevronRightButton = new rVPhvpaDibGQ("clickguinew/menu/header/chevron_right.svg", 0.0F, null).tint(ThemeColors.ICON, ThemeColors.ICON);
      this.activePage = VQqTBtrwqhLuwJ7nGK.MODULES;
      this.focusedAction = -1;
      this.username = "";
      this.profilePopupAnimation = new HPkqEGBOZT(0.0F, 0.0F, 150L, L5kqOPwP6h.EASE_OUT_QUAD);
      this.accentAnimation = new HPkqEGBOZT(0.0F, 0.0F, 180L, L5kqOPwP6h.EASE_OUT_QUAD);
      this.categoryIndicatorAnimation = new HPkqEGBOZT(0.0F, 0.0F, 180L, L5kqOPwP6h.EASE_OUT_QUAD);
      this.animatedAccentTarget = AccentManager.accentIndex();
      this.profilePopupAnimation.animate(0.0F, 0.0F, 0L, L5kqOPwP6h.EASE_OUT_QUAD);
      this.accentAnimation.animate(0.0F, 0.0F, 0L, L5kqOPwP6h.EASE_OUT_QUAD);
      this.categoryIndicatorAnimation.animate(0.0F, 0.0F, 0L, L5kqOPwP6h.EASE_OUT_QUAD);
   }

   public String cx9tS1hgf9TX(String var1, float var2) {
      Identifier var3 = QJfrKsqUBj.get(var1, var2, var2);
      return var3 == null ? null : var3.toString();
   }

   public void NzPBxtin() {
      String var1 = lwKMOZINRBn(this.username, 16);
      float var2 = this.px(12.0F);
      float var3 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_SEMIBOLD, var1, var2);
      float var4 = this.px(20.0F);
      float var5 = this.px(8.0F);
      float var6 = var4 + var5 + var3;
      float var7 = this.m6BnHSx7at() - this.px(20.0F);
      this.profileX = var7 - var6 - this.px(6.0F);
      this.profileY = this.sy(16.0F);
      this.profileWidth = var6 + this.px(12.0F);
      this.profileHeight = this.px(24.0F);
   }

   public void ZxEstUxul(float var1, float var2, float var3) {
      float var4 = this.px(32.0F);
      GuiRenderUtil.rect(var1, var2, var4, var4, this.px(10.0F), ColorUtil.multAlpha(ThemeColors.CONTROL_ALT, var3));
      GuiRenderUtil.image(
         this.cx9tS1hgf9TX("clickguinew/menu/header/dev.png", var4), var1, var2, var4, var4, 0.0F, ColorUtil.multAlpha(ColorUtil.WHITE, var3)
      );
      float var5 = var1 + var4 + this.px(6.0F);
      float var6 = this.px(40.0F);
      float var7 = this.px(14.0F);
      float var8 = var2 + this.px(2.0F);
      GuiRenderUtil.rect(var5, var8, var6, var7, this.px(65.0F), ColorUtil.multAlpha(ColorUtil.withAlpha(ThemeColors.SYSTEM_INFORMATION, 51), var3));
      float var9 = this.px(8.0F);
      float var10 = var8 + var7 / 2.0F - var9 * 0.55F;
      float var11 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, "ACTIVE", var9);
      GuiRenderUtil.text(
         FontFamily.SF_PRO_MEDIUM,
         "ACTIVE",
         var5 + var6 / 2.0F - var11 / 2.0F,
         var10,
         var9,
         ColorUtil.multAlpha(ThemeColors.SYSTEM_INFORMATION, var3)
      );
      float var12 = var2 + this.px(48.0F) / 2.0F;
      float var13 = this.px(12.0F);
      GuiRenderUtil.text(
         FontFamily.SF_PRO_SEMIBOLD, lwKMOZINRBn(this.username, 16), var5, var12 - var13 * 0.55F, var13, ColorUtil.multAlpha(ThemeColors.TEXT_TITLE, var3)
      );
   }

   public static int lMsloqeTKt() {
      int var0 = Category.values().length;
      return 16 + var0 * 28 + (var0 - 1) * 8;
   }

   public void VJlozjvN(int var1) {
      float var2 = this.accentAnimation.getValue();
      AccentManager.setAccentIndex(var1);
      this.animatedAccentTarget = AccentManager.accentIndex();
      this.accentAnimation.animate(var2, this.animatedAccentTarget, 180L, L5kqOPwP6h.EASE_OUT_QUAD);
   }

   public static int WTiOFJx(int var0, int var1) {
      return var0 + 8 + var1 * 36;
   }

   public boolean isChevronRightAt(float var1, float var2) {
      return this.chevronRightButton.contains(var1, var2);
   }

   public void ds0xv0SwxsUN() {
      float var1 = 16.0F;
      float var2 = this.sy(12.0F);
      float var3 = this.px(32.0F);
      float var4 = this.px(12.0F);
      float var5 = var2 + (var3 - var4) / 2.0F;
      float var6 = var4 / 2.0F;
      GuiRenderUtil.rect(this.sx(var1), var5, var4, var4, var6, ThemeColors.TRAFFIC_CLOSE);
      var1 += 22.0F;
      GuiRenderUtil.rect(this.sx(var1), var5, var4, var4, var6, ThemeColors.TRAFFIC_MINIMIZE);
      var1 += 22.0F;
      GuiRenderUtil.rect(this.sx(var1), var5, var4, var4, var6, ThemeColors.TRAFFIC_MAXIMIZE);
      var1 += 20.0F;
      float var7 = var2 + (var3 - this.px(12.0F)) / 2.0F;
      GuiRenderUtil.rect(this.sx(var1), var7, this.px(1.0F), this.px(12.0F), 0.0F, ThemeColors.OUTLINES_LARGE);
      var1 += 9.0F;
      float var8 = 24.0F;
      float var9 = 12.0F + (32.0F - var8) / 2.0F;
      this.searchButton
         .place(this, var1, var9, var8, this.mouseX, this.mouseY)
         .iconSize(16.0F)
         .active(this.activePage == VQqTBtrwqhLuwJ7nGK.SEARCH)
         .render(this.mouseX, this.mouseY);
      var1 += var8 + 8.0F;
      this.chevronLeftButton
         .place(this, var1, var9, var8, this.mouseX, this.mouseY)
         .iconSize(16.0F)
         .enabled(this.state != null && this.state.canGoBack())
         .render(this.mouseX, this.mouseY);
      var1 += var8 + 8.0F;
      this.chevronRightButton
         .place(this, var1, var9, var8, this.mouseX, this.mouseY)
         .iconSize(16.0F)
         .enabled(this.state != null && this.state.canGoForward())
         .render(this.mouseX, this.mouseY);
   }

   public float D4ZpfOcvyH1(int var1) {
      int var2 = 988 - (ACTION_PAGES.length - 1 - var1) * 32;
      return this.sx(var2);
   }

   public void wWGeeAu(float var1, float var2, float var3) {
      GuiRenderUtil.rect(
         var1, var2, this.popupWidth - this.px(24.0F), Math.max(1.0F, this.px(1.0F)), 0.0F, ColorUtil.multAlpha(ThemeColors.OUTLINES_MEDIUM, var3)
      );
   }

   public void r2wPHuXNH() {
      float var1 = this.m6BnHSx7at() - this.px(20.0F);
      this.popupWidth = this.px(185.0F);
      this.popupHeight = this.px(143.0F);
      this.popupX = var1 - this.popupWidth;
      float var2 = this.px(8.0F);
      float var3 = this.sy(0.0F) - this.popupHeight - var2;
      float var4 = this.sy(0.0F) + this.px(56.0F) + var2;
      float var5 = Math.max(0.0F, this.screenHeight - this.popupHeight);
      this.popupY = var3 >= 0.0F ? var3 : Math.min(var4, var5);
   }

   public boolean isProfileAt(float var1, float var2) {
      return var1 >= this.profileX && var1 <= this.profileX + this.profileWidth && var2 >= this.profileY && var2 <= this.profileY + this.profileHeight;
   }

   public boolean handleScroll(float var1, float var2, double var3) {
      if (this.profilePopupOpen && this.pSfvERlkOVsJ(var1, var2) >= 0) {
         int var5 = Math.floorMod(AccentManager.accentIndex() + (var3 > 0.0 ? -1 : 1), AccentManager.accentCount());
         this.VJlozjvN(var5);
         return true;
      } else {
         return false;
      }
   }

   public float NIHd5n() {
      float var1 = this.px(12.0F);
      return this.sx(16.0F) + var1 * 3.0F + this.px(10.0F) * 2.0F + this.px(8.0F) + 1.0F + this.px(8.0F);
   }

   public boolean isSearchAt(float var1, float var2) {
      return this.searchButton.contains(var1, var2);
   }

   public void yAwokpYG() {
      if (this.activePage == VQqTBtrwqhLuwJ7nGK.MODULES) {
         Category[] var1 = Category.values();
         int var2 = v3qKMtfqeM();
         float var3 = Pl8HkPbVc();
         this.glassPanel(this.sx(var2), this.sy(var3), this.px(lMsloqeTKt()), this.px(44.0F), this.px(12.0F), this.px(16.0F), 1.0F);
         float var4 = this.categoryIndicatorAnimation.getValue();
         float var5 = WTiOFJx(var2, 0) + var4 * 36.0F;
         float var6 = var3 + 8.0F;
         this.rect(var5, var6, 28.0F, 28.0F, ThemeColors.OUTLINES_MEDIUM, 8.0F);
         this.outline(var5, var6, 28.0F, 28.0F, ThemeColors.OUTLINES_MEDIUM, 8.0F, 0.5F);

         for (int var7 = 0; var7 < var1.length; var7++) {
            String var8 = var1[var7].icon();
            if (var8 != null && !var8.isEmpty()) {
               int var9 = WTiOFJx(var2, var7);
               float var10 = GuiRenderUtil.textWidth(FontFamily.MAINMENUSCREEN, var8, this.px(14.0F)) / Math.max(0.001F, this.scale);
               float var11 = var9 + (28.0F - var10) / 2.0F;
               float var12 = this.centeredTextY(var6 + 14.0F, 14.0F);
               this.text(var11, var12, 14.0F, var8, ThemeColors.ICON, 1.0F, FontFamily.MAINMENUSCREEN);
            }
         }
      }
   }

   public static int v3qKMtfqeM() {
      return (1024 - lMsloqeTKt()) / 2;
   }

   public float RZfxYuRmYn() {
      return this.popupY + this.px(52.0F) + Math.max(1.0F, this.px(1.0F)) + this.px(56.0F) + Math.max(1.0F, this.px(1.0F)) + this.px(8.0F);
   }

   public int pSfvERlkOVsJ(float var1, float var2) {
      if (!this.isProfilePopupAt(var1, var2)) {
         return -1;
      }

      float var3 = this.px(12.0F);
      float var4 = this.px(4.0F);
      float var5 = var3 * AccentManager.accentCount() + var4 * (AccentManager.accentCount() - 1);
      float var6 = this.popupX + (this.popupWidth - var5) / 2.0F;
      float var7 = this.RZfxYuRmYn();

      for (int var8 = 0; var8 < AccentManager.accentCount(); var8++) {
         float var9 = var6 + var8 * (var3 + var4);
         if (var1 >= var9 && var1 <= var9 + var3 && var2 >= var7 && var2 <= var7 + var3) {
            return var8;
         }
      }

      return -1;
   }

   public void wuv2JS() {
      String var1 = lwKMOZINRBn(this.username, 16);
      boolean var2 = this.isProfileAt(this.mouseX, this.mouseY);
      int var3 = this.profilePopupOpen ? ThemeColors.SURFACE_ACTIVE : (var2 ? ThemeColors.SURFACE_HOVER : ThemeColors.CARD);
      GuiRenderUtil.rect(this.profileX, this.profileY, this.profileWidth, this.profileHeight, this.px(12.0F), ColorUtil.multAlpha(var3, 1.0F));
      GuiRenderUtil.outline(
         this.profileX,
         this.profileY,
         this.profileWidth,
         this.profileHeight,
         this.px(12.0F),
         Math.max(0.5F, this.px(0.5F)),
         ColorUtil.multAlpha(!var2 && !this.profilePopupOpen ? ThemeColors.OUTLINES_SMALL : AccentManager.getAccent(), 0.6F)
      );
      float var4 = this.px(20.0F);
      float var5 = this.profileY + (this.profileHeight - var4) / 2.0F;
      float var6 = this.profileX + this.px(8.0F);
      GuiRenderUtil.rect(var6, var5, var4, var4, this.px(var4 * 0.5F), ColorUtil.rgba(35, 38, 46, 255));
      GuiRenderUtil.image(this.cx9tS1hgf9TX("clickguinew/menu/header/dev.png", var4), var6, var5, var4, var4, 0.0F, ColorUtil.WHITE);
      float var7 = this.px(6.0F);
      float var8 = var6 + var4 - var7 * 0.8F;
      float var9 = var5 + var4 - var7 * 0.8F;
      GuiRenderUtil.rect(var8, var9, var7, var7, this.px(var7 * 0.5F), ColorUtil.rgba(90, 210, 130, 255));
      float var10 = this.px(12.0F);
      float var11 = this.profileY + this.profileHeight / 2.0F - var10 * 0.5F;
      GuiRenderUtil.text(FontFamily.SF_PRO_SEMIBOLD, var1, var6 + var4 + this.px(8.0F), var11, var10, ThemeColors.TEXT_TITLE);
   }

   public void rLXSgEGs(float var1, float var2, String var3, String var4, float var5) {
      float var6 = this.px(10.0F);
      float var7 = var2 + this.px(16.0F) / 2.0F - var6 * 0.55F;
      GuiRenderUtil.text(FontFamily.SF_PRO_MEDIUM, var3, var1, var7, var6, ColorUtil.multAlpha(ThemeColors.TEXT_TEXT, var5));
      float var8 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, var4, var6);
      GuiRenderUtil.text(
         FontFamily.SF_PRO_MEDIUM, var4, this.popupX + this.popupWidth - this.px(12.0F) - var8, var7, var6, ColorUtil.multAlpha(ThemeColors.SECONDARY, var5)
      );
   }

   public float MYhmUm() {
      return this.xFVLnJrHUZ4O() + this.px(4.0F);
   }

   public void LR0YES(float var1) {
      float var2 = var1;
      float var3 = -6.0F * (1.0F - var1);
      float var4 = this.popupY + var3;
      this.glassPanel(this.popupX, var4, this.popupWidth, this.popupHeight, this.px(16.0F), this.px(12.0F), var2);
      float var5 = this.popupX + this.px(12.0F);
      float var6 = var4 + this.px(12.0F);
      this.ZxEstUxul(var5, var6, var2);
      var6 += this.px(32.0F) + this.px(8.0F);
      this.wWGeeAu(var5, var6, var2);
      var6 += Math.max(1.0F, this.px(1.0F)) + this.px(8.0F);
      this.rLXSgEGs(var5, var6, "Username", lwKMOZINRBn(this.username, 12), var2);
      var6 += this.px(16.0F) + this.px(8.0F);
      this.rLXSgEGs(var5, var6, "Status", "Active", var2);
      var6 += this.px(16.0F) + this.px(8.0F);
      this.wWGeeAu(var5, var6, var2);
      var6 += Math.max(1.0F, this.px(1.0F)) + this.px(8.0F);
      this.LcpmXZrU(var6, var2);
   }

   public VQqTBtrwqhLuwJ7nGK pageAt(float var1, float var2) {
      float var3 = this.px(24.0F);
      float var4 = this.xFVLnJrHUZ4O();
      if (!(var2 < var4) && !(var2 > var4 + var3)) {
         for (int var5 = 0; var5 < ACTION_PAGES.length; var5++) {
            float var6 = this.D4ZpfOcvyH1(var5);
            if (var1 >= var6 && var1 <= var6 + var3) {
               return ACTION_PAGES[var5];
            }
         }

         return VQqTBtrwqhLuwJ7nGK.MODULES;
      } else {
         return VQqTBtrwqhLuwJ7nGK.MODULES;
      }
   }

   public void fONxwTbO() {
      if (this.state != null) {
         float var1 = CntHVdm(this.state.selectedCategory());
         if (!(Math.abs(var1 - this.animatedCategoryTarget) < 0.001F)) {
            float var2 = this.categoryIndicatorAnimation.getValue();
            this.animatedCategoryTarget = var1;
            this.categoryIndicatorAnimation.animate(var2, var1, 180L, L5kqOPwP6h.EASE_OUT_QUAD);
         }
      }
   }

   public Category kDfLeGTztO(float var1, float var2) {
      if (this.activePage == VQqTBtrwqhLuwJ7nGK.MODULES && this.state != null) {
         int var3 = v3qKMtfqeM();
         float var4 = Pl8HkPbVc() + 8.0F;
         Category[] var5 = Category.values();

         for (int var6 = 0; var6 < var5.length; var6++) {
            int var7 = WTiOFJx(var3, var6);
            if (var1 >= this.sx(var7) && var1 <= this.sx(var7 + 28) && var2 >= this.sy(var4) && var2 <= this.sy(var4 + 28.0F)) {
               return var5[var6];
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static float CntHVdm(Category var0) {
      Category[] var1 = Category.values();

      for (int var2 = 0; var2 < var1.length; var2++) {
         if (var1[var2] == var0) {
            return var2;
         }
      }

      return 0.0F;
   }

   public boolean isProfilePopupAt(float var1, float var2) {
      return this.profilePopupOpen
         && var1 >= this.popupX
         && var1 <= this.popupX + this.popupWidth
         && var2 >= this.popupY
         && var2 <= this.popupY + this.popupHeight;
   }

   public void BWCEPgN() {
      this.profilePopupOpen = true;
      this.profilePopupAnimation.animate(0.0F, 1.0F, 150L, L5kqOPwP6h.EASE_OUT_QUAD);
   }

   public float m6BnHSx7at() {
      return this.D4ZpfOcvyH1(0) - this.px(8.0F) - 1.0F;
   }

   public boolean isChevronLeftAt(float var1, float var2) {
      return this.chevronLeftButton.contains(var1, var2);
   }

   public void qdhjfgUj() {
      GuiRenderUtil.rect(this.m6BnHSx7at(), this.sy(22.0F), this.px(1.0F), this.px(12.0F), 0.0F, ThemeColors.SEPARATOR);
      float var1 = this.px(16.0F);

      for (int var2 = 0; var2 < ACTION_PAGES.length; var2++) {
         boolean var3 = this.activePage == ACTION_PAGES[var2];
         String var4 = this.cx9tS1hgf9TX(ACTION_TEXTURES[var2], var1);
         if (var4 != null) {
            int var5 = var3 ? ColorUtil.WHITE : ThemeColors.ICON;
            GuiRenderUtil.image(var4, this.WqpuyM(var2), this.MYhmUm(), var1, var1, 0.0F, var5);
         }
      }
   }

   public void PoGJqzFYMt() {
      if (this.profilePopupOpen) {
         this.profilePopupAnimation.animate(this.profilePopupAnimation.getValue(), 0.0F, 120L, L5kqOPwP6h.EASE_OUT_QUAD);
      }

      this.profilePopupOpen = false;
   }

   public void LcpmXZrU(float var1, float var2) {
      float var3 = this.px(12.0F);
      float var4 = this.px(4.0F);
      float var5 = var3 * AccentManager.accentCount() + var4 * (AccentManager.accentCount() - 1);
      float var6 = this.popupX + (this.popupWidth - var5) / 2.0F;

      for (int var7 = 0; var7 < AccentManager.accentCount(); var7++) {
         float var8 = var6 + var7 * (var3 + var4);
         GuiRenderUtil.rect(var8, var1, var3, var3, this.px(4.0F), ColorUtil.multAlpha(AccentManager.accent(var7), var2));
      }

      float var9 = var6 + this.accentAnimation.getValue() * (var3 + var4);
      GuiRenderUtil.outline(
         var9 - Math.max(1.0F, this.px(1.0F)),
         var1 - Math.max(1.0F, this.px(1.0F)),
         var3 + Math.max(2.0F, this.px(2.0F)),
         var3 + Math.max(2.0F, this.px(2.0F)),
         this.px(5.0F),
         Math.max(0.5F, this.px(1.0F)),
         ColorUtil.multAlpha(ColorUtil.WHITE, var2)
      );
   }

   public float WqpuyM(int var1) {
      float var2 = this.px(24.0F);
      float var3 = this.px(16.0F);
      return this.D4ZpfOcvyH1(var1) + (var2 - var3) / 2.0F;
   }

   public static String lwKMOZINRBn(String var0, int var1) {
      if (var0 == null) {
         return "";
      } else {
         return var0.length() <= var1 ? var0 : var0.substring(0, var1 - 1) + "…";
      }
   }

   public void Jr0N6a() {
      int var1 = AccentManager.accentIndex();
      if (var1 != this.animatedAccentTarget) {
         float var2 = this.accentAnimation.getValue();
         this.animatedAccentTarget = var1;
         this.accentAnimation.animate(var2, var1, 180L, L5kqOPwP6h.EASE_OUT_QUAD);
      }
   }

   public boolean handleMouseButton(float var1, float var2, int var3) {
      if (this.activePage == VQqTBtrwqhLuwJ7nGK.MODULES && this.state != null && var3 == 0) {
         Category var4 = this.kDfLeGTztO(var1, var2);
         if (var4 != null) {
            if (var4 != this.state.selectedCategory()) {
               float var8 = this.categoryIndicatorAnimation.getValue();
               this.state.setSelectedCategory(var4);
               this.animatedCategoryTarget = CntHVdm(var4);
               this.categoryIndicatorAnimation.animate(var8, this.animatedCategoryTarget, 180L, L5kqOPwP6h.EASE_OUT_QUAD);
            }

            return true;
         }
      }

      boolean var7 = this.isProfileAt(var1, var2);
      boolean var5 = this.isProfilePopupAt(var1, var2);
      if (var3 == 0) {
         if (var7) {
            if (this.profilePopupOpen) {
               this.PoGJqzFYMt();
            } else {
               this.BWCEPgN();
            }

            return true;
         } else {
            if (!this.profilePopupOpen) {
               return false;
            }

            if (var5) {
               int var6 = this.pSfvERlkOVsJ(var1, var2);
               if (var6 >= 0) {
                  this.VJlozjvN(var6);
               }

               return true;
            } else {
               this.PoGJqzFYMt();
               return false;
            }
         }
      } else {
         return var7 || var5;
      }
   }

   public static float Pl8HkPbVc() {
      return 6.0F;
   }

   public float xFVLnJrHUZ4O() {
      return this.sy(12.0F) + (this.px(32.0F) - this.px(24.0F)) / 2.0F;
   }

   public void render(float var1, float var2) {
      this.ds0xv0SwxsUN();
      this.yAwokpYG();
      this.wuv2JS();
      this.qdhjfgUj();
      GuiRenderUtil.rect(this.sx(0.0F), this.sy(55.0F), this.px(this.width()), this.px(1.0F), 0.0F, ThemeColors.DIVIDER_HEADER);
      float var3 = this.profilePopupAnimation.getValue();
      if (var3 > 0.001F) {
         this.LR0YES(var3);
      }
   }

   public void place(r7DHQIEpDxNakpKZ var1, bFutm7QPJaeThOWev var2, int var3, int var4, int var5) {
      this.attach(var1, 0.0F, 0.0F, var1.width(), 56.0F);
      this.state = var2;
      this.mouseX = var3;
      this.mouseY = var4;
      this.activePage = var2.page();
      this.focusedAction = var2.focusedHeaderAction();
      this.username = MinecraftClient.getInstance().getSession().getUsername();
      this.screenHeight = var5;
      this.NzPBxtin();
      this.r2wPHuXNH();
      this.Jr0N6a();
      this.fONxwTbO();
   }
}
