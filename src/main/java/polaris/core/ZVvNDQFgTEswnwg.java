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
@esYAbDw
@SRt3sbY
public final class ZVvNDQFgTEswnwg {
   public final RzYgooUDyCGkrbrs bounds;
   public final float min;
   public final float max;
   public final FhbZgPqh8o set;
   public final BrWLqugzFhRa get;

   public ZVvNDQFgTEswnwg(float var1, float var2, BrWLqugzFhRa var3, FhbZgPqh8o var4, RzYgooUDyCGkrbrs var5) {
      this.min = var1;
      this.max = var2;
      this.get = var3;
      this.set = var4;
      this.bounds = var5;
   }

   public void apply(float var1) {
      float var2 = ClickGuiScreen.FikiWnptXA((var1 - this.bounds.x) / Math.max(1.0F, this.bounds.w), 0.0F, 1.0F);
      this.set.set(ClickGuiScreen.FikiWnptXA(Math.round((this.min + var2 * (this.max - this.min)) * 100.0F) / 100.0F, this.min, this.max));
   }
}
