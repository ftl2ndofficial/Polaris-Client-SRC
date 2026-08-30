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


import java.awt.Color;

@nGBvL
@esYAbDw
public final class LGDJZgjMeZlfT0z extends LjcgbSdTEnGHbJ8oG {
   public final R7Cjmp5wMG color;

   public LGDJZgjMeZlfT0z(ListSetting var1) {
      super(var1);
      this.color = new R7Cjmp5wMG(() -> var1.getValue().getRGB(), var1x -> var1.setValue(new Color(var1x, true)));
   }

   @Override
   public int controlHeight() {
      return 20;
   }

   @Override
   public boolean click(int var1, int var2) {
      this.host.closeOtherRows(this);
      return this.color.handleClick(var1, var2);
   }

   @Override
   public int controlWidth() {
      return 150;
   }

   @Override
   public void renderPopupOverlay() {
      this.color.renderOverlay();
   }

   @Override
   public boolean hasOpenPopup() {
      return this.color.isOpen();
   }

   @Override
   public void renderControl() {
      this.color.render(this.mouseX, this.mouseY);
   }

   @Override
   public void placeControl(r7DHQIEpDxNakpKZ var1) {
      this.color.place(var1, this.controlX(), this.controlY(), this.controlWidth(), this.controlHeight()).alpha(this.rowAlpha);
   }

   @Override
   public void closeTransient() {
      this.color.close();
   }

   @Override
   public int labelColor() {
      return ThemeColors.TEXT_TEXT;
   }

   @Override
   public boolean popupClick(int var1, int var2) {
      return this.color.handlePopupClick(var1, var2);
   }

   @Override
   public void closeTransientImmediately() {
      this.color.closeImmediately();
   }
}
