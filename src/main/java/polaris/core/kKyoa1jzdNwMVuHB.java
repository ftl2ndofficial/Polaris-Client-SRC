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
public final class kKyoa1jzdNwMVuHB extends LjcgbSdTEnGHbJ8oG {
   public final BindSetting bindSetting;
   public final VDlSugGZ2GfnGRhXk chip;

   public kKyoa1jzdNwMVuHB(BindSetting var1) {
      super(var1);
      this.bindSetting = var1;
      this.chip = new VDlSugGZ2GfnGRhXk(var1);
   }

   @Override
   public boolean captureMouse(int var1) {
      return this.chip.captureMouse(var1);
   }

   @Override
   public boolean click(int var1, int var2) {
      this.host.closeOtherRows(this);
      this.chip.handleClick(var1, var2);
      return true;
   }

   @Override
   public void placeControl(r7DHQIEpDxNakpKZ var1) {
      this.chip.place(var1, this.controlX(), this.controlY(), this.controlWidth(), this.controlHeight()).alpha(this.rowAlpha);
   }

   @Override
   public boolean key(int var1) {
      return this.chip.captureKey(var1);
   }

   @Override
   public int controlHeight() {
      return 20;
   }

   @Override
   public void renderControl() {
      this.chip.render(this.mouseX, this.mouseY);
   }

   @Override
   public boolean isCapturingBind() {
      return this.chip.isListening();
   }

   @Override
   public int controlWidth() {
      return Math.round(VDlSugGZ2GfnGRhXk.pillWidth(this, RYKMgff4LlJgokK.bind(this.bindSetting.getValue().getDisplayName())));
   }

   @Override
   public void closeTransient() {
      this.chip.stopListening();
   }

   @Override
   public int labelColor() {
      return ThemeColors.TEXT_TEXT;
   }
}
