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


import net.minecraft.client.MinecraftClient;

@nGBvL
@esYAbDw
@dtp3NYrM8Z
public class lnQpg1K5UPfqnpBpa {
   public String address;
   public int protocol;

   public lnQpg1K5UPfqnpBpa(String address, int protocol) {
      this.address = address;
      this.protocol = protocol;
   }
   public lnQpg1K5UPfqnpBpa() {}

   public String address() { return this.address; }
   public int protocol() { return this.protocol; }

   public static lnQpg1K5UPfqnpBpa of(MinecraftClient var0) {
      return var0 != null && var0.getNetworkHandler() != null && var0.getNetworkHandler().getServerInfo() != null
         ? new lnQpg1K5UPfqnpBpa(var0.getNetworkHandler().getServerInfo().address, var0.getNetworkHandler().getServerInfo().protocolVersion)
         : new lnQpg1K5UPfqnpBpa("", 0);
   }
}
