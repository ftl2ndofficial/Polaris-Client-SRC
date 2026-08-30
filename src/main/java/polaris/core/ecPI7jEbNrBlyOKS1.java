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
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.component.ComponentMap;

@nGBvL
public class ecPI7jEbNrBlyOKS1 {
   public Item item;
   public ComponentMap components;
   public String name;

   public ecPI7jEbNrBlyOKS1(Item item, ComponentMap components, String name) {
      this.item = item;
      this.components = components;
      this.name = name;
   }
   public ecPI7jEbNrBlyOKS1() {}

   public Item item() { return this.item; }
   public ComponentMap components() { return this.components; }
   public String name() { return this.name; }

   public static ecPI7jEbNrBlyOKS1 bHAjnaYLd0kH(ItemStack var0) {
      return new ecPI7jEbNrBlyOKS1(var0.getItem(), var0.getImmutableComponents(), var0.getName().getString());
   }

   public String Wajw6xv() {
      return Registries.ITEM.getId(this.item) + "|" + this.name + "|" + this.components.hashCode();
   }
}
