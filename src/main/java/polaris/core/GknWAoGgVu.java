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


import java.util.List;

@VaQXV
@nGBvL
@Ml5nP
public final class GknWAoGgVu extends NumberSetting<KeybindSetting> {
   public float lastBoxX;
   public final jodMFxaV2CR expandAnim = new jodMFxaV2CR(180L);
   public final String[] modes;
   public static final float RADIUS = 3.0F;
   public static final float OUTLINE = 0.9F;
   public static final float BOX_H = 18.0F;
   public static final float DROP_GAP = 2.0F;
   public float lastDropY;
   public float lastBoxW;
   public float lastBoxY;
   public boolean expanded;
   public static final float NAME_GAP = 3.0F;
   public static final float DROP_PAD = 3.0F;
   public float lastBoxH;
   public static final float ROW_H = 17.0F;
   public static final float NAME_SIZE = 8.5F;
   public static GknWAoGgVu openInstance;

   public GknWAoGgVu(KeybindSetting var1, float var2) {
      super(var1, var2);
      List var3 = var1.getModes();
      this.modes = (String[])((List<?>)var3).toArray(new String[0]);
      this.height = this.getHeight();
   }

   public boolean isExpanded() {
      return this.expanded || this.expandAnim.getProgress() > 0.01F;
   }

   @Override
   public float getHeight() {
      if (this.expanded) {
         this.expandAnim.show();
      } else {
         this.expandAnim.hide();
      }

      return this.ZhNt9GqyY() + this.yw3c1W9Pd(this.expandAnim.getProgress());
   }

   public float yw3c1W9Pd(float var1) {
      return var1 <= 0.01F ? 0.0F : (sc(2.0F) + this.modes.length * sc(17.0F) + sc(3.0F) * 2.0F) * var1;
   }

   @Override
   public void draw(float var1, float var2, int var3, int var4, int var5) {
      if (this.expanded) {
         this.expandAnim.show();
      } else {
         this.expandAnim.hide();
      }

      float var6 = this.expandAnim.getProgress();
      this.height = this.ZhNt9GqyY() + this.yw3c1W9Pd(var6);
      float var7 = this.getVisibilityAlpha();
      int var8 = Math.round(var5 * var7);
      if (var8 > 0) {
         float var9 = sc(2.0F);
         float var10 = sc(8.5F);
         float var11 = sc(18.0F);
         float var12 = var1 + var9;
         float var13 = Math.max(sc(8.0F), this.width - var9 * 2.0F);
         drawClippedText(FontFamily.INTER_MEDIUM, this.setting.getName(), var12, var2, var13, var10, withAlpha(-3223339, var8));
         float var14 = var12;
         float var15 = var2 + var10 + sc(3.0F);
         float var16 = var13;
         this.lastBoxX = var14;
         this.lastBoxY = var15;
         this.lastBoxW = var16;
         this.lastBoxH = var11;
         this.lastDropY = var15 + var11 + sc(2.0F);
         boolean var17 = var3 >= var14 && var3 <= var14 + var16 && var4 >= var15 && var4 <= var15 + var11;
         this.updateHoverState(var17 || this.expanded);
         float var18 = this.hoverAnimation.getProgress();
         int var19 = blend(rgba(255, 255, 255, Math.round(var8 * 0.16F)), rgba(255, 255, 255, Math.round(var8 * 0.42F)), var18);
         var19 = blend(var19, themeAccent(Math.round(var8 * 0.55F)), var6);
         float var20 = sc(3.0F);
         GuiRenderUtil.outline(var14, var15, var16, var11, var20, sc(0.9F), var19);
         float var21 = sc(11.0F);
         float var22 = sc(10.0F);
         float var23 = sc(8.5F);
         String var24 = this.setting.getValue() != null ? this.setting.getValue() : "";
         float var25 = var14 + sc(7.0F);
         JGflFl5xwcndng.icon("cataclysm:icons/menu/new/enum.png", var25, var15 + (var11 - var21) * 0.5F, var21, withAlpha(-7433056, var8));
         float var26 = var14 + var16 - sc(7.0F) - var22;
         JGflFl5xwcndng.icon(
            "cataclysm:icons/menu/new/arrow.png", var26, var15 + (var11 - var22) * 0.5F, var22, blend(withAlpha(-7433056, var8), themeAccent(var8), var6)
         );
         float var27 = var25 + var21 + sc(5.0F);
         float var28 = Math.max(sc(6.0F), var26 - var27 - sc(6.0F));
         drawClippedText(FontFamily.INTER_SEMI, var24, var27, var15 + (var11 - var23) * 0.5F, var28, var23, withAlpha(-1644306, var8));
         if (var6 > 0.02F) {
            float var29 = this.lastDropY;
            float var30 = sc(17.0F);
            float var31 = sc(3.0F);
            float var32 = this.modes.length * var30 + var31 * 2.0F;
            int var33 = Math.round(var8 * var6);
            float var34 = sc(3.0F);
            int var35 = rgba(255, 255, 255, Math.min(48, Math.round(44.0F * (var33 / 255.0F))));
            GuiRenderUtil.outline(var14, var29, var16, var32 * var6, var34, sc(0.9F), var35);
            float var36 = var32 * var6;
            String var37 = this.setting.getValue();

            for (int var38 = 0; var38 < this.modes.length; var38++) {
               float var39 = var29 + var31 + var38 * var30;
               if (var39 + var30 * 0.3F > var29 + var36) {
                  break;
               }

               boolean var40 = var37 != null && var37.equalsIgnoreCase(this.modes[var38]);
               boolean var41 = var3 >= var14 && var3 <= var14 + var16 && var4 >= var39 && var4 <= var39 + var30;
               if (var40 || var41) {
                  int var42 = var40 ? themeAccent(Math.round(var33 * 0.28F)) : rgba(255, 255, 255, Math.round(var33 * 0.07F));
                  GuiRenderUtil.rect(var14 + sc(3.0F), var39 + sc(1.0F), var16 - sc(6.0F), var30 - sc(2.0F), sc(2.0F), var42);
               }

               float var44 = sc(8.5F);
               drawClippedText(
                  FontFamily.INTER_SEMI,
                  this.modes[var38],
                  var14 + sc(9.0F),
                  var39 + (var30 - var44) * 0.5F,
                  var16 - sc(28.0F),
                  var44,
                  withAlpha(var40 ? -1 : -4143924, var33)
               );
               if (var40) {
                  JGflFl5xwcndng.iconCentered(
                     "cataclysm:icons/menu/new/checkmark.png", var14 + var16 - sc(13.0F), var39 + var30 * 0.5F, sc(9.0F), rgba(255, 255, 255, var33)
                  );
               }
            }
         }
      }
   }

   public void collapse() {
      this.expanded = false;
      this.expandAnim.hide();
      if (openInstance == this) {
         openInstance = null;
      }
   }

   public float ZhNt9GqyY() {
      return sc(30.5F);
   }

   @Override
   public void mouseClicked(double var1, double var3, int var5, float var6, float var7) {
      if (var5 == 0) {
         float var8 = sc(2.0F);
         float var9 = sc(8.5F);
         float var10 = sc(18.0F);
         float var11 = var6 + var8;
         float var12 = Math.max(sc(8.0F), this.width - var8 * 2.0F);
         float var13 = var11;
         float var14 = var7 + var9 + sc(3.0F);
         float var15 = var12;
         float var16 = var14 + var10 + sc(2.0F);
         float var17 = sc(17.0F);
         float var18 = sc(3.0F);
         this.lastBoxX = var13;
         this.lastBoxY = var14;
         this.lastBoxW = var15;
         this.lastBoxH = var10;
         this.lastDropY = var16;
         if (this.expanded || this.expandAnim.getProgress() > 0.4F) {
            for (int var19 = 0; var19 < this.modes.length; var19++) {
               float var20 = var16 + var18 + var19 * var17;
               if (var1 >= var13 && var1 <= var13 + var15 && var3 >= var20 && var3 <= var20 + var17) {
                  this.setting.setValue(this.modes[var19]);
                  this.collapse();
                  return;
               }
            }
         }

         if (var1 >= var13 && var1 <= var13 + var15 && var3 >= var14 && var3 <= var14 + var10) {
            if (this.expanded) {
               this.collapse();
            } else {
               if (openInstance != null && openInstance != this) {
                  openInstance.collapse();
               }

               this.expanded = true;
               this.expandAnim.show();
               openInstance = this;
            }
         }
      }
   }
}
