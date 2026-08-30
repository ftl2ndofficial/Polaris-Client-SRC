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
public class PNvNPtqsmPoQxZdf {
   public String texture;
   public float x;
   public float y;
   public float size;
   public float explicitWidth;
   public float explicitHeight;
   public float radius;
   public float smoothness;
   public boolean nearestFilter;
   public float rotationDegrees;
   public float rotationOriginX;
   public float rotationOriginY;
   public float u0;
   public float v0;
   public float u1;
   public float v1;
   public int colorTopLeft;
   public int colorTopRight;
   public int colorBottomRight;
   public int colorBottomLeft;

   public PNvNPtqsmPoQxZdf(String texture, float x, float y, float size, float explicitWidth, float explicitHeight, float radius, float smoothness, boolean nearestFilter, float rotationDegrees, float rotationOriginX, float rotationOriginY, float u0, float v0, float u1, float v1, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft) {
      this.texture = texture;
      this.x = x;
      this.y = y;
      this.size = size;
      this.explicitWidth = explicitWidth;
      this.explicitHeight = explicitHeight;
      this.radius = radius;
      this.smoothness = smoothness;
      this.nearestFilter = nearestFilter;
      this.rotationDegrees = rotationDegrees;
      this.rotationOriginX = rotationOriginX;
      this.rotationOriginY = rotationOriginY;
      this.u0 = u0;
      this.v0 = v0;
      this.u1 = u1;
      this.v1 = v1;
      this.colorTopLeft = colorTopLeft;
      this.colorTopRight = colorTopRight;
      this.colorBottomRight = colorBottomRight;
      this.colorBottomLeft = colorBottomLeft;
   }
   public PNvNPtqsmPoQxZdf() {}

   public String texture() { return this.texture; }
   public float x() { return this.x; }
   public float y() { return this.y; }
   public float size() { return this.size; }
   public float explicitWidth() { return this.explicitWidth; }
   public float explicitHeight() { return this.explicitHeight; }
   public float radius() { return this.radius; }
   public float smoothness() { return this.smoothness; }
   public boolean nearestFilter() { return this.nearestFilter; }
   public float rotationDegrees() { return this.rotationDegrees; }
   public float rotationOriginX() { return this.rotationOriginX; }
   public float rotationOriginY() { return this.rotationOriginY; }
   public float u0() { return this.u0; }
   public float v0() { return this.v0; }
   public float u1() { return this.u1; }
   public float v1() { return this.v1; }
   public int colorTopLeft() { return this.colorTopLeft; }
   public int colorTopRight() { return this.colorTopRight; }
   public int colorBottomRight() { return this.colorBottomRight; }
   public int colorBottomLeft() { return this.colorBottomLeft; }

   public static final int DEFAULT_COLOR = ColorUtil.WHITE;
   public static final float DEFAULT_SMOOTHNESS = 1.0F;

   public PNvNPtqsmPoQxZdf(String var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      this(var1, var2, var3, 0.0F, var4, var5, var6, 1.0F, false, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, var7, var7, var7, var7);
   }

   public PNvNPtqsmPoQxZdf(String var1, float var2, float var3, float var4, float var5, int var6) {
      this(var1, var2, var3, var4, 0.0F, 0.0F, var5, 1.0F, false, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, var6, var6, var6, var6);
   }

   public PNvNPtqsmPoQxZdf(String var1, float var2, float var3, float var4, float var5, float var6) {
      this(
         var1,
         var2,
         var3,
         0.0F,
         var4,
         var5,
         var6,
         1.0F,
         false,
         0.0F,
         0.0F,
         0.0F,
         0.0F,
         0.0F,
         1.0F,
         1.0F,
         DEFAULT_COLOR,
         DEFAULT_COLOR,
         DEFAULT_COLOR,
         DEFAULT_COLOR
      );
   }

   public PNvNPtqsmPoQxZdf(String var1, float var2, float var3, float var4, float var5) {
      this(
         var1,
         var2,
         var3,
         var4,
         0.0F,
         0.0F,
         var5,
         1.0F,
         false,
         0.0F,
         0.0F,
         0.0F,
         0.0F,
         0.0F,
         1.0F,
         1.0F,
         DEFAULT_COLOR,
         DEFAULT_COLOR,
         DEFAULT_COLOR,
         DEFAULT_COLOR
      );
   }

   public static int F3aRNOtyn(int var0) {
      int var1 = QWWguJeyC(var0);
      return var1 == 0 && (var0 & 16777215) != 0 ? 255 : var1;
   }

   public static int QWWguJeyC(int var0) {
      return var0 >>> 24 & 0xFF;
   }

   public PNvNPtqsmPoQxZdf withColors(int... var1) {
      if (var1 != null && var1.length != 0) {
         if (var1.length == 1) {
            return new PNvNPtqsmPoQxZdf(
               this.texture,
               this.x,
               this.y,
               this.size,
               this.explicitWidth,
               this.explicitHeight,
               this.radius,
               this.smoothness,
               this.nearestFilter,
               this.rotationDegrees,
               this.rotationOriginX,
               this.rotationOriginY,
               this.u0,
               this.v0,
               this.u1,
               this.v1,
               var1[0],
               var1[0],
               var1[0],
               var1[0]
            );
         } else if (var1.length == 2) {
            return new PNvNPtqsmPoQxZdf(
               this.texture,
               this.x,
               this.y,
               this.size,
               this.explicitWidth,
               this.explicitHeight,
               this.radius,
               this.smoothness,
               this.nearestFilter,
               this.rotationDegrees,
               this.rotationOriginX,
               this.rotationOriginY,
               this.u0,
               this.v0,
               this.u1,
               this.v1,
               var1[0],
               var1[1],
               var1[1],
               var1[0]
            );
         } else {
            return var1.length == 3
               ? new PNvNPtqsmPoQxZdf(
                  this.texture,
                  this.x,
                  this.y,
                  this.size,
                  this.explicitWidth,
                  this.explicitHeight,
                  this.radius,
                  this.smoothness,
                  this.nearestFilter,
                  this.rotationDegrees,
                  this.rotationOriginX,
                  this.rotationOriginY,
                  this.u0,
                  this.v0,
                  this.u1,
                  this.v1,
                  var1[0],
                  var1[1],
                  var1[2],
                  var1[0]
               )
               : new PNvNPtqsmPoQxZdf(
                  this.texture,
                  this.x,
                  this.y,
                  this.size,
                  this.explicitWidth,
                  this.explicitHeight,
                  this.radius,
                  this.smoothness,
                  this.nearestFilter,
                  this.rotationDegrees,
                  this.rotationOriginX,
                  this.rotationOriginY,
                  this.u0,
                  this.v0,
                  this.u1,
                  this.v1,
                  var1[0],
                  var1[1],
                  var1[2],
                  var1[3]
               );
         }
      } else {
         return this;
      }
   }

   public PNvNPtqsmPoQxZdf withUv(float var1, float var2, float var3, float var4) {
      return new PNvNPtqsmPoQxZdf(
         this.texture,
         this.x,
         this.y,
         this.size,
         this.explicitWidth,
         this.explicitHeight,
         this.radius,
         this.smoothness,
         this.nearestFilter,
         this.rotationDegrees,
         this.rotationOriginX,
         this.rotationOriginY,
         var1,
         var2,
         var3,
         var4,
         this.colorTopLeft,
         this.colorTopRight,
         this.colorBottomRight,
         this.colorBottomLeft
      );
   }

   public PNvNPtqsmPoQxZdf withSmoothness(float var1) {
      return new PNvNPtqsmPoQxZdf(
         this.texture,
         this.x,
         this.y,
         this.size,
         this.explicitWidth,
         this.explicitHeight,
         this.radius,
         var1,
         this.nearestFilter,
         this.rotationDegrees,
         this.rotationOriginX,
         this.rotationOriginY,
         this.u0,
         this.v0,
         this.u1,
         this.v1,
         this.colorTopLeft,
         this.colorTopRight,
         this.colorBottomRight,
         this.colorBottomLeft
      );
   }

   public boolean visible() {
      return this.texture != null
         && !this.texture.isBlank()
         && (this.size > 0.0F || this.explicitWidth > 0.0F && this.explicitHeight > 0.0F)
         && (
            F3aRNOtyn(this.colorTopLeft) > 0
               || F3aRNOtyn(this.colorTopRight) > 0
               || F3aRNOtyn(this.colorBottomRight) > 0
               || F3aRNOtyn(this.colorBottomLeft) > 0
         );
   }

   public PNvNPtqsmPoQxZdf withRotation(float var1, float var2, float var3) {
      return new PNvNPtqsmPoQxZdf(
         this.texture,
         this.x,
         this.y,
         this.size,
         this.explicitWidth,
         this.explicitHeight,
         this.radius,
         this.smoothness,
         this.nearestFilter,
         var1,
         var2,
         var3,
         this.u0,
         this.v0,
         this.u1,
         this.v1,
         this.colorTopLeft,
         this.colorTopRight,
         this.colorBottomRight,
         this.colorBottomLeft
      );
   }

   public PNvNPtqsmPoQxZdf withColor(int var1) {
      return new PNvNPtqsmPoQxZdf(
         this.texture,
         this.x,
         this.y,
         this.size,
         this.explicitWidth,
         this.explicitHeight,
         this.radius,
         this.smoothness,
         this.nearestFilter,
         this.rotationDegrees,
         this.rotationOriginX,
         this.rotationOriginY,
         this.u0,
         this.v0,
         this.u1,
         this.v1,
         var1,
         var1,
         var1,
         var1
      );
   }

   public PNvNPtqsmPoQxZdf withNearestFilter() {
      return new PNvNPtqsmPoQxZdf(
         this.texture,
         this.x,
         this.y,
         this.size,
         this.explicitWidth,
         this.explicitHeight,
         this.radius,
         this.smoothness,
         true,
         this.rotationDegrees,
         this.rotationOriginX,
         this.rotationOriginY,
         this.u0,
         this.v0,
         this.u1,
         this.v1,
         this.colorTopLeft,
         this.colorTopRight,
         this.colorBottomRight,
         this.colorBottomLeft
      );
   }

   public boolean hasExplicitDimensions() {
      return this.explicitWidth > 0.0F && this.explicitHeight > 0.0F;
   }
}
