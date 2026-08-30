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
public final class MGjkuLsr4pVsiB extends LjcgbSdTEnGHbJ8oG {
   public final dIG1YuuDeak1jT toggle;

   public MGjkuLsr4pVsiB(ModeSetting var1) {
      super(var1);
      this.toggle = new dIG1YuuDeak1jT(
         var1::getValue, () -> var1.setValue(!var1.getValue()), SZfjzdrDeTfpfA.CIRCLE, ThemeColors.CONTROL_STRONG, AccentManager.getAccent()
      );
   }

   @Override
   public void renderControl() {
      this.toggle.render(this.mouseX, this.mouseY);
   }

   @Override
   public boolean click(int var1, int var2) {
      this.host.closeOtherRows(this);
      return this.toggle.handleClick(var1, var2);
   }

   @Override
   public int controlHeight() {
      return 16;
   }

   @Override
   public void placeControl(r7DHQIEpDxNakpKZ var1) {
      this.toggle.place(var1, this.controlX(), this.controlY(), this.controlWidth(), this.controlHeight()).alpha(this.rowAlpha);
   }

   @Override
   public int labelColor() {
      return ThemeColors.TEXT_TEXT;
   }

   @Override
   public int controlWidth() {
      return 30;
   }
}
