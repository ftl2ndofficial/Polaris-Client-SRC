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


import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.core.LoggerContext;
import org.apache.logging.log4j.core.config.Configurator;

@dtp3NYrM8Z
@esYAbDw
@Ml5nP
public final class G5MSYjPKrhStVY {
   public static Level previousRootLevel;
   public static int globalDepth;
   public static final Object LOCK = new Object();
   public static final ThreadLocal<Integer> DEPTH = ThreadLocal.withInitial(() -> 0);

   public G5MSYjPKrhStVY() {
   }

   public static void begin() {
      synchronized (LOCK) {
         if (globalDepth++ == 0) {
            try {
               LoggerContext var1 = LoggerContext.getContext(false);
               if (var1 != null && var1.getConfiguration() != null && var1.getConfiguration().getRootLogger() != null) {
                  previousRootLevel = var1.getConfiguration().getRootLogger().getLevel();
               }

               Configurator.setRootLevel(Level.OFF);
            } catch (Throwable var3) {
            }
         }
      }

      DEPTH.set(DEPTH.get() + 1);
   }

   public static void end() {
      int var0 = DEPTH.get() - 1;
      if (var0 <= 0) {
         DEPTH.remove();
      } else {
         DEPTH.set(var0);
      }

      synchronized (LOCK) {
         if (globalDepth > 0 && --globalDepth == 0) {
            try {
               Configurator.setRootLevel(previousRootLevel != null ? previousRootLevel : Level.INFO);
            } catch (Throwable var8) {
            } finally {
               previousRootLevel = null;
            }
         }
      }
   }
}
