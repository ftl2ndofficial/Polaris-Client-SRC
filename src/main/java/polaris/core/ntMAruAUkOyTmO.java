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

@esYAbDw
@SRt3sbY
@VaQXV
@Ml5nP
public class ntMAruAUkOyTmO extends NumberSetting<ListSetting> {
   public final jodMFxaV2CR pressAnim = new jodMFxaV2CR(160L);
   public static final float BAR_H = 13.0F;
   public static final float SWATCH_STEP = 12.0F;
   public static final int MAX_RECENT = 6;
   public static final float SWATCH_R = 4.0F;
   public static final float BAR_GAP = 3.0F;
   public static final List<Integer> RECENT = new ArrayList<>();
   public static final float NAME_SIZE = 8.5F;
   private static final int[] PRESETS = new int[]{-8472833, -10496, -7965702, -3815736, -3981248, -6760248};

   public ntMAruAUkOyTmO(ListSetting var1, float var2) {
      super(var1, var2);
      this.height = sc(25.5F);
   }

   public List<Integer> edyVeMWNIX() {
      ArrayList var1 = new ArrayList();
      var1.add(themeAccent | 0xFF000000);

      for (int var5 : PRESETS) {
         if (var1.stream().noneMatch(var1x -> (((Integer)var1x) & 16777215) == (var5 & 16777215))) {
            var1.add(var5);
         }
      }

      for (int var7 : RECENT) {
         if (var1.stream().noneMatch(var1x -> (((Integer)var1x) & 16777215) == (var7 & 16777215))) {
            var1.add(var7);
         }
      }

      return var1;
   }

   @Override
   public void draw(float var1, float var2, int var3, int var4, int var5) {
      this.height = this.getHeight();
      float var6 = this.getVisibilityAlpha();
      int var7 = Math.round(var5 * var6);
      if (var7 > 0) {
         float var8 = sc(2.0F);
         float var9 = sc(8.5F);
         float var10 = sc(13.0F);
         float var11 = var1 + var8;
         float var12 = Math.max(sc(8.0F), this.width - var8 * 2.0F);
         drawClippedText(FontFamily.INTER_MEDIUM, this.setting.getName(), var11, var2, var12, var9, withAlpha(-3223339, var7));
         float var13 = var2 + var9 + sc(3.0F);
         boolean var14 = var3 >= var11 && var3 <= var11 + var12 && var4 >= var13 && var4 <= var13 + var10;
         this.updateHoverState(var14);
         float var15 = this.hoverAnimation.getProgress();
         int var16 = blend(rgba(18, 19, 24, Math.round(var7 * 0.92F)), rgba(26, 28, 34, Math.round(var7 * 0.95F)), var15);
         int var17 = rgba(255, 255, 255, Math.round(var7 * (0.1F + 0.05F * var15)));
         float var18 = sc(5.0F);
         GuiRenderUtil.rect(var11, var13, var12, var10, var18, var16);
         GuiRenderUtil.outline(var11, var13, var12, var10, var18, 0.8F, var17);
         Color var19 = this.setting.getValue();
         int var20 = var19.getRGB() & 16777215;
         int var21 = Math.round(var19.getAlpha() * (var7 / 255.0F));
         float var22 = sc(28.0F);
         int var23 = var21 << 24 | var20;

         try {
            GuiRenderUtil.image("cataclysm:icons/menu/new/container.png", var11, var13, var22, var10, var18, var23);
         } catch (Throwable var38) {
            GuiRenderUtil.rect(var11, var13, var22, var10, var18, 0.0F, 0.0F, var18, var23);
         }

         float var24 = sc(10.0F);
         JGflFl5xwcndng.iconCentered(
            "cataclysm:icons/menu/new/brush.png", var11 + var22 * 0.5F, var13 + var10 * 0.5F, var24, rgba(255, 255, 255, Math.round(var7 * 0.9F))
         );
         float var25 = var11 + var22;
         GuiRenderUtil.rect(var25, var13 + sc(2.5F), 1.0F, var10 - sc(5.0F), rgba(255, 255, 255, Math.round(var7 * 0.1F)));
         List var26 = this.edyVeMWNIX();
         float var27 = var25 + sc(7.0F);
         float var28 = var13 + var10 * 0.5F;
         float var29 = sc(12.0F);
         float var30 = sc(4.0F);
         float var31 = var11 + var12 - sc(6.0F);
         int var32 = 0;

         for (int var33 = 0; var33 < var26.size() && !(var27 + var33 * var29 + var30 > var31); var33++) {
            var32++;
         }

         var32 = Math.min(var32, var26.size());

         for (int var40 = 0; var40 < var32; var40++) {
            int var34 = (Integer)var26.get(var40);
            float var35 = var27 + var40 * var29;
            boolean var36 = (var34 & 16777215) == var20;
            float var37 = var30 + (var36 ? sc(1.0F) : 0.0F);
            GuiRenderUtil.rect(var35 - var37, var28 - var37, var37 * 2.0F, var37 * 2.0F, var37, var34 | 0xFF000000);
            if (var36) {
               JGflFl5xwcndng.iconCentered("cataclysm:icons/menu/new/checkmark.png", var35, var28, sc(7.0F), rgba(20, 22, 28, var7));
            }
         }
      }
   }

   public static void pushRecent(int var0) {
      int var1 = var0 | 0xFF000000;
      RECENT.removeIf(var1x -> (((Integer)var1x) & 16777215) == (var1 & 16777215));
      RECENT.add(0, var1);

      while (RECENT.size() > 6) {
         RECENT.remove(RECENT.size() - 1);
      }
   }

   @Override
   public float getHeight() {
      return sc(25.5F);
   }

   @Override
   public void mouseClicked(double var1, double var3, int var5, float var6, float var7) {
      if (var5 == 0 || var5 == 2) {
         if (this.hovered(var6, var7, (int)var1, (int)var3)) {
            float var8 = sc(2.0F);
            float var9 = sc(8.5F);
            float var10 = sc(13.0F);
            float var11 = var6 + var8;
            float var12 = Math.max(sc(8.0F), this.width - var8 * 2.0F);
            float var13 = var7 + var9 + sc(3.0F);
            if (var5 == 2) {
               this.setting.reset();
               this.setting.setSyncTheme(false);
            } else {
               float var14 = sc(28.0F);
               float var15 = var11 + var14;
               float var16 = var15 + sc(7.0F);
               float var17 = var13 + var10 * 0.5F;
               float var18 = sc(12.0F);
               float var19 = sc(4.0F) + sc(2.0F);
               float var20 = var11 + var12 - sc(6.0F);
               List var21 = this.edyVeMWNIX();

               for (int var22 = 0; var22 < var21.size(); var22++) {
                  float var23 = var16 + var22 * var18;
                  if (var23 + var19 > var20) {
                     break;
                  }

                  if (var1 >= var23 - var19 && var1 <= var23 + var19 && var3 >= var17 - var19 && var3 <= var17 + var19) {
                     int var24 = (Integer)var21.get(var22);
                     Color var25 = this.setting.getValue();
                     this.setting.setSyncTheme(false);
                     this.setting.setValue(new Color(var24 >> 16 & 0xFF, var24 >> 8 & 0xFF, var24 & 0xFF, var25.getAlpha()));
                     pushRecent(var24);
                     this.pressAnim.show();
                     return;
                  }
               }

               MTstzqDQn3QHs.get().open(this.setting, (float)var1 + 6.0F, (float)var3 - 10.0F);
               pushRecent(this.setting.getValue().getRGB());
               this.pressAnim.show();
            }
         }
      }
   }
}
