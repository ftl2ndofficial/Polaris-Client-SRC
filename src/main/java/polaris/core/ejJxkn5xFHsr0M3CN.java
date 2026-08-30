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


@VaQXV
public final class ejJxkn5xFHsr0M3CN {
   public static final int COL_ACCENT = ColorUtil.rgba(86, 102, 220, 255);
   public static final int COL_THIRD = ColorUtil.rgba(25, 29, 36, 255);
   public static final String[] DOCK_IDS = new String[]{"home", "single", "multi", "alt", "settings", "exit"};
   public static final int COL_TEXT = ColorUtil.rgba(255, 255, 255, 255);
   public static final int COL_SECOND = ColorUtil.rgba(19, 21, 27, 255);
   public static final int COL_FOURS = ColorUtil.rgba(68, 65, 77, 255);
   public static final int COL_FIRST = ColorUtil.rgba(14, 17, 21, 255);
   public static final int COL_TEXT_DIM = ColorUtil.rgba(184, 184, 184, 255);
   public static final String[] DOCK_ICONS = new String[]{
      "cataclysm:icons/mainmenu/home.png",
      "cataclysm:icons/mainmenu/single.png",
      "cataclysm:icons/mainmenu/multi.png",
      "cataclysm:icons/mainmenu/alt.png",
      "cataclysm:icons/mainmenu/settings.png",
      "cataclysm:icons/mainmenu/exit.png"
   };
   public static final int COL_FOURS_OUTLINE = ColorUtil.rgba(68, 65, 77, 178);

   public ejJxkn5xFHsr0M3CN() {
   }

   public static oFNkQP2q5uNiEvFrQ drawDock(float var0, float var1, String var2) {
      float var3 = 155.0F;
      float var4 = 29.0F;
      float var5 = var0 * 0.5F - var3 * 0.5F;
      float var6 = var1 - 39.0F;
      GuiRenderUtil.rect(var5 - 4.0F, var6 - 4.0F, var3 + 8.0F, var4 + 8.0F, 10.0F, ColorUtil.rgba(68, 65, 77, 22));
      GuiRenderUtil.rect(var5, var6, var3, var4, 6.0F, COL_SECOND, COL_FIRST, COL_SECOND, COL_FIRST);
      GuiRenderUtil.outline(var5, var6, var3, var4, 6.0F, 0.8F, COL_FOURS_OUTLINE);

      for (int var7 = 0; var7 < DOCK_IDS.length; var7++) {
         float var8 = var5 + 7.0F + 25.0F * var7;
         float var9 = var6 + 6.0F;
         boolean var10 = DOCK_IDS[var7].equals(var2);
         if (var10) {
            GuiRenderUtil.rect(var8 - 2.0F, var9 - 2.0F, 20.0F, 20.0F, 10.0F, ColorUtil.withAlpha(COL_ACCENT, 70));
         }

         GuiRenderUtil.image(DOCK_ICONS[var7], var8, var9, 16.0F, 16.0F, 0.0F, var10 ? COL_ACCENT : COL_TEXT);
      }

      return new oFNkQP2q5uNiEvFrQ(var5, var6, var3, var4);
   }

   public static WFN1oBfZignO3 panelPause(float var0, float var1, float var2) {
      float var3 = 204.0F;
      float var4 = var0 * 0.5F - var3 * 0.5F;
      float var5 = var1 * 0.5F - var2 * 0.5F;
      return new WFN1oBfZignO3(var4, var5, var3, var2);
   }

   public static void drawPanel(WFN1oBfZignO3 var0, boolean var1) {
      GuiRenderUtil.rect(var0.x - 6.0F, var0.y - 6.0F, var0.w + 12.0F, var0.h + 12.0F, 14.0F, ColorUtil.rgba(68, 65, 77, 28));
      int var2 = var1 ? COL_SECOND : COL_FIRST;
      GuiRenderUtil.rect(var0.x, var0.y, var0.w, var0.h, 8.0F, var2, COL_FIRST, COL_FIRST, COL_FIRST);
      GuiRenderUtil.outline(var0.x, var0.y, var0.w, var0.h, 8.0F, 0.8F, COL_FOURS_OUTLINE);
   }

   public static String hitDock(oFNkQP2q5uNiEvFrQ var0, float var1, float var2) {
      if (var0 != null && !(var1 < var0.x) && !(var1 > var0.x + var0.w) && !(var2 < var0.y) && !(var2 > var0.y + var0.h)) {
         for (int var3 = 0; var3 < DOCK_IDS.length; var3++) {
            float var4 = var0.x + 7.0F + 25.0F * var3;
            float var5 = var0.y + 6.0F;
            if (var1 >= var4 && var1 <= var4 + 16.0F && var2 >= var5 && var2 <= var5 + 16.0F) {
               return DOCK_IDS[var3];
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static void drawBackground(float var0, float var1, float var2, float var3) {
      GuiRenderUtil.rect(0.0F, 0.0F, var0, var1, 0.0F, COL_FIRST);
      float var4 = var0 / 1.88F;
      float var5 = -var4 / 9.14F;
      float var6 = var1 - 0.8632F * var4;
      GuiRenderUtil.image("cataclysm:icons/mainmenu/bglogo.png", var5, var6, var4, var4, 0.0F, ColorUtil.rgba(16, 19, 24, 255));
      float var7 = Math.max(8.0F, (float)Math.floor(var0 / 15.0F));
      int var8 = ColorUtil.rgba(25, 29, 36, 25);

      for (float var9 = 0.0F; var9 <= var0; var9 += var7) {
         GuiRenderUtil.rect(var9, 0.0F, 1.0F, var1, 0.0F, var8);
      }

      for (float var10 = 0.0F; var10 <= var1; var10 += var7) {
         GuiRenderUtil.rect(0.0F, var10, var0, 1.0F, 0.0F, var8);
      }

      float var11 = 90.0F;
      GuiRenderUtil.rect(var2 - var11 * 0.5F, var3 - var11 * 0.5F, var11, var11, var11 * 0.5F, ColorUtil.rgba(255, 255, 255, 10));
   }

   public static WFN1oBfZignO3 panelMulti(float var0, float var1) {
      float var2 = 328.0F;
      float var3 = var1 / 1.33F;
      float var4 = var0 * 0.5F - var2 * 0.5F;
      float var5 = var1 * 0.5F - var3 * 0.5F - var1 / 12.73F;
      return new WFN1oBfZignO3(var4, var5, var2, var3);
   }
}
