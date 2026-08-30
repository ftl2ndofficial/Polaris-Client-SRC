package polaris.render;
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


import java.awt.Color;

@esYAbDw
@VaQXV
@dtp3NYrM8Z
@SRt3sbY
public final class AccentManager {
   public static int accentIndex;

   public AccentManager() {
   }

   public static void syncAccentIndexFromClient() {
      try {
         B1FkJBSGtXLmHCn6nG var0 = mxTJbLZB2KW.get().active();
         if (var0 == null || var0.accent == null) {
            return;
         }

         int var1 = var0.accent.getRed();
         int var2 = var0.accent.getGreen();
         int var3 = var0.accent.getBlue();
         int var4 = 0;
         double var5 = Double.MAX_VALUE;

         for (int var7 = 0; var7 < ThemeColors.ACCENTS.length; var7++) {
            double var8 = var1 - (ThemeColors.ACCENTS[var7] >>> 16 & 0xFF);
            double var10 = var2 - (ThemeColors.ACCENTS[var7] >>> 8 & 0xFF);
            double var12 = var3 - (ThemeColors.ACCENTS[var7] & 0xFF);
            double var14 = var8 * var8 + var10 * var10 + var12 * var12;
            if (var14 < var5) {
               var5 = var14;
               var4 = var7;
            }
         }

         accentIndex = var4;
      } catch (Throwable var16) {
      }
   }

   public static int zwstwWUaLp(int var0, int var1, int var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public static int accentIndex() {
      return accentIndex;
   }

   public static int accentCount() {
      return ThemeColors.ACCENTS.length;
   }

   public static int accent(int var0) {
      return ThemeColors.ACCENTS[zwstwWUaLp(var0, 0, ThemeColors.ACCENTS.length - 1)];
   }

   public static void tEsEVDpcS() {
      try {
         mxTJbLZB2KW var0 = mxTJbLZB2KW.get();
         B1FkJBSGtXLmHCn6nG var1 = var0.active();
         if (var1 == null) {
            return;
         }

         int var2 = ThemeColors.ACCENTS[accentIndex] & 16777215;
         var0.setActive(var1.withAccent(new Color(var2)));
      } catch (Throwable var3) {
      }
   }

   public static int getAccent() {
      try {
         B1FkJBSGtXLmHCn6nG var0 = mxTJbLZB2KW.get().active();
         if (var0 != null && var0.accent != null) {
            return ColorUtil.rgba(var0.accent.getRed(), var0.accent.getGreen(), var0.accent.getBlue(), 255);
         }
      } catch (Throwable var1) {
      }

      return ThemeColors.ACCENTS[accentIndex];
   }

   public static void saveAccentPreset(int var0, int var1) {
      ThemeColors.ACCENTS[zwstwWUaLp(var0, 0, ThemeColors.ACCENTS.length - 1)] = ColorUtil.withAlpha(var1, 255);
      accentIndex = zwstwWUaLp(var0, 0, ThemeColors.ACCENTS.length - 1);
      tEsEVDpcS();
   }

   public static void setAccentIndex(int var0) {
      accentIndex = zwstwWUaLp(var0, 0, ThemeColors.ACCENTS.length - 1);
      tEsEVDpcS();
   }
}
