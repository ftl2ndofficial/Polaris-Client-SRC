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
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.ClickEvent.RunCommand;
import net.minecraft.text.HoverEvent.ShowText;

@VaQXV
public final class ykVIjIIIAR extends kmuTHKFfuPhF {
   public ykVIjIIIAR() {
      super("friend", "Manage friends", "f", "friends");
   }

   @Override
   public Stream<String> tabComplete(String var1, String[] var2) {
      if (var2.length == 1) {
         return new QLxnIOx8BzvFiNoC().append("add", "remove", "list", "clear").sortAlphabetically().filterPrefix(var2[0]).stream();
      }

      if (var2.length == 2) {
         String var3 = var2[0].toLowerCase(Locale.ROOT);
         if (var3.equals("add")) {
            return new QLxnIOx8BzvFiNoC().append(this.UbpWkMQfnAN().toArray(new String[0])).filterPrefix(var2[1]).stream();
         }

         if (var3.equals("remove") || var3.equals("del") || var3.equals("delete")) {
            return new QLxnIOx8BzvFiNoC().append(XLOymh3OITXWHWZBBe.getFriendNames().toArray(new String[0])).filterPrefix(var2[1]).stream();
         }
      }

      return Stream.empty();
   }

   public int voQtZu(String var1) {
      try {
         return Integer.parseInt(var1);
      } catch (NumberFormatException var3) {
         return 1;
      }
   }

   public List<String> UbpWkMQfnAN() {
      ArrayList var1 = new ArrayList();
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.getNetworkHandler() != null) {
         for (PlayerListEntry var4 : var2.getNetworkHandler().getPlayerList()) {
            String var5 = var4.getProfile().name();
            if (!XLOymh3OITXWHWZBBe.isFriend(var5)) {
               var1.add(var5);
            }
         }
      }

      return var1;
   }

   @Override
   public void execute(String var1, String[] var2) {
      PSLKbkgElrVvTGa var3 = PSLKbkgElrVvTGa.getInstance();
      String var4 = var2.length > 0 ? var2[0].toLowerCase(Locale.ROOT) : "list";
      switch (var4) {
         case "add":
            if (var2.length < 2) {
               this.logDirect("Usage: friend add <name>", Formatting.RED);
               return;
            }

            if (XLOymh3OITXWHWZBBe.isFriend(var2[1])) {
               this.logDirect(var2[1] + " is already friend.", Formatting.RED);
               return;
            }

            XLOymh3OITXWHWZBBe.addFriendAndSave(var2[1]);
            this.logDirect(var2[1] + " added to friends.", Formatting.GREEN);
            break;
         case "remove":
         case "del":
         case "delete":
            if (var2.length < 2) {
               this.logDirect("Usage: friend remove <name>", Formatting.RED);
               return;
            }

            XLOymh3OITXWHWZBBe.removeFriendAndSave(var2[1]);
            this.logDirect(var2[1] + " removed from friends.", Formatting.GREEN);
            break;
         case "clear":
            int var10 = XLOymh3OITXWHWZBBe.size();
            XLOymh3OITXWHWZBBe.clearAndSave();
            this.logDirect("Friend list cleared. Removed: " + var10, Formatting.GREEN);
            break;
         case "list":
            List var7 = XLOymh3OITXWHWZBBe.getFriendNames();
            if (var7.isEmpty()) {
               this.logDirect("Friend list is empty.", Formatting.RED);
               return;
            }

            int var8 = var2.length > 1 ? this.voQtZu(var2[1]) : 1;
            a8zuZnQyq4 var9 = new a8zuZnQyq4(var7);
            var9.setPage(var8);
            var9.display(
               () -> {
                  this.logDirectRaw(Text.literal(NJnf0BPmZFmE1.getLine()));
                  this.logDirect("Friends (" + var7.size() + ")");
               },
               var1x -> Text.literal("  В§aв—Џ В§f" + var1x)
                  .styled(
                     var2x -> var2x.withHoverEvent(new ShowText(Text.literal("Click to remove " + var1x)))
                        .withClickEvent(new RunCommand(var3.getPrefix() + "friend remove " + var1x))
                  ),
               var3.getPrefix() + var1 + " list"
            );
            break;
         default:
            this.logDirect("Usage: friend add/remove/list/clear");
      }
   }

   @Override
   public List<String> getLongDesc() {
      return Arrays.asList(
         "Manages friend list.",
         "Usage:",
         "> friend add <name>",
         "> friend remove <name>",
         "> friend list",
         "> friend clear"
      );
   }
}
