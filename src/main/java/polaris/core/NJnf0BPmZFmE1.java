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
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.util.Formatting;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import net.minecraft.text.ClickEvent.RunCommand;
import net.minecraft.text.HoverEvent.ShowText;

@Ml5nP
@esYAbDw
@dtp3NYrM8Z
public final class NJnf0BPmZFmE1 extends kmuTHKFfuPhF {
   public NJnf0BPmZFmE1() {
      super("help", "Shows available commands");
   }

   @Override
   public List<String> getLongDesc() {
      return Arrays.asList(
         "Shows command help.",
         "Usage:",
         "> help",
         "> help <command>"
      );
   }

   public static String getLine() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      int var1 = var0 != null && var0.textRenderer != null
         ? Math.max(18, Math.min(80, var0.getWindow().getScaledWidth() / Math.max(4, var0.textRenderer.getWidth("-")) / 3))
         : 24;
      return "В§8В§m" + "-".repeat(var1);
   }

   public boolean rULfq8(String var1) {
      try {
         Integer.parseInt(var1);
         return true;
      } catch (NumberFormatException var3) {
         return false;
      }
   }

   @Override
   public Stream<String> tabComplete(String var1, String[] var2) {
      return var2.length == 1 ? new QLxnIOx8BzvFiNoC().filterPrefix(var2[0]).addCommands(PSLKbkgElrVvTGa.getInstance()).stream() : Stream.empty();
   }

   @Override
   public void execute(String var1, String[] var2) {
      PSLKbkgElrVvTGa var3 = PSLKbkgElrVvTGa.getInstance();
      if (var2.length != 0 && !this.rULfq8(var2[0])) {
         kmuTHKFfuPhF var7 = var3.getCommand(var2[0]);
         if (var7 == null) {
            this.logDirect("Command '" + var2[0] + "' not found.", Formatting.RED);
         } else {
            this.logDirectRaw(Text.literal(getLine()));
            this.logDirect(var7.getName().toUpperCase());
            this.logDirectRaw(Text.literal(getLine()));

            for (String var9 : var7.getLongDesc()) {
               if (!var9.isEmpty()) {
                  this.logDirect(var9);
               }
            }

            this.logDirectRaw(Text.literal(getLine()));
         }
      } else {
         int var4 = var2.length > 0 && this.rULfq8(var2[0]) ? Integer.parseInt(var2[0]) : 1;
         List var5 = var3.getCommands().stream().filter(var0 -> !var0.hiddenFromHelp()).collect(Collectors.toList());
         a8zuZnQyq4 var6 = new a8zuZnQyq4(var5);
         var6.setPage(var4);
         var6.display(
            () -> {
               this.logDirectRaw(Text.literal(getLine()));
               this.logDirect("Available commands");
               this.logDirectRaw(Text.literal(getLine()));
            },
            var2x -> {
               String var3x = var3.getPrefix() + ((kmuTHKFfuPhF)var2x).getName();
               MutableText var4x = Text.literal(var3x)
                  .formatted(Formatting.WHITE)
                  .append(Text.literal("\n" + ((kmuTHKFfuPhF)var2x).getShortDesc()).formatted(Formatting.GRAY));
               return Text.literal(var3x)
                  .formatted(Formatting.WHITE)
                  .append(Text.literal(" - " + ((kmuTHKFfuPhF)var2x).getShortDesc()).formatted(Formatting.GRAY))
                  .styled(
                     var4xx -> var4xx.withHoverEvent(new ShowText(var4x)).withClickEvent(new RunCommand(var3.getPrefix() + var1 + " " + ((kmuTHKFfuPhF)var2x).getName()))
                  );
            },
            var3.getPrefix() + var1
         );
      }
   }
}
