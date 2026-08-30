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
import java.util.Objects;

@Ml5nP
@VaQXV
@nGBvL
@esYAbDw
public final class B1FkJBSGtXLmHCn6nG {
   public final float glassDistortion;
   public final float glassStrength;
   public final Color background;
   public final boolean shine;
   public final float rounding;
   public final Color text;
   public final float opacity;
   public final Color accent;
   public final float blurRadius;
   public final OtwE5WEsMJpsgf style;
   public final float shineIntensity;
   public final Color outline;

   public B1FkJBSGtXLmHCn6nG(
      Color var1,
      Color var2,
      Color var3,
      Color var4,
      OtwE5WEsMJpsgf var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      boolean var11,
      float var12
   ) {
      this.accent = TPMgiL(var1, new Color(120, 180, 255));
      this.background = TPMgiL(var2, new Color(7, 7, 9));
      this.text = TPMgiL(var3, Color.WHITE);
      this.outline = TPMgiL(var4, deriveOutline(this.accent));
      this.style = var5 == null ? OtwE5WEsMJpsgf.BLUR : var5;
      this.blurRadius = HpahpzSWhYo(var6, 0.0F, 60.0F);
      this.opacity = HpahpzSWhYo(var7, 0.2F, 1.0F);
      this.rounding = HpahpzSWhYo(var8, 0.0F, 16.0F);
      this.glassStrength = HpahpzSWhYo(var9, 1.0F, 100.0F);
      this.glassDistortion = HpahpzSWhYo(var10, -0.2F, 0.2F);
      this.shine = var11;
      this.shineIntensity = HpahpzSWhYo(var12, 0.0F, 1.0F);
   }

   public B1FkJBSGtXLmHCn6nG withGlassStrength(float var1) {
      return this.sYqYKUDhghtC(
         this.accent,
         this.background,
         this.text,
         this.outline,
         this.style,
         this.blurRadius,
         this.opacity,
         this.rounding,
         var1,
         this.glassDistortion,
         this.shine,
         this.shineIntensity
      );
   }

   public B1FkJBSGtXLmHCn6nG withStyle(OtwE5WEsMJpsgf var1) {
      return this.sYqYKUDhghtC(
         this.accent,
         this.background,
         this.text,
         this.outline,
         var1,
         this.blurRadius,
         this.opacity,
         this.rounding,
         this.glassStrength,
         this.glassDistortion,
         this.shine,
         this.shineIntensity
      );
   }

   public static B1FkJBSGtXLmHCn6nG defaults() {
      Color var0 = new Color(120, 180, 255);
      return new B1FkJBSGtXLmHCn6nG(
         var0, new Color(5, 5, 8), Color.WHITE, deriveOutline(var0), OtwE5WEsMJpsgf.BLUR, 26.0F, 0.94F, 7.0F, 25.0F, 0.08F, true, 0.32F
      );
   }

   public B1FkJBSGtXLmHCn6nG withShineIntensity(float var1) {
      return this.sYqYKUDhghtC(
         this.accent,
         this.background,
         this.text,
         this.outline,
         this.style,
         this.blurRadius,
         this.opacity,
         this.rounding,
         this.glassStrength,
         this.glassDistortion,
         this.shine,
         var1
      );
   }

   public B1FkJBSGtXLmHCn6nG sYqYKUDhghtC(
      Color var1,
      Color var2,
      Color var3,
      Color var4,
      OtwE5WEsMJpsgf var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      boolean var11,
      float var12
   ) {
      return new B1FkJBSGtXLmHCn6nG(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   public B1FkJBSGtXLmHCn6nG copy() {
      return this.sYqYKUDhghtC(
         this.accent,
         this.background,
         this.text,
         this.outline,
         this.style,
         this.blurRadius,
         this.opacity,
         this.rounding,
         this.glassStrength,
         this.glassDistortion,
         this.shine,
         this.shineIntensity
      );
   }

   public static Color additionalFromBackground(Color var0) {
      Color var1 = TPMgiL(var0, new Color(7, 7, 9));
      return new Color(Math.min(255, var1.getRed() + 10), Math.min(255, var1.getGreen() + 10), Math.min(255, var1.getBlue() + 12));
   }

   public B1FkJBSGtXLmHCn6nG withBackground(Color var1) {
      return this.sYqYKUDhghtC(
         this.accent,
         TPMgiL(var1, this.background),
         this.text,
         this.outline,
         this.style,
         this.blurRadius,
         this.opacity,
         this.rounding,
         this.glassStrength,
         this.glassDistortion,
         this.shine,
         this.shineIntensity
      );
   }

   public B1FkJBSGtXLmHCn6nG withGlassDistortion(float var1) {
      return this.sYqYKUDhghtC(
         this.accent,
         this.background,
         this.text,
         this.outline,
         this.style,
         this.blurRadius,
         this.opacity,
         this.rounding,
         this.glassStrength,
         var1,
         this.shine,
         this.shineIntensity
      );
   }

   public B1FkJBSGtXLmHCn6nG withRounding(float var1) {
      return this.sYqYKUDhghtC(
         this.accent,
         this.background,
         this.text,
         this.outline,
         this.style,
         this.blurRadius,
         this.opacity,
         var1,
         this.glassStrength,
         this.glassDistortion,
         this.shine,
         this.shineIntensity
      );
   }

   @Override
   public int hashCode() {
      return Objects.hash(JCUmlLmVt(this.accent), JCUmlLmVt(this.background), this.style, this.blurRadius, this.opacity, this.rounding);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof B1FkJBSGtXLmHCn6nG var2)
            ? false
            : Float.compare(var2.blurRadius, this.blurRadius) == 0
               && Float.compare(var2.opacity, this.opacity) == 0
               && Float.compare(var2.rounding, this.rounding) == 0
               && Float.compare(var2.glassStrength, this.glassStrength) == 0
               && Float.compare(var2.glassDistortion, this.glassDistortion) == 0
               && this.shine == var2.shine
               && Float.compare(var2.shineIntensity, this.shineIntensity) == 0
               && Objects.equals(JCUmlLmVt(this.accent), JCUmlLmVt(var2.accent))
               && Objects.equals(JCUmlLmVt(this.background), JCUmlLmVt(var2.background))
               && this.style == var2.style;
      }
   }

   public B1FkJBSGtXLmHCn6nG withOpacity(float var1) {
      return this.sYqYKUDhghtC(
         this.accent,
         this.background,
         this.text,
         this.outline,
         this.style,
         this.blurRadius,
         var1,
         this.rounding,
         this.glassStrength,
         this.glassDistortion,
         this.shine,
         this.shineIntensity
      );
   }

   public B1FkJBSGtXLmHCn6nG withBlurRadius(float var1) {
      return this.sYqYKUDhghtC(
         this.accent,
         this.background,
         this.text,
         this.outline,
         this.style,
         var1,
         this.opacity,
         this.rounding,
         this.glassStrength,
         this.glassDistortion,
         this.shine,
         this.shineIntensity
      );
   }

   public static Color deriveOutline(Color var0) {
      Color var1 = TPMgiL(var0, new Color(120, 180, 255));
      return new Color(Math.min(255, 40 + var1.getRed() / 6), Math.min(255, 46 + var1.getGreen() / 6), Math.min(255, 58 + var1.getBlue() / 6));
   }

   public static Color TPMgiL(Color var0, Color var1) {
      return var0 == null ? var1 : var0;
   }

   public B1FkJBSGtXLmHCn6nG withAccent(Color var1) {
      Color var2 = TPMgiL(var1, this.accent);
      return this.sYqYKUDhghtC(
         var2,
         this.background,
         this.text,
         deriveOutline(var2),
         this.style,
         this.blurRadius,
         this.opacity,
         this.rounding,
         this.glassStrength,
         this.glassDistortion,
         this.shine,
         this.shineIntensity
      );
   }

   public static float HpahpzSWhYo(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public static int JCUmlLmVt(Color var0) {
      return var0.getRGB() & 16777215;
   }

   public B1FkJBSGtXLmHCn6nG withShine(boolean var1) {
      return this.sYqYKUDhghtC(
         this.accent,
         this.background,
         this.text,
         this.outline,
         this.style,
         this.blurRadius,
         this.opacity,
         this.rounding,
         this.glassStrength,
         this.glassDistortion,
         var1,
         this.shineIntensity
      );
   }
}
