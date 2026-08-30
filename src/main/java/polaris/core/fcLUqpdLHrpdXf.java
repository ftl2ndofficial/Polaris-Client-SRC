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


import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import net.minecraft.client.MinecraftClient;

@VaQXV
@esYAbDw
@Ml5nP
@SRt3sbY
public final class fcLUqpdLHrpdXf {
   public static final fcLUqpdLHrpdXf INSTANCE = new fcLUqpdLHrpdXf();
   public final List<szrkPVr1dDpwwb> macroList = new ArrayList<>();
   public final MinecraftClient mc = MinecraftClient.getInstance();

   public fcLUqpdLHrpdXf() {
   }

   public List<String> getMacroNames() {
      return this.macroList.stream().map(szrkPVr1dDpwwb::name).collect(Collectors.toList());
   }

   public static fcLUqpdLHrpdXf getInstance() {
      return INSTANCE;
   }

   public void deleteMacro(String var1) {
      this.macroList.removeIf(var1x -> var1x.name().equalsIgnoreCase(var1));
   }

   public void deleteMacroAndSave(String var1) {
      this.deleteMacro(var1);
      this.save();
   }

   public void addMacro(String var1, String var2, int var3) {
      this.macroList.add(new szrkPVr1dDpwwb(var1, var2, var3));
   }

   public void setMacros(List<szrkPVr1dDpwwb> var1) {
      this.macroList.clear();
      if (var1 != null) {
         this.macroList.addAll(var1);
      }
   }

   public void save() {
      JsonObject var1 = new JsonObject();
      JsonArray var2 = new JsonArray();

      for (szrkPVr1dDpwwb var4 : this.macroList) {
         JsonObject var5 = new JsonObject();
         var5.addProperty("name", var4.name());
         var5.addProperty("message", var4.message());
         var5.addProperty("key", var4.key());
         var2.add(var5);
      }

      var1.add("macros", var2);
      bCg3TgNobM5lczCU.write("macros.cataclysm", var1);
   }

   public boolean hasMacro(String var1) {
      return this.macroList.stream().anyMatch(var1x -> var1x.name().equalsIgnoreCase(var1));
   }

   public void addMacroAndSave(String var1, String var2, int var3) {
      this.addMacro(var1, var2, var3);
      this.save();
   }

   public void clearListAndSave() {
      this.clearList();
      this.save();
   }

   @F2Bz9ynN4nZas
   public void iBi1gvjpoHY(KeyEvent var1) {
      if (this.mc.player != null && this.mc.currentScreen == null && var1.action() == 1) {
         this.macroList.stream().filter(var1x -> var1x.key() == var1.key()).findFirst().ifPresent(var1x -> {
            String var2 = var1x.message();
            if (var2.startsWith("/")) {
               this.mc.player.networkHandler.sendChatCommand(var2.substring(1));
            } else {
               this.mc.player.networkHandler.sendChatMessage(var2);
            }
         });
      }
   }

   public List<szrkPVr1dDpwwb> getMacroList() {
      return this.macroList;
   }

   public void clearList() {
      this.macroList.clear();
   }

   public void load() {
      this.macroList.clear();
      JsonObject var1 = bCg3TgNobM5lczCU.readObject("macros.cataclysm");

      for (JsonElement var4 : var1.has("macros") && var1.get("macros").isJsonArray() ? var1.getAsJsonArray("macros") : new JsonArray()) {
         if (var4.isJsonObject()) {
            JsonObject var5 = var4.getAsJsonObject();
            String var6 = var5.has("name") ? var5.get("name").getAsString() : "";
            String var7 = var5.has("message") ? var5.get("message").getAsString() : "";
            int var8 = var5.has("key") ? var5.get("key").getAsInt() : -1;
            if (!var6.isBlank() && !var7.isBlank()) {
               this.macroList.add(new szrkPVr1dDpwwb(var6, var7, var8));
            }
         }
      }
   }

   public int size() {
      return this.macroList.size();
   }

   public Optional<szrkPVr1dDpwwb> getMacro(String var1) {
      return this.macroList.stream().filter(var1x -> var1x.name().equalsIgnoreCase(var1)).findFirst();
   }
}
