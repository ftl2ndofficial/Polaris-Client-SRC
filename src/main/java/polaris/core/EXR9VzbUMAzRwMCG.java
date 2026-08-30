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


import net.minecraft.item.Item;
import net.minecraft.util.math.Vec3d;

@VaQXV
public class EXR9VzbUMAzRwMCG {
   public Item item;
   public Vec3d vec;
   public String world;
   public int anarchy;
   public double time;
   public double start;

   public EXR9VzbUMAzRwMCG(Item item, Vec3d vec, String world, int anarchy, double time, double start) {
      this.item = item;
      this.vec = vec;
      this.world = world;
      this.anarchy = anarchy;
      this.time = time;
      this.start = start;
   }
   public EXR9VzbUMAzRwMCG() {}

   public Item item() { return this.item; }
   public Vec3d vec() { return this.vec; }
   public String world() { return this.world; }
   public int anarchy() { return this.anarchy; }
   public double time() { return this.time; }
   public double start() { return this.start; }

}
