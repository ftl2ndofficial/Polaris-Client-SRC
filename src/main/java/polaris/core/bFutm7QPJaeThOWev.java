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


import java.util.ArrayDeque;
import java.util.Deque;

@VaQXV
public final class bFutm7QPJaeThOWev {
   public float dragOffsetY;
   public Float panelX;
   public float dragOffsetX;
   public static final long CLOSE_ANIMATION_MS = 240L;
   public static final long CONTENT_ANIMATION_MS = 180L;
   public int panelRadiusIndex;
   public static final float DEFAULT_UI_SCALE_VALUE = 0.33333334F;
   public static final long OPEN_ANIMATION_MS = 320L;
   public VQqTBtrwqhLuwJ7nGK page;
   public boolean dragging;
   public final HPkqEGBOZT openAnimation = new HPkqEGBOZT(0.0F, 1.0F, 320L, L5kqOPwP6h.EASE_OUT_QUAD);
   public Float panelY;
   public final Deque<VQqTBtrwqhLuwJ7nGK> forward;
   public static Category lastSelectedCategory = Category.COMBAT;
   public float uiScaleValue;
   public VQqTBtrwqhLuwJ7nGK lastPage;
   public final Deque<VQqTBtrwqhLuwJ7nGK> back;
   public final HPkqEGBOZT pageAnimation = new HPkqEGBOZT(1.0F, 1.0F, 180L, L5kqOPwP6h.EASE_OUT_QUAD);
   public boolean closing;
   public Category selectedCategory;
   public int focusedHeaderAction;

   public bFutm7QPJaeThOWev() {
      this.back = new ArrayDeque<>();
      this.forward = new ArrayDeque<>();
      this.page = VQqTBtrwqhLuwJ7nGK.MODULES;
      this.lastPage = VQqTBtrwqhLuwJ7nGK.MODULES;
      this.selectedCategory = lastSelectedCategory;
      this.uiScaleValue = 0.33333334F;
      this.panelRadiusIndex = 1;
      this.focusedHeaderAction = -1;
   }

   public void setPanelRadiusIndex(int var1) {
      this.panelRadiusIndex = Math.max(0, Math.min(yXBXUwHI5TtcnlrDJ.PANEL_RADII.length - 1, var1));
   }

   public static float zcgoydPT(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   public int focusedHeaderAction() {
      return this.focusedHeaderAction;
   }

   public int panelRadiusIndex() {
      return this.panelRadiusIndex;
   }

   public void stopDrag() {
      this.dragging = false;
   }

   public float pageHeight() {
      return this.lastPage == VQqTBtrwqhLuwJ7nGK.MODULES ? 56.0F : 640.0F;
   }

   public float pageProgressT() {
      return this.pageAnimation.getValue();
   }

   public float uiScaleValue() {
      return this.uiScaleValue;
   }

   public float getTransitionProgress() {
      return this.openProgress();
   }

   public void beginClose() {
      if (!this.closing) {
         this.closing = true;
         this.stopDrag();
         this.openAnimation.animate(1.0F, 0.0F, 240L, L5kqOPwP6h.EASE_IN_QUAD);
      }
   }

   public VQqTBtrwqhLuwJ7nGK page() {
      return this.page;
   }

   public void goBack() {
      if (this.canGoBack()) {
         this.forward.push(this.page);
         this.gMa6BpFE(this.back.pop());
      }
   }

   public boolean canGoBack() {
      return !this.back.isEmpty();
   }

   public void goForward() {
      if (this.canGoForward()) {
         this.back.push(this.page);
         this.gMa6BpFE(this.forward.pop());
      }
   }

   public void openPage(VQqTBtrwqhLuwJ7nGK var1) {
      this.navigate(var1);
   }

   public void setUiScaleValue(float var1) {
      this.uiScaleValue = Math.max(0.0F, Math.min(1.0F, var1));
   }

   public float pageProgress() {
      return this.pageAnimation.getValue();
   }

   public QWPhFct6TE resolveLayout(int var1, int var2) {
      return QWPhFct6TE.centered(var1, var2, this.uiScaleValue);
   }

   public void startDrag(double var1, double var3, QWPhFct6TE var5) {
      this.dragging = true;
      this.dragOffsetX = (float)var1 - var5.x;
      this.dragOffsetY = (float)var3 - var5.y;
   }

   public boolean closeFinished() {
      return this.closing && this.openAnimation.isFinished() && this.openAnimation.getValue() <= 0.001F;
   }

   public void setFocusedHeaderAction(int var1) {
      this.focusedHeaderAction = var1;
   }

   public boolean isClosing() {
      return this.closing;
   }

   public void dragTo(double var1, double var3, QWPhFct6TE var5, int var6, int var7) {
      if (this.dragging) {
         QWPhFct6TE var8 = var5.at((float)var1 - this.dragOffsetX, (float)var3 - this.dragOffsetY).clampTo(var6, var7);
         this.panelX = var8.x;
         this.panelY = var8.y;
      }
   }

   public float uiScalePercent() {
      return zcgoydPT(50.0F, 200.0F, this.uiScaleValue);
   }

   public float openProgress() {
      return this.openAnimation.getValue();
   }

   public void gMa6BpFE(VQqTBtrwqhLuwJ7nGK var1) {
      this.page = var1;
      if (var1 == VQqTBtrwqhLuwJ7nGK.MODULES) {
         this.focusedHeaderAction = -1;
         this.pageAnimation.animate(this.pageProgress(), 0.0F, 180L, L5kqOPwP6h.EASE_OUT_QUAD);
      } else {
         this.lastPage = var1;
         this.focusedHeaderAction = -1;
         this.pageAnimation.animate(0.0F, 1.0F, 180L, L5kqOPwP6h.EASE_OUT_QUAD);
      }
   }

   public void open() {
      this.closing = false;
      this.openAnimation.setReversed(false);
      this.openAnimation.animate(0.0F, 1.0F, 320L, L5kqOPwP6h.EASE_OUT_QUAD);
   }

   public boolean isDragging() {
      return this.dragging;
   }

   public void navigate(VQqTBtrwqhLuwJ7nGK var1) {
      if (var1 != null && var1 != this.page) {
         this.back.push(this.page);
         this.forward.clear();
         this.gMa6BpFE(var1);
      }
   }

   public Category selectedCategory() {
      return this.selectedCategory;
   }

   public boolean canGoForward() {
      return !this.forward.isEmpty();
   }

   public void setSelectedCategory(Category var1) {
      if (var1 != null) {
         this.selectedCategory = var1;
         lastSelectedCategory = var1;
      }
   }

   public int panelRadius() {
      return yXBXUwHI5TtcnlrDJ.PANEL_RADII[this.panelRadiusIndex];
   }

   public VQqTBtrwqhLuwJ7nGK displayPage() {
      return this.page == VQqTBtrwqhLuwJ7nGK.MODULES && !(this.pageProgress() <= 0.001F) ? this.lastPage : this.page;
   }
}
