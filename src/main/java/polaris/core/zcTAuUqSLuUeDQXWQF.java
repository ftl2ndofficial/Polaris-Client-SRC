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


import java.util.List;

@dtp3NYrM8Z
@esYAbDw
@SRt3sbY
public final class zcTAuUqSLuUeDQXWQF {
   public final float height;
   public final List<gtPjuhqYDbW8Tz> pages;
   public static final zcTAuUqSLuUeDQXWQF EMPTY = new zcTAuUqSLuUeDQXWQF(List.of(), 0.0F, 0.0F);
   public final float width;

   public zcTAuUqSLuUeDQXWQF(List<gtPjuhqYDbW8Tz> var1, float var2, float var3) {
      this.pages = List.copyOf(var1);
      this.width = var2;
      this.height = var3;
   }

   public List<gtPjuhqYDbW8Tz> pages() {
      return this.pages;
   }

   public float height() {
      return this.height;
   }

   public boolean empty() {
      return this.pages.isEmpty();
   }

   public float width() {
      return this.width;
   }
}
