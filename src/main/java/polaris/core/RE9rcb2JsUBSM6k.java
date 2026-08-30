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


@dtp3NYrM8Z
public final class RE9rcb2JsUBSM6k {
   public float maxX;
   public boolean preserveModelScale;
   public float maxY;
   public float maxZ;
   public float minX = Float.MAX_VALUE;
   public float minY = Float.MAX_VALUE;
   public float minZ = Float.MAX_VALUE;

   public RE9rcb2JsUBSM6k() {
      this.maxX = -Float.MAX_VALUE;
      this.maxY = -Float.MAX_VALUE;
      this.maxZ = -Float.MAX_VALUE;
   }

   public boolean Rh2V1eO() {
      return this.minX <= this.maxX && this.minY <= this.maxY;
   }

   public void GVX7c0UvBS() {
      this.preserveModelScale = true;
   }

   public boolean SDiEnDCE() {
      return this.preserveModelScale || this.maxZ - this.minZ > 0.02F;
   }

   public void BG1TdDTnPgbo(float var1, float var2, float var3) {
      this.minX = Math.min(this.minX, var1);
      this.minY = Math.min(this.minY, var2);
      this.minZ = Math.min(this.minZ, var3);
      this.maxX = Math.max(this.maxX, var1);
      this.maxY = Math.max(this.maxY, var2);
      this.maxZ = Math.max(this.maxZ, var3);
   }
}
