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


@VaQXV
@Ml5nP
@esYAbDw
@SRt3sbY
public class Te18PiN7YRi<T> implements mTLiVBFDiqoL<T> {
   public final Setting<T> setting;

   public Te18PiN7YRi(Setting<T> var1) {
      this.setting = var1;
   }

   @Override
   public boolean visible() {
      return this.setting.isVisible();
   }

   @Override
   public String description() {
      return this.setting.getDescription();
   }

   @Override
   public void value(T var1) {
      this.setting.setValue((T)var1);
   }

   @Override
   public T value() {
      return this.setting.getValue();
   }

   @Override
   public C0Tmyn8tLH38TSMjmz type() {
      return this.setting.getType();
   }

   @Override
   public String name() {
      return this.setting.getName();
   }
}
