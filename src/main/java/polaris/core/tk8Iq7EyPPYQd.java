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
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;

@VaQXV
@Ml5nP
@esYAbDw
@nGBvL
public final class tk8Iq7EyPPYQd extends qy08BEOirmQ {
   public final zxqxHGXdTV panelAnimation;
   public final List<r9bGXio1CR44gb> rowStates;
   public int currentItemIndex;
   public static final float ROW_STEP = 14.0F;
   private static final ItemStack[] PREVIEW_STACKS = new ItemStack[]{
      Items.ENDER_EYE.getDefaultStack(), Items.SUGAR.getDefaultStack(), Items.GOLDEN_APPLE.getDefaultStack()
   };
   public static final float ICON_SIZE = 9.0F;
   public final List<wVDdWN1fgr> activeCooldowns;
   public static final Comparator<r9bGXio1CR44gb> ROW_STATE_COMPARATOR = Comparator.comparingDouble(r9bGXio1CR44gb::offset);
   public long lastItemChange;
   public final Map<ecPI7jEbNrBlyOKS1, wVDdWN1fgr> infoByItem = new LinkedHashMap<>();
   public static final Comparator<wVDdWN1fgr> ACTIVE_COMPARATOR = Comparator.<wVDdWN1fgr>comparingDouble(var0 -> var0.progress)
      .thenComparing(var0 -> var0.key.Wajw6xv());
   public static final float PANEL_ANIM = 0.3F;
   public boolean iconAlphaForward;
   public final zxqxHGXdTV iconAlphaAnimation;
   public static final float HEADER_HEIGHT = 20.0F;
   public final List<ekLyePAxiAErQ> rowEntries = new ArrayList<>();

   public tk8Iq7EyPPYQd() {
      super("cooldowns", "Cooldowns", 10.0F, 40.0F, 110.0F, 23.0F);
      this.activeCooldowns = new ArrayList<>();
      this.rowStates = new ArrayList<>();
      this.panelAnimation = new zxqxHGXdTV();
      this.iconAlphaAnimation = new zxqxHGXdTV();
      this.iconAlphaForward = true;
      this.currentItemIndex = 0;
      this.lastItemChange = 0L;
   }

   public void JXR3Bn(ekLyePAxiAErQ var1, float var2) {
      var1.active = true;
      var1.alpha.run(1.0, 0.36F, iWqUxwe7xRJ2JQOd.EXPO_OUT, true);
      var1.y.run(var2, 0.32F, iWqUxwe7xRJ2JQOd.EXPO_OUT, true);
      var1.slide.run(0.0, 0.36F, iWqUxwe7xRJ2JQOd.EXPO_OUT, true);
   }

   public boolean ikwvJD0Rmo(ecPI7jEbNrBlyOKS1 var1) {
      for (wVDdWN1fgr var3 : (java.util.Collection<wVDdWN1fgr>)(java.util.Collection<?>)this.activeCooldowns) {
         if (var3.key.equals(var1)) {
            return true;
         }
      }

      return false;
   }

   public String YCwzDo1qgZ7s(int var1) {
      if (var1 < 0) {
         return "...";
      }

      if (var1 == 0) {
         return "0:00";
      }

      int var2 = var1 / 60;
      int var3 = var1 % 60;
      return var2 + ":" + String.format("%02d", var3);
   }

   public List<wVDdWN1fgr> HsAkMXsnB() {
      this.activeCooldowns.clear();
      if (this.mc.player == null) {
         this.infoByItem.clear();
         return this.activeCooldowns;
      }

      for (int var1 = 0; var1 < this.mc.player.getInventory().size(); var1++) {
         ItemStack var2 = this.mc.player.getInventory().getStack(var1);
         if (!var2.isEmpty() && this.mc.player.getItemCooldownManager().isCoolingDown(var2)) {
            ecPI7jEbNrBlyOKS1 var3 = ecPI7jEbNrBlyOKS1.bHAjnaYLd0kH(var2);
            float var4 = this.mc.player.getItemCooldownManager().getCooldownProgress(var2, 0.0F);
            wVDdWN1fgr var5 = this.infoByItem.computeIfAbsent(var3, var1x -> new wVDdWN1fgr(this));
            if (!this.ikwvJD0Rmo(var3)) {
               var5.key = var3;
               var5.stack = var2.copy();
               var5.tYVzY3Nj(var4, this.mc.player.age);
               this.activeCooldowns.add(var5);
            }
         }
      }

      this.activeCooldowns.sort(ACTIVE_COMPARATOR);
      this.infoByItem.entrySet().removeIf(var1x -> !this.ikwvJD0Rmo(var1x.getKey()));
      return this.activeCooldowns;
   }

   public ekLyePAxiAErQ jFoQEoA1x(String var1, ItemStack var2, String var3, String var4, float var5, float var6) {
      for (ekLyePAxiAErQ var8 : this.rowEntries) {
         if (var8.key.equals(var1)) {
            var8.stack = var2 == null ? ItemStack.EMPTY : var2.copy();
            var8.name = var3;
            var8.time = var4;
            var8.progress = var6;
            return var8;
         }
      }

      ekLyePAxiAErQ var9 = new ekLyePAxiAErQ(var1, var2, var3, var4, var6);
      var9.alpha.set(0.0);
      var9.y.set(var5 + 12.0F);
      var9.slide.set(-16.0);
      this.rowEntries.add(var9);
      return var9;
   }

   public int p0QyfRK(float var1, int var2) {
      return withAlpha(accentColor(), var2);
   }

   public void V1fkUKm(iIDggCwktwBIPhiUn var1) {
      float var2 = var1.x;
      float var3 = var1.y;
      float var4 = var1.width;
      float var5 = var1.height;
      int var6 = (int)(255.0F * var1.alpha);
      drawPanel(var2, var3, var4, var5, var6, 5.0F);
      drawIosIndicator(var2, var3, var4, var5, var6);
      xIowZV9SYX0UZEsris.push(kGFfU7tSDUVk.toGuiInt(var2), kGFfU7tSDUVk.toGuiInt(var3), kGFfU7tSDUVk.toGuiInt(var2 + var4), kGFfU7tSDUVk.toGuiInt(var3 + var5));
      drawPanelHeader(var2, var3, var4, "Cooldowns", "l", var6);
      float var7 = var3 + 20.0F;

      for (r9bGXio1CR44gb var9 : var1.rows) {
         float var10 = var1.alpha * var9.alpha;
         int var11 = (int)(255.0F * var10);
         float var12 = var7 + var9.offset + rowAppearLift(var9.alpha);
         float var13 = var2 + var9.slide;
         if (!(var12 + 14.0F > var3 + var5 + 0.5F) && !(var12 < var3 + 20.0F - 14.0F)) {
            float var14 = GuiRenderUtil.textWidth(TEXT_FONT, var9.time, 6.0F);
            float var15 = 5.0F;
            float var16 = 2.5F;
            float var17 = var15 + var16 + var14 + 8.0F;
            float var18 = 11.0F;
            float var19 = var13 + var4 - var17 - 6.0F;
            float var20 = var12 + (14.0F - var18) / 2.0F;
            int var21 = (int)(var11 * 0.85F);
            drawBackground(var19, var20, var17, var18, var21, 3.0F);
            drawOutline(var19, var20, var17, var18, 0.5F, var21, 3.0F);
            float var22 = var19 + 4.0F;
            float var23 = var20 + (var18 - var15) / 2.0F;
            float var24 = var9.progress * 360.0F;
            float var25 = -90.0F + var24 / 2.0F;
            int var26 = withAlpha(BORDER_COLOR, var11);
            int var27 = this.p0QyfRK(var9.progress, var11);
            GuiRenderUtil.arc(var22, var23, var15, 1.2F, 360.0F, 0.0F, var26);
            GuiRenderUtil.arc(var22, var23, var15, 1.2F, var24, var25, var27);
            float var28 = 5.0F;
            BfiHipK8rTQTEezTx.draw(TEXT_FONT, "cooldown_" + var9.key, var9.time, var22 + var15 + var16, var20 + (var18 - var28) / 2.0F - 1.0F, 6.0F, var27);
            GuiRenderUtil.text(TEXT_FONT, var9.name, var13 + 20.0F, var12 + 4.0F - 0.5F, 6.0F, withAlpha(TEXT_COLOR, var11));
            float var29 = var13 + 8.0F;
            float var30 = var12 + 2.5F;
            hZGBvzNjAA4.item(var9.stack, var29, var30, 9.0F, cpvUlEyKyAsTTX.noDecorations(var10));
         }
      }

      xIowZV9SYX0UZEsris.pop();
   }

   public iIDggCwktwBIPhiUn jv6upQ() {
      List var1 = this.HsAkMXsnB();
      boolean var2 = var1.isEmpty() && this.editPreview();
      boolean var3 = !var1.isEmpty() || var2;
      this.panelAnimation.update();
      this.panelAnimation.run(var3 ? 1.0 : 0.0, 0.3F, var3 ? iWqUxwe7xRJ2JQOd.EXPO_OUT : iWqUxwe7xRJ2JQOd.EXPO_IN, true);
      this.iconAlphaAnimation.update();
      if (!this.iconAlphaAnimation.isAlive()) {
         this.iconAlphaAnimation.run(this.iconAlphaForward ? 1.0 : 0.0, 1.55, iWqUxwe7xRJ2JQOd.EXPO_IN_OUT);
         this.iconAlphaForward = !this.iconAlphaForward;
      }

      for (ekLyePAxiAErQ var5 : this.rowEntries) {
         var5.active = false;
         var5.alpha.update();
         var5.y.update();
         var5.slide.update();
      }

      int var14 = 0;
      if (var2) {
         long var16 = System.currentTimeMillis();
         if (var16 - this.lastItemChange >= 1000L) {
            this.currentItemIndex = (this.currentItemIndex + 1) % PREVIEW_STACKS.length;
            this.lastItemChange = var16;
         }

         ekLyePAxiAErQ var7 = this.jFoQEoA1x(
            "__preview",
            PREVIEW_STACKS[this.currentItemIndex],
            "Пример задержки",
            "0:00",
            0.0F,
            0.5F
         );
         this.JXR3Bn(var7, 0.0F);
         boolean var15 = true;
      } else {
         for (wVDdWN1fgr var6 : (java.util.Collection<wVDdWN1fgr>)(java.util.Collection<?>)var1) {
            float var22 = var14 * 14.0F;
            ekLyePAxiAErQ var8 = this.jFoQEoA1x(
               var6.key.Wajw6xv(), var6.stack, this.Itn74WrWV(var6.stack), this.YCwzDo1qgZ7s(var6.remainingSeconds), var22, var6.progress
            );
            this.JXR3Bn(var8, var22);
            var14++;
         }
      }

      for (ekLyePAxiAErQ var20 : this.rowEntries) {
         if (!var20.active) {
            var20.alpha.run(0.0, 0.28F, iWqUxwe7xRJ2JQOd.EXPO_IN, true);
            var20.slide.run(10.0, 0.28F, iWqUxwe7xRJ2JQOd.EXPO_IN, true);
         }
      }

      this.rowEntries.removeIf(var0 -> !var0.active && var0.alpha.get() <= 0.01F && !var0.alpha.isAlive());
      float var19 = this.panelAnimation.get();
      boolean var21 = var3 || var19 > 0.01F || !this.rowEntries.isEmpty();
      this.contentVisible(var21);
      if (!var21) {
         return null;
      }

      float var23 = 110.0F;
      float var24 = 0.0F;
      float var9 = 0.0F;

      for (ekLyePAxiAErQ var11 : this.rowEntries) {
         if (var11.alpha.get() > 0.01F || var11.active) {
            var24 += var11.alpha.get();
            var9 = Math.max(var9, var11.y.get() + 14.0F);
            float var12 = GuiRenderUtil.textWidth(TEXT_FONT, var11.name, 6.0F);
            float var13 = GuiRenderUtil.textWidth(TEXT_FONT, var11.time, 6.0F);
            var23 = Math.max(var23, var12 + var13 + 40.0F);
         }
      }

      float var25 = 20.0F + Math.max(var24 * 14.0F, var9) + 4.0F;
      this.size(var23, var25);
      this.rowStates.clear();

      for (ekLyePAxiAErQ var27 : this.rowEntries) {
         float var28 = var27.alpha.get();
         if (var28 > 0.01F || var27.active) {
            this.rowStates.add(new r9bGXio1CR44gb(var27.key, var27.stack, var27.name, var27.time, var27.progress, var27.y.get(), var27.slide.get(), var28));
         }
      }

      if (this.rowStates.size() > 1) {
         this.rowStates.sort(ROW_STATE_COMPARATOR);
      }

      return new iIDggCwktwBIPhiUn(this.rowStates, this.iconAlphaAnimation.get(), var19, this.drag.x, this.drag.y, this.drag.width(), this.drag.height());
   }

   public String Itn74WrWV(ItemStack var1) {
      String var2 = Registries.ITEM.getId(var1.getItem()).toString();

      return switch (var2) {
         case "minecraft:ender_eye" -> "Disorientation";
         case "minecraft:sugar" -> "Sugar";
         case "minecraft:netherite_scrap" -> "Trap";
         case "minecraft:dried_kelp" -> "Plast";
         case "minecraft:trident" -> "Trident";
         case "minecraft:mace" -> "Mace";
         case "minecraft:wind_charge" -> "Wind Charge";
         case "minecraft:enchanted_golden_apple" -> "Ench. Gap";
         case "minecraft:golden_apple" -> "Golden Apple";
         default -> var1.getName().getString();
      };
   }

   @Override
   public void render() {
      iIDggCwktwBIPhiUn var1 = this.jv6upQ();
      if (var1 != null) {
         this.V1fkUKm(var1);
      }
   }
}
