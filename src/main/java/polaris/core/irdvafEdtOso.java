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

@nGBvL
public final class irdvafEdtOso extends kmuTHKFfuPhF {
   public irdvafEdtOso() {
      super("cosmeticsync", "Configure cosmetics/emote sync server", "csync", "sync");
   }

   @Override
   public List<String> getLongDesc() {
      return Arrays.asList(
         "Configure the cosmetics/emote sync WebSocket.",
         "Examples:",
         "> .cosmeticsync url wss://your-host/ws",
         "> .cosmeticsync on",
         "> .cosmeticsync status"
      );
   }

   @Override
   public void execute(String var1, String[] var2) {
      xgK7SwyJrQdNAgg.load();
      if (var2.length == 0) {
         this.logDirect(
            "Sync URL: " + (xgK7SwyJrQdNAgg.url().isEmpty() ? "(not set)" : xgK7SwyJrQdNAgg.url()), Formatting.GRAY
         );
         this.logDirect("Enabled: " + xgK7SwyJrQdNAgg.enabled(), Formatting.GRAY);
         this.logDirect("Usage: ." + var1 + " <url|token|on|off|status|push> ...", Formatting.DARK_GRAY);
      } else {
         String var3 = var2[0].toLowerCase();
         if (var3.equals("status")) {
            QeipTjZrSyZkVF var5 = QeipTjZrSyZkVF.getInstance();
            this.logDirect(
               "URL: " + (xgK7SwyJrQdNAgg.url().isEmpty() ? "(empty)" : xgK7SwyJrQdNAgg.url()), Formatting.WHITE
            );
            this.logDirect("WS: " + xgK7SwyJrQdNAgg.resolveWsUrl(), Formatting.GRAY);
            this.logDirect("Enabled: " + xgK7SwyJrQdNAgg.enabled(), Formatting.GRAY);
            this.logDirect("Status: " + var5.status() + (var5.isReady() ? " (ready)" : ""), Formatting.AQUA);
            this.logDirect(
               "ServerId: " + (var5.connectedRoom().isEmpty() ? "(none)" : var5.connectedRoom()), Formatting.GRAY
            );
            this.logDirect("Peers cached: " + var5.peerCount(), Formatting.GRAY);
         } else if (var3.equals("reconnect")) {
            QeipTjZrSyZkVF.getInstance().disconnect();
            xgK7SwyJrQdNAgg.setEnabled(true);
            this.logDirect("Reconnecting cosmetic sync...", Formatting.GREEN);
         } else if (var3.equals("on") || var3.equals("enable")) {
            xgK7SwyJrQdNAgg.setEnabled(true);
            this.logDirect("Cosmetic sync enabled.", Formatting.GREEN);
         } else if (var3.equals("off") || var3.equals("disable")) {
            xgK7SwyJrQdNAgg.setEnabled(false);
            QeipTjZrSyZkVF.getInstance().disconnect();
            this.logDirect("Cosmetic sync disabled.", Formatting.YELLOW);
         } else if (var3.equals("push")) {
            QeipTjZrSyZkVF.getInstance().publishEquippedNow();
            this.logDirect("Pushed local cosmetics to sync server.", Formatting.GREEN);
         } else if (var3.equals("url") && var2.length >= 2) {
            String var4 = String.join(" ", Arrays.copyOfRange(var2, 1, var2.length)).trim();
            xgK7SwyJrQdNAgg.setUrl(var4);
            QeipTjZrSyZkVF.getInstance().disconnect();
            this.logDirect("Sync URL set to: " + xgK7SwyJrQdNAgg.resolveWsUrl(), Formatting.GREEN);
         } else if (var3.equals("token") && var2.length >= 2) {
            xgK7SwyJrQdNAgg.setToken(var2[1].trim());
            QeipTjZrSyZkVF.getInstance().disconnect();
            this.logDirect("Sync token updated.", Formatting.GREEN);
         } else if (!var3.startsWith("ws://") && !var3.startsWith("wss://") && !var3.startsWith("http://") && !var3.startsWith("https://")) {
            this.logDirect("Unknown args. Try ." + var1 + " status", Formatting.RED);
         } else {
            xgK7SwyJrQdNAgg.setUrl(String.join(" ", var2).trim());
            QeipTjZrSyZkVF.getInstance().disconnect();
            this.logDirect("Sync URL set to: " + xgK7SwyJrQdNAgg.resolveWsUrl(), Formatting.GREEN);
         }
      }
   }

   @Override
   public Stream<String> tabComplete(String var1, String[] var2) {
      QLxnIOx8BzvFiNoC var3 = new QLxnIOx8BzvFiNoC();
      return var2.length == 1 ? var3.append("url", "token", "on", "off", "status", "push", "reconnect").filterPrefix(var2[0]).stream() : Stream.empty();
   }
}
