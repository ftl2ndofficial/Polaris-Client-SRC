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

@dtp3NYrM8Z
@nGBvL
@SRt3sbY
@esYAbDw
public class vxvNBEYywYwZjBd {
   public int slot;
   public boolean found;
   public ItemStack stack;

   public vxvNBEYywYwZjBd(int slot, boolean found, ItemStack stack) {
      this.slot = slot;
      this.found = found;
      this.stack = stack;
   }
   public vxvNBEYywYwZjBd() {}

   public int slot() { return this.slot; }
   public boolean found() { return this.found; }
   public ItemStack stack() { return this.stack; }

   public static final vxvNBEYywYwZjBd NOT_FOUND = new vxvNBEYywYwZjBd(-1, false, ItemStack.EMPTY);

   public int toScreenSlot() {
      return this.slot < 9 ? this.slot + 36 : this.slot;
   }

   public boolean isHotbar() {
      return this.slot >= 0 && this.slot < 9;
   }

   public static vxvNBEYywYwZjBd of(int var0, ItemStack var1) {
      return new vxvNBEYywYwZjBd(var0, true, var1);
   }

   public static vxvNBEYywYwZjBd notFound() {
      return NOT_FOUND;
   }
}
