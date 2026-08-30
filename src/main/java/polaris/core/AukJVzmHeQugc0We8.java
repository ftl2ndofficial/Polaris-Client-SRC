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
public final class AukJVzmHeQugc0We8 {
   public final float y;
   public final float x;
   public final float h;
   public static final AukJVzmHeQugc0We8 ZERO = new AukJVzmHeQugc0We8(0.0F, 0.0F, 0.0F, 0.0F);
   public final float w;

      public float x() { return this.x; }
   public float y() { return this.y; }
   public float w() { return this.w; }
   public float h() { return this.h; }

   public AukJVzmHeQugc0We8(float var1, float var2, float var3, float var4) {
      this.x = var1;
      this.y = var2;
      this.w = var3;
      this.h = var4;
   }

   public boolean contains(float var1, float var2) {
      return var1 >= this.x && var1 <= this.x + this.w && var2 >= this.y && var2 <= this.y + this.h;
   }
}
