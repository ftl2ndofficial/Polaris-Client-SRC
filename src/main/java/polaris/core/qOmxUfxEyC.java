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

@VaQXV
@nGBvL
@esYAbDw
public class qOmxUfxEyC {
   public ItemStack stack;
   public BGQxgKlDWAZ9mTia bind;
   public int inventoryCount;
   public float cooldownProgress;

   public qOmxUfxEyC(ItemStack stack, BGQxgKlDWAZ9mTia bind, int inventoryCount, float cooldownProgress) {
      this.stack = stack;
      this.bind = bind;
      this.inventoryCount = inventoryCount;
      this.cooldownProgress = cooldownProgress;
   }
   public qOmxUfxEyC() {}

   public ItemStack stack() { return this.stack; }
   public BGQxgKlDWAZ9mTia bind() { return this.bind; }
   public int inventoryCount() { return this.inventoryCount; }
   public float cooldownProgress() { return this.cooldownProgress; }

}
