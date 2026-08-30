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


@esYAbDw
public final class OQaTyTlqxGKXBT {
   public float y;
   public float s;
   public static final float REF_H = 540.0F;
   public static final float REF_W = 960.0F;
   public float w;
   public float mouseY;
   public float x;
   public float mouseX;
   public float h;

   public int accent(int var1) {
      return HQYMOA2zFW.current().accentWithAlpha(var1);
   }

   public static float clamp(float var0, float var1, float var2) {
      return !Float.isFinite(var0) ? var1 : Math.max(var1, Math.min(var2, var0));
   }

   public float u(float var1) {
      return var1 * this.s;
   }

   public void drawShell(float var1) {
      float var2 = clamp(var1, 0.0F, 1.0F);
      GuiRenderUtil.rect(
         0.0F, 0.0F, GuiRenderUtil.getFixedScaledWidth(), GuiRenderUtil.getFixedScaledHeight(), 0.0F, ColorUtil.rgba(0, 0, 0, Math.round(150.0F * var2))
      );
      float var3 = this.u(12.0F);
      float var4 = Math.max(22.0F, HQYMOA2zFW.BLUR_RADIUS);
      int var5 = ColorUtil.rgba(3, 3, 5, Math.round(248.0F * var2));
      if (HudModule.isGlassMode()) {
         HudModule.renderHudBackground(this.x, this.y, this.w, this.h, var3, var4, 1.2F, var5);
      } else {
         GuiRenderUtil.blur(this.x, this.y, this.w, this.h, var3, var4, 1.25F, var5);
      }

      GuiRenderUtil.rect(this.x, this.y, this.w, this.h, var3, ColorUtil.rgba(4, 4, 7, Math.round(200.0F * var2)));
      GuiRenderUtil.outline(this.x, this.y, this.w, this.h, var3, Math.max(1.0F, this.s), ColorUtil.rgba(255, 255, 255, Math.round(24.0F * var2)));
      int var6 = HQYMOA2zFW.current().accentWithAlpha(Math.round(90.0F * var2));
      GuiRenderUtil.rect(this.x + this.u(12.0F), this.y + this.u(42.0F), this.w - this.u(24.0F), Math.max(1.0F, this.s), 0.0F, var6);
   }

   public float px(float var1) {
      return this.x + var1 * this.s;
   }

   public int text(int var1) {
      return HQYMOA2zFW.current().textWithAlpha(var1);
   }

   public float py(float var1) {
      return this.y + var1 * this.s;
   }

   public void begin(float var1, float var2, float var3, float var4) {
      float var5 = GuiRenderUtil.getFixedScaledWidth();
      float var6 = GuiRenderUtil.getFixedScaledHeight();
      float var7 = Math.min(var5 / 960.0F, var6 / 540.0F);
      this.s = clamp(var7, 0.7F, 1.35F);
      this.w = Math.min(var1 * this.s, var5 - 28.0F * this.s);
      this.h = Math.min(var2 * this.s, var6 - 28.0F * this.s);
      float var8 = var1 / var2;
      if (this.w / this.h > var8) {
         this.w = this.h * var8;
      } else {
         this.h = this.w / var8;
      }

      this.x = (var5 - this.w) * 0.5F;
      this.y = (var6 - this.h) * 0.5F;
      this.mouseX = var3;
      this.mouseY = var4;
   }
}
