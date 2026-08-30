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
public class bMRVQiGTxQKF12o {
   public float x;
   public float y;
   public float width;
   public float height;
   public float radiusTopLeft;
   public float radiusTopRight;
   public float radiusBottomRight;
   public float radiusBottomLeft;
   public float smoothness;
   public float progress;
   public float dirX;
   public float dirY;
   public float bandWidth;
   public float intensity;
   public int color;

   public bMRVQiGTxQKF12o(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, float smoothness, float progress, float dirX, float dirY, float bandWidth, float intensity, int color) {
      this.x = x;
      this.y = y;
      this.width = width;
      this.height = height;
      this.radiusTopLeft = radiusTopLeft;
      this.radiusTopRight = radiusTopRight;
      this.radiusBottomRight = radiusBottomRight;
      this.radiusBottomLeft = radiusBottomLeft;
      this.smoothness = smoothness;
      this.progress = progress;
      this.dirX = dirX;
      this.dirY = dirY;
      this.bandWidth = bandWidth;
      this.intensity = intensity;
      this.color = color;
   }
   public bMRVQiGTxQKF12o() {}

   public float x() { return this.x; }
   public float y() { return this.y; }
   public float width() { return this.width; }
   public float height() { return this.height; }
   public float radiusTopLeft() { return this.radiusTopLeft; }
   public float radiusTopRight() { return this.radiusTopRight; }
   public float radiusBottomRight() { return this.radiusBottomRight; }
   public float radiusBottomLeft() { return this.radiusBottomLeft; }
   public float smoothness() { return this.smoothness; }
   public float progress() { return this.progress; }
   public float dirX() { return this.dirX; }
   public float dirY() { return this.dirY; }
   public float bandWidth() { return this.bandWidth; }
   public float intensity() { return this.intensity; }
   public int color() { return this.color; }

   public bMRVQiGTxQKF12o(
      float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, int var12
   ) {
      this(var1, var2, var3, var4, var5, var5, var5, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   public boolean visible() {
      return this.width > 0.0F && this.height > 0.0F && this.intensity > 0.001F;
   }
}
