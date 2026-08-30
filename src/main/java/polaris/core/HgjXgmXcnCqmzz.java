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
@dtp3NYrM8Z
public class HgjXgmXcnCqmzz {
   public float x;
   public float y;
   public float width;
   public float height;

   public HgjXgmXcnCqmzz(float x, float y, float width, float height) {
      this.x = x;
      this.y = y;
      this.width = width;
      this.height = height;
   }
   public HgjXgmXcnCqmzz() {}

   public float x() { return this.x; }
   public float y() { return this.y; }
   public float width() { return this.width; }
   public float height() { return this.height; }

   public boolean contains(float var1, float var2) {
      return this.contains(var1, var2, 0.0F);
   }

   public boolean contains(float var1, float var2, float var3) {
      return var1 >= this.x - var3 && var1 <= this.x + this.width + var3 && var2 >= this.y - var3 && var2 <= this.y + this.height + var3;
   }
}
