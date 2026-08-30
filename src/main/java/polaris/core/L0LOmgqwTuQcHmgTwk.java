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
@nGBvL
@SRt3sbY
@Ml5nP
public class L0LOmgqwTuQcHmgTwk {
   public final int id;
   public final String name;
   public final String texture;
   public final String model;
   public final String type;

   public L0LOmgqwTuQcHmgTwk(int var1, String var2, String var3, String var4, String var5) {
      this.id = var1;
      this.type = var2;
      this.name = var3;
      this.texture = var4;
      this.model = var5;
   }

   public String getModel() {
      return this.model;
   }

   public String getName() {
      return this.name;
   }

   public String getType() {
      return this.type;
   }

   public int getId() {
      return this.id;
   }

   public String getTexture() {
      return this.texture;
   }

   public boolean hasModel() {
      return this.model != null && !this.model.isEmpty();
   }
}
