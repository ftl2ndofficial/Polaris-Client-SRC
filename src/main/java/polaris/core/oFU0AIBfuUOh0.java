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
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.client.network.AbstractClientPlayerEntity;

@SRt3sbY
@VaQXV
public final class oFU0AIBfuUOh0 extends qy08BEOirmQ {
   public static final float AVATAR_SIZE = 24.0F;
   public static final float RING_SIZE = 24.0F;
   public static final float WIDTH = 148.0F;
   public float absorptionProgress;
   public float healthProgress;
   public static final float PADDING = 4.0F;
   public LivingEntity lastTarget;
   public static final float HEIGHT = 34.0F;
   public float popupScale = 0.0F;
   public boolean isHoveringName = false;
   public long lastUpdateTime;

   public oFU0AIBfuUOh0() {
      super("targethud", "TargetHud", 140.0F, 130.0F, 148.0F, 34.0F);
   }

   public void YIKDCd(float var1, float var2, float var3, LivingEntity var4) {
      float var5 = var1 + 24.0F + 8.0F;
      float var6 = var2 + 18.0F;
      float var7 = 9.0F;
      float var8 = 2.0F;
      ItemStack[] var9 = new ItemStack[]{
         var4.getMainHandStack(),
         var4.getOffHandStack(),
         var4.getEquippedStack(EquipmentSlot.HEAD),
         var4.getEquippedStack(EquipmentSlot.CHEST),
         var4.getEquippedStack(EquipmentSlot.LEGS),
         var4.getEquippedStack(EquipmentSlot.FEET)
      };

      for (int var10 = 0; var10 < var9.length; var10++) {
         ItemStack var11 = var9[var10];
         float var12 = var5 + var10 * (var7 + var8);
         if (!var11.isEmpty()) {
            hZGBvzNjAA4.item(var11, var12, var6, var7, var3);
         } else {
            float var13 = 6.5F;
            float var14 = var12 + (var7 - var13) * 0.5F;
            float var15 = var6 + (var7 - var13) * 0.5F;
            int var16 = withAlpha(ColorUtil.rgba(140, 145, 155, 255), (int)(170.0F * var3));
            GuiRenderUtil.image("icons/menu/close.png", var14, var15, var13, var13, 0.0F, var16);
         }
      }
   }

   public void SYsEo7LR6vr(float var1, float var2, float var3, LivingEntity var4) {
      float var5 = var1 + 24.0F + 8.0F;
      float var6 = var2 + 4.5F;
      String var7 = var4.getName().getString();
      double var8 = this.mc.mouse.getX() * this.mc.getWindow().getScaledWidth() / this.mc.getWindow().getWidth();
      double var10 = this.mc.mouse.getY() * this.mc.getWindow().getScaledHeight() / this.mc.getWindow().getHeight();
      this.isHoveringName = var8 >= var5 && var8 <= var5 + 65.0F && var10 >= var6 - 2.0F && var10 <= var6 + 10.0F;
      String var12 = this.isHoveringName ? "Скопировать" : var7;
      int var13 = this.isHoveringName ? accentColor() : TEXT_COLOR;
      GuiRenderUtil.text(FontFamily.BOLD, var12, var5, var6, 7.5F, withAlpha(var13, (int)(255.0F * var3)));
   }

   public void OjqvbpsHP(float var1, float var2, float var3, float var4, LivingEntity var5) {
      float var6 = var1 + 148.0F - 4.0F - 24.0F;
      float var7 = var2 + 5.0F;
      float var8 = Math.max(0.0F, var5.getHealth());
      float var9 = Math.max(1.0F, var5.getMaxHealth());
      if (var9 < var8) {
         var9 = var8;
      }

      float var10 = Math.max(0.0F, var5.getAbsorptionAmount());
      float var11 = Math.min(1.0F, var8 / var9);
      float var12 = Math.min(1.0F, var10 / var9);
      this.healthProgress = this.healthProgress + (var11 - this.healthProgress) * var4 * 8.0F;
      this.absorptionProgress = this.absorptionProgress + (var12 - this.absorptionProgress) * var4 * 8.0F;
      int var13 = (int)(255.0F * var3);
      int var14 = withAlpha(BORDER_COLOR, var13);
      int var15 = withAlpha(accentColor(), var13);
      int var16 = withAlpha(ColorUtil.rgba(255, 200, 50, 255), var13);
      GuiRenderUtil.arc(var6, var7, 24.0F, 2.0F, 360.0F, 0.0F, var14);
      float var17 = Math.max(2.0F, this.healthProgress * 360.0F);
      float var18 = -90.0F + var17 / 2.0F;
      GuiRenderUtil.arc(var6, var7, 24.0F, 2.0F, var17, var18, var15);
      if (this.absorptionProgress > 0.01F) {
         float var19 = Math.max(2.0F, this.absorptionProgress * 360.0F);
         GuiRenderUtil.arc(var6, var7, 24.0F, 2.0F, var19, -90.0F + var19 / 2.0F, var16);
      }

      String var21 = Math.round(var8 + var10) + "";
      float var20 = GuiRenderUtil.textWidth(FontFamily.BOLD, var21, 7.5F);
      GuiRenderUtil.text(FontFamily.BOLD, var21, var6 + (24.0F - var20) * 0.5F, var7 + 8.0F, 7.5F, withAlpha(TEXT_COLOR, var13));
   }

   public void Ih0EBW37DIl(float var1, float var2, float var3, LivingEntity var4) {
      float var5 = var1 + 4.0F;
      float var6 = var2 + 5.0F;
      if (var4 instanceof AbstractClientPlayerEntity var7) {
         String var8 = var7.getSkin().body().texturePath().toString();
         int var9 = Math.round(255.0F * var3);
         float var10 = Math.min(1.0F, var4.hurtTime / 10.0F);
         short var11 = 255;
         int var12 = (int)(255.0F * (1.0F - var10));
         int var13 = (int)(255.0F * (1.0F - var10));
         int var14 = new Color(var11, var12, var13, var9).getRGB();
         GuiRenderUtil.imageUvNearest(var8, var5, var6, 24.0F, 24.0F, 4.0F, 1.0F, 0.125F, 0.125F, 0.25F, 0.25F, var14);
         GuiRenderUtil.imageUvNearest(var8, var5, var6, 24.0F, 24.0F, 4.0F, 1.0F, 0.625F, 0.125F, 0.75F, 0.25F, var14);
      } else {
         String var15 = var4.getName().getString();
         String var16 = var4 instanceof PlayerEntity && !var15.isEmpty() ? var15.substring(0, 1).toUpperCase() : "?";
         float var17 = GuiRenderUtil.textWidth(TITLE_FONT, var16, 11.0F);
         GuiRenderUtil.rect(var5, var6, 24.0F, 24.0F, 4.0F, withAlpha(ColorUtil.rgba(128, 128, 128, 30), (int)(255.0F * var3)));
         GuiRenderUtil.text(TITLE_FONT, var16, var5 + (24.0F - var17) * 0.5F + 0.5F, var6 + 6.0F, 11.0F, withAlpha(TEXT_COLOR, (int)(255.0F * var3)));
      }
   }

   @Override
   public boolean mouseClicked(Click var1, boolean var2) {
      if (this.isHoveringName && this.lastTarget != null) {
         this.mc.keyboard.setClipboard(this.lastTarget.getName().getString());
         vgyNmWZgGeCBq.brandmessage("Имя игрока скопировано.");
         return true;
      } else {
         return super.mouseClicked(var1, var2);
      }
   }

   public LivingEntity RXoHRUX1hvrg() {
      if (AuraModule.target != null && AuraModule.target.isAlive()) {
         return AuraModule.target;
      } else {
         return this.mc.targetedEntity instanceof LivingEntity var1 && var1.isAlive() ? var1 : null;
      }
   }

   @Override
   public void render() {
      if (this.mc.player != null && this.mc.world != null) {
         Object var1 = this.RXoHRUX1hvrg();
         boolean var2 = var1 == null && this.editPreview() && this.mc.player != null;
         boolean var3 = var1 != null || var2;
         float var4 = this.contentAlpha(var3);
         if (var4 <= 0.01F) {
            this.popupScale = 0.0F;
         } else {
            if (var2) {
               var1 = this.mc.player;
            } else if (var1 != null) {
               this.lastTarget = (LivingEntity)var1;
            } else if (this.lastTarget != null && this.lastTarget.isAlive()) {
               var1 = this.lastTarget;
            } else {
               if (this.mc.player == null) {
                  return;
               }

               var1 = this.mc.player;
            }

            long var5 = System.currentTimeMillis();
            float var7 = Math.min(0.1F, (float)(var5 - this.lastUpdateTime) / 1000.0F);
            this.lastUpdateTime = var5;
            this.popupScale = this.popupScale + ((var3 ? 1.0F : 0.0F) - this.popupScale) * var7 * 14.0F;
            this.popupScale = Math.max(0.0F, Math.min(1.0F, this.popupScale));
            float var8 = this.drag.x;
            float var9 = this.drag.y;
            this.size(148.0F, 34.0F);
            float var10 = var4 * this.popupScale;
            int var11 = (int)(240.0F * var10);
            float var12 = 8.0F;
            drawPanel(var8, var9, 148.0F, 34.0F, var11, var12);
            float var13 = 32.0F;
            int var14 = withAlpha(ColorUtil.rgba(12, 14, 20, 245), var11);
            GuiRenderUtil.rect(var8, var9, var13, 34.0F, var12, var14);
            this.Ih0EBW37DIl(var8, var9, var10, (LivingEntity)var1);
            this.SYsEo7LR6vr(var8, var9, var10, (LivingEntity)var1);
            this.YIKDCd(var8, var9, var10, (LivingEntity)var1);
            this.OjqvbpsHP(var8, var9, var10, var7, (LivingEntity)var1);
         }
      } else {
         this.contentVisible(false);
      }
   }
}
