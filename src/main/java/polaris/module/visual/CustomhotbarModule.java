package polaris.module.visual;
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
import net.minecraft.item.ItemStack;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

@Ml5nP
@SRt3sbY
@esYAbDw
public final class CustomhotbarModule extends Module {
   public static long lastAnimationMs;
   public static float lastHotbarY = Float.NaN;
   public static final MinecraftClient mc = MinecraftClient.getInstance();
   private static final EquipmentSlot[] ARMOR_SLOTS = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
   public static float animatedSelectedX;
   public static float offhandProgress;
   public static long lastOffhandAnimationMs;
   public static float lastHotbarX = Float.NaN;
   public static CustomhotbarModule instance;
   public static ItemStack lastOffhandStack = ItemStack.EMPTY;

   public CustomhotbarModule() {
      super(
         "CustomHotbar",
         "Renders a custom hotbar.",
         Category.VISUAL
      );
      instance = this;
   }

   public static float jlTzCwoiYt0s(float var0, float var1, float var2, float var3) {
      int var4 = mc.player.getInventory().getSelectedSlot();
      float var5 = var0 + var4 * (var2 + var3);
      long var6 = System.currentTimeMillis();
      boolean var8 = Float.isNaN(lastHotbarX) || Math.abs(lastHotbarX - var0) > 1.0F || Math.abs(lastHotbarY - var1) > 1.0F;
      if (!var8 && lastAnimationMs != 0L) {
         float var9 = Math.min((float)(var6 - lastAnimationMs) / 1000.0F, 0.05F);
         lastAnimationMs = var6;
         lastHotbarX = var0;
         lastHotbarY = var1;
         float var10 = 20.0F;
         float var11 = 1.0F - (float)Math.exp(-var10 * var9);
         animatedSelectedX = animatedSelectedX + (var5 - animatedSelectedX) * var11;
         if (Math.abs(var5 - animatedSelectedX) < 0.05F) {
            animatedSelectedX = var5;
         }

         return animatedSelectedX;
      } else {
         animatedSelectedX = var5;
         lastAnimationMs = var6;
         lastHotbarX = var0;
         lastHotbarY = var1;
         return animatedSelectedX;
      }
   }

   public static void DfbVNMM(ItemStack var0) {
      if (!var0.isEmpty()) {
         if (DZaNw3DN(lastOffhandStack, var0)) {
            lastOffhandStack = var0.copy();
         }
      }
   }

   public static void gree8iG(float var0, float var1, float var2, float var3, float var4, float var5) {
      int var6 = 0;

      for (EquipmentSlot var10 : ARMOR_SLOTS) {
         ItemStack var11 = mc.player.getEquippedStack(var10);
         if (!var11.isEmpty()) {
            float var12 = var0 + var6 * (var3 + var4);
            uEcWTAdYY(var11, var12 + (var3 - var5) * 0.5F, var1 + (var2 - var5) * 0.5F, var5, 1.0F);
            var6++;
         }
      }
   }

   public static void fSFUlgWF(DrawContext var0, ItemStack var1, float var2, float var3, float var4) {
      if (var0 != null && !var1.isEmpty() && !(var4 <= 0.0F)) {
         float var5 = var4 / 16.0F;
         var0.getMatrices().pushMatrix();

         try {
            kGFfU7tSDUVk.applyGuiScaleIndependence(var0.getMatrices());
            var0.getMatrices().translate(var2, var3);
            var0.getMatrices().scale(var5);
            var0.drawItem(var1, 0, 0);
         } finally {
            var0.getMatrices().popMatrix();
         }
      }
   }

   public static int EzQc8MJr() {
      int var0 = 0;

      for (EquipmentSlot var4 : ARMOR_SLOTS) {
         ItemStack var5 = mc.player.getEquippedStack(var4);
         if (!var5.isEmpty()) {
            var0++;
         }
      }

      return var0;
   }

   public static boolean DZaNw3DN(ItemStack var0, ItemStack var1) {
      return var0.isEmpty()
         || var0.getItem() != var1.getItem()
         || var0.getCount() != var1.getCount()
         || var0.getDamage() != var1.getDamage()
         || var0.isItemBarVisible() != var1.isItemBarVisible()
         || var0.getItemBarStep() != var1.getItemBarStep()
         || var0.getItemBarColor() != var1.getItemBarColor();
   }

   public static void render(DrawContext var0) {
      if (mc.player != null && mc.getWindow() != null) {
         GuiRenderUtil.beginFrame(var0);
         int var1 = mc.getWindow().getScaledWidth();
         int var2 = mc.getWindow().getScaledHeight();
         float var3 = 17.5F;
         float var4 = 2.5F;
         float var5 = var3 * 9.0F + var4 * 8.0F;
         float var6 = var1 / 2.0F - var5 / 2.0F;
         float var7 = var2 - 21;
         float var8 = var4;
         float var9 = var6 - var8 - var3;
         int var10 = EzQc8MJr();
         float var11 = 14.0F;
         float var12 = 1.8F;
         float var13 = 11.5F;
         float var14 = var10 > 0 ? var4 : 0.0F;
         float var15 = var10 > 0 ? var10 * var11 + (var10 - 1) * var12 : 0.0F;
         float var16 = var6 + var5 + var14;
         ItemStack var17 = mc.player.getOffHandStack();
         DfbVNMM(var17);
         float var18 = fcLBOEpHud(!var17.isEmpty());
         float var19 = (var3 + var8) * var18;
         float var20 = var14 + var15;
         float var21 = var6 - var19;
         float var22 = var5 + var19 + var20;
         float var23 = 4.0F;
         float var24 = 3.0F;
         byte var25 = -1;
         int var26 = 1429222458;
         int var27 = 570425344;
         byte var28 = -1;
         GuiRenderUtil.blur(var21 - var23, var7 - var24, var22 + var23 * 2.0F, var3 + var24 * 2.0F, 6.0F, 18.0F, 11.0F, var25);
         GuiRenderUtil.rect(var21 - var23, var7 - var24, var22 + var23 * 2.0F, var3 + var24 * 2.0F, 6.0F, var26);
         GuiRenderUtil.rect(var21 - var23, var7 - var24, var22 + var23 * 2.0F, var3 + var24 * 2.0F, 6.0F, var27);
         if (var18 > 0.01F) {
            GuiRenderUtil.rect(var6 - var8 * 0.5F - 0.5F, var7 + 3.0F, 1.0F, var3 - 6.0F, 0.0F, ColorUtil.multAlpha(587202559, var18));
         }

         if (var10 > 0) {
            GuiRenderUtil.rect(var6 + var5 + var14 * 0.5F - 0.5F, var7 + 3.0F, 1.0F, var3 - 6.0F, 0.0F, 587202559);
         }

         for (int var29 = 0; var29 < 9; var29++) {
            float var30 = var6 + var29 * (var3 + var4);
            if (var29 > 0) {
               GuiRenderUtil.rect(var30 - var4 * 0.5F - 0.5F, var7 + 3.0F, 1.0F, var3 - 6.0F, 0.0F, 587202559);
            }
         }

         for (int var32 = 1; var32 < var10; var32++) {
            float var35 = var16 + var32 * (var11 + var12);
            GuiRenderUtil.rect(var35 - var12 * 0.5F - 0.5F, var7 + 4.0F, 1.0F, var3 - 8.0F, 0.0F, 419430399);
         }

         GuiRenderUtil.rect(jlTzCwoiYt0s(var6, var7, var3, var4), var7, var3, var3, 5.0F, var28);
         GuiRenderUtil.flush();

         for (int var33 = 0; var33 < 9; var33++) {
            float var36 = var6 + var33 * (var3 + var4);
            ItemStack var31 = mc.player.getInventory().getStack(var33);
            if (!var31.isEmpty()) {
               fSFUlgWF(var0, var31, var36 + 1.5F, var7 + 1.5F, 14.0F);
            }
         }

         if (var18 > 0.01F && !lastOffhandStack.isEmpty()) {
            fSFUlgWF(var0, lastOffhandStack, var9 + 1.5F, var7 + 1.5F, 14.0F);
         }

         ug9D7FekqTmj(var0, var16, var7, var3, var11, var12, var13);
         var0.createNewRootLayer();
         GuiRenderUtil.beginFrame(var0);

         for (int var34 = 0; var34 < 9; var34++) {
            float var37 = var6 + var34 * (var3 + var4);
            ItemStack var38 = mc.player.getInventory().getStack(var34);
            if (var38.isEmpty()) {
               fa1qGee(var34, var37, var7, var3);
            } else {
               uEcWTAdYY(var38, var37 + 1.5F, var7 + 1.5F, 14.0F, 1.0F);
               zkMmccAJr(var38, var37, var7, var3);
            }
         }

         if (!lastOffhandStack.isEmpty()) {
            uEcWTAdYY(lastOffhandStack, var9 + 1.5F, var7 + 1.5F, 14.0F, var18);
         }

         vTz8LTXSXOQQ(lastOffhandStack, var9, var7, var3, var18);
         gree8iG(var16, var7, var3, var11, var12, var13);
         if (var18 <= 0.01F && var17.isEmpty()) {
            lastOffhandStack = ItemStack.EMPTY;
         }

         GuiRenderUtil.flush();
         var0.createNewRootLayer();
      }
   }

   public static void xBKKoAP(ItemStack var0, float var1, float var2, float var3, float var4) {
      if (var0.isItemBarVisible()) {
         float var5 = Math.max(7.0F, var3 * 0.78F);
         float var6 = Math.max(1.2F, var3 * 0.08F);
         float var7 = var1 + (var3 - var5) * 0.5F;
         float var8 = var2 + var3 - var6 - Math.max(0.8F, var3 * 0.08F);
         float var9 = Math.max(0.0F, Math.min(1.0F, var0.getItemBarStep() / 13.0F));
         int var10 = var0.getItemBarColor();
         GuiRenderUtil.rect(var7, var8, var5, var6, var6 * 0.5F, ColorUtil.rgba(0, 0, 0, Math.round(150.0F * var4)));
         GuiRenderUtil.rect(
            var7,
            var8,
            Math.max(1.0F, var5 * var9),
            var6,
            var6 * 0.5F,
            ColorUtil.rgba(var10 >>> 16 & 0xFF, var10 >>> 8 & 0xFF, var10 & 0xFF, Math.round(240.0F * var4))
         );
      }
   }

   public static void zkMmccAJr(ItemStack var0, float var1, float var2, float var3) {
      vTz8LTXSXOQQ(var0, var1, var2, var3, 1.0F);
   }

   public static void ug9D7FekqTmj(DrawContext var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      int var7 = 0;

      for (EquipmentSlot var11 : ARMOR_SLOTS) {
         ItemStack var12 = mc.player.getEquippedStack(var11);
         if (!var12.isEmpty()) {
            float var13 = var1 + var7 * (var4 + var5);
            fSFUlgWF(var0, var12, var13 + (var4 - var6) * 0.5F, var2 + (var3 - var6) * 0.5F, var6);
            var7++;
         }
      }
   }

   public static void uEcWTAdYY(ItemStack var0, float var1, float var2, float var3, float var4) {
      if (!var0.isEmpty() && !(var4 <= 0.01F)) {
         IlsqDgNv0Nn(var0, var1, var2, var3, var4);
         xBKKoAP(var0, var1, var2, var3, var4);
      }
   }

   public static void vTz8LTXSXOQQ(ItemStack var0, float var1, float var2, float var3, float var4) {
      if (!var0.isEmpty() && var0.getCount() > 1) {
         String var5 = var0.getCount() > 99 ? "99+" : String.valueOf(var0.getCount());
         float var6 = 5.5F;
         float var7 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var5, var6);
         float var8 = var1 + var3 - var7 - 0.5F;
         float var9 = var2 + var3 - var6 - 0.5F;
         GuiRenderUtil.text(FontFamily.SEMIBOLD, var5, var8 + 0.7F, var9 + 0.7F, var6, ColorUtil.multAlpha(-1442840576, var4));
         GuiRenderUtil.text(FontFamily.SEMIBOLD, var5, var8, var9, var6, ColorUtil.multAlpha(-1, var4));
      }
   }

   public static void IlsqDgNv0Nn(ItemStack var0, float var1, float var2, float var3, float var4) {
      float var5 = mc.player.getItemCooldownManager().getCooldownProgress(var0, 0.0F);
      if (!(var5 <= 0.0F)) {
         float var6 = var3 * Math.max(0.0F, Math.min(1.0F, var5));
         GuiRenderUtil.rect(var1, var2 + var3 - var6, var3, var6, 1.0F, ColorUtil.rgba(0, 0, 0, Math.round(145.0F * var4)));
      }
   }

   public static float fcLBOEpHud(boolean var0) {
      float var1 = var0 ? 1.0F : 0.0F;
      long var2 = System.currentTimeMillis();
      if (lastOffhandAnimationMs == 0L) {
         lastOffhandAnimationMs = var2;
      }

      float var4 = Math.min((float)(var2 - lastOffhandAnimationMs) / 1000.0F, 0.05F);
      lastOffhandAnimationMs = var2;
      float var5 = 14.0F;
      float var6 = 1.0F - (float)Math.exp(-var5 * var4);
      offhandProgress = offhandProgress + (var1 - offhandProgress) * var6;
      if (Math.abs(var1 - offhandProgress) < 0.01F) {
         offhandProgress = var1;
      }

      return offhandProgress;
   }

   public static void fa1qGee(int var0, float var1, float var2, float var3) {
      String var4 = String.valueOf(var0 + 1);
      float var5 = 7.0F;
      float var6 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var4, var5);
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var4, var1 + (var3 - var6) * 0.5F, var2 + (var3 - var5) * 0.4F, var5, -6908266);
   }

   public static boolean isActive() {
      return instance != null && instance.isEnabled();
   }
}
