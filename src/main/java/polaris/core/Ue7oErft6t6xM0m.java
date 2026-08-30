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
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.component.ComponentMap;

@Ml5nP
@VaQXV
@SRt3sbY
@esYAbDw
public class Ue7oErft6t6xM0m {
   public Item item;
   public ComponentMap components;
   public int count;
   public int seed;
   public Object modelIdentity;

   public Ue7oErft6t6xM0m(Item item, ComponentMap components, int count, int seed, Object modelIdentity) {
      this.item = item;
      this.components = components;
      this.count = count;
      this.seed = seed;
      this.modelIdentity = modelIdentity;
   }
   public Ue7oErft6t6xM0m() {}

   public Item item() { return this.item; }
   public ComponentMap components() { return this.components; }
   public int count() { return this.count; }
   public int seed() { return this.seed; }
   public Object modelIdentity() { return this.modelIdentity; }

   public static Ue7oErft6t6xM0m of(ItemStack var0, int var1, Object var2) {
      return new Ue7oErft6t6xM0m(var0.getItem(), var0.getImmutableComponents(), var0.getCount(), var1, ujpmAfKgD(var2));
   }

   public static Object ujpmAfKgD(Object var0) {
      return var0 instanceof List var1 ? List.copyOf(var1) : var0;
   }
}
