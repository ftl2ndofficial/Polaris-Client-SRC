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

@VaQXV
public final class vgyNmWZgGeCBq {
   public vgyNmWZgGeCBq() {
   }

   public static void brandmessage(String var0) {
      brandmessage(Text.literal(var0 == null ? "" : var0));
   }

   public static void brandmessage(Text var0) {
      mGczBnd("Polaris -> ", (Text)(var0 == null ? Text.empty() : var0));
   }

   public static MutableText blockesp() {
      return (MutableText)yUrkL5KecsWs.applyPredefinedGradient("Block Esp", "black_light_purple", true);
   }

   public static void helpmessage(String var0) {
      mGczBnd("Help -> ", Text.literal(var0 == null ? "" : var0));
   }

   public static void trackerMessage(Text var0) {
      brandmessage(var0);
   }

   public static void ancientmessage(String var0) {
      mGczBnd("Ancient Xray -> ", Text.literal(var0 == null ? "" : var0));
   }

   public static void autobuymessage(String var0) {
      mGczBnd("AutoBuy -> ", Text.literal(var0 == null ? "" : var0));
   }

   public static void mGczBnd(String var0, Text var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null) {
         if (!var2.isOnThread()) {
            var2.execute(() -> mGczBnd(var0, var1));
         } else {
            if (var2.player != null) {
               Text var3 = yUrkL5KecsWs.applyPredefinedGradient(var0, "black_light_purple", true);
               var2.player.sendMessage(var3.copy().append(var1), false);
            }
         }
      }
   }

   public static MutableText brandmessage() {
      return (MutableText)yUrkL5KecsWs.applyPredefinedGradient("Polaris", "black_light_purple", true);
   }

   public static void swapmessage(String var0) {
      mGczBnd("AutoSwap -> ", Text.literal(var0 == null ? "" : var0));
   }
}
