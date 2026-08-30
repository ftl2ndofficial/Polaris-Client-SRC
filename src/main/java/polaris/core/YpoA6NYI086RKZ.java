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
import java.util.List;

@SRt3sbY
@nGBvL
@VaQXV
public final class YpoA6NYI086RKZ extends qy08BEOirmQ {
   public boolean iconAlphaForward;
   public final List<Module> activeModules;
   public final zxqxHGXdTV iconAlphaAnimation;
   public final List<sLyZ7XWLwJKqRkZQTg> rowStates;
   public static final Comparator<sLyZ7XWLwJKqRkZQTg> ROW_STATE_COMPARATOR = Comparator.comparingDouble(sLyZ7XWLwJKqRkZQTg::offset);
   public static final float ROW_STEP = 14.0F;
   public static final float HEADER_HEIGHT = 20.0F;
   public static final Comparator<Module> MODULE_NAME_COMPARATOR = Comparator.comparing(Module::getName);
   public static final float PANEL_ANIM = 0.3F;
   public final List<nGUuN9BERr3OT5r> rowEntries = new ArrayList<>();
   public final zxqxHGXdTV panelAnimation;

   public YpoA6NYI086RKZ() {
      super("hotkeys", "HotKeys", 300.0F, 40.0F, 80.0F, 23.0F);
      this.activeModules = new ArrayList<>();
      this.rowStates = new ArrayList<>();
      this.panelAnimation = new zxqxHGXdTV();
      this.iconAlphaAnimation = new zxqxHGXdTV();
      this.iconAlphaForward = true;
   }

   public void eZpCSUjT(FnVUBefWgM var1) {
      float var2 = var1.x;
      float var3 = var1.y;
      float var4 = var1.width;
      float var5 = var1.height;
      int var6 = (int)(255.0F * var1.alpha);
      drawPanel(var2, var3, var4, var5, var6, 5.0F);
      drawIosIndicator(var2, var3, var4, var5, var6);
      xIowZV9SYX0UZEsris.push(kGFfU7tSDUVk.toGuiInt(var2), kGFfU7tSDUVk.toGuiInt(var3), kGFfU7tSDUVk.toGuiInt(var2 + var4), kGFfU7tSDUVk.toGuiInt(var3 + var5));
      drawPanelHeader(var2, var3, var4, "Hotkeys", "C", var6);
      float var7 = var3 + 20.0F;

      for (sLyZ7XWLwJKqRkZQTg var9 : var1.rows) {
         float var10 = var1.alpha * var9.alpha;
         int var11 = (int)(255.0F * var10);
         float var12 = var7 + var9.offset + rowAppearLift(var9.alpha);
         float var13 = var2 + var9.slide;
         int var14 = withAlpha(TEXT_COLOR, var11);
         int var15 = withAlpha(TEXT_TERTIARY, var11);
         int var16 = withAlpha(accentColor(), var11);
         float var17 = 7.0F;
         float var18 = GuiRenderUtil.textWidth(FontFamily.MAINMENUSCREEN, var9.icon, var17);
         float var19 = var13 + 8.0F;
         float var20 = var12 + (14.0F - var17) / 2.0F;
         GuiRenderUtil.text(FontFamily.MAINMENUSCREEN, var9.icon, var19, var20, var17, var16);
         float var21 = 6.0F;
         float var22 = var19 + var18 + 5.0F;
         GuiRenderUtil.text(TEXT_FONT, var9.name, var22, var12 + (14.0F - var21) / 2.0F - 0.5F, var21, var14);
         float var23 = 6.0F;
         float var24 = GuiRenderUtil.textWidth(TEXT_FONT, var9.bind, var23);
         float var25 = Math.max(13.0F, var24 + 9.0F);
         float var26 = 9.0F;
         float var27 = 2.5F;
         float var28 = var13 + var4 - var25 - 6.0F;
         float var29 = var12 + (14.0F - var26) / 2.0F;
         int var30 = (int)(var11 * 0.85F);
         HQYMOA2zFW var31 = HQYMOA2zFW.current();
         int var32 = var31.backgroundWithAlpha(Math.round(var30 * var31.hudOpacity));
         frjNbUbs2zkFZF.background(var28, var29, var25, var26, var27, HQYMOA2zFW.BLUR_RADIUS, 1.2F, var32);
         if (!HudModule.isGlassMode()) {
            GuiRenderUtil.outline(var28, var29, var25, var26, var27, 0.5F, var31.outlineWithAlpha((int)(var30 * 0.55F)));
         }

         GuiRenderUtil.text(TEXT_FONT, var9.bind, var28 + (var25 - var24) / 2.0F, var29 + (var26 - var23) / 2.0F - 0.5F, var23, var15);
      }

      xIowZV9SYX0UZEsris.pop();
   }

   public nGUuN9BERr3OT5r KcUCXq(String var1, String var2, String var3, String var4, float var5, float var6) {
      for (nGUuN9BERr3OT5r var8 : this.rowEntries) {
         if (var8.key.equals(var1)) {
            var8.name = var2;
            var8.bind = var3;
            var8.icon = var4;
            var8.bindSize = var5;
            return var8;
         }
      }

      nGUuN9BERr3OT5r var9 = new nGUuN9BERr3OT5r(var1, var2, var3, var4, var5);
      var9.alpha.set(0.0);
      var9.y.set(var6 + 12.0F);
      var9.slide.set(-16.0);
      this.rowEntries.add(var9);
      return var9;
   }

   public void tHK0QRX(nGUuN9BERr3OT5r var1, float var2) {
      var1.active = true;
      var1.alpha.run(1.0, 0.36F, iWqUxwe7xRJ2JQOd.EXPO_OUT, true);
      var1.y.run(var2, 0.32F, iWqUxwe7xRJ2JQOd.EXPO_OUT, true);
      var1.slide.run(0.0, 0.36F, iWqUxwe7xRJ2JQOd.EXPO_OUT, true);
   }

   public FnVUBefWgM WiMWHi2() {
      this.activeModules.clear();
      uwxDcxudgh var1 = SEM94wVxyfftRmvERT.getModules();
      if (var1 != null) {
         for (Module var3 : var1.getModules()) {
            if (var3.isEnabled() && !var3.isHidden() && var3.getBind() != null && var3.getBind().isBound()) {
               this.activeModules.add(var3);
            }
         }
      }

      if (this.activeModules.size() > 1) {
         this.activeModules.sort(MODULE_NAME_COMPARATOR);
      }

      boolean var13 = this.activeModules.isEmpty() && this.editPreview();
      boolean var14 = !this.activeModules.isEmpty() || var13;
      this.drag.hitExpansion(0.0F, 17.0F, 0.0F, 0.0F);
      this.panelAnimation.update();
      this.panelAnimation.run(var14 ? 1.0 : 0.0, 0.3F, var14 ? iWqUxwe7xRJ2JQOd.EXPO_OUT : iWqUxwe7xRJ2JQOd.EXPO_IN, true);
      this.iconAlphaAnimation.update();
      if (!this.iconAlphaAnimation.isAlive()) {
         this.iconAlphaAnimation.run(this.iconAlphaForward ? 1.0 : 0.0, 1.55, iWqUxwe7xRJ2JQOd.EXPO_IN_OUT);
         this.iconAlphaForward = !this.iconAlphaForward;
      }

      for (nGUuN9BERr3OT5r var5 : this.rowEntries) {
         var5.active = false;
         var5.alpha.update();
         var5.y.update();
         var5.slide.update();
      }

      int var15 = 0;
      if (var13) {
         nGUuN9BERr3OT5r var17 = this.KcUCXq(
            "__preview",
            "Пример Модуля",
            "R",
            Category.COMBAT.icon(),
            6.0F,
            0.0F
         );
         this.tHK0QRX(var17, 0.0F);
         boolean var16 = true;
      } else {
         for (Module var6 : this.activeModules) {
            String var7 = this.shortBind(var6.getBind());
            String var8 = var6.getCategory() != null ? var6.getCategory().icon() : Category.MISC.icon();
            float var9 = var15 * 14.0F;
            nGUuN9BERr3OT5r var10 = this.KcUCXq(var6.getName(), var6.getName(), var7, var8, 6.0F, var9);
            this.tHK0QRX(var10, var9);
            var15++;
         }
      }

      for (nGUuN9BERr3OT5r var21 : this.rowEntries) {
         if (!var21.active) {
            var21.alpha.run(0.0, 0.28F, iWqUxwe7xRJ2JQOd.EXPO_IN, true);
            var21.slide.run(10.0, 0.28F, iWqUxwe7xRJ2JQOd.EXPO_IN, true);
         }
      }

      this.rowEntries.removeIf(var0 -> !var0.active && var0.alpha.get() <= 0.01F && !var0.alpha.isAlive());
      float var20 = this.panelAnimation.get();
      boolean var22 = var14 || var20 > 0.01F || !this.rowEntries.isEmpty();
      this.contentVisible(var22);
      if (!var22) {
         return null;
      }

      float var23 = 80.0F;
      float var24 = 0.0F;

      for (nGUuN9BERr3OT5r var27 : this.rowEntries) {
         float var11 = var27.alpha.get();
         if (var11 > 0.01F || var27.active) {
            var24 += var11;
            var23 = Math.max(var23, GuiRenderUtil.textWidth(TEXT_FONT, var27.name, 6.0F) + GuiRenderUtil.textWidth(TEXT_FONT, var27.bind, 6.0F) + 64.0F);
         }
      }

      float var26 = 20.0F + Math.max(var24, 0.15F) * 14.0F + 4.0F;
      this.size(var23, var26);
      this.rowStates.clear();

      for (nGUuN9BERr3OT5r var29 : this.rowEntries) {
         float var12 = var29.alpha.get();
         if (var12 > 0.01F || var29.active) {
            this.rowStates.add(new sLyZ7XWLwJKqRkZQTg(var29.name, var29.bind, var29.icon, var29.bindSize, var29.y.get(), var29.slide.get(), var12));
         }
      }

      if (this.rowStates.size() > 1) {
         this.rowStates.sort(ROW_STATE_COMPARATOR);
      }

      return new FnVUBefWgM(this.rowStates, this.iconAlphaAnimation.get(), var20, this.drag.x, this.drag.y, this.drag.width(), this.drag.height());
   }

   @Override
   public void render() {
      FnVUBefWgM var1 = this.WiMWHi2();
      if (var1 != null) {
         this.eZpCSUjT(var1);
      }
   }
}
