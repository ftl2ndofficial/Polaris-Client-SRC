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
import java.util.stream.Stream;
import net.minecraft.util.Formatting;

@VaQXV
@esYAbDw
@nGBvL
public final class mseFe9Mq3Q extends kmuTHKFfuPhF {
   public mseFe9Mq3Q() {
      super("prefix", "Changes command prefix");
   }

   @Override
   public Stream<String> tabComplete(String var1, String[] var2) {
      if (var2.length == 1) {
         return Stream.of("set").filter(var1x -> var1x.startsWith(var2[0].toLowerCase()));
      } else {
         return var2.length == 2 && var2[0].equalsIgnoreCase("set")
            ? Stream.of(".", "!", "$", "#", "-", "/").filter(var1x -> var1x.startsWith(var2[1]))
            : Stream.empty();
      }
   }

   @Override
   public void execute(String var1, String[] var2) {
      PSLKbkgElrVvTGa var3 = PSLKbkgElrVvTGa.getInstance();
      if (var2.length == 0) {
         this.logDirect("Current prefix: " + var3.getPrefix());
         this.logDirect("Usage: prefix set <symbol>");
      } else if (var2[0].equalsIgnoreCase("set") && var2.length >= 2) {
         String var4 = var2[1];
         if (var4.length() <= 3 && !var4.contains(" ")) {
            var3.setPrefix(var4);
            this.logDirect("Prefix changed to: " + var4, Formatting.GREEN);
         } else {
            this.logDirect("Prefix must be 1-3 chars without spaces.", Formatting.RED);
         }
      } else {
         this.logDirect("Usage: prefix set <symbol>", Formatting.RED);
      }
   }

   @Override
   public List<String> getLongDesc() {
      return Arrays.asList(
         "Changes command prefix.",
         "Usage:",
         "> prefix",
         "> prefix set <symbol>"
      );
   }
}
