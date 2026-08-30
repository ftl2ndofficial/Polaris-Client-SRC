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


import java.net.URI;
import java.util.function.Consumer;
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;

@nGBvL
public final class iDKQjTNzYF4yReo extends WebSocketClient {
   public final Consumer<String> messageConsumer;
   public volatile boolean connecting = true;

   public iDKQjTNzYF4yReo(URI var1, Consumer<String> var2) {
      super(var1);
      this.messageConsumer = var2;
      this.setConnectionLostTimeout(25);
   }

   public boolean isConnectingState() {
      return this.connecting;
   }

   public void onClose(int var1, String var2, boolean var3) {
      this.connecting = false;
      System.out.println("[PolarisSync] closed: " + var2);
   }

   public void onOpen(ServerHandshake var1) {
      this.connecting = false;
      System.out.println("[PolarisSync] connected");
   }

   public void onError(Exception var1) {
      this.connecting = false;
      System.err.println("[PolarisSync] error: " + (var1 == null ? "?" : var1.getMessage()));
   }

   public void onMessage(String var1) {
      if (this.messageConsumer != null) {
         this.messageConsumer.accept(var1);
      }
   }
}
