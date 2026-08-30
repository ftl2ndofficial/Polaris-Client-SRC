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
import java.util.Map;
import net.minecraft.entity.LivingEntity;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.util.math.MathHelper;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import polaris.mixin.accessor.BossHealthOverlayAccessor;

@nGBvL
@dtp3NYrM8Z
public final class buxJI5KPIcLGo {
   public static float tps = 20.0F;
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static long lastTpsPacketNs;
   public static String server = "Vanilla";
   public static long lastPvpMs;

   public buxJI5KPIcLGo() {
   }

   public static boolean isGulPvP() {
      return "GulPvP".equals(getServer());
   }

   public static void oACnKzr() {
      if (MC.inGameHud != null && MC.inGameHud.getBossBarHud() != null) {
         Map var0 = ((BossHealthOverlayAccessor)MC.inGameHud.getBossBarHud()).cataclysm$getEvents();

         for (Object var2Obj : var0.values()) {
            if (var2Obj instanceof ClientBossBar var2) {
            String var3 = tdRGeoJ2N1z(var2.getName().getString());
            if (var3.contains("pvp") || var3.contains("пвп")) {
               lastPvpMs = System.currentTimeMillis();
               return;
            }
            }
         }
      }
   }

   public static float getResolvedHealth(LivingEntity var0, boolean var1) {
      if (var0 == null) {
         return 0.0F;
      }

      float var2 = Math.max(0.0F, var0.getHealth());
      return var1 ? var2 + Math.max(0.0F, var0.getAbsorptionAmount()) : var2;
   }

   public static String formatHealthValue(float var0) {
      if (var0 >= 100.0F) {
         return Integer.toString((int)var0);
      } else {
         return var0 >= 10.0F
            ? String.format(Locale.ROOT, "%.1f", var0)
            : String.format(Locale.ROOT, "%.2f", var0);
      }
   }

   public static float getTPS() {
      return tps;
   }

   public static boolean isReallyWorld() {
      return "ReallyWorld".equals(getServer());
   }

   public static int getAnarchyMode() {
      if (MC.world == null) {
         return -1;
      }

      Scoreboard var0 = MC.world.getScoreboard();
      ScoreboardObjective var1 = var0.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
      if (var1 == null) {
         return -1;
      }

      String var2 = nOyWpf(var1.getDisplayName().getString());
      int var3 = OqToOFURHLMc(var2, "#");
      if (var3 != -1) {
         return var3;
      }

      for (ScoreboardEntry var5 : var0.getScoreboardEntries(var1)) {
         String var6 = nOyWpf(Team.decorateName(var0.getScoreHolderTeam(var5.owner()), var5.name()).getString());
         int var7 = OqToOFURHLMc(var6, "#");
         if (var7 != -1) {
            return var7;
         }
      }

      return -1;
   }

   public static String tdRGeoJ2N1z(String var0) {
      return var0 == null ? "" : var0.toLowerCase(Locale.ROOT);
   }

   public static void handleTimePacket() {
      long var0 = System.nanoTime();
      if (lastTpsPacketNs != 0L) {
         float var2 = 20.0F * (1.0E9F / (float)(var0 - lastTpsPacketNs));
         tps = MathHelper.clamp(var2, 0.0F, 20.0F);
      }

      lastTpsPacketNs = var0;
   }

   public static boolean isVanilla() {
      return "Vanilla".equals(getServer());
   }

   public static String O4o4v8jpg() {
      if (MC.getNetworkHandler() != null && MC.getNetworkHandler().getServerInfo() != null) {
         String var0 = tdRGeoJ2N1z(MC.getNetworkHandler().getServerInfo().address);
         String var1 = tdRGeoJ2N1z(MC.getNetworkHandler().getBrand());
         String var2 = qqGrQFa(MC.getNetworkHandler().getBrand());
         if (var1.contains("botfilter") || var2.contains("botfilter")) {
            return "FunTime";
         } else if (var0.contains("spooky")
            || var0.contains("pookie")
            || var1.contains("spooky")
            || var1.contains("pookie")
            || var2.contains("spookycore")
            || var2.contains("spookytime")
            || var2.contains("pookietime")) {
            return "SpookyTime";
         } else if (var0.contains("funtime")
            || var0.contains("skytime")
            || var0.contains("space-times")
            || var0.contains("funsky")) {
            return "CopyTime";
         } else if (var1.contains("holyworld") || var2.contains("holyworld") || var1.contains("vk.com/idwok")) {
            return "HolyWorld";
         } else if (var0.contains("reallyworld")) {
            return "ReallyWorld";
         } else {
            return var0.contains("gulpvp") ? "GulPvP" : "Vanilla";
         }
      } else {
         return "Vanilla";
      }
   }

   public static boolean isCopyTime() {
      String var0 = getServer();
      return "CopyTime".equals(var0)
         || "SpookyTime".equals(var0)
         || "FunTime".equals(var0);
   }

   public static String getServer() {
      server = O4o4v8jpg();
      return server;
   }

   public static boolean isPvp() {
      oACnKzr();
      return System.currentTimeMillis() - lastPvpMs <= 500L;
   }

   public static boolean isSpookyTime() {
      return "SpookyTime".equals(getServer());
   }

   public static int OqToOFURHLMc(String var0, String var1) {
      int var2 = var0.indexOf(var1);
      if (var2 == -1) {
         return -1;
      }

      int var3 = var2 + var1.length();
      StringBuilder var4 = new StringBuilder();

      for (int var5 = var3; var5 < var0.length(); var5++) {
         char var6 = var0.charAt(var5);
         if (Character.isDigit(var6)) {
            var4.append(var6);
         } else if (!var4.isEmpty()) {
            break;
         }
      }

      if (var4.isEmpty()) {
         return -1;
      }

      try {
         return Integer.parseInt(var4.toString());
      } catch (NumberFormatException var7) {
         return -1;
      }
   }

   public static String qqGrQFa(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         StringBuilder var1 = new StringBuilder(var0.length());
         boolean var2 = false;

         for (int var3 = 0; var3 < var0.length(); var3++) {
            char var4 = var0.charAt(var3);
            if (var2) {
               var2 = false;
            } else if (var4 == 167) {
               var2 = true;
            } else if (var4 != 194 && !Character.isWhitespace(var4)) {
               var1.append(Character.toLowerCase(var4));
            }
         }

         return var1.toString();
      } else {
         return "";
      }
   }

   public static boolean isFunTime() {
      return "FunTime".equals(getServer());
   }

   public static void tick() {
      server = O4o4v8jpg();
      oACnKzr();
   }

   public static boolean isHolyWorld() {
      return "HolyWorld".equals(getServer());
   }

   public static String nOyWpf(String var0) {
      return qqGrQFa(var0).replace(' ', ' ').trim();
   }
}
