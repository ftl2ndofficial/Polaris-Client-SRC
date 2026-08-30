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


@VaQXV
@SRt3sbY
@nGBvL
@esYAbDw
public class rS0YRGISU1peLIMR {
   public double minX;
   public double minY;
   public double maxX;
   public double maxY;

   public rS0YRGISU1peLIMR(double minX, double minY, double maxX, double maxY) {
      this.minX = minX;
      this.minY = minY;
      this.maxX = maxX;
      this.maxY = maxY;
   }
   public rS0YRGISU1peLIMR() {}

   public double minX() { return this.minX; }
   public double minY() { return this.minY; }
   public double maxX() { return this.maxX; }
   public double maxY() { return this.maxY; }

   public double height() {
      return this.maxY - this.minY;
   }

   public double centerX() {
      return (this.minX + this.maxX) * 0.5;
   }

   public double width() {
      return this.maxX - this.minX;
   }
}
