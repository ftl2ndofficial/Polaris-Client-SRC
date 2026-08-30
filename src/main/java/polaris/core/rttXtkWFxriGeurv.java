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


import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

@VaQXV
@SRt3sbY
@dtp3NYrM8Z
public final class rttXtkWFxriGeurv {
   public rttXtkWFxriGeurv() {
   }

   public static boolean shouldRender(MinecraftClient var0) {
      return AfkCameraModule.shouldHideAllHud()
         ? false
         : var0 != null && var0.player != null && var0.world != null && var0.getWindow() != null && !sWLsyZCdr9smWDd.shouldSuppressHud(var0);
   }

   public static void O5YhLERf(MinecraftClient var0, DrawContext var1, float var2, PaO3kDfKOoHekHFY var3) {
      if (shouldRender(var0)) {
         HudModule var4 = HudModule.getInstance();
         if (var4 != null && var4.isEnabled()) {
            GuiRenderUtil.beginFrame(var1);
            var4.renderHudLayer(new Render3DEvent(var1, var2, var3));
            GuiRenderUtil.flush();
            var1.createNewRootLayer();
         }
      }
   }

   public static void renderGameHud(MinecraftClient var0, DrawContext var1, float var2) {
      O5YhLERf(var0, var1, var2, PaO3kDfKOoHekHFY.GAME);
   }

   public static void t5f9Cs(DrawContext var0, float var1, PaO3kDfKOoHekHFY var2) {
      GuiRenderUtil.beginFrame(var0);
      SEM94wVxyfftRmvERT.postEvent(new Render3DEvent(var0, var1, var2));
      GuiRenderUtil.flush();
      var0.createNewRootLayer();
   }

   public static void renderGameDrawEvents(DrawContext var0, float var1) {
      t5f9Cs(var0, var1, PaO3kDfKOoHekHFY.GAME);
   }

   public static void gleygI(MinecraftClient var0, DrawContext var1, float var2, PaO3kDfKOoHekHFY var3) {
      if (shouldRender(var0)) {
         t5f9Cs(var1, var2, PaO3kDfKOoHekHFY.GAME);
         O5YhLERf(var0, var1, var2, var3);
      }
   }

   public static void renderGame(DrawContext var0, float var1) {
      renderGame(MinecraftClient.getInstance(), var0, var1);
   }

   public static void renderGame(MinecraftClient var0, DrawContext var1, float var2) {
      gleygI(var0, var1, var2, PaO3kDfKOoHekHFY.GAME);
   }

   public static void renderScreenBackground(MinecraftClient var0, DrawContext var1, float var2) {
      if (shouldRender(var0) && var0.currentScreen != null) {
         O5YhLERf(var0, var1, var2, PaO3kDfKOoHekHFY.SCREEN_BACKGROUND);
      }
   }

   public static void renderChatOverlay(MinecraftClient var0, DrawContext var1, float var2) {
      O5YhLERf(var0, var1, var2, PaO3kDfKOoHekHFY.CHAT_OVERLAY);
   }
}
