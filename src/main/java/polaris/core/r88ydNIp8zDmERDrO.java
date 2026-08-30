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
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.minecraft.util.Formatting;

@dtp3NYrM8Z
@esYAbDw
@VaQXV
public final class r88ydNIp8zDmERDrO extends kmuTHKFfuPhF {
   public r88ydNIp8zDmERDrO() {
      super("bind", "Manage module binds", "b");
   }

   public void D4rRaRLXwJ7f() {
      SEM94wVxyfftRmvERT var1 = SEM94wVxyfftRmvERT.getInstance();
      if (var1 != null && var1.getConfigManager() != null) {
         var1.getConfigManager().saveAll();
      }
   }

   @Override
   public Stream<String> tabComplete(String var1, String[] var2) {
      uwxDcxudgh var3 = SEM94wVxyfftRmvERT.getModules();
      if (var2.length == 1) {
         return new QLxnIOx8BzvFiNoC().append("set", "remove", "list", "clear").sortAlphabetically().filterPrefix(var2[0]).stream();
      } else if (var3 == null) {
         return Stream.empty();
      } else if (var2.length != 2 || !var2[0].equalsIgnoreCase("set") && !var2[0].equalsIgnoreCase("remove")) {
         return var2.length == 3 && var2[0].equalsIgnoreCase("set")
            ? new QLxnIOx8BzvFiNoC().append(FiO0qgmUD4znCoMZWJ.getAllKeyNames()).filterPrefix(var2[2]).stream()
            : Stream.empty();
      } else {
         return new QLxnIOx8BzvFiNoC()
            .append(var3.getModules().stream().map(Module::getName).toArray(String[]::new))
            .filterPrefix(var2[1])
            .stream();
      }
   }

   @Override
   public List<String> getLongDesc() {
      return Arrays.asList(
         "Manages module key binds.",
         "Usage:",
         "> bind set <module> <key>",
         "> bind remove <module>",
         "> bind list",
         "> bind clear"
      );
   }

   public void iBATtB(uwxDcxudgh var1, String[] var2) {
      if (var2.length < 2) {
         this.logDirect("Usage: bind remove <module>", Formatting.RED);
      } else {
         Module var3 = this.T4QKz6L(var1, var2[1]);
         if (var3 == null) {
            this.logDirect("Module not found: " + var2[1], Formatting.RED);
         } else {
            var3.setBind(BGQxgKlDWAZ9mTia.NONE);
            this.D4rRaRLXwJ7f();
            this.logDirect(var3.getName() + " bind removed.", Formatting.GREEN);
         }
      }
   }

   public void Cv2owDN(uwxDcxudgh var1, String[] var2) {
      if (var2.length < 3) {
         this.logDirect("Usage: bind set <module> <key>", Formatting.RED);
      } else {
         Module var3 = this.T4QKz6L(var1, var2[1]);
         if (var3 == null) {
            this.logDirect("Module not found: " + var2[1], Formatting.RED);
         } else {
            int var4 = FiO0qgmUD4znCoMZWJ.getKeyCode(var2[2]);
            if (var4 != -1 && var4 >= 0) {
               var3.setBind(this.Wk414H09NuR(var2[2]) ? BGQxgKlDWAZ9mTia.mouse(var4) : BGQxgKlDWAZ9mTia.keyboard(var4));
               this.D4rRaRLXwJ7f();
               this.logDirect(var3.getName() + " bound to " + var3.getBind().getDisplayName(), Formatting.GREEN);
            } else {
               this.logDirect("Unknown key: " + var2[2], Formatting.RED);
            }
         }
      }
   }

   public Module T4QKz6L(uwxDcxudgh var1, String var2) {
      return var1.getByName(var2).orElse(null);
   }

   public void rYVu8AE(uwxDcxudgh var1) {
      List var2 = var1.getModules()
         .stream()
         .filter(var0 -> var0.getBind().isBound())
         .sorted(Comparator.comparing(Module::getName, String.CASE_INSENSITIVE_ORDER))
         .toList();
      if (var2.isEmpty()) {
         this.logDirect("No module binds.", Formatting.RED);
      } else {
         for (Module var4 : (List<Module>) (Object) var2) {
            this.logDirect(var4.getName() + " -> " + var4.getBind().getDisplayName());
         }
      }
   }

   @Override
   public void execute(String var1, String[] var2) {
      uwxDcxudgh var3 = SEM94wVxyfftRmvERT.getModules();
      if (var3 == null) {
         this.logDirect("Module manager is unavailable.", Formatting.RED);
      } else {
         String var4 = var2.length > 0 ? var2[0].toLowerCase(Locale.ROOT) : "list";
         switch (var4) {
            case "set":
            case "add":
               this.Cv2owDN(var3, var2);
               break;
            case "remove":
            case "del":
            case "delete":
               this.iBATtB(var3, var2);
               break;
            case "clear":
               this.XZKIjpLJwzFb(var3);
               break;
            case "list":
               this.rYVu8AE(var3);
               break;
            default:
               this.logDirect(
                  "Usage: bind set <module> <key> | bind remove <module> | bind list | bind clear"
               );
         }
      }
   }

   public boolean Wk414H09NuR(String var1) {
      String var2 = var1 == null ? "" : var1.trim().toUpperCase(Locale.ROOT);
      return var2.startsWith("MOUSE")
         || var2.matches("M\\d+")
         || var2.equals("LMB")
         || var2.equals("RMB")
         || var2.equals("MMB");
   }

   public void XZKIjpLJwzFb(uwxDcxudgh var1) {
      for (Module var3 : var1.getModules()) {
         var3.setBind(BGQxgKlDWAZ9mTia.NONE);
      }

      this.D4rRaRLXwJ7f();
      this.logDirect("All binds removed.", Formatting.GREEN);
   }
}
