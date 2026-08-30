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
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.text.Text;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.client.MinecraftClient;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;

@VaQXV
@SRt3sbY
@esYAbDw
public final class suUz0VhiQzhhxzzQCP {
   public static final Pattern PATTERN_4 = Pattern.compile("Токенов:\\s*(\\d+)");
   public long timestamp;
   public static final Pattern PATTERN_2 = Pattern.compile("([a-zA-Z0-9_]{3,16})");
   public String text05;
   public String nA3;
   public static final suUz0VhiQzhhxzzQCP INSTANCE = new suUz0VhiQzhhxzzQCP();
   public static final Pattern PATTERN = Pattern.compile(
      "(?iu)(?:анарх(?:ия|ии)?|anarchy|an)\\s*[-:#№]?\\s*(\\d{1,5})"
   );
   public static final Pattern PATTERN_5 = Pattern.compile("Ранг:\\s*(.+)");
   public String text0;
   public String text02;
   public static final Pattern PATTERN_6 = Pattern.compile("Убийств:\\s*(\\d+)");
   public static final Pattern PATTERN_8 = Pattern.compile("Наиграно:\\s*(.+)");
   public String nA2 = "N/A";
   public String nA4;
   public String text04;
   public static final Pattern PATTERN_7 = Pattern.compile("Смертей:\\s*(\\d+)");
   public String text03;
   public static final Pattern PATTERN_3 = Pattern.compile("Монет:\\s*(.+)");
   public static String nA = "N/A";

   public suUz0VhiQzhhxzzQCP() {
      this.nA3 = "N/A";
      this.nA4 = "N/A";
      this.text0 = "0";
      this.text02 = "0";
      this.text03 = "0";
      this.text04 = "0";
      this.text05 = "0";
   }

   public String getNA4() {
      return this.nA4;
   }

   public List<String> VHBpPWs(Scoreboard var1, ScoreboardObjective var2) {
      ArrayList var3 = new ArrayList();
      Collection var4 = var1.getScoreboardEntries(var2);
      ArrayList var5 = new ArrayList(var4);
      var5.sort(Comparator.comparingInt(ScoreboardEntry::value).reversed());
      int var6 = Math.min(var5.size(), 15);

      for (int var7 = 0; var7 < var6; var7++) {
         ScoreboardEntry var8 = (ScoreboardEntry)var5.get(var7);
         Team var9 = var1.getScoreHolderTeam(var8.owner());
         var3.add(Team.decorateName(var9, Text.literal(var8.owner())).getString());
      }

      return var3;
   }

   public String getNA3() {
      return this.nA3;
   }

   public String getText05() {
      return this.text05;
   }

   public String getText04() {
      return this.text04;
   }

   public String ZSBZU3lmPc5r(String var1) {
      return var1 == null ? "" : var1.replaceAll("(?i)§[0-9a-fk-or]", "").trim();
   }

   public String getText03() {
      return this.text03;
   }

   public static boolean check() {
      return buxJI5KPIcLGo.isPvp();
   }

   public String getText0() {
      return this.text0;
   }

   public String getText02() {
      return this.text02;
   }

   public String getNA2() {
      return this.nA2;
   }

   public long getTimestamp() {
      return this.timestamp;
   }

   public void invoke2() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      this.nA2 = "N/A";
      this.text0 = "0";
      this.text02 = "0";
      this.text03 = "0";
      this.text04 = "0";
      this.text05 = "0";

      try {
         int var2 = buxJI5KPIcLGo.getAnarchyMode();
         if (var2 > 0) {
            this.nA2 = Integer.toString(var2);
         }
      } catch (Throwable var16) {
      }

      if (var1.world != null && var1.player != null) {
         Scoreboard var17 = var1.world.getScoreboard();
         ScoreboardObjective var3 = var17.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
         if (var3 != null) {
            String var4 = var3.getDisplayName().getString();
            Matcher var5 = PATTERN.matcher(this.ZSBZU3lmPc5r(var4));
            if (var5.find()) {
               this.nA2 = var5.group(1);
            }

            List var6 = this.VHBpPWs(var17, var3);

            for (int var7 = 0; var7 < var6.size(); var7++) {
               String var8 = (String)var6.get(var7);
               String var9 = this.ZSBZU3lmPc5r(var8);
               if ("N/A".equals(this.nA2)) {
                  Matcher var10 = PATTERN.matcher(var9);
                  if (var10.find()) {
                     this.nA2 = var10.group(1);
                  }
               }

               if (var7 < 5 && !var9.contains(":") && !var9.contains("=") && !var9.trim().isEmpty()) {
                  Matcher var18 = PATTERN_2.matcher(var9);
                  if (var18.find()) {
                     this.nA3 = var18.group(1);
                     nA = this.nA3;
                  }
               }

               Matcher var19 = PATTERN_5.matcher(var9);
               if (var19.find()) {
                  this.nA4 = var19.group(1).trim();
               }

               Matcher var11 = PATTERN_3.matcher(var9);
               if (var11.find()) {
                  this.text0 = var11.group(1).replaceAll("[^0-9]", "");
               }

               Matcher var12 = PATTERN_4.matcher(var9);
               if (var12.find()) {
                  this.text02 = var12.group(1);
               }

               Matcher var13 = PATTERN_6.matcher(var9);
               if (var13.find()) {
                  this.text03 = var13.group(1);
               }

               Matcher var14 = PATTERN_7.matcher(var9);
               if (var14.find()) {
                  this.text04 = var14.group(1);
               }

               Matcher var15 = PATTERN_8.matcher(var9);
               if (var15.find()) {
                  this.text05 = var15.group(1);
               }
            }
         }
      }
   }

   public void invoke(long var1) {
      long var3 = System.currentTimeMillis();
      if (var3 - this.timestamp >= var1) {
         this.timestamp = var3;
         this.invoke2();
      }
   }
}
