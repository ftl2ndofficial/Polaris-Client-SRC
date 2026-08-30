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
import net.minecraft.client.gui.Click;

@esYAbDw
@VaQXV
@dtp3NYrM8Z
public final class X1Hb2qBCEkUVisFW0 {
   public Category previousCategory;
   public final sKLQwTagTtoIZm headerTransition;
   public Category selectedCategory;
   private final sKLQwTagTtoIZm[] categoryAnimations = new sKLQwTagTtoIZm[Category.values().length];
   public static Category persistedCategory = Category.COMBAT;

   public X1Hb2qBCEkUVisFW0() {
      this.headerTransition = lg2iJxzWMkOQ8.createAnimation(333, lRPvEPWyeCfKmH.FORWARDS);
      this.selectedCategory = persistedCategory;
      short var1 = 220;

      for (Category var5 : Category.values()) {
         lRPvEPWyeCfKmH var6 = var5 == this.selectedCategory ? lRPvEPWyeCfKmH.FORWARDS : lRPvEPWyeCfKmH.BACKWARDS;
         this.categoryAnimations[var5.ordinal()] = lg2iJxzWMkOQ8.createAnimation(var1, var6);
      }
   }

   public void vhnYmcrS(float var1, float var2, Category var3, float var4) {
      int var5 = Math.round(200.0F + 55.0F * var4);
      int var6 = Math.round(200.0F + 55.0F * var4);
      int var7 = new Color(var5, var5, var5, var6).getRGB();
      float var8 = var1 + 22.5F;
      GuiRenderUtil.text(FontFamily.MAINMENUSCREEN, var3.icon(), var8, var2, 10.0F, var7);
   }

   public boolean selectCategory(Category var1) {
      if (var1 != null && var1 != this.selectedCategory) {
         this.previousCategory = this.selectedCategory;
         this.selectedCategory = var1;
         persistedCategory = var1;
         this.headerTransition.setDirection(lRPvEPWyeCfKmH.FORWARDS);
         this.headerTransition.reset();

         for (Category var5 : Category.values()) {
            this.categoryAnimations[var5.ordinal()].setDirection(var5 == this.selectedCategory ? lRPvEPWyeCfKmH.FORWARDS : lRPvEPWyeCfKmH.BACKWARDS);
         }

         return true;
      } else {
         return false;
      }
   }

   public void render(float var1, float var2) {
      float var3 = 70.0F;
      float var4 = 22.5F;
      Category[] var5 = Category.values();

      for (int var6 = 0; var6 < var5.length; var6++) {
         Category var7 = var5[var6];
         this.vhnYmcrS(var1, var2 + var3 + var6 * var4, var7, this.EmoKfw3clY(var7));
      }
   }

   public float EmoKfw3clY(Category var1) {
      return lg2iJxzWMkOQ8.clamp(this.categoryAnimations[var1.ordinal()].getOutput().floatValue(), 0.0F, 1.0F);
   }

   public Category previousCategory() {
      return this.previousCategory;
   }

   public Category selectedCategory() {
      return this.selectedCategory;
   }

   public boolean mouseClicked(Click var1, float var2, float var3) {
      if (var1.button() != 0) {
         return false;
      }

      Category var4 = this.qLRhSYOeOXd(var1.x(), var1.y(), var2, var3);
      if (var4 == null) {
         return false;
      }

      this.selectCategory(var4);
      return true;
   }

   public float headerProgress() {
      return lg2iJxzWMkOQ8.clamp(this.headerTransition.getOutput().floatValue(), 0.0F, 1.0F);
   }

   public Category qLRhSYOeOXd(double var1, double var3, float var5, float var6) {
      float var7 = 7.5F;
      float var8 = 83.0F;
      float var9 = 70.0F;
      float var10 = 22.5F;
      float var11 = 14.0F;
      if (!(var1 < var5 + var7) && !(var1 > var5 + var7 + var8)) {
         Category[] var12 = Category.values();

         for (int var13 = 0; var13 < var12.length; var13++) {
            float var14 = var6 + var9 + var13 * var10;
            if (var3 >= var14 && var3 <= var14 + var11) {
               return var12[var13];
            }
         }

         return null;
      } else {
         return null;
      }
   }
}
