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
import java.util.stream.Stream;
import net.minecraft.util.Formatting;
import net.minecraft.text.Text;
import net.minecraft.text.MutableText;

@SRt3sbY
@esYAbDw
@nGBvL
public abstract class kmuTHKFfuPhF {
   public final String description;
   public final String name;
   public final List<String> aliases;

   public kmuTHKFfuPhF(String var1, String var2, String... var3) {
      this.name = var1;
      this.description = var2 == null ? "" : var2;
      this.aliases = Arrays.asList(var3 == null ? new String[0] : var3);
   }

   public List<String> getLongDesc() {
      return Arrays.asList(this.description, "", "Usage:", "> " + this.name + " - " + this.description);
   }

   public abstract void execute(String var1, String[] var2);

   public boolean hiddenFromHelp() {
      return false;
   }

   public boolean matches(String var1) {
      return this.name.equalsIgnoreCase(var1) || this.aliases.stream().anyMatch(var1x -> var1x.equalsIgnoreCase(var1));
   }

   public List<String> getAliases() {
      return this.aliases;
   }

   public String getName() {
      return this.name;
   }

   public void logDirect(MutableText var1) {
      vgyNmWZgGeCBq.brandmessage(var1);
   }

   public String getDescription() {
      return this.description;
   }

   public void logDirect(String var1, Formatting var2) {
      PSLKbkgElrVvTGa var3 = PSLKbkgElrVvTGa.getInstance();
      if (var3 == null) {
         vgyNmWZgGeCBq.brandmessage(var1);
      } else {
         if (var2 == Formatting.RED) {
            var3.sendError(var1);
         } else if (var2 == Formatting.GREEN) {
            var3.sendSuccess(var1);
         } else {
            var3.sendMessage(var1);
         }
      }
   }

   public void logDirect(Text var1) {
      vgyNmWZgGeCBq.brandmessage(var1);
   }

   public Stream<String> tabComplete(String var1, String[] var2) {
      return Stream.empty();
   }

   public void logDirectRaw(Text var1) {
      PSLKbkgElrVvTGa.getInstance().sendRaw(var1);
   }

   public void logDirectRaw(MutableText var1) {
      PSLKbkgElrVvTGa.getInstance().sendRaw(var1);
   }

   public List<String> getAllNames() {
      ArrayList var1 = new ArrayList();
      var1.add(this.name);
      var1.addAll(this.aliases);
      return var1;
   }

   public void logDirect(String var1) {
      vgyNmWZgGeCBq.brandmessage(var1);
   }

   public String getShortDesc() {
      return this.description;
   }
}
