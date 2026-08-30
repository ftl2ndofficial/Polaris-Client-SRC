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

@Ml5nP
@SRt3sbY
@dtp3NYrM8Z
public class zRmdZYzp54Liiv {
   public String key;
   public Item item;
   public BindSetting setting;
   public ItemStack stack;
   public int inventoryCount;
   public float cooldownProgress;
   public String displayName;

   public zRmdZYzp54Liiv(String key, Item item, BindSetting setting, ItemStack stack, int inventoryCount, float cooldownProgress, String displayName) {
      this.key = key;
      this.item = item;
      this.setting = setting;
      this.stack = stack;
      this.inventoryCount = inventoryCount;
      this.cooldownProgress = cooldownProgress;
      this.displayName = displayName;
   }
   public zRmdZYzp54Liiv() {}

   public String key() { return this.key; }
   public Item item() { return this.item; }
   public BindSetting setting() { return this.setting; }
   public ItemStack stack() { return this.stack; }
   public int inventoryCount() { return this.inventoryCount; }
   public float cooldownProgress() { return this.cooldownProgress; }
   public String displayName() { return this.displayName; }

}
