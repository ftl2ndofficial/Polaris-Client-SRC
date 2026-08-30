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

@SRt3sbY
@VaQXV
@Ml5nP
@nGBvL
public final class ZbDVWZKTBlhZnyKqRW {
   public final String id;
   public final String name;
   public int count;
   public final ItemStack stack;

   public ZbDVWZKTBlhZnyKqRW(ItemStack var1, String var2, String var3) {
      this.stack = var1;
      this.id = var2;
      this.name = var3;
      this.stack.setCount(1);
   }

   public int EOwJiOw() {
      return this.count;
   }

   public String Ah8NSfwV() {
      return this.id;
   }

   public ItemStack y1chyL7() {
      return this.stack;
   }

   public String pomG5LZbPoCO() {
      return this.name;
   }

   public void LG8l00ugi(int var1) {
      this.count = Math.max(1, Math.min(Integer.MAX_VALUE, this.count + Math.max(1, var1)));
   }
}
