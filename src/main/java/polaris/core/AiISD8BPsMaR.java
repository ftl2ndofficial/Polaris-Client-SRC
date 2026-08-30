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


import java.util.List;
import net.minecraft.client.gui.DrawContext;

@nGBvL
@VaQXV
@SRt3sbY
@esYAbDw
public class AiISD8BPsMaR {
   public float x;
   public float y;
   public float width;
   public float height;
   public float radiusTopLeft;
   public float radiusTopRight;
   public float radiusBottomRight;
   public float radiusBottomLeft;
   public float thickness;
   public int defaultColor;
   public float smoothness;
   public float blendDegrees;
   public float angleOffsetDegrees;
   public List<TcG1IgJNvbF> ranges;

   public AiISD8BPsMaR(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, float thickness, int defaultColor, float smoothness, float blendDegrees, float angleOffsetDegrees, List<TcG1IgJNvbF> ranges) {
      this.x = x;
      this.y = y;
      this.width = width;
      this.height = height;
      this.radiusTopLeft = radiusTopLeft;
      this.radiusTopRight = radiusTopRight;
      this.radiusBottomRight = radiusBottomRight;
      this.radiusBottomLeft = radiusBottomLeft;
      this.thickness = thickness;
      this.defaultColor = defaultColor;
      this.smoothness = smoothness;
      this.blendDegrees = blendDegrees;
      this.angleOffsetDegrees = angleOffsetDegrees;
      this.ranges = ranges;
   }
   public AiISD8BPsMaR() {}

   public float x() { return this.x; }
   public float y() { return this.y; }
   public float width() { return this.width; }
   public float height() { return this.height; }
   public float radiusTopLeft() { return this.radiusTopLeft; }
   public float radiusTopRight() { return this.radiusTopRight; }
   public float radiusBottomRight() { return this.radiusBottomRight; }
   public float radiusBottomLeft() { return this.radiusBottomLeft; }
   public float thickness() { return this.thickness; }
   public int defaultColor() { return this.defaultColor; }
   public float smoothness() { return this.smoothness; }
   public float blendDegrees() { return this.blendDegrees; }
   public float angleOffsetDegrees() { return this.angleOffsetDegrees; }
   public List<TcG1IgJNvbF> ranges() { return this.ranges; }

   public static final float DEFAULT_BLEND_DEGREES = 14.0F;
   public static final float DEFAULT_SMOOTHNESS = 1.0F;
   public static final int DEFAULT_COLOR = ColorUtil.rgba(48, 48, 48, 255);

   

   public AiISD8BPsMaR(float var1, float var2, float var3, float var4, float var5, float var6, int var7, List<TcG1IgJNvbF> var8) {
      this(var1, var2, var3, var4, var5, var5, var5, var5, var6, var7, 1.0F, 14.0F, 0.0F, var8);
   }

   public AiISD8BPsMaR(
      float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10, List<TcG1IgJNvbF> var11
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, 1.0F, 14.0F, 0.0F, var11);
   }

   public AiISD8BPsMaR withSmoothness(float var1) {
      return new AiISD8BPsMaR(
         this.x,
         this.y,
         this.width,
         this.height,
         this.radiusTopLeft,
         this.radiusTopRight,
         this.radiusBottomRight,
         this.radiusBottomLeft,
         this.thickness,
         this.defaultColor,
         var1,
         this.blendDegrees,
         this.angleOffsetDegrees,
         this.ranges
      );
   }

   public boolean visible() {
      return this.width > 0.0F && this.height > 0.0F && this.thickness > 0.0F && this.defaultColor >>> 24 != 0;
   }

   public AiISD8BPsMaR withBlendDegrees(float var1) {
      return new AiISD8BPsMaR(
         this.x,
         this.y,
         this.width,
         this.height,
         this.radiusTopLeft,
         this.radiusTopRight,
         this.radiusBottomRight,
         this.radiusBottomLeft,
         this.thickness,
         this.defaultColor,
         this.smoothness,
         var1,
         this.angleOffsetDegrees,
         this.ranges
      );
   }

   public AiISD8BPsMaR withAngleOffset(float var1) {
      return new AiISD8BPsMaR(
         this.x,
         this.y,
         this.width,
         this.height,
         this.radiusTopLeft,
         this.radiusTopRight,
         this.radiusBottomRight,
         this.radiusBottomLeft,
         this.thickness,
         this.defaultColor,
         this.smoothness,
         this.blendDegrees,
         var1,
         this.ranges
      );
   }

   public void render(DrawContext var1) {
      RYBxVaWKzq7svcH.getInstance().draw(var1, this);
   }
}
