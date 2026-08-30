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

@dtp3NYrM8Z
@nGBvL
@Ml5nP
public final class Q9xfDICleFJKEJ8 {
   public long nextAt;
   private static final String[] IMAGES = new String[]{
      "icons/menu/setting",
      "icons/info",
      "icons/yes",
      "icons/hud/logo",
      "icons/hud/coords",
      "icons/hud/server",
      "icons/hud/speed",
      "icons/hud/bind",
      "masks/wheel_element",
      "masks/glow",
      "masks/circle",
      "ui/check",
      "ui/close",
      "menu/backmenu"
   };
   private static final int[] SEMI_SIZES = new int[]{16, 14, 15, 13, 12, 10, 17};
   private static final int[] BOLD_SIZES = new int[]{17, 15, 14, 12, 11, 13, 10, 16, 20, 24, 18};
   public final List<Runnable> steps = new ArrayList<>();
   public boolean finished;
   public int index;
   public boolean started;

   public Q9xfDICleFJKEJ8() {
      this.l2BYacne();
   }

   public void start() {
      if (!this.started) {
         this.started = true;
         this.index = 0;
         this.nextAt = System.currentTimeMillis();
      }
   }

   public boolean isFinished() {
      return this.finished;
   }

   public static void mgZfdyyx(FontFamily var0, float var1) {
      try {
         GuiRenderUtil.warmupText(
            var0, "АБВГДЕЖЗИЙКЛМНОПРСТУФХЦЧШЩabcABC0123456789", var1
         );
         GuiRenderUtil.warmupText(var0, "Загрузка", var1);
      } catch (Throwable var3) {
      }
   }

   public void l2BYacne() {
      this.steps.add(() -> {
         LgsA1fQPhxcXOUUWR.CLIENT.activate();
         LgsA1fQPhxcXOUUWR.stage("Загружаю менеджеры…");
      });
      this.steps.add(() -> LgsA1fQPhxcXOUUWR.stage("Загружаю модули…"));
      this.steps.add(() -> LgsA1fQPhxcXOUUWR.stage("Загружаю конфиги…"));
      this.steps.add(() -> LgsA1fQPhxcXOUUWR.stage("Загружаю команды…"));
      this.steps.add(LgsA1fQPhxcXOUUWR.FONTS::activate);

      for (int var4 : BOLD_SIZES) {
         int var5 = var4;
         this.steps.add(() -> {
            LgsA1fQPhxcXOUUWR.stage("Шрифт " + var5 + " с начертанием Bold");
            mgZfdyyx(FontFamily.BOLD, var5);
         });
      }

      for (int var12 : SEMI_SIZES) {
         int var14 = var12;
         this.steps.add(() -> {
            LgsA1fQPhxcXOUUWR.stage("Шрифт " + var14 + " с начертанием Semibold");
            mgZfdyyx(FontFamily.SEMIBOLD, var14);
         });
      }

      this.steps.add(LgsA1fQPhxcXOUUWR.IMAGES::activate);

      for (String var13 : IMAGES) {
         String var15 = var13;
         this.steps.add(() -> {
            LgsA1fQPhxcXOUUWR.stage("Картинка " + var15.replace("/", " -> "));

            try {
               GuiRenderUtil.warmupText(FontFamily.SEMIBOLD, var15, 10.0F);
            } catch (Throwable var2) {
            }
         });
      }

      this.steps.add(() -> LgsA1fQPhxcXOUUWR.stage("Картинка ui -> back.png"));
      this.steps.add(() -> {
         LgsA1fQPhxcXOUUWR.stage("Прогрев Click GUI…");

         try {
            rmQUkw6BvfSi.warmupText();
         } catch (Throwable var1) {
         }
      });
      this.steps.add(() -> {
         LgsA1fQPhxcXOUUWR.IMAGES.getReadyAnim().setForward(true);
         LgsA1fQPhxcXOUUWR.IMAGES.setStage("Готово!");
         ThemeEditorScreen.FINISH = true;
         this.finished = true;
      });
   }

   public void tick() {
      if (this.started && !this.finished) {
         for (long var1 = System.currentTimeMillis(); this.index < this.steps.size() && var1 >= this.nextAt; var1 = System.currentTimeMillis()) {
            try {
               this.steps.get(this.index++).run();
            } catch (Throwable var4) {
            }

            this.nextAt = var1 + 95L;
         }

         if (this.index >= this.steps.size()) {
            this.finished = true;
            ThemeEditorScreen.FINISH = true;
         }
      }
   }
}
