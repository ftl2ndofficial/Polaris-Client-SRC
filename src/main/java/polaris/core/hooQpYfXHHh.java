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


import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.screen.ChatScreen;

@nGBvL
@VaQXV
public final class hooQpYfXHHh extends qy08BEOirmQ {
   public final ItemStack[] demoArmor;
   public static final float ITEM = 16.0F;
   public final zxqxHGXdTV percentAnim;
   public final zxqxHGXdTV showAnim = new zxqxHGXdTV();
   public static final float PERCENT_SIZE = 7.0F;
   private static final EquipmentSlot[] SLOTS = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
   public static final float EDGE_THRESHOLD = 25.0F;
   public static final float STEP = 20.0F;
   public final ModeSetting percents;
   public final XjZ2MDWaOtl demoTimer;
   public static final float RIGHT_EDGE_PAD = 80.0F;
   private static final Item[][] DEMO_PIECES = new Item[][]{
      {Items.LEATHER_HELMET, Items.IRON_HELMET, Items.GOLDEN_HELMET, Items.DIAMOND_HELMET, Items.NETHERITE_HELMET},
      {Items.LEATHER_CHESTPLATE, Items.IRON_CHESTPLATE, Items.GOLDEN_CHESTPLATE, Items.DIAMOND_CHESTPLATE, Items.NETHERITE_CHESTPLATE},
      {Items.LEATHER_LEGGINGS, Items.IRON_LEGGINGS, Items.GOLDEN_LEGGINGS, Items.DIAMOND_LEGGINGS, Items.NETHERITE_LEGGINGS},
      {Items.LEATHER_BOOTS, Items.IRON_BOOTS, Items.GOLDEN_BOOTS, Items.DIAMOND_BOOTS, Items.NETHERITE_BOOTS}
   };

   public hooQpYfXHHh() {
      super("armor", "Armor", 60.0F, 40.0F, 80.0F, 20.0F);
      this.percentAnim = new zxqxHGXdTV();
      this.demoTimer = new XjZ2MDWaOtl();
      this.demoArmor = new ItemStack[4];
      this.percents = new ModeSetting(
         "Прочность в процентах",
         "Show armor durability as percent above each piece.",
         true
      );
      this.showAnim.set(0.0);
      this.percentAnim.set(0.0);
      this.CqhtYHiOX();
   }

   @Override
   public void render() {
      if (this.selected() && this.mc.player != null && this.mc.getWindow() != null) {
         boolean var1 = false;

         for (EquipmentSlot var5 : SLOTS) {
            if (!this.mc.player.getEquippedStack(var5).isEmpty()) {
               var1 = true;
               break;
            }
         }

         boolean var27 = !var1 && (this.mc.currentScreen instanceof ChatScreen || this.editPreview());
         boolean var28 = var1 || var27;
         this.showAnim.update();
         this.showAnim.run(var28 ? 1.0 : 0.0, 0.28F, var28 ? iWqUxwe7xRJ2JQOd.EXPO_OUT : iWqUxwe7xRJ2JQOd.EXPO_IN, true);
         float var29 = this.showAnim.get();
         this.contentVisible(var28 || var29 > 0.01F);
         if (!(var29 <= 0.01F)) {
            if (var27 && this.demoTimer.finished(2000.0)) {
               this.CqhtYHiOX();
               this.demoTimer.reset();
            }

            float var30 = GuiRenderUtil.getFixedScaledWidth();
            float var6 = GuiRenderUtil.getFixedScaledHeight();
            float var7 = this.drag.x;
            float var8 = this.drag.y;
            boolean var9 = var7 <= 25.0F || var7 >= var30 - 80.0F;
            this.percentAnim.update();
            this.percentAnim.run(this.percents.getValue() ? 1.0 : 0.0, 0.25, iWqUxwe7xRJ2JQOd.SINE_OUT, true);
            float var10 = this.percentAnim.get();
            float[] var11 = OVFE31ufj6dr(var7, var8, var30, var6, var9);
            float var12 = H8WoV9BE(var11[0], var7, var29);
            float var13 = H8WoV9BE(var11[1], var8, var29);
            float var14 = var12;
            float var15 = var13;
            float var16 = 0.0F;
            int var17 = 0;

            for (int var18 = 0; var18 < SLOTS.length; var18++) {
               ItemStack var19 = var27 ? this.demoArmor[var18] : this.mc.player.getEquippedStack(SLOTS[var18]);
               if (var19 != null && !var19.isEmpty()) {
                  hZGBvzNjAA4.item(var19, var14, var15, 16.0F, cpvUlEyKyAsTTX.decorated(var29));
                  if (var10 > 0.02F && var19.isDamageable() && var19.getMaxDamage() > 0) {
                     int var20 = var19.getMaxDamage() - var19.getDamage();
                     float var21 = (float)var20 / var19.getMaxDamage() * 100.0F;
                     if (Float.isNaN(var21)) {
                        var21 = 100.0F;
                     }

                     String var22 = String.format("%.0f%%", var21);
                     float var23 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var22, 7.0F);
                     var16 = Math.max(var16, var23);
                     float var24 = var14 + 8.0F - var23 * 0.5F + 0.5F;
                     float var25 = var9 ? var15 - 6.5F : var15 - 8.5F;
                     int var26 = ColorUtil.rgba(255, 255, 255, Math.round(255.0F * var29 * var10));
                     GuiRenderUtil.text(FontFamily.SEMIBOLD, var22, var24, var25, 7.0F, var26);
                  }

                  if (var9) {
                     var15 += 20.0F;
                  } else {
                     var14 += 20.0F;
                  }

                  var17++;
               } else if (var27) {
                  if (var9) {
                     var15 += 20.0F;
                  } else {
                     var14 += 20.0F;
                  }
               }
            }

            if (var17 <= 0 && !var27) {
               this.size(20.0F, 20.0F);
            } else {
               if (var9) {
                  float var31 = Math.max(16.0F, var16 + 4.0F);
                  float var33 = Math.max(20.0F, var17 * 20.0F);
                  this.size(Math.max(18.0F, var31), var33);
               } else {
                  float var32 = Math.max(20.0F, var17 * 20.0F);
                  float var34 = 20.0F + (var10 > 0.5F ? 8.0F : 0.0F);
                  this.size(var32, Math.max(18.0F, var34));
               }
            }
         }
      } else {
         this.contentVisible(false);
      }
   }

   private static float[] OVFE31ufj6dr(float var0, float var1, float var2, float var3, boolean var4) {
      float[][] var5 = var4
         ? new float[][]{{-12.0F, var1}, {var2 + 12.0F, var1}, {var0, -12.0F}, {var0, var3 + 12.0F}}
         : new float[][]{{var0, -12.0F}, {var0, var3 + 12.0F}, {-12.0F, var1}, {var2 + 12.0F, var1}};
      float var6 = Float.MAX_VALUE;
      float var7 = var0;
      float var8 = var1;

      for (float[] var12 : var5) {
         float var13 = var12[0] - var0;
         float var14 = var12[1] - var1;
         float var15 = var13 * var13 + var14 * var14;
         if (var15 < var6) {
            var6 = var15;
            var7 = var12[0];
            var8 = var12[1];
         }
      }

      return new float[]{var7, var8};
   }

   public void CqhtYHiOX() {
      for (int var1 = 0; var1 < 4; var1++) {
         Item[] var2 = DEMO_PIECES[var1];
         int var3 = (int)(Math.random() * var2.length);
         ItemStack var4 = var2[var3].getDefaultStack();
         if (Math.random() < 0.7 && var4.isDamageable()) {
            int var5 = var4.getMaxDamage();
            int var6 = (int)(Math.random() * var5 * 0.8);
            var4.setDamage(var6);
         }

         this.demoArmor[var1] = var4;
      }
   }

   public static float H8WoV9BE(float var0, float var1, float var2) {
      var2 = MathHelper.clamp(var2, 0.0F, 1.0F);
      return var0 + (var1 - var0) * var2;
   }
}
