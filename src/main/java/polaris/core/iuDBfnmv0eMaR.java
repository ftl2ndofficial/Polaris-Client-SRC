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


import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.minecraft.util.Formatting;

@nGBvL
public final class iuDBfnmv0eMaR extends kmuTHKFfuPhF {
   public iuDBfnmv0eMaR() {
      super("warden", "Manage AutoWarden anarchy list");
   }

   @Override
   public Stream<String> tabComplete(String var1, String[] var2) {
      return var2.length <= 1
         ? Stream.of("add", "remove", "list", "clear").filter(var1x -> var2.length == 0 || var1x.startsWith(var2[0].toLowerCase(Locale.ROOT)))
         : Stream.empty();
   }

   public static AutoWardenModule RDRt4nYc() {
      return SEM94wVxyfftRmvERT.getModules() == null ? null : SEM94wVxyfftRmvERT.getModules().getByType(AutoWardenModule.class).orElse(null);
   }

   @Override
   public void execute(String var1, String[] var2) {
      AutoWardenModule var3 = RDRt4nYc();
      if (var3 == null) {
         this.logDirect("Auto Warden не найден", Formatting.RED);
      } else {
         List var4 = var3.anarchies();
         String var5 = var2.length > 0 ? var2[0].toLowerCase(Locale.ROOT) : "";
         switch (var5) {
            case "add":
               if (var2.length < 2) {
                  this.logDirect(
                     "Использование: .warden add <анархия>", Formatting.RED
                  );
                  return;
               }

               int var9 = EuLLfOKBe(var2[1]);
               if (var9 < 1 || var9 > 999) {
                  this.logDirect(
                     "Анархия должна быть от 1 до 999.", Formatting.RED
                  );
                  return;
               }

               if (var4.contains(var9)) {
                  this.logDirect("Анархия " + var9 + " уже в списке.", Formatting.RED);
                  return;
               }

               if (var4.size() >= 10) {
                  this.logDirect(
                     "Можно добавить максимум 10 анархий.",
                     Formatting.RED
                  );
                  return;
               }

               var4.add(var9);
               this.logDirect("Анархия " + var9 + " добавлена.", Formatting.GREEN);
               break;
            case "remove":
               if (var2.length < 2) {
                  this.logDirect(
                     "Использование: .warden remove <анархия>", Formatting.RED
                  );
                  return;
               }

               int var8 = EuLLfOKBe(var2[1]);
               if (!var4.remove(Integer.valueOf(var8))) {
                  this.logDirect("Анархия " + var8 + " не найдена.", Formatting.RED);
                  return;
               }

               this.logDirect("Анархия " + var8 + " удалена.", Formatting.GREEN);
               break;
            case "list":
               if (var4.isEmpty()) {
                  this.logDirect("Список анархий пуст.", Formatting.RED);
                  return;
               }

               this.logDirect("Анархии (" + var4.size() + "): " + var4);
               break;
            case "clear":
               var4.clear();
               this.logDirect("Список анархий очищен.", Formatting.GREEN);
               break;
            default:
               this.logDirect("Использование: .warden <add|remove|list|clear>");
         }
      }
   }

   public static int EuLLfOKBe(String var0) {
      try {
         return Integer.parseInt(var0);
      } catch (NumberFormatException var2) {
         return -1;
      }
   }
}
