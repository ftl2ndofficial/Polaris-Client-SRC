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


import java.util.Locale;
import org.lwjgl.glfw.GLFW;

@SRt3sbY
@nGBvL
public class XLQDhXEGACAsnAK3z extends NumberSetting<StringSetting> {
   public static final float KNOB_R = 4.0F;
   public boolean dragging;
   public static final float TRACK_H = 3.0F;
   public double visualPercent;
   public static final float VALUE_SIZE = 8.0F;
   public static final float NAME_SIZE = 8.5F;

   public XLQDhXEGACAsnAK3z(StringSetting var1, float var2) {
      super(var1, var2);
      this.height = sc(28.0F);
      this.visualPercent = this.ICQ7r2ltP();
   }

   public float ICQ7r2ltP() {
      double var1 = this.setting.getMin();
      double var3 = this.setting.getMax();
      double var5 = var3 - var1;
      return var5 <= 0.0 ? 0.0F : (float)Math.max(0.0, Math.min(1.0, (this.setting.getValue() - var1) / var5));
   }

   @Override
   public void draw(float var1, float var2, int var3, int var4, int var5) {
      this.height = this.getHeight();
      float var6 = this.getVisibilityAlpha();
      int var7 = Math.round(var5 * var6);
      if (var7 > 0) {
         float var8 = this.ICQ7r2ltP();
         this.visualPercent = this.visualPercent + (var8 - this.visualPercent) * 0.28;
         float var9 = (float)this.visualPercent;
         float var10 = sc(8.5F);
         float var11 = sc(8.0F);
         float var12 = sc(3.0F);
         float var13 = sc(4.0F);
         this.drawSettingIcon("H", var1, var2, sc(13.0F), var7, this.iconSize(), FontFamily.GUI_ICONS);
         float var14 = this.contentX(var1);
         float var15 = this.contentWidth();
         if (this.dragging) {
            long var16 = GLFW.glfwGetCurrentContext();
            if (var16 != 0L && GLFW.glfwGetMouseButton(var16, 0) == 1) {
               this.Ti8Mqm(var3, var14, var15);
               var9 = this.ICQ7r2ltP();
               this.visualPercent = var9;
            } else {
               this.dragging = false;
            }
         }

         float var45 = var2 + sc(15.0F);
         boolean var17 = var3 >= var14 && var3 <= var14 + var15 && var4 >= var45 - sc(6.0F) && var4 <= var45 + var12 + sc(8.0F);
         this.updateHoverState(var17 || this.dragging);
         float var18 = this.hoverAnimation.getProgress();
         String var19 = UtFEQCCU(this.setting.getValue(), this.setting.getStep());
         float var20 = textWidth(FontFamily.INTER_SEMI, var19, var11);
         drawClippedText(
            FontFamily.INTER_MEDIUM,
            this.setting.getName(),
            var14,
            var2 + sc(1.5F),
            Math.max(sc(8.0F), var15 - var20 - sc(8.0F)),
            var10,
            withAlpha(-3223339, var7)
         );
         GuiRenderUtil.text(FontFamily.INTER_SEMI, var19, var14 + var15 - var20, var2 + sc(2.0F), var11, themeAccent(var7));
         float var21 = var14;
         float var22 = var15;
         int var23 = rgba(255, 255, 255, Math.round(var7 * 0.12F));
         GuiRenderUtil.rect(var21, var45, var22, var12, var12 * 0.5F, var23);
         double var24 = this.setting.getStep();
         double var26 = this.setting.getMin();
         double var28 = this.setting.getMax();
         double var30 = var28 - var26;
         if (var24 > 0.0 && var30 > 0.0) {
            int var32 = (int)Math.round(var30 / var24);
            if (var32 > 0 && var32 <= 50) {
               int var33 = rgba(255, 255, 255, Math.round(var7 * 0.14F));

               for (int var34 = 1; var34 < var32; var34++) {
                  float var35 = (float)var34 / var32;
                  GuiRenderUtil.rect(var21 + var22 * var35 - 0.5F, var45 + sc(0.6F), 1.0F, var12 - sc(1.2F), 0.5F, var33);
               }
            }
         }

         int var46 = blend(themeAccent(var7), themeAccent(Math.round(var7 * 0.85F)), var18);
         float var47 = var22 * var9;
         if (var47 > 0.5F) {
            GuiRenderUtil.rect(var21, var45, var47, var12, var12 * 0.5F, var46);
         }

         float var48 = var13 + sc(1.0F) * var18 + (this.dragging ? sc(0.6F) : 0.0F);
         float var49 = var21 + var47;
         float var36 = var45 + var12 * 0.5F;
         GuiRenderUtil.rect(
            var49 - var48 - 1.0F, var36 - var48 - 1.0F, (var48 + 1.0F) * 2.0F, (var48 + 1.0F) * 2.0F, var48 + 1.0F, rgba(0, 0, 0, Math.round(var7 * 0.2F))
         );
         GuiRenderUtil.rect(var49 - var48, var36 - var48, var48 * 2.0F, var48 * 2.0F, var48, rgba(245, 246, 250, var7));
         float var37 = var45 + var12 + sc(3.5F);
         float var38 = sc(7.0F);
         int var39 = rgba(150, 154, 166, Math.round(var7 * 0.85F));
         String var40 = UtFEQCCU(var26, var24);
         String var41 = UtFEQCCU(var26 + var30 * 0.5, var24);
         String var42 = UtFEQCCU(var28, var24);
         GuiRenderUtil.text(FontFamily.INTER_MEDIUM, var40, var21, var37, var38, var39);
         float var43 = textWidth(FontFamily.INTER_MEDIUM, var41, var38);
         GuiRenderUtil.text(FontFamily.INTER_MEDIUM, var41, var21 + var22 * 0.5F - var43 * 0.5F, var37, var38, var39);
         float var44 = textWidth(FontFamily.INTER_MEDIUM, var42, var38);
         GuiRenderUtil.text(FontFamily.INTER_MEDIUM, var42, var21 + var22 - var44, var37, var38, var39);
      }
   }

   @Override
   public float getHeight() {
      return sc(28.0F);
   }

   public void Ti8Mqm(double var1, float var3, float var4) {
      double var5 = this.setting.getMin();
      double var7 = this.setting.getMax();
      double var9 = var7 - var5;
      if (!(var9 <= 0.0) && !(var4 <= 0.0F)) {
         double var11 = Math.max(0.0, Math.min(1.0, (var1 - var3) / var4));
         double var13 = var5 + var9 * var11;
         double var15 = this.setting.getStep();
         if (var15 > 0.0) {
            var13 = Math.round(var13 / var15) * var15;
         }

         this.setting.setValue(var13);
      }
   }

   @Override
   public void mouseClicked(double var1, double var3, int var5, float var6, float var7) {
      float var8 = this.contentX(var6);
      float var9 = this.contentWidth();
      if (var5 == 0) {
         float var10 = var7 + sc(15.0F);
         float var11 = sc(3.0F);
         if (var1 >= var8 && var1 <= var8 + var9 && var3 >= var10 - sc(6.0F) && var3 <= var10 + var11 + sc(8.0F)) {
            this.dragging = true;
            this.Ti8Mqm(var1, var8, var9);
         }
      } else if (var5 == 2) {
         this.setting.reset();
      }
   }

   public static String UtFEQCCU(double var0, double var2) {
      if (var2 >= 1.0) {
         return String.valueOf(Math.round(var0));
      }

      String var4 = String.format(Locale.US, "%.2f", var0);

      while (var4.contains(".") && var4.endsWith("0")) {
         var4 = var4.substring(0, var4.length() - 1);
      }

      return var4.endsWith(".") ? var4.substring(0, var4.length() - 1) : var4;
   }
}
