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
import net.minecraft.client.render.item.ItemRenderState.Glint;

@esYAbDw
@nGBvL
@SRt3sbY
@VaQXV
public enum IJkdyICs4vs1ao {
   ON,
   OFF,
   AUTO;

   public boolean enabled(ItemStack var1, boolean var2) {
      return switch (this) {
         case ON -> var1 != null && (var1.hasGlint() || var2);
         case OFF -> false;
         case AUTO -> true;
      };
   }

   public boolean enabled(ItemStack var1, Glint var2) {
      return this.enabled(var1, var2 != Glint.NONE);
   }
}
