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


import net.minecraft.client.gui.DrawContext;

@SRt3sbY
@esYAbDw
@VaQXV
public class Ab3oKJKaoSsT4LuT {
   public float x;
   public float y;
   public float width;
   public float height;
   public float radiusTopLeft;
   public float radiusTopRight;
   public float radiusBottomRight;
   public float radiusBottomLeft;
   public int color;
   public float smoothness;
   public float timeOffset;

   public Ab3oKJKaoSsT4LuT(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, int color, float smoothness, float timeOffset) {
      this.x = x;
      this.y = y;
      this.width = width;
      this.height = height;
      this.radiusTopLeft = radiusTopLeft;
      this.radiusTopRight = radiusTopRight;
      this.radiusBottomRight = radiusBottomRight;
      this.radiusBottomLeft = radiusBottomLeft;
      this.color = color;
      this.smoothness = smoothness;
      this.timeOffset = timeOffset;
   }
   public Ab3oKJKaoSsT4LuT() {}

   public float x() { return this.x; }
   public float y() { return this.y; }
   public float width() { return this.width; }
   public float height() { return this.height; }
   public float radiusTopLeft() { return this.radiusTopLeft; }
   public float radiusTopRight() { return this.radiusTopRight; }
   public float radiusBottomRight() { return this.radiusBottomRight; }
   public float radiusBottomLeft() { return this.radiusBottomLeft; }
   public int color() { return this.color; }
   public float smoothness() { return this.smoothness; }
   public float timeOffset() { return this.timeOffset; }

   public static final int DEFAULT_COLOR = -1;
   public static final float DEFAULT_SMOOTHNESS = 1.0F;

   public Ab3oKJKaoSsT4LuT(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, 1.0F, 0.0F);
   }

   public Ab3oKJKaoSsT4LuT(float var1, float var2, float var3, float var4, float var5, int var6) {
      this(var1, var2, var3, var4, var5, var5, var5, var5, var6, 1.0F, 0.0F);
   }

   public Ab3oKJKaoSsT4LuT withTimeOffset(float var1) {
      return new Ab3oKJKaoSsT4LuT(
         this.x,
         this.y,
         this.width,
         this.height,
         this.radiusTopLeft,
         this.radiusTopRight,
         this.radiusBottomRight,
         this.radiusBottomLeft,
         this.color,
         this.smoothness,
         var1
      );
   }

   public boolean visible() {
      return this.width > 0.0F && this.height > 0.0F && this.color >>> 24 != 0;
   }

   public void render(DrawContext var1) {
      CZAyN8ZzqKQMDziItx.getInstance().draw(var1, this);
   }

   public Ab3oKJKaoSsT4LuT withSmoothness(float var1) {
      return new Ab3oKJKaoSsT4LuT(
         this.x,
         this.y,
         this.width,
         this.height,
         this.radiusTopLeft,
         this.radiusTopRight,
         this.radiusBottomRight,
         this.radiusBottomLeft,
         this.color,
         var1,
         this.timeOffset
      );
   }

   public Ab3oKJKaoSsT4LuT withColor(int var1) {
      return new Ab3oKJKaoSsT4LuT(
         this.x,
         this.y,
         this.width,
         this.height,
         this.radiusTopLeft,
         this.radiusTopRight,
         this.radiusBottomRight,
         this.radiusBottomLeft,
         var1,
         this.smoothness,
         this.timeOffset
      );
   }
}
