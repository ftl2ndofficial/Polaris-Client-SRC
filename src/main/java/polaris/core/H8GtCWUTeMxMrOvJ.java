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


import net.minecraft.util.math.BlockPos;

@VaQXV
@SRt3sbY
@esYAbDw
public final class H8GtCWUTeMxMrOvJ {
   public int anarchy;
   public final HoHb6zipGTKw watch = new HoHb6zipGTKw();
   public long remaining;
   public final BlockPos pos;

   public H8GtCWUTeMxMrOvJ(BlockPos var1, long var2) {
      this.anarchy = buxJI5KPIcLGo.getAnarchyMode();
      this.pos = var1;
      this.remaining = var2;
      this.watch.reset();
   }

   public long zVuoSBeVut65() {
      return Math.max(0L, this.remaining - this.watch.elapsedTime());
   }

   public void MiXxTAb(long var1) {
      if (Math.abs(var1 / 1000L - this.zVuoSBeVut65() / 1000L) > 5L) {
         this.remaining = var1;
         this.watch.reset();
         this.anarchy = buxJI5KPIcLGo.getAnarchyMode();
      }
   }
}
