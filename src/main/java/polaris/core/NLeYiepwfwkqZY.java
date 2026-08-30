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


@esYAbDw
@nGBvL
public final class NLeYiepwfwkqZY<T> {
   public final int duration;
   public int age;
   public final Object provider;
   public final T value;
   public final int priority;

   public NLeYiepwfwkqZY(int var1, int var2, Object var3, T var4) {
      this.duration = Math.max(1, var1);
      this.priority = var2;
      this.provider = var3;
      this.value = (T)var4;
   }

   public int priority() {
      return this.priority;
   }

   public T value() {
      return this.value;
   }

   public Object provider() {
      return this.provider;
   }

   public int duration() {
      return this.duration;
   }
}
