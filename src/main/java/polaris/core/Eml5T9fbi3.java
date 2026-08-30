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
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;

@SRt3sbY
@esYAbDw
@dtp3NYrM8Z
public final class Eml5T9fbi3 {
   public kSdL9t6H4kV hovered;
   public static final float GAP = 6.0F;
   public static final FontFamily FONT = FontFamily.INTER_SEMI;
   public float previewW;
   public static final float CARD_H = 64.0F;
   public float listTop;
   public static final int COLUMNS = 3;
   public static final float TAB_H = 18.0F;
   public boolean statusOk;
   public float clearW;
   public float previewX;
   public float gridW;
   public float clearY;
   public float clearX;
   private final RQd0pbVCaLUju2dDNV[] tabs = RQd0pbVCaLUju2dDNV.values();
   public kSdL9t6H4kV selected;
   public float viewY;
   public String status;
   public float maxScroll;
   public final float[] tabX;
   public final float[] tabW;
   public long statusUntil;
   public float scroll;
   public RQd0pbVCaLUju2dDNV tab = RQd0pbVCaLUju2dDNV.MODEL;
   public float clearH;
   public float viewH;
   public int lastPreviewEmoteId;
   public float viewX;
   public float tabY;

   public Eml5T9fbi3() {
      this.tabX = new float[RQd0pbVCaLUju2dDNV.values().length];
      this.tabW = new float[RQd0pbVCaLUju2dDNV.values().length];
      this.scroll = 0.0F;
      this.maxScroll = 0.0F;
      this.status = null;
      this.statusOk = true;
      this.statusUntil = 0L;
      this.lastPreviewEmoteId = -1;
   }

   public void G61frST3f02(kSdL9t6H4kV var1, float var2, float var3, float var4, float var5, int var6, int var7, int var8) {
      int var9 = Math.round(255.0F * var5);
      boolean var10 = this.xgvRssrUbt(var7, var8, var2, var3, var4, 64.0F);
      if (var10) {
         this.hovered = var1;
      }

      boolean var11 = toG8VW9ZTAMMtIh.isApplied(var1);
      boolean var12 = var11 || var1 == this.selected;
      GuiRenderUtil.rect(var2, var3, var4, 64.0F, 6.0F, ColorUtil.rgba(18, 19, 25, Math.round((var10 ? 235 : 210) * var5)));
      GuiRenderUtil.outline(
         var2,
         var3,
         var4,
         64.0F,
         6.0F,
         0.9F,
         var12 ? ColorUtil.withAlpha(var6, Math.round((var11 ? 175 : 95) * var5)) : ColorUtil.rgba(255, 255, 255, Math.round(14.0F * var5))
      );
      float var13 = 50.0F;
      float var14 = var2 + (var4 - var13) * 0.5F;
      Identifier var15 = ILXNaB5Ob5vTFLV.preview(var1);
      if (var15 != null) {
         GuiRenderUtil.image(var15.toString(), var14, var3 + 3.0F, var13, var13, 4.0F, ColorUtil.rgba(255, 255, 255, var9));
      } else {
         GuiRenderUtil.rect(var14, var3 + 3.0F, var13, var13, 4.0F, ColorUtil.rgba(255, 255, 255, Math.round(10.0F * var5)));
      }

      String var16 = this.bFEYSfb(var1.displayName(), var4 - 4.0F, 6.5F);
      float var17 = GuiRenderUtil.textWidth(FONT, var16, 6.5F);
      GuiRenderUtil.text(
         FONT,
         var16,
         var2 + (var4 - var17) * 0.5F,
         var3 + 64.0F - 9.0F,
         6.5F,
         var11 ? ColorUtil.withAlpha(var6, var9) : ColorUtil.rgba(205, 209, 218, var9)
      );
   }

   public void render(DrawContext var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, int var10) {
      int var11 = Math.round(255.0F * var6);
      this.hovered = null;
      this.viewX = var2;
      this.viewY = var3;
      this.viewH = var5;
      this.previewW = Math.min(180.0F, Math.max(140.0F, var4 * 0.36F));
      this.gridW = Math.max(100.0F, var4 - this.previewW - 12.0F);
      this.previewX = var2 + this.gridW + 12.0F;
      int var12 = ColorUtil.rgba(235, 238, 246, var11);
      int var13 = ColorUtil.rgba(120, 124, 136, var11);
      GuiRenderUtil.text(FONT, "Косметика", var2 + 3.0F, var3 + 2.0F, 9.0F, var12);
      String var14 = "Аватары и эмоции Polaris";
      GuiRenderUtil.text(FONT, var14, var2 + 3.0F, var3 + 14.0F, 9.0F, var13);
      this.tabY = var3 + 26.0F;
      float var15 = var2;

      for (int var16 = 0; var16 < this.tabs.length; var16++) {
         RQd0pbVCaLUju2dDNV var17 = this.tabs[var16];
         float var18 = GuiRenderUtil.textWidth(FONT, var17.tabName(), 8.5F) + 14.0F;
         this.tabX[var16] = var15;
         this.tabW[var16] = var18;
         boolean var19 = this.tab == var17;
         boolean var20 = this.xgvRssrUbt(var9, var10, var15, this.tabY, var18, 18.0F);
         int var21 = var19 ? ColorUtil.withAlpha(var8, Math.round(180.0F * var6)) : ColorUtil.rgba(255, 255, 255, Math.round((var20 ? 18 : 8) * var6));
         GuiRenderUtil.rect(var15, this.tabY, var18, 18.0F, 4.0F, var21);
         float var22 = var15 + (var18 - GuiRenderUtil.textWidth(FONT, var17.tabName(), 8.5F)) * 0.5F;
         GuiRenderUtil.text(FONT, var17.tabName(), var22, this.tabY + 4.0F, 8.5F, var19 ? ColorUtil.rgba(255, 255, 255, var11) : var12);
         var15 += var18 + 4.0F;
      }

      String var27 = "Снять всё";
      this.clearW = GuiRenderUtil.textWidth(FONT, var27, 8.5F) + 14.0F;
      this.clearH = 18.0F;
      this.clearX = var2 + this.gridW - this.clearW;
      this.clearY = this.tabY;
      boolean var28 = this.xgvRssrUbt(var9, var10, this.clearX, this.clearY, this.clearW, this.clearH);
      GuiRenderUtil.rect(this.clearX, this.clearY, this.clearW, this.clearH, 4.0F, ColorUtil.rgba(220, 80, 80, Math.round((var28 ? 180 : 120) * var6)));
      float var29 = this.clearX + (this.clearW - GuiRenderUtil.textWidth(FONT, var27, 8.5F)) * 0.5F;
      GuiRenderUtil.text(FONT, var27, var29, this.clearY + 4.0F, 8.5F, ColorUtil.rgba(255, 255, 255, var11));
      this.listTop = this.tabY + 18.0F + 6.0F;
      float var30 = Math.max(20.0F, var5 - (this.listTop - var3));
      List var31 = ILXNaB5Ob5vTFLV.of(this.tab);
      if (var31.isEmpty()) {
         GuiRenderUtil.text(FONT, this.dFXjwEAVRVP(), var2 + 3.0F, this.listTop + 6.0F, 8.5F, var13);
         this.maxScroll = 0.0F;
         this.c6zScS(var1, this.previewX, this.listTop, this.previewW, var30, var6, var8, var9, var10);
      } else {
         float var32 = (this.gridW - 12.0F) / 3.0F;
         int var33 = (var31.size() + 3 - 1) / 3;
         float var23 = var33 * 64.0F + Math.max(0, var33 - 1) * 6.0F;
         this.maxScroll = Math.max(0.0F, var23 - var30);
         this.scroll = Math.min(this.scroll, this.maxScroll);
         GuiRenderUtil.pushScissor(null, var2, this.listTop, this.gridW, var30);

         for (int var24 = 0; var24 < var31.size(); var24++) {
            float var25 = var2 + var24 % 3 * (var32 + 6.0F);
            float var26 = this.listTop + var24 / 3 * 70.0F - this.scroll;
            if (!(var26 + 64.0F < this.listTop) && !(var26 > this.listTop + var30)) {
               this.G61frST3f02((kSdL9t6H4kV)var31.get(var24), var25, var26, var32, var6, var8, var9, var10);
            }
         }

         GuiRenderUtil.popScissor(null);
         this.c6zScS(var1, this.previewX, this.listTop, this.previewW, var30, var6, var8, var9, var10);
      }
   }

   public boolean XYHaCbEQTSr(DrawContext var1, float var2, float var3, float var4, int var5, int var6) {
      MinecraftClient var7 = MinecraftClient.getInstance();
      if (var1 != null && var7 != null && var7.player != null && !(var4 < 8.0F)) {
         int var8 = Math.round(var2);
         int var9 = Math.round(var3);
         int var10 = Math.round(var2 + var4);
         int var11 = Math.round(var3 + var4);
         int var12 = Math.max(8, Math.round(var4 * 0.42F));

         try {
            InventoryScreen.drawEntity(var1, var8, var9, var10, var11, var12, 0.0625F, var5, var6, var7.player);
            return true;
         } catch (Throwable var14) {
            return false;
         }
      } else {
         return false;
      }
   }

   public void c6zScS(DrawContext var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8, int var9) {
      int var10 = Math.round(255.0F * var6);
      GuiRenderUtil.rect(var2, var3, var4, var5, 8.0F, ColorUtil.rgba(14, 15, 20, Math.round(190.0F * var6)));
      GuiRenderUtil.outline(var2, var3, var4, var5, 8.0F, 0.9F, ColorUtil.rgba(255, 255, 255, Math.round(12.0F * var6)));
      kSdL9t6H4kV var11 = ILXNaB5Ob5vTFLV.byId(toG8VW9ZTAMMtIh.appliedId());
      kSdL9t6H4kV var12 = this.hovered != null ? this.hovered : (this.selected != null ? this.selected : var11);
      float var13 = 8.0F;
      float var14 = 26.0F;
      float var15 = Math.min(var4 - var13 * 2.0F, var5 - var13 * 2.0F - var14);
      float var16 = var2 + (var4 - var15) * 0.5F;
      float var17 = var3 + var13;
      if (!this.XYHaCbEQTSr(var1, var16, var17, var15, var8, var9)) {
         this.z0oVVBdR(var12, var16, var17, var15, var6, var10);
      } else if (var12 != null && var12 != var11 && var12.kind() != RQd0pbVCaLUju2dDNV.EMOTE) {
         float var18 = var15 * 0.3F;
         float var19 = var16 + var15 - var18 - 4.0F;
         float var20 = var17 + 4.0F;
         this.z0oVVBdR(var12, var19, var20, var18, var6, var10);
         GuiRenderUtil.outline(var19, var20, var18, var18, 5.0F, 0.9F, ColorUtil.rgba(255, 255, 255, Math.round(22.0F * var6)));
      }

      if (var12 == null) {
         String var24 = var11 == null
            ? "Аватар не надет"
            : "Наведи на модель";
         float var26 = GuiRenderUtil.textWidth(FONT, var24, 8.0F);
         GuiRenderUtil.text(FONT, var24, var2 + (var4 - var26) * 0.5F, var17 + var15 + 7.0F, 8.0F, ColorUtil.rgba(110, 114, 126, var10));
      } else {
         String var23 = this.bFEYSfb(var12.displayName(), var4 - var13 * 2.0F, 8.5F);
         float var25 = GuiRenderUtil.textWidth(FONT, var23, 8.5F);
         GuiRenderUtil.text(FONT, var23, var2 + (var4 - var25) * 0.5F, var17 + var15 + 7.0F, 8.5F, ColorUtil.rgba(215, 219, 228, var10));
         boolean var27 = toG8VW9ZTAMMtIh.isApplied(var12);
         String var21 = var12.kind() == RQd0pbVCaLUju2dDNV.EMOTE
            ? "Превью эмоции"
            : (var27 ? "надето" : var12.kind().tabName());
         float var22 = GuiRenderUtil.textWidth(FONT, var21, 7.5F);
         GuiRenderUtil.text(
            FONT,
            var21,
            var2 + (var4 - var22) * 0.5F,
            var17 + var15 + 18.0F,
            7.5F,
            var12.kind() == RQd0pbVCaLUju2dDNV.EMOTE
               ? ColorUtil.withAlpha(var7, var10)
               : (var27 ? ColorUtil.withAlpha(var7, var10) : ColorUtil.rgba(110, 114, 126, var10))
         );
      }
   }

   public String bFEYSfb(String var1, float var2, float var3) {
      if (var1 == null) {
         return "";
      }

      if (GuiRenderUtil.textWidth(FONT, var1, var3) <= var2) {
         return var1;
      }

      String var4 = var1;

      while (var4.length() > 1 && GuiRenderUtil.textWidth(FONT, var4 + "…", var3) > var2) {
         var4 = var4.substring(0, var4.length() - 1);
      }

      return var4 + "…";
   }

   public boolean mouseScrolled(double var1) {
      if (this.maxScroll <= 0.0F) {
         return false;
      }

      this.scroll = Math.max(0.0F, Math.min(this.maxScroll, this.scroll - (float)var1 * 18.0F));
      return true;
   }

   public boolean xgvRssrUbt(double var1, double var3, float var5, float var6, float var7, float var8) {
      return var1 >= var5 && var1 <= var5 + var7 && var3 >= var6 && var3 <= var6 + var8;
   }

   public void XJIIFca1vP(String var1, boolean var2) {
      this.status = var1;
      this.statusOk = var2;
      this.statusUntil = System.currentTimeMillis() + 2500L;
   }

   public void reset() {
      this.scroll = 0.0F;
      this.selected = null;
      this.hovered = null;
   }

   public void setScroll(float var1) {
      this.scroll = Math.max(0.0F, Math.min(this.maxScroll, var1));
   }

   public float getScroll() {
      return this.scroll;
   }

   public boolean mouseClicked(double var1, double var3, int var5) {
      if (var5 != 0) {
         return false;
      }

      for (int var6 = 0; var6 < this.tabs.length; var6++) {
         if (this.xgvRssrUbt(var1, var3, this.tabX[var6], this.tabY, this.tabW[var6], 18.0F)) {
            if (this.tab != this.tabs[var6]) {
               this.tab = this.tabs[var6];
               this.scroll = 0.0F;
               this.selected = null;
            }

            return true;
         }
      }

      if (this.xgvRssrUbt(var1, var3, this.clearX, this.clearY, this.clearW, this.clearH)) {
         boolean var15 = toG8VW9ZTAMMtIh.clear();
         this.XJIIFca1vP(
            var15
               ? "Аватар и эмоция сняты"
               : "Эмоция остановлена",
            true
         );
         return true;
      }

      List var14 = ILXNaB5Ob5vTFLV.of(this.tab);
      if (var14.isEmpty()) {
         return false;
      }

      float var7 = (this.gridW - 12.0F) / 3.0F;
      float var8 = Math.max(20.0F, this.viewH - (this.listTop - this.viewY));
      if (!(var3 < this.listTop) && !(var3 > this.listTop + var8) && !(var1 > this.viewX + this.gridW)) {
         for (int var9 = 0; var9 < var14.size(); var9++) {
            float var10 = this.viewX + var9 % 3 * (var7 + 6.0F);
            float var11 = this.listTop + var9 / 3 * 70.0F - this.scroll;
            if (this.xgvRssrUbt(var1, var3, var10, var11, var7, 64.0F)) {
               kSdL9t6H4kV var12 = (kSdL9t6H4kV)var14.get(var9);
               this.selected = var12;
               if (var12.kind() == RQd0pbVCaLUju2dDNV.EMOTE) {
                  return true;
               }

               if (toG8VW9ZTAMMtIh.isApplied(var12)) {
                  boolean var13 = toG8VW9ZTAMMtIh.clear();
                  this.XJIIFca1vP(
                     var13
                        ? "Аватар снят"
                        : "Figura недоступна",
                     var13
                  );
               } else {
                  boolean var16 = toG8VW9ZTAMMtIh.apply(var12);
                  this.XJIIFca1vP(var16 ? var12.displayName() + " надет" : "Figura недоступна", var16);
               }

               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public String dFXjwEAVRVP() {
      return !ILXNaB5Ob5vTFLV.directory().toFile().isDirectory()
         ? "Папка Polaris/cosmetics не найдена"
         : "Нет аватаров в этой вкладке";
   }

   public void z0oVVBdR(kSdL9t6H4kV var1, float var2, float var3, float var4, float var5, int var6) {
      Identifier var7 = var1 == null ? null : ILXNaB5Ob5vTFLV.preview(var1);
      if (var7 != null) {
         GuiRenderUtil.image(var7.toString(), var2, var3, var4, var4, 5.0F, ColorUtil.rgba(255, 255, 255, var6));
      } else {
         GuiRenderUtil.rect(var2, var3, var4, var4, 5.0F, ColorUtil.rgba(255, 255, 255, Math.round(10.0F * var5)));
         if (var4 > 40.0F) {
            String var8 = "нет превью";
            float var9 = GuiRenderUtil.textWidth(FONT, var8, 7.5F);
            GuiRenderUtil.text(FONT, var8, var2 + (var4 - var9) * 0.5F, var3 + var4 * 0.5F - 4.0F, 7.5F, ColorUtil.rgba(110, 114, 126, var6));
         }
      }
   }
}
