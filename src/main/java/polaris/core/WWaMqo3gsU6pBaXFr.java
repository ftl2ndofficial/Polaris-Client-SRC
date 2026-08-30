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

@esYAbDw
public enum WWaMqo3gsU6pBaXFr {
   PLASMA("Plasma"),
   NEBULA("Nebula"),
   GYROID("Gyroid"),
   NONE("No background");

   private static final WWaMqo3gsU6pBaXFr[] VALUES = values();
   public final String label;

   WWaMqo3gsU6pBaXFr(String var3) {
      this.label = var3;
   }

   public String label() {
      return this.label;
   }

   public static WWaMqo3gsU6pBaXFr byIndex(int var0) {
      return var0 >= 0 && var0 < VALUES.length ? VALUES[var0] : NONE;
   }

   public boolean isAnimated() {
      return this != NONE;
   }

   public int shaderMode() {
      return this.ordinal();
   }

   public static String[] labels() {
      String[] var0 = new String[VALUES.length];

      for (int var1 = 0; var1 < VALUES.length; var1++) {
         var0[var1] = VALUES[var1].label;
      }

      return var0;
   }

   public String storageKey() {
      return this.name().toLowerCase(Locale.ROOT);
   }
}
