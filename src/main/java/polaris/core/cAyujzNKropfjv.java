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


import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.concurrent.ConcurrentHashMap;

public final class cAyujzNKropfjv {
   private static final int[] K = new int[]{1195759089, 1969091037, -583616696, 1133980842, 1305255948, -1531170582, -36489271, -464561647};
   public static final ConcurrentHashMap<String, String> C = new ConcurrentHashMap<>(256);

   public cAyujzNKropfjv() {
   }

   public static int m(int var0) {
      var0 ^= var0 << 13;
      var0 ^= var0 >>> 17;
      return var0 ^ var0 << 5;
   }

   public static int s(int var0, int var1) {
      return m(var0 + K[var1 + 1 & 7] + var1 * 73244475);
   }

   public static String jwvbW7YkpjX42L(String var0) {
      String var1 = C.get(var0);
      if (var1 != null) {
         return var1;
      }

      byte[] var3 = Base64.getDecoder().decode(var0);
      if (var3.length < 4) {
         return "";
      }

      int var4 = (var3[0] & 255) << 24 | (var3[1] & 255) << 16 | (var3[2] & 255) << 8 | var3[3] & 255;
      int var5 = var3.length - 4;
      byte[] var6 = new byte[var5];
      int var7 = var4 ^ K[0];

      for (int var8 = 0; var8 < var5; var8++) {
         var7 = s(var7, var8);
         int var9 = var3[var8 + 4] & 255;
         int var10 = var8 + (var7 >>> 27) & 7;
         if (var10 != 0) {
            var9 = (var9 >>> var10 | var9 << 8 - var10) & 0xFF;
         }

         var6[var5 - 1 - var8] = (byte)((var9 ^ var7 & 0xFF) & 0xFF);
      }

      String var11 = new String(var6, StandardCharsets.UTF_8);
      C.put(var0, var11);
      return var11;
   }

   public static String ZIypYFh8Y8gyTu(String var0) {
      return jwvbW7YkpjX42L(var0);
   }

   public static String Uq9k9eUX(String var0) {
      return jwvbW7YkpjX42L(var0);
   }

   public static String PpA7vmPvkL6e(String var0) {
      return jwvbW7YkpjX42L(var0);
   }
}
