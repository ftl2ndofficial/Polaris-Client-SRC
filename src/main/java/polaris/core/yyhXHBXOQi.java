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
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.DrawContext;

@nGBvL
public final class yyhXHBXOQi {
   public float modeY;
   public float shineY;
   public float shineW;
   public int draggingSlider;
   public float hueW;
   public float modeH;
   private static final Color[] BG_SWATCHES = new Color[]{
      new Color(7, 7, 9), new Color(12, 12, 16), new Color(15, 15, 18), new Color(18, 20, 28), new Color(22, 24, 32), new Color(28, 28, 34)
   };
   public float viewH;
   public static final FontFamily FONT = FontFamily.INTER_SEMI;
   public float viewX;
   public float viewW;
   public float targetScroll;
   public final List<btOU7wzkPntXav9x> presetHits;
   public static final float GAP_BASE = 7.0F;
   public float modeGlassX;
   public boolean draggingHue;
   public final List<HwVm7SZOZn> bgHits;
   public float contentH;
   public float palW;
   public static final float SWATCH_BASE = 15.0F;
   public static final FontFamily FONT_BOLD = FontFamily.INTER_BOLD;
   public final float[] sliderX;
   public static final float CARD_R_BASE = 8.0F;
   public float viewY;
   public float shineX;
   public float palX;
   public float palY;
   public boolean draggingPalette;
   public float modeW;
   public float scroll;
   public static final float PRESET_H_BASE = 34.0F;
   public final float[] sliderY;
   public float shineH;
   public float modeBlurX;
   public float s = 1.0F;
   public float pendingScroll = -1.0F;
   public final List<t1bhVXiwfTHeyUANaz> actionHits;
   public float palH;
   public final float[] sliderW;
   public float hueX;

   public yyhXHBXOQi() {
      this.presetHits = new ArrayList<>();
      this.actionHits = new ArrayList<>();
      this.bgHits = new ArrayList<>();
      this.sliderX = new float[7];
      this.sliderY = new float[7];
      this.sliderW = new float[7];
      this.draggingSlider = -1;
   }

   public void setScroll(float var1) {
      this.scroll = this.targetScroll = Math.max(0.0F, var1);
      this.pendingScroll = this.scroll > 0.0F ? this.scroll : -1.0F;
   }

   public void fKFIdMovp(float var1, float var2, String var3, float var4) {
      GuiRenderUtil.text(FONT_BOLD, var3, var1, var2, this.iAH7XcP4va2(9.5F), bbxoHK(var4));
   }

   public float NrhCzrQMNv3() {
      return this.iAH7XcP4va2(34.0F);
   }

   public static int ph7UZLqpohjA() {
      return HQYMOA2zFW.current().accentColor;
   }

   public void mouseReleased() {
      this.draggingSlider = -1;
      this.draggingPalette = false;
      this.draggingHue = false;
   }

   public void reset() {
      this.scroll = this.targetScroll = 0.0F;
      this.mouseReleased();
   }

   public float UyvAn2(boolean var1) {
      float var2 = 207.0F;
      var2 += var1 ? 44.0F : 22.0F;
      var2 += 44.0F;
      var2 += 30.0F;
      return this.iAH7XcP4va2(var2 + 16.0F);
   }

   public void pCJmEgMpij(double var1) {
      mxTJbLZB2KW var3 = mxTJbLZB2KW.get();
      B1FkJBSGtXLmHCn6nG var4 = var3.active();
      float var5 = Math.max(0.0F, Math.min(1.0F, (float)((var1 - this.palY) / Math.max(1.0F, this.palH))));
      float[] var6 = Color.RGBtoHSB(var4.accent.getRed(), var4.accent.getGreen(), var4.accent.getBlue(), null);
      Color var7 = Color.getHSBColor(var5, var6[1], var6[2]);
      var3.setActive(var4.withAccent(var7));
   }

   public void render(DrawContext var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9) {
      this.s = Math.max(0.5F, Math.min(2.0F, var7));
      mxTJbLZB2KW var10 = mxTJbLZB2KW.get();
      B1FkJBSGtXLmHCn6nG var11 = var10.active();
      this.viewX = var2;
      this.viewY = var3;
      this.viewW = var4;
      this.viewH = var5;
      if (this.contentH > 0.0F) {
         float var12 = Math.max(0.0F, this.contentH - var5);
         if (this.pendingScroll >= 0.0F) {
            this.targetScroll = this.scroll = Math.min(this.pendingScroll, var12);
            this.pendingScroll = -1.0F;
         }

         this.targetScroll = Math.max(0.0F, Math.min(this.targetScroll, var12));
      }

      if (Math.abs(this.targetScroll - this.scroll) < 0.15F) {
         this.scroll = this.targetScroll;
      } else {
         this.scroll = this.scroll + (this.targetScroll - this.scroll) * 0.22F;
      }

      if (this.draggingPalette) {
         this.jNmdRkyJShft(var8, var9);
         var11 = var10.active();
      } else if (this.draggingHue) {
         this.pCJmEgMpij(var9);
         var11 = var10.active();
      } else if (this.draggingSlider >= 0) {
         this.YFNdwqal(this.draggingSlider, var8);
         var11 = var10.active();
      }

      for (int var40 = 0; var40 < this.sliderX.length; var40++) {
         this.sliderX[var40] = -9999.0F;
         this.sliderY[var40] = -9999.0F;
         this.sliderW[var40] = 0.0F;
      }

      this.presetHits.clear();
      this.actionHits.clear();
      this.bgHits.clear();
      GuiRenderUtil.pushScissor(var1, var2, var3, Math.max(1.0F, var4), Math.max(1.0F, var5));
      float var41 = var3 - this.scroll;
      float var13 = var4;
      GuiRenderUtil.rect(
         var2 + this.iAH7XcP4va2(2.0F),
         var41 + this.iAH7XcP4va2(2.0F),
         this.iAH7XcP4va2(2.5F),
         this.iAH7XcP4va2(13.0F),
         this.iAH7XcP4va2(1.2F),
         NelpIEkX7ylsIamqB6.accentAlpha(ph7UZLqpohjA(), 235, var6),
         NelpIEkX7ylsIamqB6.accentAlpha(ph7UZLqpohjA(), 235, var6),
         NelpIEkX7ylsIamqB6.accentAlpha(ph7UZLqpohjA(), 70, var6),
         NelpIEkX7ylsIamqB6.accentAlpha(ph7UZLqpohjA(), 70, var6)
      );
      float var14 = this.iAH7XcP4va2(13.0F);
      JGflFl5xwcndng.icon(
         "cataclysm:icons/menu/new/brush.png",
         var2 + this.iAH7XcP4va2(10.0F),
         var41 + this.iAH7XcP4va2(2.0F),
         var14,
         ColorUtil.withAlpha(ph7UZLqpohjA(), Math.round(230.0F * var6))
      );
      GuiRenderUtil.text(
         FONT_BOLD,
         "Темы",
         var2 + this.iAH7XcP4va2(10.0F) + var14 + this.iAH7XcP4va2(6.0F),
         var41 + this.iAH7XcP4va2(3.0F),
         this.iAH7XcP4va2(11.0F),
         bbxoHK(var6)
      );
      GuiRenderUtil.text(
         FONT,
         "Пресеты и live-редактор",
         var2 + this.iAH7XcP4va2(10.0F),
         var41 + this.iAH7XcP4va2(20.0F),
         this.iAH7XcP4va2(9.5F),
         ZCX9cs5b4ZV(var6)
      );
      NelpIEkX7ylsIamqB6.divider(var2 + this.iAH7XcP4va2(2.0F), var41 + this.iAH7XcP4va2(34.0F), var13 - this.iAH7XcP4va2(4.0F), var6);
      var41 += this.iAH7XcP4va2(40.0F);
      List var15 = var10.builtins();
      float var16 = this.iAH7XcP4va2(28.0F) + var15.size() * (this.NrhCzrQMNv3() + this.iAH7XcP4va2(4.0F)) + this.iAH7XcP4va2(8.0F);
      this.q4OPQM(var2, var41, var13, var16, var6, false);
      this.fKFIdMovp(var2 + this.iAH7XcP4va2(10.0F), var41 + this.iAH7XcP4va2(8.0F), "Пресеты", var6);
      this.CqaO1ejVqEto(
         var2 + this.iAH7XcP4va2(10.0F), var41 + this.iAH7XcP4va2(20.0F), "ЛКМ — применить", var6
      );
      float var17 = var41 + this.iAH7XcP4va2(34.0F);

      for (Y94RGUqEsnEYi22n var19 : (java.util.List<Y94RGUqEsnEYi22n>)(java.util.List<?>)var15) {
         this.L3T0MsFECpWl(var2 + this.iAH7XcP4va2(8.0F), var17, var13 - this.iAH7XcP4va2(16.0F), var19, var10.activePresetId(), var6);
         var17 += this.NrhCzrQMNv3() + this.iAH7XcP4va2(4.0F);
      }

      var41 += var16 + this.kDYG5J5t6T();
      List var47 = var10.customs();
      float var48 = Math.max(1, var47.size()) * (this.NrhCzrQMNv3() + this.iAH7XcP4va2(4.0F));
      float var20 = this.iAH7XcP4va2(28.0F) + var48 + this.iAH7XcP4va2(8.0F);
      this.q4OPQM(var2, var41, var13, var20, var6, false);
      this.fKFIdMovp(var2 + this.iAH7XcP4va2(10.0F), var41 + this.iAH7XcP4va2(8.0F), "Свои темы", var6);
      this.CqaO1ejVqEto(
         var2 + this.iAH7XcP4va2(10.0F),
         var41 + this.iAH7XcP4va2(20.0F),
         var47.isEmpty()
            ? "Сохрани текущую в редакторе"
            : "ЛКМ — применить · ПКМ — удалить",
         var6
      );
      var17 = var41 + this.iAH7XcP4va2(34.0F);
      if (var47.isEmpty()) {
         GuiRenderUtil.text(
            FONT,
            "Пока пусто",
            var2 + this.iAH7XcP4va2(12.0F),
            var17 + this.iAH7XcP4va2(8.0F),
            this.iAH7XcP4va2(9.0F),
            ZCX9cs5b4ZV(var6)
         );
      } else {
         for (Y94RGUqEsnEYi22n var22 : (java.util.List<Y94RGUqEsnEYi22n>)(java.util.List<?>)var47) {
            this.L3T0MsFECpWl(var2 + this.iAH7XcP4va2(8.0F), var17, var13 - this.iAH7XcP4va2(16.0F), var22, var10.activePresetId(), var6);
            var17 += this.NrhCzrQMNv3() + this.iAH7XcP4va2(4.0F);
         }
      }

      var41 += var20 + this.kDYG5J5t6T();
      float var49 = this.iAH7XcP4va2(40.0F);
      this.q4OPQM(var2, var41, var13, var49, var6, false);
      float var50 = (var13 - this.iAH7XcP4va2(28.0F)) * 0.5F;
      float var23 = var41 + this.iAH7XcP4va2(10.0F);
      float var24 = this.iAH7XcP4va2(20.0F);
      float var25 = var2 + this.iAH7XcP4va2(10.0F);
      float var26 = var25 + var50 + this.iAH7XcP4va2(8.0F);
      this.pRw8rxEdJ4(var25, var23, var50, var24, "Сохранить", true, var6);
      this.pRw8rxEdJ4(var26, var23, var50, var24, "Сброс", false, var6);
      t1bhVXiwfTHeyUANaz var27 = new t1bhVXiwfTHeyUANaz();
      var27.x = var25;
      var27.y = var23;
      var27.w = var50;
      var27.h = var24;
      var27.action = 0;
      t1bhVXiwfTHeyUANaz var28 = new t1bhVXiwfTHeyUANaz();
      var28.x = var26;
      var28.y = var23;
      var28.w = var50;
      var28.h = var24;
      var28.action = 1;
      this.actionHits.add(var27);
      this.actionHits.add(var28);
      var41 += var49 + this.kDYG5J5t6T();
      boolean var29 = var11.style == OtwE5WEsMJpsgf.GLASS;
      float var30 = this.UyvAn2(var29);
      this.q4OPQM(var2, var41, var13, var30, var6, true);
      float var31 = var41 + this.iAH7XcP4va2(10.0F);
      float var32 = var2 + this.iAH7XcP4va2(10.0F);
      float var33 = var13 - this.iAH7XcP4va2(20.0F);
      this.fKFIdMovp(var32, var31, "Редактор", var6);
      var31 += this.iAH7XcP4va2(16.0F);
      this.CqaO1ejVqEto(var32, var31, "Материал", var6);
      var31 += this.iAH7XcP4va2(12.0F);
      this.modeH = this.iAH7XcP4va2(18.0F);
      this.modeY = var31;
      this.modeW = (var33 - this.iAH7XcP4va2(8.0F)) * 0.5F;
      this.modeBlurX = var32;
      this.modeGlassX = this.modeBlurX + this.modeW + this.iAH7XcP4va2(8.0F);
      this.sh1PuIR0J8(this.modeBlurX, this.modeY, this.modeW, this.modeH, "Блюр", !var29, var6);
      this.sh1PuIR0J8(this.modeGlassX, this.modeY, this.modeW, this.modeH, "Стекло", var29, var6);
      var31 += this.modeH + this.iAH7XcP4va2(12.0F);
      this.fKFIdMovp(var32, var31, "Акцент", var6);
      var31 += this.iAH7XcP4va2(14.0F);
      float var34 = this.iAH7XcP4va2(12.0F);
      float var35 = this.iAH7XcP4va2(6.0F);
      this.palW = Math.max(this.iAH7XcP4va2(40.0F), var33 - var34 - var35);
      this.palH = this.iAH7XcP4va2(72.0F);
      this.palX = var32;
      this.palY = var31;
      this.hueX = this.palX + this.palW + var35;
      this.hueW = var34;
      this.yhZLjJ6H(var11.accent, var6);
      var31 += this.palH + this.iAH7XcP4va2(12.0F);
      this.fKFIdMovp(var32, var31, "Фон", var6);
      var31 += this.iAH7XcP4va2(14.0F);

      for (int var36 = 0; var36 < BG_SWATCHES.length; var36++) {
         float var37 = var32 + var36 * (this.xxkNpW() + this.iAH7XcP4va2(5.0F));
         if (var37 + this.xxkNpW() > var32 + var33) {
            break;
         }

         boolean var38 = RW6wDxqmpVlK(BG_SWATCHES[var36], var11.background);
         if (var38) {
            NelpIEkX7ylsIamqB6.glow(var37, var31, this.xxkNpW(), this.xxkNpW(), 4.0F, ph7UZLqpohjA(), 1.0F, var6);
         }

         GuiRenderUtil.rect(var37, var31, this.xxkNpW(), this.xxkNpW(), 4.0F, TLSirteSbE(BG_SWATCHES[var36].getRGB() | 0xFF000000, var6));
         GuiRenderUtil.rect(
            var37,
            var31,
            this.xxkNpW(),
            this.xxkNpW() * 0.5F,
            4.0F,
            4.0F,
            0.0F,
            0.0F,
            ColorUtil.rgba(255, 255, 255, Math.round(30.0F * var6)),
            ColorUtil.rgba(255, 255, 255, Math.round(30.0F * var6)),
            ColorUtil.rgba(255, 255, 255, 0),
            ColorUtil.rgba(255, 255, 255, 0)
         );
         if (var38) {
            GuiRenderUtil.outline(var37, var31, this.xxkNpW(), this.xxkNpW(), 4.0F, 1.3F, ColorUtil.withAlpha(ph7UZLqpohjA(), Math.round(245.0F * var6)));
            JGflFl5xwcndng.iconCentered(
               "cataclysm:icons/menu/new/checkmark.png",
               var37 + this.xxkNpW() * 0.5F,
               var31 + this.xxkNpW() * 0.5F,
               8.0F,
               ColorUtil.rgba(255, 255, 255, Math.round(235.0F * var6))
            );
         } else {
            GuiRenderUtil.outline(var37, var31, this.xxkNpW(), this.xxkNpW(), 4.0F, 0.7F, NelpIEkX7ylsIamqB6.hairline(var6));
         }

         HwVm7SZOZn var39 = new HwVm7SZOZn();
         var39.x = var37;
         var39.y = var31;
         var39.color = BG_SWATCHES[var36];
         this.bgHits.add(var39);
      }

      var31 += this.xxkNpW() + this.iAH7XcP4va2(12.0F);
      if (var29) {
         var31 = this.UXHnqVsf1Q(
            0, "Сила стекла", var11.glassStrength, 1.0F, 100.0F, false, var32, var31, var33, var6
         );
         var31 = this.UXHnqVsf1Q(
            1, "Искажение", var11.glassDistortion, -0.2F, 0.2F, false, var32, var31, var33, var6
         );
      } else {
         var31 = this.UXHnqVsf1Q(0, "Сила блюра", var11.blurRadius, 0.0F, 60.0F, false, var32, var31, var33, var6);
      }

      var31 = this.UXHnqVsf1Q(
         2, "Прозрачность", var11.opacity * 100.0F, 20.0F, 100.0F, true, var32, var31, var33, var6
      );
      var31 = this.UXHnqVsf1Q(3, "Скругление", var11.rounding, 0.0F, 16.0F, false, var32, var31, var33, var6);
      this.shineW = var33;
      this.shineH = this.iAH7XcP4va2(20.0F);
      this.shineX = var32;
      this.shineY = var31;
      this.cIPXmxdRzcs(this.shineX, this.shineY, this.shineW, this.shineH, "Shine", var11.shine, var6);
      var31 += this.shineH + this.iAH7XcP4va2(10.0F);
      if (var11.shine) {
         var31 = this.UXHnqVsf1Q(4, "Shine %", var11.shineIntensity * 100.0F, 0.0F, 100.0F, true, var32, var31, var33, var6);
      }

      this.contentH = var31 + this.iAH7XcP4va2(8.0F) - (var3 - this.scroll) + this.iAH7XcP4va2(12.0F);
      GuiRenderUtil.popScissor(var1);
      NelpIEkX7ylsIamqB6.scrollbar(var2, var3, var4, var5, this.contentH, this.scroll, ph7UZLqpohjA(), var6);
   }

   public boolean mouseClicked(double var1, double var3, int var5) {
      if (!gdBrJq(var1, var3, this.viewX, this.viewY, this.viewW, this.viewH)) {
         return false;
      }

      mxTJbLZB2KW var6 = mxTJbLZB2KW.get();

      for (btOU7wzkPntXav9x var8 : this.presetHits) {
         if (this.wWTE1S4L(var8.y, var8.h) && gdBrJq(var1, var3, var8.x, var8.y, var8.w, var8.h)) {
            if (var5 == 1 && var8.custom) {
               var6.deleteCustom(var8.id);
               return true;
            }

            if (var5 == 0) {
               var6.applyPreset(var8.id);
               return true;
            }
         }
      }

      if (var5 == 0) {
         for (t1bhVXiwfTHeyUANaz var13 : this.actionHits) {
            if (this.wWTE1S4L(var13.y, var13.h) && gdBrJq(var1, var3, var13.x, var13.y, var13.w, var13.h)) {
               if (var13.action == 0) {
                  var6.saveCustom(null);
               } else {
                  String var9 = var6.activePresetId();
                  if (var9 != null && !var9.isEmpty()) {
                     var6.applyPreset(var9);
                  } else if (!var6.builtins().isEmpty()) {
                     var6.applyPreset(var6.builtins().get(0).id());
                  }
               }

               return true;
            }
         }

         if (this.wWTE1S4L(this.modeY, this.modeH)) {
            if (gdBrJq(var1, var3, this.modeBlurX, this.modeY, this.modeW, this.modeH)) {
               var6.setActive(var6.active().withStyle(OtwE5WEsMJpsgf.BLUR));
               return true;
            }

            if (gdBrJq(var1, var3, this.modeGlassX, this.modeY, this.modeW, this.modeH)) {
               var6.setActive(var6.active().withStyle(OtwE5WEsMJpsgf.GLASS));
               return true;
            }
         }

         if (this.wWTE1S4L(this.palY, this.palH) && gdBrJq(var1, var3, this.palX, this.palY, this.palW, this.palH)) {
            this.draggingPalette = true;
            this.jNmdRkyJShft(var1, var3);
            return true;
         }

         if (this.wWTE1S4L(this.palY, this.palH) && gdBrJq(var1, var3, this.hueX, this.palY, this.hueW, this.palH)) {
            this.draggingHue = true;
            this.pCJmEgMpij(var3);
            return true;
         }

         for (HwVm7SZOZn var14 : this.bgHits) {
            if (this.wWTE1S4L(var14.y, this.xxkNpW()) && gdBrJq(var1, var3, var14.x, var14.y, this.xxkNpW(), this.xxkNpW())) {
               var6.setActive(var6.active().withBackground(var14.color));
               return true;
            }
         }

         for (int var12 = 0; var12 < this.sliderX.length; var12++) {
            if (!(this.sliderW[var12] <= 0.0F)
               && this.wWTE1S4L(this.sliderY[var12] - 4.0F, 14.0F)
               && gdBrJq(var1, var3, this.sliderX[var12] - 2.0F, this.sliderY[var12] - 4.0F, this.sliderW[var12] + 4.0F, 14.0F)) {
               this.draggingSlider = var12;
               this.YFNdwqal(var12, var1);
               return true;
            }
         }

         if (this.wWTE1S4L(this.shineY, this.shineH) && gdBrJq(var1, var3, this.shineX, this.shineY, this.shineW, this.shineH)) {
            var6.setActive(var6.active().withShine(!var6.active().shine));
            return true;
         }
      }

      return true;
   }

   public boolean wWTE1S4L(float var1, float var2) {
      return var1 + var2 > this.viewY && var1 < this.viewY + this.viewH;
   }

   public static int KOzInRKBaa(float var0) {
      return ColorUtil.rgba(255, 255, 255, Math.round(12.0F * var0));
   }

   public void YFNdwqal(int var1, double var2) {
      mxTJbLZB2KW var4 = mxTJbLZB2KW.get();
      B1FkJBSGtXLmHCn6nG var5 = var4.active();
      boolean var6 = var5.style == OtwE5WEsMJpsgf.GLASS;
      float var7 = Math.max(0.0F, Math.min(1.0F, (float)((var2 - this.sliderX[var1]) / Math.max(1.0F, this.sliderW[var1]))));

      B1FkJBSGtXLmHCn6nG var8 = switch (var1) {
         case 0 -> var6 ? var5.withGlassStrength(1.0F + var7 * 99.0F) : var5.withBlurRadius(var7 * 60.0F);
         case 1 -> var6 ? var5.withGlassDistortion(-0.2F + var7 * 0.4F) : var5;
         case 2 -> var5.withOpacity((20.0F + var7 * 80.0F) / 100.0F);
         case 3 -> var5.withRounding(var7 * 16.0F);
         case 4 -> var5.withShineIntensity(var7);
         default -> var5;
      };
      var4.setActive(var8);
   }

   public float getScroll() {
      return this.targetScroll;
   }

   public void yhZLjJ6H(Color var1, float var2) {
      float[] var3 = Color.RGBtoHSB(var1.getRed(), var1.getGreen(), var1.getBlue(), null);
      int var4 = Math.round(255.0F * var2);
      int var5 = TLSirteSbE(Color.getHSBColor(var3[0], 1.0F, 1.0F).getRGB() | 0xFF000000, var2);
      int var6 = ColorUtil.rgba(255, 255, 255, var4);
      GuiRenderUtil.rect(this.palX, this.palY, this.palW, this.palH, 4.0F, var6, var5, var5, var6);
      int var7 = ColorUtil.rgba(0, 0, 0, 0);
      int var8 = ColorUtil.rgba(0, 0, 0, var4);
      GuiRenderUtil.rect(this.palX, this.palY, this.palW, this.palH, 4.0F, var7, var7, var8, var8);
      GuiRenderUtil.outline(this.palX, this.palY, this.palW, this.palH, 4.0F, 0.8F, NelpIEkX7ylsIamqB6.hairline(var2));
      float var9 = this.palX + var3[1] * this.palW;
      float var10 = this.palY + (1.0F - var3[2]) * this.palH;
      GuiRenderUtil.outline(var9 - 4.5F, var10 - 4.5F, 9.0F, 9.0F, 4.5F, 1.6F, ColorUtil.rgba(255, 255, 255, Math.round(245.0F * var2)));
      GuiRenderUtil.outline(var9 - 5.6F, var10 - 5.6F, 11.2F, 11.2F, 5.6F, 1.0F, ColorUtil.rgba(0, 0, 0, Math.round(90.0F * var2)));
      byte var11 = 6;
      float var12 = this.palH / var11;

      for (int var13 = 0; var13 < var11; var13++) {
         int var14 = TLSirteSbE(Color.getHSBColor((float)var13 / var11, 1.0F, 1.0F).getRGB() | 0xFF000000, var2);
         int var15 = TLSirteSbE(Color.getHSBColor((float)(var13 + 1) / var11, 1.0F, 1.0F).getRGB() | 0xFF000000, var2);
         float var16 = var13 == 0 ? 3.0F : 0.0F;
         float var17 = var13 == var11 - 1 ? 3.0F : 0.0F;
         GuiRenderUtil.rect(this.hueX, this.palY + var13 * var12, this.hueW, var12 + 0.5F, var16, var16, var17, var17, var14, var14, var15, var15);
      }

      GuiRenderUtil.outline(this.hueX, this.palY, this.hueW, this.palH, 3.0F, 0.8F, NelpIEkX7ylsIamqB6.hairline(var2));
      float var18 = this.palY + var3[0] * this.palH;
      GuiRenderUtil.rect(this.hueX - 1.5F, var18 - 1.8F, this.hueW + 3.0F, 3.6F, 1.8F, ColorUtil.rgba(255, 255, 255, Math.round(245.0F * var2)));
      GuiRenderUtil.outline(this.hueX - 1.5F, var18 - 1.8F, this.hueW + 3.0F, 3.6F, 1.8F, 0.7F, ColorUtil.rgba(0, 0, 0, Math.round(80.0F * var2)));
   }

   public float thD9kWmd() {
      return this.iAH7XcP4va2(8.0F);
   }

   public float UXHnqVsf1Q(int var1, String var2, float var3, float var4, float var5, boolean var6, float var7, float var8, float var9, float var10) {
      float var11 = var5 <= var4 ? 0.0F : (var3 - var4) / (var5 - var4);
      var11 = Math.max(0.0F, Math.min(1.0F, var11));
      GuiRenderUtil.text(FONT, var2, var7, var8, this.iAH7XcP4va2(8.0F), ZCX9cs5b4ZV(var10));
      String var12 = var6
         ? Math.round(var3) + "%"
         : (
            Math.abs(var5 - var4) <= 1.0F
               ? String.format("%.2f", var3)
               : (var3 == Math.rint(var3) ? Integer.toString(Math.round(var3)) : String.format("%.1f", var3))
         );
      float var13 = GuiRenderUtil.textWidth(FONT_BOLD, var12, this.iAH7XcP4va2(8.0F));
      float var14 = var13 + this.iAH7XcP4va2(10.0F);
      float var15 = var7 + var9 - var14;
      GuiRenderUtil.rect(
         var15,
         var8 - this.iAH7XcP4va2(1.5F),
         var14,
         this.iAH7XcP4va2(12.0F),
         this.iAH7XcP4va2(6.0F),
         NelpIEkX7ylsIamqB6.accentAlpha(ph7UZLqpohjA(), 32, var10)
      );
      GuiRenderUtil.text(
         FONT_BOLD, var12, var15 + this.iAH7XcP4va2(5.0F), var8, this.iAH7XcP4va2(8.0F), NelpIEkX7ylsIamqB6.accentAlpha(ph7UZLqpohjA(), 245, var10)
      );
      float var16 = var8 + this.iAH7XcP4va2(13.0F);
      float var17 = this.iAH7XcP4va2(4.0F);
      this.sliderX[var1] = var7;
      this.sliderY[var1] = var16;
      this.sliderW[var1] = var9;
      GuiRenderUtil.rect(var7, var16, var9, var17, var17 * 0.5F, ColorUtil.rgba(0, 0, 0, Math.round(110.0F * var10)));
      GuiRenderUtil.rect(var7, var16, var9, var17, var17 * 0.5F, ColorUtil.rgba(255, 255, 255, Math.round(10.0F * var10)));
      float var18 = Math.max(var17, var9 * var11);
      if (var11 > 0.001F) {
         int var19 = ColorUtil.withAlpha(ph7UZLqpohjA(), Math.round(240.0F * var10));
         int var20 = ColorUtil.withAlpha(ph7UZLqpohjA(), Math.round(165.0F * var10));
         GuiRenderUtil.rect(var7, var16, var18, var17, var17 * 0.5F, var19, var20, var20, var19);
      }

      float var22 = var7 + var9 * var11;
      float var23 = this.iAH7XcP4va2(4.2F);
      NelpIEkX7ylsIamqB6.glow(var22 - var23, var16 + var17 * 0.5F - var23, var23 * 2.0F, var23 * 2.0F, var23, ph7UZLqpohjA(), 1.0F, var10);
      GuiRenderUtil.rect(
         var22 - var23, var16 + var17 * 0.5F - var23, var23 * 2.0F, var23 * 2.0F, var23, ColorUtil.rgba(248, 249, 252, Math.round(255.0F * var10))
      );
      return var16 + var17 + this.iAH7XcP4va2(9.0F);
   }

   public boolean mouseScrolled(double var1) {
      this.pendingScroll = -1.0F;
      this.targetScroll = Math.max(0.0F, this.targetScroll - (float)var1 * this.iAH7XcP4va2(28.0F));
      return true;
   }

   public void CqaO1ejVqEto(float var1, float var2, String var3, float var4) {
      GuiRenderUtil.text(FONT, var3, var1, var2, this.iAH7XcP4va2(8.0F), ZCX9cs5b4ZV(var4));
   }

   public void sh1PuIR0J8(float var1, float var2, float var3, float var4, String var5, boolean var6, float var7) {
      NelpIEkX7ylsIamqB6.pill(var1, var2, var3, var4, var6, false, ph7UZLqpohjA(), var7);
      float var8 = GuiRenderUtil.textWidth(FONT_BOLD, var5, this.iAH7XcP4va2(8.0F));
      GuiRenderUtil.text(
         FONT_BOLD,
         var5,
         var1 + (var3 - var8) * 0.5F,
         var2 + (var4 - this.iAH7XcP4va2(8.0F)) * 0.5F,
         this.iAH7XcP4va2(8.0F),
         var6 ? bbxoHK(var7) : ZCX9cs5b4ZV(var7)
      );
   }

   public static int ZCX9cs5b4ZV(float var0) {
      return ColorUtil.rgba(130, 134, 146, Math.round(255.0F * var0));
   }

   public void q4OPQM(float var1, float var2, float var3, float var4, float var5, boolean var6) {
      NelpIEkX7ylsIamqB6.card(var1, var2, var3, var4, this.thD9kWmd(), var5, var6);
   }

   public static boolean gdBrJq(double var0, double var2, float var4, float var5, float var6, float var7) {
      return var0 >= var4 && var0 <= var4 + var6 && var2 >= var5 && var2 <= var5 + var7;
   }

   public static int bbxoHK(float var0) {
      return ColorUtil.rgba(214, 216, 222, Math.round(255.0F * var0));
   }

   public static boolean RW6wDxqmpVlK(Color var0, Color var1) {
      int var2 = var0.getRed() - var1.getRed();
      int var3 = var0.getGreen() - var1.getGreen();
      int var4 = var0.getBlue() - var1.getBlue();
      return var2 * var2 + var3 * var3 + var4 * var4 < 180;
   }

   public float xxkNpW() {
      return this.iAH7XcP4va2(15.0F);
   }

   public void L3T0MsFECpWl(float var1, float var2, float var3, Y94RGUqEsnEYi22n var4, String var5, float var6) {
      boolean var7 = var4.id().equals(var5);
      if (var7) {
         NelpIEkX7ylsIamqB6.glow(var1, var2, var3, this.NrhCzrQMNv3(), 6.0F, ph7UZLqpohjA(), 0.8F, var6);
         GuiRenderUtil.rect(
            var1,
            var2,
            var3,
            this.NrhCzrQMNv3(),
            6.0F,
            NelpIEkX7ylsIamqB6.accentAlpha(ph7UZLqpohjA(), 58, var6),
            NelpIEkX7ylsIamqB6.accentAlpha(ph7UZLqpohjA(), 30, var6),
            NelpIEkX7ylsIamqB6.accentAlpha(ph7UZLqpohjA(), 16, var6),
            NelpIEkX7ylsIamqB6.accentAlpha(ph7UZLqpohjA(), 34, var6)
         );
         GuiRenderUtil.outline(var1, var2, var3, this.NrhCzrQMNv3(), 6.0F, 0.8F, NelpIEkX7ylsIamqB6.accentAlpha(ph7UZLqpohjA(), 170, var6));
         GuiRenderUtil.rect(
            var1 + this.iAH7XcP4va2(1.5F),
            var2 + this.iAH7XcP4va2(6.0F),
            this.iAH7XcP4va2(2.0F),
            this.NrhCzrQMNv3() - this.iAH7XcP4va2(12.0F),
            this.iAH7XcP4va2(1.0F),
            NelpIEkX7ylsIamqB6.accentAlpha(ph7UZLqpohjA(), 255, var6)
         );
      } else {
         int var8 = ColorUtil.rgba(255, 255, 255, Math.round(11.0F * var6));
         int var9 = ColorUtil.rgba(255, 255, 255, Math.round(4.0F * var6));
         GuiRenderUtil.rect(var1, var2, var3, this.NrhCzrQMNv3(), 6.0F, var8, var8, var9, var9);
      }

      Color var12 = var4.state().accent;
      int var13 = TLSirteSbE(var12.getRGB() | 0xFF000000, var6);
      NelpIEkX7ylsIamqB6.glow(
         var1 + this.iAH7XcP4va2(9.0F),
         var2 + this.iAH7XcP4va2(8.0F),
         this.iAH7XcP4va2(18.0F),
         this.iAH7XcP4va2(18.0F),
         this.iAH7XcP4va2(5.0F),
         var12.getRGB(),
         0.7F,
         var6
      );
      GuiRenderUtil.rect(
         var1 + this.iAH7XcP4va2(9.0F), var2 + this.iAH7XcP4va2(8.0F), this.iAH7XcP4va2(18.0F), this.iAH7XcP4va2(18.0F), this.iAH7XcP4va2(5.0F), var13
      );
      GuiRenderUtil.rect(
         var1 + this.iAH7XcP4va2(9.0F),
         var2 + this.iAH7XcP4va2(8.0F),
         this.iAH7XcP4va2(18.0F),
         this.iAH7XcP4va2(9.0F),
         this.iAH7XcP4va2(5.0F),
         this.iAH7XcP4va2(5.0F),
         0.0F,
         0.0F,
         ColorUtil.rgba(255, 255, 255, Math.round(46.0F * var6)),
         ColorUtil.rgba(255, 255, 255, Math.round(46.0F * var6)),
         ColorUtil.rgba(255, 255, 255, 0),
         ColorUtil.rgba(255, 255, 255, 0)
      );
      GuiRenderUtil.outline(
         var1 + this.iAH7XcP4va2(9.0F),
         var2 + this.iAH7XcP4va2(8.0F),
         this.iAH7XcP4va2(18.0F),
         this.iAH7XcP4va2(18.0F),
         this.iAH7XcP4va2(5.0F),
         0.7F,
         NelpIEkX7ylsIamqB6.hairline(var6)
      );
      GuiRenderUtil.text(FONT_BOLD, var4.name(), var1 + this.iAH7XcP4va2(35.0F), var2 + this.iAH7XcP4va2(8.0F), this.iAH7XcP4va2(9.5F), bbxoHK(var6));
      String var10 = var4.state().style == OtwE5WEsMJpsgf.GLASS ? "Стекло" : "Блюр";
      GuiRenderUtil.text(FONT, var10, var1 + this.iAH7XcP4va2(35.0F), var2 + this.iAH7XcP4va2(19.0F), this.iAH7XcP4va2(8.0F), ZCX9cs5b4ZV(var6));
      if (var7) {
         JGflFl5xwcndng.icon(
            "cataclysm:icons/menu/new/checkmark.png",
            var1 + var3 - this.iAH7XcP4va2(20.0F),
            var2 + (this.NrhCzrQMNv3() - this.iAH7XcP4va2(10.0F)) * 0.5F,
            this.iAH7XcP4va2(10.0F),
            NelpIEkX7ylsIamqB6.accentAlpha(ph7UZLqpohjA(), 255, var6)
         );
      }

      btOU7wzkPntXav9x var11 = new btOU7wzkPntXav9x();
      var11.x = var1;
      var11.y = var2;
      var11.w = var3;
      var11.h = this.NrhCzrQMNv3();
      var11.id = var4.id();
      var11.custom = !var4.builtIn();
      this.presetHits.add(var11);
   }

   public void jNmdRkyJShft(double var1, double var3) {
      mxTJbLZB2KW var5 = mxTJbLZB2KW.get();
      B1FkJBSGtXLmHCn6nG var6 = var5.active();
      float var7 = Math.max(0.0F, Math.min(1.0F, (float)((var1 - this.palX) / Math.max(1.0F, this.palW))));
      float var8 = 1.0F - Math.max(0.0F, Math.min(1.0F, (float)((var3 - this.palY) / Math.max(1.0F, this.palH))));
      float[] var9 = Color.RGBtoHSB(var6.accent.getRed(), var6.accent.getGreen(), var6.accent.getBlue(), null);
      Color var10 = Color.getHSBColor(var9[0], var7, var8);
      var5.setActive(var6.withAccent(var10));
   }

   public static int TLSirteSbE(int var0, float var1) {
      int var2 = var0 >>> 24 & 0xFF;
      if (var2 == 0) {
         var2 = 255;
      }

      return var0 & 16777215 | Math.round(var2 * Math.max(0.0F, Math.min(1.0F, var1))) << 24;
   }

   public float iAH7XcP4va2(float var1) {
      return var1 * this.s;
   }

   public float kDYG5J5t6T() {
      return this.iAH7XcP4va2(7.0F);
   }

   public void cIPXmxdRzcs(float var1, float var2, float var3, float var4, String var5, boolean var6, float var7) {
      int var8 = ColorUtil.rgba(255, 255, 255, Math.round((var6 ? 15 : 9) * var7));
      int var9 = ColorUtil.rgba(255, 255, 255, Math.round((var6 ? 7 : 4) * var7));
      GuiRenderUtil.rect(var1, var2, var3, var4, 5.0F, var8, var8, var9, var9);
      GuiRenderUtil.outline(var1, var2, var3, var4, 5.0F, 0.7F, var6 ? NelpIEkX7ylsIamqB6.accentAlpha(ph7UZLqpohjA(), 110, var7) : KOzInRKBaa(var7));
      GuiRenderUtil.text(
         FONT_BOLD,
         var5,
         var1 + this.iAH7XcP4va2(8.0F),
         var2 + (var4 - this.iAH7XcP4va2(8.0F)) * 0.5F,
         this.iAH7XcP4va2(8.0F),
         var6 ? bbxoHK(var7) : ZCX9cs5b4ZV(var7)
      );
      float var10 = this.iAH7XcP4va2(20.0F);
      float var11 = this.iAH7XcP4va2(11.0F);
      NelpIEkX7ylsIamqB6.switchTrack(
         var1 + var3 - var10 - this.iAH7XcP4va2(7.0F), var2 + (var4 - var11) * 0.5F, var10, var11, var6, false, ph7UZLqpohjA(), var7
      );
   }

   public void pRw8rxEdJ4(float var1, float var2, float var3, float var4, String var5, boolean var6, float var7) {
      if (var6) {
         NelpIEkX7ylsIamqB6.glow(var1, var2, var3, var4, 5.0F, ph7UZLqpohjA(), 0.85F, var7);
         GuiRenderUtil.rect(
            var1,
            var2,
            var3,
            var4,
            5.0F,
            NelpIEkX7ylsIamqB6.accentAlpha(ph7UZLqpohjA(), 135, var7),
            NelpIEkX7ylsIamqB6.accentAlpha(ph7UZLqpohjA(), 135, var7),
            NelpIEkX7ylsIamqB6.accentAlpha(ph7UZLqpohjA(), 70, var7),
            NelpIEkX7ylsIamqB6.accentAlpha(ph7UZLqpohjA(), 70, var7)
         );
         GuiRenderUtil.outline(var1, var2, var3, var4, 5.0F, 0.8F, NelpIEkX7ylsIamqB6.accentAlpha(ph7UZLqpohjA(), 195, var7));
      } else {
         int var8 = ColorUtil.rgba(255, 255, 255, Math.round(16.0F * var7));
         int var9 = ColorUtil.rgba(255, 255, 255, Math.round(7.0F * var7));
         GuiRenderUtil.rect(var1, var2, var3, var4, 5.0F, var8, var8, var9, var9);
         GuiRenderUtil.outline(var1, var2, var3, var4, 5.0F, 0.7F, KOzInRKBaa(var7));
      }

      NelpIEkX7ylsIamqB6.topHighlight(var1, var2, var3, 5.0F, Math.round((var6 ? 44 : 26) * var7));
      String var12 = var6 ? "cataclysm:icons/menu/new/save.png" : "cataclysm:icons/menu/new/arrow.png";
      float var13 = GuiRenderUtil.textWidth(FONT_BOLD, var5, this.iAH7XcP4va2(8.5F));
      float var10 = var13 + this.iAH7XcP4va2(13.0F);
      float var11 = var1 + (var3 - var10) * 0.5F;
      JGflFl5xwcndng.icon(var12, var11, var2 + (var4 - this.iAH7XcP4va2(9.0F)) * 0.5F, this.iAH7XcP4va2(9.0F), var6 ? bbxoHK(var7) : ZCX9cs5b4ZV(var7));
      GuiRenderUtil.text(FONT_BOLD, var5, var11 + this.iAH7XcP4va2(13.0F), var2 + this.iAH7XcP4va2(5.5F), this.iAH7XcP4va2(8.5F), bbxoHK(var7));
   }
}
