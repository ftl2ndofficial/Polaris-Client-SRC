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
public class GKtZViVewNPta6 {
   public float x;
   public float y;
   public float width;
   public float height;
   public float radiusTopLeft;
   public float radiusTopRight;
   public float radiusBottomRight;
   public float radiusBottomLeft;
   public float smoothness;
   public float blurRadius;
   public int colorTopLeft;
   public int colorTopRight;
   public int colorBottomRight;
   public int colorBottomLeft;

   public GKtZViVewNPta6(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, float smoothness, float blurRadius, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft) {
      this.x = x;
      this.y = y;
      this.width = width;
      this.height = height;
      this.radiusTopLeft = radiusTopLeft;
      this.radiusTopRight = radiusTopRight;
      this.radiusBottomRight = radiusBottomRight;
      this.radiusBottomLeft = radiusBottomLeft;
      this.smoothness = smoothness;
      this.blurRadius = blurRadius;
      this.colorTopLeft = colorTopLeft;
      this.colorTopRight = colorTopRight;
      this.colorBottomRight = colorBottomRight;
      this.colorBottomLeft = colorBottomLeft;
   }
   public GKtZViVewNPta6() {}

   public float x() { return this.x; }
   public float y() { return this.y; }
   public float width() { return this.width; }
   public float height() { return this.height; }
   public float radiusTopLeft() { return this.radiusTopLeft; }
   public float radiusTopRight() { return this.radiusTopRight; }
   public float radiusBottomRight() { return this.radiusBottomRight; }
   public float radiusBottomLeft() { return this.radiusBottomLeft; }
   public float smoothness() { return this.smoothness; }
   public float blurRadius() { return this.blurRadius; }
   public int colorTopLeft() { return this.colorTopLeft; }
   public int colorTopRight() { return this.colorTopRight; }
   public int colorBottomRight() { return this.colorBottomRight; }
   public int colorBottomLeft() { return this.colorBottomLeft; }

   public static final int DEFAULT_COLOR = ColorUtil.WHITE;

   public GKtZViVewNPta6(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, int var11) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var11, var11, var11);
   }

   public GKtZViVewNPta6(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this(var1, var2, var3, var4, var5, var5, var5, var5, var6, var7, DEFAULT_COLOR);
   }

   public GKtZViVewNPta6 withColors(int var1, int var2, int var3, int var4) {
      return new GKtZViVewNPta6(
         this.x,
         this.y,
         this.width,
         this.height,
         this.radiusTopLeft,
         this.radiusTopRight,
         this.radiusBottomRight,
         this.radiusBottomLeft,
         this.smoothness,
         this.blurRadius,
         var1,
         var2,
         var3,
         var4
      );
   }

   public GKtZViVewNPta6 withColor(int var1) {
      return this.withColors(var1, var1, var1, var1);
   }

   public void render(DrawContext var1) {
      hWZ4KGkjnAsD.getInstance().draw(var1, this);
   }

   public int color() {
      return this.colorTopLeft;
   }

   public boolean visible() {
      int var1 = this.colorTopLeft | this.colorTopRight | this.colorBottomRight | this.colorBottomLeft;
      return this.width > 0.0F && this.height > 0.0F && var1 >>> 24 != 0 && this.blurRadius > 0.0F;
   }
}
