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
@nGBvL
@SRt3sbY
public final class BfiHipK8rTQTEezTx {
   public static final float SLIDE_PX = 5.0F;
   public static final Map<String, zFKOA4ozrfh> ENTRIES = new HashMap<>();
   public static final long ANIM_MS = 170L;

   public BfiHipK8rTQTEezTx() {
   }

   public static int GARsXa18N0L(int var0, int var1) {
      return var0 & 16777215 | Math.max(0, Math.min(255, var1)) << 24;
   }

   public static void draw(FontFamily var0, String var1, String var2, float var3, float var4, float var5, int var6) {
      if (var2 == null) {
         var2 = "";
      }

      String var7 = var2;
      long var8 = System.currentTimeMillis();
      zFKOA4ozrfh var10 = ENTRIES.computeIfAbsent(var1, var1x -> new zFKOA4ozrfh(var7));
      if (!var2.equals(var10.current)) {
         var10.previous = var10.current;
         var10.current = var2;
         var10.changedAt = var8;
      }

      var10.lastUse = var8;
      ldLxYisRzgrT(var8);
      float var11 = Math.min(1.0F, (float)(var8 - var10.changedAt) / 170.0F);
      int var12 = var6 >>> 24 & 0xFF;
      if (var12 == 0) {
         var12 = 255;
      }

      String var13 = var10.previous;
      String var14 = var10.current;
      int var15 = Math.max(var13.length(), var14.length());
      float var16 = var3;

      for (int var17 = 0; var17 < var15; var17++) {
         char var18 = var17 < var13.length() ? var13.charAt(var17) : '\u0000';
         char var19 = var17 < var14.length() ? var14.charAt(var17) : '\u0000';
         float var20 = var18 == 0 ? 0.0F : GuiRenderUtil.textWidth(var0, String.valueOf(var18), var5);
         float var21 = var19 == 0 ? 0.0F : GuiRenderUtil.textWidth(var0, String.valueOf(var19), var5);
         float var22 = Math.max(var20, var21);
         boolean var23 = Character.isDigit(var18) && Character.isDigit(var19) && var18 != var19 && var11 < 1.0F;
         if (var23) {
            int var24 = (int)(var12 * (1.0F - var11));
            int var25 = (int)(var12 * var11);
            GuiRenderUtil.text(var0, String.valueOf(var18), var16, var4 - var11 * 5.0F, var5, GARsXa18N0L(var6, var24));
            GuiRenderUtil.text(var0, String.valueOf(var19), var16, var4 + (1.0F - var11) * 5.0F, var5, GARsXa18N0L(var6, var25));
         } else if (var19 != 0) {
            GuiRenderUtil.text(var0, String.valueOf(var19), var16, var4, var5, var6);
         }

         var16 += var22;
      }
   }

   public static void ldLxYisRzgrT(long var0) {
      if (ENTRIES.size() >= 512) {
         ENTRIES.entrySet().removeIf(var2 -> var0 - var2.getValue().lastUse > 10000L);
      }
   }
}
