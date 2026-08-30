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


@SRt3sbY
@esYAbDw
@nGBvL
public class YRrHRkfCwA2iE {
   public float xOffset;
   public float yOffset;
   public float width;
   public float height;
   public float advance;
   public float u0;
   public float v0;
   public float u1;
   public float v1;

   public YRrHRkfCwA2iE(float xOffset, float yOffset, float width, float height, float advance, float u0, float v0, float u1, float v1) {
      this.xOffset = xOffset;
      this.yOffset = yOffset;
      this.width = width;
      this.height = height;
      this.advance = advance;
      this.u0 = u0;
      this.v0 = v0;
      this.u1 = u1;
      this.v1 = v1;
   }
   public YRrHRkfCwA2iE() {}

   public float xOffset() { return this.xOffset; }
   public float yOffset() { return this.yOffset; }
   public float width() { return this.width; }
   public float height() { return this.height; }
   public float advance() { return this.advance; }
   public float u0() { return this.u0; }
   public float v0() { return this.v0; }
   public float u1() { return this.u1; }
   public float v1() { return this.v1; }

   public boolean drawable() {
      return this.width > 0.0F && this.height > 0.0F && this.u1 > this.u0 && this.v1 > this.v0;
   }
}
