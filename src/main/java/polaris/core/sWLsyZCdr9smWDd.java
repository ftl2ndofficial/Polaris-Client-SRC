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


import java.util.Locale;
import net.minecraft.client.MinecraftClient;

@dtp3NYrM8Z
@VaQXV
public final class sWLsyZCdr9smWDd {
   public sWLsyZCdr9smWDd() {
   }

   public static boolean shouldSuppressHud(MinecraftClient var0) {
      return var0 == null ? true : taEt65OAoMb(var0.currentScreen) || taEt65OAoMb(var0.getOverlay());
   }

   public static boolean taEt65OAoMb(Object var0) {
      if (var0 == null) {
         return false;
      }

      String var1 = var0.getClass().getSimpleName().toLowerCase(Locale.ROOT);
      String var2 = var0.getClass().getName().toLowerCase(Locale.ROOT);
      return var1.contains("loading")
         || var1.contains("progress")
         || var1.contains("connecting")
         || var1.contains("downloading")
         || var1.contains("terrain")
         || var1.contains("generating")
         || var1.contains("saving")
         || var1.contains("reload")
         || var1.contains("resource")
         || var1.contains("pack")
         || var1.contains("receiving")
         || var1.contains("level")
         || var1.contains("message")
         || var2.contains("mojang");
   }
}
