package polaris.module.player;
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

@dtp3NYrM8Z
@esYAbDw
@SRt3sbY
@VaQXV
@Ml5nP
public final class AutoRespawnModule extends Module {
   private final KeybindSetting mode = this.register(
      new KeybindSetting(
         "Mode",
         "Respawn mode.",
         "Default",
         "Default"
      )
   );

   public AutoRespawnModule() {
      super(
         "Auto Respawn",
         "Automatically respawns after death.",
         Category.PLAYER
      );
   }

   @F2Bz9ynN4nZas
   public void EqQ0KoEfS(UKpOXVXiVj1dIsO var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.mode.is("Default") && var2.player != null) {
         var2.player.requestRespawn();
         var2.setScreen(null);
      }
   }
}
