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


import java.util.HashMap;
import java.util.Map;

@SRt3sbY
public final class gWQ5eEk4DFi69e extends r7DHQIEpDxNakpKZ {
   public static final int ITEM_WIDTH = 132;
   public float minY;
   public float minX;
   public static final int KEY_ROW_Y = 6;
   public static final int ICON_TEXT_GAP = 6;
   public static final int POPUP_HEIGHT = 148;
   public static final int DELETE_ROW_Y = 108;
   public static final int VISIBLE_ROW_Y = 74;
   public boolean open;
   public static final int POPUP_GAP = 2;
   public static final int VALUE_PADDING_RIGHT = 12;
   public float popupX;
   public Module module;
   public static final Map<Module, Boolean> BIND_VISIBILITIES = new HashMap<>();
   public static final int POPUP_OFFSET_X = 8;
   public int bindIndex;
   public float maxY;
   public float popupY;
   public float maxX;
   public jgOxKIrwqG pendingBindMode;
   public static final int POPUP_WIDTH = 144;
   public float alpha;
   public static final int POPUP_PADDING = 6;
   public static final int ICON_SIZE = 12;
   public static final int ITEM_RADIUS = 4;
   public int mouseY;
   public static final Map<Module, jgOxKIrwqG> BIND_MODES = new HashMap<>();
   public static final int MODE_ROW_Y = 40;
   public boolean listeningForBind;
   public final dIG1YuuDeak1jT visibleToggle = new dIG1YuuDeak1jT(
      () -> this.module != null && this.L6yhc7(), this::fzC5mOiwf, SZfjzdrDeTfpfA.SWITCH, ThemeColors.CONTROL_STRONG, AccentManager.getAccent()
   );
   public int mouseX;
   public final HPkqEGBOZT animation;
   public boolean pendingBindVisible;
   public static final int ITEM_HEIGHT = 32;

   public gWQ5eEk4DFi69e() {
      this.bindIndex = -1;
      this.alpha = 1.0F;
      this.animation = new HPkqEGBOZT(0.0F, 0.0F, 150L, L5kqOPwP6h.EASE_OUT_QUAD);
      this.pendingBindMode = jgOxKIrwqG.TOGGLE;
      this.pendingBindVisible = true;
   }

   public void x5fRN8gPy(r7DHQIEpDxNakpKZ var1) {
      if (this.module != null) {
         float var2 = this.animation.getValue();
         this.visibleToggle
            .place(var1, Math.round(this.popupX + 144.0F - 6.0F - 30.0F), Math.round(this.popupY + 74.0F + 8.0F - 6.0F * (1.0F - var2)), 30, 16)
            .style(SZfjzdrDeTfpfA.SWITCH, ThemeColors.CONTROL_STRONG, AccentManager.getAccent())
            .alpha(this.alpha * var2);
      }
   }

   public void YkAZAWPfH() {
      if (this.module != null && this.bindIndex >= 0) {
         this.module.setBind(BGQxgKlDWAZ9mTia.NONE);
      }

      this.close();
   }

   public boolean captureMouseButton(int var1) {
      if (this.isListeningForBind() && this.module != null) {
         this.KczisaQfBIWk(BGQxgKlDWAZ9mTia.mouse(var1));
         return true;
      } else {
         return false;
      }
   }

   public void place(r7DHQIEpDxNakpKZ var1, int var2, int var3, float var4) {
      this.attach(var1, var1.x, var1.y, var1.width(), var1.height());
      this.mouseX = var2;
      this.mouseY = var3;
      this.alpha = var4;
      if (this.open) {
         this.x5fRN8gPy(var1);
      }
   }

   public void close() {
      this.open = false;
      this.module = null;
      this.bindIndex = -1;
      this.listeningForBind = false;
      this.pendingBindMode = jgOxKIrwqG.TOGGLE;
      this.pendingBindVisible = true;
   }

   public void hdC0UaJHyID(Module var1, int var2, boolean var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      this.module = var1;
      this.bindIndex = var2;
      this.listeningForBind = var3;
      this.pendingBindMode = this.vNMn9Wt(var2) ? this.Bjv5IUwsbCRH() : jgOxKIrwqG.TOGGLE;
      this.pendingBindVisible = !this.vNMn9Wt(var2) || this.L6yhc7();
      if (!this.open) {
         this.animation.animate(0.0F, 1.0F, 150L, L5kqOPwP6h.EASE_OUT_QUAD);
      }

      this.open = true;
      this.minX = var6;
      this.minY = var7;
      this.maxX = var8;
      this.maxY = var9;
      float var10 = var4 + 144.0F + 8.0F;
      float var11 = var4 - 144.0F - 8.0F;
      this.popupX = var10 + 144.0F <= var8 ? var10 : var11;
      this.popupY = var5;
      this.XXFgNRkoiOla();
      this.x5fRN8gPy(this);
   }

   public jgOxKIrwqG Bjv5IUwsbCRH() {
      return this.module != null && this.vNMn9Wt(this.bindIndex) ? BIND_MODES.getOrDefault(this.module, jgOxKIrwqG.TOGGLE) : this.pendingBindMode;
   }

   public void Befpxd(float var1, float var2, String var3, String var4, String var5, int var6, int var7) {
      boolean var8 = this.hit(this.mouseX, this.mouseY, var1, var2, 132.0F, 32.0F);
      if (var8) {
         this.rect(var1, var2, 132.0F, 32.0F, ThemeColors.OUTLINES_SMALL, 4.0F, this.alpha);
      }

      float var9 = var1 + 6.0F;
      float var10 = var2 + 10.0F;
      this.texture(var9, var10, 12.0F, var3, var6, this.alpha);
      this.oVJFVWd(var9 + 12.0F + 6.0F, var10 + 6.0F, var4, var6);
      if (var5 != null) {
         this.dlurGUrOmG2N(var1 + 132.0F - 12.0F, var10 + 6.0F, var5, var7);
      }
   }

   public boolean L6yhc7() {
      return this.module != null && this.vNMn9Wt(this.bindIndex) ? BIND_VISIBILITIES.getOrDefault(this.module, true) : this.pendingBindVisible;
   }

   public void GveozX4(jgOxKIrwqG var1) {
      if (this.module != null && this.vNMn9Wt(this.bindIndex)) {
         BIND_MODES.put(this.module, var1);
      } else {
         this.pendingBindMode = var1;
      }
   }

   public boolean containsPopup(int var1, int var2) {
      return this.open && this.hit(var1, var2, this.popupX, this.popupY, 144.0F, 148.0F);
   }

   public void openForBind(Module var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.hdC0UaJHyID(var1, var2, false, var3, var4, var5, var6, var7, var8);
   }

   public boolean handleMouseButton(int var1, int var2, int var3) {
      if (!this.open || this.module == null) {
         return false;
      }

      if (!this.containsPopup(var1, var2)) {
         this.close();
         return false;
      }

      if (var3 != 0) {
         return true;
      }

      float var4 = this.popupX + 6.0F;
      if (this.hit(var1, var2, var4, this.popupY + 6.0F, 132.0F, 32.0F)) {
         this.listeningForBind = true;
         return true;
      }

      if (this.hit(var1, var2, var4, this.popupY + 40.0F, 132.0F, 32.0F)) {
         jgOxKIrwqG var5 = this.Bjv5IUwsbCRH() == jgOxKIrwqG.TOGGLE ? jgOxKIrwqG.HOLD : jgOxKIrwqG.TOGGLE;
         this.GveozX4(var5);
         return true;
      }

      if (this.hit(var1, var2, var4, this.popupY + 74.0F, 132.0F, 32.0F)) {
         if (!this.visibleToggle.handleClick(var1, var2)) {
            this.fzC5mOiwf();
         }

         return true;
      } else if (this.hit(var1, var2, var4, this.popupY + 108.0F, 132.0F, 32.0F)) {
         this.YkAZAWPfH();
         return true;
      } else {
         return true;
      }
   }

   public void dlurGUrOmG2N(float var1, float var2, String var3, int var4) {
      this.textRight(var1, this.centeredTextY(var2, 12.0F), 12.0F, var3, var4, this.alpha, FontFamily.SF_PRO_MEDIUM);
   }

   public boolean isListeningForBind() {
      return this.open && this.listeningForBind;
   }

   public String U9GvkzYOaB2k() {
      return RYKMgff4LlJgokK.option(this.Bjv5IUwsbCRH() == jgOxKIrwqG.HOLD ? "Hold" : "Toggle");
   }

   public void XXFgNRkoiOla() {
      this.popupX = STqJTRcMwx9(this.popupX, this.minX, this.maxX - 144.0F);
      this.popupY = STqJTRcMwx9(this.popupY, this.minY, this.maxY - 148.0F);
   }

   public void oVJFVWd(float var1, float var2, String var3, int var4) {
      this.text(var1, this.centeredTextY(var2, 12.0F), 12.0F, var3, var4, this.alpha, FontFamily.SF_PRO_MEDIUM);
   }

   public void fzC5mOiwf() {
      if (this.module != null && this.vNMn9Wt(this.bindIndex)) {
         BIND_VISIBILITIES.put(this.module, !this.L6yhc7());
      } else {
         this.pendingBindVisible = !this.pendingBindVisible;
      }
   }

   public void openForNewBind(Module var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.hdC0UaJHyID(var1, -1, false, var2, var3, var4, var5, var6, var7);
   }

   public void KczisaQfBIWk(BGQxgKlDWAZ9mTia var1) {
      if (this.module != null) {
         jgOxKIrwqG var2 = this.Bjv5IUwsbCRH();
         boolean var3 = this.L6yhc7();
         this.module.setBind(var1);
         if (var1.isBound()) {
            BIND_MODES.put(this.module, var2);
            BIND_VISIBILITIES.put(this.module, var3);
            this.bindIndex = 0;
         } else {
            this.bindIndex = -1;
         }

         this.listeningForBind = false;
      }
   }

   public void ncNqEKHW() {
      this.glassPanel(this.sx(this.popupX), this.sy(this.popupY), this.px(144.0F), this.px(148.0F), this.px(6.0F), this.px(20.0F), this.alpha);
      float var1 = this.popupX + 6.0F;
      int var2 = this.listeningForBind ? AccentManager.getAccent() : ThemeColors.SECONDARY_DARK;
      this.Befpxd(
         var1,
         this.popupY + 6.0F,
         "icons/menu/new/keyboard.png",
         RYKMgff4LlJgokK.setting("Key"),
         this.KbkYayxR(),
         ThemeColors.TEXT_TEXT,
         var2
      );
      this.Befpxd(
         var1,
         this.popupY + 40.0F,
         "icons/menu/new/keyboard.png",
         RYKMgff4LlJgokK.setting("Mode"),
         this.U9GvkzYOaB2k(),
         ThemeColors.TEXT_TEXT,
         ThemeColors.SECONDARY_DARK
      );
      this.b31GiTL2J8u(var1, this.popupY + 74.0F);
      this.Befpxd(
         var1,
         this.popupY + 108.0F,
         "icons/menu/new/trash.png",
         RYKMgff4LlJgokK.ui("Delete"),
         null,
         ThemeColors.TRAFFIC_CLOSE,
         ThemeColors.TRAFFIC_CLOSE
      );
   }

   public String KbkYayxR() {
      if (this.listeningForBind) {
         return RYKMgff4LlJgokK.ui("Press");
      } else {
         return this.module != null && this.vNMn9Wt(this.bindIndex)
            ? RYKMgff4LlJgokK.bind(this.module.getBind().getDisplayName())
            : RYKMgff4LlJgokK.ui("Unbound");
      }
   }

   public boolean isOpen() {
      return this.open;
   }

   public void render(float var1, float var2) {
      if (this.open && this.module != null) {
         float var3 = this.animation.getValue();
         float var4 = this.alpha;
         float var5 = this.popupY;
         this.alpha = var4 * var3;
         this.popupY = var5 - 6.0F * (1.0F - var3);

         try {
            this.ncNqEKHW();
         } finally {
            this.alpha = var4;
            this.popupY = var5;
         }
      }
   }

   public boolean captureKey(int var1) {
      if (!this.isListeningForBind() || this.module == null) {
         return false;
      }

      if (var1 == 256) {
         if (this.bindIndex < 0) {
            this.close();
         } else {
            this.listeningForBind = false;
         }

         return true;
      } else if (var1 != 259 && var1 != 261) {
         this.KczisaQfBIWk(BGQxgKlDWAZ9mTia.keyboard(var1));
         return true;
      } else {
         this.YkAZAWPfH();
         return true;
      }
   }

   public void b31GiTL2J8u(float var1, float var2) {
      boolean var3 = this.hit(this.mouseX, this.mouseY, var1, var2, 132.0F, 32.0F);
      if (var3) {
         this.rect(var1, var2, 132.0F, 32.0F, ThemeColors.OUTLINES_SMALL, 4.0F, this.alpha);
      }

      float var4 = var1 + 6.0F;
      float var5 = var2 + 10.0F;
      this.texture(var4, var5, 12.0F, "icons/menu/new/eyeopen.png", ThemeColors.TEXT_TEXT, this.alpha);
      this.oVJFVWd(var4 + 12.0F + 6.0F, var5 + 6.0F, RYKMgff4LlJgokK.ui("Visible"), ThemeColors.TEXT_TEXT);
      this.visibleToggle.render(this.mouseX, this.mouseY);
   }

   public boolean vNMn9Wt(int var1) {
      return this.module != null && var1 >= 0 && this.module.getBind().isBound();
   }

   public static float STqJTRcMwx9(float var0, float var1, float var2) {
      return var2 < var1 ? var1 : Math.max(var1, Math.min(var2, var0));
   }
}
