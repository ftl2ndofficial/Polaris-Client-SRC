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

@VaQXV
public class KpA4lriNJqa5thYZQ {
   public Module module;
   public List<RangeSetting<?>> settings;
   public float height;
   public float layoutHeight;

   public KpA4lriNJqa5thYZQ(Module module, List<RangeSetting<?>> settings, float height, float layoutHeight) {
      this.module = module;
      this.settings = settings;
      this.height = height;
      this.layoutHeight = layoutHeight;
   }
   public KpA4lriNJqa5thYZQ() {}

   public Module module() { return this.module; }
   public List<RangeSetting<?>> settings() { return this.settings; }
   public float height() { return this.height; }
   public float layoutHeight() { return this.layoutHeight; }

}
