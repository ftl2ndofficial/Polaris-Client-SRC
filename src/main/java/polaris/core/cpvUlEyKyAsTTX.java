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
public class cpvUlEyKyAsTTX {
   public float alpha;
   public int color;
   public IJkdyICs4vs1ao glintMode;
   public boolean showCount;
   public boolean showDurability;
   public float glintStrength;

   public cpvUlEyKyAsTTX(float alpha, int color, IJkdyICs4vs1ao glintMode, boolean showCount, boolean showDurability, float glintStrength) {
      this.alpha = alpha;
      this.color = color;
      this.glintMode = glintMode;
      this.showCount = showCount;
      this.showDurability = showDurability;
      this.glintStrength = glintStrength;
   }
   public cpvUlEyKyAsTTX() {}

   public float alpha() { return this.alpha; }
   public int color() { return this.color; }
   public IJkdyICs4vs1ao glintMode() { return this.glintMode; }
   public boolean showCount() { return this.showCount; }
   public boolean showDurability() { return this.showDurability; }
   public float glintStrength() { return this.glintStrength; }

   public static final cpvUlEyKyAsTTX DEFAULTS = new cpvUlEyKyAsTTX(1.0F, -1, IJkdyICs4vs1ao.AUTO, true, true, 0.62F);
   public static final cpvUlEyKyAsTTX NO_DECORATIONS = new cpvUlEyKyAsTTX(1.0F, -1, IJkdyICs4vs1ao.AUTO, false, false, 0.62F);
   public static final cpvUlEyKyAsTTX COUNT_NO_DURABILITY = new cpvUlEyKyAsTTX(1.0F, -1, IJkdyICs4vs1ao.AUTO, true, false, 0.62F);

   

   public cpvUlEyKyAsTTX glintStrength(float var1) {
      return new cpvUlEyKyAsTTX(this.alpha, this.color, this.glintMode, this.showCount, this.showDurability, var1);
   }

   public cpvUlEyKyAsTTX alpha(float var1) {
      return new cpvUlEyKyAsTTX(var1, this.color, this.glintMode, this.showCount, this.showDurability, this.glintStrength);
   }

   public cpvUlEyKyAsTTX count(boolean var1) {
      return new cpvUlEyKyAsTTX(this.alpha, this.color, this.glintMode, var1, this.showDurability, this.glintStrength);
   }

   public cpvUlEyKyAsTTX color(int var1) {
      return new cpvUlEyKyAsTTX(this.alpha, var1, this.glintMode, this.showCount, this.showDurability, this.glintStrength);
   }

   public cpvUlEyKyAsTTX durability(boolean var1) {
      return new cpvUlEyKyAsTTX(this.alpha, this.color, this.glintMode, this.showCount, var1, this.glintStrength);
   }

   public static cpvUlEyKyAsTTX countNoDurability(float var0) {
      return var0 >= 0.999F ? COUNT_NO_DURABILITY : new cpvUlEyKyAsTTX(var0, -1, IJkdyICs4vs1ao.AUTO, true, false, 0.62F);
   }

   public static cpvUlEyKyAsTTX noDecorations(float var0) {
      return var0 >= 0.999F ? NO_DECORATIONS : new cpvUlEyKyAsTTX(var0, -1, IJkdyICs4vs1ao.AUTO, false, false, 0.62F);
   }

   public static int AkJmvNm(int var0) {
      return (var0 & 0xFF000000) == 0 && (var0 & 16777215) != 0 ? var0 | 0xFF000000 : var0;
   }

   public static cpvUlEyKyAsTTX decorated(float var0) {
      return var0 >= 0.999F ? DEFAULTS : new cpvUlEyKyAsTTX(var0, -1, IJkdyICs4vs1ao.AUTO, true, true, 0.62F);
   }

   public static cpvUlEyKyAsTTX defaults() {
      return DEFAULTS;
   }

   public cpvUlEyKyAsTTX glint(IJkdyICs4vs1ao var1) {
      return new cpvUlEyKyAsTTX(this.alpha, this.color, var1, this.showCount, this.showDurability, this.glintStrength);
   }

   public static float HJGKQoJeY(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }
}
