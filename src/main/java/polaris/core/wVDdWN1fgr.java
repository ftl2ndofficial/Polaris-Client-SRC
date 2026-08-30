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
@VaQXV
public final class wVDdWN1fgr {
   public int totalTicks;
   public int remainingSeconds;
   public ItemStack stack = ItemStack.EMPTY;
   public long lastTick;
   public float lastProgress = -1.0F;
   public int remainingTicks;
   public ecPI7jEbNrBlyOKS1 key;
   public float progress;

   public wVDdWN1fgr(tk8Iq7EyPPYQd var1) {
      this.lastTick = -1L;
      this.totalTicks = -1;
   }

   public void tYVzY3Nj(float var1, long var2) {
      this.progress = qy08BEOirmQ.clamp(var1, 0.0F, 1.0F);
      if (this.lastTick >= 0L && var2 > this.lastTick && this.lastProgress > this.progress) {
         float var4 = this.lastProgress - this.progress;
         if (var4 > 1.0E-5F) {
            int var5 = Math.round((float)(var2 - this.lastTick) / var4);
            if (var5 > 0 && var5 < 12000) {
               this.totalTicks = this.totalTicks <= 0 ? var5 : Math.round(this.totalTicks * 0.75F + var5 * 0.25F);
            }
         }
      }

      this.lastProgress = this.progress;
      this.lastTick = var2;
      this.remainingTicks = this.totalTicks <= 0 ? Math.max(1, Math.round(this.progress * 20.0F)) : Math.max(1, Math.round(this.progress * this.totalTicks));
      this.remainingSeconds = Math.max(0, this.remainingTicks / 20);
   }
}
