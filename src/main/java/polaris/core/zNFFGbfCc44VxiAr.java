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


import net.minecraft.util.math.Vec3d;

@VaQXV
@SRt3sbY
@dtp3NYrM8Z
@esYAbDw
public class zNFFGbfCc44VxiAr {
   public String name;
   public String lvl;
   public String owner;
   public Vec3d vec;
   public String world;
   public int anarchy;
   public double timeOpen;
   public double timeEnd;

   public zNFFGbfCc44VxiAr(String name, String lvl, String owner, Vec3d vec, String world, int anarchy, double timeOpen, double timeEnd) {
      this.name = name;
      this.lvl = lvl;
      this.owner = owner;
      this.vec = vec;
      this.world = world;
      this.anarchy = anarchy;
      this.timeOpen = timeOpen;
      this.timeEnd = timeEnd;
   }
   public zNFFGbfCc44VxiAr() {}

   public String name() { return this.name; }
   public String lvl() { return this.lvl; }
   public String owner() { return this.owner; }
   public Vec3d vec() { return this.vec; }
   public String world() { return this.world; }
   public int anarchy() { return this.anarchy; }
   public double timeOpen() { return this.timeOpen; }
   public double timeEnd() { return this.timeEnd; }

}
