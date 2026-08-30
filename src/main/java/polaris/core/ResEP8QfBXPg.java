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
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ReadableScoreboardScore;

@esYAbDw
@Ml5nP
@SRt3sbY
@dtp3NYrM8Z
public final class ResEP8QfBXPg {
   public static final Pattern HEALTH_NUMBER_PATTERN = Pattern.compile("\\d+(?:[.,]\\d+)?");
   public static final long SERVER_HEALTH_TIMEOUT_MS = 3000L;
   public final Map<UUID, gSkVRV8t58> serverHealthByPlayer = new HashMap<>();

   public Float ydIQjWSjG(PlayerEntity var1) {
      try {
         if (var1.getEntityWorld() == null) {
            return null;
         }

         Scoreboard var2 = var1.getEntityWorld().getScoreboard();
         ScoreboardObjective var3 = var2.getObjectiveForSlot(ScoreboardDisplaySlot.BELOW_NAME);
         if (var3 == null) {
            return null;
         }

         ReadableScoreboardScore var4 = var2.getScore(var1, var3);
         if (var4 == null) {
            return null;
         }

         float var5 = var4.getScore();
         return this.bbNyKw7r5JV(var1, var5) ? var5 : null;
      } catch (Exception var6) {
         return null;
      }
   }

   public void prune() {
      long var1 = System.currentTimeMillis();
      this.serverHealthByPlayer.entrySet().removeIf(var2 -> var1 - var2.getValue().timestampMs() > 3000L);
   }

   public float resolveDisplayHealth(LivingEntity var1) {
      return this.resolveDisplayHealth(var1, true);
   }

   public String formatHealth(float var1) {
      int var2 = Math.max(0, Math.round(var1 * 10.0F));
      int var3 = var2 / 10;
      int var4 = var2 % 10;
      return var4 == 0 ? Integer.toString(var3) : var3 + "." + var4;
   }

   public void clear() {
      this.serverHealthByPlayer.clear();
   }

   public boolean bbNyKw7r5JV(PlayerEntity var1, float var2) {
      if (Float.isFinite(var2) && !(var2 < 0.0F) && !(var2 > 500.0F)) {
         float var3 = Math.max(1.0F, var1.getMaxHealth() + var1.getAbsorptionAmount());
         return var2 <= Math.max(var3 * 8.0F, 200.0F);
      } else {
         return false;
      }
   }

   public void capture(Entity var1, Text var2) {
      if (var1 instanceof PlayerEntity var3) {
         if (var2 == null) {
            this.serverHealthByPlayer.remove(var3.getUuid());
         } else {
            Float var4 = this.evU8kOH9(var2.getString());
            if (var4 != null) {
               this.serverHealthByPlayer.put(var3.getUuid(), new gSkVRV8t58(var4, System.currentTimeMillis()));
            }
         }
      }
   }

   public float resolveDisplayHealth(LivingEntity var1, boolean var2) {
      if (var1 instanceof PlayerEntity var3) {
         Float var4 = this.jhPMeJ(var3);
         if (var4 != null) {
            return var4;
         }
      }

      float var5 = Math.max(0.0F, var1.getHealth());
      return var2 ? var5 + Math.max(0.0F, var1.getAbsorptionAmount()) : var5;
   }

   public Float evU8kOH9(String var1) {
      if (var1 != null && !var1.isBlank()) {
         Matcher var2 = HEALTH_NUMBER_PATTERN.matcher(var1);
         if (!var2.find()) {
            return null;
         }

         try {
            float var3 = Float.parseFloat(var2.group().replace(',', '.'));
            return Float.isFinite(var3) && var3 >= 0.0F ? var3 : null;
         } catch (NumberFormatException var4) {
            return null;
         }
      } else {
         return null;
      }
   }

   public Float jhPMeJ(PlayerEntity var1) {
      Float var2 = this.ydIQjWSjG(var1);
      if (var2 != null) {
         return var2;
      }

      gSkVRV8t58 var3 = this.serverHealthByPlayer.get(var1.getUuid());
      return var3 != null && System.currentTimeMillis() - var3.timestampMs() <= 3000L ? Math.max(0.0F, var3.health()) : null;
   }
}
