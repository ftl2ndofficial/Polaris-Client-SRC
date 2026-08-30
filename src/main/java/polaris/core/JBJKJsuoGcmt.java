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
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.util.math.MathHelper;

@VaQXV
@esYAbDw
public final class JBJKJsuoGcmt extends r7DHQIEpDxNakpKZ {
   public boolean searchFocused;
   public int mouseX;
   public int visualOffsetX;
   public static final int COLUMN_GAP = 16;
   public int mouseY;
   public boolean searchAllSelected;
   public static final int CARD_GAP = 12;
   public final List<hFB8GKWAPK0Mukl> children = new ArrayList<>();
   public static final float SEARCH_RESULT_TEXT_SIZE = 12.0F;
   public final naHzQcngHZu searchInput;
   public Module triggeredModule;
   public final yieVMzgF77FtF8m scroll;
   public Category cardsCategory;
   public final HPkqEGBOZT categoryAnimation;
   public static final int SEARCH_RESULT_HEIGHT = 34;
   public static final Map<Category, Float> categoryScrollPositions = new EnumMap<>(Category.class);
   public static final int SEARCH_RESULTS_X = 256;
   public static final int SEARCH_RESULT_ICON_SIZE = 12;
   public int[] cardColumns;
   public static final int SEARCH_RESULT_GAP = 8;
   public float scrollOffset;
   public static final int PAGE_PADDING = 16;
   public static final int SEARCH_RESULT_PADDING_X = 14;
   public final StringBuilder searchQuery;
   public final List<hFB8GKWAPK0Mukl> cards = new ArrayList<>();
   public bFutm7QPJaeThOWev state;
   public float transitionProgress;
   public static final int SEARCH_RESULTS_Y = 370;
   public VQqTBtrwqhLuwJ7nGK displayedPage;
   public static final int SEARCH_RESULT_ICON_TEXT_GAP = 8;
   public float visualAlpha;
   public static final int SEARCH_RESULT_RADIUS = 10;
   public static final int SEARCH_RESULTS_WIDTH = 512;
   public int maxContentBottom;
   public static final int CONTENT_BOTTOM = 584;

   public JBJKJsuoGcmt() {
      this.searchQuery = new StringBuilder();
      this.searchInput = new naHzQcngHZu(this.searchQuery::toString, this::tyMOtU0gMth);
      this.categoryAnimation = new HPkqEGBOZT(0.0F, 0.0F, 150L, L5kqOPwP6h.EASE_OUT_QUAD);
      this.displayedPage = VQqTBtrwqhLuwJ7nGK.MODULES;
      this.visualAlpha = 1.0F;
      this.scroll = new yieVMzgF77FtF8m();
      this.maxContentBottom = 560;
      this.categoryAnimation.animate(1.0F, 1.0F, 0L, L5kqOPwP6h.EASE_OUT_QUAD);
   }

   public void pebNTWEPkKV() {
      String var1 = this.tyMOtU0gMth();
      if (!var1.isEmpty()) {
         this.searchQuery.append(var1);
      }
   }

   public static uwxDcxudgh Rd28VsWixri() {
      return SEM94wVxyfftRmvERT.getInstance().getModuleManager();
   }

   public static int EUuZvzKDlDP(Module var0, String var1) {
      String var2 = var0.getName().toLowerCase(Locale.ROOT);
      if (var2.startsWith(var1)) {
         return 0;
      }

      if (var2.contains(var1)) {
         return 1;
      }

      for (Setting var4 : var0.getSettings()) {
         String var5 = var4.getName().toLowerCase(Locale.ROOT);
         String var6 = RYKMgff4LlJgokK.setting(var0.getName(), var4.getName()).toLowerCase(Locale.ROOT);
         if (!var6.startsWith(var1) && !var5.startsWith(var1)) {
            if (!var6.contains(var1) && !var5.contains(var1)) {
               for (String var11 : (var4 instanceof ModeSetting ? java.util.Arrays.asList(((ModeSetting)var4).getModes()) : java.util.List.<String>of())) {
                  if (var11.toLowerCase(Locale.ROOT).contains(var1) || RYKMgff4LlJgokK.option(var11).toLowerCase(Locale.ROOT).contains(var1)) {
                     return 3;
                  }
               }
               continue;
            }

            return 3;
         }

         return 2;
      }

      return !var0.getDescription().toLowerCase(Locale.ROOT).contains(var1)
            && !RYKMgff4LlJgokK.featureDescription(var0.getDescription()).toLowerCase(Locale.ROOT).contains(var1)
         ? Integer.MAX_VALUE
         : 4;
   }

   public void handleScroll(int var1, int var2, double var3) {
      if (this.displayedPage == VQqTBtrwqhLuwJ7nGK.MODULES && this.contains(var1, var2) && var2 > this.y + this.px(56.0F)) {
         for (hFB8GKWAPK0Mukl var6 : this.cards) {
            if (var6.handleScroll(var1, var2, var3)) {
               return;
            }
         }

         this.scroll.scroll(var3, Math.max(0, this.maxContentBottom - 584));
         if (this.cardsCategory != null) {
            categoryScrollPositions.put(this.cardsCategory, (float)this.scroll.getTarget());
         }

         for (hFB8GKWAPK0Mukl var8 : this.cards) {
            var8.closeOverlays();
         }
      }
   }

   public boolean handleMouseButton(int var1, int var2, int var3) {
      if (this.displayedPage == VQqTBtrwqhLuwJ7nGK.SEARCH && this.transitionProgress > 0.05F) {
         if (var3 == 0 && this.searchInput.contains(var1, var2)) {
            this.searchFocused = !this.searchFocused;
            this.searchAllSelected = false;
            return true;
         }

         Module var10 = this.WkDztFZqDAr6(var1, var2);
         if (var10 != null) {
            this.zPKsIvC(var10);
         }

         return this.contains(var1, var2) && var2 >= this.y + this.px(56.0F);
      } else if (this.displayedPage == VQqTBtrwqhLuwJ7nGK.MODULES && !(var2 < this.y + this.px(56.0F))) {
         for (hFB8GKWAPK0Mukl var5 : this.cards) {
            if (var5.handleBindPopupClick(var1, var2, var3)) {
               return true;
            }
         }

         if (!this.contains(var1, var2)) {
            return false;
         }

         if (var3 == 2) {
            for (hFB8GKWAPK0Mukl var14 : this.cards) {
               if (var14.handleMiddleClick(var1, var2)) {
                  this.UdFoboECb(var14);
                  return true;
               }
            }

            return this.contains(var1, var2);
         } else if (var3 == 1) {
            for (hFB8GKWAPK0Mukl var13 : this.cards) {
               if (var13.handleRightClick(var1, var2)) {
                  return true;
               }
            }

            return this.contains(var1, var2);
         } else {
            if (var3 != 0) {
               return this.contains(var1, var2);
            }

            for (hFB8GKWAPK0Mukl var11 : this.cards) {
               if (var11.handleDropdownPopupClick(var1, var2)) {
                  return true;
               }
            }

            for (hFB8GKWAPK0Mukl var12 : this.cards) {
               if (var12.handleClick(var1, var2)) {
                  return true;
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public void goFylrpUvJ(String var1) {
      String var2 = var1 == null ? "" : var1.replaceAll("\\R", " ");
      int var3 = var2.codePointCount(0, var2.length());
      if (var3 > 40) {
         var2 = var2.substring(0, var2.offsetByCodePoints(0, 40));
      }

      this.searchQuery.setLength(0);
      this.searchQuery.append(var2);
      this.searchAllSelected = false;
   }

   public boolean isSearchFocused() {
      return this.isSearchOpen() && this.searchFocused;
   }

   public void zPKsIvC(Module var1) {
      this.searchQuery.setLength(0);
      this.searchFocused = false;
      this.searchAllSelected = false;
      if (var1 instanceof CustomSwordModule) {
         this.state.openPage(VQqTBtrwqhLuwJ7nGK.SWORDS);
      } else {
         this.state.setSelectedCategory(var1.getCategory());
         this.triggeredModule = var1;
         this.state.openPage(VQqTBtrwqhLuwJ7nGK.MODULES);
         this.JJehTpMU();
      }
   }

   public void drag(int var1) {
      for (hFB8GKWAPK0Mukl var3 : this.cards) {
         var3.drag(var1);
      }
   }

   public boolean handleCharacter(int var1) {
      if (this.displayedPage != VQqTBtrwqhLuwJ7nGK.MODULES) {
         return false;
      }

      for (hFB8GKWAPK0Mukl var3 : this.cards) {
         if (var3.handleCharacter(var1)) {
            return true;
         }
      }

      return false;
   }

   public void WTCnfqlYQ(float var1, float var2) {
      GuiRenderUtil.rect(
         this.sx(0.0F),
         this.sy(56.0F),
         this.px(this.width()),
         this.px(this.height() - 56.0F),
         0.0F,
         0.0F,
         this.px(12.0F),
         this.px(12.0F),
         ColorUtil.multAlpha(ThemeColors.OVERLAY, Math.round(218.0F * this.transitionProgress))
      );
      this.textCentered(
         512.0F,
         250.0F,
         22.0F,
         RYKMgff4LlJgokK.ui("Search"),
         ThemeColors.PRIMARY,
         this.transitionProgress,
         FontFamily.SF_PRO_REGULAR
      );
      this.textCentered(
         512.0F,
         282.0F,
         11.0F,
         RYKMgff4LlJgokK.ui("Start typing to find a module or setting."),
         ThemeColors.SECONDARY_DARK,
         this.transitionProgress,
         FontFamily.SF_PRO_REGULAR
      );
      this.searchInput.render(var1, var2);
      float var3 = 256.0F;

      for (Module var5 : this.lRuEfrqME()) {
         float var6 = this.IgnyHLOWB4w(var5);
         if (var3 + var6 > 768.0F) {
            break;
         }

         boolean var7 = this.hit(var1, var2, var3, 370.0F, var6, 34.0F);
         this.GUCfPPW8PiRf(var5, var3, 370.0F, var6, var7);
         var3 += var6 + 8.0F;
      }
   }

   public float IgnyHLOWB4w(Module var1) {
      float var2 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, var1.getName(), this.px(12.0F));
      return 48.0F + var2 / this.scale;
   }

   public void LZQajrn() {
      float var1 = this.categoryAnimation.getValue();
      this.visualAlpha = var1;
      this.visualOffsetX = Math.round(14.0F * (1.0F - var1));
   }

   public void hC1CdkHJtE() {
      this.children.clear();
      short var1 = 320;
      int[] var2 = this.nIYZ3gmDT();
      float var3 = this.categoryAnimation.getValue();

      for (int var4 = 0; var4 < this.cards.size(); var4++) {
         hFB8GKWAPK0Mukl var5 = this.cards.get(var4);
         int var6 = 16 + this.cardColumns[var4] * (var1 + 16);
         float var7 = var4 % 12 * 0.04F;
         float var8 = var7 >= 1.0F ? 1.0F : MathHelper.clamp((var3 - var7) / Math.max(0.01F, 1.0F - var7), 0.0F, 1.0F);
         float var9 = var8;
         int var10 = Math.round(20.0F * (1.0F - var8));
         int var11 = var2[var4] - Math.round(this.scrollOffset) + var10;
         var5.place(this, var6, var11, var1, var9, this.mouseX, this.mouseY, this.visualOffsetX, 640);
         this.children.add(var5);
      }
   }

   public void GUCfPPW8PiRf(Module var1, float var2, float var3, float var4, boolean var5) {
      int var6 = var5 ? ThemeColors.PRIMARY : ThemeColors.ICON;
      this.rect(var2, var3, var4, 34.0F, var5 ? ThemeColors.OUTLINES_MEDIUM : ThemeColors.OUTLINES_SMALL, 10.0F, this.transitionProgress);
      float var7 = var2 + 14.0F;
      String var8 = var1.getCategory() != null ? var1.getCategory().icon() : Category.MISC.icon();
      float var9 = GuiRenderUtil.textWidth(FontFamily.MAINMENUSCREEN, var8, this.px(12.0F)) / Math.max(0.001F, this.scale);
      float var10 = this.centeredTextY(var3 + 17.0F, 12.0F);
      this.text(var7, var10, 12.0F, var8, var6, this.transitionProgress, FontFamily.MAINMENUSCREEN);
      this.text(
         var7 + Math.max(var9, 12.0F) + 8.0F,
         this.centeredTextY(var3 + 17.0F, 12.0F),
         12.0F,
         var1.getName(),
         var6,
         this.transitionProgress,
         FontFamily.SF_PRO_MEDIUM
      );
   }

   public boolean isSearchOpen() {
      return this.state != null && this.state.page() == VQqTBtrwqhLuwJ7nGK.SEARCH;
   }

   public int[] nIYZ3gmDT() {
      int[] var1 = new int[this.cards.size()];
      if (this.cardColumns == null || this.cardColumns.length != this.cards.size()) {
         this.cardColumns = new int[this.cards.size()];
      }

      int[] var2 = new int[]{68, 68, 68};

      for (int var3 = 0; var3 < this.cards.size(); var3++) {
         int var4 = g5Bp11m(var2);
         this.cardColumns[var3] = var4;
         var1[var3] = var2[var4];
         var2[var4] += this.cards.get(var3).designHeight() + 12;
      }

      this.maxContentBottom = Math.max(var2[0], Math.max(var2[1], var2[2]));
      return var1;
   }

   public void appendCodePoint(int var1) {
      if (this.isSearchFocused() && !FdD9LFDooEohwcifNl.shortcutDown() && !Character.isISOControl(var1)) {
         if (this.searchAllSelected) {
            this.searchQuery.setLength(0);
            this.searchAllSelected = false;
         }

         if (this.searchQuery.codePointCount(0, this.searchQuery.length()) < 40) {
            this.searchQuery.appendCodePoint(var1);
         }
      }
   }

   public Module WkDztFZqDAr6(int var1, int var2) {
      float var3 = 256.0F;

      for (Module var5 : this.lRuEfrqME()) {
         float var6 = this.IgnyHLOWB4w(var5);
         if (var3 + var6 > 768.0F) {
            break;
         }

         if (this.hit(var1, var2, var3, 370.0F, var6, 34.0F)) {
            return var5;
         }

         var3 += var6 + 8.0F;
      }

      return null;
   }

   public void yWIPBKcWOwD() {
      if (this.cardsCategory != this.state.selectedCategory()) {
         this.JJehTpMU();
      }
   }

   public void releasePointer() {
      for (hFB8GKWAPK0Mukl var2 : this.cards) {
         var2.releasePointer();
      }
   }

   public void UdFoboECb(hFB8GKWAPK0Mukl var1) {
      for (hFB8GKWAPK0Mukl var3 : this.cards) {
         if (var3 != var1) {
            var3.closeBindPopup();
         }
      }
   }

   public String tyMOtU0gMth() {
      String var1 = this.searchQuery.toString();
      if (!var1.isEmpty() && var1.equals(var1.trim())) {
         String var2 = var1.toLowerCase(Locale.ROOT);
         return Rd28VsWixri()
            .getModules()
            .stream()
            .map(Module::getName)
            .filter(var2x -> var2x.length() > var1.length() && var2x.toLowerCase(Locale.ROOT).startsWith(var2))
            .sorted(String.CASE_INSENSITIVE_ORDER)
            .map(var1x -> var1x.substring(var1.length()))
            .findFirst()
            .orElse("");
      } else {
         return "";
      }
   }

   public void layout(r7DHQIEpDxNakpKZ var1, bFutm7QPJaeThOWev var2, int var3, int var4) {
      this.attach(var1, var1.x, var1.y, var1.width(), var1.height());
      this.state = var2;
      this.displayedPage = var2.displayPage();
      this.transitionProgress = var2.pageProgress();
      if (var2.page() != VQqTBtrwqhLuwJ7nGK.SEARCH) {
         this.searchFocused = false;
         this.searchAllSelected = false;
      }

      this.mouseX = var3;
      this.mouseY = var4;
      this.LZQajrn();
      this.scrollOffset = this.scroll.update(Math.max(0, this.maxContentBottom - 584));
      this.yWIPBKcWOwD();
      this.hC1CdkHJtE();
      this.searchInput.place(this, 256, 310, 512, 48, var3, var4).alpha(this.transitionProgress).focused(this.searchFocused).selected(this.searchAllSelected);
   }

   public void render(float var1, float var2) {
      if (this.displayedPage == VQqTBtrwqhLuwJ7nGK.MODULES || this.displayedPage == VQqTBtrwqhLuwJ7nGK.SEARCH) {
         this.LZQajrn();
         GuiRenderUtil.pushScissor(null, this.sx(0.0F), this.sy(56.0F), this.px(this.width()), this.px(this.height() - 56.0F));

         for (hFB8GKWAPK0Mukl var4 : this.children) {
            var4.render(var1, var2);
         }

         if (this.children.isEmpty()) {
            this.textCentered(
               512.0F,
               290.0F,
               17.0F,
               RYKMgff4LlJgokK.ui("No modules in this category yet"),
               ThemeColors.PRIMARY,
               FontFamily.SF_PRO_REGULAR
            );
            this.textCentered(
               512.0F,
               320.0F,
               11.0F,
               RYKMgff4LlJgokK.ui("Modules registered in this category will appear here automatically."),
               ThemeColors.SECONDARY_DARK,
               FontFamily.SF_PRO_REGULAR
            );
         }

         GuiRenderUtil.popScissor(null);

         for (hFB8GKWAPK0Mukl var6 : this.cards) {
            var6.renderOverlay(var1, var2);
         }

         this.visualAlpha = 1.0F;
         this.visualOffsetX = 0;
         if (this.displayedPage == VQqTBtrwqhLuwJ7nGK.SEARCH && this.transitionProgress > 0.001F) {
            this.WTCnfqlYQ(var1, var2);
         }
      }
   }

   public static boolean TgP2h2(Module var0, String var1) {
      return EUuZvzKDlDP(var0, var1) < Integer.MAX_VALUE;
   }

   public boolean handleKey(int var1) {
      if (this.displayedPage == VQqTBtrwqhLuwJ7nGK.SEARCH) {
         if (this.searchFocused && FdD9LFDooEohwcifNl.shortcutDown()) {
            if (var1 == 65) {
               this.searchAllSelected = !this.searchQuery.isEmpty();
               return true;
            }

            if (var1 == 67) {
               if (this.searchAllSelected) {
                  FdD9LFDooEohwcifNl.set(this.searchQuery.toString());
               }

               return true;
            }

            if (var1 == 88) {
               if (this.searchAllSelected) {
                  FdD9LFDooEohwcifNl.set(this.searchQuery.toString());
                  this.goFylrpUvJ("");
               }

               return true;
            }

            if (var1 == 86) {
               String var5 = this.searchAllSelected ? "" : this.searchQuery.toString();
               this.goFylrpUvJ(var5 + FdD9LFDooEohwcifNl.get());
               return true;
            }
         }

         if (this.searchFocused && var1 == 258) {
            this.pebNTWEPkKV();
            return true;
         }

         if (this.searchFocused && var1 == 257) {
            List var4 = this.lRuEfrqME();
            if (!var4.isEmpty()) {
               this.zPKsIvC((Module)var4.getFirst());
            }

            return true;
         } else if (this.searchFocused && var1 == 259) {
            this.backspace();
            return true;
         } else {
            return false;
         }
      } else {
         if (this.displayedPage != VQqTBtrwqhLuwJ7nGK.MODULES) {
            return false;
         }

         for (hFB8GKWAPK0Mukl var3 : this.cards) {
            if (var3.handleKey(var1)) {
               return true;
            }
         }

         return false;
      }
   }

   public List<Module> lRuEfrqME() {
      String var1 = this.searchQuery.toString().trim().toLowerCase(Locale.ROOT);
      return var1.isEmpty()
         ? List.of()
         : Rd28VsWixri()
            .getModules()
            .stream()
            .filter(var1x -> TgP2h2(var1x, var1))
            .sorted(
               Comparator.<Module>comparingInt(var1x -> EUuZvzKDlDP(var1x, var1))
                  .thenComparing(Module::getName, String.CASE_INSENSITIVE_ORDER)
            )
            .limit(5L)
            .toList();
   }

   public void JJehTpMU() {
      this.cards.clear();
      ArrayList var1 = new ArrayList<>(Rd28VsWixri().getByCategory(this.state.selectedCategory()));
      var1.sort(
         Comparator.<Module, Boolean>comparing(var0 -> !var0.isStarred()).thenComparing(Module::getName, String.CASE_INSENSITIVE_ORDER)
      );

      for (Module var3 : (List<Module>) (Object) var1) {
         this.cards.add(new hFB8GKWAPK0Mukl(var3));
      }

      this.cardsCategory = this.state.selectedCategory();
      this.categoryAnimation.animate(0.0F, 1.0F, 300L, L5kqOPwP6h.EASE_OUT_QUAD);
      int[] var8 = this.nIYZ3gmDT();
      Float var9 = categoryScrollPositions.get(this.cardsCategory);
      if (var9 != null && this.triggeredModule == null) {
         float var4 = Math.max(0.0F, this.maxContentBottom - 584);
         this.scroll.setTarget(MathHelper.clamp(var9, 0.0F, var4));
      }

      if (this.triggeredModule != null) {
         for (int var10 = 0; var10 < this.cards.size(); var10++) {
            hFB8GKWAPK0Mukl var5 = this.cards.get(var10);
            if (var5.module() == this.triggeredModule) {
               var5.flashHighlight();
               float var6 = Math.max(0.0F, this.maxContentBottom - 584);
               float var7 = var8[var10] - 68.0F - (560.0F - var5.designHeight()) / 2.0F;
               this.scroll.setTarget(MathHelper.clamp(var7, 0.0F, var6));
               break;
            }
         }

         this.triggeredModule = null;
      }
   }

   public static int g5Bp11m(int[] var0) {
      int var1 = 0;

      for (int var2 = 1; var2 < var0.length; var2++) {
         if (var0[var2] < var0[var1]) {
            var1 = var2;
         }
      }

      return var1;
   }

   public void backspace() {
      if (this.isSearchFocused() && !this.searchQuery.isEmpty()) {
         if (this.searchAllSelected) {
            this.goFylrpUvJ("");
         } else {
            int var1 = this.searchQuery.codePointBefore(this.searchQuery.length());
            this.searchQuery.delete(this.searchQuery.length() - Character.charCount(var1), this.searchQuery.length());
         }
      }
   }

   public boolean isCapturingBind() {
      if (this.displayedPage != VQqTBtrwqhLuwJ7nGK.MODULES) {
         return false;
      }

      for (hFB8GKWAPK0Mukl var2 : this.cards) {
         if (var2.isCapturingBind()) {
            return true;
         }
      }

      return false;
   }
}
