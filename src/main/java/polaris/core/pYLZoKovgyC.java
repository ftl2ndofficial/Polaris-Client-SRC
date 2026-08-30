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
import java.util.List;

@esYAbDw
@Ml5nP
@dtp3NYrM8Z
@SRt3sbY
public final class pYLZoKovgyC extends zLGyB5dRfWDr9WXk {
   public pYLZoKovgyC(BooleanSetting var1) {
      super(() -> wx0Huh1HqEL(var1));
   }

   public static String BDfDVv8CCK(List<String> var0, int var1) {
      StringBuilder var2 = new StringBuilder();
      int var3 = Math.min(var1, var0.size());

      for (int var4 = 0; var4 < var3; var4++) {
         if (var4 > 0) {
            var2.append(", ");
         }

         var2.append((String)var0.get(var4));
      }

      if (var0.size() > var1) {
         var2.append(" +").append(var0.size() - var1);
      }

      return var2.toString();
   }

   public static String wx0Huh1HqEL(BooleanSetting var0) {
      ArrayList var1 = new ArrayList();

      for (String var3 : var0.getModes()) {
         if (var0.isSelected(var3)) {
            var1.add(RYKMgff4LlJgokK.option(var3));
         }
      }

      return var1.isEmpty() ? RYKMgff4LlJgokK.option("Nothing selected") : BDfDVv8CCK(var1, 2);
   }
}
