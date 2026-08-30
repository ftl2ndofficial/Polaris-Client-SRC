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


@VaQXV
@SRt3sbY
public final class ALKmEJlYRf extends LjcgbSdTEnGHbJ8oG {
   public final QxQthfsCdicsicMd input;

   public ALKmEJlYRf(GroupSetting var1) {
      super(var1);
      this.input = new QxQthfsCdicsicMd(var1::getValue, var1::setValue);
   }

   @Override
   public boolean key(int var1) {
      return this.input.handleKey(var1);
   }

   @Override
   public void closeTransient() {
      this.input.blur();
   }

   @Override
   public int labelColor() {
      return ThemeColors.TEXT_TEXT;
   }

   @Override
   public int controlWidth() {
      return 128;
   }

   @Override
   public boolean click(int var1, int var2) {
      this.host.closeOtherRows(this);
      this.input.handleClick(var1, var2);
      return true;
   }

   @Override
   public void placeControl(r7DHQIEpDxNakpKZ var1) {
      this.input.place(var1, this.controlX(), this.controlY(), this.controlWidth(), this.controlHeight(), this.mouseX, this.mouseY).alpha(this.rowAlpha);
   }

   @Override
   public int controlHeight() {
      return 24;
   }

   @Override
   public boolean character(int var1) {
      return this.input.handleCharacter(var1);
   }

   @Override
   public void renderControl() {
      this.input.render(this.mouseX, this.mouseY);
   }
}
