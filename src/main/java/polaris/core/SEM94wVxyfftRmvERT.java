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


import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.StartTick;
import net.minecraft.client.MinecraftClient;

@Ml5nP
@esYAbDw
public class SEM94wVxyfftRmvERT {
   public lOCoq7SFAn configManager;
   public boolean clickGuiTextWarmed;
   public uwxDcxudgh moduleManager;
   public EventBus eventBus;
   public PSLKbkgElrVvTGa commandManager;
   public static SEM94wVxyfftRmvERT instance;

   public static <T extends Event> T postEvent(T var0) {
      if (instance != null && instance.eventBus != null) {
         return (T)(var0 instanceof YTg1JxEMt7 var1 && var1.isReceive() && !MinecraftClient.getInstance().isOnThread() ? var0 : instance.eventBus.post((T)var0));
      } else {
         return (T)var0;
      }
   }

   public static SEM94wVxyfftRmvERT getInstance() {
      return instance;
   }

   public static void toggleClickGui(MinecraftClient var0) {
      if (var0 != null) {
         if (var0.currentScreen instanceof pjJoSwekBRSlk var4) {
            var4.closeAnimated();
         } else if (var0.currentScreen instanceof AltManagerScreen var3) {
            var3.close();
         } else if (var0.currentScreen instanceof fkBohtXaVRFLlCKRt) {
            var0.currentScreen.close();
         } else if (var0.currentScreen instanceof HudEditorScreen var1) {
            var1.close();
         } else if (!CGVRFZQvwbk.isActive() || var0.currentScreen != null) {
            var0.setScreen(new pjJoSwekBRSlk(var0.currentScreen));
         }
      }
   }

   public void txYUIocxb4An() {
      if (!this.clickGuiTextWarmed) {
         this.clickGuiTextWarmed = true;
         rmQUkw6BvfSi.warmupText();
      }
   }

   public static uwxDcxudgh getModules() {
      return instance == null ? null : instance.moduleManager;
   }

   public uwxDcxudgh getModuleManager() {
      return this.moduleManager;
   }

   public static boolean handleClickGuiKeyPressed(MinecraftClient var0, int var1) {
      if (instance == null || var0 == null) {
         return false;
      } else if (var1 == 344) {
         toggleClickGui(var0);
         return true;
      } else {
         return false;
      }
   }

   public void initClient() {
      instance = this;
      this.eventBus = new EventBus();
      XLOymh3OITXWHWZBBe.load();
      ObGGz5tegdTliU.load();
      fcLUqpdLHrpdXf.getInstance().load();
      iNFpPvtklMy.getInstance().load();
      PmyhmRjZOUfhNuJl.getInstance().load();
      this.moduleManager = new uwxDcxudgh(this.eventBus);
      this.moduleManager.init();
      this.commandManager = new PSLKbkgElrVvTGa();
      this.commandManager.init();
      this.eventBus.register(RotationManager.INSTANCE);
      this.configManager = new lOCoq7SFAn(this.moduleManager);
      this.moduleManager.setDirtyListener(this.configManager::markDirty);
      this.configManager.init();
      NWjyHf4OjQs.getInstance().load();
      this.configManager.loadAll();
      this.eventBus.register(this.configManager);
      this.eventBus.register(this.commandManager);
      this.eventBus.register(fcLUqpdLHrpdXf.getInstance());
      this.eventBus.register(iNFpPvtklMy.getInstance());
      this.eventBus.register(a6XcsKgJAdbYjPs2C.INSTANCE);
      this.eventBus.register(UObIsOCAlK0xUVgU.getInstance());

      try {
         a6PEQWgORg.getInstance().loadAll();
         xgK7SwyJrQdNAgg.load();
      } catch (Throwable var2) {
         System.err.println("[Polaris] Cosmetic preload failed: " + var2.getMessage());
      }

      this.eventBus.register(QeipTjZrSyZkVF.getInstance());
      AaIaeWV9fwmjabWI.invoke12();
      ClientTickEvents.START_CLIENT_TICK.register((StartTick)var1 -> {
         this.txYUIocxb4An();
         CGVRFZQvwbk.tick();
         rmQUkw6BvfSi.tickMovementKeys();
         postEvent(new FKPigiXjLUwOf0(var1));
      });
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var0 -> postEvent(new x5k0diISQJim5igAr(var0)));
   }

   public lOCoq7SFAn getConfigManager() {
      return this.configManager;
   }

   public EventBus getEventBus() {
      return this.eventBus;
   }

   public PSLKbkgElrVvTGa getCommandManager() {
      return this.commandManager;
   }
}
