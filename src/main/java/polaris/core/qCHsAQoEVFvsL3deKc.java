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

@nGBvL
public class qCHsAQoEVFvsL3deKc {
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
   public String fontName;
   public String icon;
   public float iconSize;
   public int iconColor;
   public float spacingX;
   public float spacingY;
   public float paddingX;
   public float paddingY;
   public float jitterX;
   public float jitterY;
   public float rotationMaxDegrees;
   public long seed;

   public qCHsAQoEVFvsL3deKc(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft, float smoothness, String fontName, String icon, float iconSize, int iconColor, float spacingX, float spacingY, float paddingX, float paddingY, float jitterX, float jitterY, float rotationMaxDegrees, long seed) {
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
      this.fontName = fontName;
      this.icon = icon;
      this.iconSize = iconSize;
      this.iconColor = iconColor;
      this.spacingX = spacingX;
      this.spacingY = spacingY;
      this.paddingX = paddingX;
      this.paddingY = paddingY;
      this.jitterX = jitterX;
      this.jitterY = jitterY;
      this.rotationMaxDegrees = rotationMaxDegrees;
      this.seed = seed;
   }
   public qCHsAQoEVFvsL3deKc() {}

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
   public String fontName() { return this.fontName; }
   public String icon() { return this.icon; }
   public float iconSize() { return this.iconSize; }
   public int iconColor() { return this.iconColor; }
   public float spacingX() { return this.spacingX; }
   public float spacingY() { return this.spacingY; }
   public float paddingX() { return this.paddingX; }
   public float paddingY() { return this.paddingY; }
   public float jitterX() { return this.jitterX; }
   public float jitterY() { return this.jitterY; }
   public float rotationMaxDegrees() { return this.rotationMaxDegrees; }
   public long seed() { return this.seed; }

   public static final float DEFAULT_ICON_SIZE = 8.0F;
   public static final float DEFAULT_SPACING = 14.0F;
   public static final float DEFAULT_PADDING = 2.0F;
   public static final float DEFAULT_SMOOTHNESS = 1.0F;

   public qCHsAQoEVFvsL3deKc(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      int var6,
      String var7,
      String var8,
      float var9,
      int var10,
      float var11,
      float var12,
      float var13
   ) {
      this(
         var1, var2, var3, var4, var5, var5, var5, var5, var6, var6, var6, var6, 1.0F, var7, var8, var9, var10, var11, var12, 2.0F, 2.0F, 0.0F, 0.0F, var13, 0L
      );
   }

   public qCHsAQoEVFvsL3deKc withBackground(int var1) {
      return new qCHsAQoEVFvsL3deKc(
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
         this.fontName,
         this.icon,
         this.iconSize,
         this.iconColor,
         this.spacingX,
         this.spacingY,
         this.paddingX,
         this.paddingY,
         this.jitterX,
         this.jitterY,
         this.rotationMaxDegrees,
         this.seed
      );
   }

   public void render(DrawContext var1) {
      TGwnYjIqMBiVHgY.getInstance().draw(var1, this);
   }

   public boolean iconsVisible() {
      return this.width > 0.0F
         && this.height > 0.0F
         && this.fontName != null
         && this.icon != null
         && !this.icon.isEmpty()
         && this.iconSize > 0.0F
         && this.iconColor >>> 24 != 0;
   }

   public qCHsAQoEVFvsL3deKc withIcon(int var1, float var2, float var3, float var4) {
      return new qCHsAQoEVFvsL3deKc(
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
         this.fontName,
         this.icon,
         var2,
         var1,
         var3,
         var4,
         this.paddingX,
         this.paddingY,
         this.jitterX,
         this.jitterY,
         this.rotationMaxDegrees,
         this.seed
      );
   }

   public boolean visible() {
      return this.backgroundVisible() || this.iconsVisible();
   }

   public qCHsAQoEVFvsL3deKc withPadding(float var1, float var2) {
      return new qCHsAQoEVFvsL3deKc(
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
         this.fontName,
         this.icon,
         this.iconSize,
         this.iconColor,
         this.spacingX,
         this.spacingY,
         var1,
         var2,
         this.jitterX,
         this.jitterY,
         this.rotationMaxDegrees,
         this.seed
      );
   }

   public qCHsAQoEVFvsL3deKc withRandomization(float var1, float var2, float var3, long var4) {
      return new qCHsAQoEVFvsL3deKc(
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
         this.fontName,
         this.icon,
         this.iconSize,
         this.iconColor,
         this.spacingX,
         this.spacingY,
         this.paddingX,
         this.paddingY,
         var2,
         var3,
         var1,
         var4
      );
   }

   public boolean backgroundVisible() {
      return this.width > 0.0F
         && this.height > 0.0F
         && ((this.colorTopLeft | this.colorTopRight | this.colorBottomRight | this.colorBottomLeft) >>> 24 & 0xFF) > 0;
   }
}
