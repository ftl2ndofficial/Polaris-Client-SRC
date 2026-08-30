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


import net.minecraft.item.ItemStack;

@esYAbDw
@nGBvL
@VaQXV
public class r9bGXio1CR44gb {
   public String key;
   public ItemStack stack;
   public String name;
   public String time;
   public float progress;
   public float offset;
   public float slide;
   public float alpha;

   public r9bGXio1CR44gb(String key, ItemStack stack, String name, String time, float progress, float offset, float slide, float alpha) {
      this.key = key;
      this.stack = stack;
      this.name = name;
      this.time = time;
      this.progress = progress;
      this.offset = offset;
      this.slide = slide;
      this.alpha = alpha;
   }
   public r9bGXio1CR44gb() {}

   public String key() { return this.key; }
   public ItemStack stack() { return this.stack; }
   public String name() { return this.name; }
   public String time() { return this.time; }
   public float progress() { return this.progress; }
   public float offset() { return this.offset; }
   public float slide() { return this.slide; }
   public float alpha() { return this.alpha; }

}
