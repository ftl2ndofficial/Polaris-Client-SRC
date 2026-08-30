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
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

@VaQXV
public final class duvSZjWXg0pSGYD extends r7DHQIEpDxNakpKZ {
   public float designY;
   public boolean closing;
   public float pageAlpha;
   public float hoverMouseY;
   public boolean open;
   public float hoverMouseX;
   public final IntSupplier selectedIndex;
   public final IntConsumer onPick;
   public final HPkqEGBOZT animation;
   public float designX;
   public final Supplier<String[]> options;
   public final Map<String, r16IDHhSkPn> optionTexts = new HashMap<>();

   public duvSZjWXg0pSGYD(Supplier<String[]> var1, IntSupplier var2, IntConsumer var3) {
      this.animation = new HPkqEGBOZT(0.0F, 0.0F, 150L, L5kqOPwP6h.EASE_OUT_QUAD);
      this.pageAlpha = 1.0F;
      this.options = var1;
      this.selectedIndex = var2;
      this.onPick = var3;
   }

   public void toggle() {
      if (this.open) {
         this.close();
      } else {
         this.open = true;
         this.closing = false;
         this.animation.animate(0.0F, 1.0F, 150L, L5kqOPwP6h.EASE_OUT_QUAD);
      }
   }

   public duvSZjWXg0pSGYD place(r7DHQIEpDxNakpKZ var1, float var2, float var3, float var4, float var5, float var6) {
      this.designX = var2;
      this.designY = var3;
      this.hoverMouseX = var4;
      this.hoverMouseY = var5;
      this.pageAlpha = var6;
      this.attach(var1, var2, var3, this.JBIVT5Fvl(), this.sKmXMMobauj());
      return this;
   }

   public boolean isOpen() {
      return this.open;
   }

   public void render(float var1, float var2) {
      if (this.open || this.closing) {
         float var3 = this.animation.getValue();
         if (var3 <= 0.001F) {
            if (!this.open && this.animation.isFinished()) {
               this.closing = false;
            }
         } else {
            float var4 = this.pageAlpha * var3;
            float var5 = -6.0F * (1.0F - var3);
            String[] var6 = this.options.get();
            float var7 = this.designY + var5;
            GuiRenderUtil.rect(
               this.sx(this.designX),
               this.sy(var7),
               this.px(this.JBIVT5Fvl()),
               this.px(this.sKmXMMobauj()),
               this.px(6.0F),
               ColorUtil.multAlpha(ThemeColors.CARD, var4)
            );
            GuiRenderUtil.outline(
               this.sx(this.designX),
               this.sy(var7),
               this.px(this.JBIVT5Fvl()),
               this.px(this.sKmXMMobauj()),
               this.px(6.0F),
               Math.max(0.5F, this.px(0.5F)),
               ColorUtil.multAlpha(ThemeColors.OUTLINES_MEDIUM, var4)
            );
            int var8 = this.selectedIndex.getAsInt();
            float var9 = this.designX + 6.0F;
            float var10 = this.JBIVT5Fvl() - 12;
            float var11 = 34.0F;

            for (int var12 = 0; var12 < var6.length; var12++) {
               float var13 = var7 + 6.0F + var12 * var11;
               boolean var14 = var12 == var8;
               if (var14) {
                  GuiRenderUtil.rect(
                     this.sx(var9), this.sy(var13), this.px(var10), this.px(32.0F), this.px(4.0F), ColorUtil.multAlpha(ThemeColors.SURFACE_ACTIVE, var4)
                  );
                  float var15 = this.px(12.0F);
                  float var16 = var9 + var10 - 16.0F;
                  float var17 = var13 + 10.0F;
                  String var18 = QJfrKsqUBj.get("icons/menu/new/checkmark.png", var15, var15).toString();
                  GuiRenderUtil.image(var18, this.sx(var16), this.sy(var17), var15, var15, 0.0F, ColorUtil.multAlpha(ThemeColors.TEXT_TITLE, var4));
               }

               String var19 = var6[var12];
               r16IDHhSkPn var20 = this.optionTexts.computeIfAbsent(var19, r16IDHhSkPn::new);
               var20.rqfSDrlHQk(this, var9 + 10.0F, var13, var10 - 32.0F, 32.0F, var14 ? ThemeColors.TEXT_TITLE : ThemeColors.SECONDARY, var4, var1, var2);
            }
         }
      }
   }

   public int sKmXMMobauj() {
      int var1 = this.options.get().length;
      return 12 + var1 * 32 + Math.max(0, var1 - 1) * 2;
   }

   public void closeImmediately() {
      this.open = false;
      this.closing = false;
      this.animation.animate(0.0F, 0.0F, 0L, L5kqOPwP6h.EASE_OUT_QUAD);
   }

   public void close() {
      if (this.open) {
         this.closing = true;
         this.animation.animate(this.animation.getValue(), 0.0F, 120L, L5kqOPwP6h.EASE_OUT_QUAD);
      }

      this.open = false;
   }

   public boolean handleClick(float var1, float var2) {
      if (!this.open) {
         return false;
      }

      String[] var3 = this.options.get();
      float var4 = this.designX + 6.0F;
      float var5 = this.JBIVT5Fvl() - 12;
      float var6 = 34.0F;

      for (int var7 = 0; var7 < var3.length; var7++) {
         float var8 = this.designY + 6.0F + var7 * var6;
         if (var1 >= var4 && var1 <= var4 + var5 && var2 >= var8 && var2 <= var8 + 32.0F) {
            this.onPick.accept(var7);
            this.close();
            return true;
         }
      }

      this.close();
      return false;
   }

   public int JBIVT5Fvl() {
      return 144;
   }
}
