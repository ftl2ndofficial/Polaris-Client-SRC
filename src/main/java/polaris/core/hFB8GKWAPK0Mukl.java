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
import java.util.List;

@Ml5nP
@VaQXV
@SRt3sbY
public final class hFB8GKWAPK0Mukl extends r7DHQIEpDxNakpKZ implements sMNDaJPefAKSy9nwv {
   public final List<LjcgbSdTEnGHbJ8oG> rows;
   public final gWQ5eEk4DFi69e bindDetailsPopup;
   public final HlZ4tQfWYOT descriptionText;
   public int mouseX;
   public static final int HEADER_HEIGHT = 64;
   public final z19rqkUrmocfKyC5X bindPopup = new z19rqkUrmocfKyC5X();
   public static final float TEXT_HEIGHT_RATIO = 1.1F;
   public static final int ROW_HEIGHT = 36;
   public final dIG1YuuDeak1jT moduleToggle;
   public int designY;
   public int designX;
   public float alpha;
   public final Module module;
   public int mouseY;
   public final rVPhvpaDibGQ starButton;
   public int designWidth;
   public float viewportMaxY;
   public float viewportMinY;
   public final HPkqEGBOZT cardHighlightAnimation;
   public int popupViewportMaxY;

   public hFB8GKWAPK0Mukl(Module var1) {
      this.bindDetailsPopup = new gWQ5eEk4DFi69e();
      this.rows = new ArrayList<>();
      this.cardHighlightAnimation = new HPkqEGBOZT(0.0F, 0.0F, 0L, L5kqOPwP6h.LINEAR);
      this.alpha = 1.0F;
      this.module = var1;
      this.moduleToggle = new dIG1YuuDeak1jT(var1::isEnabled, var1::toggle, SZfjzdrDeTfpfA.SWITCH, ThemeColors.CONTROL_STRONG, AccentManager.getAccent());
      this.starButton = new rVPhvpaDibGQ(
         var1.isStarred() ? "icons/menu/new/star_fill.png" : "icons/menu/new/star.png", 14.0F, () -> var1.setStarred(!var1.isStarred())
      );
      this.descriptionText = new HlZ4tQfWYOT(this::i0yZX7eaGg);

      for (Setting var3 : var1.getSettings()) {
         LjcgbSdTEnGHbJ8oG var4 = hQq3LALbAP7VKX2ah.create(var1.getName(), var3);
         if (var4 != null) {
            this.rows.add(var4);
         }
      }
   }

   public static String QEvFRQciRvX(String var0, float var1, float var2) {
      if (GuiRenderUtil.textWidth(FontFamily.SF_PRO_SEMIBOLD, var0, var1) <= var2) {
         return var0;
      }

      StringBuilder var3 = new StringBuilder(var0);

      while (var3.length() > 0) {
         var3.deleteCharAt(var3.length() - 1);
         if (GuiRenderUtil.textWidth(FontFamily.SF_PRO_SEMIBOLD, var3 + "...", var1) <= var2) {
            return var3 + "...";
         }
      }

      return "...";
   }

   public boolean handleDropdownPopupClick(int var1, int var2) {
      boolean var3 = false;

      for (LjcgbSdTEnGHbJ8oG var5 : this.rows) {
         if (var5.hasOpenPopup()) {
            var3 |= var5.popupClick(var1, var2);
         }
      }

      return var3;
   }

   public String i0yZX7eaGg() {
      String var1 = RYKMgff4LlJgokK.featureDescription(this.module.getDescription());
      return var1.endsWith(".") ? var1 : var1 + ".";
   }

   public int PAZvm4t() {
      int var1 = 0;

      for (LjcgbSdTEnGHbJ8oG var3 : this.rows) {
         if (var3.visible()) {
            var1++;
         }
      }

      return var1;
   }

   public void XfVa9azv5() {
      float var1 = 15.400001F;
      float var2 = 13.200001F;
      float var3 = 4.0F;
      float var4 = this.designY + (64.0F - (var1 + var3 + var2)) / 2.0F;
      int var5 = this.designX + this.designWidth - 16 - 30;
      float var6 = var5 - 30.0F;
      float var7 = this.designX + 16;
      float var8 = Math.max(1.0F, var6 - var7);
      float var9 = Math.max(1.0F, var6 - var7);
      String var10 = QEvFRQciRvX(this.module.getName(), this.px(14.0F), this.px(var8));
      this.text(var7, var4, 14.0F, var10, ThemeColors.PRIMARY, this.alpha, FontFamily.SF_PRO_SEMIBOLD);
      this.descriptionText
         .place(this, var7, var4 + var1 + var3, var9, var2, this.mouseX, this.mouseY)
         .style(12.0F, FontFamily.SF_PRO_REGULAR, ThemeColors.SECONDARY_DARK, this.alpha)
         .render(this.mouseX, this.mouseY);
   }

   public boolean isCapturingBind() {
      if (this.bindDetailsPopup.isListeningForBind()) {
         return true;
      }

      for (LjcgbSdTEnGHbJ8oG var2 : this.rows) {
         if (var2.isCapturingBind()) {
            return true;
         }
      }

      return false;
   }

   @Override
   public float popupViewportMaxY() {
      return this.popupViewportMaxY;
   }

   public void LKB0GyLMB6() {
      float var1 = this.cardHighlightAnimation.getValue();
      if (!(var1 <= 0.001F)) {
         float var2 = 1.0F - var1;
         float var3 = (float)((1.0 - Math.cos(var2 * Math.PI * 6.0)) / 2.0);
         float var4 = Math.max(0.0F, 1.0F - var2 * 0.7F);
         float var5 = var3 * var4;
         this.rect(
            this.designX,
            this.designY,
            this.designWidth,
            this.designHeight(),
            ColorUtil.withAlpha(ColorUtil.WHITE, Math.round(35.0F * var5)),
            6.0F,
            this.alpha
         );
      }
   }

   public boolean handleScroll(int var1, int var2, double var3) {
      for (LjcgbSdTEnGHbJ8oG var6 : this.rows) {
         if (var6.visible() && var6.scroll(var1, var2, var3)) {
            return true;
         }
      }

      return false;
   }

   public void closeOverlays() {
      this.bindPopup.closeImmediately();
      this.bindDetailsPopup.close();
   }

   public Module module() {
      return this.module;
   }

   public void drag(int var1) {
      for (LjcgbSdTEnGHbJ8oG var3 : this.rows) {
         var3.drag(var1);
      }
   }

   public boolean handleClick(int var1, int var2) {
      if (!this.contains(var1, var2)) {
         this.closeOtherRows(null);
         return false;
      }

      if (this.hit(var1, var2, this.designX, this.designY, this.designWidth, 64.0F)) {
         this.closeOtherRows(null);
         return this.starButton.handleClick(var1, var2) ? true : this.moduleToggle.handleClick(var1, var2);
      }

      int var3 = this.designY + 64;

      for (LjcgbSdTEnGHbJ8oG var5 : this.rows) {
         if (var5.visible()) {
            int var6 = 36 + Math.round(var5.extraHeight());
            if (this.hit(var1, var2, this.designX + 4, var3, this.designWidth - 8, var6)) {
               return var5.click(var1, var2);
            }

            var3 += var6;
         }
      }

      return true;
   }

   @Override
   public boolean contains(float var1, float var2) {
      return !(var2 < this.viewportMinY) && !(var2 > this.viewportMaxY)
         ? var1 >= this.sx(this.designX)
            && var1 <= this.sx(this.designX + this.designWidth)
            && var2 >= this.sy(this.designY)
            && var2 <= this.sy(this.designY + this.designHeight())
         : false;
   }

   public void renderOverlay(float var1, float var2) {
      for (LjcgbSdTEnGHbJ8oG var4 : this.rows) {
         if (var4.visible()) {
            var4.renderPopupOverlay();
         }
      }

      this.bindPopup.render(this.mouseX, this.mouseY);
      this.bindDetailsPopup.render(this.mouseX, this.mouseY);
   }

   public void place(r7DHQIEpDxNakpKZ var1, int var2, int var3, int var4, float var5, int var6, int var7, int var8, int var9) {
      this.viewportMinY = var1.y + var1.px(56.0F);
      this.viewportMaxY = var1.y + var1.height();
      this.popupViewportMaxY = var9;
      this.designX = var2 + var8;
      this.designY = var3;
      this.designWidth = var4;
      this.alpha = var5;
      this.mouseX = var6;
      this.mouseY = var7;
      this.attach(var1, var1.sx(this.designX), var1.sy(var3), var1.px(var4), var1.px(this.designHeight()));
      this.bindPopup.place(var1, var6, var7, var5);
      this.bindDetailsPopup.place(var1, var6, var7, var5);
      int var10 = this.designX + var4 - 16 - 30;
      int var11 = var10 - 6 - 18;
      this.starButton
         .place(var1, var11, var3 + 23, 18.0F, var6, var7)
         .icon(this.module.isStarred() ? "icons/menu/new/star_fill.png" : "icons/menu/new/star.png")
         .tint(this.module.isStarred() ? AccentManager.getAccent() : ThemeColors.ICON_GHOST, AccentManager.getAccent())
         .alpha(var5);
      this.moduleToggle
         .place(var1, var10, var3 + 24, 30, 16)
         .style(SZfjzdrDeTfpfA.SWITCH, ThemeColors.CONTROL_STRONG, AccentManager.getAccent())
         .alpha(var5);
      int var12 = this.designY + 64;

      for (LjcgbSdTEnGHbJ8oG var14 : this.rows) {
         if (var14.visible()) {
            var14.place(var1, this, this.designX, var12, var4, var5, var6, var7);
            var12 += 36 + Math.round(var14.extraHeight());
         }
      }
   }

   public boolean handleBindPopupClick(int var1, int var2, int var3) {
      if (this.bindDetailsPopup.captureMouseButton(var3)) {
         return true;
      }

      for (LjcgbSdTEnGHbJ8oG var5 : this.rows) {
         if (var5.captureMouse(var3)) {
            return true;
         }
      }

      boolean var7 = this.bindDetailsPopup.containsPopup(var1, var2);
      if (var7) {
         return this.bindDetailsPopup.handleMouseButton(var1, var2, var3);
      }

      boolean var8 = this.bindPopup.containsPopup(var1, var2);
      axJSeSkNke var6 = this.bindPopup.handleMouseButton(var1, var2, var3);
      if (var8) {
         if (var6.type() == P86efSMQdtqS.EDIT_BIND) {
            this.bindDetailsPopup.openForBind(this.module, var6.bindIndex(), this.bindPopup.popupX(), this.bindPopup.popupY(), 0.0F, 56.0F, 1024.0F, 640.0F);
         } else if (var6.type() == P86efSMQdtqS.CREATE_BIND) {
            this.bindDetailsPopup.openForNewBind(this.module, this.bindPopup.popupX(), this.bindPopup.popupY(), 0.0F, 56.0F, 1024.0F, 640.0F);
         } else if (var6.type() == P86efSMQdtqS.RELOAD) {
            this.module.setBind(BGQxgKlDWAZ9mTia.NONE);
            this.bindDetailsPopup.close();
            this.bindPopup.close();
         }

         return true;
      } else {
         this.bindDetailsPopup.close();
         return false;
      }
   }

   public void closeBindPopup() {
      this.bindPopup.close();
      this.bindDetailsPopup.close();
   }

   public boolean handleKey(int var1) {
      if (this.bindDetailsPopup.captureKey(var1)) {
         return true;
      }

      for (LjcgbSdTEnGHbJ8oG var3 : this.rows) {
         if (var3.key(var1)) {
            return true;
         }
      }

      return false;
   }

   public void flashHighlight() {
      this.cardHighlightAnimation.animate(1.0F, 0.0F, 2000L, L5kqOPwP6h.LINEAR);
   }

   public void releasePointer() {
      for (LjcgbSdTEnGHbJ8oG var2 : this.rows) {
         var2.releasePointer();
      }
   }

   public int designHeight() {
      int var1 = this.PAZvm4t();
      if (var1 == 0) {
         return 64;
      }

      int var2 = 64;

      for (LjcgbSdTEnGHbJ8oG var4 : this.rows) {
         if (var4.visible()) {
            var2 += 36 + Math.round(var4.extraHeight());
         }
      }

      return var2;
   }

   public boolean handleMiddleClick(int var1, int var2) {
      if (!this.hit(var1, var2, this.designX, this.designY, this.designWidth, 64.0F)) {
         return false;
      }

      this.closeOtherRows(null);
      this.bindDetailsPopup.close();
      this.bindPopup.openAt(this.module, this.designX(var1), this.designY(var2), 0.0F, 56.0F, 1024.0F, 640.0F);
      return true;
   }

   public boolean handleCharacter(int var1) {
      for (LjcgbSdTEnGHbJ8oG var3 : this.rows) {
         if (var3.character(var1)) {
            return true;
         }
      }

      return false;
   }

   public boolean handleRightClick(int var1, int var2) {
      return this.hit(var1, var2, this.designX, this.designY, this.designWidth, 64.0F);
   }

   @Override
   public void closeOtherRows(LjcgbSdTEnGHbJ8oG var1) {
      for (LjcgbSdTEnGHbJ8oG var3 : this.rows) {
         if (var3 != var1) {
            var3.closeTransient();
         }
      }
   }

   public void render(float var1, float var2) {
      boolean var3 = this.contains(this.mouseX, this.mouseY);
      this.rect(
         this.designX, this.designY, this.designWidth, this.designHeight(), var3 ? ThemeColors.MODULE_CARD_HOVER : ThemeColors.MODULE_CARD, 6.0F, this.alpha
      );
      this.outline(this.designX, this.designY, this.designWidth, this.designHeight(), ThemeColors.DIVIDER_HEADER, 6.0F, 0.5F, this.alpha);
      this.LKB0GyLMB6();
      this.XfVa9azv5();
      this.starButton.render(this.mouseX, this.mouseY);
      this.moduleToggle.render(this.mouseX, this.mouseY);
      float var4 = Math.round(this.height() - this.px(64.0F));
      if (var4 > 0.0F && this.PAZvm4t() > 0) {
         GuiRenderUtil.pushScissor(null, this.x, this.y + this.px(64.0F), this.width(), var4);
         int var5 = this.designY + 64;

         for (LjcgbSdTEnGHbJ8oG var7 : this.rows) {
            if (var7.visible()) {
               int var8 = 36 + Math.round(var7.extraHeight());
               if (this.hit(this.mouseX, this.mouseY, this.designX, var5, this.designWidth, var8)) {
                  this.rect(this.designX + 4, var5, this.designWidth - 8, var8, ThemeColors.SURFACE_HOVER, 6.0F, this.alpha);
               }

               this.rect(this.designX + 16, var5, this.designWidth - 32, 1.0F, ThemeColors.DIVIDER_SUBTLE, 0.0F, this.alpha);
               var7.render(this.mouseX, this.mouseY);
               var5 += 36 + Math.round(var7.extraHeight());
            }
         }

         GuiRenderUtil.popScissor(null);
      }
   }
}
