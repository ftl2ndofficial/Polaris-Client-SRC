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
@VaQXV
public final class KpraPbO2NcUoxBQ extends skTSTDftJWMCJR {
   public final rVPhvpaDibGQ pinButton;
   public boolean selected;
   public String activity = "Never played";
   public boolean showGamepad;
   public static final int INACTIVE_MASK = ColorUtil.rgba(0, 0, 0, 110);
   public static final float TEXT_GAP = 4.0F;
   public static final int CONTENT_GAP = 8;
   public final rVPhvpaDibGQ gamepadButton;
   public final int avatarIndex;
   public static final int TEXT_X = 56;
   public final String avatarTexture;
   public static final int HEAD_COUNT = 7;
   public final fUENcloUyBCZ account;
   public final rVPhvpaDibGQ deleteButton;
   public static final int AVATAR_RADIUS = 6;

   public KpraPbO2NcUoxBQ(fUENcloUyBCZ var1) {
      this.pinButton = new rVPhvpaDibGQ("icons/menu/new/star.png", 16.0F, null);
      this.gamepadButton = new rVPhvpaDibGQ("icons/menu/new/gamepad.png", 16.0F, null);
      this.deleteButton = new rVPhvpaDibGQ("icons/menu/new/trash_fill.png", 16.0F, null);
      this.showGamepad = true;
      this.account = var1;
      this.avatarIndex = Math.floorMod(var1.getName().hashCode(), 7);
      this.avatarTexture = ABwZrBYQVyY.HEADS[this.avatarIndex];
   }

   public void setShowGamepad(boolean var1) {
      this.showGamepad = var1;
   }

   public boolean isGamepadAt(int var1, int var2) {
      return this.showGamepad && this.gamepadButton.contains(var1, var2);
   }

   public void setActivity(String var1) {
      this.activity = var1 == null ? "Never played" : var1;
   }

   public boolean pinned() {
      return this.account.isPinned();
   }

   public boolean isDeleteAt(int var1, int var2) {
      return this.deleteButton.contains(var1, var2);
   }

   public void place(r7DHQIEpDxNakpKZ var1, int var2, int var3, int var4, int var5, float var6) {
      this.placeBounds(var1, var2, var3, var4, var5, var6);
      byte var7 = 0;
      byte var8 = 1;
      int var9 = this.showGamepad ? 2 : 1;
      float var10 = this.actionRowY();
      int var11 = ColorUtil.withAlpha(ColorUtil.WHITE, 38);
      this.pinButton
         .place(var1, var2 + this.actionSlotX(var9), var10, 24.0F, var4, var5)
         .active(this.pinned())
         .activeTint(this.selected ? ThemeColors.TEXT_TITLE : AccentManager.getAccent())
         .activeBackground(
            this.selected ? ColorUtil.withAlpha(ColorUtil.WHITE, 22) : ColorUtil.withAlpha(AccentManager.getAccent(), 30),
            this.selected ? var11 : ColorUtil.withAlpha(AccentManager.getAccent(), 48)
         )
         .hoverBackground(this.selected ? var11 : ThemeColors.SURFACE_HOVER)
         .tint(this.selected ? ThemeColors.TEXT_TITLE : ThemeColors.ICON, ThemeColors.TEXT_TITLE)
         .alpha(var6);
      this.gamepadButton
         .place(var1, var2 + this.actionSlotX(var8), var10, 24.0F, var4, var5)
         .hoverBackground(this.selected ? var11 : ThemeColors.SURFACE_HOVER)
         .tint(this.selected ? ThemeColors.TEXT_TITLE : ThemeColors.ICON, ThemeColors.TEXT_TITLE)
         .alpha(var6);
      this.deleteButton
         .place(var1, var2 + this.actionSlotX(var7), var10, 24.0F, var4, var5)
         .hoverBackground(ColorUtil.withAlpha(ThemeColors.SYSTEM_RED, 28))
         .tint(this.selected ? ThemeColors.TEXT_TITLE : ThemeColors.ICON, ThemeColors.SYSTEM_RED)
         .alpha(var6);
   }

   public boolean handleClick(int var1, int var2) {
      return this.contains(var1, var2);
   }

   public String activity() {
      return this.activity;
   }

   public void render(float var1, float var2) {
      if (this.selected) {
         this.rect(this.designX, this.designY, 320.0F, 57.0F, AccentManager.getAccent(), 8.0F, this.alpha);
      } else {
         this.rect(this.designX, this.designY, 320.0F, 57.0F, ThemeColors.BACKGROUND_SURFACE_S, 8.0F, this.alpha);
         this.outline(this.designX, this.designY, 320.0F, 57.0F, ThemeColors.OUTLINES_SMALL, 8.0F, 0.5F, this.alpha);
      }

      this.texture(this.designX + 16, this.designY + 12.5F, 32.0F, this.avatarTexture, ColorUtil.WHITE, this.alpha);
      if (!this.selected) {
         this.rect(this.designX + 16, this.designY + 12.5F, 32.0F, 32.0F, INACTIVE_MASK, 6.0F, this.alpha);
      }

      int var3 = this.selected ? ThemeColors.TEXT_TITLE : ThemeColors.ICON;
      float var4 = this.actionSlotX(this.showGamepad ? 2 : 1) - 56 - 8;
      String var5 = ellipsize(FontFamily.SF_PRO_MEDIUM, this.name(), var4, 14.0F);
      String var6 = ellipsize(FontFamily.SF_PRO_REGULAR, RYKMgff4LlJgokK.ui(this.activity()), var4, 12.0F);
      float var7 = 14.0F;
      float var8 = 12.0F;
      float var9 = this.designY + (57.0F - (var7 + 4.0F + var8)) / 2.0F;
      this.text(this.designX + 56, var9, var7, var5, var3, this.alpha, FontFamily.SF_PRO_MEDIUM);
      this.text(this.designX + 56, var9 + var7 + 4.0F, var8, var6, var3, this.alpha, FontFamily.SF_PRO_REGULAR);
      this.pinButton.render(var1, var2);
      if (this.showGamepad) {
         this.gamepadButton.render(var1, var2);
      }

      this.deleteButton.render(var1, var2);
   }

   public boolean isPinAt(int var1, int var2) {
      return this.pinButton.contains(var1, var2);
   }

   public void setSelected(boolean var1) {
      this.selected = var1;
   }

   public String name() {
      return this.account.getName();
   }
}
