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


import net.minecraft.entity.Entity;

@esYAbDw
@nGBvL
@SRt3sbY
public class iTgykDcklljMvDNh {
   public Entity entity;
   public rS0YRGISU1peLIMR screenBox;
   public MSZlWfR5yBABhhWr topAnchor;
   public double distanceSqr;
   public int color;

   public iTgykDcklljMvDNh(Entity entity, rS0YRGISU1peLIMR screenBox, MSZlWfR5yBABhhWr topAnchor, double distanceSqr, int color) {
      this.entity = entity;
      this.screenBox = screenBox;
      this.topAnchor = topAnchor;
      this.distanceSqr = distanceSqr;
      this.color = color;
   }
   public iTgykDcklljMvDNh() {}

   public Entity entity() { return this.entity; }
   public rS0YRGISU1peLIMR screenBox() { return this.screenBox; }
   public MSZlWfR5yBABhhWr topAnchor() { return this.topAnchor; }
   public double distanceSqr() { return this.distanceSqr; }
   public int color() { return this.color; }

}
