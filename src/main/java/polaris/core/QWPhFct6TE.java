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
public final class QWPhFct6TE {
   public static final float FIT_RATIO = 0.82F;
   public static final float MAX_UI_SCALE_PERCENT = 200.0F;
   public final float height;
   public static final float DESIGN_HEIGHT = 640.0F;
   public final float y;
   public static final float DESIGN_WIDTH = 1024.0F;
   public static final float SCREEN_MARGIN = 12.0F;
   public static final float MIN_UI_SCALE = 0.525F;
   public static final float MAX_UI_SCALE = 2.1F;
   public static final float MIN_UI_SCALE_PERCENT = 50.0F;
   public final float x;
   public final float scale;
   public final float width;
   public static final float DESIGN_BORDER = 0.5F;

   public QWPhFct6TE(float var1, float var2, float var3, float var4) {
      this.x = var1;
      this.y = var2;
      this.width = var3;
      this.height = var4;
      this.scale = var3 / 1024.0F;
   }

   public float x() {
      return this.x;
   }

   public static float resolveMenuScale(int var0, int var1, float var2) {
      float var3 = Math.max(0.0F, Math.min(1.0F, var2));
      var3 = WBtIutVSO(0.525F, 2.1F, var3);
      float var4 = 1024.0F * var3;
      float var5 = 640.0F * var3;
      float var6 = (var0 - 24.0F) * 0.82F;
      float var7 = (var1 - 24.0F) * 0.82F;
      float var8 = Math.min(1.0F, Math.min(var6 / var4, var7 / var5));
      return Math.max(0.5F, var3 * var8);
   }

   public QWPhFct6TE clampTo(int var1, int var2) {
      float var3 = Math.max(12.0F, Math.min(var1 - this.width - 12.0F, this.x));
      float var4 = Math.max(12.0F, Math.min(var2 - this.height - 12.0F, this.y));
      if (var1 - this.width - 12.0F <= 12.0F) {
         var3 = (var1 - this.width) * 0.5F;
      }

      if (var2 - this.height - 12.0F <= 12.0F) {
         var4 = (var2 - this.height) * 0.5F;
      }

      return new QWPhFct6TE(var3, var4, this.width, this.height);
   }

   public static float WBtIutVSO(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   public MXFrtelaJAOaPtuVuL content() {
      return new MXFrtelaJAOaPtuVuL(this.x, this.y, this.width, this.height);
   }

   public QWPhFct6TE at(float var1, float var2) {
      return new QWPhFct6TE(var1, var2, this.width, this.height);
   }

   public float unit(float var1) {
      return var1 * this.scale;
   }

   public float centerY() {
      return this.y + this.height * 0.5F;
   }

   public float width() {
      return this.width;
   }

   public float height() {
      return this.height;
   }

   public float scale() {
      return this.scale;
   }

   public MXFrtelaJAOaPtuVuL footer() {
      return new MXFrtelaJAOaPtuVuL(this.x, this.y + this.height - 44.0F * this.scale, this.width, 44.0F * this.scale);
   }

   public float y() {
      return this.y;
   }

   public static QWPhFct6TE centered(int var0, int var1, float var2) {
      float var3 = resolveMenuScale(var0, var1, var2);
      float var4 = 1024.0F * var3;
      float var5 = 640.0F * var3;
      return new QWPhFct6TE((var0 - var4) * 0.5F, (var1 - var5) * 0.5F, var4, var5);
   }

   public float centerX() {
      return this.x + this.width * 0.5F;
   }

   public MXFrtelaJAOaPtuVuL header() {
      return new MXFrtelaJAOaPtuVuL(this.x, this.y, this.width, 56.0F * this.scale);
   }
}
