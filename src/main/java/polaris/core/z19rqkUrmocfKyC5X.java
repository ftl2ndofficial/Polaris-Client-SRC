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


@Ml5nP
@VaQXV
@nGBvL
@SRt3sbY
public final class z19rqkUrmocfKyC5X extends r7DHQIEpDxNakpKZ {
   public int mouseX;
   public static final int ITEM_RADIUS = 4;
   public boolean open;
   public float popupY;
   public float maxX;
   public float maxY;
   public static final int ITEM_HEIGHT = 32;
   public float popupX;
   public float minX;
   public final HPkqEGBOZT animation;
   public static final int POPUP_WIDTH = 144;
   public Module module;
   public float alpha = 1.0F;
   public static final int ITEM_WIDTH = 132;
   public static final int ICON_TEXT_GAP = 6;
   public static final int POPUP_PADDING = 6;
   public static final int POPUP_GAP = 2;
   public static final int ICON_SIZE = 12;
   public static final int DIVIDER_TOP_MARGIN = 8;
   public static final int DIVIDER_BOTTOM_MARGIN = 3;
   public float minY;
   public int mouseY;

   public z19rqkUrmocfKyC5X() {
      this.animation = new HPkqEGBOZT(0.0F, 0.0F, 150L, L5kqOPwP6h.EASE_OUT_QUAD);
   }

   public float fDtU0UCFro4(int var1) {
      return this.popupY + 6.0F + var1 * 34;
   }

   public void render(float var1, float var2) {
      float var3 = this.animation.getValue();
      if (this.module != null && !(var3 <= 0.001F)) {
         float var4 = this.alpha;
         float var5 = this.popupY;
         this.alpha = var4 * var3;
         this.popupY = var5 - 6.0F * (1.0F - var3);

         try {
            this.fG0JqCph3w0B();
         } finally {
            this.alpha = var4;
            this.popupY = var5;
         }
      } else {
         if (!this.open) {
            this.module = null;
         }
      }
   }

   public void cTpFvEO() {
      this.popupX = hpNFtD(this.popupX, this.minX, this.maxX - 144.0F);
      this.popupY = hpNFtD(this.popupY, this.minY, this.iAwvmu());
   }

   public boolean containsPopup(int var1, int var2) {
      return this.open && this.hit(var1, var2, this.popupX, this.popupY, 144.0F, this.xZCa2NwLIsjR());
   }

   public boolean isOpen() {
      return this.open;
   }

   public float OJsDwu6lIoDK() {
      return this.T4uZ4P() + 3.0F;
   }

   public void close() {
      if (this.open) {
         this.animation.animate(this.animation.getValue(), 0.0F, 120L, L5kqOPwP6h.EASE_OUT_QUAD);
      }

      this.open = false;
   }

   public void rlHsgAbCB0Kv(float var1, float var2, float var3, String var4, int var5) {
      String var6 = vsFmqaPOJ(var4, this.px(12.0F), this.px(var3));
      GuiRenderUtil.pushScissor(null, this.sx(var1), this.sy(var2 - 16.0F), this.px(var3), this.px(32.0F));
      this.text(var1, this.centeredTextY(var2, 12.0F), 12.0F, var6, var5, this.alpha, FontFamily.SF_PRO_MEDIUM);
      GuiRenderUtil.popScissor(null);
   }

   public float T4uZ4P() {
      return this.fDtU0UCFro4(0) + 32.0F + 8.0F;
   }

   public void place(r7DHQIEpDxNakpKZ var1, int var2, int var3, float var4) {
      this.attach(var1, var1.x, var1.y, var1.width(), var1.height());
      this.mouseX = var2;
      this.mouseY = var3;
      this.alpha = var4;
      this.cTpFvEO();
   }

   public float popupY() {
      return this.popupY;
   }

   public axJSeSkNke handleMouseButton(int var1, int var2, int var3) {
      if (!this.open || this.module == null) {
         return axJSeSkNke.NONE;
      }

      if (!this.containsPopup(var1, var2)) {
         this.close();
         return axJSeSkNke.NONE;
      }

      if (var3 != 0) {
         return axJSeSkNke.NONE;
      }

      if (!this.hit(var1, var2, this.popupX + 6.0F, this.fDtU0UCFro4(0), 132.0F, 32.0F)) {
         if (this.hit(var1, var2, this.popupX + 6.0F, this.OJsDwu6lIoDK(), 132.0F, 32.0F)) {
            return new axJSeSkNke(P86efSMQdtqS.CREATE_BIND, -1);
         } else {
            return this.hit(var1, var2, this.popupX + 6.0F, this.zkx9ovM1Ic(), 132.0F, 32.0F) ? new axJSeSkNke(P86efSMQdtqS.RELOAD, -1) : axJSeSkNke.NONE;
         }
      } else {
         return !this.module.getBind().isBound() ? new axJSeSkNke(P86efSMQdtqS.CREATE_BIND, -1) : new axJSeSkNke(P86efSMQdtqS.EDIT_BIND, 0);
      }
   }

   public static String vsFmqaPOJ(String var0, float var1, float var2) {
      if (GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, var0, var1) <= var2) {
         return var0;
      }

      StringBuilder var3 = new StringBuilder(var0);

      while (var3.length() > 0) {
         var3.deleteCharAt(var3.length() - 1);
         if (GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, var3 + "...", var1) <= var2) {
            return var3 + "...";
         }
      }

      return "...";
   }

   public float xZCa2NwLIsjR() {
      return this.zkx9ovM1Ic() + 32.0F + 6.0F - this.popupY;
   }

   public void HxIfmvkvu68i(float var1, float var2, String var3, String var4, int var5) {
      boolean var6 = this.hit(this.mouseX, this.mouseY, var1, var2, 132.0F, 32.0F);
      if (var6) {
         this.rect(var1, var2, 132.0F, 32.0F, ThemeColors.OUTLINES_SMALL, 4.0F, this.alpha);
      }

      float var7 = var1 + 6.0F;
      float var8 = var2 + 10.0F;
      this.texture(var7, var8, 12.0F, var3, var5, this.alpha);
      float var9 = var7 + 12.0F + 6.0F;
      float var10 = Math.max(1.0F, var1 + 132.0F - 6.0F - var9);
      this.rlHsgAbCB0Kv(var9, var8 + 6.0F, var10, var4, var5);
   }

   public static float hpNFtD(float var0, float var1, float var2) {
      return var2 < var1 ? var1 : Math.max(var1, Math.min(var2, var0));
   }

   public float zkx9ovM1Ic() {
      return this.OJsDwu6lIoDK() + 32.0F + 2.0F;
   }

   public void openAt(Module var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      if (var1 == null) {
         this.closeImmediately();
      } else {
         this.module = var1;
         this.open = true;
         this.popupX = var2;
         this.popupY = var3;
         this.minX = var4;
         this.minY = var5;
         this.maxX = var6;
         this.maxY = var7;
         this.animation.animate(0.0F, 1.0F, 150L, L5kqOPwP6h.EASE_OUT_QUAD);
         this.cTpFvEO();
      }
   }

   public float iAwvmu() {
      float var1 = this.maxY - this.xZCa2NwLIsjR();
      return Math.max(this.minY, var1);
   }

   public void closeImmediately() {
      this.open = false;
      this.module = null;
      this.animation.animate(0.0F, 0.0F, 0L, L5kqOPwP6h.EASE_OUT_QUAD);
   }

   public float popupX() {
      return this.popupX;
   }

   public void fG0JqCph3w0B() {
      this.glassPanel(this.sx(this.popupX), this.sy(this.popupY), this.px(144.0F), this.px(this.xZCa2NwLIsjR()), this.px(6.0F), this.px(20.0F), this.alpha);
      float var1 = this.popupX + 6.0F;
      if (!this.module.getBind().isBound()) {
         this.HxIfmvkvu68i(
            var1,
            this.fDtU0UCFro4(0),
            "icons/menu/new/keyboard.png",
            RYKMgff4LlJgokK.ui("Unbound"),
            ThemeColors.SECONDARY_DARK
         );
      } else {
         this.HxIfmvkvu68i(
            var1, this.fDtU0UCFro4(0), "icons/menu/new/keyboard.png", RYKMgff4LlJgokK.bind(this.module.getBind().getDisplayName()), ThemeColors.TEXT_TEXT
         );
      }

      float var2 = this.T4uZ4P();
      this.rect(var1, var2, 132.0F, 1.0F, ThemeColors.OUTLINES_MEDIUM, 0.0F, this.alpha);
      this.HxIfmvkvu68i(
         var1, this.OJsDwu6lIoDK(), "icons/menu/new/plus.png", RYKMgff4LlJgokK.ui("New Hotkey"), ThemeColors.TEXT_TEXT
      );
      this.HxIfmvkvu68i(
         var1, this.zkx9ovM1Ic(), "icons/menu/new/progress.png", RYKMgff4LlJgokK.ui("Reset"), ThemeColors.TRAFFIC_CLOSE
      );
   }
}
