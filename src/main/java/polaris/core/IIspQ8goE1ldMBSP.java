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
@esYAbDw
public final class IIspQ8goE1ldMBSP extends skTSTDftJWMCJR {
   public final rVPhvpaDibGQ pinButton = new rVPhvpaDibGQ("icons/menu/new/star.png", 16.0F, null);
   public static final int PIN_BOX_X = 252;
   public final rVPhvpaDibGQ deleteButton = new rVPhvpaDibGQ("icons/menu/new/trash_fill.png", 16.0F, null)
      .hoverBackground(ColorUtil.withAlpha(ThemeColors.SYSTEM_RED, 28))
      .tint(ThemeColors.ICON, ThemeColors.SYSTEM_RED);
   public static final int DELETE_BOX_X = 280;
   public static final int TEXT_X = 56;
   public final IHEZsqBHCVKWeDb entry;

   public IIspQ8goE1ldMBSP(IHEZsqBHCVKWeDb var1) {
      this.entry = var1;
   }

   public boolean isPinAt(int var1, int var2) {
      return this.pinButton.contains(var1, var2);
   }

   public String name() {
      return this.entry.getName();
   }

   public void render(float var1, float var2, boolean var3) {
      this.rect(this.designX, this.designY, 320.0F, 57.0F, this.cardHovered() ? ThemeColors.CARD_HOVER : ThemeColors.BACKGROUND_SURFACE_S, 8.0F, this.alpha);
      this.outline(this.designX, this.designY, 320.0F, 57.0F, ThemeColors.OUTLINES_SMALL, 8.0F, 0.5F, this.alpha);
      SjOzVaHEAlxlVuf.draw(this, this.entry.getName(), this.designX + 16, this.designY + 12.5F, 32.0F, ColorUtil.WHITE, this.alpha);
      float var4 = 14.0F;
      float var5 = 11.0F;
      float var6 = this.designY + (57.0F - var4 - 4.0F - var5) / 2.0F;
      float var7 = 188.0F;
      this.text(
         this.designX + 56,
         var6,
         var4,
         ellipsize(FontFamily.SF_PRO_MEDIUM, this.entry.getName(), var7, var4),
         ThemeColors.TEXT_TITLE,
         this.alpha,
         FontFamily.SF_PRO_MEDIUM
      );
      this.text(
         this.designX + 56,
         var6 + var4 + 4.0F,
         var5,
         RYKMgff4LlJgokK.friendStatus(var3, this.entry.getLastSeen()),
         var3 ? ThemeColors.TRAFFIC_MAXIMIZE : ThemeColors.SECONDARY,
         this.alpha,
         FontFamily.SF_PRO_REGULAR
      );
      this.pinButton.render(var1, var2);
      this.deleteButton.render(var1, var2);
   }

   public void place(r7DHQIEpDxNakpKZ var1, int var2, int var3, int var4, int var5, float var6) {
      this.placeBounds(var1, var2, var3, var4, var5, var6);
      float var7 = this.actionRowY();
      this.pinButton
         .place(var1, var2 + this.actionSlotX(1), var7, 24.0F, var4, var5)
         .active(this.entry.isPinned())
         .activeTint(AccentManager.getAccent())
         .activeBackground(ColorUtil.withAlpha(AccentManager.getAccent(), 30), ColorUtil.withAlpha(AccentManager.getAccent(), 48))
         .hoverBackground(ThemeColors.SURFACE_HOVER)
         .alpha(var6);
      this.deleteButton.place(var1, var2 + this.actionSlotX(0), var7, 24.0F, var4, var5).alpha(var6);
   }

   public boolean isDeleteAt(int var1, int var2) {
      return this.deleteButton.contains(var1, var2);
   }

   public boolean isPinned() {
      return this.entry.isPinned();
   }
}
