package polaris.gui;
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
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;

@SRt3sbY
public class AltManagerScreen extends Screen {
   public final b2bAM7idAmv sbThemes;
   public float themesTargetScroll;
   public float pendingModuleScroll;
   public static final float REF_DESIGN_H = 540.0F;
   public final RxCyn4HLDx7N configPanel;
   private static final float[] savedModuleScrollByCat = new float[AltManagerScreen.TOTAL_CATS];
   public static final float APPEAR_SLIDE = 26.0F;
   public final jodMFxaV2CR guiScaleAnim;
   public final Eml5T9fbi3 cosmeticsPanel;
   public float sbDragTrackH;
   public float fromRectY;
   public final TSsavaRlojz searchInput;
   public static final String SEARCH_HINT = "click to search";
   public static final float APPEAR_UNFOLD_SPLIT = 0.45F;
   public float openEffectScale;
   public static final int TOTAL_CATS = Category.values().length + AltManagerScreen.CLIENT_CATS.length;
   public float contentEnterDir;
   public static final float CARD_PAD = 8.0F;
   public boolean focusScrollDone;
   public static final float SETTINGS_BOTTOM_PADDING = 4.0F;
   public final jodMFxaV2CR rectSlideAnim;
   public float toRectY;
   public final List<float[]> catHitBoxes;
   public static final float HEADER_H = 44.0F;
   public String prevSearchQuery;
   public static float savedThemesScroll = 0.0F;
   public boolean rectPositionInitialized;
   public static final float MINI_W = 56.0F;
   public final jodMFxaV2CR searchExpandAnim;
   public double sbDragMaxScroll;
   public final uwxDcxudgh mm;
   public final yyhXHBXOQi themeSettings;
   public static final float MODULE_ICON_NUDGE_Y = 3.2F;
   public static final float CONTENT_PAD = 8.0F;
   public static final float ICON_NUDGE_Y = 1.4F;
   public final jodMFxaV2CR guiOpenAnim;
   public static final float APPEAR_COL_DELAY = 0.1F;
   public static final float PANEL_W_BASE = 720.0F;
   public static final float HEADER_TO_SETTINGS_GAP = 1.0F;
   public static final float TOGGLE_H = 13.0F;
   public float sbDragOffset;
   public static final float SEARCH_H = 24.0F;
   public float openPitch;
   public float themesScroll;
   public static final int COSMETICS_CAT_INDEX = Category.values().length + 2;
   public static float savedConfigScroll = 0.0F;
   public final TSsavaRlojz configNameInput;
   private static final String[] CLIENT_CATS = new String[]{
      "Themes", "Config", "Cosmetics"
   };
   public static final int MODULE_COLUMNS = 3;
   public static final int SB_MODULES = 1;
   public static final float REF_DESIGN_W = 960.0F;
   public static final float SEPARATOR_A = 55.0F;
   public static final float SEARCH_ICON = 9.5F;
   public final Map<Module, jodMFxaV2CR> moduleToggleAnims;
   public float sbDragTrackY;
   public static final int SB_CONFIG = 3;
   public boolean searchOpen;
   public static int savedCategory = 0;
   public Module bindingModule;
   public static final float SEARCH_SIDE_RESERVE = 96.0F;
   public int selectedCategory = 0;
   public final Map<Module, Map<Setting<?>, NumberSetting<?>>> moduleSettingComps;
   public final MinecraftClient mc;
   public float openCamY;
   public static final float MODULE_GAP_Y = 5.0F;
   public static final float SEARCH_ROUND = 3.0F;
   public static final float SETTINGS_SIDE_INSET = 5.0F;
   public static final float TEXT_OPTICAL_NUDGE = 1.0F;
   public float moduleTargetScroll;
   public final List<jodMFxaV2CR> catColorAnims;
   public static final float MODULE_GAP_X = 5.0F;
   public final jodMFxaV2CR contentAnim;
   public static final int CONFIG_CAT_INDEX = Category.values().length + 1;
   public float animProgress;
   public long focusFlashUntilMs;
   public final b2bAM7idAmv sbModules;
   public static final int SB_THEMES = 2;
   public float openCamX;
   public static final float SETTINGS_GAP = 3.0F;
   public static final float SCROLLBAR_W = 4.0F;
   public static final float BASE_MODULE_H = 28.0F;
   public int draggingScrollbar;
   public static final float SEARCH_MIN_W = 95.0F;
   public static final float SCROLLBAR_GAP = 5.0F;
   public final b2bAM7idAmv sbConfig;
   public float configScroll;
   public float configTargetScroll;
   public static final float PANEL_H_BASE = 380.0F;
   public float openYaw;
   public final List<Float> catRectPositions;
   public static final float SEARCH_WIDTH_RATIO = 0.23F;
   public float moduleScroll;
   public static final float APPEAR_ROW_DELAY = 0.085F;
   public int lastContentCategory;
   public Module focusModule;
   public final Screen previous;
   private static final String[] CLIENT_CAT_ICON_PATHS = new String[]{
      "cataclysm:icons/menu/new/tabs/themes.png", "cataclysm:icons/menu/new/tabs/configs.png", "cataclysm:icons/menu/new/tabs/render.png"
   };
   public static final float SEARCH_PAD = 5.0F;
   public static final float ROUNDING = 12.0F;
   public int accentColor;
   public static final int THEMES_CAT_INDEX = Category.values().length;
   public static final int SB_NONE = 0;
   public float sbDragThumbH;
   public int pendingModuleScrollFrames;
   public static final float TOGGLE_W = 22.0F;
   public static final float APPEAR_DELAY_CAP = 0.62F;
   public static float savedCosmeticsScroll = 0.0F;

   public AltManagerScreen(Screen var1) {
      super(Text.literal("CsGui"));
      this.catHitBoxes = new ArrayList<>();
      this.catRectPositions = new ArrayList<>();
      this.catColorAnims = new ArrayList<>();
      this.fromRectY = 0.0F;
      this.toRectY = 0.0F;
      this.rectPositionInitialized = false;
      this.rectSlideAnim = new jodMFxaV2CR(200L);
      this.guiScaleAnim = new jodMFxaV2CR(400L);
      this.guiOpenAnim = new jodMFxaV2CR(240L);
      this.moduleScroll = 0.0F;
      this.moduleTargetScroll = 0.0F;
      this.pendingModuleScroll = -1.0F;
      this.pendingModuleScrollFrames = 0;
      this.bindingModule = null;
      this.moduleToggleAnims = new HashMap<>();
      this.themesScroll = 0.0F;
      this.themesTargetScroll = 0.0F;
      this.configScroll = 0.0F;
      this.configTargetScroll = 0.0F;
      this.draggingScrollbar = 0;
      this.sbDragOffset = 0.0F;
      this.sbDragTrackY = 0.0F;
      this.sbDragTrackH = 0.0F;
      this.sbDragThumbH = 0.0F;
      this.sbDragMaxScroll = 0.0;
      this.sbModules = new b2bAM7idAmv();
      this.sbThemes = new b2bAM7idAmv();
      this.sbConfig = new b2bAM7idAmv();
      this.themeSettings = new yyhXHBXOQi();
      this.cosmeticsPanel = new Eml5T9fbi3();
      this.contentAnim = new jodMFxaV2CR(430L);
      this.contentEnterDir = 1.0F;
      this.searchExpandAnim = new jodMFxaV2CR(220L);
      this.searchOpen = false;
      this.lastContentCategory = -1;
      this.prevSearchQuery = "";
      this.moduleSettingComps = new HashMap<>();
      this.animProgress = 0.0F;
      this.openEffectScale = 1.0F;
      this.accentColor = ColorUtil.rgba(120, 180, 255, 255);
      this.previous = var1;
      this.mc = MinecraftClient.getInstance();
      this.mm = SEM94wVxyfftRmvERT.getModules();
      this.selectedCategory = bN56V0DMdd(savedCategory);
      float[] var2 = WXd8WYDVZT8aKHy6OO.captureLook();
      this.openYaw = var2[0];
      this.openPitch = var2[1];
      WXd8WYDVZT8aKHy6OO.captureBackdropCenter();
      WXd8WYDVZT8aKHy6OO.onGuiOpening();
      this.guiScaleAnim.show();
      this.guiOpenAnim.show();
      this.peszYX7();
      this.searchInput = new TSsavaRlojz(0.0F, 0.0F, 140.0F, 18.0F, 8.0F);
      this.searchInput.setTextSize(8.0F);
      this.searchInput.setPlaceholder("Search…");
      this.searchInput.setBackgroundColor(ColorUtil.rgba(0, 0, 0, 0));
      this.searchInput.setTextColor(ColorUtil.rgba(230, 232, 238, 255));
      this.searchInput.setPlaceholderColor(ColorUtil.rgba(120, 122, 132, 200));
      this.searchInput.setCursorColor(ColorUtil.rgba(230, 232, 238, 220));
      this.searchExpandAnim.setImmediate(false);
      this.configNameInput = new TSsavaRlojz(0.0F, 0.0F, 100.0F, 22.0F, 5.0F);
      this.configNameInput.setTextSize(8.5F);
      this.configNameInput.setPlaceholder("Имя…");
      this.configNameInput.setBackgroundColor(ColorUtil.rgba(0, 0, 0, 0));
      this.configNameInput.setTextColor(ColorUtil.rgba(230, 232, 238, 255));
      this.configNameInput.setPlaceholderColor(ColorUtil.rgba(120, 122, 132, 200));
      this.configNameInput.setCursorColor(ColorUtil.rgba(230, 232, 238, 220));
      this.configPanel = new RxCyn4HLDx7N(this.configNameInput);
      this.KrPD2LII1(this.selectedCategory);
      this.contentAnim.show();
      this.lastContentCategory = this.selectedCategory;
   }

   public float uYNNfjlL() {
      float var1 = Math.min(this.M2abSKnmBrC() / 960.0F, this.shMRusI6() / 540.0F);
      return Math.max(0.62F, Math.min(1.55F, var1));
   }

   public boolean KStptQw9j(Module var1, double var2, double var4, int var6, float var7, float var8, float var9) {
      float var10 = this.uYNNfjlL();
      float var11 = var8;
      float var12 = var9 - 5.0F * var10 * 2.0F;
      float var13 = var7 + 5.0F * var10;

      for (Setting var15 : var1.getSettings()) {
         NumberSetting var16 = this.xUWoSSCPoZp(var1, var15, var12);
         float var17 = var16.getVisibilityAlpha();
         if (!(var17 <= 0.01F)) {
            float var18 = var16.getHeight() * var17;
            if (var17 >= 0.35F && var2 >= var13 && var2 <= var13 + var12 && var4 >= var11 && var4 <= var11 + var18) {
               var16.mouseClicked(var2, var4, var6, var13, var11);
               return true;
            }

            var11 += var18 + 3.0F * var10 * var17;
         }
      }

      return false;
   }

   public void RmJzwKYq7gR(ECcsUwN5dKYih var1) {
      Module var2 = var1.module;
      Category var3 = var2.getCategory();
      if (var3 != null) {
         Category[] var4 = Category.values();
         int var5 = -1;

         for (int var6 = 0; var6 < var4.length; var6++) {
            if (var4[var6] == var3) {
               var5 = var6;
               break;
            }
         }

         if (var5 >= 0) {
            int var8 = this.selectedCategory;
            this.selectedCategory = var5;
            if (var8 != var5) {
               this.pLuO8Q(var8, var5);

               for (int var7 = 0; var7 < this.catColorAnims.size(); var7++) {
                  if (var7 == var5) {
                     this.catColorAnims.get(var7).show();
                  } else {
                     this.catColorAnims.get(var7).hide();
                  }
               }
            }
         }
      }

      this.focusModule = var2;
      this.focusScrollDone = false;
      this.focusFlashUntilMs = System.currentTimeMillis() + 1600L;
      this.i0AYgw2sHV();
      this.zKfR2a2tZn();
   }

   public void Ahw3CucfHG(DrawContext var1, float var2, float var3) {
      float var4 = this.uYNNfjlL();
      float[] var5 = this.OzqZapn6cm(var2, var3);
      float var6 = this.xcrkkb() * this.xVznpJp();
      float var7 = this.animProgress * Math.max(0.2F, var6);
      float var8 = var5[0];
      float var9 = var5[1];
      float var10 = var5[2];
      float var11 = var5[3];
      GuiRenderUtil.rect(var8, var9, var10, var11, 8.0F, ColorUtil.rgba(255, 255, 255, Math.round(5.0F * var7)));
      String var12 = this.searchInput.getText();
      float var13 = 10.0F * var4;
      GuiRenderUtil.text(
         FontFamily.INTER_SEMI,
         "Search",
         var8 + 4.0F * var4,
         var9 + 2.0F * var4,
         var13,
         ColorUtil.rgba(200, 204, 214, Math.round(255.0F * var7))
      );
      String var14 = var12 != null && !var12.isBlank() ? "" : "Type to search modules & settings…";
      if (!var14.isEmpty()) {
         GuiRenderUtil.text(
            FontFamily.INTER_MEDIUM, var14, var8 + 4.0F * var4, var9 + 16.0F * var4, 8.0F * var4, ColorUtil.rgba(110, 114, 124, Math.round(220.0F * var7))
         );
      } else {
         List var15 = this.ch1mULZboTPN(var12);
         if (var15.isEmpty()) {
            GuiRenderUtil.text(
               FontFamily.INTER_SEMI,
               "No results",
               var8 + 4.0F * var4,
               var9 + 22.0F * var4,
               9.0F * var4,
               ColorUtil.rgba(140, 144, 155, Math.round(255.0F * var7))
            );
         } else {
            float var16 = 30.0F * var4;
            float var17 = var9 + 18.0F * var4;
            float var18 = var11 - 20.0F * var4;
            GuiRenderUtil.pushScissor(var1, var8, var17, var10, var18);
            int var19 = Math.min(var15.size(), (int)(var18 / var16) + 2);

            for (int var20 = 0; var20 < var19 && var20 < var15.size(); var20++) {
               ECcsUwN5dKYih var21 = (ECcsUwN5dKYih)var15.get(var20);
               float var22 = var17 + var20 * var16;
               if (!(var22 + var16 < var17) && !(var22 > var17 + var18)) {
                  boolean var23 = var21.isSetting();
                  GuiRenderUtil.rect(var8, var22, var10, var16 - 2.0F * var4, 6.0F, ColorUtil.rgba(255, 255, 255, Math.round(6.0F * var7)));
                  String var24 = var23 ? this.xinewR7c(var21.setting) : "cataclysm:icons/menu/new/frame.png";
                  JGflFl5xwcndng.icon(
                     var24,
                     var8 + 6.0F * var4,
                     var22 + (var16 - 12.0F * var4) * 0.45F,
                     12.0F * var4,
                     myMaIxHZYp(ColorUtil.rgba(160, 164, 175, 255), Math.round(255.0F * var7))
                  );
                  String var25 = var23 ? var21.setting.getName() : var21.module.getName();
                  float var26 = 9.5F * var4;
                  float var27 = var8 + 24.0F * var4;
                  this.zEKAD6SACaXS(
                     FontFamily.INTER_SEMI,
                     var25,
                     var27,
                     var22 + 4.0F * var4,
                     var26,
                     ColorUtil.rgba(232, 234, 240, Math.round(255.0F * var7)),
                     var10 - 90.0F * var4
                  );
                  String var28 = var23 ? "Setting" : "Module";
                  float var29 = 7.0F * var4;
                  float var30 = GuiRenderUtil.textWidth(FontFamily.INTER_SEMI, var28, var29) + 8.0F * var4;
                  float var31 = 12.0F * var4;
                  float var32 = var8 + var10 - var30 - 6.0F * var4;
                  GuiRenderUtil.rect(var32, var22 + 4.0F * var4, var30, var31, 4.0F, myMaIxHZYp(this.accentColor, Math.round(45.0F * var7)));
                  float var33 = GuiRenderUtil.textWidth(FontFamily.INTER_SEMI, var28, var29);
                  GuiRenderUtil.text(
                     FontFamily.INTER_SEMI,
                     var28,
                     var32 + (var30 - var33) * 0.5F,
                     var22 + 5.5F * var4,
                     var29,
                     myMaIxHZYp(this.accentColor, Math.round(230.0F * var7))
                  );
                  String var34 = var23
                     ? var21.module.getCategory().getDisplayName() + "  ›  " + var21.module.getName()
                     : var21.module.getCategory().getDisplayName();
                  this.zEKAD6SACaXS(
                     FontFamily.INTER_MEDIUM,
                     var34,
                     var27,
                     var22 + 16.0F * var4,
                     7.5F * var4,
                     ColorUtil.rgba(120, 124, 135, Math.round(255.0F * var7)),
                     var10 - 40.0F * var4
                  );
               }
            }

            GuiRenderUtil.popScissor(var1);
         }
      }
   }

   public boolean mouseDragged(Click var1, double var2, double var4) {
      return super.mouseDragged(var1, var2, var4);
   }

   public void sYkjyAuGkrR(DrawContext var1, float var2, float var3) {
      float var4 = this.uYNNfjlL();
      NumberSetting.setLayoutScale(var4);
      if (this.searchOpen || this.selectedCategory >= Category.values().length) {
         this.sbModules.clear();
      }

      if (this.searchOpen) {
         this.Ahw3CucfHG(var1, var2, var3);
      } else {
         String var5 = "";
         if (!var5.equals(this.prevSearchQuery)) {
            this.moduleScroll = this.moduleTargetScroll = 0.0F;
            this.prevSearchQuery = var5;
         }

         List var6 = this.ZCk3Dkr();
         if (this.selectedCategory == THEMES_CAT_INDEX) {
            this.VmDfRLzBujey(var1, var2, var3);
         } else if (this.selectedCategory == CONFIG_CAT_INDEX) {
            this.wpwSPbWQrvY(var1, var2, var3);
         } else if (this.selectedCategory == COSMETICS_CAT_INDEX) {
            this.EqKQjx(var1, var2, var3);
         } else if (!var6.isEmpty()) {
            float[] var7 = this.OzqZapn6cm(var2, var3);
            float var8 = this.oFqOqTM();
            float var9 = this.xcrkkb();
            float var10 = var7[0];
            float var11 = var7[1] + var8;
            float var12 = var7[2];
            float var13 = var7[3];
            float var14 = 5.0F * var4;
            float var15 = (var12 - var14 * 2.0F) / 3.0F;
            float var16 = 28.0F * var4;
            float var17 = 5.0F * var4;
            float var18 = 1.0F * var4;
            float[] var19 = new float[var6.size()];

            for (int var20 = 0; var20 < var6.size(); var20++) {
               this.KLXYZhN1E((Module)var6.get(var20));
               float var21 = this.cPArzTGIOoM((Module)var6.get(var20), var15);
               var19[var20] = var21 > 0.0F ? var16 + var18 + var21 : var16;
            }

            float[] var64 = new float[3];
            Arrays.fill(var64, var11);
            float var65 = -1.0F;

            for (int var22 = 0; var22 < var6.size(); var22++) {
               int var23 = gLDkNAbC9A(var64);
               if (var6.get(var22) == this.focusModule) {
                  var65 = var64[var23] - var11;
               }

               var64[var23] += var19[var22] + var17;
            }

            float var66 = gPhjCjMeTd(var64) - var11;
            if (var6.size() > 0) {
               var66 = Math.max(0.0F, var66 - var17);
            }

            float var67 = Math.max(0.0F, var66 - var13);
            if (this.focusModule != null && !this.focusScrollDone) {
               if (var65 < 0.0F) {
                  this.focusModule = null;
               } else {
                  this.moduleTargetScroll = this.moduleScroll = Math.max(0.0F, Math.min(var67, var65 - 10.0F * var4));
                  this.focusScrollDone = true;
               }
            }

            if (this.pendingModuleScrollFrames > 0) {
               this.pendingModuleScrollFrames--;
               this.moduleTargetScroll = this.moduleScroll = Math.max(0.0F, Math.min(this.pendingModuleScroll, var67));
               if (this.pendingModuleScrollFrames == 0) {
                  this.pendingModuleScroll = -1.0F;
               }
            }

            this.moduleTargetScroll = Math.max(0.0F, Math.min(this.moduleTargetScroll, var67));
            this.sxM62hSgIjTo(this.moduleTargetScroll, true);
            boolean var24 = WXd8WYDVZT8aKHy6OO.moduleAppearEnabled();
            int[] var25 = new int[3];
            if (this.draggingScrollbar == 1 && var67 > 0.0F) {
               this.i0AYgw2sHV();
               float var26 = this.bUeiIu5UF(this.mc.mouse.getY() * this.mc.getWindow().getScaledHeight() / this.mc.getWindow().getHeight());
               float var27 = (var26 - this.sbDragTrackY - this.sbDragOffset) / Math.max(1.0F, this.sbDragTrackH - this.sbDragThumbH);
               this.moduleTargetScroll = this.moduleScroll = Math.max(0.0F, Math.min(var67, var27 * var67));
            }

            GuiRenderUtil.pushScissor(var1, var10, var11, var12, var13);
            this.nyJ8iIFI9Hlo(this.sbModules, var10 + var12 + 5.0F, var11, 4.0F, var13, this.moduleScroll, var67);
            float var68 = this.animProgress * Math.max(0.15F, var9);
            float var69 = this.XkkRSFz(this.mc.mouse.getX() * this.mc.getWindow().getScaledWidth() / this.mc.getWindow().getWidth());
            float var28 = this.bUeiIu5UF(this.mc.mouse.getY() * this.mc.getWindow().getScaledHeight() / this.mc.getWindow().getHeight());
            float var29 = 9.5F * var4;
            float var30 = var7[1] + var8;
            Arrays.fill(var64, var30 - this.moduleScroll);

            for (int var31 = 0; var31 < var6.size(); var31++) {
               Module var32 = (Module)var6.get(var31);
               int var33 = gLDkNAbC9A(var64);
               Object var34 = var25[var33]++;
               float var35 = var19[var31];
               float var36 = var10 + var33 * (var15 + var14);
               float var37 = var64[var33];
               var64[var33] += var35 + var17;
               if (!(var37 + var35 < var11 - 24.0F) && !(var37 > var11 + var13 + 24.0F)) {
                  float var38 = 1.0F;
                  float var39 = 1.0F;
                  if (var24) {
                     float var40 = Math.min(0.62F, var33 * 0.1F + (float)var34 * 0.085F);
                     float var41 = Math.max(0.0F, Math.min(1.0F, (var9 - var40) / Math.max(0.12F, 1.0F - var40)));
                     if (var41 <= 0.001F) {
                        continue;
                     }

                     float var42 = Math.min(1.0F, var41 / 0.45F);
                     var38 = MnPIUBQfj(var42);
                     var39 = var41 <= 0.45F ? 0.0F : MnPIUBQfj((var41 - 0.45F) / 0.55F);
                     var37 += (1.0F - var38) * 26.0F * var4 * this.contentEnterDir;
                     var36 += (1.0F - var38) * 6.0F * var4;
                  }

                  float var72 = var68 * var38;
                  float var73 = var35 <= var16 ? var35 : var16 + (var35 - var16) * var39;
                  if (var32 == this.focusModule) {
                     long var74 = this.focusFlashUntilMs - System.currentTimeMillis();
                     if (var74 <= 0L) {
                        this.focusModule = null;
                     } else {
                        float var44 = Math.min(1.0F, (float)var74 / 1600.0F);
                        float var45 = 0.55F + 0.45F * (float)Math.sin(System.currentTimeMillis() / 130.0);
                        float var46 = var44 * var45 * var72;

                        for (int var47 = 3; var47 >= 1; var47--) {
                           float var48 = var47 * 2.0F * var4;
                           GuiRenderUtil.rect(
                              var36 - var48,
                              var37 - var48,
                              var15 + var48 * 2.0F,
                              var73 + var48 * 2.0F,
                              7.0F + var48,
                              myMaIxHZYp(this.accentColor, Math.round(20.0F * var46 / var47))
                           );
                        }

                        GuiRenderUtil.rect(var36, var37, var15, var73, 7.0F, myMaIxHZYp(this.accentColor, Math.round(26.0F * var46)));
                        GuiRenderUtil.outline(var36, var37, var15, var73, 7.0F, 1.2F, myMaIxHZYp(this.accentColor, Math.round(220.0F * var46)));
                     }
                  }

                  jodMFxaV2CR var75 = this.moduleToggleAnims.computeIfAbsent(var32, var0 -> new jodMFxaV2CR(220L));
                  if (var32.isEnabled()) {
                     var75.show();
                  } else {
                     var75.hide();
                  }

                  float var43 = var75.getProgress();
                  int var76 = ColorUtil.lerpColor(
                     ColorUtil.rgba(155, 158, 168, this.FMR1snV9(var72)), ColorUtil.rgba(240, 242, 248, this.FMR1snV9(var72)), 0.2F + 0.8F * var43
                  );
                  int var77 = ColorUtil.rgba(255, 255, 255, Math.round((7.0F + 5.0F * var43) * var72));
                  GuiRenderUtil.rect(var36, var37, var15, var73, 7.0F, var77);
                  GuiRenderUtil.outline(
                     var36,
                     var37,
                     var15,
                     var73,
                     7.0F,
                     1.0F,
                     ColorUtil.lerpColor(
                        ColorUtil.rgba(255, 255, 255, Math.round(12.0F * var72)), myMaIxHZYp(this.accentColor, Math.round(50.0F * var72)), var43 * 0.4F
                     )
                  );
                  float var78 = var37 + var16 * 0.5F;
                  float var79 = var36 + 8.0F * var4;
                  float var80 = 22.0F * var4 * 0.92F;
                  float var49 = 13.0F * var4 * 0.92F;
                  float var50 = var36 + var15 - var80 - 8.0F * var4;
                  float var51 = var78 - var49 * 0.5F;
                  this.rmFUgObTCY(var50, var51, var80, var49, var43, var72);
                  boolean var52 = this.bindingModule == var32;
                  String var53 = var32.getBind() != null ? var32.getBind().getDisplayName() : "";
                  boolean var54 = var53 != null && !var53.isEmpty() && !var53.equalsIgnoreCase("NONE");
                  float var55 = var80 + 16.0F * var4;
                  if (var52 || var54) {
                     String var56 = var52 ? "..." : var53;
                     float var57 = 8.0F * var4;
                     float var58 = 14.0F * var4;
                     float var59 = GuiRenderUtil.textWidth(FontFamily.INTER_SEMI, var56, var57);
                     float var60 = Math.max(var58, var59 + 8.0F * var4);
                     float var61 = var50 - var60 - 6.0F * var4;
                     float var62 = var78 - var58 * 0.5F;
                     var55 = var36 + var15 - var61 + 8.0F * var4;
                     int var63 = var52 ? myMaIxHZYp(this.accentColor, this.FMR1snV9(var72)) : ColorUtil.rgba(255, 255, 255, Math.round(12.0F * var72));
                     GuiRenderUtil.rect(var61, var62, var60, var58, 4.0F * var4, var63);
                     GuiRenderUtil.outline(
                        var61, var62, var60, var58, 4.0F * var4, 0.9F, ColorUtil.rgba(255, 255, 255, Math.round((var52 ? 45 : 18) * var72))
                     );
                     GuiRenderUtil.text(
                        FontFamily.INTER_SEMI,
                        var56,
                        var61 + (var60 - var59) * 0.5F,
                        var62 + (var58 - var57) * 0.5F,
                        var57,
                        ColorUtil.rgba(240, 242, 248, this.FMR1snV9(var72))
                     );
                  }

                  float var81 = Math.max(8.0F * var4, var15 - (var79 - var36) - var55);
                  this.zEKAD6SACaXS(FontFamily.INTER_SEMI, var32.getName(), var79, this.KAHvQTy(var78, var29), var29, var76, var81);
                  if (var35 > var16 + 2.0F && var39 > 0.02F) {
                     GuiRenderUtil.rect(
                        var36 + 8.0F * var4,
                        var37 + var16 - 0.5F,
                        var15 - 8.0F * var4 * 2.0F,
                        0.8F,
                        ColorUtil.rgba(255, 255, 255, Math.round(10.0F * var72 * var39))
                     );
                  }

                  if (this.z8MdaSd7TQG(var32) && var39 >= 0.999F) {
                     float var82 = var37 + var16 + var18;
                     this.dF9Hipa(var1, var32, var36, var82, var15, (int)var69, (int)var28, this.FMR1snV9(var72));
                  }
               }
            }

            GuiRenderUtil.popScissor(var1);
            if (this.sbModules.visible) {
               int var70 = ColorUtil.rgba(255, 255, 255, Math.round(10.0F * this.animProgress));
               int var71 = ColorUtil.rgba(255, 255, 255, Math.round(45.0F * this.animProgress));
               GuiRenderUtil.rect(
                  this.sbModules.trackX, this.sbModules.trackY, this.sbModules.trackW, this.sbModules.trackH, this.sbModules.trackW / 2.0F, var70
               );
               GuiRenderUtil.rect(
                  this.sbModules.trackX, this.sbModules.thumbY, this.sbModules.trackW, this.sbModules.thumbH, this.sbModules.trackW / 2.0F, var71
               );
            }
         }
      }
   }

   public void OwR5SXfPSr29(DrawContext var1, float var2, float var3) {
      float var4 = this.animProgress;
      float var5 = this.fKtzECh5eN();
      float var6 = this.iqmG1H6();
      float var7 = this.UGpZS4();
      float var8 = 32.0F;

      try {
         var8 = Math.max(28.0F, HQYMOA2zFW.BLUR_RADIUS);
      } catch (Throwable var10) {
      }

      int var9 = ColorUtil.rgba(3, 3, 5, Math.round(248.0F * var4));
      if (HudModule.isGlassMode()) {
         HudModule.renderHudBackground(var2, var3, var5, var6, var7, var8, 1.2F, var9);
      } else {
         GuiRenderUtil.blur(var2, var3, var5, var6, var7, var8, 1.25F, var9);
      }

      GuiRenderUtil.rect(var2, var3, var5, var6, var7, ColorUtil.rgba(4, 4, 7, Math.round(190.0F * var4)));
   }

   public float LaMUkIZ() {
      return 36.0F * this.uYNNfjlL();
   }

   public float cyJZGi7zx() {
      float var1 = 64.8F * this.uYNNfjlL();
      return Math.max(48.0F * this.uYNNfjlL(), Math.min(var1, 64.0F * this.uYNNfjlL()));
   }

   public void rmFUgObTCY(float var1, float var2, float var3, float var4, float var5, float var6) {
      int var7 = this.FMR1snV9(var6);
      int var8 = ColorUtil.rgba(255, 255, 255, Math.round(12.0F * var6));
      int var9 = myMaIxHZYp(this.accentColor, Math.round(220.0F * var6));
      int var10 = ColorUtil.lerpColor(var8, var9, var5);
      int var11 = ColorUtil.rgba(255, 255, 255, Math.round(18.0F * var6));
      int var12 = myMaIxHZYp(this.accentColor, Math.round(160.0F * var6));
      int var13 = ColorUtil.lerpColor(var11, var12, var5);
      float var14 = var4 * 0.5F;
      GuiRenderUtil.rect(var1, var2, var3, var4, var14, var10);
      GuiRenderUtil.outline(var1, var2, var3, var4, var14, 0.85F, var13);
      float var15 = 2.0F;
      float var16 = var4 - var15 * 2.0F;
      float var17 = Math.max(0.0F, var3 - var15 * 2.0F - var16);
      float var18 = var1 + var15 + var17 * var5;
      float var19 = var2 + var15;
      int var20 = ColorUtil.rgba(175, 178, 188, var7);
      int var21 = ColorUtil.rgba(255, 255, 255, var7);
      int var22 = ColorUtil.lerpColor(var20, var21, var5);
      GuiRenderUtil.rect(var18, var19, var16, var16, var16 * 0.5F, var22);
   }

   public List<Module> ZCk3Dkr() {
      if (this.searchOpen) {
         return Collections.emptyList();
      }

      if (this.selectedCategory >= Category.values().length) {
         return Collections.emptyList();
      }

      Category var1 = Category.values()[this.selectedCategory];
      return this.mm != null ? this.mm.getByCategory(var1) : Collections.emptyList();
   }

   public float xVznpJp() {
      return this.searchExpandAnim.getProgress();
   }

   public static float gPhjCjMeTd(float[] var0) {
      float var1 = var0[0];

      for (int var2 = 1; var2 < var0.length; var2++) {
         var1 = Math.max(var1, var0[var2]);
      }

      return var1;
   }

   public String GUxt8tW1jP() {
      int var1 = this.selectedCategory - Category.values().length;
      return var1 >= 0 && var1 < CLIENT_CAT_ICON_PATHS.length ? CLIENT_CAT_ICON_PATHS[var1] : null;
   }

   public boolean charTyped(CharInput var1) {
      char var2 = (char)var1.codepoint();
      if (this.searchOpen && this.searchInput.isFocused()) {
         return this.searchInput.charTyped(var2, 0);
      } else if (this.configNameInput.isFocused()) {
         return this.configNameInput.charTyped(var2, 0);
      } else if (MTstzqDQn3QHs.get().isOpen()) {
         MTstzqDQn3QHs.get().charTyped(var2, 0);
         return true;
      } else {
         return OjIZgjhZCIC.editing != null && OjIZgjhZCIC.editing.charTyped(var2, 0) ? true : super.charTyped(var1);
      }
   }

   public static int myMaIxHZYp(int var0, int var1) {
      return ColorUtil.withAlpha(var0, var1);
   }

   public NumberSetting<?> xUWoSSCPoZp(Module var1, Setting<?> var2, float var3) {
      Map var4 = this.moduleSettingComps.computeIfAbsent(var1, var0 -> new HashMap<>());
      NumberSetting var5 = (NumberSetting)var4.get(var2);
      if (var5 == null) {
         var5 = NumberSetting.create(var2, var3);
         var4.put(var2, var5);
      } else {
         var5.setWidth(var3);
      }

      return var5;
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      this.animProgress = this.guiOpenAnim.getProgress();
      WXd8WYDVZT8aKHy6OO.reportBackdrop(this.animProgress);
      this.WTH3QqNcuh();
      float var5 = this.M2abSKnmBrC();
      float var6 = this.shMRusI6();
      float var7 = var5 * 0.5F;
      float var8 = var6 * 0.5F;
      this.openEffectScale = WXd8WYDVZT8aKHy6OO.openScale(this.animProgress);
      this.openCamX = WXd8WYDVZT8aKHy6OO.cameraOffsetX(this.openYaw);
      this.openCamY = WXd8WYDVZT8aKHy6OO.cameraOffsetY(this.openPitch);
      GuiRenderUtil.beginFrame(var1);
      WXd8WYDVZT8aKHy6OO.renderDarkness(this.animProgress, var5, var6);
      GuiRenderUtil.flush();
      float var9 = this.WY8YiAGUeDH();
      float var10 = this.y4JCUXQscJ();
      MTstzqDQn3QHs.get().setClampBounds(var9 + 4.0F, var10 + 4.0F, var9 + this.fKtzECh5eN() - 4.0F, var10 + this.iqmG1H6() - 4.0F);
      var1.getMatrices().pushMatrix();
      var1.getMatrices().translate(this.openCamX, this.openCamY);
      var1.getMatrices().translate(var7, var8);
      var1.getMatrices().scale(this.openEffectScale, this.openEffectScale);
      var1.getMatrices().translate(-var7, -var8);
      GuiRenderUtil.beginFrame(var1);
      this.OwR5SXfPSr29(var1, var9, var10);
      this.WXZttXoq(var9, var10);
      this.uG3OEYW0XUg(var9, var10);
      this.mjfZx9rF9Hx(var1, var9, var10);
      this.Re3V1pOE(var9, var10);
      this.A8dACYhuV(var9, var10);
      this.sYkjyAuGkrR(var1, var9, var10);
      if (MTstzqDQn3QHs.get().isOpen()) {
         float var11 = this.XkkRSFz(this.mc.mouse.getX() * this.mc.getWindow().getScaledWidth() / this.mc.getWindow().getWidth());
         float var12 = this.bUeiIu5UF(this.mc.mouse.getY() * this.mc.getWindow().getScaledHeight() / this.mc.getWindow().getHeight());
         MTstzqDQn3QHs.get().render(var1, (int)var11, (int)var12);
      }

      GuiRenderUtil.flush();
      var1.getMatrices().popMatrix();
      NumberSetting.tickSuppressVisibility();
   }

   public void dF9Hipa(DrawContext var1, Module var2, float var3, float var4, float var5, int var6, int var7, int var8) {
      float var9 = this.uYNNfjlL();
      float var10 = var4;
      float var11 = var5 - 5.0F * var9 * 2.0F;
      float var12 = var3 + 5.0F * var9;

      for (Setting var14 : var2.getSettings()) {
         NumberSetting var15 = this.xUWoSSCPoZp(var2, var14, var11);
         float var16 = var15.getVisibilityAlpha();
         if (!(var16 <= 0.001F)) {
            int var17 = (int)(var8 * var16);
            var15.draw(var12, var10, var6, var7, var17);
            var10 += var15.getHeight() * var16 + 3.0F * var9 * var16;
         }
      }
   }

   public boolean isAnyTextInputFocused() {
      return this.searchOpen
         || this.searchInput.isFocused()
         || this.configNameInput.isFocused()
         || OjIZgjhZCIC.editing != null
         || TSsavaRlojz.focusedField != null;
   }

   public void vmyj6RRfzBfv(float var1) {
      if (Math.abs(var1 - this.configScroll) < 0.15F) {
         this.configScroll = var1;
      } else {
         this.configScroll = this.configScroll + (var1 - this.configScroll) * 0.22F;
      }
   }

   public void owwruLq() {
      this.searchOpen = true;
      this.searchExpandAnim.show();
      this.searchInput.setFocused(true);
   }

   public float bUeiIu5UF(double var1) {
      return this.drjslQ0(GuiRenderUtil.guiToFixed(var1));
   }

   public void bTaPQRqx() {
      savedCategory = bN56V0DMdd(this.selectedCategory);
      this.YJVVUdGdr5tj(this.selectedCategory);
   }

   public void KLXYZhN1E(Module var1) {
      for (Setting var3 : var1.getSettings()) {
         NumberSetting var4 = this.xUWoSSCPoZp(var1, var3, 100.0F);
         var4.updateVisibility(var3.isVisible());
      }
   }

   public void close() {
      this.bTaPQRqx();
      super.close();
      WXd8WYDVZT8aKHy6OO.onGuiClosing();
      MTstzqDQn3QHs.get().close();
      MTstzqDQn3QHs.get().clearClamp();
      if (OjIZgjhZCIC.editing != null) {
         OjIZgjhZCIC.editing = null;
      }

      NumberSetting.suppressVisibilityAnim = false;
      NumberSetting.tickSuppressVisibility();
   }

   public void peszYX7() {
      for (int var1 = 0; var1 < TOTAL_CATS; var1++) {
         this.catColorAnims.add(new jodMFxaV2CR(250L));
         this.catColorAnims.get(var1).hide();
      }

      if (!this.catColorAnims.isEmpty()) {
         jodMFxaV2CR var2 = this.catColorAnims.get(this.selectedCategory);
         var2.show();
      }
   }

   public boolean mouseReleased(Click var1) {
      this.draggingScrollbar = 0;
      this.themeSettings.mouseReleased();
      MTstzqDQn3QHs.get().mouseReleased(this.XkkRSFz(var1.x()), this.bUeiIu5UF(var1.y()), var1.button());
      return super.mouseReleased(var1);
   }

   public void KrPD2LII1(int var1) {
      var1 = bN56V0DMdd(var1);
      if (var1 == THEMES_CAT_INDEX) {
         if (this.themeSettings != null) {
            this.themeSettings.setScroll(savedThemesScroll);
         }

         this.moduleScroll = this.moduleTargetScroll = 0.0F;
      } else if (var1 == CONFIG_CAT_INDEX) {
         if (this.configPanel != null) {
            this.configPanel.setScroll(savedConfigScroll);
         }

         this.moduleScroll = this.moduleTargetScroll = 0.0F;
      } else if (var1 == COSMETICS_CAT_INDEX) {
         this.cosmeticsPanel.setScroll(savedCosmeticsScroll);
         this.moduleScroll = this.moduleTargetScroll = 0.0F;
      } else {
         float var2 = Math.max(0.0F, savedModuleScrollByCat[var1]);
         this.moduleScroll = this.moduleTargetScroll = var2;
         if (var2 > 0.0F) {
            this.pendingModuleScroll = var2;
            this.pendingModuleScrollFrames = 12;
         } else {
            this.i0AYgw2sHV();
         }
      }
   }

   public boolean g8jJolbUGU(double var1, double var3, int var5) {
      float var6 = this.WY8YiAGUeDH();
      float var7 = this.y4JCUXQscJ();
      float var8 = this.uYNNfjlL();
      float[] var9 = this.ilwvi69X(var6, var7);
      float var10 = var9[0];
      float var11 = var9[1];
      float var12 = var9[2];
      float var13 = var9[3];
      float var14 = var9[4];
      boolean var15 = var1 >= var10 && var1 <= var10 + var12 && var3 >= var11 && var3 <= var11 + var13;
      if (!this.searchOpen) {
         if (var5 == 0 && var15) {
            this.owwruLq();
            return true;
         } else {
            return false;
         }
      } else {
         float var16 = 7.0F * var8;
         float var17 = var10 + var12 - var16 - 5.0F * var8;
         if (var5 == 0 && var15 && var1 >= var17 - 4.0F * var8) {
            this.zKfR2a2tZn();
            return true;
         }

         String var18 = this.searchInput.getText();
         if (var18 != null && !var18.isBlank() && var5 == 0) {
            float[] var19 = this.OzqZapn6cm(var6, var7);
            float var20 = var19[0];
            float var21 = var19[1];
            float var22 = var19[2];
            float var23 = var19[3];
            float var24 = 30.0F * var8;
            float var25 = var21 + 18.0F * var8;
            List var26 = this.ch1mULZboTPN(var18);
            int var27 = Math.min(var26.size(), (int)((var23 - 20.0F * var8) / var24) + 2);

            for (int var28 = 0; var28 < var27 && var28 < var26.size(); var28++) {
               float var29 = var25 + var28 * var24;
               if (var1 >= var20 && var1 <= var20 + var22 && var3 >= var29 && var3 <= var29 + var24 - 2.0F * var8) {
                  this.RmJzwKYq7gR((ECcsUwN5dKYih)var26.get(var28));
                  return true;
               }
            }
         }

         if (var15) {
            float var30 = 5.0F * var8 + var14 + 4.0F * var8;
            float var31 = var16 + 5.0F * var8 * 2.0F;
            this.searchInput.setPosition(var10 + var30, var11);
            this.searchInput.setSize(Math.max(12.0F, var12 - var30 - var31), var13);
            boolean var32 = this.searchInput.mouseClicked(var1, var3, var5);
            if (!var32) {
               this.searchInput.setFocused(true);
            }

            return true;
         } else if (var5 == 0) {
            this.zKfR2a2tZn();
            return false;
         } else {
            return false;
         }
      }
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      double var3 = this.XkkRSFz(var1.x());
      double var5 = this.bUeiIu5UF(var1.y());
      int var7 = var1.button();
      boolean var8 = this.searchOpen;
      if (this.bindingModule != null) {
         if (var7 == 0) {
            this.bindingModule = null;
         } else {
            this.bindingModule.setBind(BGQxgKlDWAZ9mTia.mouse(var7));
            this.bindingModule = null;
         }

         return true;
      } else if (NumberSetting.listeningBindComp instanceof PmeUOlrXFefLfhI var15) {
         var15.mouseClicked(var3, var5, var7, 0.0F, 0.0F);
         return true;
      } else {
         if (MTstzqDQn3QHs.get().isOpen() && MTstzqDQn3QHs.get().mouseClicked(var3, var5, var7)) {
            return true;
         }

         if (this.g8jJolbUGU(var3, var5, var7)) {
            return true;
         }

         float var9 = this.WY8YiAGUeDH();
         float var16 = this.y4JCUXQscJ();
         if (var7 != 0 || !this.sbModules.hitThumb(var3, var5) && !this.sbModules.hitTrack(var3, var5)) {
            if (var7 == 0) {
               for (int var17 = 0; var17 < this.catHitBoxes.size(); var17++) {
                  float[] var18 = this.catHitBoxes.get(var17);
                  if (var3 >= var18[0] && var3 <= var18[0] + var18[2] && var5 >= var18[1] && var5 <= var18[1] + var18[3]) {
                     if (this.selectedCategory != var17) {
                        int var13 = this.selectedCategory;
                        this.selectedCategory = var17;
                        this.fromRectY = this.toRectY;
                        if (var17 < this.catRectPositions.size()) {
                           this.toRectY = this.catRectPositions.get(var17);
                        }

                        this.rectSlideAnim.show();
                        this.pLuO8Q(var13, var17);

                        for (int var14 = 0; var14 < this.catColorAnims.size(); var14++) {
                           if (var14 == var17) {
                              this.catColorAnims.get(var14).show();
                           } else {
                              this.catColorAnims.get(var14).hide();
                           }
                        }
                     }

                     return true;
                  }
               }
            }

            if (this.selectedCategory != THEMES_CAT_INDEX || var8 || this.searchOpen && !this.searchInput.getText().isEmpty()) {
               if (this.selectedCategory != CONFIG_CAT_INDEX || var8 || this.searchOpen && !this.searchInput.getText().isEmpty()) {
                  if (this.selectedCategory != COSMETICS_CAT_INDEX || var8 || this.searchOpen && !this.searchInput.getText().isEmpty()) {
                     this.A7Qch0qEx(var3, var5, var7, var9, var16);
                     return super.mouseClicked(var1, var2);
                  } else {
                     this.cosmeticsPanel.mouseClicked(var3, var5, var7);
                     return true;
                  }
               } else {
                  this.configPanel.mouseClicked(var3, var5, var7);
                  return true;
               }
            } else {
               this.themeSettings.mouseClicked(var3, var5, var7);
               return true;
            }
         } else {
            this.draggingScrollbar = 1;
            this.sbDragTrackY = this.sbModules.trackY;
            this.sbDragTrackH = this.sbModules.trackH;
            this.sbDragThumbH = this.sbModules.thumbH;
            this.sbDragOffset = (float)(var5 - this.sbModules.thumbY);
            if (this.sbModules.hitTrack(var3, var5) && !this.sbModules.hitThumb(var3, var5)) {
               float var11 = ((float)var5 - this.sbModules.trackY - this.sbModules.thumbH / 2.0F)
                  / Math.max(1.0F, this.sbModules.trackH - this.sbModules.thumbH);
               float var12 = Math.max(0.0F, this.sbModules.totalContentH - this.sbModules.viewportH);
               this.moduleTargetScroll = this.moduleScroll = Math.max(0.0F, Math.min(var12, var11 * var12));
               this.sbDragOffset = this.sbModules.thumbH / 2.0F;
            }

            return true;
         }
      }
   }

   public float iqmG1H6() {
      float var1 = 380.0F * this.uYNNfjlL();
      float var2 = Math.max(220.0F, this.shMRusI6() - 32.0F);
      return Math.min(var1, var2);
   }

   public void i0AYgw2sHV() {
      this.pendingModuleScroll = -1.0F;
      this.pendingModuleScrollFrames = 0;
   }

   public void JdHTdCR(float var1, float var2, int var3, String var4, String var5, float var6, float var7) {
      float var8 = 26.0F * var7;
      float var9 = 6.0F * var7;
      float var10 = this.cyJZGi7zx() - var9 * 2.0F;
      float var11 = var2;
      this.catRectPositions.add(var11);
      this.catHitBoxes.add(new float[]{var1 + var9, var11, var10, var8});
      if (this.selectedCategory == var3) {
         float var12 = this.rectSlideAnim.getProgress();
         float var13 = this.fromRectY + (this.toRectY - this.fromRectY) * var12;
         GuiRenderUtil.rect(var1 + var9, var13, var10, var8, 7.0F, ColorUtil.rgba(255, 255, 255, Math.round(12.0F * this.animProgress)));
         float var14 = 12.0F * var7;
         GuiRenderUtil.rect(
            var1 + var9 + 1.5F,
            var13 + (var8 - var14) * 0.5F,
            2.0F,
            var14,
            0.0F,
            2.5F,
            2.5F,
            0.0F,
            myMaIxHZYp(this.accentColor, this.FMR1snV9(this.animProgress))
         );
      }

      float var18 = this.catColorAnims.get(var3).getProgress();
      int var19 = ColorUtil.rgba(130, 132, 140, this.FMR1snV9(this.animProgress));
      int var20 = ColorUtil.lerpColor(var19, myMaIxHZYp(this.accentColor, this.FMR1snV9(this.animProgress)), var18);
      float var15 = 14.0F * var7;
      float var16 = var11 + var8 * 0.5F;
      float var17 = var1 + var9 + (var10 - var15) * 0.5F;
      JGflFl5xwcndng.icon(var5, var17, var16 - var15 * 0.5F, var15, var20);
   }

   public void WTH3QqNcuh() {
      try {
         HQYMOA2zFW var1 = HQYMOA2zFW.current();
         this.accentColor = var1.accentColor;
         NumberSetting.themeAccent = this.accentColor;
      } catch (Throwable var2) {
         this.accentColor = ColorUtil.rgba(120, 180, 255, 255);
         NumberSetting.themeAccent = this.accentColor;
      }
   }

   public void w9GDqwz6p() {
      this.configPanel.savePreset();
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (MTstzqDQn3QHs.get().isOpen()) {
         return true;
      }

      float var9 = this.XkkRSFz(var1);
      float var10 = this.bUeiIu5UF(var3);
      float var11 = this.WY8YiAGUeDH();
      float var12 = this.y4JCUXQscJ();
      float[] var13 = this.OzqZapn6cm(var11, var12);
      float var14 = var13[4];
      float var15 = var13[5];
      float var16 = var13[6];
      float var17 = var13[7];
      if (!(var9 < var14) && !(var9 > var14 + var16) && !(var10 < var15) && !(var10 > var15 + var17)) {
         float var18 = 42.0F;
         if (this.selectedCategory == THEMES_CAT_INDEX && this.searchInput.getText().isEmpty()) {
            return this.themeSettings.mouseScrolled(var7);
         }

         if (this.selectedCategory == CONFIG_CAT_INDEX && this.searchInput.getText().isEmpty()) {
            return this.configPanel.mouseScrolled(var7);
         }

         if (this.selectedCategory == COSMETICS_CAT_INDEX && this.searchInput.getText().isEmpty()) {
            return this.cosmeticsPanel.mouseScrolled(var7);
         }

         this.i0AYgw2sHV();
         this.moduleTargetScroll = Math.max(0.0F, this.moduleTargetScroll - (float)var7 * var18);
         return true;
      } else {
         return false;
      }
   }

   public void sxM62hSgIjTo(float var1, boolean var2) {
      if (var2) {
         if (Math.abs(var1 - this.moduleScroll) < 0.15F) {
            this.moduleScroll = var1;
         } else {
            this.moduleScroll = this.moduleScroll + (var1 - this.moduleScroll) * 0.22F;
         }
      }
   }

   public int FMR1snV9(float var1) {
      return Math.round(255.0F * var1);
   }

   public boolean keyPressed(KeyInput var1) {
      int var2 = var1.key();
      int var3 = var1.scancode();
      int var4 = var1.modifiers();
      if (this.bindingModule != null) {
         if (var2 != 256 && var2 != 261 && var2 != 259) {
            this.bindingModule.setBind(BGQxgKlDWAZ9mTia.keyboard(var2));
         } else {
            this.bindingModule.setBind(BGQxgKlDWAZ9mTia.NONE);
         }

         this.bindingModule = null;
         return true;
      } else if (!(NumberSetting.listeningBindComp instanceof PmeUOlrXFefLfhI var5)) {
         if (var2 == 256) {
            if (this.searchOpen) {
               this.zKfR2a2tZn();
               return true;
            } else if (this.configNameInput.isFocused()) {
               this.configNameInput.setFocused(false);
               return true;
            } else {
               this.mc.setScreen(null);
               return true;
            }
         } else {
            if (this.searchOpen && this.searchInput.isFocused()) {
               return this.searchInput.keyPressed(var2, var3, var4);
            }

            if (this.configNameInput.isFocused()) {
               if (var2 == 257) {
                  this.w9GDqwz6p();
                  return true;
               } else {
                  return this.configNameInput.keyPressed(var2, var3, var4);
               }
            } else if (MTstzqDQn3QHs.get().isOpen()) {
               MTstzqDQn3QHs.get().keyPressed(var2, var3, var4);
               return true;
            } else {
               return OjIZgjhZCIC.editing != null && OjIZgjhZCIC.editing.keyPressed(var2, var3, var4) ? true : super.keyPressed(var1);
            }
         }
      } else {
         if (var2 != 256 && var2 != 261 && var2 != 259) {
            var5.applyBind(BGQxgKlDWAZ9mTia.keyboard(var2));
         } else {
            var5.applyBind(BGQxgKlDWAZ9mTia.NONE);
         }

         return true;
      }
   }

   public void pLuO8Q(int var1, int var2) {
      this.YJVVUdGdr5tj(var1);
      this.KrPD2LII1(var2);
      this.contentEnterDir = var2 >= var1 ? 1.0F : -1.0F;
      this.contentAnim.setImmediate(false);
      this.contentAnim.show();
      if (var2 == COSMETICS_CAT_INDEX) {
         this.cosmeticsPanel.reset();
         this.cosmeticsPanel.setScroll(savedCosmeticsScroll);
      }

      if (var2 == THEMES_CAT_INDEX && this.themeSettings != null) {
         this.themeSettings.mouseReleased();
      }

      MTstzqDQn3QHs.get().close();
   }

   public void nyJ8iIFI9Hlo(b2bAM7idAmv var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      if (var7 <= 0.5F) {
         var1.clear();
      } else {
         float var8 = Math.max(24.0F, var5 * (var5 / (var5 + var7)));
         float var9 = Math.max(1.0F, var5 - var8);
         float var10 = var3 + var6 / var7 * var9;
         var1.set(var2, var3, var4, var5, var10, var8, var5 + var7, var5);
         int var11 = ColorUtil.rgba(255, 255, 255, Math.round(10.0F * this.animProgress));
         int var12 = ColorUtil.rgba(255, 255, 255, Math.round(40.0F * this.animProgress));
         GuiRenderUtil.rect(var2, var3, var4, var5, var4 / 2.0F, var11);
         GuiRenderUtil.rect(var2, var10, var4, var8, var4 / 2.0F, var12);
      }
   }

   public void Re3V1pOE(float var1, float var2) {
      this.catHitBoxes.clear();
      this.catRectPositions.clear();
      float var3 = this.uYNNfjlL();
      float var4 = var2 + 10.0F * var3;
      float var5 = 28.0F * var3;
      float var6 = 10.0F * var3;
      float var7 = this.LaMUkIZ();
      float var8 = this.UGpZS4() + var7 + 8.0F * var3;
      float var9 = Math.max(20.0F, this.iqmG1H6() - var8 - 4.0F * var3);
      GuiRenderUtil.pushScissor(null, var1 + 1.0F, var2 + 4.0F * var3, this.cyJZGi7zx() - 2.0F, var9);

      while (this.catColorAnims.size() < TOTAL_CATS) {
         this.catColorAnims.add(new jodMFxaV2CR(250L));
      }

      int var10 = 0;

      for (Category var14 : Category.values()) {
         this.xYdtTCu(var1, var4, var10, var14.getDisplayName(), var14.icon(), var6, var3);
         var4 += var5;
         var10++;
      }

      var4 += 8.0F * var3;

      for (int var16 = 0; var16 < CLIENT_CATS.length; var16++) {
         this.JdHTdCR(var1, var4, var10, CLIENT_CATS[var16], CLIENT_CAT_ICON_PATHS[var16], var6, var3);
         var4 += var5;
         var10++;
      }

      GuiRenderUtil.popScissor(null);
      if (!this.catRectPositions.isEmpty() && this.selectedCategory >= 0 && this.selectedCategory < this.catRectPositions.size()) {
         float var17 = this.catRectPositions.get(this.selectedCategory);
         if (!this.rectPositionInitialized) {
            this.fromRectY = this.toRectY = var17;
            this.rectPositionInitialized = true;
         } else if (Math.abs(this.toRectY - var17) > 0.5F) {
            this.fromRectY = this.fromRectY + (this.toRectY - this.fromRectY) * this.rectSlideAnim.getProgress();
            this.toRectY = var17;
            this.rectSlideAnim.show();
         }
      }
   }

   public static int bN56V0DMdd(int var0) {
      if (var0 < 0) {
         return 0;
      } else {
         return var0 >= TOTAL_CATS ? TOTAL_CATS - 1 : var0;
      }
   }

   public void A7Qch0qEx(double var1, double var3, int var5, float var6, float var7) {
      if (!this.searchOpen) {
         float var8 = this.uYNNfjlL();
         NumberSetting.setLayoutScale(var8);
         float[] var9 = this.OzqZapn6cm(var6, var7);
         float var10 = var9[0];
         float var11 = var9[1] + this.oFqOqTM();
         float var12 = var9[2];
         float var13 = var9[3];
         float var14 = 5.0F * var8;
         float var15 = (var12 - var14 * 2.0F) / 3.0F;
         float var16 = 28.0F * var8;
         float var17 = 5.0F * var8;
         float var18 = 1.0F * var8;
         List var19 = this.ZCk3Dkr();
         if (!var19.isEmpty()) {
            float var20 = var9[1];
            if (!(var1 < var10) && !(var1 > var10 + var12) && !(var3 < var20) && !(var3 > var20 + var13)) {
               float[] var21 = new float[3];
               Arrays.fill(var21, var11 - this.moduleScroll);

               for (int var22 = 0; var22 < var19.size(); var22++) {
                  Module var23 = (Module)var19.get(var22);
                  int var24 = gLDkNAbC9A(var21);
                  float var25 = this.cPArzTGIOoM(var23, var15);
                  float var26 = var25 > 0.0F ? var16 + var18 + var25 : var16;
                  float var27 = var10 + var24 * (var15 + var14);
                  float var28 = var21[var24];
                  var21[var24] += var26 + var17;
                  boolean var29 = var1 >= var27 && var1 <= var27 + var15 && var3 >= var28 && var3 <= var28 + var26;
                  if (var29) {
                     float var30 = var28 + var16 * 0.5F;
                     float var31 = 22.0F * var8 * 0.92F;
                     float var32 = 13.0F * var8 * 0.92F;
                     float var33 = var27 + var15 - var31 - 8.0F * var8;
                     float var34 = var30 - var32 * 0.5F;
                     if (var5 == 0 && var1 >= var33 - 2.0F && var1 <= var33 + var31 + 2.0F && var3 >= var34 - 2.0F && var3 <= var34 + var32 + 2.0F) {
                        var23.toggle();
                        return;
                     }

                     String var35 = var23.getBind() != null ? var23.getBind().getDisplayName() : "";
                     boolean var36 = var35 != null && !var35.isEmpty() && !var35.equalsIgnoreCase("NONE");
                     boolean var37 = this.bindingModule == var23;
                     if (var36 || var37) {
                        String var38 = var37 ? "..." : var35;
                        float var39 = 8.0F * var8;
                        float var40 = 14.0F * var8;
                        float var41 = GuiRenderUtil.textWidth(FontFamily.INTER_SEMI, var38, var39);
                        float var42 = Math.max(var40, var41 + 8.0F * var8);
                        float var43 = var33 - var42 - 6.0F * var8;
                        float var44 = var30 - var40 * 0.5F;
                        if (var1 >= var43 && var1 <= var43 + var42 && var3 >= var44 && var3 <= var44 + var40) {
                           if (var5 == 0 || var5 == 2) {
                              this.bindingModule = var23;
                           } else if (var5 == 1) {
                              var23.setBind(BGQxgKlDWAZ9mTia.NONE);
                           }

                           return;
                        }
                     }

                     if (var5 != 2 && this.z8MdaSd7TQG(var23)) {
                        float var45 = var28 + var16 + var18;
                        if (var3 >= var45 && this.KStptQw9j(var23, var1, var3, var5, var27, var45, var15)) {
                           return;
                        }
                     }

                     if (var3 >= var28 && var3 <= var28 + var16) {
                        if (var5 == 0) {
                           var23.toggle();
                        } else if (var5 == 2) {
                           this.bindingModule = var23;
                           NumberSetting.listeningBindComp = null;
                        } else if (var5 == 1) {
                           var23.setBind(BGQxgKlDWAZ9mTia.NONE);
                        }

                        return;
                     }
                  }
               }
            }
         }
      }
   }

   public static float MnPIUBQfj(float var0) {
      float var1 = Math.max(0.0F, Math.min(1.0F, var0));
      float var2 = 1.0F - var1;
      return 1.0F - var2 * var2 * var2;
   }

   public List<ECcsUwN5dKYih> ch1mULZboTPN(String var1) {
      if (this.mm != null && var1 != null && !var1.isBlank()) {
         String var2 = var1.toLowerCase(Locale.ROOT).replaceAll("\\s+", "");
         ArrayList var3 = new ArrayList();

         for (Module var5 : this.mm.getModules()) {
            String var6 = var5.getName().toLowerCase(Locale.ROOT).replaceAll("\\s+", "");
            boolean var7 = var6.equals(var2);
            boolean var8 = var6.startsWith(var2);
            boolean var9 = var6.contains(var2);
            if (var7 || var8 || var9) {
               var3.add(new ECcsUwN5dKYih(var5, null, var7, var8));
            }

            for (Setting var11 : var5.getSettings()) {
               if (var11.getName() != null) {
                  String var12 = var11.getName().toLowerCase(Locale.ROOT).replaceAll("\\s+", "");
                  String var13 = var11.getDescription() == null
                     ? ""
                     : var11.getDescription().toLowerCase(Locale.ROOT).replaceAll("\\s+", "");
                  boolean var14 = var12.equals(var2);
                  boolean var15 = var12.startsWith(var2);
                  boolean var16 = var12.contains(var2) || var13.contains(var2);
                  if (var14 || var15 || var16) {
                     var3.add(new ECcsUwN5dKYih(var5, var11, var14, var15));
                  }
               }
            }
         }

         var3.sort((var0, var1x) -> {
            if (((ECcsUwN5dKYih)var0).exact != ((ECcsUwN5dKYih)var1x).exact) {
               return ((ECcsUwN5dKYih)var0).exact ? -1 : 1;
            }

            if (((ECcsUwN5dKYih)var0).startsWith != ((ECcsUwN5dKYih)var1x).startsWith) {
               return ((ECcsUwN5dKYih)var0).startsWith ? -1 : 1;
            }

            if (((ECcsUwN5dKYih)var0).isSetting() != ((ECcsUwN5dKYih)var1x).isSetting()) {
               return ((ECcsUwN5dKYih)var0).isSetting() ? 1 : -1;
            }

            String var2x = ((ECcsUwN5dKYih)var0).isSetting() ? ((ECcsUwN5dKYih)var0).setting.getName() : ((ECcsUwN5dKYih)var0).module.getName();
            String var3x = ((ECcsUwN5dKYih)var1x).isSetting() ? ((ECcsUwN5dKYih)var1x).setting.getName() : ((ECcsUwN5dKYih)var1x).module.getName();
            return var2x.compareToIgnoreCase(var3x);
         });
         return var3;
      } else {
         return Collections.emptyList();
      }
   }

   public float bp41kxqu2Cu() {
      return 44.0F * this.uYNNfjlL();
   }

   public void wpwSPbWQrvY(DrawContext var1, float var2, float var3) {
      float[] var4 = this.OzqZapn6cm(var2, var3);
      float var5 = this.oFqOqTM();
      float var6 = this.xcrkkb();
      float var7 = var4[0];
      float var8 = var4[1] + var5;
      float var9 = var4[2];
      float var10 = var4[3];
      int var11 = (int)this.XkkRSFz(this.mc.mouse.getX() * this.mc.getWindow().getScaledWidth() / this.mc.getWindow().getWidth());
      int var12 = (int)this.bUeiIu5UF(this.mc.mouse.getY() * this.mc.getWindow().getScaledHeight() / this.mc.getWindow().getHeight());
      this.configPanel.render(var7, var8, var9, var10, this.animProgress * Math.max(0.2F, var6), this.uYNNfjlL(), this.accentColor, var11, var12);
   }

   public String qnTqTkEwx() {
      return this.selectedCategory < Category.values().length ? Category.values()[this.selectedCategory].icon() : "";
   }

   public float zuBSpaODnZ(double var1) {
      return (float)WXd8WYDVZT8aKHy6OO.unprojectX(var1, this.openCamX, this.M2abSKnmBrC() * 0.5F, this.openEffectScale);
   }

   public void removed() {
      this.bTaPQRqx();
      super.removed();
   }

   public void zKfR2a2tZn() {
      this.searchOpen = false;
      this.searchExpandAnim.hide();
      this.searchInput.setFocused(false);
      this.searchInput.setText("");
      this.prevSearchQuery = "";
   }

   public float XkkRSFz(double var1) {
      return this.zuBSpaODnZ(GuiRenderUtil.guiToFixed(var1));
   }

   public List<Module> Vs6MESrZm(String var1) {
      return this.ch1mULZboTPN(var1).stream().map(var0 -> var0.module).distinct().collect(Collectors.toList());
   }

   public float y4JCUXQscJ() {
      return (this.shMRusI6() - this.iqmG1H6()) * 0.5F;
   }

   public float xcrkkb() {
      return this.contentAnim.getProgress();
   }

   public void mjfZx9rF9Hx(DrawContext var1, float var2, float var3) {
      float var4 = this.uYNNfjlL();
      float[] var5 = this.ilwvi69X(var2, var3);
      float var6 = var5[0];
      float var7 = var5[1];
      float var8 = var5[2];
      float var9 = var5[3];
      float var10 = var5[4];
      float var11 = this.animProgress;
      float var12 = this.xVznpJp();
      if (this.searchOpen) {
         this.searchExpandAnim.show();
      } else {
         this.searchExpandAnim.hide();
      }

      boolean var13 = this.searchInput.isFocused();
      int var14 = ColorUtil.rgba(255, 255, 255, Math.round((9.0F + 6.0F * var12) * var11));
      int var15 = var13
         ? myMaIxHZYp(this.accentColor, Math.round(150.0F * var11))
         : ColorUtil.rgba(255, 255, 255, Math.round((18.0F + 10.0F * var12) * var11));
      GuiRenderUtil.rect(var6, var7, var8, var9, 3.0F, var14);
      GuiRenderUtil.outline(var6, var7, var8, var9, 3.0F, 0.85F, var15);
      float var16 = var6 + 5.0F * var4;
      float var17 = var7 + (var9 - var10) * 0.5F;
      JGflFl5xwcndng.icon(
         "cataclysm:icons/menu/new/search.png",
         var16,
         var17,
         var10,
         myMaIxHZYp(var13 ? this.accentColor : ColorUtil.rgba(150, 154, 165, 255), Math.round(255.0F * var11))
      );
      float var18 = 5.0F * var4 + var10 + 4.0F * var4;
      float var19 = var6 + var18;
      float var20 = 8.0F * var4;
      if (!this.searchOpen) {
         float var24 = var7 + (var9 - var20) * 0.5F;
         float var25 = GuiRenderUtil.textWidth(FontFamily.INTER_MEDIUM, "click to search", var20);
         float var26 = var6 + (var8 - var25) * 0.5F;
         GuiRenderUtil.text(
            FontFamily.INTER_MEDIUM,
            "click to search",
            var26,
            var24,
            var20,
            ColorUtil.rgba(128, 132, 143, Math.round(215.0F * var11))
         );
      } else {
         float var21 = 8.0F * var4;
         float var22 = var6 + var8 - var21 - 5.0F * var4;
         JGflFl5xwcndng.icon(
            "cataclysm:icons/menu/new/cross.png", var22, var7 + (var9 - var21) * 0.5F, var21, ColorUtil.rgba(170, 100, 100, Math.round(220.0F * var11))
         );
         float var23 = var21 + 5.0F * var4 * 2.0F;
         this.searchInput.setTextSize(var20);
         this.searchInput.setPlaceholder("");
         this.searchInput.setPosition(var19, var7);
         this.searchInput.setSize(Math.max(12.0F, var8 - var18 - var23), var9);
         this.searchInput.render(var1);
      }
   }

   public float iKmp3E(float var1) {
      long var2 = System.currentTimeMillis() - 0L;
      long var4 = 3000L;
      float var6 = 28.0F;
      float var7 = 24.0F;
      if (var2 < var4) {
         return 0.0F;
      }

      float var8 = (float)(var2 - var4) / 1000.0F;
      float var9 = var1 + var7;
      float var10 = var8 * var6;
      return var10 % var9;
   }

   public void WXZttXoq(float var1, float var2) {
      float var3 = this.animProgress;
      float var4 = this.cyJZGi7zx();
      float var5 = this.bp41kxqu2Cu();
      float var6 = this.fKtzECh5eN();
      float var7 = this.iqmG1H6();
      float var8 = this.UGpZS4();
      float var9 = 0.85F;
      float var10 = Math.max(0.0F, var8 - var9);
      int var11 = ColorUtil.rgba(0, 0, 0, Math.round(110.0F * var3));
      GuiRenderUtil.rect(var1 + var9, var2 + var9, var4 - var9, var7 - var9 * 2.0F, var10, 0.0F, 0.0F, var10, var11);
      int var12 = ColorUtil.rgba(0, 0, 0, Math.round(85.0F * var3));
      GuiRenderUtil.rect(var1 + var4, var2 + var9, var6 - var4 - var9, var5 - var9, 0.0F, var10, 0.0F, 0.0F, var12);
      float var13 = var2 + var5;
      float var14 = var7 - var5;
      int var15 = ColorUtil.rgba(0, 0, 0, Math.round(48.0F * var3));
      GuiRenderUtil.rect(var1 + var4, var13, var6 - var4 - var9, var14 - var9, 0.0F, 0.0F, var10, 0.0F, var15);
      float var16 = Math.max(var8 * 0.7F, 7.0F);
      float var17 = Math.max(var8 * 0.55F, 5.0F);
      int var18 = ColorUtil.rgba(95, 97, 105, Math.round(55.0F * var3));
      GuiRenderUtil.rect(var1 + var4, var2 + var16, 1.0F, Math.max(1.0F, var7 - var16 * 2.0F), var18);
      GuiRenderUtil.rect(var1 + var4 + 1.0F, var2 + var5, Math.max(1.0F, var6 - var4 - 1.0F - var17), 1.0F, var18);
   }

   public String EX44ho() {
      if (this.selectedCategory < Category.values().length) {
         return Category.values()[this.selectedCategory].getDisplayName();
      }

      int var1 = this.selectedCategory - Category.values().length;
      return var1 >= 0 && var1 < CLIENT_CATS.length ? CLIENT_CATS[var1] : "";
   }

   public float fKtzECh5eN() {
      float var1 = 720.0F * this.uYNNfjlL();
      float var2 = Math.max(280.0F, this.M2abSKnmBrC() - 32.0F);
      return Math.min(var1, var2);
   }

   public float KAHvQTy(float var1, float var2) {
      return var1 - var2 * 0.5F + 1.0F * this.uYNNfjlL();
   }

   public float[] ilwvi69X(float var1, float var2) {
      float var3 = this.uYNNfjlL();
      float var4 = 24.0F * var3;
      float var5 = 10.0F * var3;
      float var6 = this.cyJZGi7zx();
      float var7 = this.fKtzECh5eN() - var6;
      float var8 = Math.max(120.0F * var3, var7 - 96.0F * var3 * 2.0F - var5 * 2.0F);
      float var9 = Math.min(var8, Math.max(95.0F * var3, var7 * 0.23F));
      float var10 = var1 + var6 + (var7 - var9) * 0.5F;
      float var11 = var2 + (this.bp41kxqu2Cu() - var4) * 0.5F;
      return new float[]{var10, var11, var9, var4, 9.5F * var3};
   }

   public void VmDfRLzBujey(DrawContext var1, float var2, float var3) {
      float[] var4 = this.OzqZapn6cm(var2, var3);
      float var5 = this.oFqOqTM();
      float var6 = this.xcrkkb();
      float var7 = var4[0];
      float var8 = var4[1] + var5;
      float var9 = var4[2];
      float var10 = var4[3];
      int var11 = (int)this.XkkRSFz(this.mc.mouse.getX() * this.mc.getWindow().getScaledWidth() / this.mc.getWindow().getWidth());
      int var12 = (int)this.bUeiIu5UF(this.mc.mouse.getY() * this.mc.getWindow().getScaledHeight() / this.mc.getWindow().getHeight());
      this.themeSettings.render(var1, var7, var8, var9, var10, this.animProgress * Math.max(0.2F, var6), this.uYNNfjlL(), var11, var12);
   }

   public float UGpZS4() {
      return 12.0F * Math.max(0.85F, Math.min(1.2F, this.uYNNfjlL()));
   }

   public boolean z8MdaSd7TQG(Module var1) {
      for (Setting var3 : var1.getSettings()) {
         NumberSetting var4 = this.xUWoSSCPoZp(var1, var3, 100.0F);
         if (var4.getVisibilityAlpha() > 0.01F) {
            return true;
         }
      }

      return false;
   }

   public void zEKAD6SACaXS(FontFamily var1, String var2, float var3, float var4, float var5, int var6, float var7) {
      if (var2 != null && !var2.isEmpty() && !(var7 <= 4.0F)) {
         float var8 = GuiRenderUtil.textWidth(var1, var2, var5);
         if (var8 <= var7) {
            GuiRenderUtil.text(var1, var2, var3, var4, var5, var6);
         } else {
            String var9 = "...";
            float var10 = GuiRenderUtil.textWidth(var1, var9, var5);
            String var11 = var2;

            while (var11.length() > 1 && GuiRenderUtil.textWidth(var1, var11, var5) + var10 > var7) {
               var11 = var11.substring(0, var11.length() - 1);
            }

            GuiRenderUtil.text(var1, var11 + var9, var3, var4, var5, var6);
         }
      }
   }

   public void ItDtEiOXL(float var1) {
      if (Math.abs(var1 - this.themesScroll) < 0.15F) {
         this.themesScroll = var1;
      } else {
         this.themesScroll = this.themesScroll + (var1 - this.themesScroll) * 0.22F;
      }
   }

   public void EqKQjx(DrawContext var1, float var2, float var3) {
      float[] var4 = this.OzqZapn6cm(var2, var3);
      float var5 = this.oFqOqTM();
      float var6 = this.xcrkkb();
      int var7 = (int)this.XkkRSFz(this.mc.mouse.getX() * this.mc.getWindow().getScaledWidth() / this.mc.getWindow().getWidth());
      int var8 = (int)this.bUeiIu5UF(this.mc.mouse.getY() * this.mc.getWindow().getScaledHeight() / this.mc.getWindow().getHeight());
      this.cosmeticsPanel
         .render(var1, var4[0], var4[1] + var5, var4[2], var4[3], this.animProgress * Math.max(0.2F, var6), this.uYNNfjlL(), this.accentColor, var7, var8);
   }

   public void uG3OEYW0XUg(float var1, float var2) {
      float var3 = this.bp41kxqu2Cu();
      float var4 = this.uYNNfjlL();
      String var5 = this.EX44ho();
      float var6 = MnPIUBQfj(this.xcrkkb());
      float var7 = this.OzqZapn6cm(var1, var2)[0] + (1.0F - var6) * 10.0F * var4;
      float var8 = 11.0F * var4;
      float var9 = var2 + var3 * 0.5F + (1.0F - var6) * 4.0F * var4 * this.contentEnterDir;
      float var10 = var8;
      String var11 = this.GUxt8tW1jP();
      float var12 = this.animProgress * var6;
      if (var11 != null) {
         JGflFl5xwcndng.icon(var11, var7, var9 - var8 * 0.5F, var8, myMaIxHZYp(this.accentColor, this.FMR1snV9(var12)));
      } else {
         String var13 = this.qnTqTkEwx();
         var10 = GuiRenderUtil.textWidth(FontFamily.MAINMENUSCREEN, var13, 9.0F * var4);
         float var14 = 1.4F * var4;
         GuiRenderUtil.text(
            FontFamily.MAINMENUSCREEN, var13, var7, var9 - 9.0F * var4 * 0.5F + var14, 9.0F * var4, myMaIxHZYp(this.accentColor, this.FMR1snV9(var12))
         );
      }

      float var15 = var7 + var10 + 6.0F * var4;
      float var16 = 11.5F * var4;
      GuiRenderUtil.text(FontFamily.INTER_SEMI, var5, var15, this.KAHvQTy(var9, var16), var16, ColorUtil.rgba(240, 240, 245, this.FMR1snV9(var12)));
   }

   public float M2abSKnmBrC() {
      return GuiRenderUtil.getFixedScaledWidth();
   }

   public boolean shouldPause() {
      return false;
   }

   public float[] OzqZapn6cm(float var1, float var2) {
      float var3 = this.cyJZGi7zx();
      float var4 = this.bp41kxqu2Cu();
      float var5 = this.fKtzECh5eN();
      float var6 = this.iqmG1H6();
      float var7 = 8.0F * this.uYNNfjlL();
      float var8 = this.UGpZS4() * 0.45F;
      float var9 = var1 + var3 + 1.5F;
      float var10 = var2 + var4 + 1.5F;
      float var11 = var5 - var3 - 1.5F - var8;
      float var12 = var6 - var4 - 1.5F - var8;
      float var13 = var9 + var7;
      float var14 = var10 + var7;
      float var15 = var11 - var7 * 2.0F - 4.0F - 5.0F;
      float var16 = var12 - var7 * 2.0F;
      return new float[]{var13, var14, var15, var16, var9, var10, var11, var12};
   }

   public float drjslQ0(double var1) {
      return (float)WXd8WYDVZT8aKHy6OO.unprojectY(var1, this.openCamY, this.shMRusI6() * 0.5F, this.openEffectScale);
   }

   public void xYdtTCu(float var1, float var2, int var3, String var4, String var5, float var6, float var7) {
      float var8 = 26.0F * var7;
      float var9 = 6.0F * var7;
      float var10 = this.cyJZGi7zx() - var9 * 2.0F;
      float var11 = var2;
      this.catRectPositions.add(var11);
      this.catHitBoxes.add(new float[]{var1 + var9, var11, var10, var8});
      if (this.selectedCategory == var3) {
         float var12 = this.rectSlideAnim.getProgress();
         float var13 = this.fromRectY + (this.toRectY - this.fromRectY) * var12;
         GuiRenderUtil.rect(var1 + var9, var13, var10, var8, 7.0F, ColorUtil.rgba(255, 255, 255, Math.round(12.0F * this.animProgress)));
         float var14 = 12.0F * var7;
         GuiRenderUtil.rect(
            var1 + var9 + 1.5F,
            var13 + (var8 - var14) * 0.5F,
            2.0F,
            var14,
            0.0F,
            2.5F,
            2.5F,
            0.0F,
            myMaIxHZYp(this.accentColor, this.FMR1snV9(this.animProgress))
         );
      }

      float var20 = this.catColorAnims.get(var3).getProgress();
      int var21 = ColorUtil.rgba(130, 132, 140, this.FMR1snV9(this.animProgress));
      int var22 = ColorUtil.lerpColor(var21, myMaIxHZYp(this.accentColor, this.FMR1snV9(this.animProgress)), var20);
      float var15 = 13.0F * var7;
      float var16 = GuiRenderUtil.textWidth(FontFamily.MAINMENUSCREEN, var5, var15);
      float var17 = var11 + var8 * 0.5F;
      float var18 = var1 + var9 + (var10 - var16) * 0.5F;
      float var19 = 1.4F * var7;
      GuiRenderUtil.text(FontFamily.MAINMENUSCREEN, var5, var18, var17 - var15 * 0.5F + var19, var15, var22);
   }

   public String xinewR7c(Setting<?> var1) {
      if (var1 == null) {
         return "cataclysm:icons/menu/new/frame.png";
      }

      return switch (var1.getType()) {
         case BOOLEAN -> "cataclysm:icons/menu/new/checkmark.png";
         case NUMBER -> "cataclysm:icons/menu/new/slider.png";
         case MODE -> "cataclysm:icons/menu/new/enum.png";
         case MULTI_MODE -> "cataclysm:icons/menu/new/multienum.png";
         case BIND -> "cataclysm:icons/menu/new/keyboard.png";
         case STRING -> "cataclysm:icons/menu/new/text.png";
         case COLOR -> "cataclysm:icons/menu/new/brush.png";
         case BUTTON -> "cataclysm:icons/menu/new/click.png";
      };
   }

   public float WY8YiAGUeDH() {
      return (this.M2abSKnmBrC() - this.fKtzECh5eN()) * 0.5F;
   }

   public static int gLDkNAbC9A(float[] var0) {
      int var1 = 0;

      for (int var2 = 1; var2 < var0.length; var2++) {
         if (var0[var2] < var0[var1]) {
            var1 = var2;
         }
      }

      return var1;
   }

   public float oFqOqTM() {
      float var1 = MnPIUBQfj(this.xcrkkb());
      return (1.0F - var1) * 10.0F * this.contentEnterDir;
   }

   public float shMRusI6() {
      return GuiRenderUtil.getFixedScaledHeight();
   }

   public void YJVVUdGdr5tj(int var1) {
      var1 = bN56V0DMdd(var1);
      if (var1 == THEMES_CAT_INDEX) {
         if (this.themeSettings != null) {
            savedThemesScroll = this.themeSettings.getScroll();
         }
      } else if (var1 == CONFIG_CAT_INDEX) {
         if (this.configPanel != null) {
            savedConfigScroll = this.configPanel.getScroll();
         }
      } else if (var1 == COSMETICS_CAT_INDEX) {
         savedCosmeticsScroll = this.cosmeticsPanel.getScroll();
      } else {
         savedModuleScrollByCat[var1] = Math.max(this.moduleTargetScroll, this.moduleScroll);
      }
   }

   public float cPArzTGIOoM(Module var1, float var2) {
      float var3 = this.uYNNfjlL();
      float var4 = var2 - 5.0F * var3 * 2.0F;
      float var5 = 0.0F;

      for (Setting var7 : var1.getSettings()) {
         NumberSetting var8 = this.xUWoSSCPoZp(var1, var7, var4);
         float var9 = var8.getVisibilityAlpha();
         if (!(var9 <= 0.01F)) {
            float var10 = var8.getHeight() * var9;
            if (!(var10 <= 0.01F)) {
               var5 += var10 + 3.0F * var3 * var9;
            }
         }
      }

      if (var5 > 0.0F) {
         var5 += 4.0F * var3;
      }

      return var5;
   }

   public void A8dACYhuV(float var1, float var2) {
      float var3 = this.uYNNfjlL();
      float var4 = this.animProgress;
      float var5 = 6.0F * var3;
      float var6 = this.LaMUkIZ();
      float var7 = this.cyJZGi7zx() - var5 * 2.0F;
      float var8 = var1 + var5;
      float var9 = var2 + this.iqmG1H6() - var6 - var5 - 2.0F * var3;
      float var10 = 7.0F * var3;
      GuiRenderUtil.rect(var8, var9, var7, var6, var10, ColorUtil.rgba(255, 255, 255, Math.round(10.0F * var4)));
      GuiRenderUtil.outline(var8, var9, var7, var6, var10, 0.65F, ColorUtil.rgba(255, 255, 255, Math.round(16.0F * var4)));
      float var11 = Math.min(22.0F * var3, Math.min(var7, var6) - 8.0F * var3);
      float var12 = var8 + (var7 - var11) * 0.5F;
      float var13 = var9 + (var6 - var11) * 0.5F;
      int var14 = ColorUtil.rgba(255, 255, 255, this.FMR1snV9(var4));
      String var15 = "Player";

      try {
         if (this.mc.player != null) {
            var15 = this.mc.player.getGameProfile().name();
            if (var15 == null || var15.isEmpty()) {
               var15 = this.mc.player.getName().getString();
            }

            String var16 = this.mc.player.getSkin().body().texturePath().toString();
            GuiRenderUtil.imageUvNearest(var16, var12, var13, var11, var11, 3.5F * var3, 1.0F, 0.125F, 0.125F, 0.25F, 0.25F, var14);
            GuiRenderUtil.imageUvNearest(var16, var12, var13, var11, var11, 3.5F * var3, 1.0F, 0.625F, 0.125F, 0.75F, 0.25F, var14);
         } else {
            GuiRenderUtil.rect(var12, var13, var11, var11, 3.5F * var3, ColorUtil.rgba(60, 62, 70, Math.round(200.0F * var4)));
            String var22 = var15.isEmpty() ? "?" : var15.substring(0, 1).toUpperCase(Locale.US);
            float var17 = 9.0F * var3;
            float var18 = GuiRenderUtil.textWidth(FontFamily.INTER_SEMI, var22, var17);
            GuiRenderUtil.text(
               FontFamily.INTER_SEMI,
               var22,
               var12 + (var11 - var18) * 0.5F,
               var13 + var11 * 0.28F,
               var17,
               ColorUtil.rgba(220, 222, 230, this.FMR1snV9(var4))
            );
         }
      } catch (Throwable var19) {
         GuiRenderUtil.rect(var12, var13, var11, var11, 3.5F * var3, ColorUtil.rgba(60, 62, 70, Math.round(200.0F * var4)));
      }
   }
}
