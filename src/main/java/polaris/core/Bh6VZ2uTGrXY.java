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


import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;

@esYAbDw
public final class Bh6VZ2uTGrXY {
   public Bh6VZ2uTGrXY() {
   }

   public static void brandmessage(String var0) {
      brandmessage(Text.literal(var0));
   }

   public static void brandmessage(Text var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.player != null && var0 != null) {
         var1.player.sendMessage(brandmessage().append(var0), false);
      }
   }

   public static MutableText brandmessage() {
      return Text.literal("[Polaris] ");
   }
}
