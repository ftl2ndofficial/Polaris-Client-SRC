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
import java.util.List;
import java.util.Map;

@esYAbDw
@nGBvL
@SRt3sbY
@Ml5nP
@VaQXV
public final class JJfUFmLYCcip extends LjcgbSdTEnGHbJ8oG {
   public static final int INLINE_GAP = 4;
   public boolean open;
   public final zLGyB5dRfWDr9WXk dropdown;
   public final Map<String, HlZ4tQfWYOT> optionTexts = new HashMap<>();
   public static final int ITEM_HEIGHT = 22;
   public String flashedOption;
   public final HPkqEGBOZT optionFlashAnimation;
   public final HPkqEGBOZT popupAnimation = new HPkqEGBOZT(0.0F, 0.0F, 150L, L5kqOPwP6h.EASE_OUT_QUAD);
   public boolean closing;
   public static final int ITEM_RADIUS = 4;

   public JJfUFmLYCcip(KeybindSetting var1) {
      super(var1);
      this.optionFlashAnimation = new HPkqEGBOZT(0.0F, 0.0F, 250L, L5kqOPwP6h.EASE_OUT_QUAD);
      this.dropdown = new BTdsrF50wI(() -> RYKMgff4LlJgokK.option(var1.getValue()));
   }

   public JJfUFmLYCcip(BooleanSetting var1) {
      super(var1);
      this.optionFlashAnimation = new HPkqEGBOZT(0.0F, 0.0F, 250L, L5kqOPwP6h.EASE_OUT_QUAD);
      this.dropdown = new pYLZoKovgyC(var1);
   }

   public int s6frsr() {
      int var1 = this.sYyqw9().size();
      return var1 <= 0 ? 0 : 8 + var1 * 22 + Math.max(0, var1 - 1) * 2;
   }

   @Override
   public float extraHeight() {
      return 0.0F;
   }

   public int FEK4OWjFI() {
      Integer var1 = warningColor(this.setting);
      return var1 == null ? ThemeColors.ICON : var1;
   }

   public int ehOvfucZC() {
      return 24;
   }

   @Override
   public boolean click(int var1, int var2) {
      if (this.dropdown.handleClick(var1, var2)) {
         if (!this.open) {
            this.host.closeOtherRows(this);
         }

         this.UWMplrXSG();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public int controlWidth() {
      return 128;
   }

   public List<String> sYyqw9() {
      if (this.setting instanceof KeybindSetting var3) {
         return var3.getModes();
      } else {
         return this.setting instanceof BooleanSetting var1 ? var1.getModes() : List.of();
      }
   }

   public void btPoRVazgygy() {
      List var1 = this.sYyqw9();
      float var2 = this.popupAnimation.getValue();
      if (!(var2 <= 0.001F) && !var1.isEmpty()) {
         float var3 = this.rowAlpha * var2;
         float var4 = -5.0F * (1.0F - var2);
         int var5 = this.gg737yN5cE();
         float var6 = this.i5Qm4miA0W() + var4;
         int var7 = this.DaUIiRk50Yhr();
         int var8 = this.s6frsr();
         this.rect(var5, var6, var7, var8, ThemeColors.CARD, 6.0F, var3);
         this.outline(var5, var6, var7, var8, ThemeColors.OUTLINES_MEDIUM, 6.0F, 0.5F, var3);
         int var9 = var5 + 4;
         int var10 = var7 - 8;

         for (int var11 = 0; var11 < var1.size(); var11++) {
            float var12 = var6 + 4.0F + var11 * this.ehOvfucZC();
            String var13 = (String)var1.get(var11);
            boolean var14 = this.setting instanceof KeybindSetting var16 && var16.isSelected(var13)
               || this.setting instanceof BooleanSetting var15 && var15.isSelected(var13);
            boolean var21 = this.hit(this.mouseX, this.mouseY, var9, var12, var10, 22.0F);
            if (var14 || var21) {
               int var22 = var14 ? ThemeColors.SURFACE_ACTIVE : ThemeColors.SURFACE_HOVER;
               this.rect(var9, var12, var10, 22.0F, var22, 4.0F, var3);
            }

            float var23 = var13.equals(this.flashedOption) ? this.optionFlashAnimation.getValue() : 0.0F;
            if (var23 > 0.001F) {
               this.rect(var9, var12, var10, 22.0F, this.alpha(ColorUtil.withAlpha(ColorUtil.WHITE, Math.round(45.0F * var23)), var3), 4.0F);
            }

            int var25 = var14 ? ThemeColors.TEXT_TITLE : ThemeColors.TEXT_TEXT;
            if (var14) {
               float var18 = 12.0F;
               float var19 = var9 + var10 - 16;
               float var20 = var12 + 5.0F;
               this.texture(var19, var20, 12.0F, "icons/menu/new/checkmark.png", AccentManager.getAccent(), var3);
            }

            int var26 = var9 + 8;
            HlZ4tQfWYOT var27 = this.optionTexts.computeIfAbsent(var13, var1x -> new HlZ4tQfWYOT(() -> RYKMgff4LlJgokK.option(var13)));
            var27.place(this, var26, var12, var10 - 26, 22.0F, this.mouseX, this.mouseY)
               .style(11.0F, FontFamily.SF_PRO_MEDIUM, var25, var3)
               .render(this.mouseX, this.mouseY);
         }
      }
   }

   @Override
   public void renderPopupOverlay() {
      if (this.open || this.closing) {
         this.btPoRVazgygy();
         if (!this.open && this.popupAnimation.isFinished()) {
            this.closing = false;
         }
      }
   }

   @Override
   public boolean hasOpenPopup() {
      return this.open || this.closing;
   }

   @Override
   public boolean popupClick(int var1, int var2) {
      if (this.zZxPOdOyoOe(var1, var2)) {
         return true;
      }

      if (this.dropdown.contains(var1, var2)) {
         this.Gv5VH6Bd();
         return true;
      }

      if (this.hit(var1, var2, this.gg737yN5cE(), this.i5Qm4miA0W(), this.DaUIiRk50Yhr(), this.s6frsr())) {
         return true;
      }

      this.Gv5VH6Bd();
      return false;
   }

   @Override
   public int labelColor() {
      return ThemeColors.TEXT_TEXT;
   }

   @Override
   public int controlHeight() {
      return 24;
   }

   @Override
   public void closeTransientImmediately() {
      this.open = false;
      this.closing = false;
      this.popupAnimation.animate(0.0F, 0.0F, 0L, L5kqOPwP6h.EASE_OUT_QUAD);
   }

   public int i5Qm4miA0W() {
      return this.controlY() + this.controlHeight() + 3;
   }

   public void UWMplrXSG() {
      if (this.open) {
         this.Gv5VH6Bd();
      } else {
         this.open = true;
         this.closing = false;
         this.popupAnimation.animate(0.0F, 1.0F, 150L, L5kqOPwP6h.EASE_OUT_QUAD);
      }
   }

   public int gg737yN5cE() {
      int var1 = this.DaUIiRk50Yhr();
      int var2 = this.controlX() + this.controlWidth();
      return Math.max(this.rowX + 16, var2 - var1);
   }

   @Override
   public boolean controlRendersWarning() {
      return true;
   }

   public int DaUIiRk50Yhr() {
      return Math.max(this.controlWidth() + 30, 135);
   }

   @Override
   public void closeTransient() {
      this.Gv5VH6Bd();
   }

   @Override
   public void renderControl() {
      this.dropdown.setOpen(this.open);
      this.dropdown.render(this.mouseX, this.mouseY);
   }

   public boolean zZxPOdOyoOe(int var1, int var2) {
      List var3 = this.sYyqw9();

      for (int var4 = 0; var4 < var3.size(); var4++) {
         if (this.hit(var1, var2, this.gg737yN5cE() + 4, this.i5Qm4miA0W() + 4 + var4 * this.ehOvfucZC(), this.DaUIiRk50Yhr() - 8, 22.0F)) {
            String var5 = (String)var3.get(var4);
            if (this.setting instanceof KeybindSetting var6) {
               var6.setValue(var5);
               this.Gv5VH6Bd();
            } else if (this.setting instanceof BooleanSetting var7) {
               var7.setSelected(var5, !var7.isSelected(var5));
               this.flashedOption = var5;
               this.optionFlashAnimation.animate(1.0F, 0.0F, 250L, L5kqOPwP6h.EASE_OUT_QUAD);
            }

            return true;
         }
      }

      return false;
   }

   public void Gv5VH6Bd() {
      if (this.open) {
         this.closing = true;
         this.popupAnimation.animate(this.popupAnimation.getValue(), 0.0F, 120L, L5kqOPwP6h.EASE_OUT_QUAD);
      }

      this.open = false;
   }

   @Override
   public void placeControl(r7DHQIEpDxNakpKZ var1) {
      this.dropdown
         .place(var1, this.controlX(), this.controlY(), this.controlWidth(), this.controlHeight())
         .color(this.FEK4OWjFI())
         .warning(warningColor(this.setting))
         .alpha(this.rowAlpha);
   }
}
