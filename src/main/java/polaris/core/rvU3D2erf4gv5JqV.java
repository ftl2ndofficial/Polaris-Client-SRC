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


import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

@Ml5nP
@SRt3sbY
@nGBvL
@esYAbDw
public final class rvU3D2erf4gv5JqV<T> {
   public final List<NLeYiepwfwkqZY<T>> activeTasks = new ArrayList<>();
   public int tickCounter;

   public void tick(int var1) {
      this.tickCounter += var1;
      Iterator var2 = this.activeTasks.iterator();

      while (var2.hasNext()) {
         NLeYiepwfwkqZY var3 = (NLeYiepwfwkqZY)var2.next();
         var3.age += var1;
         if (var3.age >= var3.duration()) {
            var2.remove();
         }
      }
   }

   public int tickCounter() {
      return this.tickCounter;
   }

   public T fetchActiveTaskValue() {
      return this.activeTasks.isEmpty() ? null : this.activeTasks.getFirst().value();
   }

   public void addTask(NLeYiepwfwkqZY<T> var1) {
      if (var1 != null) {
         this.activeTasks.add(var1);
         this.activeTasks.sort(Comparator.comparingInt((NLeYiepwfwkqZY var0x) -> var0x.priority()).reversed());
      }
   }

   public void clear() {
      this.activeTasks.clear();
      this.tickCounter = 0;
   }
}
