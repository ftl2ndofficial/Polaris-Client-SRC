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


@nGBvL
@SRt3sbY
@esYAbDw
public final class cINzLXCtacOm7wig {
   public final int viewportBottom;
   public final int cardWidth;
   public final int listTop;
   public final int rowStep;
   public float offset;
   public final yieVMzgF77FtF8m scroll = new yieVMzgF77FtF8m();
   public static final int COLUMNS = 3;
   public static final int GUTTER = 16;

   public cINzLXCtacOm7wig(int var1, int var2, int var3, int var4) {
      this.listTop = var1;
      this.cardWidth = var2;
      this.rowStep = var3;
      this.viewportBottom = var4;
   }

   public int y(int var1) {
      return this.listTop + var1 / 3 * this.rowStep - Math.round(this.offset);
   }

   public int x(int var1) {
      return 16 + var1 % 3 * (this.cardWidth + 16);
   }

   public int ibytBl7Z0B(int var1) {
      int var2 = (var1 + 3 - 1) / 3;
      return Math.max(0, this.listTop + var2 * this.rowStep - this.viewportBottom);
   }

   public void scroll(double var1, int var3) {
      this.scroll.scroll(var1, this.ibytBl7Z0B(var3));
   }

   public void update(int var1) {
      this.offset = this.scroll.update(this.ibytBl7Z0B(var1));
   }
}
