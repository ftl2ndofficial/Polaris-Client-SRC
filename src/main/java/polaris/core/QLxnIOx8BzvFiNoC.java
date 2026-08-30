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
import java.util.List;
import java.util.stream.Stream;

@Ml5nP
@VaQXV
@SRt3sbY
@nGBvL
public final class QLxnIOx8BzvFiNoC {
   public final List<String> values = new ArrayList<>();

   public QLxnIOx8BzvFiNoC append(String... var1) {
      if (var1 != null) {
         for (String var5 : var1) {
            if (var5 != null) {
               this.values.add(var5);
            }
         }
      }

      return this;
   }

   public Stream<String> stream() {
      return this.values.stream().distinct();
   }

   public QLxnIOx8BzvFiNoC sortAlphabetically() {
      this.values.sort(Comparator.comparing(String::toLowerCase));
      return this;
   }

   public QLxnIOx8BzvFiNoC addCommands(PSLKbkgElrVvTGa var1) {
      if (var1 != null) {
         for (kmuTHKFfuPhF var3 : var1.getCommands()) {
            this.values.add(var3.getName());
            this.values.addAll(var3.getAliases());
         }
      }

      return this;
   }

   public QLxnIOx8BzvFiNoC filterPrefix(String var1) {
      String var2 = var1 == null ? "" : var1.toLowerCase();
      this.values.removeIf(var1x -> !var1x.toLowerCase().startsWith(var2));
      return this;
   }
}
