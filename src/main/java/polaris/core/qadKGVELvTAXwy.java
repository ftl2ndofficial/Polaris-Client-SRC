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

@VaQXV
@Ml5nP
public class qadKGVELvTAXwy {
   public float x;
   public float y;
   public float width;
   public float height;
   public float radiusTopLeft;
   public float radiusTopRight;
   public float radiusBottomRight;
   public float radiusBottomLeft;
   public int colorTopLeft;
   public int colorTopRight;
   public int colorBottomRight;
   public int colorBottomLeft;
   public float smoothness;
   public int dotColor;
   public float dotSize;
   public float dotSpacing;

   public qadKGVELvTAXwy(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft, float smoothness, int dotColor, float dotSize, float dotSpacing) {
      this.x = x;
      this.y = y;
      this.width = width;
      this.height = height;
      this.radiusTopLeft = radiusTopLeft;
      this.radiusTopRight = radiusTopRight;
      this.radiusBottomRight = radiusBottomRight;
      this.radiusBottomLeft = radiusBottomLeft;
      this.colorTopLeft = colorTopLeft;
      this.colorTopRight = colorTopRight;
      this.colorBottomRight = colorBottomRight;
      this.colorBottomLeft = colorBottomLeft;
      this.smoothness = smoothness;
      this.dotColor = dotColor;
      this.dotSize = dotSize;
      this.dotSpacing = dotSpacing;
   }
   public qadKGVELvTAXwy() {}

   public float x() { return this.x; }
   public float y() { return this.y; }
   public float width() { return this.width; }
   public float height() { return this.height; }
   public float radiusTopLeft() { return this.radiusTopLeft; }
   public float radiusTopRight() { return this.radiusTopRight; }
   public float radiusBottomRight() { return this.radiusBottomRight; }
   public float radiusBottomLeft() { return this.radiusBottomLeft; }
   public int colorTopLeft() { return this.colorTopLeft; }
   public int colorTopRight() { return this.colorTopRight; }
   public int colorBottomRight() { return this.colorBottomRight; }
   public int colorBottomLeft() { return this.colorBottomLeft; }
   public float smoothness() { return this.smoothness; }
   public int dotColor() { return this.dotColor; }
   public float dotSize() { return this.dotSize; }
   public float dotSpacing() { return this.dotSpacing; }

   public static final float DEFAULT_DOT_SIZE = 1.25F;
   public static final float DEFAULT_DOT_SPACING = 4.0F;
   public static final float DEFAULT_SMOOTHNESS = 1.0F;
   public static final int DEFAULT_COLOR = ColorUtil.WHITE;
   public static final int DEFAULT_DOT_COLOR = ColorUtil.rgba(0, 0, 0, 204);

   public qadKGVELvTAXwy(
      float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10, float var11, float var12
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var9, var9, var9, 1.0F, var10, var11, var12);
   }

   public qadKGVELvTAXwy(float var1, float var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9) {
      this(var1, var2, var3, var4, var5, var5, var5, var5, var6, var6, var6, var6, 1.0F, var7, var8, var9);
   }

   public qadKGVELvTAXwy withSmoothness(float var1) {
      return new qadKGVELvTAXwy(
         this.x,
         this.y,
         this.width,
         this.height,
         this.radiusTopLeft,
         this.radiusTopRight,
         this.radiusBottomRight,
         this.radiusBottomLeft,
         this.colorTopLeft,
         this.colorTopRight,
         this.colorBottomRight,
         this.colorBottomLeft,
         var1,
         this.dotColor,
         this.dotSize,
         this.dotSpacing
      );
   }

   public boolean visible() {
      int var1 = this.colorTopLeft | this.colorTopRight | this.colorBottomRight | this.colorBottomLeft | this.dotColor;
      return this.width > 0.0F && this.height > 0.0F && var1 >>> 24 != 0;
   }

   public void render(DrawContext var1) {
      pwMSPGBvHbvpu.getInstance().draw(var1, this);
   }

   public qadKGVELvTAXwy withDots(int var1, float var2, float var3) {
      return new qadKGVELvTAXwy(
         this.x,
         this.y,
         this.width,
         this.height,
         this.radiusTopLeft,
         this.radiusTopRight,
         this.radiusBottomRight,
         this.radiusBottomLeft,
         this.colorTopLeft,
         this.colorTopRight,
         this.colorBottomRight,
         this.colorBottomLeft,
         this.smoothness,
         var1,
         var2,
         var3
      );
   }

   public qadKGVELvTAXwy withColor(int var1) {
      return new qadKGVELvTAXwy(
         this.x,
         this.y,
         this.width,
         this.height,
         this.radiusTopLeft,
         this.radiusTopRight,
         this.radiusBottomRight,
         this.radiusBottomLeft,
         var1,
         var1,
         var1,
         var1,
         this.smoothness,
         this.dotColor,
         this.dotSize,
         this.dotSpacing
      );
   }
}
