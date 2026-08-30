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

@SRt3sbY
@dtp3NYrM8Z
@esYAbDw
public enum FNCIkUsOoja9mRLY2 {
   ENGLISH("English"),
   RUSSIAN("Русский");

   public static FNCIkUsOoja9mRLY2 current = FNCIkUsOoja9mRLY2.ENGLISH;
   public final String displayName;

   FNCIkUsOoja9mRLY2(String var3) {
      this.displayName = var3;
   }

   public static FNCIkUsOoja9mRLY2 byIndex(int var0) {
      FNCIkUsOoja9mRLY2[] var1 = values();
      return var0 >= 0 && var0 < var1.length ? var1[var0] : ENGLISH;
   }

   public String storageKey() {
      return this.name().toLowerCase(Locale.ROOT);
   }

   public static String[] canonicalNames() {
      FNCIkUsOoja9mRLY2[] var0 = values();
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = var0[var2].displayName;
      }

      return var1;
   }

   public static FNCIkUsOoja9mRLY2 current() {
      return current;
   }

   public static void setCurrent(FNCIkUsOoja9mRLY2 var0) {
      current = var0 == null ? ENGLISH : var0;
   }
}
