package polaris;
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


import polaris.core.SEM94wVxyfftRmvERT;
import polaris.core.kki8Ea4kipwyorrJYV;
import polaris.render.GuiRenderUtil;
import polaris.core.vqvJiHgFexTE4hcl;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;
import polaris.protect.NativeGuard;

public class Engine implements ModInitializer, ClientModInitializer {
   private final SEM94wVxyfftRmvERT manager = new SEM94wVxyfftRmvERT();

   public void onInitialize() {
      NativeGuard.init();
      vqvJiHgFexTE4hcl.init();
      GuiRenderUtil.init();
      kki8Ea4kipwyorrJYV.init();
   }

   public void onInitializeClient() {
      NativeGuard.allowSensitive();
      this.manager.initClient();
   }
}
