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


@nGBvL
public final class I7jGdaws0tqqV {
   public float value;
   public float target;

   public I7jGdaws0tqqV() {
   }

   public float get() {
      return this.value;
   }

   public void animateTo(float var1) {
      this.target = var1;
   }

   public void update() {
      this.value = this.value + (this.target - this.value) * 0.18F;
      if (Math.abs(this.target - this.value) < 0.05F) {
         this.value = this.target;
      }
   }
}
