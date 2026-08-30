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


import java.awt.Color;

@esYAbDw
@nGBvL
@dtp3NYrM8Z
@VaQXV
public final class HQYMOA2zFW {
   public static final float BLUR_SMOOTHNESS = 1.2F;
   public int accentColorRgb;
   public int outlineColor;
   public static final HQYMOA2zFW INSTANCE = new HQYMOA2zFW();
   public float hudOpacity;
   public static float BLUR_RADIUS = 26.0F;
   public float blurStrength;
   public boolean colorFromStatuses;
   public int additionalColor;
   public int backgroundColor;
   public int accentColor;
   public int textColor;
   public float hudRounding;

   public HQYMOA2zFW() {
      this.ERHsUc7T(B1FkJBSGtXLmHCn6nG.defaults());
   }

   public Color accentColor() {
      return new Color(this.accentColorRgb);
   }

   public int outlineWithAlpha(int var1) {
      return hsi3oTgx(this.outlineColor, var1);
   }

   public static int Sk1XvfSowMhR(Color var0) {
      Color var1 = var0 == null ? Color.WHITE : var0;
      return new Color(var1.getRed(), var1.getGreen(), var1.getBlue()).getRGB();
   }

   public static HQYMOA2zFW current() {
      INSTANCE.FlBnD3g();
      return INSTANCE;
   }

   public Color additionalColor() {
      return new Color(this.additionalColor, true);
   }

   public Color textColor() {
      return new Color(this.textColor, true);
   }

   public Color outlineColor() {
      return new Color(this.outlineColor, true);
   }

   public Color backgroundColor() {
      return new Color(this.backgroundColor, true);
   }

   public int backgroundWithAlpha(int var1) {
      return hsi3oTgx(this.backgroundColor, var1);
   }

   public int accentWithAlpha(int var1) {
      return hsi3oTgx(this.accentColor, var1);
   }

   public void ERHsUc7T(B1FkJBSGtXLmHCn6nG var1) {
      if (var1 == null) {
         var1 = B1FkJBSGtXLmHCn6nG.defaults();
      }

      this.accentColor = eDjx243xe(var1.accent, 255);
      this.accentColorRgb = Sk1XvfSowMhR(var1.accent);
      this.backgroundColor = eDjx243xe(var1.background, 255);
      this.additionalColor = eDjx243xe(B1FkJBSGtXLmHCn6nG.additionalFromBackground(var1.background), 255);
      this.textColor = eDjx243xe(var1.text, 255);
      this.outlineColor = eDjx243xe(var1.outline, 255);
      this.hudRounding = var1.rounding;
      this.blurStrength = var1.blurRadius;
      this.hudOpacity = var1.opacity;
      this.colorFromStatuses = false;
      BLUR_RADIUS = var1.blurRadius;
   }

   public static int eDjx243xe(Color var0, int var1) {
      Color var2 = var0 == null ? Color.WHITE : var0;
      return ColorUtil.rgba(var2.getRed(), var2.getGreen(), var2.getBlue(), Math.max(0, Math.min(255, var1)));
   }

   public int textWithAlpha(int var1) {
      return hsi3oTgx(this.textColor, var1);
   }

   public int additionalWithAlpha(int var1) {
      return hsi3oTgx(this.additionalColor, var1);
   }

   public static int hsi3oTgx(int var0, int var1) {
      return var0 & 16777215 | Math.max(0, Math.min(255, var1)) << 24;
   }

   public void FlBnD3g() {
      try {
         this.ERHsUc7T(mxTJbLZB2KW.get().active());
      } catch (Throwable var2) {
      }
   }
}
