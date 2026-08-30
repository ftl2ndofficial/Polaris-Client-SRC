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


import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ServerInfo;

@SRt3sbY
@nGBvL
@Ml5nP
public final class RxCyn4HLDx7N {
   public float createX;
   public float viewH;
   public float fieldH;
   public static final FontFamily FONT_BOLD = FontFamily.INTER_BOLD;
   public final List<UERn5ek6AlV3KCCi> rows;
   public static final float CARD_R_BASE = 8.0F;
   public float createW;
   public String selectedName;
   public float viewW;
   public float viewX;
   public float fieldW;
   public boolean statusOk;
   public String status;
   public static final float GAP_BASE = 4.0F;
   public long statusUntil;
   public float saveRectY;
   public float createY;
   public float viewY;
   public float createH;
   public float targetScroll;
   public float saveRectH;
   public float s = 1.0F;
   public float fieldY;
   public static final float CARD_H_BASE = 40.0F;
   public static final FontFamily FONT = FontFamily.INTER_SEMI;
   public float saveRectW;
   public float scroll;
   public final TSsavaRlojz nameInput;
   public float fieldX;
   public float saveRectX;
   public static final float ICON_BOX_BASE = 24.0F;

   public RxCyn4HLDx7N(TSsavaRlojz var1) {
      this.rows = new ArrayList<>();
      this.status = "";
      this.statusUntil = 0L;
      this.statusOk = true;
      this.selectedName = "";
      this.nameInput = var1;
      var1.setTextSize(9.0F);
   }

   public void createFromServer() {
      lOCoq7SFAn var1 = this.F0VZ18Omk();
      if (var1 == null) {
         this.dgyQXvVAL("Менеджер конфигов недоступен", false);
      } else {
         String var2 = M1O8wHLtI(var1.listUserConfigs());
         if (var2 != null && !var2.isEmpty()) {
            if (var1.savePreset(var2)) {
               this.dgyQXvVAL("Создан · " + var2, true);
               this.selectedName = var2;
               this.nameInput.setText(var2);
            } else {
               this.dgyQXvVAL("Ошибка создания", false);
            }
         } else {
            this.dgyQXvVAL("Не удалось выбрать имя", false);
         }
      }
   }

   public static void kFRoZEPeOfy(String var0, float var1, float var2, float var3, boolean var4, int var5, int var6, float var7) {
      if (var4) {
         GuiRenderUtil.rect(var1 - 1.5F, var2 - 1.5F, var3 + 3.0F, var3 + 3.0F, 3.5F, ColorUtil.rgba(255, 255, 255, Math.round(12.0F * var7)));
      }

      JGflFl5xwcndng.icon(var0, var1, var2, var3, var4 ? ColorUtil.withAlpha(var5, var6) : ColorUtil.rgba(150, 154, 165, var6));
   }

   public float getScroll() {
      return this.targetScroll;
   }

   public static String ewFUefz() {
      try {
         MinecraftClient var0 = MinecraftClient.getInstance();
         if (var0 != null && var0.getNetworkHandler() != null) {
            ServerInfo var1 = var0.getNetworkHandler().getServerInfo();
            if (var1 == null) {
               return null;
            }

            String var2 = var1.address;
            if (var2 != null && !var2.isBlank()) {
               String var3 = var2.trim().toLowerCase(Locale.ROOT);
               if (var3.startsWith("minecraft://")) {
                  var3 = var3.substring("minecraft://".length());
               }

               int var4 = var3.indexOf(58);
               if (var4 > 0) {
                  var3 = var3.substring(0, var4);
               }

               if (var3.endsWith("/")) {
                  var3 = var3.substring(0, var3.length() - 1);
               }

               if (var3.startsWith("www.")) {
                  var3 = var3.substring(4);
               }

               if (!var3.matches("\\d{1,3}(\\.\\d{1,3}){3}") && !var3.contains(":")) {
                  String[] var5 = var3.split("\\.");
                  if (var5.length == 0) {
                     return null;
                  }

                  String var6 = var5.length >= 2 ? var5[var5.length - 2] : var5[0];
                  var6 = var6.replaceAll("[^a-zA-Z0-9_-]", "");
                  return !var6.isEmpty() && !var6.matches("\\d+") ? var6 : null;
               } else {
                  return null;
               }
            } else {
               return null;
            }
         } else {
            return null;
         }
      } catch (Throwable var7) {
         return null;
      }
   }

   public void dgyQXvVAL(String var1, boolean var2) {
      this.status = var1;
      this.statusOk = var2;
      this.statusUntil = System.currentTimeMillis() + 2200L;
   }

   public boolean mouseClicked(double var1, double var3, int var5) {
      if (var5 != 0) {
         return false;
      }

      if (!YYeTzKTtz(var1, var3, this.viewX, this.viewY, this.viewW, this.viewH)) {
         return false;
      }

      if (YYeTzKTtz(var1, var3, this.fieldX, this.fieldY, this.fieldW, this.fieldH)) {
         this.nameInput.setFocused(true);
         return true;
      }

      if (YYeTzKTtz(var1, var3, this.createX, this.createY, this.createW, this.createH)) {
         this.createFromServer();
         return true;
      }

      if (YYeTzKTtz(var1, var3, this.saveRectX, this.saveRectY, this.saveRectW, this.saveRectH)) {
         this.savePreset();
         return true;
      }

      lOCoq7SFAn var6 = this.F0VZ18Omk();
      if (var6 == null) {
         return true;
      }

      for (UERn5ek6AlV3KCCi var8 : this.rows) {
         if (!(var3 < var8.y) && !(var3 > var8.y + var8.h)) {
            float var9 = var8.iconBoxY + (this.IWhbk8KHMQ() - var8.iconBtn) * 0.5F;
            if (YYeTzKTtz(var1, var3, var8.loadX, var9, var8.iconBtn, var8.iconBtn)) {
               if (var6.loadPreset(var8.name)) {
                  this.selectedName = var8.name;
                  this.dgyQXvVAL("Загружен · " + var8.name, true);
               } else {
                  this.dgyQXvVAL("Ошибка загрузки", false);
               }

               return true;
            }

            if (YYeTzKTtz(var1, var3, var8.saveX, var9, var8.iconBtn, var8.iconBtn)) {
               if (var6.savePreset(var8.name)) {
                  this.dgyQXvVAL("Сохранён · " + var8.name, true);
               } else {
                  this.dgyQXvVAL("Ошибка сохранения", false);
               }

               return true;
            }

            if (YYeTzKTtz(var1, var3, var8.delX, var9, var8.iconBtn, var8.iconBtn)) {
               if (var6.deletePreset(var8.name)) {
                  if (var8.name.equals(this.selectedName)) {
                     this.selectedName = "";
                  }

                  this.dgyQXvVAL("Удалён · " + var8.name, true);
               } else {
                  this.dgyQXvVAL("Ошибка удаления", false);
               }

               return true;
            }

            this.selectedName = var8.name;
            return true;
         }
      }

      return true;
   }

   public static boolean YYeTzKTtz(double var0, double var2, float var4, float var5, float var6, float var7) {
      return var0 >= var4 && var0 <= var4 + var6 && var2 >= var5 && var2 <= var5 + var7;
   }

   public void render(float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8, int var9) {
      this.s = Math.max(0.5F, Math.min(2.0F, var6));
      this.viewX = var1;
      this.viewY = var2;
      this.viewW = var3;
      this.viewH = var4;
      int var10 = Math.round(255.0F * var5);
      int var11 = ColorUtil.rgba(210, 214, 222, var10);
      int var12 = ColorUtil.rgba(120, 124, 136, var10);
      int var13 = ColorUtil.rgba(255, 255, 255, Math.round(14.0F * var5));
      lOCoq7SFAn var14 = this.F0VZ18Omk();
      List var15 = var14 != null ? var14.listUserConfigs() : List.of();
      float var16 = 56.0F;
      float var17 = var1;
      float var18 = var2;
      float var19 = 10.0F;
      JGflFl5xwcndng.icon("cataclysm:icons/menu/new/folder_fill.png", var17 + 3.0F, var18 + 1.0F, var19, ColorUtil.withAlpha(var7, Math.round(220.0F * var5)));
      GuiRenderUtil.text(FONT, "Конфиги", var17 + 3.0F + var19 + 4.0F, var18 + 2.0F, 9.0F, var11);
      GuiRenderUtil.text(FONT, "Доступные конфиги", var17 + 3.0F, var18 + 14.0F, 9.0F, var12);
      String var20 = "Создать";
      float var21 = 9.0F;
      float var22 = GuiRenderUtil.textWidth(FONT, var20, 8.0F);
      this.createW = 7.0F + var21 + 4.0F + var22 + 7.0F;
      this.createH = 16.0F;
      this.createX = var1 + var3 - this.createW;
      this.createY = var18 + 11.0F;
      boolean var23 = YYeTzKTtz(var8, var9, this.createX, this.createY, this.createW, this.createH);
      RkuVi6qH(this.createX, this.createY, this.createW, this.createH, var5, var23, var7);
      JGflFl5xwcndng.icon(
         "cataclysm:icons/menu/new/click.png", this.createX + 6.0F, this.createY + (this.createH - var21) * 0.5F, var21, ColorUtil.rgba(230, 232, 238, var10)
      );
      GuiRenderUtil.text(FONT, var20, this.createX + 6.0F + var21 + 4.0F, this.createY + (this.createH - 8.0F) * 0.5F, 8.0F, var11);
      this.fieldH = 17.0F;
      this.fieldY = var18 + 30.0F;
      String var24 = "Сохранить";
      float var25 = 9.0F;
      float var26 = GuiRenderUtil.textWidth(FONT, var24, 8.0F);
      float var27 = 7.0F + var25 + 4.0F + var26 + 7.0F;
      float var28 = 5.0F;
      this.fieldX = var17 + 3.0F;
      this.fieldW = Math.max(36.0F, var3 - 6.0F - var27 - var28);
      float var29 = this.fieldX + this.fieldW + var28;
      float var30 = this.fieldY;
      float var31 = this.fieldH;
      boolean var32 = this.nameInput.isFocused();
      GuiRenderUtil.rect(this.fieldX, this.fieldY, this.fieldW, this.fieldH, 5.0F, ColorUtil.rgba(16, 17, 22, Math.round(230.0F * var5)));
      GuiRenderUtil.outline(
         this.fieldX, this.fieldY, this.fieldW, this.fieldH, 5.0F, 0.9F, var32 ? ColorUtil.withAlpha(var7, Math.round(160.0F * var5)) : var13
      );
      this.nameInput.setPosition(this.fieldX, this.fieldY);
      this.nameInput.setSize(this.fieldW, this.fieldH);
      this.nameInput.render(null);
      boolean var33 = YYeTzKTtz(var8, var9, var29, var30, var27, var31);
      RkuVi6qH(var29, var30, var27, var31, var5, var33, var7);
      JGflFl5xwcndng.icon("cataclysm:icons/menu/new/save.png", var29 + 6.0F, var30 + (var31 - var25) * 0.5F, var25, ColorUtil.rgba(235, 236, 242, var10));
      GuiRenderUtil.text(FONT, var24, var29 + 6.0F + var25 + 4.0F, var30 + (var31 - 8.0F) * 0.5F, 8.0F, var11);
      if (!this.status.isEmpty() && System.currentTimeMillis() < this.statusUntil) {
         int var34 = this.statusOk ? ColorUtil.rgba(140, 210, 160, var10) : ColorUtil.rgba(220, 130, 130, var10);
         GuiRenderUtil.text(FONT, this.status, var17 + 3.0F, var18 + var16 - 9.0F, 7.5F, var34);
      }

      float var56 = var2 + var16 + 3.0F;
      float var35 = Math.max(20.0F, var4 - (var56 - var2));
      String var36 = var15.isEmpty() ? "Нет конфигов" : var15.size() + " " + GYFICkOY(var15.size());
      GuiRenderUtil.text(FONT, var36, var1 + 2.0F, var56, 8.0F, var12);
      float var37 = var56 + 12.0F;
      float var38 = Math.max(8.0F, var4 - (var37 - var2));
      this.rows.clear();
      if (var15.isEmpty()) {
         float var57 = var37 + var38 * 0.3F;
         float var58 = 28.0F;
         GuiRenderUtil.rect(var1 + var3 * 0.5F - var58 * 0.5F, var57, var58, var58, 8.0F, ColorUtil.rgba(18, 19, 24, Math.round(230.0F * var5)));
         GuiRenderUtil.outline(var1 + var3 * 0.5F - var58 * 0.5F, var57, var58, var58, 8.0F, 0.9F, var13);
         JGflFl5xwcndng.iconCentered(
            "cataclysm:icons/menu/new/folder_fill.png", var1 + var3 * 0.5F, var57 + var58 * 0.5F, 12.0F, ColorUtil.rgba(140, 144, 155, var10)
         );
         String var59 = "Пусто";
         float var60 = GuiRenderUtil.textWidth(FONT_BOLD, var59, 10.0F);
         GuiRenderUtil.text(FONT_BOLD, var59, var1 + (var3 - var60) * 0.5F, var57 + var58 + 8.0F, 10.0F, var12);
         String var61 = "Создайте конфиг выше";
         float var63 = GuiRenderUtil.textWidth(FONT, var61, 7.5F);
         GuiRenderUtil.text(FONT, var61, var1 + (var3 - var63) * 0.5F, var57 + var58 + 22.0F, 7.5F, ColorUtil.rgba(100, 104, 116, var10));
      } else {
         float var39 = var15.size() * (this.ueU2LQH() + this.hACuP92ul79A());
         float var40 = Math.max(0.0F, var39 - var38);
         this.targetScroll = Math.max(0.0F, Math.min(this.targetScroll, var40));
         if (Math.abs(this.targetScroll - this.scroll) < 0.15F) {
            this.scroll = this.targetScroll;
         } else {
            this.scroll = this.scroll + (this.targetScroll - this.scroll) * 0.22F;
         }

         GuiRenderUtil.pushScissor(null, var1, var37, var3, var38);
         float var41 = var37 - this.scroll;
         float var42 = 12.0F;
         float var43 = 8.0F;

         for (String var45 : (List<String>)(List<?>)var15) {
            UERn5ek6AlV3KCCi var46 = new UERn5ek6AlV3KCCi();
            var46.name = var45;
            var46.date = this.HhCpYTYguZK(var45);
            var46.x = var1;
            var46.y = var41;
            var46.w = var3;
            var46.h = this.ueU2LQH();
            var46.iconBtn = var42;
            var46.iconBoxX = var1 + 6.0F;
            var46.iconBoxY = var41 + (this.ueU2LQH() - this.IWhbk8KHMQ()) * 0.5F;
            float var47 = var1 + var3 - 8.0F;
            var46.delX = var47 - var42;
            var46.saveX = var46.delX - var43 - var42;
            var46.loadX = var46.saveX - var43 - var42;
            this.rows.add(var46);
            boolean var48 = var45.equals(this.selectedName);
            boolean var49 = YYeTzKTtz(var8, var9, var46.x, var46.y, var46.w, var46.h) && var9 >= var37 && var9 <= var37 + var38;
            if (var48 || var49) {
               float var50 = var48 ? 0.55F : 0.28F;
               GuiRenderUtil.rect(var46.x, var46.y, var46.w, var46.h, this.ztZlNRE7WUl5(), ColorUtil.rgba(16, 17, 22, Math.round(240.0F * var5 * var50)));
               GuiRenderUtil.outline(
                  var46.x,
                  var46.y,
                  var46.w,
                  var46.h,
                  this.ztZlNRE7WUl5(),
                  1.0F,
                  var48 ? ColorUtil.withAlpha(var7, Math.round(120.0F * var5)) : ColorUtil.rgba(255, 255, 255, Math.round(18.0F * var5))
               );
            }

            GuiRenderUtil.rect(
               var46.iconBoxX, var46.iconBoxY, this.IWhbk8KHMQ(), this.IWhbk8KHMQ(), 6.0F, ColorUtil.rgba(22, 24, 30, Math.round(240.0F * var5))
            );
            GuiRenderUtil.outline(
               var46.iconBoxX,
               var46.iconBoxY,
               this.IWhbk8KHMQ(),
               this.IWhbk8KHMQ(),
               6.0F,
               0.9F,
               var48 ? ColorUtil.withAlpha(var7, Math.round(100.0F * var5)) : ColorUtil.rgba(255, 255, 255, Math.round(12.0F * var5))
            );
            JGflFl5xwcndng.iconCentered(
               "cataclysm:icons/menu/new/folder_fill.png",
               var46.iconBoxX + this.IWhbk8KHMQ() * 0.5F,
               var46.iconBoxY + this.IWhbk8KHMQ() * 0.5F,
               11.0F,
               var48 ? ColorUtil.rgba(255, 210, 90, var10) : ColorUtil.rgba(150, 154, 165, var10)
            );
            float var68 = var46.iconBoxX + this.IWhbk8KHMQ() + 6.0F;
            float var51 = var46.iconBoxY + 1.0F;
            JGflFl5xwcndng.icon("cataclysm:icons/menu/new/calendar.png", var68, var51, 8.0F, ColorUtil.rgba(100, 104, 116, var10));
            GuiRenderUtil.text(FONT_BOLD, var46.date, var68 + 11.0F, var51, 8.0F, ColorUtil.rgba(100, 104, 116, var10));
            float var52 = var51 + 11.0F;
            float var53 = var46.loadX - var68 - 6.0F;
            String var54 = digmncez(var45, var53, 10.0F);
            GuiRenderUtil.text(FONT_BOLD, var54, var68, var52, 10.0F, var11);
            float var55 = var46.iconBoxY + (this.IWhbk8KHMQ() - var42) * 0.5F;
            kFRoZEPeOfy(
               "cataclysm:icons/menu/new/display.png",
               var46.loadX,
               var55,
               var42,
               var49 && YYeTzKTtz(var8, var9, var46.loadX, var55, var42, var42),
               var7,
               var10,
               var5
            );
            kFRoZEPeOfy(
               "cataclysm:icons/menu/new/save.png",
               var46.saveX,
               var55,
               var42,
               var49 && YYeTzKTtz(var8, var9, var46.saveX, var55, var42, var42),
               var7,
               var10,
               var5
            );
            kFRoZEPeOfy(
               "cataclysm:icons/menu/new/trash.png",
               var46.delX,
               var55,
               var42,
               var49 && YYeTzKTtz(var8, var9, var46.delX, var55, var42, var42),
               -3909030,
               var10,
               var5
            );
            var41 += this.ueU2LQH() + this.hACuP92ul79A();
         }

         GuiRenderUtil.popScissor(null);
         if (var40 > 0.5F) {
            float var62 = Math.max(24.0F, var38 * (var38 / (var38 + var40)));
            float var64 = Math.max(1.0F, var38 - var62);
            float var65 = var37 + this.scroll / var40 * var64;
            float var66 = 3.0F;
            float var67 = var1 + var3 + 5.0F;
            GuiRenderUtil.rect(var67, var37, var66, var38, var66 * 0.5F, ColorUtil.rgba(255, 255, 255, Math.round(10.0F * var5)));
            GuiRenderUtil.rect(var67, var65, var66, var62, var66 * 0.5F, ColorUtil.rgba(255, 255, 255, Math.round(42.0F * var5)));
         }

         this.saveRectX = var29;
         this.saveRectY = var30;
         this.saveRectW = var27;
         this.saveRectH = var31;
      }
   }

   public static String M1O8wHLtI(List<String> var0) {
      String var1 = ewFUefz();
      return var1 != null && !var1.isEmpty() ? var1 : XguNZUIKl(var0);
   }

   public static String XguNZUIKl(List<String> var0) {
      HashSet var1 = new HashSet();
      if (var0 != null) {
         for (String var3 : var0) {
            if (var3 != null) {
               var1.add(var3);
            }
         }
      }

      int var4 = 1;

      while (var1.contains(String.valueOf(var4))) {
         if (++var4 > 9999) {
            return String.valueOf(System.currentTimeMillis() % 100000L);
         }
      }

      return String.valueOf(var4);
   }

   public void setScroll(float var1) {
      this.scroll = this.targetScroll = Math.max(0.0F, var1);
   }

   public float aKF11fXxdNE(float var1) {
      return var1 * this.s;
   }

   public void savePreset() {
      lOCoq7SFAn var1 = this.F0VZ18Omk();
      if (var1 == null) {
         this.dgyQXvVAL("Менеджер конфигов недоступен", false);
      } else {
         String var2 = this.nameInput.getText().trim();
         if (var2.isEmpty()) {
            this.dgyQXvVAL("Введите имя", false);
         } else {
            if (var1.savePreset(var2)) {
               this.dgyQXvVAL("Сохранён · " + var2, true);
               this.selectedName = var2;
               this.nameInput.setText("");
            } else {
               this.dgyQXvVAL("Ошибка сохранения", false);
            }
         }
      }
   }

   public lOCoq7SFAn F0VZ18Omk() {
      try {
         SEM94wVxyfftRmvERT var1 = SEM94wVxyfftRmvERT.getInstance();
         return var1 != null ? var1.getConfigManager() : null;
      } catch (Throwable var2) {
         return null;
      }
   }

   public String HhCpYTYguZK(String var1) {
      try {
         Path var2 = lOCoq7SFAn.userConfigDirectory().resolve(var1 + ".polaris");
         if (!Files.exists(var2)) {
            return "—";
         }

         FileTime var3 = Files.getLastModifiedTime(var2);
         return new SimpleDateFormat("dd.MM.yyyy").format(new Date(var3.toMillis()));
      } catch (Exception var4) {
         return "—";
      }
   }

   public float ueU2LQH() {
      return this.aKF11fXxdNE(40.0F);
   }

   public static String digmncez(String var0, float var1, float var2) {
      if (GuiRenderUtil.textWidth(FONT_BOLD, var0, var2) <= var1) {
         return var0;
      }

      String var3 = var0;

      while (var3.length() > 1 && GuiRenderUtil.textWidth(FONT_BOLD, var3 + "…", var2) > var1) {
         var3 = var3.substring(0, var3.length() - 1);
      }

      return var3 + "…";
   }

   public float IWhbk8KHMQ() {
      return this.aKF11fXxdNE(24.0F);
   }

   public void reset() {
      this.scroll = this.targetScroll = 0.0F;
      this.status = "";
   }

   public float hACuP92ul79A() {
      return this.aKF11fXxdNE(4.0F);
   }

   public static void RkuVi6qH(float var0, float var1, float var2, float var3, float var4, boolean var5, int var6) {
      float var7 = Math.min(5.0F, var3 * 0.4F);
      GuiRenderUtil.rect(var0, var1, var2, var3, var7, ColorUtil.rgba(18, 19, 24, Math.round((var5 ? 250 : 220) * var4)));
      GuiRenderUtil.outline(
         var0,
         var1,
         var2,
         var3,
         var7,
         0.9F,
         var5 ? ColorUtil.withAlpha(var6, Math.round(140.0F * var4)) : ColorUtil.rgba(255, 255, 255, Math.round(14.0F * var4))
      );
   }

   public boolean mouseScrolled(double var1) {
      this.targetScroll = Math.max(0.0F, this.targetScroll - (float)var1 * this.aKF11fXxdNE(28.0F));
      return true;
   }

   public static String GYFICkOY(int var0) {
      int var1 = var0 % 10;
      int var2 = var0 % 100;
      if (var1 == 1 && var2 != 11) {
         return "конфиг";
      } else {
         return var1 < 2 || var1 > 4 || var2 >= 12 && var2 <= 14
            ? "конфигов"
            : "конфига";
      }
   }

   public float ztZlNRE7WUl5() {
      return this.aKF11fXxdNE(8.0F);
   }
}
