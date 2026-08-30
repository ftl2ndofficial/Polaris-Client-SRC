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
import net.minecraft.client.MinecraftClient;

@Ml5nP
@VaQXV
@esYAbDw
public final class bOk8Dc9G7scxi extends kmuTHKFfuPhF {
   public bOk8Dc9G7scxi() {
      super("ai", "AI rotation train / learn / run / lab");
      if (SEM94wVxyfftRmvERT.getInstance() != null && SEM94wVxyfftRmvERT.getInstance().getEventBus() != null) {
         SEM94wVxyfftRmvERT.getInstance().getEventBus().register(this);
      }
   }

   @Override
   public Stream<String> tabComplete(String var1, String[] var2) {
      if (var2.length == 1) {
         return Stream.of("train", "learn", "run", "stop", "log", "lab", "profile", "list").filter(var1x -> var1x.startsWith(var1));
      }

      if (var2.length == 2) {
         String var3 = var2[0].toLowerCase(Locale.ROOT);
         if (var3.equals("profile") || var3.equals("run") || var3.equals("train") || var3.equals("learn")) {
            String var4 = var2[1].toLowerCase(Locale.ROOT);
            return AaIaeWV9fwmjabWI.resolve27().stream().filter(var1x -> var1x.toLowerCase(Locale.ROOT).startsWith(var4));
         }
      }

      return Stream.empty();
   }

   public void HWpCkrLm4FZ() {
      AuraModule var1 = AuraModule.getInstance();
      if (var1 == null) {
         this.logDirect("Aura недоступна.", Formatting.RED);
         AaIaeWV9fwmjabWI.resolve2();
      } else if (!var1.mode.getModes().contains("AI")) {
         this.logDirect(
            "Режим AI сейчас отключён в Aura — включать нечего.",
            Formatting.RED
         );
      } else {
         var1.mode.setValue("AI");
         if (!var1.isEnabled()) {
            var1.setEnabled(true);
         }
      }
   }

   @F2Bz9ynN4nZas
   public void KDTPxjl(FKPigiXjLUwOf0 var1) {
      AaIaeWV9fwmjabWI.invoke2();
   }

   @Override
   public List<String> getLongDesc() {
      return Arrays.asList(
         "AI rotation recorder / trainer / lab.",
         "Usage:",
         "> ai train [profile]",
         "> ai learn [profile]",
         "> ai run [profile]",
         "> ai stop",
         "> ai lab",
         "> ai profile <name|new|delete>",
         "> ai list",
         "> ai log"
      );
   }

   @Override
   public void execute(String var1, String[] var2) {
      if (var2.length == 0) {
         this.logDirect("Usage: .ai <train|learn|run|stop|log|lab|profile|list>", Formatting.RED);
         this.logDirect(".ai profile new [name] | .ai profile delete [name]", Formatting.GRAY);
      } else {
         String var3 = var2[0].toLowerCase(Locale.ROOT);
         if (var2.length >= 2 && (var3.equals("train") || var3.equals("learn") || var3.equals("run") || var3.equals("profile"))) {
            this.logDirect(AaIaeWV9fwmjabWI.resolve26(var2[1]));
         }
         String var4 = switch (var3) {
            case "train" -> AaIaeWV9fwmjabWI.resolve();
            case "learn" -> AaIaeWV9fwmjabWI.resolve4();
            case "run" -> {
               String var8 = AaIaeWV9fwmjabWI.resolve3();
               this.HWpCkrLm4FZ();
               yield var8;
            }
            case "stop" -> AaIaeWV9fwmjabWI.resolve2();
            case "profile" -> var2.length >= 2 && var2[1].equalsIgnoreCase("new")
               ? (var2.length >= 3 ? AaIaeWV9fwmjabWI.createProfile(var2[2]) : AaIaeWV9fwmjabWI.createNextProfile())
               : (
                  var2.length >= 2 && var2[1].equalsIgnoreCase("delete")
                     ? (var2.length >= 3 ? AaIaeWV9fwmjabWI.deleteProfile(var2[2]) : AaIaeWV9fwmjabWI.deleteProfile(AaIaeWV9fwmjabWI.getDefaultValue()))
                     : (
                        var2.length >= 2
                           ? AaIaeWV9fwmjabWI.resolve26(var2[1])
                           : "Active profile: " + AaIaeWV9fwmjabWI.getDefaultValue() + " | .ai profile new [name]"
                     )
               );
            case "list" -> AaIaeWV9fwmjabWI.resolve28();
            case "log" -> "AI log: " + AaIaeWV9fwmjabWI.resolve10().toAbsolutePath();
            case "lab" -> {
               MinecraftClient var7 = MinecraftClient.getInstance();
               if (var7 != null) {
                  var7.setScreen(new ClickGuiScreen());
               }

               yield "AI Lab открыт.";
            }
            default -> "Usage: .ai <train|learn|run|stop|log|lab|profile|list>";
         };
         this.logDirect(var4);
      }
   }

   @F2Bz9ynN4nZas
   public void vwRVbfAn(yWEoGzoRQFHKL5 var1) {
      if (var1 != null && var1.getTarget() != null) {
         AaIaeWV9fwmjabWI.invoke(var1.getTarget());
      }
   }
}
