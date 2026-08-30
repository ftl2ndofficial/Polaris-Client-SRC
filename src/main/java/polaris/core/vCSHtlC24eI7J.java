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
@esYAbDw
@Ml5nP
@VaQXV
public final class vCSHtlC24eI7J {
   public static final float SCREEN_MARGIN = 4.0F;
   public final float defaultY;
   public boolean locked;
   public float hitExpandTop;
   public float pointerOffsetY;
   public boolean visible;
   public boolean moving;
   public int order;
   public static final float DEFAULT_MIN_HEIGHT = 12.0F;
   public float width = 12.0F;
   public static final float SNAP_DISTANCE = 6.0F;
   public float x;
   public float hitExpandLeft;
   public final float defaultX;
   public float targetY;
   public float minHeight;
   public float height = 12.0F;
   public final String id;
   public final String title;
   public float pointerOffsetX;
   public float minWidth = 12.0F;
   public static final float DEFAULT_MIN_WIDTH = 12.0F;
   public float targetX;
   public float hitExpandRight;
   public float y;
   public float hitExpandBottom;

   public vCSHtlC24eI7J(String var1, String var2, float var3, float var4, int var5) {
      this.minHeight = 12.0F;
      this.visible = true;
      this.id = var1;
      this.title = var2;
      this.defaultX = var3;
      this.defaultY = var4;
      this.targetX = var3;
      this.targetY = var4;
      this.x = var3;
      this.y = var4;
      this.order = var5;
   }

   public float KkEAtJnb(q2y9iFDJBK8G0EVxSF var1, float var2) {
      return FglqwrsWE8d(var2, 4.0F + this.hitExpandTop, Math.max(4.0F + this.hitExpandTop, var1.height() - this.height - this.hitExpandBottom - 4.0F));
   }

   public vCSHtlC24eI7J position(float var1, float var2) {
      if (Float.isFinite(var1)) {
         this.targetX = var1;
         this.x = var1;
      }

      if (Float.isFinite(var2)) {
         this.targetY = var2;
         this.y = var2;
      }

      return this;
   }

   public float y() {
      return this.y;
   }

   public HgjXgmXcnCqmzz dragBounds() {
      return new HgjXgmXcnCqmzz(
         this.x - this.hitExpandLeft,
         this.y - this.hitExpandTop,
         this.width + this.hitExpandLeft + this.hitExpandRight,
         this.height + this.hitExpandTop + this.hitExpandBottom
      );
   }

   public float x() {
      return this.x;
   }

   public void endMove() {
      this.moving = false;
   }

   public void tickMotion(float var1) {
      if (!this.moving) {
         float var2 = Math.min(1.0F, Math.max(0.0F, var1) * 16.0F);
         this.x = this.x + (this.targetX - this.x) * var2;
         this.y = this.y + (this.targetY - this.y) * var2;
         if (Math.abs(this.targetX - this.x) < 0.15F) {
            this.x = this.targetX;
         }

         if (Math.abs(this.targetY - this.y) < 0.15F) {
            this.y = this.targetY;
         }
      }
   }

   public int order() {
      return this.order;
   }

   public static float FglqwrsWE8d(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public void applyState(float var1, float var2, float var3, float var4, boolean var5, int var6) {
      this.position(var1, var2);
      this.size(var3, var4);
      this.visible = var5;
      this.order = var6;
   }

   public vCSHtlC24eI7J hitExpansion(float var1, float var2, float var3, float var4) {
      this.hitExpandLeft = e5KNZWAzj(var1);
      this.hitExpandTop = e5KNZWAzj(var2);
      this.hitExpandRight = e5KNZWAzj(var3);
      this.hitExpandBottom = e5KNZWAzj(var4);
      return this;
   }

   public boolean visible() {
      return this.visible;
   }

   public boolean locked() {
      return this.locked;
   }

   public vCSHtlC24eI7J resetPosition() {
      return this.position(this.defaultX, this.defaultY);
   }

   public vCSHtlC24eI7J visible(boolean var1) {
      this.visible = var1;
      return this;
   }

   public float vRXVVT(q2y9iFDJBK8G0EVxSF var1, float var2) {
      return FglqwrsWE8d(var2, 4.0F + this.hitExpandLeft, Math.max(4.0F + this.hitExpandLeft, var1.width() - this.width - this.hitExpandRight - 4.0F));
   }

   public void order(int var1) {
      this.order = var1;
   }

   public float targetY() {
      return this.targetY;
   }

   public vCSHtlC24eI7J size(float var1, float var2) {
      if (Float.isFinite(var1)) {
         this.width = Math.max(this.minWidth, var1);
      }

      if (Float.isFinite(var2)) {
         this.height = Math.max(this.minHeight, var2);
      }

      return this;
   }

   public static float e5KNZWAzj(float var0) {
      return Float.isFinite(var0) ? Math.max(0.0F, var0) : 0.0F;
   }

   public float width() {
      return this.width;
   }

   public vCSHtlC24eI7J minimumSize(float var1, float var2) {
      if (Float.isFinite(var1)) {
         this.minWidth = Math.max(1.0F, var1);
      }

      if (Float.isFinite(var2)) {
         this.minHeight = Math.max(1.0F, var2);
      }

      return this.size(this.width, this.height);
   }

   public String title() {
      return this.title;
   }

   public void commitClamp(q2y9iFDJBK8G0EVxSF var1) {
      if (var1 != null && var1.valid()) {
         this.targetX = this.vRXVVT(var1, this.targetX);
         this.targetY = this.KkEAtJnb(var1, this.targetY);
         this.x = this.targetX;
         this.y = this.targetY;
      }
   }

   public void clamp(q2y9iFDJBK8G0EVxSF var1) {
      if (var1 != null && var1.valid()) {
         this.targetX = this.vRXVVT(var1, this.targetX);
         this.targetY = this.KkEAtJnb(var1, this.targetY);
         if (this.moving) {
            this.x = this.targetX;
            this.y = this.targetY;
         }
      }
   }

   public boolean hit(float var1, float var2, float var3) {
      return this.visible && !this.locked && this.dragBounds().contains(var1, var2, var3);
   }

   public vCSHtlC24eI7J animateTo(float var1, float var2) {
      if (Float.isFinite(var1)) {
         this.targetX = var1;
      }

      if (Float.isFinite(var2)) {
         this.targetY = var2;
      }

      return this;
   }

   public float height() {
      return this.height;
   }

   public void moveTo(float var1, float var2, q2y9iFDJBK8G0EVxSF var3) {
      if (this.moving) {
         this.targetX = var1 - this.pointerOffsetX;
         this.targetY = var2 - this.pointerOffsetY;
         this.x = this.targetX;
         this.y = this.targetY;
         this.RELwnN(var3);
         this.commitClamp(var3);
      }
   }

   public String id() {
      return this.id;
   }

   public float targetX() {
      return this.targetX;
   }

   public vCSHtlC24eI7J locked(boolean var1) {
      this.locked = var1;
      if (var1) {
         this.moving = false;
      }

      return this;
   }

   public boolean moving() {
      return this.moving;
   }

   public void RELwnN(q2y9iFDJBK8G0EVxSF var1) {
      if (var1 != null && var1.valid()) {
         float var2 = var1.width() - this.width - this.hitExpandRight - 4.0F;
         float var3 = var1.height() - this.height - this.hitExpandBottom - 4.0F;
         float var4 = (var1.width() - this.width - this.hitExpandRight + this.hitExpandLeft) * 0.5F;
         float var5 = (var1.height() - this.height - this.hitExpandBottom + this.hitExpandTop) * 0.5F;
         if (Math.abs(this.targetX - (4.0F + this.hitExpandLeft)) <= 6.0F) {
            this.targetX = 4.0F + this.hitExpandLeft;
         } else if (Math.abs(this.targetX - var2) <= 6.0F) {
            this.targetX = var2;
         } else if (Math.abs(this.targetX - var4) <= 6.0F) {
            this.targetX = var4;
         }

         if (Math.abs(this.targetY - (4.0F + this.hitExpandTop)) <= 6.0F) {
            this.targetY = 4.0F + this.hitExpandTop;
         } else if (Math.abs(this.targetY - var3) <= 6.0F) {
            this.targetY = var3;
         } else if (Math.abs(this.targetY - var5) <= 6.0F) {
            this.targetY = var5;
         }
      }
   }

   public HgjXgmXcnCqmzz bounds() {
      return new HgjXgmXcnCqmzz(this.x, this.y, this.width, this.height);
   }

   public void beginMove(float var1, float var2) {
      this.moving = true;
      this.pointerOffsetX = var1 - this.x;
      this.pointerOffsetY = var2 - this.y;
   }
}
