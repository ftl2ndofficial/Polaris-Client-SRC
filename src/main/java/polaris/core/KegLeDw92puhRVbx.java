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


@dtp3NYrM8Z
@Ml5nP
@esYAbDw
@nGBvL
public abstract class KegLeDw92puhRVbx extends r7DHQIEpDxNakpKZ {
   public static final int CONTROLS_RIGHT = 1008;
   public static final int CONTENT_LEFT = 32;
   public static final int CONTROLS_Y = 104;
   public static final int VIEWPORT_BOTTOM = 624;
   public static final int CONTROLS_HEIGHT = 36;
   public float progress;
   public static final int LIST_TOP = 188;
   public int mouseY;
   public static final int PAGE_MARGIN = 16;
   public bFutm7QPJaeThOWev state;
   public int mouseX;

   public boolean handleKey(int var1) {
      return false;
   }

   public boolean handleCharacter(int var1) {
      return false;
   }

   public final void layout(r7DHQIEpDxNakpKZ var1, bFutm7QPJaeThOWev var2, int var3, int var4) {
      this.state = var2;
      this.mouseX = var3;
      this.mouseY = var4;
      this.progress = var2.pageProgress();
      float var5 = Math.round(36.0F * (1.0F - this.progress));
      this.attach(var1, var1.x + var5, var1.y, var1.width(), var1.height());
      this.onLayout();
   }

   public final void pageHeader(String var1, String var2) {
      this.text(32.0F, 96.0F, 24.0F, RYKMgff4LlJgokK.ui(var1), ThemeColors.TEXT_TITLE, this.progress, FontFamily.SF_PRO_SEMIBOLD);
      this.text(32.0F, 134.0F, 16.0F, RYKMgff4LlJgokK.ui(var2), ThemeColors.SECONDARY, this.progress, FontFamily.SF_PRO_MEDIUM);
   }

   public final void emptyState(float var1, String var2, String var3) {
      float var4 = 16.0F;
      float var5 = 12.0F;
      float var6 = 8.0F;
      float var7 = var1 - (var4 + var6 + var5) / 2.0F;
      this.textCentered(512.0F, var7, 16.0F, RYKMgff4LlJgokK.ui(var2), ThemeColors.PRIMARY, this.progress, FontFamily.SF_PRO_MEDIUM);
      this.textCentered(512.0F, var7 + var4 + var6, 12.0F, RYKMgff4LlJgokK.ui(var3), ThemeColors.SECONDARY, this.progress, FontFamily.SF_PRO_REGULAR);
   }

   public boolean handleClick(int var1, int var2) {
      return false;
   }

   public void drag(int var1, int var2) {
   }

   public void handleScroll(int var1, int var2, double var3) {
   }

   public final void emptyState(String var1, String var2) {
      this.emptyState(406.0F, var1, var2);
   }

   public void releasePointer() {
   }

   public abstract void onLayout();

   public abstract void render(float var1, float var2);

   public boolean handleMouseButton(int var1, int var2, int var3) {
      return var3 == 0 && this.handleClick(var1, var2);
   }

   public final boolean contentContains(float var1, float var2) {
      return this.progress >= 0.75F && this.contains(var1, var2) && var2 >= this.y + this.px(56.0F);
   }
}
