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


import java.util.Locale;
import net.minecraft.item.ItemStack;
import net.minecraft.client.MinecraftClient;

@esYAbDw
@nGBvL
@VaQXV
public final class NoEntityTraceModule extends Module {
   private final ModeSetting noSword = this.register(
      new ModeSetting(
         "Disable With Sword",
         "Do not ignore entities while holding sword.",
         true
      )
   );
   public static NoEntityTraceModule instance;

   public NoEntityTraceModule() {
      super(
         "No Entity Trace",
         "Ignores entities while raycasting blocks.",
         Category.PLAYER
      );
      instance = this;
   }

   public boolean shouldIgnoreEntityTrace() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (!this.isEnabled() || var1.player == null) {
         return false;
      }

      if (!this.noSword.getValue()) {
         return true;
      }

      ItemStack var2 = var1.player.getMainHandStack();
      String var3 = var2.getItem().getTranslationKey().toLowerCase(Locale.ROOT);
      return !var3.contains("sword");
   }

   public static NoEntityTraceModule getInstance() {
      return instance;
   }
}
