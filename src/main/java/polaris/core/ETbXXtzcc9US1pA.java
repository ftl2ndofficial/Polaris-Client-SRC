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


import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;

@SRt3sbY
@Ml5nP
@dtp3NYrM8Z
public final class ETbXXtzcc9US1pA {
   public final zxqxHGXdTV xAnimation;
   public float lastY;
   public final Category category;
   public static final float HEADER_HEIGHT = 34.0F;
   public float lastScale;
   public float lastX;
   public static final float SCROLL_STEP = 24.0F;
   public final zxqxHGXdTV scrollAnimation;
   public static final float FIXED_HEIGHT = 280.0F;
   public float lastWidth;
   public float lastHeight;
   public static final float BOTTOM_PADDING = 7.0F;
   public final Map<Module, gBz6vwqVDXuw> options = new IdentityHashMap<>();
   public static final float ROW_HEIGHT = 18.0F;
   public float scrollTarget;
   public float scrollLimit;

   public ETbXXtzcc9US1pA(Category var1) {
      this.xAnimation = new zxqxHGXdTV();
      this.scrollAnimation = new zxqxHGXdTV();
      this.lastScale = 1.0F;
      this.category = var1;
   }

   public void warmupText() {
      GuiRenderUtil.warmupText(FontFamily.SEMIBOLD, this.category.getDisplayName(), 9.0F);
      String var1 = this.H6dGJYoNKSr();
      if (!var1.isEmpty()) {
         GuiRenderUtil.warmupText(FontFamily.MAINMENUSCREEN, var1, 12.0F);
      }

      for (Module var3 : this.aQtDzCUD()) {
         GuiRenderUtil.warmupText(FontFamily.SEMIBOLD, var3.getName(), 8.0F);

         for (Setting var5 : var3.getSettings()) {
            GuiRenderUtil.warmupText(FontFamily.SEMIBOLD, var5.getName(), 7.2F);
            xgSnncIsI(var5);
         }
      }
   }

   public boolean mouseDragged(Click var1, double var2, double var4) {
      List var6 = this.aQtDzCUD();

      for (int var7 = var6.size() - 1; var7 >= 0; var7--) {
         if (this.xQTzbBLAPLRh((Module)var6.get(var7)).mouseDragged(var1, var2, var4)) {
            return true;
         }
      }

      return false;
   }

   public static float xtNuuPd8(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public gBz6vwqVDXuw xQTzbBLAPLRh(Module var1) {
      return this.options.computeIfAbsent(var1, jgISZemdkoATpoh6o::create);
   }

   public List<Module> aQtDzCUD() {
      uwxDcxudgh var1 = SEM94wVxyfftRmvERT.getModules();
      return var1 == null ? List.of() : var1.getByCategory(this.category);
   }

   public float height() {
      return 280.0F;
   }

   public String H6dGJYoNKSr() {
      return switch (this.category) {
         case COMBAT -> "r";
         case MOVEMENT -> "j";
         case VISUAL -> "a";
         case PLAYER -> "t";
         case MISC -> "d";
         default -> "";
      };
   }

   public float animatedX(float var1) {
      this.xAnimation.run(var1, 0.18, iWqUxwe7xRJ2JQOd.CUBIC_OUT, true);
      this.xAnimation.update();
      return this.xAnimation.get();
   }

   public float contentHeight() {
      float var1 = 0.0F;

      for (Module var4 : this.aQtDzCUD()) {
         gBz6vwqVDXuw var5 = this.xQTzbBLAPLRh(var4);
         var1 += 18.0F + var5.getAnimatedExtraHeight();
      }

      return var1;
   }

   public float currentX() {
      return this.xAnimation.get();
   }

   public boolean xLAmojpSf(double var1, double var3) {
      float var5 = this.lastY + 34.0F * this.lastScale;
      float var6 = this.lastY + this.lastHeight - 7.0F * this.lastScale;
      return var1 >= this.lastX && var1 <= this.lastX + this.lastWidth && var3 >= var5 && var3 <= var6;
   }

   public static int iEiBPxaOSaQ(int var0, int var1, int var2, int var3, float var4) {
      return ColorUtil.rgba(var0, var1, var2, (int)(var3 * var4));
   }

   public void renderOverlays(DrawContext var1) {
      for (Module var4 : this.aQtDzCUD()) {
         this.xQTzbBLAPLRh(var4).renderOverlay(var1);
      }
   }

   public void HbANcKJ(float var1, float var2, float var3, float var4, float var5) {
      this.lastX = var1;
      this.lastY = var2;
      this.lastWidth = var3 * var5;
      this.lastHeight = var4 * var5;
      this.lastScale = var5;
   }

   public void updateAnimations() {
      for (Module var3 : this.aQtDzCUD()) {
         this.xQTzbBLAPLRh(var3).updateAnimation();
      }

      this.LGHqdOlcDV();
   }

   public static float DZXsVz9FB5(float var0) {
      return var0 <= 0.001F ? 0.0F : var0 * var0 * (3.0F - 2.0F * var0);
   }

   public boolean mouseClickedControls(Click var1, boolean var2) {
      if (!this.xLAmojpSf(var1.x(), var1.y())) {
         return false;
      }

      List var3 = this.aQtDzCUD();

      for (int var4 = var3.size() - 1; var4 >= 0; var4--) {
         if (this.xQTzbBLAPLRh((Module)var3.get(var4)).mouseClickedSettings(var1, var2)) {
            return true;
         }
      }

      for (int var5 = var3.size() - 1; var5 >= 0; var5--) {
         if (this.xQTzbBLAPLRh((Module)var3.get(var5)).mouseClickedRow(var1, var2)) {
            return true;
         }
      }

      return false;
   }

   public boolean mouseReleased(Click var1) {
      List var2 = this.aQtDzCUD();

      for (int var3 = var2.size() - 1; var3 >= 0; var3--) {
         if (this.xQTzbBLAPLRh((Module)var2.get(var3)).mouseReleased(var1)) {
            return true;
         }
      }

      return false;
   }

   public void renderShell(DrawContext var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.HbANcKJ(var2, var3, var4, var5, var6);
      var4 *= var6;
      var5 *= var6;
      GuiRenderUtil.blur(var2, var3, var4, var5, 12.0F * var6, 1.0F, 1.0F, iEiBPxaOSaQ(0, 0, 0, 255, var7));
      float var8 = var3 + 34.0F * var6;
      float var9 = var3 + var5 - 7.0F * var6;
      float var10 = var8 - this.scrollAnimation.get() * var6;
      float var11 = 18.0F * var6;
      List var12 = this.aQtDzCUD();
      GuiRenderUtil.pushScissor(var1, var2, var8, var4, Math.max(0.0F, var9 - var8));

      try {
         for (Module var14 : (List<Module>) (Object) var12) {
            gBz6vwqVDXuw var15 = this.xQTzbBLAPLRh(var14);
            float var16 = var15.getAnimatedExtraHeight() * var6;
            float var17 = var10 + var11 + var16;
            if (var17 > var8 && var10 < var9) {
               var15.renderSettingsBackground(var2, var10 + var11, var4, var6, DZXsVz9FB5(var7), var9);
            }

            var10 = var17;
         }
      } finally {
         GuiRenderUtil.popScissor(var1);
      }
   }

   public float x8wRnqZQ() {
      int var1 = this.category.ordinal();
      long var2 = 2900L + var1 * 240L;
      float var4 = (float)(System.currentTimeMillis() % var2) / (float)var2;
      float var5 = var1 * 0.173F % 1.0F;
      float var6 = (var4 + var5) % 1.0F;
      return var6 * 0.998F;
   }

   public float DbTmFrMHiO4() {
      return Math.max(1.0F, 239.0F);
   }

   public void renderContent(DrawContext var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.HbANcKJ(var2, var3, var4, var5, var6);
      var4 *= var6;
      var5 *= var6;
      List var8 = this.aQtDzCUD();

      for (Module var10 : (List<Module>) (Object) var8) {
         this.xQTzbBLAPLRh(var10).beginInteractionFrame();
      }

      float var24 = DZXsVz9FB5(var7);
      if (!(var24 <= 0.0F)) {
         GuiRenderUtil.text(
            FontFamily.SEMIBOLD, this.category.getDisplayName(), var2 + 11.0F * var6, var3 + 10.0F * var6, 9.0F, iEiBPxaOSaQ(255, 255, 255, 255, var24)
         );
         String var25 = this.H6dGJYoNKSr();
         if (!var25.isEmpty()) {
            float var11 = 12.0F;
            float var12 = GuiRenderUtil.textWidth(FontFamily.MAINMENUSCREEN, var25, var11);
            GuiRenderUtil.text(
               FontFamily.MAINMENUSCREEN, var25, var2 + var4 - var12 - 11.0F * var6, var3 + 8.0F * var6, var11, iEiBPxaOSaQ(255, 255, 255, 230, var24)
            );
         }

         float var26 = var3 + 34.0F * var6;
         float var27 = var3 + var5 - 7.0F * var6;
         GuiRenderUtil.pushScissor(var1, var2, var26, var4, Math.max(0.0F, var27 - var26));

         try {
            float var13 = var26 - this.scrollAnimation.get() * var6;
            float var14 = 18.0F * var6;

            for (Module var16 : (List<Module>) (Object) var8) {
               gBz6vwqVDXuw var17 = this.xQTzbBLAPLRh(var16);
               float var18 = var17.getAnimatedExtraHeight() * var6;
               if (var13 + var14 > var26 && var13 < var27) {
                  var17.renderRow(var2, var13, var4, 18.0F, var6, var24);
               }

               if (var13 + var14 + var18 > var26 && var13 + var14 < var27) {
                  var17.renderSettingsContent(var1, var2, var13 + var14, var4, var6, var24, var27);
               }

               var13 += var14 + var18;
            }
         } finally {
            GuiRenderUtil.popScissor(var1);
         }
      }
   }

   public Category category() {
      return this.category;
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      return this.mouseClickedPopup(var1, var2) ? true : this.mouseClickedControls(var1, var2);
   }

   public void LGHqdOlcDV() {
      this.scrollLimit = Math.max(0.0F, this.contentHeight() - this.DbTmFrMHiO4());
      this.scrollTarget = xtNuuPd8(this.scrollTarget, 0.0F, this.scrollLimit);
      this.scrollAnimation.run(this.scrollTarget, 0.22, iWqUxwe7xRJ2JQOd.CUBIC_OUT, true);
      this.scrollAnimation.update();
   }

   public boolean mouseClickedPopup(Click var1, boolean var2) {
      List var3 = this.aQtDzCUD();

      for (int var4 = var3.size() - 1; var4 >= 0; var4--) {
         if (this.xQTzbBLAPLRh((Module)var3.get(var4)).mouseClickedPopup(var1, var2)) {
            return true;
         }
      }

      return false;
   }

   public boolean charTyped(CharInput var1) {
      List var2 = this.aQtDzCUD();

      for (int var3 = var2.size() - 1; var3 >= 0; var3--) {
         if (this.xQTzbBLAPLRh((Module)var2.get(var3)).charTyped(var1)) {
            return true;
         }
      }

      return false;
   }

   public boolean qlExcx(double var1, double var3) {
      return var1 >= this.lastX && var1 <= this.lastX + this.lastWidth && var3 >= this.lastY && var3 <= this.lastY + this.lastHeight;
   }

   public void snapX(float var1) {
      this.xAnimation.set(var1);
   }

   public static void xgSnncIsI(Setting<?> var0) {
      if (var0 instanceof KeybindSetting var5) {
         GuiRenderUtil.warmupText(FontFamily.SEMIBOLD, var5.getValue(), 6.5F);

         for (String var7 : var5.getModes()) {
            GuiRenderUtil.warmupText(FontFamily.SEMIBOLD, var7, 6.4F);
         }
      } else if (!(var0 instanceof BooleanSetting var1)) {
         Object var4 = var0.getValue();
         if (var4 != null) {
            GuiRenderUtil.warmupText(FontFamily.SEMIBOLD, String.valueOf(var4), 6.5F);
         }
      } else {
         GuiRenderUtil.warmupText(FontFamily.SEMIBOLD, var1.selectedCount() + " selected", 6.5F);

         for (String var3 : var1.getModes()) {
            GuiRenderUtil.warmupText(FontFamily.SEMIBOLD, var3, 6.4F);
         }
      }
   }

   public boolean keyPressed(KeyInput var1) {
      List var2 = this.aQtDzCUD();

      for (int var3 = var2.size() - 1; var3 >= 0; var3--) {
         if (this.xQTzbBLAPLRh((Module)var2.get(var3)).keyPressed(var1)) {
            return true;
         }
      }

      return false;
   }

   public boolean reveal(Module var1) {
      if (var1 != null && var1.getCategory() == this.category) {
         this.xQTzbBLAPLRh(var1).revealSettings();
         return true;
      } else {
         return false;
      }
   }

   public boolean mouseScrolled(double var1, double var3, double var5) {
      if (!this.qlExcx(var1, var3)) {
         return false;
      }

      this.scrollTarget = xtNuuPd8(this.scrollTarget - (float)var5 * 24.0F, 0.0F, this.scrollLimit);
      this.scrollAnimation.run(this.scrollTarget, 0.22, iWqUxwe7xRJ2JQOd.CUBIC_OUT, true);
      return true;
   }
}
