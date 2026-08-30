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


import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.reloader.SimpleResourceReloader;
import net.minecraft.util.Identifier;
import net.minecraft.resource.ResourceType;
import net.minecraft.resource.ResourceReloader.Store;

@esYAbDw
@Ml5nP
@dtp3NYrM8Z
@SRt3sbY
public final class kki8Ea4kipwyorrJYV {
   public static final Identifier BACK_GIF = Identifier.of("cataclysm", "ui/back.gif");
   public static final float BACK_GIF_FPS = 30.0F;
   public static final Identifier RELOADER_ID = Identifier.of("cataclysm", "mainmenu_gif");
   public static final kWorMjMNhE BACKGROUND = new kWorMjMNhE(BACK_GIF, 30.0F);
   public static boolean registered;

   public kki8Ea4kipwyorrJYV() {
   }

   public static kWorMjMNhE background() {
      return BACKGROUND;
   }

   public static void init() {
      if (!registered) {
         ResourceLoader.get(ResourceType.CLIENT_RESOURCES)
            .registerReloader(
               RELOADER_ID,
               new SimpleResourceReloader<UUMLGiIOca0A>() {
                  public UUMLGiIOca0A prepare(Store var1) {
                     try {
                        return kki8Ea4kipwyorrJYV.BACKGROUND.decodeFrom(var1.getResourceManager());
                     } catch (Throwable var3) {
                        return null;
                     }
                  }

                  public void apply(UUMLGiIOca0A var1, Store var2) {
                     if (var1 == null) {
                        kki8Ea4kipwyorrJYV.BACKGROUND
                           .markFailed("Failed to decode main menu GIF during resource reload");
                     } else {
                        kki8Ea4kipwyorrJYV.BACKGROUND.applyDecoded(var1);
                     }
                  }
               }
            );
         registered = true;
      }
   }
}
