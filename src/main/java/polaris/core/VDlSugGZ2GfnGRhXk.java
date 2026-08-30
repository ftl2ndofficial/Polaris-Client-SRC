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


@SRt3sbY
@nGBvL
public final class VDlSugGZ2GfnGRhXk extends r7DHQIEpDxNakpKZ {
   public static final String LISTENING_LABEL = "...";
   public boolean listening;
   public final BindSetting setting;
   public float alpha = 1.0F;

   public VDlSugGZ2GfnGRhXk(BindSetting var1) {
      this.setting = var1;
   }

   public VDlSugGZ2GfnGRhXk place(r7DHQIEpDxNakpKZ var1, int var2, int var3, int var4, int var5) {
      this.attach(var1, var2, var3, var4, var5);
      return this;
   }

   public void render(float var1, float var2) {
      GuiRenderUtil.rect(
         this.sx(this.x), this.sy(this.y), this.px(this.width), this.px(this.height), this.px(4.0F), mpU64wiqPHC9(ThemeColors.OUTLINES_SMALL, this.alpha)
      );
      GuiRenderUtil.outline(
         this.sx(this.x),
         this.sy(this.y),
         this.px(this.width),
         this.px(this.height),
         this.px(4.0F),
         Math.max(0.5F, this.px(0.5F)),
         mpU64wiqPHC9(this.listening ? AccentManager.getAccent() : ThemeColors.OUTLINES_SMALL, this.alpha)
      );
      String var3 = this.listening ? "..." : this.setting.getValue().getDisplayName();
      float var4 = 10.0F;
      float var5 = this.centeredTextY(this.y + this.height / 2.0F, var4);
      int var6 = this.listening ? AccentManager.getAccent() : ThemeColors.TEXT_GHOST;
      this.textCentered(this.x + this.width / 2.0F, var5, var4, var3, mpU64wiqPHC9(var6, this.alpha), FontFamily.SF_PRO_MEDIUM);
   }

   public static int mpU64wiqPHC9(int var0, float var1) {
      return ColorUtil.multAlpha(var0, var1);
   }

   public boolean captureKey(int var1) {
      if (!this.listening) {
         return false;
      }

      if (var1 == 259 || var1 == 261) {
         this.setting.setValue(BGQxgKlDWAZ9mTia.NONE);
      } else if (var1 != 256) {
         this.setting.setValue(BGQxgKlDWAZ9mTia.keyboard(var1));
      }

      this.listening = false;
      return true;
   }

   public void stopListening() {
      this.listening = false;
   }

   public VDlSugGZ2GfnGRhXk alpha(float var1) {
      this.alpha = var1;
      return this;
   }

   public boolean captureMouse(int var1) {
      if (this.listening && var1 != 0) {
         this.setting.setValue(BGQxgKlDWAZ9mTia.mouse(var1));
         this.listening = false;
         return true;
      } else {
         return false;
      }
   }

   public boolean handleClick(float var1, float var2) {
      if (!this.contains(var1, var2)) {
         this.listening = false;
         return false;
      } else {
         this.listening = !this.listening;
         return true;
      }
   }

   public boolean isListening() {
      return this.listening;
   }

   public static float pillWidth(r7DHQIEpDxNakpKZ var0, String var1) {
      float var2 = 10.0F;
      float var3 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, var1 == null ? "" : var1, var0.px(var2)) / Math.max(0.001F, var0.px(1.0F));
      return Math.max(44, Math.round(var3) + 16);
   }
}
