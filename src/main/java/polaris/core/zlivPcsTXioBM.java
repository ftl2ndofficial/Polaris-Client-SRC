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


import net.minecraft.item.ItemStack;
import net.minecraft.client.MinecraftClient;

@nGBvL
public final class zlivPcsTXioBM implements sYwjxOjZLwaMMcz9 {
   public static final cpvUlEyKyAsTTX ITEM_OPTIONS = cpvUlEyKyAsTTX.noDecorations(1.0F);
   public static float animatedSelectedX;
   public static float offhandProgress;
   public static float lastHotbarY = Float.NaN;
   public static float lastHotbarX = Float.NaN;
   public static long lastAnimationMs;
   public static long lastOffhandAnimationMs;
   public static final MinecraftClient mc = MinecraftClient.getInstance();
   public static ItemStack lastOffhandStack = ItemStack.EMPTY;

   public static void JRpbogRHw4c(ItemStack var0, float var1, float var2, float var3, float var4) {
      if (var0.getCount() > 1) {
         String var5 = Integer.toString(var0.getCount());
         float var6 = Math.max(4.0F, Math.min(6.0F, var3 * 0.5F));
         float var7 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var5, var6);
         float var8 = var1 + var3 - var7 + var3 * 0.08F;
         float var9 = var2 + var3 - var6 + var3 * 0.04F;
         float var10 = Math.max(0.35F, Math.min(0.75F, var3 * 0.07F));
         GuiRenderUtil.text(FontFamily.SEMIBOLD, var5, var8 + var10, var9 + var10, var6, ColorUtil.rgba(0, 0, 0, Math.round(170.0F * var4)));
         GuiRenderUtil.text(FontFamily.SEMIBOLD, var5, var8, var9, var6, ColorUtil.rgba(255, 255, 255, Math.round(255.0F * var4)));
      }
   }

   public static void pyAM8IE(ItemStack var0, float var1, float var2, float var3, float var4) {
      if (!var0.isEmpty() && !(var4 <= 0.01F)) {
         jCUELk(var0, var1, var2, var3, var4);
         cSsscFjb2K(var0, var1, var2, var3, var4);
         JRpbogRHw4c(var0, var1, var2, var3, var4);
      }
   }

   public static void MdMNPM(int var0, float var1, float var2, float var3) {
      String var4 = String.valueOf(var0 + 1);
      float var5 = 6.0F;
      float var6 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var4, var5);
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var4, var1 + (var3 - var6) * 0.5F + 0.5F, var2 + (var3 - var5) * 0.4F, var5, -6908266);
   }

   public static void cSsscFjb2K(ItemStack var0, float var1, float var2, float var3, float var4) {
      if (var0.isItemBarVisible()) {
         float var5 = Math.max(8.0F, var3 * 0.78F);
         float var6 = Math.max(1.5F, var3 * 0.07F);
         float var7 = var1 + (var3 - var5) * 0.5F;
         float var8 = var2 + var3 - var6 - Math.max(1.0F, var3 * 0.08F);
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

   public void cYpxD9SAPGB(qKEtizNxSv var1) {
      HQYMOA2zFW var2 = HQYMOA2zFW.current();
      int var3 = var2.backgroundWithAlpha(Math.round(255.0F * var2.hudOpacity));
      int var4 = ColorUtil.rgba(128, 128, 128, 55);
      frjNbUbs2zkFZF.background(
         var1.fullX - var1.paddingX,
         var1.y - var1.paddingY,
         var1.fullWidth + var1.paddingX * 2.0F,
         var1.slot + var1.paddingY * 2.0F,
         6.0F,
         HQYMOA2zFW.BLUR_RADIUS,
         1.2F,
         var3
      );
      qy08BEOirmQ.drawShine(
         var1.fullX - var1.paddingX, var1.y - var1.paddingY, var1.fullWidth + var1.paddingX * 2.0F, var1.slot + var1.paddingY * 2.0F, 6.0F, 1.0F
      );
      GuiRenderUtil.rect(var1.selectedX, var1.y, var1.slot, var1.slot, 4.0F, var4);

      for (int var5 = 0; var5 < 9; var5++) {
         float var6 = var1.x + var5 * (var1.slot + var1.gap);
         ItemStack var7 = mc.player.getInventory().getStack(var5);
         if (var7.isEmpty()) {
            MdMNPM(var5, var6, var1.y, var1.slot);
         } else {
            hZGBvzNjAA4.item(var7, var6 + 0.75F, var1.y + 0.75F, 16.0F, ITEM_OPTIONS);
         }
      }

      if (var1.offhandAlpha > 0.01F && !var1.offhandStack.isEmpty()) {
         hZGBvzNjAA4.item(var1.offhandStack, var1.offhandX + 0.75F, var1.y + 0.75F, 16.0F, ITEM_OPTIONS.alpha(var1.offhandAlpha));
      }

      for (int var8 = 0; var8 < 9; var8++) {
         float var9 = var1.x + var8 * (var1.slot + var1.gap);
         ItemStack var10 = mc.player.getInventory().getStack(var8);
         if (!var10.isEmpty()) {
            pyAM8IE(var10, var9 + 0.75F, var1.y + 0.75F, 16.0F, 1.0F);
         }
      }

      if (var1.offhandAlpha > 0.01F && !var1.offhandStack.isEmpty()) {
         pyAM8IE(var1.offhandStack, var1.offhandX + 0.75F, var1.y + 0.75F, 16.0F, var1.offhandAlpha);
      }
   }

   public static float r8LDKpCN7(float var0, float var1, float var2, float var3) {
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

   @Override
   public void render() {
      qKEtizNxSv var1 = this.YcrZXuVzjq();
      if (var1 != null) {
         this.cYpxD9SAPGB(var1);
      }
   }

   public qKEtizNxSv YcrZXuVzjq() {
      if (mc.player != null && mc.getWindow() != null) {
         float var1 = GuiRenderUtil.getFixedScaledWidth();
         float var2 = GuiRenderUtil.getFixedScaledHeight();
         float var3 = 17.5F;
         float var4 = 2.5F;
         float var5 = var3 * 9.0F + var4 * 8.0F;
         float var6 = var1 / 2.0F - var5 / 2.0F;
         float var7 = var2 - 21.0F;
         float var8 = var4;
         float var9 = var6 - var8 - var3;
         ItemStack var10 = mc.player.getOffHandStack();
         if (!var10.isEmpty()) {
            lastOffhandStack = var10.copy();
         }

         float var11 = Cy8LacFpXNWT(!var10.isEmpty());
         float var12 = (var3 + var8) * var11;
         float var13 = var6 - var12;
         float var14 = var5 + var12;
         float var15 = 4.0F;
         float var16 = 3.0F;
         float var17 = r8LDKpCN7(var6, var7, var3, var4);
         ItemStack var18 = lastOffhandStack.copy();
         if (var11 <= 0.01F && var10.isEmpty()) {
            lastOffhandStack = ItemStack.EMPTY;
         }

         return new qKEtizNxSv(var6, var7, var3, var4, var13, var14, var15, var16, var17, var9, var11, var18);
      } else {
         return null;
      }
   }

   public static float Cy8LacFpXNWT(boolean var0) {
      float var1 = var0 ? 1.0F : 0.0F;
      long var2 = System.currentTimeMillis();
      if (lastOffhandAnimationMs == 0L) {
         lastOffhandAnimationMs = var2;
      }

      float var4 = Math.min((float)(var2 - lastOffhandAnimationMs) / 1000.0F, 0.05F);
      lastOffhandAnimationMs = var2;
      float var5 = 50.0F;
      float var6 = 1.0F - (float)Math.exp(-var5 * var4);
      offhandProgress = offhandProgress + (var1 - offhandProgress) * var6;
      if (Math.abs(var1 - offhandProgress) < 0.01F) {
         offhandProgress = var1;
      }

      return offhandProgress;
   }

   public static void jCUELk(ItemStack var0, float var1, float var2, float var3, float var4) {
      if (mc.player != null) {
         float var5 = mc.player.getItemCooldownManager().getCooldownProgress(var0, 0.0F);
         if (!(var5 <= 0.0F)) {
            float var6 = var3 * Math.max(0.0F, Math.min(1.0F, var5));
            GuiRenderUtil.rect(var1, var2 + var3 - var6, var3, var6, 1.0F, ColorUtil.rgba(0, 0, 0, Math.round(145.0F * var4)));
         }
      }
   }
}
