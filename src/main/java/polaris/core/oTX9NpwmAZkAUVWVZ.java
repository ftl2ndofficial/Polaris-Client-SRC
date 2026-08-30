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


import java.lang.reflect.Method;
import net.minecraft.util.math.BlockPos;

@nGBvL
@VaQXV
@esYAbDw
public final class oTX9NpwmAZkAUVWVZ {
   public static Boolean available;

   public oTX9NpwmAZkAUVWVZ() {
   }

   public static void cancel() {
      if (available()) {
         try {
            Class var0 = Class.forName("baritone.api.BaritoneAPI");
            Object var1 = var0.getMethod("getProvider").invoke(null);
            Object var2 = var1.getClass().getMethod("getPrimaryBaritone").invoke(var1);
            Object var3 = var2.getClass().getMethod("getPathingBehavior").invoke(var2);
            var3.getClass().getMethod("cancelEverything").invoke(var3);
         } catch (Throwable var4) {
         }
      }
   }

   public static boolean pathTo(BlockPos var0) {
      if (var0 != null && available()) {
         try {
            Class var1 = Class.forName("baritone.api.BaritoneAPI");
            Object var2 = var1.getMethod("getProvider").invoke(null);
            Object var3 = var2.getClass().getMethod("getPrimaryBaritone").invoke(var2);
            Object var4 = var3.getClass().getMethod("getCustomGoalProcess").invoke(var3);
            Class var5 = Class.forName("baritone.api.pathing.goals.GoalBlock");
            Object var6 = var5.getConstructor(int.class, int.class, int.class).newInstance(var0.getX(), var0.getY(), var0.getZ());

            for (Method var10 : var4.getClass().getMethods()) {
               if ("setGoalAndPath".equals(var10.getName()) && var10.getParameterCount() == 1) {
                  var10.invoke(var4, var6);
                  return true;
               }
            }
         } catch (Throwable var11) {
         }

         return false;
      } else {
         return false;
      }
   }

   public static boolean available() {
      if (available != null) {
         return available;
      }

      try {
         Class.forName("baritone.api.BaritoneAPI");
         available = true;
      } catch (Throwable var1) {
         available = false;
      }

      return available;
   }

   public static boolean isPathing() {
      if (!available()) {
         return false;
      }

      try {
         Class var0 = Class.forName("baritone.api.BaritoneAPI");
         Object var1 = var0.getMethod("getProvider").invoke(null);
         Object var2 = var1.getClass().getMethod("getPrimaryBaritone").invoke(var1);
         Object var3 = var2.getClass().getMethod("getPathingBehavior").invoke(var2);
         Object var4 = var3.getClass().getMethod("isPathing").invoke(var3);
         return Boolean.TRUE.equals(var4);
      } catch (Throwable var5) {
         return false;
      }
   }
}
