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
@esYAbDw
public class grmaxNqYkNnPQYQ7FG {
   public String fontName;
   public String text;
   public float x;
   public float y;
   public float size;
   public int colorTopLeft;
   public int colorTopRight;
   public int colorBottomRight;
   public int colorBottomLeft;
   public float rotationDegrees;
   public float rotationOriginX;
   public float rotationOriginY;
   public boolean fadeLeft;
   public boolean fadeRight;
   public float fadeLeftX;
   public float fadeRightX;
   public float fadeWidth;
   public float fadeLeftStrength;
   public float fadeRightStrength;

   public grmaxNqYkNnPQYQ7FG(String fontName, String text, float x, float y, float size, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft, float rotationDegrees, float rotationOriginX, float rotationOriginY, boolean fadeLeft, boolean fadeRight, float fadeLeftX, float fadeRightX, float fadeWidth, float fadeLeftStrength, float fadeRightStrength) {
      this.fontName = fontName;
      this.text = text;
      this.x = x;
      this.y = y;
      this.size = size;
      this.colorTopLeft = colorTopLeft;
      this.colorTopRight = colorTopRight;
      this.colorBottomRight = colorBottomRight;
      this.colorBottomLeft = colorBottomLeft;
      this.rotationDegrees = rotationDegrees;
      this.rotationOriginX = rotationOriginX;
      this.rotationOriginY = rotationOriginY;
      this.fadeLeft = fadeLeft;
      this.fadeRight = fadeRight;
      this.fadeLeftX = fadeLeftX;
      this.fadeRightX = fadeRightX;
      this.fadeWidth = fadeWidth;
      this.fadeLeftStrength = fadeLeftStrength;
      this.fadeRightStrength = fadeRightStrength;
   }
   public grmaxNqYkNnPQYQ7FG() {}

   public String fontName() { return this.fontName; }
   public String text() { return this.text; }
   public float x() { return this.x; }
   public float y() { return this.y; }
   public float size() { return this.size; }
   public int colorTopLeft() { return this.colorTopLeft; }
   public int colorTopRight() { return this.colorTopRight; }
   public int colorBottomRight() { return this.colorBottomRight; }
   public int colorBottomLeft() { return this.colorBottomLeft; }
   public float rotationDegrees() { return this.rotationDegrees; }
   public float rotationOriginX() { return this.rotationOriginX; }
   public float rotationOriginY() { return this.rotationOriginY; }
   public boolean fadeLeft() { return this.fadeLeft; }
   public boolean fadeRight() { return this.fadeRight; }
   public float fadeLeftX() { return this.fadeLeftX; }
   public float fadeRightX() { return this.fadeRightX; }
   public float fadeWidth() { return this.fadeWidth; }
   public float fadeLeftStrength() { return this.fadeLeftStrength; }
   public float fadeRightStrength() { return this.fadeRightStrength; }

   public grmaxNqYkNnPQYQ7FG(String var1, String var2, float var3, float var4, float var5, int var6) {
      this(var1, var2, var3, var4, var5, var6, var6, var6, var6);
   }

   public grmaxNqYkNnPQYQ7FG(String var1, String var2, float var3, float var4, float var5, int var6, int var7, int var8, int var9) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, 0.0F, var3, var4, false, false, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   public grmaxNqYkNnPQYQ7FG withHorizontalFade(float var1, float var2, float var3, boolean var4, boolean var5) {
      return this.withHorizontalFade(var1, var2, var3, var4 ? 1.0F : 0.0F, var5 ? 1.0F : 0.0F);
   }

   public boolean visible() {
      return this.text != null
         && !this.text.isEmpty()
         && this.size > 0.0F
         && ((this.colorTopLeft | this.colorTopRight | this.colorBottomRight | this.colorBottomLeft) >>> 24 & 0xFF) > 0;
   }

   public grmaxNqYkNnPQYQ7FG withHorizontalFade(float var1, float var2, float var3, float var4, float var5) {
      return new grmaxNqYkNnPQYQ7FG(
         this.fontName,
         this.text,
         this.x,
         this.y,
         this.size,
         this.colorTopLeft,
         this.colorTopRight,
         this.colorBottomRight,
         this.colorBottomLeft,
         this.rotationDegrees,
         this.rotationOriginX,
         this.rotationOriginY,
         var4 > 0.001F,
         var5 > 0.001F,
         var1,
         var2,
         var3,
         xeAr1OgQGg(var4),
         xeAr1OgQGg(var5)
      );
   }

   public boolean hasHorizontalFade() {
      return (this.fadeLeftStrength > 0.001F || this.fadeRightStrength > 0.001F) && this.fadeWidth > 0.0F && this.fadeRightX > this.fadeLeftX;
   }

   public static float xeAr1OgQGg(float var0) {
      return Math.max(0.0F, Math.min(1.0F, var0));
   }
}
