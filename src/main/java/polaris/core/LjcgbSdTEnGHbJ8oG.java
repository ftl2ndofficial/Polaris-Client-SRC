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


@nGBvL
public abstract class LjcgbSdTEnGHbJ8oG extends r7DHQIEpDxNakpKZ {
   public sMNDaJPefAKSy9nwv host;
   public static final int ROW_HEIGHT = 36;
   public String featureName;
   public static final int PADDING = 16;
   public int rowX;
   public int mouseY;
   public final HlZ4tQfWYOT label;
   public static final int WARNING_ICON_SIZE = 12;
   public int rowWidth;
   public int mouseX;
   public static final int WARNING_ICON_GAP = 5;
   public final Setting<?> setting;
   public int rowY;
   public float rowAlpha = 1.0F;

   public LjcgbSdTEnGHbJ8oG(Setting<?> var1) {
      this.setting = var1;
      this.label = new HlZ4tQfWYOT(() -> RYKMgff4LlJgokK.setting(this.featureName, this.setting.getName()));
   }

   public boolean character(int var1) {
      return false;
   }

   public void renderExtras() {
   }

   public final void render(float var1, float var2) {
      this.label.style(11.0F, FontFamily.SF_PRO_MEDIUM, this.labelColor(), this.rowAlpha).render(var1, var2);
      Integer var3 = warningColor(this.setting);
      if (var3 != null && !this.controlRendersWarning()) {
         this.texture(this.warningIconX(), this.rowY + 12, 12.0F, "icons/menu/new/warning.png", var3, this.rowAlpha);
      }

      this.renderExtras();
      this.renderControl();
   }

   public boolean scroll(int var1, int var2, double var3) {
      return false;
   }

   public abstract boolean click(int var1, int var2);

   public boolean hasOpenPopup() {
      return false;
   }

   public abstract int controlHeight();

   public abstract void placeControl(r7DHQIEpDxNakpKZ var1);

   public final void place(r7DHQIEpDxNakpKZ var1, sMNDaJPefAKSy9nwv var2, int var3, int var4, int var5, float var6, int var7, int var8) {
      this.host = var2;
      this.rowX = var3;
      this.rowY = var4;
      this.rowWidth = var5;
      this.rowAlpha = var6;
      this.mouseX = var7;
      this.mouseY = var8;
      this.attach(var1, var3, var4, var5, 36.0F);
      this.placeControl(var1);
      int var9 = this.rowX + 16;
      float var10 = Math.max(0.0F, this.labelRight() - var9);
      this.label.place(var1, var9, this.rowY, var10, 36.0F, var7, var8);
   }

   public boolean captureMouse(int var1) {
      return false;
   }

   public final int warningIconX() {
      return this.controlX() - 5 - 12;
   }

   public boolean popupClick(int var1, int var2) {
      return false;
   }

   public final Setting<?> setting() {
      return this.setting;
   }

   public final LjcgbSdTEnGHbJ8oG context(String var1) {
      this.featureName = var1;
      return this;
   }

   public void closeTransientImmediately() {
      this.closeTransient();
   }

   public abstract int controlWidth();

   public void drag(int var1) {
   }

   public static int controlAccent(Setting<?> var0) {
      Integer var1 = warningColor(var0);
      return var1 == null ? AccentManager.getAccent() : var1;
   }

   public void releasePointer() {
   }

   public void closeTransient() {
   }

   public abstract void renderControl();

   public boolean key(int var1) {
      return false;
   }

   public final int controlX() {
      return this.rowX + this.rowWidth - 16 - this.controlWidth();
   }

   public float labelRight() {
      Integer var1 = warningColor(this.setting);
      return var1 != null && !this.controlRendersWarning() ? this.warningIconX() - 5 : this.controlX() - 5;
   }

   public static Integer warningColor(Setting<?> var0) {
      return null;
   }

   public boolean controlRendersWarning() {
      return false;
   }

   public float extraHeight() {
      return 0.0F;
   }

   public boolean isCapturingBind() {
      return false;
   }

   public final int controlY() {
      return this.rowY + (36 - this.controlHeight()) / 2;
   }

   public int labelColor() {
      return ThemeColors.TEXT_TEXT;
   }

   public final boolean visible() {
      return this.setting.isVisible();
   }

   public void renderPopupOverlay() {
   }
}
