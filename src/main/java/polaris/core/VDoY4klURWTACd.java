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

@VaQXV
@SRt3sbY
public final class VDoY4klURWTACd extends KegLeDw92puhRVbx {
   public static final int ROW_STEP = 73;
   public final rVPhvpaDibGQ saveButton;
   public static final int INPUT_WIDTH = 260;
   public final rVPhvpaDibGQ createButton;
   public String status;
   public long lastRefresh;
   public final Okq2GoyxnAKjWGD service = new Okq2GoyxnAKjWGD();
   public String selectedName;
   public static final int INPUT_HEIGHT = 36;
   public final cINzLXCtacOm7wig grid;
   public static final int CARD_HEIGHT = 57;
   public final QxQthfsCdicsicMd nameInput;
   public static final int CARD_WIDTH = 320;
   public boolean statusOk;
   public String presetName;
   public final List<String> names = new ArrayList<>();
   public long statusUntil;

   public VDoY4klURWTACd() {
      this.grid = new cINzLXCtacOm7wig(188, 320, 73, 624);
      this.presetName = "";
      this.selectedName = "";
      this.status = "";
      this.statusOk = true;
      this.nameInput = new QxQthfsCdicsicMd(() -> this.presetName, this::hgnqVSXQ)
         .placeholder("Config name")
         .filter(var0 -> var0.length() <= 30 && !var0.contains("\n"));
      this.saveButton = new rVPhvpaDibGQ("icons/menu/new/save.png", 16.0F, this::bTgTDsBbY).tint(ThemeColors.ICON, AccentManager.getAccent());
      this.createButton = new rVPhvpaDibGQ("icons/menu/new/plus.png", 16.0F, this::Vi4aNPLoIz).tint(ThemeColors.ICON, AccentManager.getAccent());
   }

   @Override
   public boolean handleKey(int var1) {
      if (!this.nameInput.isFocused() || var1 != 257 && var1 != 335) {
         return this.nameInput.handleKey(var1);
      }

      this.nameInput.blur();
      this.bTgTDsBbY();
      return true;
   }

   public void djQfYuKPSJw(String var1, boolean var2) {
      this.status = var1;
      this.statusOk = var2;
      this.statusUntil = System.currentTimeMillis() + 2200L;
   }

   public void Wuz4YAa(String var1) {
      if (this.service.save(var1)) {
         this.selectedName = var1;
         this.djQfYuKPSJw("Saved · " + var1, true);
         this.UQfysDf0Tixc();
      } else {
         this.djQfYuKPSJw("Save failed", false);
      }
   }

   @Override
   public boolean handleCharacter(int var1) {
      return this.nameInput.handleCharacter(var1);
   }

   @Override
   public boolean handleClick(int var1, int var2) {
      if (!this.contentContains(var1, var2)) {
         this.nameInput.blur();
         return false;
      }

      if (this.nameInput.handleClick(var1, var2)) {
         return true;
      }

      if (!this.saveButton.handleClick(var1, var2) && !this.createButton.handleClick(var1, var2)) {
         if (var2 < this.sy(188.0F)) {
            return true;
         }

         this.UQfysDf0Tixc();

         for (int var3 = 0; var3 < this.names.size(); var3++) {
            float var4 = this.grid.x(var3);
            float var5 = this.grid.y(var3);
            if (this.hit(var1, var2, var4, var5, 320.0F, 57.0F)) {
               String var6 = this.names.get(var3);
               float var7 = var4 + 320.0F - 12.0F - 20.0F;
               float var8 = var7 - 6.0F - 20.0F;
               float var9 = var8 - 6.0F - 20.0F;
               float var10 = var5 + 18.5F;
               if (this.hit(var1, var2, var9, var10, 20.0F, 20.0F)) {
                  this.U6iMKHXluTA(var6);
                  return true;
               }

               if (this.hit(var1, var2, var8, var10, 20.0F, 20.0F)) {
                  this.Ac4qso1UXL(var6);
                  return true;
               }

               if (this.hit(var1, var2, var7, var10, 20.0F, 20.0F)) {
                  this.CT6bs6fbS(var6);
                  return true;
               }

               this.selectedName = var6;
               return true;
            }
         }

         return true;
      } else {
         return true;
      }
   }

   public void hgnqVSXQ(String var1) {
      this.presetName = var1;
   }

   @Override
   public void handleScroll(int var1, int var2, double var3) {
      if (this.contains(var1, var2) && !(var2 < this.sy(188.0F))) {
         this.grid.scroll(var3, this.names.size());
      }
   }

   public void Ac4qso1UXL(String var1) {
      this.Wuz4YAa(var1);
   }

   public String xzkPJhgQo() {
      int var1 = 1;

      while (this.names.contains(String.valueOf(var1))) {
         if (++var1 > 9999) {
            return String.valueOf(System.currentTimeMillis() % 100000L);
         }
      }

      return String.valueOf(var1);
   }

   public void GY4h0HsSwtKs(int var1, float var2, float var3) {
      String var4 = this.names.get(var1);
      float var5 = this.grid.x(var1);
      float var6 = this.grid.y(var1);
      boolean var7 = var4.equals(this.selectedName);
      boolean var8 = this.hit(var2, var3, var5, var6, 320.0F, 57.0F);
      int var9 = var7 ? ThemeColors.SURFACE_ACTIVE : (var8 ? ThemeColors.CARD_HOVER : ThemeColors.CARD);
      this.rect(var5, var6, 320.0F, 57.0F, var9, 8.0F, this.progress);
      this.outline(
         var5, var6, 320.0F, 57.0F, var7 ? AccentManager.getAccent() : ThemeColors.OUTLINES_SMALL, 8.0F, 0.5F, this.progress * (var7 ? 0.8F : 0.4F)
      );
      float var10 = var6 + 19.5F;
      this.texture(var5 + 14.0F, var10, 18.0F, "icons/menu/new/tabs/configs.png", var7 ? AccentManager.getAccent() : ThemeColors.ICON, this.progress);
      float var11 = var5 + 14.0F + 18.0F + 10.0F;
      this.text(var11, var6 + 12.0F, 13.0F, var4, var7 ? ThemeColors.TEXT_TITLE : ThemeColors.TEXT_TEXT, this.progress, FontFamily.SF_PRO_SEMIBOLD);
      this.text(
         var11,
         var6 + 31.0F,
         11.0F,
         var7 ? "Active preset" : "Preset",
         var7 ? AccentManager.getAccent() : ThemeColors.TEXT_GHOST,
         this.progress,
         FontFamily.SF_PRO_REGULAR
      );
      float var12 = var5 + 320.0F - 12.0F - 20.0F;
      float var13 = var12 - 6.0F - 20.0F;
      float var14 = var13 - 6.0F - 20.0F;
      float var15 = var6 + 18.5F;
      this.pIV7UHEDWV("icons/menu/new/eyeopen.png", var14, var15, this.hit(var2, var3, var14, var15, 20.0F, 20.0F), AccentManager.getAccent());
      this.pIV7UHEDWV("icons/menu/new/save.png", var13, var15, this.hit(var2, var3, var13, var15, 20.0F, 20.0F), AccentManager.getAccent());
      this.pIV7UHEDWV("icons/menu/new/trash.png", var12, var15, this.hit(var2, var3, var12, var15, 20.0F, 20.0F), ColorUtil.rgba(237, 106, 95, 255));
   }

   public void UQfysDf0Tixc() {
      long var1 = System.currentTimeMillis();
      if (var1 - this.lastRefresh > 1000L || this.names.isEmpty()) {
         this.names.clear();
         this.names.addAll(this.service.list());
         this.lastRefresh = var1;
      }
   }

   public void Vi4aNPLoIz() {
      String var1 = this.xzkPJhgQo();
      if (this.service.save(var1)) {
         this.selectedName = var1;
         this.presetName = var1;
         this.djQfYuKPSJw("Created · " + var1, true);
         this.UQfysDf0Tixc();
      } else {
         this.djQfYuKPSJw("Create failed", false);
      }
   }

   @Override
   public void render(float var1, float var2) {
      if (!(this.progress <= 0.001F)) {
         this.pageHeader(
            "Configurations",
            "Load, save, and manage your client presets."
         );
         this.nameInput.render(var1, var2);
         this.saveButton.render(var1, var2);
         this.createButton.render(var1, var2);
         GuiRenderUtil.pushScissor(null, this.sx(0.0F), this.sy(188.0F), this.px(this.width()), this.px(this.height() - 188.0F));
         if (this.names.isEmpty()) {
            this.emptyState(
               "No configs yet",
               "Save your current settings as a preset above."
            );
         } else {
            for (int var3 = 0; var3 < this.names.size(); var3++) {
               this.GY4h0HsSwtKs(var3, var1, var2);
            }
         }

         GuiRenderUtil.popScissor(null);
         if (!this.status.isEmpty() && System.currentTimeMillis() < this.statusUntil) {
            int var4 = this.statusOk
               ? ColorUtil.rgba(140, 210, 160, Math.round(255.0F * this.progress))
               : ColorUtil.rgba(220, 130, 130, Math.round(255.0F * this.progress));
            this.text(32.0F, 145.0F, 12.0F, this.status, var4, this.progress, FontFamily.SF_PRO_REGULAR);
         }
      }
   }

   public void CT6bs6fbS(String var1) {
      if (this.service.delete(var1)) {
         if (var1.equals(this.selectedName)) {
            this.selectedName = "";
         }

         this.djQfYuKPSJw("Deleted · " + var1, true);
         this.UQfysDf0Tixc();
      } else {
         this.djQfYuKPSJw("Delete failed", false);
      }
   }

   public void U6iMKHXluTA(String var1) {
      if (this.service.load(var1)) {
         this.selectedName = var1;
         this.djQfYuKPSJw("Loaded · " + var1, true);
         this.nameInput.blur();
      } else {
         this.djQfYuKPSJw("Load failed", false);
      }
   }

   public void pIV7UHEDWV(String var1, float var2, float var3, boolean var4, int var5) {
      if (var4) {
         this.rect(var2, var3, 20.0F, 20.0F, ThemeColors.SURFACE_HOVER, 4.0F, this.progress);
      }

      this.texture(var2 + 2.0F, var3 + 2.0F, 16.0F, var1, var4 ? var5 : ThemeColors.ICON, this.progress);
   }

   public void bTgTDsBbY() {
      if (this.presetName.isBlank()) {
         this.djQfYuKPSJw("Enter a name first", false);
      } else {
         this.Wuz4YAa(this.presetName);
      }
   }

   @Override
   public void onLayout() {
      this.UQfysDf0Tixc();
      short var1 = 684;
      this.nameInput.place(this, var1, 104, 260, 36, this.mouseX, this.mouseY).alpha(this.progress);
      short var2 = 952;
      short var3 = 984;
      float var4 = 110.0F;
      this.saveButton.place(this, var2, var4, 24.0F, this.mouseX, this.mouseY).alpha(this.progress);
      this.createButton.place(this, var3, var4, 24.0F, this.mouseX, this.mouseY).alpha(this.progress);
      this.grid.update(this.names.size());
   }
}
