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
@Ml5nP
@VaQXV
public class E4UobSXBPlTddH {
   public float x;
   public float y;
   public float width;
   public float height;
   public float radiusTopLeft;
   public float radiusTopRight;
   public float radiusBottomRight;
   public float radiusBottomLeft;
   public float smoothness;
   public float centerX;
   public float centerY;
   public float rippleRadius;
   public float rippleSmoothness;
   public int sourceColor;
   public int targetColor;
   public boolean isTextured;

   public E4UobSXBPlTddH(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, float smoothness, float centerX, float centerY, float rippleRadius, float rippleSmoothness, int sourceColor, int targetColor, boolean isTextured) {
      this.x = x;
      this.y = y;
      this.width = width;
      this.height = height;
      this.radiusTopLeft = radiusTopLeft;
      this.radiusTopRight = radiusTopRight;
      this.radiusBottomRight = radiusBottomRight;
      this.radiusBottomLeft = radiusBottomLeft;
      this.smoothness = smoothness;
      this.centerX = centerX;
      this.centerY = centerY;
      this.rippleRadius = rippleRadius;
      this.rippleSmoothness = rippleSmoothness;
      this.sourceColor = sourceColor;
      this.targetColor = targetColor;
      this.isTextured = isTextured;
   }
   public E4UobSXBPlTddH() {}

   public float x() { return this.x; }
   public float y() { return this.y; }
   public float width() { return this.width; }
   public float height() { return this.height; }
   public float radiusTopLeft() { return this.radiusTopLeft; }
   public float radiusTopRight() { return this.radiusTopRight; }
   public float radiusBottomRight() { return this.radiusBottomRight; }
   public float radiusBottomLeft() { return this.radiusBottomLeft; }
   public float smoothness() { return this.smoothness; }
   public float centerX() { return this.centerX; }
   public float centerY() { return this.centerY; }
   public float rippleRadius() { return this.rippleRadius; }
   public float rippleSmoothness() { return this.rippleSmoothness; }
   public int sourceColor() { return this.sourceColor; }
   public int targetColor() { return this.targetColor; }
   public boolean isTextured() { return this.isTextured; }

   public E4UobSXBPlTddH(
      float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, int var11, int var12
   ) {
      this(var1, var2, var3, var4, var5, var5, var5, var5, var6, var7, var8, var9, var10, var11, var12, false);
   }

   public boolean visible() {
      return this.width > 0.0F && this.height > 0.0F;
   }
}
