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


import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import net.minecraft.util.Formatting;
import net.minecraft.client.MinecraftClient;

@esYAbDw
@SRt3sbY
@VaQXV
public final class M3mkTyni6uS extends kmuTHKFfuPhF {
   public M3mkTyni6uS() {
      super("emote", "Plays or stops character emotes", "emotes");
   }

   @Override
   public Stream<String> tabComplete(String var1, String[] var2) {
      QLxnIOx8BzvFiNoC var3 = new QLxnIOx8BzvFiNoC();
      if (var2.length == 1) {
         return var3.append("play", "stop", "list").filterPrefix(var2[0]).stream();
      }

      if (var2.length >= 2 && var2[0].equalsIgnoreCase("play")) {
         for (uETVm9trR2qX1 var5 : (java.util.Collection<uETVm9trR2qX1>)(java.util.Collection<?>)xj337zvDgI.getInstance().getRegisteredEmotes().values()) {
            var3.append(var5.name().replace(" ", "_"));
         }

         return var3.filterPrefix(var2[1]).stream();
      } else {
         return Stream.empty();
      }
   }

   @Override
   public void execute(String var1, String[] var2) {
      if (var2.length == 0) {
         this.logDirect("Usage: " + var1 + " <play|stop|list> [name/id]", Formatting.GRAY);
      } else {
         MinecraftClient var3 = MinecraftClient.getInstance();
         if (var3.player == null) {
            this.logDirect("You must be in world to use emotes.", Formatting.RED);
         } else {
            String var4 = var2[0].toLowerCase();
            xj337zvDgI var5 = xj337zvDgI.getInstance();
            if (var4.equals("stop")) {
               var5.stopEmote(var3.player);
               this.logDirect("Emote stopped.", Formatting.GREEN);
            } else if (!var4.equals("list")) {
               if (var4.equals("play") && var2.length > 1) {
                  String var10 = String.join(" ", Arrays.copyOfRange(var2, 1, var2.length)).toLowerCase();
                  uETVm9trR2qX1 var12 = this.QHg1lNTtc(var10);
                  if (var12 == null) {
                     this.logDirect("Emote '" + var10 + "' not found. Use ." + var1 + " list to see all emotes.", Formatting.RED);
                  } else {
                     boolean var13 = var5.playEmote(var3.player, var12.id());
                     if (var13) {
                        this.logDirect("Playing emote: " + var12.name(), Formatting.GREEN);
                     } else {
                        this.logDirect("Failed to play emote: " + var12.name(), Formatting.RED);
                     }
                  }
               } else {
                  String var9 = String.join(" ", var2).toLowerCase();
                  uETVm9trR2qX1 var11 = this.QHg1lNTtc(var9);
                  if (var11 != null) {
                     boolean var8 = var5.playEmote(var3.player, var11.id());
                     if (var8) {
                        this.logDirect("Playing emote: " + var11.name(), Formatting.GREEN);
                     } else {
                        this.logDirect("Failed to play emote: " + var11.name(), Formatting.RED);
                     }
                  } else {
                     this.logDirect("Unknown emote action or emote name. Use ." + var1 + " list", Formatting.RED);
                  }
               }
            } else {
               this.logDirect("Available Emotes:", Formatting.WHITE);

               for (uETVm9trR2qX1 var7 : (java.util.Collection<uETVm9trR2qX1>)(java.util.Collection<?>)var5.getRegisteredEmotes().values()) {
                  this.logDirect(" - [" + var7.id() + "] " + var7.name(), Formatting.GRAY);
               }
            }
         }
      }
   }

   public uETVm9trR2qX1 QHg1lNTtc(String var1) {
      xj337zvDgI var2 = xj337zvDgI.getInstance();
      Map var3 = var2.getRegisteredEmotes();

      try {
         int var4 = Integer.parseInt(var1);
         if (var3.containsKey(var4)) {
            return (uETVm9trR2qX1)var3.get(var4);
         }
      } catch (NumberFormatException var6) {
      }

      for (uETVm9trR2qX1 var5 : (java.util.Collection<uETVm9trR2qX1>)(java.util.Collection<?>)var3.values()) {
         if (var5.name().toLowerCase().contains(var1)) {
            return var5;
         }
      }

      return null;
   }

   @Override
   public List<String> getLongDesc() {
      return Arrays.asList(
         "Play or stop player emotes.",
         "Usage:",
         "> .emote list",
         "> .emote play <name/id>",
         "> .emote stop"
      );
   }
}
