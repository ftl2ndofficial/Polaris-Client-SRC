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


import net.minecraft.util.Identifier;
import net.minecraft.client.gui.DrawContext;

@nGBvL
public final class FIjANUPmEI58Tm57 {
   public static final long NOTICE_MS = 3200L;
   public static long until;
   public static final int WARNING_YELLOW = ColorUtil.rgba(255, 196, 48, 255);

   public FIjANUPmEI58Tm57() {
   }

   public static boolean active() {
      return JJgwQR0() > 0L;
   }

   public static long JJgwQR0() {
      return until - System.currentTimeMillis();
   }

   public static float yRkIQ6DoQGrH(float var0) {
      long var1 = JJgwQR0();
      if (var1 <= 0L) {
         return 0.0F;
      }

      float var3 = var1 < 400L ? (float)var1 / 400.0F : 1.0F;
      return var0 * var3;
   }

   public static void renderOverlay(DrawContext var0) {
      float var1 = yRkIQ6DoQGrH(1.0F);
      if (!(var1 <= 0.001F)) {
         GuiRenderUtil.beginFrame(var0);
         String var2 = RYKMgff4LlJgokK.ui("Function is temporarily unavailable");
         float var3 = 16.0F;
         float var4 = 10.0F;
         float var5 = 14.0F;
         float var6 = 13.0F;
         float var7 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, var2, var6);
         float var8 = var5 * 2.0F + var3 + var4 + var7;
         float var9 = 42.0F;
         float var10 = (GuiRenderUtil.getFixedScaledWidth() - var8) / 2.0F;
         float var11 = Math.max(12.0F, GuiRenderUtil.getFixedScaledHeight() * 0.18F);
         GuiRenderUtil.rect(var10, var11, var8, var9, 10.0F, ColorUtil.multAlpha(ThemeColors.PANEL, var1));
         GuiRenderUtil.outline(var10, var11, var8, var9, 10.0F, 1.0F, ColorUtil.multAlpha(WARNING_YELLOW, 0.55F * var1));
         Identifier var12 = QJfrKsqUBj.get("icons/menu/new/warning.png", var3, var3);
         if (var12 != null) {
            GuiRenderUtil.image(var12.toString(), var10 + var5, var11 + (var9 - var3) / 2.0F, var3, var3, 0.0F, ColorUtil.multAlpha(WARNING_YELLOW, var1));
         }

         GuiRenderUtil.text(
            FontFamily.SF_PRO_MEDIUM,
            var2,
            var10 + var5 + var3 + var4,
            var11 + var9 / 2.0F - var6 * 0.55F,
            var6,
            ColorUtil.multAlpha(ThemeColors.TEXT_TITLE, var1)
         );
         GuiRenderUtil.flush();
      }
   }

   public static void render(r7DHQIEpDxNakpKZ var0, float var1) {
      float var2 = yRkIQ6DoQGrH(var1);
      if (!(var2 <= 0.001F)) {
         String var3 = RYKMgff4LlJgokK.ui("Function is temporarily unavailable");
         float var4 = 16.0F;
         float var5 = 10.0F;
         float var6 = 14.0F;
         float var7 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, var3, var0.px(13.0F)) / Math.max(0.001F, var0.scale);
         float var8 = var6 * 2.0F + var4 + var5 + var7;
         float var9 = 42.0F;
         float var10 = (1024.0F - var8) / 2.0F;
         float var11 = 164.0F;
         var0.rect(var10, var11, var8, var9, ThemeColors.PANEL, 10.0F, var2);
         var0.outline(var10, var11, var8, var9, ColorUtil.multAlpha(WARNING_YELLOW, 0.55F), 10.0F, 1.0F, var2);
         var0.texture(var10 + var6, var11 + (var9 - var4) / 2.0F, var4, "icons/menu/new/warning.png", WARNING_YELLOW, var2);
         var0.text(
            var10 + var6 + var4 + var5, var0.centeredTextY(var11 + var9 / 2.0F, 13.0F), 13.0F, var3, ThemeColors.TEXT_TITLE, var2, FontFamily.SF_PRO_MEDIUM
         );
      }
   }

   public static void show() {
      until = System.currentTimeMillis() + 3200L;
   }
}
