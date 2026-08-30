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


import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

@esYAbDw
@VaQXV
@Ml5nP
@nGBvL
public final class QxQthfsCdicsicMd extends r7DHQIEpDxNakpKZ {
   public float alpha;
   public final Supplier<String> valueSupplier;
   public float mouseX;
   public boolean focused;
   public boolean masked;
   public final Consumer<String> valueConsumer;
   public static final String EMPTY_PLACEHOLDER = "Empty";
   public float mouseY;
   public Predicate<String> filter;
   public String placeholder = "Empty";
   public boolean allSelected;

   public QxQthfsCdicsicMd(Supplier<String> var1, Consumer<String> var2) {
      this.filter = var0 -> true;
      this.alpha = 1.0F;
      this.valueSupplier = var1;
      this.valueConsumer = var2;
   }

   public static int jdZphR(int var0, float var1) {
      return ColorUtil.multAlpha(var0, var1);
   }

   public boolean handleCharacter(int var1) {
      if (!this.focused) {
         return false;
      }

      if (FdD9LFDooEohwcifNl.shortcutDown()) {
         return true;
      }

      if (!Character.isISOControl(var1) && Character.isValidCodePoint(var1)) {
         String var2 = this.allSelected ? "" : this.as8v9r7JZb();
         this.qZhUWeMEt(var2 + new String(Character.toChars(var1)));
      }

      return true;
   }

   public QxQthfsCdicsicMd filter(Predicate<String> var1) {
      this.filter = var1;
      return this;
   }

   public QxQthfsCdicsicMd alpha(float var1) {
      this.alpha = var1;
      return this;
   }

   public String as8v9r7JZb() {
      String var1 = this.valueSupplier.get();
      return var1 == null ? "" : var1;
   }

   public void focus() {
      this.focused = true;
      this.allSelected = false;
   }

   public QxQthfsCdicsicMd place(r7DHQIEpDxNakpKZ var1, int var2, int var3, int var4, int var5, float var6, float var7) {
      this.attach(var1, var2, var3, var4, var5);
      this.mouseX = var6;
      this.mouseY = var7;
      return this;
   }

   public boolean handleKey(int var1) {
      if (!this.focused) {
         return false;
      }

      if (var1 != 256 && var1 != 257 && var1 != 335) {
         if (FdD9LFDooEohwcifNl.shortcutDown()) {
            if (var1 == 65) {
               this.allSelected = !this.as8v9r7JZb().isEmpty();
               return true;
            }

            if (var1 == 67) {
               if (this.allSelected) {
                  FdD9LFDooEohwcifNl.set(this.as8v9r7JZb());
               }

               return true;
            }

            if (var1 == 88) {
               if (this.allSelected) {
                  FdD9LFDooEohwcifNl.set(this.as8v9r7JZb());
                  this.qZhUWeMEt("");
               }

               return true;
            }

            if (var1 == 86) {
               String var2 = this.allSelected ? "" : this.as8v9r7JZb();
               this.qZhUWeMEt(var2 + FdD9LFDooEohwcifNl.get());
               return true;
            }
         }

         if (var1 == 259) {
            if (this.allSelected) {
               this.qZhUWeMEt("");
            } else {
               this.vqcPSF();
            }
         }

         return true;
      } else {
         this.blur();
         return true;
      }
   }

   public QxQthfsCdicsicMd placeholder(String var1) {
      this.placeholder = var1;
      return this;
   }

   public boolean handleClick(float var1, float var2) {
      this.focused = this.contains(var1, var2);
      this.allSelected = false;
      return this.focused;
   }

   public void vqcPSF() {
      String var1 = this.as8v9r7JZb();
      if (!var1.isEmpty()) {
         int var2 = var1.codePointBefore(var1.length());
         this.qZhUWeMEt(var1.substring(0, var1.length() - Character.charCount(var2)));
      }
   }

   public void blur() {
      this.focused = false;
      this.allSelected = false;
   }

   public void render(float var1, float var2) {
      this.mouseX = var1;
      this.mouseY = var2;
      boolean var3 = this.contains(var1, var2);
      String var4 = this.as8v9r7JZb();
      boolean var5 = this.focused || !var4.isEmpty();
      int var6 = !this.focused && !var3 ? ThemeColors.BACKGROUND_SURFACE_M : ThemeColors.BACKGROUND_SURFACE_S;
      int var7 = this.focused ? ThemeColors.TEXT_TEXT : (var5 ? ThemeColors.TEXT_TITLE : ThemeColors.TEXT_GHOST);
      FontFamily var8 = var5 ? FontFamily.SF_PRO_MEDIUM : FontFamily.SF_PRO_REGULAR;
      String var9 = this.masked ? "•".repeat(var4.codePointCount(0, var4.length())) : var4;
      String var10 = this.focused && !this.allSelected ? var9 + "|" : (var5 ? var9 : this.placeholder);
      GuiRenderUtil.rect(this.sx(this.x), this.sy(this.y), this.px(this.width), this.px(this.height), this.px(4.0F), jdZphR(var6, this.alpha));
      GuiRenderUtil.outline(
         this.sx(this.x),
         this.sy(this.y),
         this.px(this.width),
         this.px(this.height),
         this.px(4.0F),
         Math.max(0.5F, this.px(0.5F)),
         jdZphR(ThemeColors.OUTLINES_SMALL, this.alpha)
      );
      float var11 = 10.0F;
      float var12 = GuiRenderUtil.textWidth(var8, var10, this.px(var11)) / Math.max(0.001F, this.px(1.0F));
      float var13 = this.x + 8.0F;
      float var14 = Math.max(1, 112);
      float var15 = var12 > var14 ? var13 - (var12 - var14) : var13;
      float var16 = this.centeredTextY(this.y + this.height() / 2.0F, var11);
      float var17 = Math.max(1.0F, this.height() - 8.0F);
      GuiRenderUtil.pushScissor(null, this.sx(var13), this.sy(this.y + 4.0F), this.px(var14), this.px(var17));
      if (this.focused && this.allSelected && !var9.isEmpty()) {
         GuiRenderUtil.rect(
            this.sx(var15),
            this.sy(this.y + 4.0F),
            this.px(GuiRenderUtil.textWidth(var8, var9, this.px(var11)) / Math.max(0.001F, this.px(1.0F))),
            this.px(var17),
            this.px(2.0F),
            jdZphR(AccentManager.getAccent(), this.alpha * 0.55F)
         );
      }

      GuiRenderUtil.text(var8, var10, this.sx(var15), this.sy(var16), this.px(var11), jdZphR(var7, this.alpha));
      GuiRenderUtil.popScissor(null);
   }

   public boolean isFocused() {
      return this.focused;
   }

   public QxQthfsCdicsicMd masked(boolean var1) {
      this.masked = var1;
      return this;
   }

   public void qZhUWeMEt(String var1) {
      String var2 = var1 == null ? "" : var1.replaceAll("\\R", " ");
      if (this.filter.test(var2)) {
         this.valueConsumer.accept(var2);
         this.allSelected = false;
      }
   }
}
