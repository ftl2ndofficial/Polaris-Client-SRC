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


@Ml5nP
public class wqeWtJUwZFikvGWn7P implements MinecraftInstance {
   public GQrheGCXjYl attackHandler = new GQrheGCXjYl();

   public void onUsingItem(pubVYsknFXwG8qcRLk var1) {
      this.getAttackHandler().onUsingItem(var1);
   }

   public void performAttack(dfXqvxoeXrTPX var1) {
      this.getAttackHandler().handleAttack(var1);
   }

   public void onPacket(YTg1JxEMt7 var1) {
      this.getAttackHandler().onPacket(var1);
   }

   public void performTriggerAttack(dfXqvxoeXrTPX var1, Fb82VLQO034WeatV var2) {
      this.getAttackHandler().handleTriggerAttack(var1, var2);
   }

   public GQrheGCXjYl getAttackHandler() {
      if (this.attackHandler == null) {
         this.attackHandler = new GQrheGCXjYl();
      }

      return this.attackHandler;
   }

   public void tick() {
      this.getAttackHandler().tick();
   }
}
