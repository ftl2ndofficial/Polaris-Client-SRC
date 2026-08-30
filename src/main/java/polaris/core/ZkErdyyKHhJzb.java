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
import net.minecraft.client.MinecraftClient;

@Ml5nP
@esYAbDw
public final class ZkErdyyKHhJzb extends KegLeDw92puhRVbx {
   public static final float PANEL_X = 708.0F;
   public static final float GRID_W = 678.0F;
   public float scrollOffset;
   public String priceText = "";
   public final QxQthfsCdicsicMd priceInput = new QxQthfsCdicsicMd(() -> this.priceText, this::bNN9bQ)
      .placeholder("Макс. цена (1.5m, 500k)")
      .filter(
         var0 -> var0.length() <= 16
            && var0.chars().allMatch(var0x -> Character.isDigit(var0x) || " kKmM., ".indexOf(var0x) >= 0)
      );
   public static final float CARD_PAD = 14.0F;
   public static final float PAGE_PAD = 16.0F;
   public double targetScroll;
   public AuctionItem selected;
   public static final float CONTROLS_H = 36.0F;
   public static final float PANEL_W = 300.0F;
   public AuctionItem hovered;
   public static final float GRID_HEADER = 36.0F;
   public static final float PAGE_BOTTOM = 16.0F;
   public static final int COLUMNS = 12;
   public static final float GRID_X = 16.0F;
   public static final float BODY_H = 436.0F;
   public static final float SECTION_GAP = 14.0F;
   public static final float SLOT_GAP = 8.0F;

   public boolean jiesRx(AuctionItem var1) {
      return var1 != null && var1.isEnabled();
   }

   public void s2Mc7EAi(float var1, float var2) {
      byte var3 = 108;
      byte var4 = 96;
      int var5 = Math.round(1008.0F - var3);
      int var6 = var5 - 8 - var4;
      this.VGYapDyi413(
         var6,
         104.0F,
         var4,
         36.0F,
         "Опции",
         "icons/menu/new/property.png",
         this.hit(var1, var2, var6, 104.0F, var4, 36.0F)
      );
      this.VGYapDyi413(
         var5,
         104.0F,
         var3,
         36.0F,
         "История",
         "icons/menu/new/time.png",
         this.hit(var1, var2, var5, 104.0F, var3, 36.0F)
      );
   }

   public List<AuctionItem> LH8pVOKmmx() {
      return OpCLrtBvybkRQGtv.all();
   }

   public float VDAj1LjZIR6() {
      return 46.833332F;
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

         this.pageHeader(
            "AutoBuy",
            Ft3UY90Zn.W8FWzdydN5xjT(
               "QqTypM/UIU9BhJfzVIPjCDrviUoqJEsv54SMAf0888mZLjYULNQcoVM2dQwpJ9JfdDBAq5/RKRsDc5+xkxTKImA9jV31XDGL+RZWvzvsVYB8vGLMiZQ7etCk0u5XBpwduZVWJXIIRZlEv2kmsEB9"
            )
         );
         this.s2Mc7EAi(var1, var2);
         this.WjB9qvtmkGL(var1, var2);
         this.rad4ZbllQvI(var1, var2);
         this.priceInput.render(var1, var2);
         if (this.hovered != null) {
            this.JsyW8WIh(this.hovered.getName(), var1, var2);
         }
      }
   }

   public AuctionItem rgINpIE3xS(int var1, int var2) {
      List var3 = this.LH8pVOKmmx();
      float var4 = this.VDAj1LjZIR6();
      float var5 = 224.0F;

      for (int var6 = 0; var6 < var3.size(); var6++) {
         float var7 = 30.0F + var6 % 12 * (var4 + 8.0F);
         float var8 = var5 + var6 / 12 * (var4 + 8.0F) - this.scrollOffset;
         if (this.hit(var1, var2, var7, var8, var4, var4)) {
            return (AuctionItem)var3.get(var6);
         }
      }

      return null;
   }

   public void zKCi5mzpHIp() {
      if (this.selected != null) {
         long var1 = uCWmlWc42A3G9H.parseMoney(this.priceText);
         if (var1 > 0L) {
            zQsh1fBS3nSRl.get().setBuyPrice(this.selected, (int)Math.min(2147483647L, var1));
         }
      }
   }

   @Override
   public void onLayout() {
      zQsh1fBS3nSRl.get().ensureLoaded();
      if (this.selected == null) {
         List var1 = this.LH8pVOKmmx();
         if (!var1.isEmpty()) {
            this.selected = (AuctionItem)var1.getFirst();
            this.yi4JlpXFrF();
         }
      }

      this.priceInput.place(this, Math.round(724.0F), Math.round(402.0F), Math.round(268.0F), 32, this.mouseX, this.mouseY).alpha(this.progress);
   }

   public void bNN9bQ(String var1) {
      this.priceText = var1 == null ? "" : var1;
      this.zKCi5mzpHIp();
   }

   public static String fD9EgLUCbls(String var0, int var1) {
      if (var0 == null) {
         return "";
      } else {
         return var0.length() > var1 ? var0.substring(0, var1 - 1) + "…" : var0;
      }
   }

   @Override
   public boolean handleKey(int var1) {
      if (!this.priceInput.isFocused() || var1 != 257 && var1 != 335) {
         return this.priceInput.handleKey(var1);
      }

      this.zKCi5mzpHIp();
      this.priceInput.blur();
      return true;
   }

   public float ENCdOvsJOr() {
      return 386.0F;
   }

   public void VGYapDyi413(float var1, float var2, float var3, float var4, String var5, String var6, boolean var7) {
      this.rect(var1, var2, var3, var4, var7 ? ThemeColors.SURFACE_HOVER : ThemeColors.CARD, 8.0F, this.progress);
      this.outline(var1, var2, var3, var4, ThemeColors.OUTLINES_SMALL, 8.0F, 0.5F, this.progress);
      this.texture(var1 + 10.0F, var2 + (var4 - 14.0F) / 2.0F, 14.0F, var6, ThemeColors.TEXT_TITLE, this.progress);
      this.text(var1 + 30.0F, this.centeredTextY(var2 + var4 / 2.0F, 12.0F), 12.0F, var5, ThemeColors.TEXT_TITLE, this.progress, FontFamily.SF_PRO_MEDIUM);
   }

   @Override
   public void handleScroll(int var1, int var2, double var3) {
      if (this.contains(var1, var2) && !(var2 < this.sy(188.0F)) && !(var1 >= this.sx(708.0F))) {
         int var5 = (int)Math.ceil(this.LH8pVOKmmx().size() / 12.0);
         float var6 = var5 * (this.VDAj1LjZIR6() + 8.0F) - 8.0F;
         float var7 = Math.max(0.0F, var6 - this.ENCdOvsJOr());
         this.targetScroll = Math.max(0.0, Math.min(var7, this.targetScroll - var3 * 40.0));
      }
   }

   public void WjB9qvtmkGL(float var1, float var2) {
      List var3 = this.LH8pVOKmmx();
      this.hovered = null;
      this.rect(16.0F, 188.0F, 678.0F, 436.0F, ThemeColors.CARD, 12.0F, this.progress);
      this.outline(16.0F, 188.0F, 678.0F, 436.0F, ThemeColors.OUTLINES_SMALL, 12.0F, 0.5F, this.progress);
      int var4 = 0;

      for (AuctionItem var6 : (List<AuctionItem>)(List<?>)var3) {
         if (this.jiesRx(var6)) {
            var4++;
         }
      }

      this.text(30.0F, 200.0F, 13.0F, "Каталог", ThemeColors.TEXT_TITLE, this.progress, FontFamily.SF_PRO_SEMIBOLD);
      this.text(102.0F, 202.0F, 11.0F, var4 + " в выкупе · " + var3.size() + " предметов", ThemeColors.SECONDARY, this.progress, FontFamily.SF_PRO_REGULAR);
      float var16 = this.VDAj1LjZIR6();
      float var17 = 224.0F;
      GuiRenderUtil.pushScissor(null, this.sx(28.0F), this.sy(var17), this.px(654.0F), this.px(this.ENCdOvsJOr()));

      for (int var7 = 0; var7 < var3.size(); var7++) {
         AuctionItem var8 = (AuctionItem)var3.get(var7);
         float var9 = 30.0F + var7 % 12 * (var16 + 8.0F);
         float var10 = var17 + var7 / 12 * (var16 + 8.0F) - this.scrollOffset;
         if (!(var10 + var16 < var17) && !(var10 > 624.0F)) {
            boolean var11 = this.hit(var1, var2, var9, var10, var16, var16);
            boolean var12 = var8 == this.selected;
            boolean var13 = this.jiesRx(var8);
            if (var11) {
               this.hovered = var8;
            }

            int var14 = var12 ? ThemeColors.SURFACE_ACTIVE : (var11 ? ThemeColors.CARD_HOVER : ThemeColors.BACKGROUND_SURFACE_S);
            if (var13) {
               var14 = ColorUtil.multAlpha(AccentManager.getAccent(), var12 ? 0.28F : 0.16F);
            }

            this.rect(var9, var10, var16, var16, var14, 8.0F, this.progress);
            this.outline(
               var9,
               var10,
               var16,
               var16,
               !var13 && !var12 ? ThemeColors.OUTLINES_SMALL : AccentManager.getAccent(),
               8.0F,
               var13 ? 1.0F : 0.5F,
               this.progress
            );
            float var15 = var16 - 14.0F;
            hZGBvzNjAA4.item(var8.createIcon(), this.sx(var9 + 7.0F), this.sy(var10 + 7.0F), this.px(var15), this.progress * (var13 ? 1.0F : 0.42F));
         }
      }

      GuiRenderUtil.popScissor(null);
   }

   @Override
   public boolean handleMouseButton(int var1, int var2, int var3) {
      if (!this.contentContains(var1, var2)) {
         this.priceInput.blur();
         return false;
      }

      if (var3 == 0) {
         if (this.KiNgBs(var1, var2)) {
            return true;
         }

         AuctionItem var5 = this.rgINpIE3xS(var1, var2);
         if (var5 != null) {
            this.hrHR9jXJfsMk(var5);
            return true;
         }

         if (this.selected != null) {
            if (this.hit(var1, var2, 724.0F, 356.0F, 84.0F, 28.0F)) {
               this.EMaXOM69(this.selected);
               return true;
            }

            if (this.hit(var1, var2, 816.0F, 356.0F, 176.0F, 28.0F)) {
               this.L8zvRfOf();
               return true;
            }
         }

         return this.priceInput.handleClick(var1, var2);
      } else {
         if (var3 == 1) {
            AuctionItem var4 = this.rgINpIE3xS(var1, var2);
            if (var4 != null) {
               this.hrHR9jXJfsMk(var4);
               this.EMaXOM69(var4);
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public boolean handleClick(int var1, int var2) {
      return this.handleMouseButton(var1, var2, 0);
   }

   public void L8zvRfOf() {
      if (this.selected != null) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1.getNetworkHandler() != null) {
            String var2 = this.selected
               .getName()
               .replaceAll("\\[\\d+x\\d+]", "")
               .replace("⚡", "")
               .replace("xxx", "")
               .replace("[", "")
               .replace("]", "")
               .replace("★", "")
               .trim()
               .replaceAll("\\s+", " ");
            var1.getNetworkHandler().sendChatCommand("ah search " + var2);
         }
      }
   }

   public void EMaXOM69(AuctionItem var1) {
      zQsh1fBS3nSRl.get().toggle(var1);
   }

   public void JsyW8WIh(String var1, float var2, float var3) {
      float var4 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, var1, this.px(11.0F));
      float var5 = Math.min(1008.0F - var4 - 20.0F, Math.max(16.0F, this.designX(var2) + 14.0F));
      float var6 = Math.max(188.0F, this.designY(var3) - 28.0F);
      this.rect(var5, var6, var4 + 16.0F, 22.0F, ThemeColors.PANEL, 6.0F, this.progress);
      this.outline(var5, var6, var4 + 16.0F, 22.0F, ThemeColors.OUTLINES_SMALL, 6.0F, 0.5F, this.progress);
      this.text(var5 + 8.0F, this.centeredTextY(var6 + 11.0F, 11.0F), 11.0F, var1, ThemeColors.TEXT_TITLE, this.progress, FontFamily.SF_PRO_MEDIUM);
   }

   public boolean KiNgBs(int var1, int var2) {
      byte var3 = 108;
      byte var4 = 96;
      int var5 = Math.round(1008.0F - var3);
      int var6 = var5 - 8 - var4;
      if (this.hit(var1, var2, var6, 104.0F, var4, 36.0F)) {
         AutoAuctionBot var8 = AutoAuctionBot.getInstance();
         if (var8 != null && this.state != null) {
            this.state.setSelectedCategory(var8.getCategory());
            this.state.openPage(VQqTBtrwqhLuwJ7nGK.MODULES);
         }

         return true;
      } else if (this.hit(var1, var2, var5, 104.0F, var3, 36.0F)) {
         AutoAuctionBot var7 = AutoAuctionBot.getInstance();
         if (var7 != null) {
            var7.dumpHistory();
         }

         return true;
      } else {
         return false;
      }
   }

   public void hrHR9jXJfsMk(AuctionItem var1) {
      this.selected = var1;
      this.yi4JlpXFrF();
   }

   public void rad4ZbllQvI(float var1, float var2) {
      this.glassPanel(this.sx(708.0F), this.sy(188.0F), this.px(300.0F), this.px(436.0F), this.px(12.0F), this.px(16.0F), this.progress);
      if (this.selected == null) {
         this.text(
            724.0F,
            208.0F,
            13.0F,
            "Выберите предмет",
            ThemeColors.SECONDARY,
            this.progress,
            FontFamily.SF_PRO_MEDIUM
         );
      } else {
         boolean var3 = this.selected.isEnabled();
         this.rect(724.0F, 204.0F, 48.0F, 48.0F, ThemeColors.BACKGROUND_SURFACE_S, 10.0F, this.progress);
         this.outline(724.0F, 204.0F, 48.0F, 48.0F, ThemeColors.OUTLINES_SMALL, 10.0F, 0.5F, this.progress);
         hZGBvzNjAA4.item(this.selected.createIcon(), this.sx(732.0F), this.sy(212.0F), this.px(32.0F), this.progress);
         this.text(784.0F, 208.0F, 14.0F, fD9EgLUCbls(this.selected.getName(), 18), ThemeColors.TEXT_TITLE, this.progress, FontFamily.SF_PRO_SEMIBOLD);
         this.text(
            784.0F,
            230.0F,
            11.0F,
            var3 ? "В выкупе" : "Выключен",
            var3 ? AccentManager.getAccent() : ThemeColors.SECONDARY,
            this.progress,
            FontFamily.SF_PRO_REGULAR
         );
         float var4 = 356.0F;
         this.rect(724.0F, var4, 84.0F, 28.0F, var3 ? AccentManager.getAccent() : ThemeColors.CONTROL, 8.0F, this.progress);
         String var5 = var3 ? "ON" : "OFF";
         float var6 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, var5, this.px(12.0F));
         this.text(
            724.0F + (84.0F - var6) / 2.0F, this.centeredTextY(var4 + 14.0F, 12.0F), 12.0F, var5, ColorUtil.WHITE, this.progress, FontFamily.SF_PRO_MEDIUM
         );
         boolean var7 = this.hit(var1, var2, 816.0F, var4, 176.0F, 28.0F);
         this.rect(816.0F, var4, 176.0F, 28.0F, var7 ? ThemeColors.SURFACE_HOVER : ThemeColors.CONTROL_ALT, 8.0F, this.progress);
         this.outline(816.0F, var4, 176.0F, 28.0F, ThemeColors.OUTLINES_SMALL, 8.0F, 0.5F, this.progress);
         this.text(
            832.0F,
            this.centeredTextY(var4 + 14.0F, 12.0F),
            12.0F,
            "Поиск на AH",
            ThemeColors.TEXT_TITLE,
            this.progress,
            FontFamily.SF_PRO_MEDIUM
         );
         this.text(
            724.0F,
            384.0F,
            11.0F,
            "Максимальная цена",
            ThemeColors.SECONDARY,
            this.progress,
            FontFamily.SF_PRO_REGULAR
         );
         long var8 = this.selected.getBuyPrice();
         this.text(724.0F, 442.0F, 12.0F, "Сейчас: " + uCWmlWc42A3G9H.money(var8), ThemeColors.TEXT_TITLE, this.progress, FontFamily.SF_PRO_MEDIUM);
         AutoAuctionBot var10 = AutoAuctionBot.getInstance();
         String var11;
         if (var10 == null || !var10.isEnabled()) {
            var11 = Ft3UY90Zn.ZharP89nNgV(
               "Xz+g+Mx4VqJI+o9PcHgbtzErqRh9+drOkeWMO3GWkEf+gn+F1BTarc6TTYA/jzqob1p/VYCahBTw3E40/mR2nnmYyhPoQg3oEw+yAHsJZbnMMiV9EeoOwzSL8bYf3A=="
            );
         } else if (var10.isBuying()) {
            var11 = "Скупка ON — история слева от GUI аукциона";
         } else {
            var11 = "Модуль включён — нажми AutoBuy: ON в аукционе";
         }

         this.text(724.0F, 572.0F, 11.0F, var11, ThemeColors.SECONDARY, this.progress, FontFamily.SF_PRO_REGULAR);
         this.text(724.0F, 592.0F, 11.0F, "ПКМ по слоту — вкл/выкл", ThemeColors.TEXT_GHOST, this.progress, FontFamily.SF_PRO_REGULAR);
      }
   }

   @Override
   public boolean handleCharacter(int var1) {
      boolean var2 = this.priceInput.handleCharacter(var1);
      if (var2) {
         this.zKCi5mzpHIp();
      }

      return var2;
   }

   public void yi4JlpXFrF() {
      if (this.selected == null) {
         this.priceText = "";
      } else {
         this.priceText = String.valueOf(this.selected.getBuyPrice());
      }
   }
}
