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


@esYAbDw
@SRt3sbY
@nGBvL
public final class xDaNVXyDSCdoe implements Event {
   public String text;

   public xDaNVXyDSCdoe(String var1) {
      this.text = var1 == null ? "" : var1;
   }

   public String getText() {
      return this.text;
   }

   public void replaceText(String var1, String var2) {
      if (var1 != null && !var1.isEmpty() && var2 != null) {
         this.text = this.text.replace(var1, var2);
      }
   }

   public void setText(String var1) {
      this.text = var1 == null ? "" : var1;
   }
}
