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


import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;

@VaQXV
public final class iskoiM4Y9z {
   public iskoiM4Y9z() {
   }

   public static double computeGcd() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0 != null && var0.options != null) {
         double var1 = (Double)var0.options.getMouseSensitivity().getValue();
         double var3 = var1 * 0.6 + 0.2;
         return var3 * var3 * var3 * 1.2;
      } else {
         return 0.0;
      }
   }

   public static float getRandom(float var0, float var1) {
      if (var0 == var1) {
         return var0;
      }

      if (var1 < var0) {
         float var2 = var0;
         var0 = var1;
         var1 = var2;
      }

      return (float)ThreadLocalRandom.current().nextDouble(var0, var1);
   }
}
