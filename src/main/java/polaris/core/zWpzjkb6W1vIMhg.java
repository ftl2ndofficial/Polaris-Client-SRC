package polaris.core;
import java.util.Set;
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
import java.util.Locale;
import java.util.Map;
import net.minecraft.util.Identifier;

@SRt3sbY
@Ml5nP
@nGBvL
@dtp3NYrM8Z
@esYAbDw
public final class zWpzjkb6W1vIMhg {
   public zWpzjkb6W1vIMhg() {
   }

   public static Identifier texture(int var0) {
      Sw4DPrJGq22pEVn4y var1 = get(var0);
      return var1 != null && var1.getTextureId() != null ? var1.getTextureId() : a6PEQWgORg.getInstance().getTexture(var0);
   }

   public static List<Sw4DPrJGq22pEVn4y> all() {
      ensureLoaded();
      ArrayList var0 = new ArrayList();
      Map var1 = a6PEQWgORg.getInstance().getTexturesByType("graffiti");
      vvriqliQmVYCivLw var2 = vvriqliQmVYCivLw.getInstance();

      for (Integer var4 : ((Set<Integer>) (Object) var1.keySet())) {
         Sw4DPrJGq22pEVn4y var5 = var2.getCosmetic(var4);
         if (var5 != null && var5.isGraffiti()) {
            var0.add(var5);
         }
      }

      for (Sw4DPrJGq22pEVn4y var7 : var2.getAllCosmetics().values()) {
         if (var7.isGraffiti() && !var0.contains(var7)) {
            var0.add(var7);
         }
      }

      var0.sort(Comparator.comparing(var0x -> displayName((Sw4DPrJGq22pEVn4y)var0x).toLowerCase(Locale.ROOT)));
      return var0;
   }

   public static Sw4DPrJGq22pEVn4y get(int var0) {
      if (var0 <= 0) {
         return null;
      }

      ensureLoaded();
      Sw4DPrJGq22pEVn4y var1 = vvriqliQmVYCivLw.getInstance().getCosmetic(var0);
      return var1 != null && var1.isGraffiti() ? var1 : null;
   }

   public static String cleanName(String var0) {
      if (var0 == null) {
         return "";
      } else if (var0.startsWith("Граффити - ")) {
         return var0.substring("Граффити - ".length());
      } else {
         return var0.startsWith("Граффити — ")
            ? var0.substring("Граффити — ".length())
            : var0;
      }
   }

   public static void ensureLoaded() {
      a6PEQWgORg.getInstance().loadAll();
   }

   public static String displayName(int var0) {
      return displayName(get(var0));
   }

   public static String displayName(Sw4DPrJGq22pEVn4y var0) {
      return var0 == null ? "" : cleanName(var0.getName());
   }
}
