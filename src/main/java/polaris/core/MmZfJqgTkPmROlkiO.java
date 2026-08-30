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


@SRt3sbY
@VaQXV
@Ml5nP
public final class MmZfJqgTkPmROlkiO {
   public float y;
   public boolean visible = true;
   public int order;
   public float width;
   public float x;
   public float height;

   public MmZfJqgTkPmROlkiO() {
   }

   public static MmZfJqgTkPmROlkiO AgqmQu4Ki(vCSHtlC24eI7J var0) {
      MmZfJqgTkPmROlkiO var1 = new MmZfJqgTkPmROlkiO();
      var1.x = var0.targetX();
      var1.y = var0.targetY();
      var1.width = var0.width();
      var1.height = var0.height();
      var1.visible = var0.visible();
      var1.order = var0.order();
      return var1;
   }

   public boolean oYIUTrZu1T() {
      return Float.isFinite(this.x)
         && Float.isFinite(this.y)
         && Float.isFinite(this.width)
         && Float.isFinite(this.height)
         && this.width > 0.0F
         && this.height > 0.0F;
   }
}
