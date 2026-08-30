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


import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Stream;
import net.minecraft.util.Formatting;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;

@esYAbDw
@SRt3sbY
public final class PSLKbkgElrVvTGa {
   public String prefix;
   public static PSLKbkgElrVvTGa instance;
   public final List<kmuTHKFfuPhF> commands = new CopyOnWriteArrayList<>();

   public PSLKbkgElrVvTGa() {
      this.prefix = ".";
      instance = this;
   }

   public void sendError(String var1) {
      this.sendRaw(
         vgyNmWZgGeCBq.brandmessage()
            .copy()
            .append(Text.literal(" -> ").formatted(Formatting.DARK_GRAY))
            .append(Text.literal(var1).formatted(Formatting.RED))
      );
   }

   @F2Bz9ynN4nZas
   public void wluN2Napj(ADXxWUHVlA5n var1) {
      String var2 = var1.getMessage();
      if (var2.startsWith(this.prefix)) {
         var1.cancel();
         String var3 = var2.substring(this.prefix.length());
         if (var3.trim().isEmpty()) {
            this.execute("help");
         } else {
            if (!this.execute(var3)) {
               this.sendError("Unknown command. Use " + this.prefix + "help.");
            }
         }
      }
   }

   public Stream<String> tabComplete(String var1) {
      if (var1 == null) {
         var1 = "";
      }

      String[] var2 = var1.split("\\s+", -1);
      if (var2.length <= 1) {
         String var4 = var2.length == 0 ? "" : var2[0].toLowerCase();
         return this.vKRUH3V5NVS(var4);
      } else {
         kmuTHKFfuPhF var3 = this.getCommand(var2[0]);
         return var3 != null ? var3.tabComplete(var2[0], Arrays.copyOfRange(var2, 1, var2.length)) : Stream.empty();
      }
   }

   public void registerCommand(kmuTHKFfuPhF var1) {
      this.commands.add(var1);
   }

   public void sendMessage(String var1) {
      vgyNmWZgGeCBq.brandmessage(var1);
   }

   public void sendRaw(Text var1) {
      if (MinecraftClient.getInstance().player != null) {
         MinecraftClient.getInstance().player.sendMessage(var1, false);
      }
   }

   public List<kmuTHKFfuPhF> getCommands() {
      return new ArrayList<>(this.commands);
   }

   public void setPrefix(String var1) {
      this.prefix = var1 != null && !var1.isBlank() ? var1 : ".";
      JsonObject var2 = new JsonObject();
      var2.addProperty("prefix", this.prefix);
      bCg3TgNobM5lczCU.write("prefix.polaris", var2);
   }

   public static PSLKbkgElrVvTGa getInstance() {
      return instance;
   }

   @F2Bz9ynN4nZas
   public void Fbuo1WVSgOna(OIgBDJJqasrZoZCmGD var1) {
      String var2 = var1.getPrefix();
      if (var2.startsWith(this.prefix)) {
         String var3 = var2.substring(this.prefix.length());
         Stream var4 = this.tabComplete(var3);
         String[] var5 = var3.split(" ", -1);
         if (var5.length <= 1) {
            var4 = var4.map(var1x -> this.prefix + var1x);
         }

         var1.setCompletions((String[])((List<?>)var4).toArray(new String[0]));
      }
   }

   public void sendSuccess(String var1) {
      this.sendRaw(
         vgyNmWZgGeCBq.brandmessage()
            .copy()
            .append(Text.literal(" -> ").formatted(Formatting.DARK_GRAY))
            .append(Text.literal(var1).formatted(Formatting.GREEN))
      );
   }

   public void init() {
      JsonObject var1 = bCg3TgNobM5lczCU.readObject("prefix.polaris");
      this.prefix = var1.has("prefix") ? var1.get("prefix").getAsString() : ".";
      this.registerCommand(new NJnf0BPmZFmE1());
      this.registerCommand(new O3tujZUJnU());
      this.registerCommand(new ykVIjIIIAR());
      this.registerCommand(new FpZjOZYSYaE());
      this.registerCommand(new r88ydNIp8zDmERDrO());
      this.registerCommand(new mseFe9Mq3Q());
      this.registerCommand(new lMQHfyHpceN());
      this.registerCommand(new baThNJOZSGGgotz());
      this.registerCommand(new RxT2XYzH0t());
      this.registerCommand(new bOk8Dc9G7scxi());
      this.registerCommand(new irdvafEdtOso());
   }

   public kmuTHKFfuPhF getCommand(String var1) {
      return this.commands.stream().filter(var1x -> var1x.matches(var1)).findFirst().orElse(null);
   }

   public boolean execute(String var1) {
      if (var1 != null && !var1.trim().isEmpty()) {
         String[] var2 = var1.trim().split("\\s+", 2);
         String var3 = var2[0];
         String[] var4 = var2.length > 1 ? var2[1].split("\\s+") : new String[0];
         kmuTHKFfuPhF var5 = this.getCommand(var3);
         if (var5 == null) {
            return false;
         }

         try {
            var5.execute(var3, var4);
            return true;
         } catch (Exception var7) {
            this.sendError("Command error: " + var7.getMessage());
            var7.printStackTrace();
            return true;
         }
      } else {
         return this.execute("help");
      }
   }

   public Stream<String> vKRUH3V5NVS(String var1) {
      LinkedHashSet var2 = new LinkedHashSet();

      for (kmuTHKFfuPhF var4 : this.commands) {
         if (var4.getName().toLowerCase().startsWith(var1)) {
            var2.add(var4.getName());
         }

         for (String var6 : var4.getAliases()) {
            if (var6.toLowerCase().startsWith(var1)) {
               var2.add(var6);
            }
         }
      }

      return var2.stream().sorted();
   }

   public String getPrefix() {
      return this.prefix;
   }
}
