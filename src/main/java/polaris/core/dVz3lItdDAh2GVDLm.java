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
import net.minecraft.item.ItemStack;
import net.minecraft.client.MinecraftClient;

@Ml5nP
@esYAbDw
@dtp3NYrM8Z
@SRt3sbY
public final class dVz3lItdDAh2GVDLm extends KegLeDw92puhRVbx {
   public static final float SECTION_GAP = 14.0F;
   public static final float INV_GAP = 4.0F;
   public static final float PAGE_PAD = 16.0F;
   public psINzlTMyj4mh hovered;
   public static final float BODY_H = 436.0F;
   public static final float PANEL_W = 292.0F;
   public static final float CARD_PAD = 14.0F;
   public static final float KIT_GAP = 8.0F;
   public static final float INV_SLOT = 28.0F;
   public static final int KIT_COLUMNS = 7;
   public double targetScroll;
   public float scrollOffset;
   public static final float PAGE_BOTTOM = 16.0F;
   public psINzlTMyj4mh selected;
   public static final float INV_W = 312.0F;
   public static final float CARD_HEADER = 36.0F;
   public static final float CONTROLS_H = 36.0F;

   public void Cacyd18iFYaE(float var1, float var2) {
      float var3 = this.NZTNLSO();
      this.glassPanel(this.sx(var3), this.sy(188.0F), this.px(292.0F), this.px(436.0F), this.px(12.0F), this.px(16.0F), this.progress);
      if (this.selected == null) {
         this.text(
            var3 + 16.0F,
            208.0F,
            13.0F,
            "Выберите предмет",
            ThemeColors.SECONDARY,
            this.progress,
            FontFamily.SF_PRO_MEDIUM
         );
      } else {
         boolean var4 = this.selected.isEnabled();
         this.rect(var3 + 16.0F, 204.0F, 48.0F, 48.0F, ThemeColors.BACKGROUND_SURFACE_S, 10.0F, this.progress);
         this.outline(var3 + 16.0F, 204.0F, 48.0F, 48.0F, ThemeColors.OUTLINES_SMALL, 10.0F, 0.5F, this.progress);
         hZGBvzNjAA4.item(this.selected.iconStack(), this.sx(var3 + 24.0F), this.sy(212.0F), this.px(32.0F), this.progress);
         this.text(var3 + 76.0F, 208.0F, 14.0F, this.selected.getName(), ThemeColors.TEXT_TITLE, this.progress, FontFamily.SF_PRO_SEMIBOLD);
         this.text(
            var3 + 76.0F,
            230.0F,
            11.0F,
            var4 ? "В ките" : "Выключен",
            var4 ? AccentManager.getAccent() : ThemeColors.SECONDARY,
            this.progress,
            FontFamily.SF_PRO_REGULAR
         );
         float var5 = 356.0F;
         this.rect(var3 + 16.0F, var5, 84.0F, 28.0F, var4 ? AccentManager.getAccent() : ThemeColors.CONTROL, 8.0F, this.progress);
         String var6 = var4 ? "ON" : "OFF";
         float var7 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, var6, this.px(12.0F));
         this.text(
            var3 + 16.0F + (84.0F - var7) / 2.0F,
            this.centeredTextY(var5 + 14.0F, 12.0F),
            12.0F,
            var6,
            ColorUtil.WHITE,
            this.progress,
            FontFamily.SF_PRO_MEDIUM
         );
         boolean var8 = this.selected.isScanPages();
         boolean var9 = this.hit(var1, var2, var3 + 108.0F, var5, 168.0F, 28.0F);
         this.rect(
            var3 + 108.0F,
            var5,
            168.0F,
            28.0F,
            var8 ? ThemeColors.SURFACE_ACTIVE : (var9 ? ThemeColors.SURFACE_HOVER : ThemeColors.CONTROL_ALT),
            8.0F,
            this.progress
         );
         this.outline(var3 + 108.0F, var5, 168.0F, 28.0F, ThemeColors.OUTLINES_SMALL, 8.0F, 0.5F, this.progress);
         this.text(
            var3 + 120.0F,
            this.centeredTextY(var5 + 14.0F, 12.0F),
            12.0F,
            var8 ? "Скан 4 стр." : "Быстрый поиск",
            ThemeColors.TEXT_TITLE,
            this.progress,
            FontFamily.SF_PRO_MEDIUM
         );
         if (this.selected.isStackableScan()) {
            float var10 = 408.0F;
            this.text(
               var3 + 16.0F,
               392.0F,
               11.0F,
               "Количество",
               ThemeColors.SECONDARY,
               this.progress,
               FontFamily.SF_PRO_REGULAR
            );
            this.rect(var3 + 16.0F, var10, 36.0F, 28.0F, ThemeColors.CONTROL_ALT, 8.0F, this.progress);
            this.text(var3 + 28.0F, this.centeredTextY(var10 + 14.0F, 14.0F), 14.0F, "-", ThemeColors.TEXT_TITLE, this.progress, FontFamily.SF_PRO_SEMIBOLD);
            String var11 = String.valueOf(this.selected.getCount());
            float var12 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, var11, this.px(14.0F));
            this.text(
               var3 + 146.0F - var12 / 2.0F,
               this.centeredTextY(var10 + 14.0F, 14.0F),
               14.0F,
               var11,
               ThemeColors.TEXT_TITLE,
               this.progress,
               FontFamily.SF_PRO_MEDIUM
            );
            this.rect(var3 + 292.0F - 52.0F, var10, 36.0F, 28.0F, ThemeColors.CONTROL_ALT, 8.0F, this.progress);
            this.text(
               var3 + 292.0F - 38.0F, this.centeredTextY(var10 + 14.0F, 14.0F), 14.0F, "+", ThemeColors.TEXT_TITLE, this.progress, FontFamily.SF_PRO_SEMIBOLD
            );
         }

         CollectorModule var13 = tfaEN0MYul();
         String var14 = var13 != null && var13.isRunning() && var13.currentItem() != null
            ? "Сейчас: " + var13.currentItem().getName()
            : "Нажмите Запустить";
         this.text(var3 + 16.0F, 572.0F, 11.0F, var14, ThemeColors.SECONDARY, this.progress, FontFamily.SF_PRO_REGULAR);
         this.text(var3 + 16.0F, 592.0F, 11.0F, "ПКМ по слоту — вкл/выкл", ThemeColors.TEXT_GHOST, this.progress, FontFamily.SF_PRO_REGULAR);
      }
   }

   public void zHD8Ru9d() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      float var2 = 16.0F;
      float var3 = 188.0F;
      this.rect(var2, var3, 312.0F, 436.0F, ThemeColors.CARD, 12.0F, this.progress);
      this.outline(var2, var3, 312.0F, 436.0F, ThemeColors.OUTLINES_SMALL, 12.0F, 0.5F, this.progress);
      this.text(
         var2 + 14.0F,
         var3 + 12.0F,
         13.0F,
         "Инвентарь",
         ThemeColors.TEXT_TITLE,
         this.progress,
         FontFamily.SF_PRO_SEMIBOLD
      );
      float var4 = var2 + 14.0F;
      float var5 = var3 + 36.0F;

      for (int var6 = 0; var6 < 36; var6++) {
         int var7 = var6 % 9;
         int var8 = var6 < 9 ? 3 : (var6 - 9) / 9;
         float var9 = var4 + var7 * 32.0F;
         float var10 = var5 + var8 * 32.0F;
         this.rect(var9, var10, 28.0F, 28.0F, ThemeColors.BACKGROUND_SURFACE_S, 6.0F, this.progress);
         this.outline(var9, var10, 28.0F, 28.0F, ThemeColors.OUTLINES_SMALL, 6.0F, 0.4F, this.progress);
         if (var1.player != null) {
            ItemStack var11 = var1.player.getInventory().getStack(var6);
            if (!var11.isEmpty()) {
               hZGBvzNjAA4.item(var11, this.sx(var9 + 4.0F), this.sy(var10 + 4.0F), this.px(20.0F), this.progress);
            }
         }
      }

      this.text(
         var2 + 14.0F,
         var3 + 36.0F + 128.0F + 10.0F,
         11.0F,
         "Слоты игрока",
         ThemeColors.TEXT_GHOST,
         this.progress,
         FontFamily.SF_PRO_REGULAR
      );
   }

   @Override
   public void render(float var1, float var2) {
      if (!(this.progress <= 0.001F)) {
         float var3 = (float)(this.targetScroll - this.scrollOffset);
         if (Math.abs(var3) < 0.05F) {
            this.scrollOffset = (float)this.targetScroll;
         } else {
            this.scrollOffset += var3 * 0.25F;
         }

         this.pageHeader("Collector", "ЛКМ — выбрать, ПКМ — вкл/выкл. Скупка самых дешёвых лотов.");
         this.bv7k2xau(var1, var2);
         this.zHD8Ru9d();
         this.azZwBR(var1, var2);
         this.Cacyd18iFYaE(var1, var2);
         if (this.hovered != null) {
            this.agqiZV(this.hovered.getName(), var1, var2);
         }
      }
   }

   public float IpI8JW() {
      return 848.0F;
   }

   @Override
   public boolean handleMouseButton(int var1, int var2, int var3) {
      if (!this.contentContains(var1, var2)) {
         return false;
      }

      float var4 = this.IpI8JW();
      if (var3 == 0 && this.hit(var1, var2, var4, 104.0F, 160.0F, 36.0F)) {
         CollectorModule var8 = tfaEN0MYul();
         if (var8 != null && var8.isRunning()) {
            var8.stopCollecting();
         } else {
            FIjANUPmEI58Tm57.show();
         }

         return true;
      } else {
         psINzlTMyj4mh var5 = this.wY8Gr5(var1, var2);
         if (var5 != null) {
            this.selected = var5;
            if (var3 == 1) {
               var5.setEnabled(!var5.isEnabled());
               DuAx9JfEtTy.INSTANCE.save();
            }

            return true;
         } else if (var3 == 0 && this.selected != null) {
            float var6 = 356.0F;
            if (this.hit(var1, var2, this.NZTNLSO() + 16.0F, var6, 84.0F, 28.0F)) {
               this.selected.setEnabled(!this.selected.isEnabled());
               DuAx9JfEtTy.INSTANCE.save();
               return true;
            }

            if (this.hit(var1, var2, this.NZTNLSO() + 108.0F, var6, 168.0F, 28.0F)) {
               this.selected.setScanPages(!this.selected.isScanPages());
               DuAx9JfEtTy.INSTANCE.save();
               return true;
            }

            if (this.selected.isStackableScan()) {
               float var7 = 408.0F;
               if (this.hit(var1, var2, this.NZTNLSO() + 16.0F, var7, 36.0F, 28.0F)) {
                  this.selected.setCount(this.selected.getCount() - 1);
                  DuAx9JfEtTy.INSTANCE.save();
                  return true;
               }

               if (this.hit(var1, var2, this.NZTNLSO() + 292.0F - 52.0F, var7, 36.0F, 28.0F)) {
                  this.selected.setCount(this.selected.getCount() + 1);
                  DuAx9JfEtTy.INSTANCE.save();
                  return true;
               }
            }

            return false;
         } else {
            return false;
         }
      }
   }

   public psINzlTMyj4mh wY8Gr5(int var1, int var2) {
      float var3 = this.KnJqbe();
      float var4 = this.SO3iJxPw();
      float var5 = 224.0F;
      List var6 = cnJNclGgcxmgtD.all();

      for (int var7 = 0; var7 < var6.size(); var7++) {
         float var8 = var3 + 14.0F + var7 % 7 * (var4 + 8.0F);
         float var9 = var5 + var7 / 7 * (var4 + 8.0F) - this.scrollOffset;
         if (this.hit(var1, var2, var8, var9, var4, var4)) {
            return (psINzlTMyj4mh)var6.get(var7);
         }
      }

      return null;
   }

   public float KnJqbe() {
      return 342.0F;
   }

   public float SO3iJxPw() {
      return (this.uuHR4CXnm() - 28.0F - 48.0F) / 7.0F;
   }

   public void azZwBR(float var1, float var2) {
      List var3 = cnJNclGgcxmgtD.all();
      this.hovered = null;
      float var4 = this.KnJqbe();
      float var5 = this.uuHR4CXnm();
      this.rect(var4, 188.0F, var5, 436.0F, ThemeColors.CARD, 12.0F, this.progress);
      this.outline(var4, 188.0F, var5, 436.0F, ThemeColors.OUTLINES_SMALL, 12.0F, 0.5F, this.progress);
      int var6 = 0;

      for (Object var8Obj : (List<?>)var3) { psINzlTMyj4mh var8 = (psINzlTMyj4mh) var8Obj;
         if (var8.isEnabled()) {
            var6++;
         }
      }

      this.text(var4 + 14.0F, 200.0F, 13.0F, "Кит", ThemeColors.TEXT_TITLE, this.progress, FontFamily.SF_PRO_SEMIBOLD);
      this.text(var4 + 14.0F + 36.0F, 202.0F, 11.0F, var6 + " вкл · " + var3.size(), ThemeColors.SECONDARY, this.progress, FontFamily.SF_PRO_REGULAR);
      float var19 = this.SO3iJxPw();
      float var20 = 224.0F;
      GuiRenderUtil.pushScissor(null, this.sx(var4 + 14.0F - 2.0F), this.sy(var20), this.px(var5 - 28.0F + 4.0F), this.px(this.nLe4HpqTBDeV()));

      for (int var9 = 0; var9 < var3.size(); var9++) {
         psINzlTMyj4mh var10 = (psINzlTMyj4mh)var3.get(var9);
         float var11 = var4 + 14.0F + var9 % 7 * (var19 + 8.0F);
         float var12 = var20 + var9 / 7 * (var19 + 8.0F) - this.scrollOffset;
         if (!(var12 + var19 < var20) && !(var12 > 624.0F)) {
            boolean var13 = this.hit(var1, var2, var11, var12, var19, var19);
            boolean var14 = var10 == this.selected;
            if (var13) {
               this.hovered = var10;
            }

            int var15 = var14 ? ThemeColors.SURFACE_ACTIVE : (var13 ? ThemeColors.CARD_HOVER : ThemeColors.BACKGROUND_SURFACE_S);
            if (var10.isEnabled()) {
               var15 = ColorUtil.multAlpha(AccentManager.getAccent(), var14 ? 0.28F : 0.16F);
            }

            this.rect(var11, var12, var19, var19, var15, 8.0F, this.progress);
            this.outline(
               var11,
               var12,
               var19,
               var19,
               !var10.isEnabled() && !var14 ? ThemeColors.OUTLINES_SMALL : AccentManager.getAccent(),
               8.0F,
               var10.isEnabled() ? 1.0F : 0.5F,
               this.progress
            );
            float var16 = var19 - 14.0F;
            hZGBvzNjAA4.item(
               var10.iconStack(), this.sx(var11 + 7.0F), this.sy(var12 + 7.0F), this.px(var16), this.progress * (var10.isEnabled() ? 1.0F : 0.42F)
            );
            if (var10.getCount() > 1) {
               String var17 = String.valueOf(var10.getCount());
               float var18 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, var17, this.px(9.0F));
               this.text(var11 + var19 - 6.0F - var18, var12 + var19 - 14.0F, 9.0F, var17, ThemeColors.TEXT_TITLE, this.progress, FontFamily.SF_PRO_MEDIUM);
            }
         }
      }

      GuiRenderUtil.popScissor(null);
   }

   @Override
   public void onLayout() {
      DuAx9JfEtTy.INSTANCE.ensureLoaded();
      if (this.selected == null && !cnJNclGgcxmgtD.all().isEmpty()) {
         this.selected = cnJNclGgcxmgtD.all().getFirst();
      }
   }

   public float NZTNLSO() {
      return 716.0F;
   }

   public static CollectorModule tfaEN0MYul() {
      return SEM94wVxyfftRmvERT.getModules() == null ? null : SEM94wVxyfftRmvERT.getModules().getByType(CollectorModule.class).orElse(null);
   }

   public float uuHR4CXnm() {
      return this.NZTNLSO() - this.KnJqbe() - 14.0F;
   }

   public void agqiZV(String var1, float var2, float var3) {
      float var4 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, var1, this.px(11.0F));
      float var5 = Math.min(1008.0F - var4 - 20.0F, Math.max(16.0F, this.designX(var2) + 14.0F));
      float var6 = Math.max(188.0F, this.designY(var3) - 28.0F);
      this.rect(var5, var6, var4 + 16.0F, 22.0F, ThemeColors.PANEL, 6.0F, this.progress);
      this.outline(var5, var6, var4 + 16.0F, 22.0F, ThemeColors.OUTLINES_SMALL, 6.0F, 0.5F, this.progress);
      this.text(var5 + 8.0F, this.centeredTextY(var6 + 11.0F, 11.0F), 11.0F, var1, ThemeColors.TEXT_TITLE, this.progress, FontFamily.SF_PRO_MEDIUM);
   }

   public void bv7k2xau(float var1, float var2) {
      CollectorModule var3 = tfaEN0MYul();
      boolean var4 = var3 != null && var3.isRunning();
      float var5 = this.IpI8JW();
      boolean var6 = this.hit(var1, var2, var5, 104.0F, 160.0F, 36.0F);
      int var7 = var4 ? ThemeColors.SYSTEM_RED : (var6 ? ColorUtil.multAlpha(AccentManager.getAccent(), 0.85F) : AccentManager.getAccent());
      this.rect(var5, 104.0F, 160.0F, 36.0F, var7, 8.0F, this.progress);
      String var8 = var4 ? "Остановить" : "Запустить";
      this.texture(var5 + 16.0F, 115.0F, 14.0F, var4 ? "icons/menu/new/cross.png" : "icons/menu/new/bolt.png", ColorUtil.WHITE, this.progress);
      float var9 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_SEMIBOLD, var8, this.px(13.0F));
      this.text(
         var5 + 38.0F + (122.0F - var9) / 2.0F, this.centeredTextY(122.0F, 13.0F), 13.0F, var8, ColorUtil.WHITE, this.progress, FontFamily.SF_PRO_SEMIBOLD
      );
   }

   @Override
   public void handleScroll(int var1, int var2, double var3) {
      if (this.contains(var1, var2) && !(var2 < this.sy(188.0F)) && !(var1 >= this.sx(this.NZTNLSO())) && !(var1 < this.sx(this.KnJqbe()))) {
         int var5 = (int)Math.ceil(cnJNclGgcxmgtD.all().size() / 7.0);
         float var6 = var5 * (this.SO3iJxPw() + 8.0F) - 8.0F;
         float var7 = Math.max(0.0F, var6 - this.nLe4HpqTBDeV());
         this.targetScroll = Math.max(0.0, Math.min(var7, this.targetScroll - var3 * 40.0));
      }
   }

   public float nLe4HpqTBDeV() {
      return 386.0F;
   }

   @Override
   public boolean handleClick(int var1, int var2) {
      return this.handleMouseButton(var1, var2, 0);
   }
}
