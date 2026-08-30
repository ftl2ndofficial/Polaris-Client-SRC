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


import java.util.concurrent.atomic.AtomicBoolean;

@esYAbDw
public final class OHXKjotvdQk7ZOK implements AutoCloseable {
   public final AtomicBoolean active = new AtomicBoolean(true);
   public final ahNKOjVsXL8mmHqSFx<?> listener;
   public final Class<? extends Event> eventType;
   public final EventBus eventBus;

   public OHXKjotvdQk7ZOK(EventBus var1, Class<? extends Event> var2, ahNKOjVsXL8mmHqSFx<?> var3) {
      this.eventBus = var1;
      this.eventType = var2;
      this.listener = var3;
   }

   @Override
   public void close() {
      this.unsubscribe();
   }

   public void unsubscribe() {
      if (this.active.compareAndSet(true, false)) {
         this.eventBus.unsubscribe(this.eventType, this.listener);
      }
   }

   public boolean isActive() {
      return this.active.get();
   }
}
