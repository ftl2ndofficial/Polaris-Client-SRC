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
@Ml5nP
public final class Aried2JZ0Y {
   public final float min;
   public final boolean whole;
   public final AukJVzmHeQugc0We8 bounds;
   public final WM3gzPSf0tNLx get;
   public final float max;
   public final mwJy9xLfeZbMng8f set;

   public Aried2JZ0Y(float var1, float var2, boolean var3, WM3gzPSf0tNLx var4, mwJy9xLfeZbMng8f var5, AukJVzmHeQugc0We8 var6) {
      this.min = var1;
      this.max = var2;
      this.whole = var3;
      this.get = var4;
      this.set = var5;
      this.bounds = var6;
   }

   public void apply(float var1) {
      float var2 = HOx54icvwXA8u.Hm3EJw2((var1 - this.bounds.x) / Math.max(1.0F, this.bounds.w), 0.0F, 1.0F);
      float var3 = this.min + var2 * (this.max - this.min);
      if (this.whole) {
         var3 = Math.round(var3);
      } else {
         var3 = Math.round(var3 * 100.0F) / 100.0F;
      }

      this.set.set(HOx54icvwXA8u.Hm3EJw2(var3, this.min, this.max));
   }
}
