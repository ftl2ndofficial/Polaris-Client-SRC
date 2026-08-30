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
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphMetrics;
import java.awt.font.GlyphVector;
import java.awt.font.LineMetrics;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

@SRt3sbY
@nGBvL
@VaQXV
public final class eHzhmzCQ5qiZAhhAdQ implements AutoCloseable {
   public final int oversample;
   public final Map<String, Float> widths;
   public final XZkFBwSgxfWXewqP family;
   public final Map<String, zcTAuUqSLuUeDQXWQF> layouts;
   public final Map<String, Font> physicalFonts;
   public final float spaceAdvance;
   public final List<rv7aPxym0rygnGWTwz> pages;
   public final float ascent;
   public final float lineHeight;
   public final Map<VASVNdAAlxgv, efkYaMLmOESS> glyphs = new HashMap<>();
   public final FontRenderContext renderContext;
   public final float size;
   public final int glyphPadding;

   public eHzhmzCQ5qiZAhhAdQ(XZkFBwSgxfWXewqP var1, float var2) {
      this.physicalFonts = new HashMap<>();
      this.layouts = new LinkedHashMap<String, zcTAuUqSLuUeDQXWQF>(256, 0.75F, true) {
         @Override
         public boolean removeEldestEntry(Entry<String, zcTAuUqSLuUeDQXWQF> var1) {
            return this.size() > 2048;
         }
      };
      this.widths = new LinkedHashMap<String, Float>(256, 0.75F, true) {
         @Override
         public boolean removeEldestEntry(Entry<String, Float> var1) {
            return this.size() > 2048;
         }
      };
      this.pages = new ArrayList<>();
      this.family = var1;
      this.size = var2;
      this.oversample = RexiEMwZNIPU.oversampleFor(var2);
      this.glyphPadding = RexiEMwZNIPU.glyphPadding(this.oversample);
      this.renderContext = new FontRenderContext(new AffineTransform(), RenderingHints.VALUE_TEXT_ANTIALIAS_ON, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
      Font var3 = var1.primary().deriveFont(0, var2 * this.oversample);
      LineMetrics var4 = var3.getLineMetrics("Mg", this.renderContext);
      this.ascent = var4.getAscent() / this.oversample;
      this.lineHeight = Math.max(var2, var4.getHeight() / this.oversample);
      this.spaceAdvance = Math.max(var3.createGlyphVector(this.renderContext, " ").getGlyphMetrics(0).getAdvance() / this.oversample, var2 * 0.25F);
   }

   public static boolean P9rKAgAU(Font var0, Font var1) {
      return var0 == var1 || var0 != null && var0.equals(var1);
   }

   public zcTAuUqSLuUeDQXWQF layout(String var1) {
      return var1 != null && !var1.isEmpty() ? this.layouts.computeIfAbsent(var1, this::pfJrJPd) : zcTAuUqSLuUeDQXWQF.EMPTY;
   }

   public float lineHeight() {
      return this.lineHeight;
   }

   public Font fontFor(int var1) {
      return this.family.resolve(var1);
   }

   public float width(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         zcTAuUqSLuUeDQXWQF var2 = this.layouts.get(var1);
         return var2 != null ? var2.width() : this.widths.computeIfAbsent(var1, this::UOidb5Ic);
      } else {
         return 0.0F;
      }
   }

   public void Mggj1jakH3hh(BufferedImage var1) {
      float var2 = RexiEMwZNIPU.coverageWeight(this.size);
      if (!(var2 <= 0.0F)) {
         int var3 = var1.getWidth();
         int var4 = var1.getHeight();
         int[] var5 = var1.getRGB(0, 0, var3, var4, null, 0, var3);
         int[] var6 = (int[])var5.clone();

         for (int var7 = 1; var7 < var4 - 1; var7++) {
            int var8 = var7 * var3;

            for (int var9 = 1; var9 < var3 - 1; var9++) {
               int var10 = var8 + var9;
               int var11 = var5[var10] >>> 24 & 0xFF;
               int var12 = var11;
               var12 = Math.max(var12, var5[var10 - 1] >>> 24 & 0xFF);
               var12 = Math.max(var12, var5[var10 + 1] >>> 24 & 0xFF);
               var12 = Math.max(var12, var5[var10 - var3] >>> 24 & 0xFF);
               var12 = Math.max(var12, var5[var10 + var3] >>> 24 & 0xFF);
               var12 = Math.max(var12, var5[var10 - var3 - 1] >>> 24 & 0xFF);
               var12 = Math.max(var12, var5[var10 - var3 + 1] >>> 24 & 0xFF);
               var12 = Math.max(var12, var5[var10 + var3 - 1] >>> 24 & 0xFF);
               var12 = Math.max(var12, var5[var10 + var3 + 1] >>> 24 & 0xFF);
               int var13 = Math.min(255, Math.round(var11 + (var12 - var11) * var2));
               var6[var10] = var13 << 24 | 16777215;
            }
         }

         var1.setRGB(0, 0, var3, var4, var6, 0, var3);
      }
   }

   public efkYaMLmOESS glyph(int var1) {
      if (var1 == 9) {
         efkYaMLmOESS var7 = this.glyph(32);
         return var7.withAdvance(var7.advance() * 4.0F);
      } else {
         Font var2 = this.family.resolve(var1);
         Font var3 = this.pvCVtYSQyZ(var2);
         GlyphVector var4 = var3.createGlyphVector(this.renderContext, new String(Character.toChars(var1)));
         int var5 = var4.getGlyphCode(0);
         float var6 = var4.getGlyphMetrics(0).getAdvance() / this.oversample;
         return this.SbULqFAx4i3v(var2, var5, var6);
      }
   }

   public djAtNwWCwA layoutRun(Font var1, String var2) {
      if (var2 != null && !var2.isEmpty()) {
         Font var3 = this.pvCVtYSQyZ(var1);
         char[] var4 = var2.toCharArray();
         int var5 = new Bidi(var2, -2).isRightToLeft() ? 1 : 0;
         GlyphVector var6 = var3.layoutGlyphVector(this.renderContext, var4, 0, var4.length, var5);
         int var7 = var6.getNumGlyphs();
         if (var7 == 0) {
            return djAtNwWCwA.EMPTY;
         }

         ArrayList var8 = new ArrayList(var7);
         float var9 = 0.0F;
         float var10 = 0.0F;

         for (int var11 = 0; var11 < var7; var11++) {
            Point2D var12 = var6.getGlyphPosition(var11);
            Point2D var13 = var6.getGlyphPosition(var11 + 1);
            float var14 = (float)var12.getX() / this.oversample;
            float var15 = (float)var12.getY() / this.oversample;
            float var16 = Math.abs((float)(var13.getX() - var12.getX()) / this.oversample);
            efkYaMLmOESS var17 = this.SbULqFAx4i3v(var1, var6.getGlyphCode(var11), var16);
            if (var17.drawable()) {
               var9 = Math.min(var9, var14 + var17.xOffset());
               var10 = Math.max(var10, var14 + var17.xOffset() + var17.width());
            } else {
               var10 = Math.max(var10, var14 + var17.advance());
            }

            var8.add(new vonZwMwN1oq(var17, var14, var15));
         }

         float var18 = Math.max(Math.abs((float)var6.getGlyphPosition(var7).getX() / this.oversample), var10 - var9);
         float var19 = var9 < 0.0F ? -var9 : 0.0F;
         if (var19 > 0.0F) {
            ArrayList var20 = new ArrayList(var8.size());

            for (Object var22Obj : (List<?>)var8) { vonZwMwN1oq var22 = (vonZwMwN1oq) var22Obj;
               var20.add(new vonZwMwN1oq(var22.glyph(), var22.x + var19, var22.y));
            }

            var8 = var20;
            var18 += var19;
         }

         return new djAtNwWCwA(var8, var18);
      } else {
         return djAtNwWCwA.EMPTY;
      }
   }

   public Font pvCVtYSQyZ(Font var1) {
      String var2 = XZkFBwSgxfWXewqP.fontKey(var1);
      return this.physicalFonts.computeIfAbsent(var2, var2x -> var1.deriveFont(0, this.size * this.oversample));
   }

   public float ZIG9ULFfSnY(Font var1, String var2) {
      if (var2 != null && !var2.isEmpty()) {
         Font var3 = this.pvCVtYSQyZ(var1);
         char[] var4 = var2.toCharArray();
         int var5 = new Bidi(var2, -2).isRightToLeft() ? 1 : 0;
         GlyphVector var6 = var3.layoutGlyphVector(this.renderContext, var4, 0, var4.length, var5);
         int var7 = var6.getNumGlyphs();
         if (var7 == 0) {
            return 0.0F;
         }

         float var8 = Math.abs((float)var6.getGlyphPosition(var7).getX() / this.oversample);
         return var8 > 0.0F ? var8 : (float)var3.getStringBounds(var2, this.renderContext).getWidth() / this.oversample;
      } else {
         return 0.0F;
      }
   }

   public zcTAuUqSLuUeDQXWQF pfJrJPd(String var1) {
      LinkedHashMap<Object, List<LntBFtxDDkr38Q>> var2 = new LinkedHashMap<>();
      float var3 = 0.0F;
      float var4 = 0.0F;
      float var5 = 0.0F;
      float var6 = this.ascent;
      int var7 = 0;

      while (var7 < var1.length()) {
         int var8 = var1.codePointAt(var7);
         if (var8 == 10) {
            var7 += Character.charCount(var8);
            var5 = Math.max(var5, var3);
            var3 = 0.0F;
            var4 += this.lineHeight;
         } else if (var8 == 9) {
            var7 += Character.charCount(var8);
            var3 += this.glyph(9).advance();
         } else if (Character.isISOControl(var8)) {
            var7 += Character.charCount(var8);
         } else {
            Font var9 = this.fontFor(var8);
            int var10 = var7;
            var7 += Character.charCount(var8);

            while (var7 < var1.length()) {
               int var11 = var1.codePointAt(var7);
               if (var11 == 10 || var11 == 9 || Character.isISOControl(var11)) {
                  break;
               }

               Font var12 = this.fontFor(var11);
               if (!P9rKAgAU(var9, var12)) {
                  break;
               }

               var7 += Character.charCount(var11);
            }

            djAtNwWCwA var23 = this.layoutRun(var9, var1.substring(var10, var7));

            for (vonZwMwN1oq var13 : var23.glyphs()) {
               efkYaMLmOESS var14 = var13.glyph();
               if (var14.drawable()) {
                  float var15 = var3 + var13.x + var14.xOffset();
                  float var16 = var6 + var4 + var13.y + var14.yOffset();
                  float var17 = var15 + var14.width();
                  float var18 = var16 + var14.height();
                  ((List<LntBFtxDDkr38Q>)var2.computeIfAbsent(var14.page(), var0 -> new ArrayList<>()))
                     .add(new LntBFtxDDkr38Q(var14.page(), var15, var16, var17, var18, var14.u0(), var14.v0(), var14.u1(), var14.v1()));
               }
            }

            var3 += var23.advance();
         }
      }

      var5 = Math.max(var5, var3);
      ArrayList var20 = new ArrayList(var2.size());

      for (Map.Entry var22 : ((Map<?,?>)var2).entrySet()) {
         var20.add(new gtPjuhqYDbW8Tz((rv7aPxym0rygnGWTwz)var22.getKey(), (List<LntBFtxDDkr38Q>)var22.getValue()));
      }

      return new zcTAuUqSLuUeDQXWQF(var20, var5, var4 + this.lineHeight);
   }

   public efkYaMLmOESS U0z3wFOxKx(Font var1, int var2, float var3) {
      Font var4 = this.pvCVtYSQyZ(var1);
      GlyphVector var5 = var4.createGlyphVector(this.renderContext, new int[]{var2});
      GlyphMetrics var6 = var5.getGlyphMetrics(0);
      float var7 = Math.max(var3 > 0.0F ? var3 : var6.getAdvance() / this.oversample, 0.0F);
      Rectangle var8 = var5.getPixelBounds(this.renderContext, 0.0F, 0.0F);
      if (var8.width > 0 && var8.height > 0) {
         int var9 = var8.width + this.glyphPadding * 2;
         int var10 = var8.height + this.glyphPadding * 2;
         if (var9 > 0 && var10 > 0 && var9 <= 2048 && var10 <= 2048) {
            BufferedImage var11 = new BufferedImage(var9, var10, 2);
            Graphics2D var12 = var11.createGraphics();
            var12.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            var12.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
            var12.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            var12.setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
            var12.setRenderingHint(RenderingHints.KEY_COLOR_RENDERING, RenderingHints.VALUE_COLOR_RENDER_QUALITY);
            var12.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
            var12.setColor(Color.WHITE);
            var12.drawGlyphVector(var5, this.glyphPadding - var8.x, this.glyphPadding - var8.y);
            var12.dispose();
            this.Mggj1jakH3hh(var11);
            wSpWdvEvntioaYAB var13 = this.Pk1wXqUbqhDm(var9, var10);
            if (var13 == null) {
               return efkYaMLmOESS.empty(var7);
            }

            var13.page().copy(var11, var13.x, var13.y);
            float var14 = (float)(var8.x - this.glyphPadding) / this.oversample;
            float var15 = (float)(var8.y - this.glyphPadding) / this.oversample;
            float var16 = (float)var9 / this.oversample;
            float var17 = (float)var10 / this.oversample;
            return new efkYaMLmOESS(var13.page(), var13.u0(), var13.v0(), var13.u1(), var13.v1(), var14, var15, var16, var17, var7);
         } else {
            return efkYaMLmOESS.empty(var7);
         }
      } else {
         return efkYaMLmOESS.empty(var7);
      }
   }

   @Override
   public void close() {
      this.glyphs.clear();
      this.physicalFonts.clear();
      this.layouts.clear();
      this.widths.clear();

      for (rv7aPxym0rygnGWTwz var2 : this.pages) {
         var2.close();
      }

      this.pages.clear();
   }

   public float UOidb5Ic(String var1) {
      float var2 = 0.0F;
      float var3 = 0.0F;
      int var4 = 0;

      while (var4 < var1.length()) {
         int var5 = var1.codePointAt(var4);
         if (var5 == 10) {
            var4 += Character.charCount(var5);
            var3 = Math.max(var3, var2);
            var2 = 0.0F;
         } else if (var5 == 9) {
            var4 += Character.charCount(var5);
            var2 += this.spaceAdvance * 4.0F;
         } else if (Character.isISOControl(var5)) {
            var4 += Character.charCount(var5);
         } else {
            Font var6 = this.fontFor(var5);
            int var7 = var4;
            var4 += Character.charCount(var5);

            while (true) {
               if (var4 < var1.length()) {
                  int var8 = var1.codePointAt(var4);
                  if (var8 != 10 && var8 != 9 && !Character.isISOControl(var8)) {
                     Font var9 = this.fontFor(var8);
                     if (P9rKAgAU(var6, var9)) {
                        var4 += Character.charCount(var8);
                        continue;
                     }
                  }
               }

               var2 += this.ZIG9ULFfSnY(var6, var1.substring(var7, var4));
               break;
            }
         }
      }

      return Math.max(var3, var2);
   }

   public wSpWdvEvntioaYAB Pk1wXqUbqhDm(int var1, int var2) {
      for (rv7aPxym0rygnGWTwz var4 : this.pages) {
         wSpWdvEvntioaYAB var5 = var4.allocate(var1, var2);
         if (var5 != null) {
            return var5;
         }
      }

      rv7aPxym0rygnGWTwz var6 = new rv7aPxym0rygnGWTwz(2048);
      this.pages.add(var6);
      return var6.allocate(var1, var2);
   }

   public void uploadDirtyPages() {
      for (rv7aPxym0rygnGWTwz var2 : this.pages) {
         var2.uploadIfDirty();
      }
   }

   public efkYaMLmOESS SbULqFAx4i3v(Font var1, int var2, float var3) {
      VASVNdAAlxgv var4 = new VASVNdAAlxgv(XZkFBwSgxfWXewqP.fontKey(var1), var2);
      return this.glyphs.computeIfAbsent(var4, var4x -> this.U0z3wFOxKx(var1, var2, var3));
   }

   public float ascent() {
      return this.ascent;
   }
}
