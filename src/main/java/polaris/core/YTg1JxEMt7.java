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


import net.minecraft.network.packet.Packet;

@dtp3NYrM8Z
public final class YTg1JxEMt7 extends gFrlt9SkbfghUUHL {
   public final Packet<?> packet;
   public final IJRgWprUjuLb4 type;

   public YTg1JxEMt7(IJRgWprUjuLb4 var1, Packet<?> var2) {
      this.type = var1;
      this.packet = var2;
   }

   public boolean isReceive() {
      return this.type == IJRgWprUjuLb4.RECEIVE;
   }

   public Packet<?> getPacket() {
      return this.packet;
   }

   public IJRgWprUjuLb4 getType() {
      return this.type;
   }

   public boolean isSend() {
      return this.type == IJRgWprUjuLb4.SEND;
   }
}
