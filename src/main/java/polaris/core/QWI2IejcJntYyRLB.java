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

@VaQXV
public class QWI2IejcJntYyRLB {
   public Packet<?> packet;
   public long sendAtMs;

   public QWI2IejcJntYyRLB(Packet<?> packet, long sendAtMs) {
      this.packet = packet;
      this.sendAtMs = sendAtMs;
   }
   public QWI2IejcJntYyRLB() {}

   public Packet<?> packet() { return this.packet; }
   public long sendAtMs() { return this.sendAtMs; }

}
