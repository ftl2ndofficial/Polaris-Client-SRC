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


@SRt3sbY
@VaQXV
@nGBvL
public final class ahNKOjVsXL8mmHqSFx<T extends Event> {
   public final long order;
   public final Class<T> eventType;
   public final YYokfUf3dhNlTFBQF<? super T> listener;
   public final boolean receiveCancelled;
   public final JjI1v3ojHD priority;
   public final Object owner;

   public ahNKOjVsXL8mmHqSFx(Class<T> var1, YYokfUf3dhNlTFBQF<? super T> var2, JjI1v3ojHD var3, boolean var4, Object var5, long var6) {
      this.eventType = var1;
      this.listener = var2;
      this.priority = var3;
      this.receiveCancelled = var4;
      this.owner = var5;
      this.order = var6;
   }

   public boolean isReceiveCancelled() {
      return this.receiveCancelled;
   }

   public YYokfUf3dhNlTFBQF<? super T> getListener() {
      return this.listener;
   }

   public long getOrder() {
      return this.order;
   }

   public JjI1v3ojHD getPriority() {
      return this.priority;
   }

   public Object getOwner() {
      return this.owner;
   }

   public Class<T> getEventType() {
      return this.eventType;
   }
}
