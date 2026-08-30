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
public final class zPeyDK8WjshHM {
   public final boolean primary;
   public final float y;
   public final String label;
   public final boolean wide;
   public final boolean showHead;
   public final float w;
   public final String id;
   public final float h;
   public final float x;

   public zPeyDK8WjshHM(String var1, String var2, float var3, float var4, float var5, float var6, boolean var7, boolean var8, boolean var9) {
      this.id = var1;
      this.label = var2;
      this.x = var3;
      this.y = var4;
      this.w = var5;
      this.h = var6;
      this.primary = var7;
      this.wide = var8;
      this.showHead = var9;
   }

   public boolean contains(float var1, float var2) {
      return var1 >= this.x && var1 <= this.x + this.w && var2 >= this.y && var2 <= this.y + this.h;
   }
}
