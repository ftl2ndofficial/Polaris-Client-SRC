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
@Ml5nP
public final class ekLyePAxiAErQ {
   public final String key;
   public final zxqxHGXdTV alpha = new zxqxHGXdTV();
   public ItemStack stack;
   public final zxqxHGXdTV slide;
   public String time;
   public boolean active;
   public String name;
   public final zxqxHGXdTV y = new zxqxHGXdTV();
   public float progress;

   public ekLyePAxiAErQ(String var1, ItemStack var2, String var3, String var4, float var5) {
      this.slide = new zxqxHGXdTV();
      this.key = var1;
      this.stack = var2 == null ? ItemStack.EMPTY : var2.copy();
      this.name = var3;
      this.time = var4;
      this.progress = var5;
   }
}
