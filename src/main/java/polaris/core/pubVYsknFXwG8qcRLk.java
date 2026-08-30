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


import net.minecraft.util.Hand;

@VaQXV
public final class pubVYsknFXwG8qcRLk extends gFrlt9SkbfghUUHL {
   public final Hand hand;
   public static final byte POST = 1;
   public final byte type;
   public static final byte ON = 0;

   public pubVYsknFXwG8qcRLk(byte var1, Hand var2) {
      this.type = var1;
      this.hand = var2;
   }

   public pubVYsknFXwG8qcRLk(byte var1) {
      this(var1, null);
   }

   public Hand getHand() {
      return this.hand;
   }

   public byte getType() {
      return this.type;
   }
}
