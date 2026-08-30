package polaris.module.player;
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


import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.KeepAliveC2SPacket;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;

@esYAbDw
@nGBvL
@VaQXV
public final class FakePingModule extends Module {
   private final StringSetting pingDelay = this.register(
      new StringSetting(
         "Ping Delay",
         "Delays keep alive packets sent back to the server.",
         1000.0,
         0.0,
         10000.0,
         50.0
      )
   );
   private final Deque<QWI2IejcJntYyRLB> pendingKeepAlives = new ArrayDeque<>();
   public boolean releasing;

   public FakePingModule() {
      super(
         "Fake Ping",
         "Artificially delays keep alive packets.",
         Category.PLAYER
      );
   }

   public void z3D5DsCK(Packet<?> var1) {
      long var2 = System.currentTimeMillis() + Math.max(0L, Math.round(this.pingDelay.getValue()));
      this.pendingKeepAlives.addLast(new QWI2IejcJntYyRLB(var1, var2));
   }

   @Override
   public void onEnable() {
      this.pendingKeepAlives.clear();
      this.releasing = false;
   }

   public void rGJUwAXg3MG() {
      if (mc.getNetworkHandler() != null) {
         while (!this.pendingKeepAlives.isEmpty()) {
            this.JDbaHZNGVIx(this.pendingKeepAlives.removeFirst().packet());
         }
      }
   }

   @F2Bz9ynN4nZas
   public void DICRaozQ(YTg1JxEMt7 var1) {
      if (var1.isSend() && !this.releasing && mc.player != null) {
         if (var1.getPacket() instanceof KeepAliveC2SPacket || var1.getPacket() instanceof CommonPongC2SPacket) {
            this.z3D5DsCK(var1.getPacket());
            var1.cancel();
         }
      }
   }

   @F2Bz9ynN4nZas
   public void z1rgUoH(FKPigiXjLUwOf0 var1) {
      if (mc.player != null && mc.getNetworkHandler() != null) {
         long var2 = System.currentTimeMillis();

         while (!this.pendingKeepAlives.isEmpty() && this.pendingKeepAlives.peekFirst().sendAtMs() <= var2) {
            this.JDbaHZNGVIx(this.pendingKeepAlives.removeFirst().packet());
         }
      } else {
         this.pendingKeepAlives.clear();
      }
   }

   @Override
   public void onDisable() {
      this.rGJUwAXg3MG();
      this.pendingKeepAlives.clear();
      this.releasing = false;
   }

   public void JDbaHZNGVIx(Packet<?> var1) {
      this.releasing = true;

      try {
         mc.getNetworkHandler().sendPacket(var1);
      } finally {
         this.releasing = false;
      }
   }
}
