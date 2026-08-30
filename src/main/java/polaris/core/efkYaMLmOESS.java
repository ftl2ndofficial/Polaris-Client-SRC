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
@dtp3NYrM8Z
@VaQXV
public class efkYaMLmOESS {
   public rv7aPxym0rygnGWTwz page;
   public float u0;
   public float v0;
   public float u1;
   public float v1;
   public float xOffset;
   public float yOffset;
   public float width;
   public float height;
   public float advance;

   public efkYaMLmOESS(rv7aPxym0rygnGWTwz page, float u0, float v0, float u1, float v1, float xOffset, float yOffset, float width, float height, float advance) {
      this.page = page;
      this.u0 = u0;
      this.v0 = v0;
      this.u1 = u1;
      this.v1 = v1;
      this.xOffset = xOffset;
      this.yOffset = yOffset;
      this.width = width;
      this.height = height;
      this.advance = advance;
   }
   public efkYaMLmOESS() {}

   public rv7aPxym0rygnGWTwz page() { return this.page; }
   public float u0() { return this.u0; }
   public float v0() { return this.v0; }
   public float u1() { return this.u1; }
   public float v1() { return this.v1; }
   public float xOffset() { return this.xOffset; }
   public float yOffset() { return this.yOffset; }
   public float width() { return this.width; }
   public float height() { return this.height; }
   public float advance() { return this.advance; }

   public boolean drawable() {
      return this.page != null && this.width > 0.0F && this.height > 0.0F;
   }

   public efkYaMLmOESS withAdvance(float var1) {
      return new efkYaMLmOESS(this.page, this.u0, this.v0, this.u1, this.v1, this.xOffset, this.yOffset, this.width, this.height, var1);
   }

   public static efkYaMLmOESS empty(float var0) {
      return new efkYaMLmOESS(null, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, var0);
   }
}
