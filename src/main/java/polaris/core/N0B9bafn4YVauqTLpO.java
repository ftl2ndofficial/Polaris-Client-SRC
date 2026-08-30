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


import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

@VaQXV
@dtp3NYrM8Z
@SRt3sbY
@nGBvL
public final class N0B9bafn4YVauqTLpO {
   public final ResEP8QfBXPg healthTracker;
   public final FlguVsEmLJTJaDo playerTags;
   public final List<q682VXU8lImpKOsoCc> parts = new ArrayList<>(12);

   public N0B9bafn4YVauqTLpO(FlguVsEmLJTJaDo var1, ResEP8QfBXPg var2) {
      this.playerTags = var1;
      this.healthTracker = var2;
   }

   public void drawTag(
      Entity var1, rS0YRGISU1peLIMR var2, MSZlWfR5yBABhhWr var3, boolean var4, float var5, BooleanSetting var6, MinecraftClient var7, DrawContext var8
   ) {
      this.parts.clear();
      ItemStack var9 = ItemStack.EMPTY;
      boolean var10 = false;
      if (var1 instanceof ItemEntity var11) {
         ItemStack var13 = var11.getStack();
         var9 = var13;
         dpYHSheB4i1Dyvx.addTagPart(this.parts, FontFamily.SEMIBOLD, dpYHSheB4i1Dyvx.clean(var13.getName().getString()), oaWHJ5Iwyvk46b.TAG_TEXT, 0.0F);
         if (var13.getCount() > 1) {
            dpYHSheB4i1Dyvx.addTagPart(this.parts, FontFamily.SEMIBOLD, " x" + var13.getCount(), oaWHJ5Iwyvk46b.TAG_MUTED, 0.0F);
         }
      } else if (var1 instanceof PlayerEntity var12) {
         G3LxaITngOU8n var17 = this.playerTags.resolve(var12, var7);
         if (var6.isSelected("Friend Prefix") && XLOymh3OITXWHWZBBe.isFriend(var12)) {
            dpYHSheB4i1Dyvx.addTagPart(this.parts, FontFamily.SEMIBOLD, "(F)", ColorUtil.rgba(42, 255, 118, 255), -0.25F);
         }

         dpYHSheB4i1Dyvx.addTagParts(this.parts, dpYHSheB4i1Dyvx.withYOffset(var17.voice(), 0.0F));
         if (var6.isSelected("Donation")) {
            dpYHSheB4i1Dyvx.addTagParts(
               this.parts,
               dpYHSheB4i1Dyvx.withYOffset(dpYHSheB4i1Dyvx.compactToSingleTextPart(var17.donation(), FontFamily.BOLD, oaWHJ5Iwyvk46b.TAG_MUTED), -0.5F)
            );
         }

         if (var6.isSelected("Prefix")) {
            dpYHSheB4i1Dyvx.addTagParts(
               this.parts,
               dpYHSheB4i1Dyvx.withYOffset(dpYHSheB4i1Dyvx.compactToSingleTextPart(var17.prefix(), FontFamily.SEMIBOLD, oaWHJ5Iwyvk46b.TAG_MUTED), 0.0F)
            );
         }

         dpYHSheB4i1Dyvx.addTagParts(this.parts, dpYHSheB4i1Dyvx.withYOffset(var17.name(), 0.0F));
         if (var6.isSelected("Suffix")) {
            dpYHSheB4i1Dyvx.addTagParts(this.parts, dpYHSheB4i1Dyvx.withYOffset(var17.suffix(), 0.0F));
         }

         if (var4 && var6.isSelected("Health")) {
            dpYHSheB4i1Dyvx.addTagPart(
               this.parts,
               FontFamily.BOLD,
               this.healthTracker.formatHealth(this.healthTracker.resolveDisplayHealth(var12)),
               r1vVNRKR1UzXHJHu.healthTextColor(var12, this.healthTracker),
               0.0F
            );
         }
      } else {
         dpYHSheB4i1Dyvx.addTagPart(this.parts, FontFamily.SEMIBOLD, this.aY80FcKm(var1, false), oaWHJ5Iwyvk46b.TAG_TEXT, 0.0F);
      }

      if (var4 && var1 instanceof LivingEntity var14 && !(var1 instanceof PlayerEntity)) {
         dpYHSheB4i1Dyvx.addTagPart(
            this.parts,
            FontFamily.SEMIBOLD,
            " [" + this.healthTracker.formatHealth(this.healthTracker.resolveDisplayHealth(var14)) + "HP]",
            oaWHJ5Iwyvk46b.TAG_HEALTH,
            0.0F
         );
      }

      if (!this.parts.isEmpty() || !var9.isEmpty()) {
         PlayerEntity var15 = var1 instanceof PlayerEntity var16 && var6.isSelected("Head") ? var16 : null;
         r1vVNRKR1UzXHJHu.drawTagFrame(var15, this.parts, var9, var10, var2, var3, var5, var8);
      }
   }

   public String aY80FcKm(Entity var1, boolean var2) {
      if (var1 instanceof ItemEntity var6) {
         ItemStack var8 = var6.getStack();
         String var5 = dpYHSheB4i1Dyvx.clean(var8.getName().getString());
         return var8.getCount() > 1 ? var5 + " x" + var8.getCount() : var5;
      } else {
         String var3 = dpYHSheB4i1Dyvx.clean(var1.getName().getString());
         if (var1 instanceof PlayerEntity var4 && XLOymh3OITXWHWZBBe.isFriend(var4)) {
            var3 = "Friend " + var3;
         }

         if (var2 && var1 instanceof LivingEntity var7) {
            var3 = var3 + " [" + this.healthTracker.formatHealth(this.healthTracker.resolveDisplayHealth(var7)) + "HP]";
         }

         return var3;
      }
   }

   public void drawEquipment(PlayerEntity var1, rS0YRGISU1peLIMR var2, MSZlWfR5yBABhhWr var3, float var4) {
      r1vVNRKR1UzXHJHu.drawEquipment(var1, var2, var3, var4);
   }

   public void drawHealthBar(rS0YRGISU1peLIMR var1, LivingEntity var2, float var3) {
      r1vVNRKR1UzXHJHu.drawHealthBar(var1, var2, var3, this.healthTracker);
   }

   public void drawPotions(LivingEntity var1, rS0YRGISU1peLIMR var2, float var3) {
      r1vVNRKR1UzXHJHu.drawPotions(var1, var2, var3);
   }
}
