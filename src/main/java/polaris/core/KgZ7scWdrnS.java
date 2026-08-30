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
import java.util.Locale;
import java.util.Map;

@dtp3NYrM8Z
@nGBvL
@SRt3sbY
@esYAbDw
@VaQXV
public final class KgZ7scWdrnS extends KegLeDw92puhRVbx {
   public final rVPhvpaDibGQ resetButton;
   public int blurMode;
   public boolean sound;
   public final HPkqEGBOZT accentAnimation;
   public final List<duvSZjWXg0pSGYD> popups;
   public float scrollY;
   public boolean reduceShadows;
   public final duvSZjWXg0pSGYD languagePopup;
   public static final int CONTENT_BOTTOM = 628;
   public static final int TOP_DROPDOWN_Y = 104;
   public final duvSZjWXg0pSGYD cornersPopup;
   public final List<r7DHQIEpDxNakpKZ> children = new ArrayList<>();
   public static final int ACCENT_SWATCH_Y = 256;
   public final UVidinZSMAYE7hXK uiScaleSlider;
   private static final String[] BLUR_MODES = new String[]{
      "No blur", "Soft blur", "Strong blur"
   };
   public final duvSZjWXg0pSGYD blurPopup;
   public final dIG1YuuDeak1jT soundToggle;
   public final dIG1YuuDeak1jT cacheUiToggle;
   public static final int ACCENT_SWATCH_COUNT = 10;
   public static final int ACCENT_SWATCH_GAP = 4;
   public final dIG1YuuDeak1jT reduceShadowsToggle;
   public static final int ACCENT_SWATCH_STEP = 22;
   public static final int TOP_DROPDOWN_RIGHT = 960;
   public final duvSZjWXg0pSGYD backgroundPopup;
   public static final int RESET_ICON_SIZE = 16;
   public float backgroundDimValue;
   public static final int ACCENT_SWATCH_RIGHT = 488;
   public final dIG1YuuDeak1jT lowPerformanceToggle;
   public static final int BACKGROUND_ROW_Y = 405;
   public float pendingUiScaleValue;
   public boolean lowPerformance;
   private static final String[] BACKGROUND_MODES = WWaMqo3gsU6pBaXFr.labels();
   public static final int RESET_BUTTON_SIZE = 24;
   public int roundedMode;
   public static final int ACCENT_SWATCH_SIZE = 18;
   private static final String[] LANGUAGE_MODES = FNCIkUsOoja9mRLY2.canonicalNames();
   public float themeValue;
   public static final int RESET_PADDING = 4;
   public static final int ACCENT_SWATCH_WIDTH = 216;
   public boolean cacheUi;
   public int languageMode;
   public static final int RESET_BUTTON_X = 968;
   public final UVidinZSMAYE7hXK backgroundDimSlider;
   public static final int RESET_BUTTON_Y = 110;
   public final Map<String, HlZ4tQfWYOT> descriptionLabels = new HashMap<>();
   public final BTdsrF50wI languageDropdown;
   public final yieVMzgF77FtF8m scroll;
   public final BTdsrF50wI blurModeDropdown;
   public final BTdsrF50wI roundedModeDropdown;
   public final UVidinZSMAYE7hXK themeSlider = new UVidinZSMAYE7hXK(() -> this.themeValue, var1x -> {
      this.themeValue = var1x;
      this.hMjAeOHsnCYf();
   }, ThemeColors.OUTLINES_SMALL, AccentManager.getAccent(), ColorUtil.WHITE);
   public final BTdsrF50wI backgroundDropdown;
   private static final String[] CORNER_MODES = new String[]{
      "Small", "Medium", "Large"
   };
   public static final int ACCENT_SWATCH_X = 272;
   public int backgroundMode;
   public int animatedAccentTarget;
   public static final int CONTENT_TOP = 200;

   public KgZ7scWdrnS() {
      this.uiScaleSlider = new UVidinZSMAYE7hXK(
            () -> this.pendingUiScaleValue,
            var1x -> this.pendingUiScaleValue = var1x,
            ThemeColors.OUTLINES_SMALL,
            AccentManager.getAccent(),
            ColorUtil.WHITE
         )
         .step(0.006666667F)
         .onRelease(this::OrYSfyubvf);
      this.backgroundDimSlider = new UVidinZSMAYE7hXK(() -> this.backgroundDimValue, var1x -> {
         this.backgroundDimValue = var1x;
         odZeQeeuYS5s.setBackgroundDim(var1x);
      }, ThemeColors.OUTLINES_SMALL, AccentManager.getAccent(), ColorUtil.WHITE);
      this.lowPerformanceToggle = new dIG1YuuDeak1jT(() -> this.lowPerformance, () -> {
         this.lowPerformance = !this.lowPerformance;
         odZeQeeuYS5s.setLowPerformance(this.lowPerformance);
      }, SZfjzdrDeTfpfA.CIRCLE, ThemeColors.CONTROL, AccentManager.getAccent());
      this.reduceShadowsToggle = new dIG1YuuDeak1jT(() -> this.reduceShadows, () -> {
         this.reduceShadows = !this.reduceShadows;
         odZeQeeuYS5s.setReduceShadows(this.reduceShadows);
      }, SZfjzdrDeTfpfA.CIRCLE, ThemeColors.CONTROL, AccentManager.getAccent());
      this.cacheUiToggle = new dIG1YuuDeak1jT(() -> this.cacheUi, () -> {
         this.cacheUi = !this.cacheUi;
         odZeQeeuYS5s.setCacheUi(this.cacheUi);
         if (!this.cacheUi) {
            QJfrKsqUBj.invalidate();
         }
      }, SZfjzdrDeTfpfA.CIRCLE, ThemeColors.CONTROL, AccentManager.getAccent());
      this.soundToggle = new dIG1YuuDeak1jT(() -> this.sound, () -> {
         this.sound = !this.sound;
         odZeQeeuYS5s.setSound(this.sound);
      }, SZfjzdrDeTfpfA.CIRCLE, ThemeColors.CONTROL, AccentManager.getAccent());
      this.languageDropdown = new BTdsrF50wI(() -> RYKMgff4LlJgokK.option(LANGUAGE_MODES[this.languageMode]));
      this.blurModeDropdown = new BTdsrF50wI(() -> RYKMgff4LlJgokK.option(BLUR_MODES[this.blurMode]));
      this.roundedModeDropdown = new BTdsrF50wI(() -> RYKMgff4LlJgokK.option(CORNER_MODES[this.roundedMode]));
      this.backgroundDropdown = new BTdsrF50wI(() -> RYKMgff4LlJgokK.option(BACKGROUND_MODES[this.backgroundMode]));
      this.languagePopup = new duvSZjWXg0pSGYD(() -> LANGUAGE_MODES, () -> this.languageMode, var1x -> {
         this.languageMode = var1x;
         FNCIkUsOoja9mRLY2.setCurrent(FNCIkUsOoja9mRLY2.byIndex(var1x));
      });
      this.blurPopup = new duvSZjWXg0pSGYD(() -> BLUR_MODES, () -> this.blurMode, var1x -> {
         this.blurMode = var1x;
         odZeQeeuYS5s.setBlurMode(var1x);
      });
      this.cornersPopup = new duvSZjWXg0pSGYD(() -> CORNER_MODES, () -> this.roundedMode, var1x -> {
         this.roundedMode = var1x;
         this.Q9rHeaX4Xt();
      });
      this.backgroundPopup = new duvSZjWXg0pSGYD(() -> BACKGROUND_MODES, () -> this.backgroundMode, var1x -> {
         this.backgroundMode = var1x;
         odZeQeeuYS5s.setBackground(WWaMqo3gsU6pBaXFr.byIndex(var1x));
      });
      this.popups = List.of(this.languagePopup, this.blurPopup, this.cornersPopup, this.backgroundPopup);
      this.resetButton = new rVPhvpaDibGQ("icons/menu/new/progress.png", 16.0F, this::VYuV5WXTAs).tint(ThemeColors.SECONDARY, ThemeColors.TEXT_TITLE);
      this.themeValue = fxR1msAm9BAe7.getFloat("themeValue", 0.38F);
      this.pendingUiScaleValue = 0.33333334F;
      this.backgroundDimValue = adbcfsmAJW2(
         fxR1msAm9BAe7.getFloat(
            "backgroundDim", fxR1msAm9BAe7.getFloat("blurStrength", 0.35F)
         )
      );
      this.lowPerformance = fxR1msAm9BAe7.getBoolean("lowPerformance", true);
      this.reduceShadows = fxR1msAm9BAe7.getBoolean("reduceShadows", false);
      this.cacheUi = fxR1msAm9BAe7.getBoolean("cacheUi", true);
      this.sound = fxR1msAm9BAe7.getBoolean("sound", true);
      this.blurMode = zT6Vtpnc(fxR1msAm9BAe7.getInt("blurMode", 1), 0, BLUR_MODES.length - 1);
      this.languageMode = FNCIkUsOoja9mRLY2.current().ordinal();
      this.roundedMode = zT6Vtpnc(fxR1msAm9BAe7.getInt("roundedMode", 1), 0, yXBXUwHI5TtcnlrDJ.PANEL_RADII.length - 1);
      this.backgroundMode = zT6Vtpnc(fxR1msAm9BAe7.getInt("backgroundMode", 0), 0, BACKGROUND_MODES.length - 1);
      this.accentAnimation = new HPkqEGBOZT(0.0F, 0.0F, 180L, L5kqOPwP6h.EASE_OUT_QUAD);
      this.scroll = new yieVMzgF77FtF8m();
      this.children.add(this.themeSlider);
      this.children.add(this.uiScaleSlider);
      this.children.add(this.backgroundDimSlider);
      this.children.add(this.lowPerformanceToggle);
      this.children.add(this.reduceShadowsToggle);
      this.children.add(this.cacheUiToggle);
      this.children.add(this.soundToggle);
      AccentManager.syncAccentIndexFromClient();
      odZeQeeuYS5s.setBlurMode(this.blurMode);
      odZeQeeuYS5s.setBackground(WWaMqo3gsU6pBaXFr.byIndex(this.backgroundMode));
      odZeQeeuYS5s.setBackgroundDim(this.backgroundDimValue);
      odZeQeeuYS5s.setLowPerformance(this.lowPerformance);
      odZeQeeuYS5s.setReduceShadows(this.reduceShadows);
      odZeQeeuYS5s.setCacheUi(this.cacheUi);
      odZeQeeuYS5s.setSound(this.sound);
      if (!this.cacheUi) {
         QJfrKsqUBj.invalidate();
      }

      try {
         mxTJbLZB2KW var1 = mxTJbLZB2KW.get();
         if (var1 != null && var1.active() != null) {
            this.themeValue = Math.max(0.0F, Math.min(1.0F, var1.active().blurRadius / 60.0F));
         }
      } catch (Throwable var2) {
      }

      this.animatedAccentTarget = AccentManager.accentIndex();
      this.accentAnimation.animate(this.animatedAccentTarget, this.animatedAccentTarget, 0L, L5kqOPwP6h.EASE_OUT_QUAD);
   }

   @Override
   public boolean handleMouseButton(int var1, int var2, int var3) {
      boolean var4 = this.EDsApnIWat(var1, var2, var3);
      if (var4) {
         this.WRXjGXre();
      }

      return var4;
   }

   public static int WwWZkkz(int var0, int var1, int var2, int var3) {
      return Math.round((var0 + var1 + var2) / 2.0F + (var3 - var1) / 4.0F);
   }

   public void nvbzHT(int var1, int var2, String var3) {
      this.text(var1, this.eKAXKfd(var2), 12.0F, RYKMgff4LlJgokK.ui(var3), ThemeColors.TEXT_GHOST, this.progress, FontFamily.SF_PRO_REGULAR);
   }

   public void hBPqvfhute(zLGyB5dRfWDr9WXk var1, int var2, int var3) {
      var1.place(this, var2 - 112, var3, 112, 24).style(dUjw1zGo8EOQHgTKdg.VALUE).alpha(this.progress);
   }

   public void Ii7RWPDLe(int var1, int var2, int var3, String var4, String var5, int var6, boolean var7) {
      float var8 = 14.0F;
      float var9 = 12.0F;
      float var10 = 4.0F;
      float var11 = this.progress * (var7 ? 1.0F : 0.45F);
      float var12 = var8 + var10 + var9;
      float var13 = this.eKAXKfd(var2) + (var3 - var12) / 2.0F;
      this.text(var1, var13, var8, RYKMgff4LlJgokK.ui(var4), var7 ? ThemeColors.TEXT_TEXT : ThemeColors.TEXT_GHOST, var11, FontFamily.SF_PRO_MEDIUM);
      float var14 = var13 + var8 + var10;
      HlZ4tQfWYOT var15 = this.descriptionLabels.computeIfAbsent(var4 + "\u0000" + var5, var1x -> new HlZ4tQfWYOT(() -> RYKMgff4LlJgokK.ui(var5)));
      var15.place(this, var1, var14, Math.max(0, var6 - var1), var9, this.mouseX, this.mouseY)
         .style(var9, FontFamily.SF_PRO_REGULAR, var7 ? ThemeColors.SECONDARY : ThemeColors.TEXT_GHOST, var11)
         .render(this.mouseX, this.mouseY);
   }

   public void OrYSfyubvf() {
      if (this.state != null) {
         this.state.setUiScaleValue(this.pendingUiScaleValue);
      }
   }

   @Override
   public void handleScroll(int var1, int var2, double var3) {
      if (this.hit(var1, var2, 272.0F, this.eKAXKfd(256) - 6, 216.0F, 32.0F)) {
         int var5 = Math.floorMod(AccentManager.accentIndex() + (var3 > 0.0 ? -1 : 1), AccentManager.accentCount());
         this.VSkUKZxBs(var5);
         this.WRXjGXre();
      } else {
         if (this.contentContains(var1, var2)) {
            this.blurPopup.close();
            this.cornersPopup.close();
            this.backgroundPopup.close();
            this.languagePopup.close();
            this.scroll.scroll(var3, this.Mih7hUrG());
         }
      }
   }

   public int eKAXKfd(int var1) {
      return var1 >= 200 ? var1 - Math.round(this.scrollY) : var1;
   }

   public void VYuV5WXTAs() {
      this.VSkUKZxBs(0);
      this.themeValue = 0.38F;
      this.hMjAeOHsnCYf();
      this.pendingUiScaleValue = 0.33333334F;
      this.OrYSfyubvf();
      this.backgroundDimValue = 0.35F;
      odZeQeeuYS5s.setBackgroundDim(this.backgroundDimValue);
      this.lowPerformance = true;
      odZeQeeuYS5s.setLowPerformance(this.lowPerformance);
      this.reduceShadows = false;
      odZeQeeuYS5s.setReduceShadows(this.reduceShadows);
      this.cacheUi = true;
      odZeQeeuYS5s.setCacheUi(this.cacheUi);
      this.sound = true;
      odZeQeeuYS5s.setSound(this.sound);
      this.blurMode = 1;
      odZeQeeuYS5s.setBlurMode(this.blurMode);
      this.roundedMode = 1;
      this.Q9rHeaX4Xt();
      this.backgroundMode = 0;
      odZeQeeuYS5s.setBackground(WWaMqo3gsU6pBaXFr.NONE);
      this.languageMode = 0;
      FNCIkUsOoja9mRLY2.setCurrent(FNCIkUsOoja9mRLY2.ENGLISH);
   }

   public int Mih7hUrG() {
      float var1 = this.designY(this.y + this.height());
      return Math.max(0, Math.round(628.0F - var1));
   }

   public boolean k9NMIXmdi() {
      return WWaMqo3gsU6pBaXFr.byIndex(this.backgroundMode).isAnimated();
   }

   public static int vttZviMef(int var0, int var1, int var2) {
      return var0 + Math.round((var1 - var2) / 2.0F);
   }

   public void hMjAeOHsnCYf() {
      try {
         mxTJbLZB2KW var1 = mxTJbLZB2KW.get();
         if (var1 == null || var1.active() == null) {
            return;
         }

         float var2 = this.themeValue * 60.0F;
         var1.setActive(var1.active().withBlurRadius(var2));
      } catch (Throwable var3) {
      }
   }

   @Override
   public void render(float var1, float var2) {
      if (!(this.progress <= 0.001F)) {
         this.pageHeader(
            "Settings",
            "Customize your cheat client to meet your needs with just one click."
         );
         this.resetButton.render(var1, var2);
         this.languageDropdown.render(var1, var2);
         GuiRenderUtil.pushScissor(null, this.sx(0.0F), this.sy(200.0F), this.px(this.width()), this.px(this.height() - 200.0F));
         this.cvtSMXCe(var1, var2);
         GuiRenderUtil.popScissor(null);

         for (duvSZjWXg0pSGYD var4 : this.popups) {
            var4.render(var1, var2);
         }
      }
   }

   @Override
   public void drag(int var1, int var2) {
      this.themeSlider.drag(var1);
      this.uiScaleSlider.drag(var1);
      this.backgroundDimSlider.drag(var1);
   }

   public void ZTShFEsk9(int var1, int var2) {
      this.rect(var1, this.eKAXKfd(var2), 456.0F, 1.0F, ThemeColors.OUTLINES_SMALL, 0.0F, this.progress);
   }

   public static float adbcfsmAJW2(float var0) {
      return Math.max(0.0F, Math.min(1.0F, var0));
   }

   public void cvtSMXCe(float var1, float var2) {
      this.nvbzHT(32, 214, "Theme Editor");
      this.nvbzHT(536, 214, "Interface");
      this.ihASTQ6L(16, 234, 488, 171);
      this.ihASTQ6L(520, 234, 488, 279);
      this.nvbzHT(32, 423, "Performance");
      this.ihASTQ6L(16, 442, 488, 174);
      this.nvbzHT(536, 528, "Controls");
      this.ihASTQ6L(520, 546, 488, 74);
      this.RNblxSHwHR(
         32,
         246,
         39,
         "Client Color",
         "Adjust the main accent color of the interface.",
         260
      );

      for (int var3 = 0; var3 < AccentManager.accentCount(); var3++) {
         int var4 = 272 + var3 * 22;
         this.rect(var4, this.eKAXKfd(256), 18.0F, 18.0F, AccentManager.accent(var3), 6.0F, this.progress);
         this.outline(var4, this.eKAXKfd(256), 18.0F, 18.0F, ThemeColors.OUTLINES_SMALL, 6.0F, 0.5F, this.progress);
      }

      this.ZTShFEsk9(32, WwWZkkz(246, 39, 297, 42));
      this.RNblxSHwHR(
         32,
         297,
         42,
         "Theme Variable",
         "Fine-tune specific theme settings or scaling.",
         330
      );
      this.textRight(
         355.0F,
         this.centeredTextY(this.eKAXKfd(309) + 8.0F, 12.0F),
         12.0F,
         String.format(Locale.ROOT, "%.1f", this.themeValue),
         ThemeColors.SECONDARY,
         this.progress,
         FontFamily.SF_PRO_MEDIUM
      );
      this.RNblxSHwHR(
         32,
         454,
         42,
         "Low Performance Mode",
         "Optimize UI rendering to increase FPS.",
         458
      );
      this.ZTShFEsk9(32, WwWZkkz(454, 42, 508, 42));
      this.RNblxSHwHR(
         32,
         508,
         42,
         "Reduce Shadows",
         "Disable interface shadow effects to save resources.",
         458
      );
      this.ZTShFEsk9(32, WwWZkkz(508, 42, 562, 42));
      this.RNblxSHwHR(
         32,
         562,
         42,
         "Cache UI",
         "Keep layout elements in memory to reduce stutters.",
         458
      );
      this.RNblxSHwHR(
         536, 246, 39, "UI Scale", "Change the overall size of the client menus.", 810
      );
      this.textRight(
         859.0F,
         this.centeredTextY(this.eKAXKfd(256) + 8.0F, 12.0F),
         12.0F,
         String.format(Locale.ROOT, "%.0f%%", this.pendingUiScaleValue * 150.0F + 50.0F),
         ThemeColors.SECONDARY,
         this.progress,
         FontFamily.SF_PRO_MEDIUM
      );
      this.ZTShFEsk9(536, WwWZkkz(246, 39, 297, 42));
      this.RNblxSHwHR(
         536,
         297,
         42,
         "Glass Blur",
         "Controls blur inside frosted glass cards and popups.",
         this.AUakRXvpD() - 12
      );
      this.ZTShFEsk9(536, WwWZkkz(297, 42, 351, 42));
      boolean var8 = this.k9NMIXmdi();
      this.Ii7RWPDLe(
         536,
         351,
         42,
         "Background Dimming",
         var8
            ? "Darken the animated menu background."
            : "Select a Menu Background to enable.",
         800,
         var8
      );
      this.textRight(
         859.0F,
         this.centeredTextY(this.eKAXKfd(363) + 8.0F, 12.0F),
         12.0F,
         var8
            ? String.format(Locale.ROOT, "%.0f%%", this.backgroundDimValue * 100.0F)
            : RYKMgff4LlJgokK.option("Off"),
         var8 ? ThemeColors.SECONDARY : ThemeColors.TEXT_GHOST,
         this.progress,
         var8 ? FontFamily.SF_PRO_MEDIUM : FontFamily.SF_PRO_REGULAR
      );
      this.ZTShFEsk9(536, WwWZkkz(351, 42, 405, 42));
      this.RNblxSHwHR(
         536,
         405,
         42,
         "Menu Background",
         "Animated shader behind the menu content.",
         868
      );
      this.ZTShFEsk9(536, WwWZkkz(405, 42, 459, 42));
      this.RNblxSHwHR(
         536,
         459,
         42,
         "Rounded Corners",
         "Select the corner smoothness for menu elements.",
         868
      );
      this.RNblxSHwHR(
         536,
         562,
         42,
         "Toggle Sound",
         "Enable or disable audio feedback for clicks.",
         962
      );

      for (r7DHQIEpDxNakpKZ var5 : this.children) {
         if (var5 instanceof dIG1YuuDeak1jT var6) {
            var6.render(var1, var2);
         } else if (var5 instanceof UVidinZSMAYE7hXK var7) {
            var7.render(var1, var2);
         }
      }

      this.blurModeDropdown.render(var1, var2);
      this.roundedModeDropdown.render(var1, var2);
      this.backgroundDropdown.render(var1, var2);
      float var10 = 272.0F + this.accentAnimation.getValue() * 22.0F;
      this.outline(var10 - 1.5F, this.eKAXKfd(256) - 1.5F, 21.0F, 21.0F, ColorUtil.WHITE, 7.0F, 2.0F, this.progress);
   }

   public int AUakRXvpD() {
      return 992 - Math.round(zLGyB5dRfWDr9WXk.pillWidth(this, RYKMgff4LlJgokK.option(BLUR_MODES[this.blurMode])));
   }

   @Override
   public void onLayout() {
      if (!this.uiScaleSlider.isDragging()) {
         this.pendingUiScaleValue = this.state.uiScaleValue();
      }

      this.scrollY = this.scroll.update(this.Mih7hUrG());
      this.NZG3UVpKs();
   }

   public void VSkUKZxBs(int var1) {
      float var2 = this.accentAnimation.getValue();
      AccentManager.setAccentIndex(var1);
      this.animatedAccentTarget = AccentManager.accentIndex();
      this.accentAnimation.animate(var2, this.animatedAccentTarget, 180L, L5kqOPwP6h.EASE_OUT_QUAD);
   }

   public void RNblxSHwHR(int var1, int var2, int var3, String var4, String var5, int var6) {
      this.Ii7RWPDLe(var1, var2, var3, var4, var5, var6, true);
   }

   @Override
   public void releasePointer() {
      boolean var1 = this.themeSlider.isDragging() || this.uiScaleSlider.isDragging() || this.backgroundDimSlider.isDragging();
      this.themeSlider.releasePointer();
      this.uiScaleSlider.releasePointer();
      this.backgroundDimSlider.releasePointer();
      if (var1) {
         this.WRXjGXre();
      }
   }

   public void ihASTQ6L(int var1, int var2, int var3, int var4) {
      this.rect(var1, this.eKAXKfd(var2), var3, var4, ThemeColors.BACKGROUND_SURFACE_S, 8.0F, this.progress);
      this.outline(var1, this.eKAXKfd(var2), var3, var4, ThemeColors.OUTLINES_SMALL, 8.0F, 0.5F, this.progress);
   }

   public void Q9rHeaX4Xt() {
      if (this.state != null) {
         this.state.setPanelRadiusIndex(this.roundedMode);
      }
   }

   public boolean EDsApnIWat(int var1, int var2, int var3) {
      if (!this.contentContains(var1, var2)) {
         return false;
      }

      if (var3 == 0) {
         for (duvSZjWXg0pSGYD var5 : this.popups) {
            if (var5.isOpen() && var5.handleClick(var1, var2)) {
               return true;
            }
         }
      }

      if (var3 != 0) {
         return true;
      }

      for (r7DHQIEpDxNakpKZ var9 : this.children) {
         if (var9 instanceof dIG1YuuDeak1jT var6 && var6.handleClick(var1, var2)) {
            return true;
         }
      }

      if (this.languageDropdown.handleClick(var1, var2)) {
         this.Qvli8uI(this.languagePopup);
         return true;
      }

      if (this.blurModeDropdown.handleClick(var1, var2)) {
         this.Qvli8uI(this.blurPopup);
         return true;
      }

      if (this.roundedModeDropdown.handleClick(var1, var2)) {
         this.Qvli8uI(this.cornersPopup);
         return true;
      }

      if (this.backgroundDropdown.handleClick(var1, var2)) {
         this.Qvli8uI(this.backgroundPopup);
         return true;
      }

      if (this.resetButton.handleClick(var1, var2)) {
         return true;
      }

      if (this.hit(var1, var2, 272.0F, this.eKAXKfd(256) - 6, 216.0F, 32.0F)) {
         int var8 = Math.round((this.designX(var1) - 272.0F) / 22.0F);
         this.VSkUKZxBs(zT6Vtpnc(var8, 0, AccentManager.accentCount() - 1));
      }

      return true;
   }

   public void NZG3UVpKs() {
      int var1 = AccentManager.getAccent();
      this.themeSlider.place(this, 360, this.eKAXKfd(309), 128, 16).style(ThemeColors.OUTLINES_SMALL, var1, ColorUtil.WHITE).alpha(this.progress);
      this.uiScaleSlider.place(this, 864, this.eKAXKfd(256), 128, 16).style(ThemeColors.OUTLINES_SMALL, var1, ColorUtil.WHITE).alpha(this.progress);
      this.backgroundDimSlider
         .place(this, 864, this.eKAXKfd(363), 128, 16)
         .style(ThemeColors.OUTLINES_SMALL, var1, ColorUtil.WHITE)
         .enabled(this.k9NMIXmdi())
         .alpha(this.progress);
      this.lowPerformanceToggle
         .place(this, 470, this.eKAXKfd(466), 18, 18)
         .style(SZfjzdrDeTfpfA.CIRCLE, ThemeColors.CONTROL, var1)
         .alpha(this.progress)
         .circle();
      this.reduceShadowsToggle
         .place(this, 470, this.eKAXKfd(520), 18, 18)
         .style(SZfjzdrDeTfpfA.CIRCLE, ThemeColors.CONTROL, var1)
         .alpha(this.progress)
         .circle();
      this.cacheUiToggle.place(this, 470, this.eKAXKfd(574), 18, 18).style(SZfjzdrDeTfpfA.CIRCLE, ThemeColors.CONTROL, var1).alpha(this.progress).circle();
      this.soundToggle.place(this, 974, this.eKAXKfd(574), 18, 18).style(SZfjzdrDeTfpfA.CIRCLE, ThemeColors.CONTROL, var1).alpha(this.progress).circle();
      this.resetButton.place(this, 968.0F, 110.0F, 24.0F, this.mouseX, this.mouseY).alpha(this.progress);
      this.pOFUSnPc(this.languageDropdown, LANGUAGE_MODES[this.languageMode], 960, 104);
      this.pOFUSnPc(this.blurModeDropdown, BLUR_MODES[this.blurMode], 992, this.eKAXKfd(vttZviMef(297, 42, 36)));
      this.hBPqvfhute(this.roundedModeDropdown, 992, this.eKAXKfd(vttZviMef(459, 42, 24)));
      this.hBPqvfhute(this.backgroundDropdown, 992, this.eKAXKfd(vttZviMef(405, 42, 24)));
      short var2 = 144;
      this.languagePopup.place(this, 960 - var2, 144.0F, this.mouseX, this.mouseY, this.progress);
      this.blurPopup.place(this, 992 - var2, this.eKAXKfd(vttZviMef(297, 42, 36) + 36 + 4), this.mouseX, this.mouseY, this.progress);
      this.cornersPopup.place(this, 992 - var2, this.eKAXKfd(vttZviMef(459, 42, 24) + 24 + 4), this.mouseX, this.mouseY, this.progress);
      this.backgroundPopup.place(this, 992 - var2, this.eKAXKfd(vttZviMef(405, 42, 24) + 24 + 4), this.mouseX, this.mouseY, this.progress);
   }

   public static int zT6Vtpnc(int var0, int var1, int var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public void WRXjGXre() {
      fxR1msAm9BAe7.save(var1 -> {
         var1.addProperty("accentIndex", AccentManager.accentIndex());
         var1.addProperty("themeValue", this.themeValue);
         var1.remove("blurStrength");
         var1.addProperty("backgroundDim", this.backgroundDimValue);
         var1.addProperty("blurMode", this.blurMode);
         var1.remove("languageMode");
         var1.addProperty("language", FNCIkUsOoja9mRLY2.byIndex(this.languageMode).storageKey());
         var1.addProperty("roundedMode", this.roundedMode);
         var1.addProperty("backgroundMode", this.backgroundMode);
         var1.addProperty("lowPerformance", this.lowPerformance);
         var1.addProperty("reduceShadows", this.reduceShadows);
         var1.addProperty("cacheUi", this.cacheUi);
         var1.addProperty("sound", this.sound);
      });
   }

   public void Qvli8uI(duvSZjWXg0pSGYD var1) {
      for (duvSZjWXg0pSGYD var3 : this.popups) {
         if (var3 != var1) {
            var3.closeImmediately();
         }
      }

      var1.toggle();
   }

   public void pOFUSnPc(zLGyB5dRfWDr9WXk var1, String var2, int var3, int var4) {
      int var5 = Math.round(zLGyB5dRfWDr9WXk.pillWidth(this, RYKMgff4LlJgokK.option(var2)));
      var1.place(this, var3 - var5, var4, var5, 36).style(dUjw1zGo8EOQHgTKdg.PILL).alpha(this.progress);
   }

   @Override
   public boolean handleClick(int var1, int var2) {
      boolean var3 = this.EDsApnIWat(var1, var2, 0);
      if (var3) {
         this.WRXjGXre();
      }

      return var3;
   }
}
