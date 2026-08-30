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


import java.util.HashMap;
import java.util.Map;

@Ml5nP
@SRt3sbY
@esYAbDw
public class iX4qkmr8UzsNVCbroY {
   public boolean nativeFailed;
   public final Map<String, String> cache = new HashMap<>();
   public static final iX4qkmr8UzsNVCbroY instance = new iX4qkmr8UzsNVCbroY();

   public iX4qkmr8UzsNVCbroY() {
      this.nativeFailed = false;

      try {
         this.cache.put("username", n5Cofg8Fa(this.getUsername()));
         this.cache.put("hwid", n5Cofg8Fa(this.getHwid()));
         this.cache.put("role", n5Cofg8Fa(this.getRole()));
         this.cache.put("uid", n5Cofg8Fa(this.getUid()));
         this.cache.put("subTime", n5Cofg8Fa(this.getSubsTime()));
      } catch (Throwable var2) {
         this.nativeFailed = true;
         this.cache.put("username", "KODEK");
         this.cache.put("hwid", "hwid-1231294809786-2348786");
         this.cache.put("role", "Admin");
         this.cache.put("uid", "777");
         this.cache.put("subTime", "2025-24-05");
      }
   }

   @h18MEQrWdH8Bdum
   private native String getUid();

   @h18MEQrWdH8Bdum
   private native String getUsername();

   public static iX4qkmr8UzsNVCbroY getInstance() {
      return instance;
   }

   @h18MEQrWdH8Bdum
   private native String getSubsTime();

   @h18MEQrWdH8Bdum
   private native String getHwid();

   public static String n5Cofg8Fa(String var0) {
      return var0 == null ? "" : var0.trim();
   }

   public String profile(String var1) {
      String var2 = this.cache.get(var1);
      return var2 == null ? "" : var2;
   }

   @h18MEQrWdH8Bdum
   private native String getRole();
}
