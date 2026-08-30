package polaris.event;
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


import net.minecraft.client.MinecraftClient;

@SRt3sbY
@esYAbDw
@dtp3NYrM8Z
@nGBvL
public abstract class TickEvent implements Event {
   public final MinecraftClient client;
   public final iSrxRwNm36 phase;

   public TickEvent(MinecraftClient var1, iSrxRwNm36 var2) {
      this.client = var1;
      this.phase = var2;
   }

   public boolean isPost() {
      return this.phase == iSrxRwNm36.POST;
   }

   public iSrxRwNm36 getPhase() {
      return this.phase;
   }

   public MinecraftClient getClient() {
      return this.client;
   }

   public boolean isPre() {
      return this.phase == iSrxRwNm36.PRE;
   }
}
