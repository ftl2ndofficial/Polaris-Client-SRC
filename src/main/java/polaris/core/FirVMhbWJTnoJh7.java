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
@dtp3NYrM8Z
public final class FirVMhbWJTnoJh7 extends r7DHQIEpDxNakpKZ {
   public final jh5dMzCGPLFOlq7b extras;
   public static final int HEIGHT = 136;
   public int mouseX;
   public final String[] descriptionLines;
   public static final int INPUT_HEIGHT = 28;
   public static final int MODAL_Y = 252;
   public final QxQthfsCdicsicMd input;
   public final String title;
   public final BP2gxPFFhOxVq cancelButton;
   public float pageAlpha = 1.0F;
   public static final int WIDTH = 185;
   public static final int GAP = 8;
   public static final int PADDING = 12;
   public r7DHQIEpDxNakpKZ owner;
   public static final int BUTTON_HEIGHT = 24;
   public static final int MODAL_X = 419;
   public final String titleIcon;
   public final BP2gxPFFhOxVq saveButton;
   public int mouseY;
   public final Runnable onSave;
   public static final int RADIUS = 8;
   public boolean open;

   public FirVMhbWJTnoJh7(String var1, String var2, String[] var3, QxQthfsCdicsicMd var4, Runnable var5, jh5dMzCGPLFOlq7b var6) {
      this.titleIcon = var1;
      this.title = var2;
      this.descriptionLines = var3;
      this.input = var4;
      this.onSave = var5;
      this.extras = var6 == null ? new jh5dMzCGPLFOlq7b() {} : var6;
      this.cancelButton = new BP2gxPFFhOxVq("Cancel", this::close);
      this.saveButton = new BP2gxPFFhOxVq("Save", var5)
         .colors(ColorUtil.multAlpha(ThemeColors.SYSTEM_INFORMATION, 0.9F), ThemeColors.SYSTEM_INFORMATION, ThemeColors.TEXT_TITLE);
   }

   public void open() {
      this.open = true;
      this.input.focus();
   }

   public int inputHeight() {
      return 28;
   }

   public boolean handleClick(int var1, int var2) {
      if (!this.contains(var1, var2)) {
         this.close();
         return true;
      }

      if (this.extras.click(this, var1, var2)) {
         return true;
      }

      if (this.input.handleClick(var1, var2)) {
         return true;
      }

      if (this.cancelButton.handleClick(var1, var2)) {
         return true;
      }

      this.saveButton.handleClick(var1, var2);
      return true;
   }

   public boolean handleCharacter(int var1) {
      return this.open && this.input.handleCharacter(var1);
   }

   public int headerY() {
      return 264;
   }

   public void render(float var1, float var2) {
      if (this.open) {
         r7DHQIEpDxNakpKZ var3 = this.owner == null ? this : this.owner;
         GuiRenderUtil.rect(
            var3.sx(var3.x),
            var3.sy(var3.y + 56.0F),
            var3.px(var3.width()),
            var3.px(var3.height() - 56.0F),
            0.0F,
            0.0F,
            var3.px(12.0F),
            var3.px(12.0F),
            ColorUtil.withAlpha(ThemeColors.OVERLAY, Math.round(218.0F * this.pageAlpha))
         );
         this.glassPanel(this.sx(this.x), this.sy(this.y), this.px(this.width()), this.px(this.height()), this.px(8.0F), this.px(20.0F), this.pageAlpha);
         float var4 = 264.0F;
         this.texture(this.contentX(), var4 + 1.0F, 12.0F, this.titleIcon, ThemeColors.SECONDARY, this.pageAlpha);
         this.text(
            this.contentX() + 18,
            this.centeredTextY(var4 + 7.0F, 12.0F),
            12.0F,
            RYKMgff4LlJgokK.ui(this.title),
            ThemeColors.TEXT_TITLE,
            this.pageAlpha,
            FontFamily.SF_PRO_SEMIBOLD
         );
         float var5 = 12.0F;

         for (int var6 = 0; var6 < this.descriptionLines.length; var6++) {
            this.text(
               this.contentX(),
               var4 + 22.0F + var6 * var5,
               10.0F,
               RYKMgff4LlJgokK.ui(this.descriptionLines[var6]),
               ThemeColors.SECONDARY,
               this.pageAlpha,
               FontFamily.SF_PRO_REGULAR
            );
         }

         this.input.render(var1, var2);
         this.cancelButton.render(var1, var2);
         this.saveButton.render(var1, var2);
         this.extras.render(this, this.pageAlpha);
      }
   }

   public void close() {
      this.open = false;
      this.input.blur();
   }

   public void place(r7DHQIEpDxNakpKZ var1, int var2, int var3, float var4) {
      this.owner = var1;
      this.mouseX = var2;
      this.mouseY = var3;
      this.pageAlpha = var4;
      this.attach(var1, 419.0F, 252.0F, 185.0F, 136.0F);
      if (this.open) {
         this.input.place(var1, this.contentX(), this.inputY(), this.contentWidth(), 28, var2, var3).alpha(var4);
         float var5 = (this.contentWidth() - 8) / 2.0F;
         this.cancelButton.place(var1, this.contentX(), this.aBgy9VbY(), var5, 24.0F, var2, var3).alpha(var4);
         this.saveButton.place(var1, this.contentX() + var5 + 8.0F, this.aBgy9VbY(), var5, 24.0F, var2, var3).alpha(var4);
      }
   }

   public int inputY() {
      return 316;
   }

   public int aBgy9VbY() {
      return 352;
   }

   public boolean isOpen() {
      return this.open;
   }

   public boolean handleKey(int var1) {
      if (!this.open) {
         return false;
      } else if (var1 == 256) {
         this.close();
         return true;
      } else if (var1 != 257 && var1 != 335) {
         this.input.handleKey(var1);
         return true;
      } else {
         this.onSave.run();
         return true;
      }
   }

   public int contentX() {
      return 431;
   }

   public int contentWidth() {
      return 161;
   }
}
