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


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.minecraft.util.Formatting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;

@VaQXV
@nGBvL
@Ml5nP
public final class baThNJOZSGGgotz extends kmuTHKFfuPhF {
   public baThNJOZSGGgotz() {
      super("staff", "Manage staff list");
   }

   @Override
   public void execute(String var1, String[] var2) {
      String var3 = var2.length > 0 ? var2[0].toLowerCase(Locale.ROOT) : "list";
      switch (var3) {
         case "add":
            if (var2.length < 2) {
               this.logDirect("Usage: staff add <name>", Formatting.RED);
               return;
            }

            ObGGz5tegdTliU.addStaffAndSave(var2[1]);
            this.logDirect(var2[1] + " added to staff.", Formatting.GREEN);
            break;
         case "remove":
         case "del":
         case "delete":
            if (var2.length < 2) {
               this.logDirect("Usage: staff remove <name>", Formatting.RED);
               return;
            }

            ObGGz5tegdTliU.removeStaffAndSave(var2[1]);
            this.logDirect(var2[1] + " removed from staff.", Formatting.GREEN);
            break;
         case "clear":
            int var7 = ObGGz5tegdTliU.size();
            ObGGz5tegdTliU.clearAndSave();
            this.logDirect("Staff list cleared. Removed: " + var7, Formatting.GREEN);
            break;
         case "list":
            List var6 = ObGGz5tegdTliU.getStaffNames();
            if (var6.isEmpty()) {
               this.logDirect("Staff list is empty.", Formatting.RED);
               return;
            }

            this.logDirect("Staff (" + var6.size() + "): " + String.join(", ", var6));
            break;
         default:
            this.logDirect("Usage: staff add/remove/list/clear");
      }
   }

   @Override
   public List<String> getLongDesc() {
      return Arrays.asList(
         "Manages staff list.",
         "Usage:",
         "> staff add <name>",
         "> staff remove <name>",
         "> staff list",
         "> staff clear"
      );
   }

   @Override
   public Stream<String> tabComplete(String var1, String[] var2) {
      if (var2.length == 1) {
         return new QLxnIOx8BzvFiNoC().append("add", "remove", "list", "clear").sortAlphabetically().filterPrefix(var2[0]).stream();
      }

      if (var2.length == 2) {
         String var3 = var2[0].toLowerCase(Locale.ROOT);
         if (var3.equals("add")) {
            return new QLxnIOx8BzvFiNoC().append(this.nKDlqexLMC().toArray(new String[0])).filterPrefix(var2[1]).stream();
         }

         if (var3.equals("remove")) {
            return new QLxnIOx8BzvFiNoC().append(ObGGz5tegdTliU.getStaffNames().toArray(new String[0])).filterPrefix(var2[1]).stream();
         }
      }

      return Stream.empty();
   }

   public List<String> nKDlqexLMC() {
      ArrayList var1 = new ArrayList();
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.getNetworkHandler() != null) {
         for (PlayerListEntry var4 : var2.getNetworkHandler().getPlayerList()) {
            var1.add(var4.getProfile().name());
         }
      }

      return var1;
   }
}
