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
import java.util.Locale;
import java.util.stream.Stream;
import net.minecraft.util.Formatting;

@Ml5nP
@VaQXV
@dtp3NYrM8Z
public final class FpZjOZYSYaE extends kmuTHKFfuPhF {
   public FpZjOZYSYaE() {
      super("macro", "Manage macros");
   }

   @Override
   public List<String> getLongDesc() {
      return Arrays.asList(
         "Manages macros.",
         "Usage:",
         "> macro add <key> <name> <message>",
         "> macro remove <name>",
         "> macro list",
         "> macro clear"
      );
   }

   @Override
   public Stream<String> tabComplete(String var1, String[] var2) {
      if (var2.length == 1) {
         return new QLxnIOx8BzvFiNoC().append("add", "remove", "list", "clear").sortAlphabetically().filterPrefix(var2[0]).stream();
      } else if (var2.length == 2 && var2[0].equalsIgnoreCase("add")) {
         return new QLxnIOx8BzvFiNoC().append(FiO0qgmUD4znCoMZWJ.getAllKeyNames()).filterPrefix(var2[1]).stream();
      } else {
         return var2.length == 2 && var2[0].equalsIgnoreCase("remove")
            ? new QLxnIOx8BzvFiNoC().append(fcLUqpdLHrpdXf.getInstance().getMacroNames().toArray(new String[0])).filterPrefix(var2[1]).stream()
            : Stream.empty();
      }
   }

   @Override
   public void execute(String var1, String[] var2) {
      fcLUqpdLHrpdXf var3 = fcLUqpdLHrpdXf.getInstance();
      String var4 = var2.length > 0 ? var2[0].toLowerCase(Locale.ROOT) : "list";
      switch (var4) {
         case "add":
            if (var2.length < 4) {
               this.logDirect("Usage: macro add <key> <name> <message>", Formatting.RED);
               return;
            }

            int var11 = FiO0qgmUD4znCoMZWJ.getKeyCode(var2[1]);
            if (var11 < 0) {
               this.logDirect("Unknown key: " + var2[1], Formatting.RED);
               return;
            }

            String var12 = var2[2];
            String var9 = String.join(" ", Arrays.copyOfRange(var2, 3, var2.length));
            var3.addMacroAndSave(var12, var9, var11);
            this.logDirect("Macro " + var12 + " added.", Formatting.GREEN);
            break;
         case "remove":
         case "del":
         case "delete":
            if (var2.length < 2) {
               this.logDirect("Usage: macro remove <name>", Formatting.RED);
               return;
            }

            var3.deleteMacroAndSave(var2[1]);
            this.logDirect("Macro " + var2[1] + " removed.", Formatting.GREEN);
            break;
         case "clear":
            int var10 = var3.size();
            var3.clearListAndSave();
            this.logDirect("Macros cleared. Removed: " + var10, Formatting.GREEN);
            break;
         case "list":
            if (var3.getMacroList().isEmpty()) {
               this.logDirect("Macro list is empty.", Formatting.RED);
               return;
            }

            for (szrkPVr1dDpwwb var8 : var3.getMacroList()) {
               this.logDirect("В§f" + var8.name() + " В§8[" + FiO0qgmUD4znCoMZWJ.getKeyName(var8.key()) + "] В§7" + var8.message());
            }
            break;
         default:
            this.logDirect("Usage: macro add/remove/list/clear");
      }
   }
}
