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
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;

@esYAbDw
@nGBvL
@SRt3sbY
public final class veSQvPEXbw extends qy08BEOirmQ {
   public static final float HEADER_HEIGHT = 20.0F;
   public final List<StatusEffectInstance> effects;
   public long previewIconSecond;
   public final Map<String, ouSFroBKtnjDLWzn> entryMap;
   public final List<lygVCGfcGdaJJZNxj> rowStates;
   public RegistryEntry<StatusEffect> previewEffect;
   public final List<ouSFroBKtnjDLWzn> rowEntries = new ArrayList<>();
   public static final float ICON_SIZE = 9.0F;
   public static final int LOW_DURATION_TICKS = 300;
   public boolean iconAlphaForward;
   public final zxqxHGXdTV iconAlphaAnimation;
   public final zxqxHGXdTV panelAnimation;
   public final Map<String, Integer> maxDurations;
   public static final Comparator<lygVCGfcGdaJJZNxj> ROW_STATE_COMPARATOR = Comparator.comparingDouble(lygVCGfcGdaJJZNxj::offset);
   public static final float SUBHEADER_HEIGHT = 11.0F;
   public final Set<String> activeEffectIds;
   public static final float ROW_STEP = 14.0F;
   public static final Comparator<StatusEffectInstance> EFFECT_NAME_COMPARATOR = Comparator.comparing(
      var0 -> ((StatusEffect)var0.getEffectType().value()).getName().getString()
   );
   public static final List<RegistryEntry<StatusEffect>> PREVIEW_EFFECTS = List.of(StatusEffects.SPEED);
   public static final float PANEL_ANIM = 0.3F;

   public veSQvPEXbw() {
      super("potions", "Potions", 300.0F, 100.0F, 110.0F, 23.0F);
      this.effects = new ArrayList<>();
      this.maxDurations = new HashMap<>();
      this.activeEffectIds = new HashSet<>();
      this.rowStates = new ArrayList<>();
      this.panelAnimation = new zxqxHGXdTV();
      this.iconAlphaAnimation = new zxqxHGXdTV();
      this.iconAlphaForward = true;
      this.previewIconSecond = -1L;
      this.previewEffect = StatusEffects.SPEED;
      this.entryMap = new LinkedHashMap<>();
   }

   public String rpUnFYfxmG6(int var1) {
      if (var1 == -1) {
         return "в€ћ";
      }

      int var2 = var1 / 20;
      int var3 = var2 / 60;
      int var4 = var2 % 60;
      return var3 + ":" + String.format("%02d", var4);
   }

   public String KhEn6b3uyL(StatusEffectInstance var1) {
      try {
         Optional var2 = var1.getEffectType().getKey();
         if (var2.isPresent()) {
            return ((RegistryKey)var2.get()).toString();
         }
      } catch (Exception var3) {
      }

      return "unknown_" + var1.hashCode();
   }

   public VGVbFcxzgSbjH I7WAcQIc() {
      this.effects.clear();
      this.activeEffectIds.clear();
      if (this.mc.player != null) {
         for (StatusEffectInstance var2 : this.mc.player.getStatusEffects()) {
            if (var2.shouldShowIcon()) {
               this.effects.add(var2);
            }
         }
      }

      if (this.effects.size() > 1) {
         this.effects.sort(EFFECT_NAME_COMPARATOR);
      }

      for (StatusEffectInstance var16 : this.effects) {
         String var3 = this.KhEn6b3uyL(var16);
         this.activeEffectIds.add(var3);
         int var4 = var16.getDuration();
         if (!this.maxDurations.containsKey(var3) || var4 > this.maxDurations.get(var3)) {
            this.maxDurations.put(var3, var4);
         }
      }

      boolean var15 = this.effects.isEmpty() && this.editPreview();
      boolean var17 = !this.effects.isEmpty() || var15;
      this.panelAnimation.update();
      this.panelAnimation.run(var17 ? 1.0 : 0.0, 0.3F, var17 ? iWqUxwe7xRJ2JQOd.EXPO_OUT : iWqUxwe7xRJ2JQOd.EXPO_IN, true);
      this.iconAlphaAnimation.update();
      if (!this.iconAlphaAnimation.isAlive()) {
         this.iconAlphaAnimation.run(this.iconAlphaForward ? 1.0 : 0.0, 1.55, iWqUxwe7xRJ2JQOd.EXPO_IN_OUT);
         this.iconAlphaForward = !this.iconAlphaForward;
      }

      for (ouSFroBKtnjDLWzn var21 : this.rowEntries) {
         var21.active = false;
         var21.alpha.update();
         var21.y.update();
         var21.slide.update();
      }

      int var19 = 0;
      if (var15) {
         this.iMxihCo9wja();
         ouSFroBKtnjDLWzn var22 = this.KVqLqxQWOW(
            "__preview",
            "Пример эффекта 10",
            "0:00",
            StatusEffects.SPEED,
            0.5F,
            0.0F
         );
         this.vylxuakF3(var22, 0.0F);
         boolean var20 = true;
      } else {
         for (StatusEffectInstance var5 : this.effects) {
            String var6 = this.KhEn6b3uyL(var5);
            float var7 = var19 * 14.0F;
            int var8 = var5.getDuration();
            float var9 = 1.0F;
            if (var8 != -1 && this.maxDurations.containsKey(var6)) {
               int var10 = this.maxDurations.get(var6);
               if (var10 > 0) {
                  var9 = (float)var8 / var10;
               }
            }

            ouSFroBKtnjDLWzn var37 = this.KVqLqxQWOW(var6, this.gEecyk(var5), this.rpUnFYfxmG6(var8), var5.getEffectType(), var9, var7);
            this.vylxuakF3(var37, var7);
            var19++;
         }
      }

      for (ouSFroBKtnjDLWzn var26 : this.rowEntries) {
         if (!var26.active) {
            var26.alpha.run(0.0, 0.28F, iWqUxwe7xRJ2JQOd.EXPO_IN, true);
            var26.slide.run(10.0, 0.28F, iWqUxwe7xRJ2JQOd.EXPO_IN, true);
         }
      }

      this.rowEntries.removeIf(var0 -> !var0.active && var0.alpha.get() <= 0.01F && !var0.alpha.isAlive());
      ArrayList var25 = new ArrayList();

      for (java.util.Map.Entry var30 : ((java.util.Map<?,?>)this.entryMap).entrySet()) {
         if (!this.activeEffectIds.contains(var30.getKey()) && ((ouSFroBKtnjDLWzn)var30.getValue()).alpha.get() <= 0.01F) {
            var25.add((String)var30.getKey());
            this.maxDurations.remove(var30.getKey());
         }
      }

      for (String var31 : (List<String>)(List<?>)var25) {
         this.entryMap.remove(var31);
      }

      float var29 = this.panelAnimation.get();
      boolean var32 = var17 || var29 > 0.01F || !this.rowEntries.isEmpty();
      this.contentVisible(var32);
      if (!var32) {
         return null;
      }

      float var33 = 110.0F;
      float var34 = 0.0F;

      for (ouSFroBKtnjDLWzn var38 : this.rowEntries) {
         if (var38.alpha.get() > 0.01F || var38.active) {
            var34 += var38.alpha.get();
            float var11 = GuiRenderUtil.textWidth(TEXT_FONT, var38.name, 6.0F);
            float var12 = GuiRenderUtil.textWidth(TEXT_FONT, var38.time, 6.0F);
            var33 = Math.max(var33, var11 + var12 + 40.0F);
         }
      }

      float var36 = 20.0F + var34 * 14.0F + 4.0F;
      this.size(var33, var36);
      this.rowStates.clear();

      for (ouSFroBKtnjDLWzn var41 : this.rowEntries) {
         float var43 = var41.alpha.get();
         if (var43 > 0.01F || var41.active) {
            this.rowStates.add(new lygVCGfcGdaJJZNxj(var41.key, var41.name, var41.time, var41.effect, var41.progress, var41.y.get(), var41.slide.get(), var43));
         }
      }

      if (this.rowStates.size() > 1) {
         this.rowStates.sort(ROW_STATE_COMPARATOR);
      }

      int var40 = 0;
      int var42 = 0;

      for (StatusEffectInstance var13 : this.effects) {
         if (((StatusEffect)var13.getEffectType().value()).getCategory() == StatusEffectCategory.HARMFUL) {
            var40++;
         } else {
            var42++;
         }
      }

      String var45;
      int var46;
      if (var15) {
         var45 = "Положительные";
         var46 = 1;
      } else if (var40 > var42) {
         var45 = "Отрицательные";
         var46 = this.effects.size();
      } else {
         var45 = "Положительные";
         var46 = this.effects.size();
      }

      return new VGVbFcxzgSbjH(
         this.rowStates, this.iconAlphaAnimation.get(), var29, this.drag.x, this.drag.y, this.drag.width(), this.drag.height(), var45, var46
      );
   }

   public void vylxuakF3(ouSFroBKtnjDLWzn var1, float var2) {
      var1.active = true;
      var1.alpha.run(1.0, 0.36F, iWqUxwe7xRJ2JQOd.EXPO_OUT, true);
      var1.y.run(var2, 0.32F, iWqUxwe7xRJ2JQOd.EXPO_OUT, true);
      var1.slide.run(0.0, 0.36F, iWqUxwe7xRJ2JQOd.EXPO_OUT, true);
   }

   public String gEecyk(StatusEffectInstance var1) {
      String var2 = ((StatusEffect)var1.getEffectType().value()).getName().getString();
      int var3 = var1.getAmplifier();
      return var3 > 0 ? var2 + " " + (var3 + 1) : var2;
   }

   public ouSFroBKtnjDLWzn KVqLqxQWOW(String var1, String var2, String var3, RegistryEntry<StatusEffect> var4, float var5, float var6) {
      for (ouSFroBKtnjDLWzn var8 : this.rowEntries) {
         if (var8.key.equals(var1)) {
            var8.name = var2;
            var8.time = var3;
            var8.effect = var4;
            var8.progress = var5;
            return var8;
         }
      }

      ouSFroBKtnjDLWzn var9 = new ouSFroBKtnjDLWzn(var1, var2, var3, var4, var5);
      var9.alpha.set(0.0);
      var9.y.set(var6 + 12.0F);
      var9.slide.set(-16.0);
      this.rowEntries.add(var9);
      this.entryMap.put(var1, var9);
      return var9;
   }

   public int wBFx5ulsMbgu(RegistryEntry<StatusEffect> var1, float var2, int var3) {
      boolean var4 = ((StatusEffect)var1.value()).getCategory() == StatusEffectCategory.HARMFUL;
      if (var4) {
         return withAlpha(ColorUtil.rgba(255, 75, 75, 255), var3);
      } else {
         return var2 < 0.2F ? withAlpha(ColorUtil.rgba(255, 170, 0, 255), var3) : withAlpha(accentColor(), var3);
      }
   }

   public void SwUv7UUXO(VGVbFcxzgSbjH var1) {
      float var2 = var1.x;
      float var3 = var1.y;
      float var4 = var1.width;
      float var5 = var1.height;
      int var6 = (int)(255.0F * var1.alpha);
      drawPanel(var2, var3, var4, var5, var6, 5.0F);
      drawIosIndicator(var2, var3, var4, var5, var6);
      xIowZV9SYX0UZEsris.push(kGFfU7tSDUVk.toGuiInt(var2), kGFfU7tSDUVk.toGuiInt(var3), kGFfU7tSDUVk.toGuiInt(var2 + var4), kGFfU7tSDUVk.toGuiInt(var3 + var5));
      drawPanelHeader(var2, var3, var4, "Potions", "q", var6);
      float var7 = var3 + 20.0F;

      for (lygVCGfcGdaJJZNxj var9 : var1.rows) {
         float var10 = var1.alpha * var9.alpha;
         int var11 = (int)(255.0F * var10);
         float var12 = var7 + var9.offset + rowAppearLift(var9.alpha);
         float var13 = var2 + var9.slide;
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
         int var22 = withAlpha(BORDER_COLOR, var11);
         int var23 = this.wBFx5ulsMbgu(var9.effect, var9.progress, var11);
         float var24 = 5.0F;
         BfiHipK8rTQTEezTx.draw(TEXT_FONT, "potion_" + var9.key, var9.time, var19 + 4.0F, var20 + (var18 - var24) / 2.0F - 1.0F, 6.0F, var23);
         float var25 = var19 + var17 - var15 - 4.0F;
         float var26 = var20 + (var18 - var15) / 2.0F;
         float var27 = var9.progress * 360.0F;
         float var28 = -90.0F + var27 / 2.0F;
         GuiRenderUtil.arc(var25, var26, var15, 1.2F, 360.0F, 0.0F, var22);
         GuiRenderUtil.arc(var25, var26, var15, 1.2F, var27, var28, var23);
         float var29 = var13 + 8.0F;
         float var30 = var12 + 2.5F;
         GuiRenderUtil.effectIcon(var9.effect, var29, var30, 9.0F, withAlpha(ColorUtil.rgba(255, 255, 255, 255), var11));
         GuiRenderUtil.text(TEXT_FONT, var9.name, var13 + 20.0F, var12 + 4.0F - 0.5F, 6.0F, withAlpha(TEXT_COLOR, var11));
      }

      xIowZV9SYX0UZEsris.pop();
   }

   @Override
   public void render() {
      if (!this.selected()) {
         this.contentVisible(false);
      } else {
         VGVbFcxzgSbjH var1 = this.I7WAcQIc();
         if (var1 != null) {
            this.SwUv7UUXO(var1);
         }
      }
   }

   public void iMxihCo9wja() {
      long var1 = System.currentTimeMillis() / 1000L;
      if (var1 != this.previewIconSecond) {
         this.previewIconSecond = var1;
         this.previewEffect = PREVIEW_EFFECTS.get(ThreadLocalRandom.current().nextInt(PREVIEW_EFFECTS.size()));
      }
   }
}
