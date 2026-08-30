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
@SRt3sbY
@nGBvL
@esYAbDw
public class b2bAM7idAmv {
   public float thumbY;
   public float totalContentH;
   public float thumbH;
   public float trackY;
   public float trackX;
   public float trackH;
   public boolean visible;
   public float viewportH;
   public float trackW;

   public b2bAM7idAmv() {
   }

   public void clear() {
      this.visible = false;
   }

   public boolean hitTrack(double var1, double var3) {
      return this.visible && var1 >= this.trackX - 8.0F && var1 <= this.trackX + this.trackW + 8.0F && var3 >= this.trackY && var3 <= this.trackY + this.trackH;
   }

   public boolean hitThumb(double var1, double var3) {
      return this.visible && var1 >= this.trackX - 8.0F && var1 <= this.trackX + this.trackW + 8.0F && var3 >= this.thumbY && var3 <= this.thumbY + this.thumbH;
   }

   public void set(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.trackX = var1;
      this.trackY = var2;
      this.trackW = var3;
      this.trackH = var4;
      this.thumbY = var5;
      this.thumbH = var6;
      this.totalContentH = var7;
      this.viewportH = var8;
      this.visible = true;
   }
}
