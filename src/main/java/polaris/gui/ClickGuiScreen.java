package polaris.gui;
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
import java.util.Locale;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.screen.Screen;

@VaQXV
@esYAbDw
@SRt3sbY
public final class ClickGuiScreen extends Screen {
   public int tab;
   public final List<KLgBhjnJIMRmuEDc> buttons;
   public float openAnim;
   public tlYQTznmAeWs telemetry;
   public static final float DH = 360.0F;
   public RzYgooUDyCGkrbrs closeBtn;
   public final OQaTyTlqxGKXBT lab = new OQaTyTlqxGKXBT();
   public long lastRefresh;
   public boolean closing;
   public ZVvNDQFgTEswnwg dragging;
   public final RzYgooUDyCGkrbrs[] tabBtns;
   public static final float DW = 600.0F;
   public final List<ZVvNDQFgTEswnwg> sliders;
   private static final String[] TABS = new String[]{
      "Аналитика",
      "Обучение",
      "Сравнение"
   };

   public ClickGuiScreen() {
      super(Text.literal("AI Lab"));
      this.buttons = new ArrayList<>();
      this.sliders = new ArrayList<>();
      this.tabBtns = new RzYgooUDyCGkrbrs[]{RzYgooUDyCGkrbrs.ZERO, RzYgooUDyCGkrbrs.ZERO, RzYgooUDyCGkrbrs.ZERO};
      this.closeBtn = RzYgooUDyCGkrbrs.ZERO;
      this.JCDB11HJ0hZ();
   }

   public void eri77UzXbCLH(float var1, float var2, float var3, float var4, tlYQTznmAeWs var5, float var6) {
      int var7 = Math.max(1, var5.ints[0] + var5.ints[1] + var5.ints[2]);
      String[] var8 = new String[]{
         "Близко",
         "Средне",
         "Далеко"
      };
      int[] var9 = new int[]{VzuRUL(92, 235, 182, 255), VzuRUL(110, 200, 255, 255), VzuRUL(255, 156, 86, 255)};
      float var10 = var3 / 3.0F - this.lab.u(8.0F);

      for (int var11 = 0; var11 < 3; var11++) {
         float var12 = (float)var5.ints[var11] / var7;
         float var13 = Math.max(this.lab.u(3.0F), var12 * (var4 - this.lab.u(18.0F)));
         float var14 = var1 + var11 * (var3 / 3.0F) + this.lab.u(4.0F);
         GuiRenderUtil.rect(var14, var2 + var4 - this.lab.u(16.0F) - var13, var10, var13, 4.0F * var6, var9[var11]);
         sOeZiY(Math.round(var12 * 100.0F) + "%", var14, var2 + var4 - this.lab.u(18.0F) - var13 - this.lab.u(9.0F), 7.0F * var6, VzuRUL(235, 240, 250, 235));
         sOeZiY(var8[var11], var14, var2 + var4 - this.lab.u(10.0F), 7.0F * var6, VzuRUL(170, 178, 194, 220));
      }
   }

   public static float CikdMz4(String var0, float var1) {
      return GuiRenderUtil.textWidth(FontFamily.BOLD, var0, var1);
   }

   public void eAsaeZzlSOS3(float var1, float var2, float var3, float var4, String var5, float[] var6, float[] var7, float var8) {
      this.UxmrVpqc(var1, var2, var3, var4, var5);
      float var9 = var1 + this.lab.u(10.0F);
      float var10 = var2 + this.lab.u(24.0F);
      float var11 = var3 - this.lab.u(20.0F);
      float var12 = var4 - this.lab.u(40.0F);
      float var13 = var10 + var12 * 0.5F;
      GuiRenderUtil.rect(var9, var13 - 0.5F, var11, 1.0F, 0.0F, VzuRUL(255, 255, 255, 36));
      float var14 = 6.0F;
      if (var6 != null) {
         for (float var18 : var6) {
            var14 = Math.max(var14, Math.abs(var18));
         }
      }

      if (var7 != null) {
         for (float var23 : var7) {
            var14 = Math.max(var14, Math.abs(var23));
         }
      }

      var14 = Math.min(var14, 35.0F);
      this.pIw2MO3EwMX(var9, var13, var11, var12 * 0.5F - 2.0F, var6, var14, VzuRUL(120, 210, 255, 235));
      this.pIw2MO3EwMX(var9, var13, var11, var12 * 0.5F - 2.0F, var7, var14, VzuRUL(255, 150, 90, 235));
      sOeZiY("ты", var9, var10 + var12 + this.lab.u(8.0F), 7.0F * var8, VzuRUL(120, 210, 255, 220));
      sOeZiY(
         "нейросеть",
         var9 + this.lab.u(36.0F),
         var10 + var12 + this.lab.u(8.0F),
         7.0F * var8,
         VzuRUL(255, 150, 90, 220)
      );
   }

   public void RxaBtezn(List<String> var1, int var2) {
      if (var1 != null && !var1.isEmpty()) {
         int var3 = var1.indexOf(AaIaeWV9fwmjabWI.getDefaultValue());
         var3 = Math.floorMod((var3 < 0 ? 0 : var3) + var2, var1.size());
         AaIaeWV9fwmjabWI.resolve26((String)var1.get(var3));
         this.JCDB11HJ0hZ();
      }
   }

   public void pIw2MO3EwMX(float var1, float var2, float var3, float var4, float[] var5, float var6, int var7) {
      if (var5 != null && var5.length != 0) {
         float var8 = var3 / var5.length;
         float var9 = var4 / var6;

         for (int var10 = 0; var10 < var5.length; var10++) {
            float var11 = MathHelper.clamp(var5[var10] * var9, -var4, var4);
            if (var11 >= 0.0F) {
               GuiRenderUtil.rect(var1 + var10 * var8, var2 - var11, Math.max(1.0F, var8 * 0.8F), var11, 0.0F, var7);
            } else {
               GuiRenderUtil.rect(var1 + var10 * var8, var2, Math.max(1.0F, var8 * 0.8F), -var11, 0.0F, var7);
            }
         }
      }
   }

   public boolean keyPressed(KeyInput var1) {
      if (var1.key() == 256) {
         this.close();
         return true;
      } else {
         return super.keyPressed(var1);
      }
   }

   public void close() {
      this.closing = true;
   }

   public void RjMLAvgFIil(float var1, float var2, float var3, float var4, float var5) {
      List var6 = AaIaeWV9fwmjabWI.resolve27();
      String var7 = AaIaeWV9fwmjabWI.getDefaultValue();
      this.UxmrVpqc(var1, var2, var3, this.lab.u(78.0F), "Профиль");
      RzYgooUDyCGkrbrs var8 = new RzYgooUDyCGkrbrs(var1 + this.lab.u(10.0F), var2 + this.lab.u(28.0F), this.lab.u(28.0F), this.lab.u(22.0F));
      RzYgooUDyCGkrbrs var9 = new RzYgooUDyCGkrbrs(var1 + this.lab.u(44.0F), var2 + this.lab.u(28.0F), this.lab.u(130.0F), this.lab.u(22.0F));
      RzYgooUDyCGkrbrs var10 = new RzYgooUDyCGkrbrs(var9.x + var9.w + this.lab.u(6.0F), var2 + this.lab.u(28.0F), this.lab.u(28.0F), this.lab.u(22.0F));
      this.RdM0ZWmDg4DV(var8, "<", false, false, () -> this.RxaBtezn(var6, -1));
      this.LqSB4y18tNl(var9, VzuRUL(255, 255, 255, 16), 5.0F * var5);
      Pkq9oOcdg5pN(var7, var9, 9.0F * var5, VzuRUL(235, 240, 250, 235));
      this.RdM0ZWmDg4DV(var10, ">", false, false, () -> this.RxaBtezn(var6, 1));
      RzYgooUDyCGkrbrs var11 = new RzYgooUDyCGkrbrs(var10.x + var10.w + this.lab.u(8.0F), var2 + this.lab.u(28.0F), this.lab.u(70.0F), this.lab.u(22.0F));
      RzYgooUDyCGkrbrs var12 = new RzYgooUDyCGkrbrs(var11.x + var11.w + this.lab.u(6.0F), var2 + this.lab.u(28.0F), this.lab.u(70.0F), this.lab.u(22.0F));
      this.RdM0ZWmDg4DV(var11, "+ Новый", false, false, () -> {
         String var1x = AaIaeWV9fwmjabWI.createNextProfile();
         if (var1x != null) {
            vgyNmWZgGeCBq.brandmessage(var1x);
         }

         this.JCDB11HJ0hZ();
      });
      this.RdM0ZWmDg4DV(var12, "Удалить", true, false, () -> {
         String var1x = AaIaeWV9fwmjabWI.deleteProfile(AaIaeWV9fwmjabWI.getDefaultValue());
         if (var1x != null) {
            vgyNmWZgGeCBq.brandmessage(var1x);
         }

         this.JCDB11HJ0hZ();
      });
      sOeZiY(
         BtnmU3az.thZyOpIbncOoit(
            "wcXUVGWtvMbhxhC0YmoZzWExCucOWoF0xo0D7up/boVnwSfX96yzdKrPpmK12oqJz80m2Hkvm64YtJuVzjETxq12x5tilHG2sryQqFv0IlAB2LQa99T5xB2J93w7Id1/4yvRmAJ1tzZaUrDlssFQhkEEqFhsg/fWJ60="
         ),
         var1 + this.lab.u(10.0F),
         var2 + this.lab.u(56.0F),
         7.0F * var5,
         VzuRUL(150, 158, 176, 210)
      );
      float var13 = var2 + this.lab.u(88.0F);
      float var14 = (var3 - this.lab.u(18.0F)) / 4.0F - this.lab.u(6.0F);
      boolean var15 = AaIaeWV9fwmjabWI.isFlag();
      boolean var16 = AaIaeWV9fwmjabWI.isFlag2();
      boolean var17 = AaIaeWV9fwmjabWI.isFlag6();
      this.RdM0ZWmDg4DV(
         new RzYgooUDyCGkrbrs(var1, var13, var14, this.lab.u(26.0F)),
         var15 ? "Запись..." : "Запись",
         false,
         var15,
         AaIaeWV9fwmjabWI::resolve
      );
      this.RdM0ZWmDg4DV(
         new RzYgooUDyCGkrbrs(var1 + (var14 + this.lab.u(8.0F)), var13, var14, this.lab.u(26.0F)),
         "Стоп",
         true,
         false,
         () -> {
            AaIaeWV9fwmjabWI.resolve2();
            this.JCDB11HJ0hZ();
         }
      );
      this.RdM0ZWmDg4DV(
         new RzYgooUDyCGkrbrs(var1 + (var14 + this.lab.u(8.0F)) * 2.0F, var13, var14, this.lab.u(26.0F)),
         var17 ? "Обучение..." : "Обучить",
         false,
         var17,
         () -> {
            String var0 = AaIaeWV9fwmjabWI.resolve4();
            if (var0 != null) {
               vgyNmWZgGeCBq.brandmessage(var0);
            }
         }
      );
      this.RdM0ZWmDg4DV(
         new RzYgooUDyCGkrbrs(var1 + (var14 + this.lab.u(8.0F)) * 3.0F, var13, var14, this.lab.u(26.0F)),
         var16 ? "Идёт" : "Запуск",
         false,
         var16,
         this::qGKiOp
      );
      float var18 = var13 + this.lab.u(36.0F);
      this.UxmrVpqc(var1, var18, var3, this.lab.u(90.0F), "Параметры");
      AuraModule var19 = AuraModule.getInstance();
      if (var19 != null) {
         this.xU4USKZFzf(
            new RzYgooUDyCGkrbrs(var1 + this.lab.u(10.0F), var18 + this.lab.u(32.0F), var3 - this.lab.u(20.0F), this.lab.u(22.0F)),
            "AI Jitter",
            0.0F,
            2.0F,
            () -> var19.getAiJitter().getFloat(),
            var1x -> var19.getAiJitter().setValue((double)var1x)
         );
         RzYgooUDyCGkrbrs var20 = new RzYgooUDyCGkrbrs(var1 + this.lab.u(10.0F), var18 + this.lab.u(60.0F), this.lab.u(140.0F), this.lab.u(20.0F));
         boolean var21 = var19.getAiDebugLog().getValue();
         this.RdM0ZWmDg4DV(
            var20,
            var21 ? "Логи: ВКЛ" : "Логи: ВЫКЛ",
            false,
            var21,
            () -> var19.getAiDebugLog().setValue(!var19.getAiDebugLog().getValue())
         );
         RzYgooUDyCGkrbrs var22 = new RzYgooUDyCGkrbrs(var20.x + var20.w + this.lab.u(8.0F), var18 + this.lab.u(60.0F), this.lab.u(140.0F), this.lab.u(20.0F));
         boolean var23 = var19.getAiHumanMisses().getValue();
         this.RdM0ZWmDg4DV(
            var22,
            var23 ? "Промахи: ВКЛ" : "Промахи: ВЫКЛ",
            false,
            var23,
            () -> var19.getAiHumanMisses().setValue(!var19.getAiHumanMisses().getValue())
         );
      }

      float var24 = var18 + this.lab.u(98.0F);
      if (var24 + this.lab.u(20.0F) < var2 + var4) {
         String var25 = this.telemetry != null && this.telemetry.flag ? String.valueOf(this.telemetry.intValue) : "-";
         String var26 = AaIaeWV9fwmjabWI.getFloatValue17() < 0.0F
            ? "-"
            : String.format(Locale.ROOT, "%.4f", AaIaeWV9fwmjabWI.getFloatValue17());
         sOeZiY("Кадров " + var25 + "   Loss " + var26, var1, var24, 8.0F * var5, VzuRUL(195, 204, 220, 230));
         sOeZiY(
            "Пиши на разных дистанциях, веди плавно.",
            var1,
            var24 + this.lab.u(12.0F),
            7.0F * var5,
            VzuRUL(150, 158, 176, 205)
         );
      }
   }

   public void RdM0ZWmDg4DV(RzYgooUDyCGkrbrs var1, String var2, boolean var3, boolean var4, Runnable var5) {
      boolean var6 = var1.contains(this.lab.mouseX, this.lab.mouseY);
      int var7 = var4
         ? this.lab.accent(220)
         : (var3 ? (var6 ? VzuRUL(230, 78, 90, 230) : VzuRUL(150, 52, 60, 170)) : (var6 ? this.lab.accent(180) : VzuRUL(255, 255, 255, 16)));
      this.LqSB4y18tNl(var1, var7, 5.0F * this.lab.s);
      Pkq9oOcdg5pN(var2, var1, 8.0F * this.lab.s, VzuRUL(238, 242, 250, 240));
      this.buttons.add(new KLgBhjnJIMRmuEDc(var1, var5));
   }

   public boolean shouldPause() {
      return false;
   }

   public boolean mouseReleased(Click var1) {
      this.dragging = null;
      return super.mouseReleased(var1);
   }

   public void dkL5WjLjmk(float var1, float var2, float var3, float var4, String var5) {
      sOeZiY(var5, var1 + (var3 - CikdMz4(var5, 10.0F * this.lab.s)) * 0.5F, var2 + var4 * 0.5F, 10.0F * this.lab.s, VzuRUL(170, 178, 196, 220));
   }

   public void xU4USKZFzf(RzYgooUDyCGkrbrs var1, String var2, float var3, float var4, BrWLqugzFhRa var5, FhbZgPqh8o var6) {
      float var7 = var5.get();
      sOeZiY(
         var2 + "  " + String.format(Locale.ROOT, "%.2f", var7),
         var1.x(),
         var1.y() - this.lab.u(2.0F),
         8.0F * this.lab.s,
         VzuRUL(190, 198, 214, 225)
      );
      float var8 = var1.y() + this.lab.u(12.0F);
      float var9 = Math.max(3.0F, this.lab.u(4.0F));
      GuiRenderUtil.rect(var1.x(), var8, var1.w, var9, var9 * 0.5F, VzuRUL(255, 255, 255, 30));
      float var10 = FikiWnptXA((var7 - var3) / (var4 - var3), 0.0F, 1.0F);
      GuiRenderUtil.rect(var1.x(), var8, var1.w * var10, var9, var9 * 0.5F, this.lab.accent(235));
      GuiRenderUtil.rect(
         var1.x() + var1.w * var10 - this.lab.u(3.0F), var8 - this.lab.u(2.0F), this.lab.u(6.0F), this.lab.u(8.0F), 3.0F * this.lab.s, VzuRUL(235, 242, 255, 245)
      );
      this.sliders.add(new ZVvNDQFgTEswnwg(var3, var4, var5, var6, new RzYgooUDyCGkrbrs(var1.x(), var8 - this.lab.u(8.0F), var1.w, this.lab.u(20.0F))));
   }

   public void UxmrVpqc(float var1, float var2, float var3, float var4, String var5) {
      this.LqSB4y18tNl(new RzYgooUDyCGkrbrs(var1, var2, var3, var4), VzuRUL(255, 255, 255, 10), 8.0F * this.lab.s);
      GuiRenderUtil.outline(var1, var2, var3, var4, 8.0F * this.lab.s, Math.max(1.0F, this.lab.s), VzuRUL(255, 255, 255, 16));
      sOeZiY(var5, var1 + this.lab.u(10.0F), var2 + this.lab.u(8.0F), 9.0F * this.lab.s, VzuRUL(210, 218, 232, 235));
   }

   public void kQNCMvjcrL(float var1, float var2, float var3, float var4, float var5) {
      tlYQTznmAeWs var6 = this.telemetry;
      if (var6 != null && var6.flag) {
         sOeZiY(
            "Кадров "
               + var6.intValue
               + "  Удары "
               + var6.intValue2
               + "  Промахи "
               + Math.round(var6.floatValue * 100.0F)
               + "%  Дист "
               + yLhvPMMvvon(var6.floatValue3)
               + "-"
               + yLhvPMMvvon(var6.floatValue4)
               + "м",
            var1,
            var2 + this.lab.u(2.0F),
            8.0F * var5,
            VzuRUL(200, 208, 222, 230)
         );
         float var7 = (var3 - this.lab.u(10.0F)) * 0.5F;
         float var8 = var2 + this.lab.u(18.0F);
         float var9 = (var4 - this.lab.u(24.0F)) * 0.5F - this.lab.u(6.0F);
         this.UxmrVpqc(var1, var8, var7, var9, "Дистанция");
         this.eri77UzXbCLH(var1 + this.lab.u(10.0F), var8 + this.lab.u(22.0F), var7 - this.lab.u(20.0F), var9 - this.lab.u(30.0F), var6, var5);
         this.UxmrVpqc(var1 + var7 + this.lab.u(10.0F), var8, var7, var9, "Скорость");
         this.PbNUaC0pig(var1 + var7 + this.lab.u(20.0F), var8 + this.lab.u(22.0F), var7 - this.lab.u(28.0F), var9 - this.lab.u(34.0F), var6, var5);
         float var10 = var8 + var9 + this.lab.u(8.0F);
         this.UxmrVpqc(var1, var10, var7, var9, "Yaw");
         this.ArTSxZKwO2H(
            var1 + this.lab.u(10.0F),
            var10 + this.lab.u(22.0F),
            var7 - this.lab.u(20.0F),
            var9 - this.lab.u(30.0F),
            var6.ints2,
            var6.intValue6,
            VzuRUL(110, 200, 255, 255)
         );
         this.UxmrVpqc(var1 + var7 + this.lab.u(10.0F), var10, var7, var9, "Pitch");
         this.ArTSxZKwO2H(
            var1 + var7 + this.lab.u(20.0F),
            var10 + this.lab.u(22.0F),
            var7 - this.lab.u(28.0F),
            var9 - this.lab.u(30.0F),
            var6.ints3,
            var6.intValue7,
            VzuRUL(255, 156, 86, 255)
         );
      } else {
         this.dkL5WjLjmk(
            var1,
            var2,
            var3,
            var4,
            "Нет записи. Вкладка Обучение → Запись."
         );
      }
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      float var3 = (float)var1.x();
      float var4 = (float)var1.y();
      if (this.closeBtn.contains(var3, var4)) {
         this.close();
         return true;
      }

      for (int var5 = 0; var5 < this.tabBtns.length; var5++) {
         if (this.tabBtns[var5].contains(var3, var4)) {
            this.tab = var5;
            return true;
         }
      }

      for (ZVvNDQFgTEswnwg var6 : this.sliders) {
         if (var6.bounds.contains(var3, var4)) {
            this.dragging = var6;
            var6.apply(var3);
            return true;
         }
      }

      for (KLgBhjnJIMRmuEDc var9 : this.buttons) {
         if (var9.bounds.contains(var3, var4)) {
            var9.action.run();
            return true;
         }
      }

      return super.mouseClicked(var1, var2);
   }

   public static String yLhvPMMvvon(float var0) {
      return String.format(Locale.ROOT, "%.1f", var0);
   }

   public void ArTSxZKwO2H(float var1, float var2, float var3, float var4, int[] var5, int var6, int var7) {
      if (var5 != null) {
         float var8 = var3 / var5.length;
         float var9 = Math.max(1.0F, var6);

         for (int var10 = 0; var10 < var5.length; var10++) {
            float var11 = Math.max(1.0F, var5[var10] / var9 * (var4 - 2.0F));
            GuiRenderUtil.rect(var1 + var10 * var8, var2 + var4 - var11, Math.max(1.0F, var8 * 0.8F), var11, 0.0F, var7);
         }

         GuiRenderUtil.rect(var1 + var3 * 0.5F - 0.5F, var2, 1.0F, var4, 0.0F, VzuRUL(255, 255, 255, 40));
      }
   }

   public void PbNUaC0pig(float var1, float var2, float var3, float var4, tlYQTznmAeWs var5, float var6) {
      float var7 = Math.max(1.0F, var5.floatValue7);
      int var8 = var5.floats == null ? 0 : var5.floats.length;
      if (var8 != 0) {
         float var9 = var3 / var8;

         for (int var10 = 0; var10 < var8; var10++) {
            float var11 = Math.max(1.0F, var5.floats[var10] / var7 * (var4 - this.lab.u(4.0F)));
            GuiRenderUtil.rect(var1 + var10 * var9, var2 + var4 - var11, Math.max(1.0F, var9 * 0.85F), var11, 0.0F, this.lab.accent(230));
         }
      }
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      if (!AaIaeWV9fwmjabWI.isFlag() && System.currentTimeMillis() - this.lastRefresh > 2000L) {
         this.JCDB11HJ0hZ();
      }

      this.openAnim = MathHelper.clamp(this.openAnim + (this.closing ? -0.12F : 0.16F), 0.0F, 1.0F);
      if (this.closing && this.openAnim <= 0.02F) {
         MinecraftClient.getInstance().setScreen(null);
      } else {
         GuiRenderUtil.beginFrame(var1);
         this.lab.begin(600.0F, 360.0F, var2, var3);
         this.lab.drawShell(this.openAnim);
         this.buttons.clear();
         this.sliders.clear();
         float var5 = this.lab.s;
         int var6 = this.lab.text(Math.round(246.0F * this.openAnim));
         int var7 = VzuRUL(150, 156, 168, Math.round(210.0F * this.openAnim));
         int var8 = this.lab.accent(Math.round(220.0F * this.openAnim));
         sOeZiY("AI Lab", this.lab.px(14.0F), this.lab.py(16.0F), 13.0F * var5, var6);
         sOeZiY(
            "Профиль " + AaIaeWV9fwmjabWI.getDefaultValue() + "  ·  " + AaIaeWV9fwmjabWI.resolve12(), this.lab.px(14.0F), this.lab.py(30.0F), 8.0F * var5, var7
         );
         this.closeBtn = new RzYgooUDyCGkrbrs(this.lab.px(572.0F), this.lab.py(10.0F), this.lab.u(18.0F), this.lab.u(18.0F));
         this.LqSB4y18tNl(
            this.closeBtn, this.closeBtn.contains(this.lab.mouseX, this.lab.mouseY) ? VzuRUL(230, 70, 80, 230) : VzuRUL(255, 255, 255, 18), 5.0F * var5
         );
         Pkq9oOcdg5pN("x", this.closeBtn, 9.0F * var5, var6);
         float var9 = this.lab.py(50.0F);
         float var10 = (this.lab.w - this.lab.u(36.0F)) / 3.0F;

         for (int var11 = 0; var11 < TABS.length; var11++) {
            RzYgooUDyCGkrbrs var12 = new RzYgooUDyCGkrbrs(this.lab.px(14.0F) + var11 * (var10 + this.lab.u(4.0F)), var9, var10, this.lab.u(17.0F));
            this.tabBtns[var11] = var12;
            boolean var13 = this.tab == var11;
            this.LqSB4y18tNl(var12, var13 ? var8 : VzuRUL(255, 255, 255, var12.contains(this.lab.mouseX, this.lab.mouseY) ? 26 : 12), 5.0F * var5);
            Pkq9oOcdg5pN(TABS[var11], var12, 8.0F * var5, var13 ? VzuRUL(255, 255, 255, 246) : VzuRUL(180, 188, 204, 220));
         }

         float var15 = this.lab.px(14.0F);
         float var16 = this.lab.py(74.0F);
         float var17 = this.lab.w - this.lab.u(28.0F);
         float var14 = this.lab.h - this.lab.u(74.0F) - this.lab.u(12.0F);
         switch (this.tab) {
            case 1:
               this.RjMLAvgFIil(var15, var16, var17, var14, var5);
               break;
            case 2:
               this.gELDHjG(var15, var16, var17, var14, var5);
               break;
            default:
               this.kQNCMvjcrL(var15, var16, var17, var14, var5);
         }

         GuiRenderUtil.flush();
         super.render(var1, var2, var3, var4);
      }
   }

   public boolean mouseDragged(Click var1, double var2, double var4) {
      if (this.dragging != null) {
         this.dragging.apply((float)var1.x());
         return true;
      } else {
         return super.mouseDragged(var1, var2, var4);
      }
   }

   public static int VzuRUL(int var0, int var1, int var2, int var3) {
      return ColorUtil.rgba(var0, var1, var2, var3);
   }

   public static void sOeZiY(String var0, float var1, float var2, float var3, int var4) {
      GuiRenderUtil.text(FontFamily.BOLD, var0, var1, var2, var3, var4);
   }

   public static float FikiWnptXA(float var0, float var1, float var2) {
      return OQaTyTlqxGKXBT.clamp(var0, var1, var2);
   }

   public void qGKiOp() {
      String var1 = AaIaeWV9fwmjabWI.resolve3();
      AuraModule var2 = AuraModule.getInstance();
      if (var2 != null && AaIaeWV9fwmjabWI.isFlag2()) {
         var2.mode.setValue("AI");
         if (!var2.isEnabled()) {
            var2.setEnabled(true);
         }
      }

      if (var1 != null && !var1.isEmpty()) {
         vgyNmWZgGeCBq.brandmessage(var1);
      }

      this.JCDB11HJ0hZ();
   }

   public void gELDHjG(float var1, float var2, float var3, float var4, float var5) {
      tlYQTznmAeWs var6 = this.telemetry;
      if (var6 != null && var6.flag) {
         float var7 = (var4 - this.lab.u(10.0F)) * 0.5F - this.lab.u(4.0F);
         this.eAsaeZzlSOS3(
            var1,
            var2,
            var3,
            var7,
            "Yaw: ты vs нейросеть",
            var6.floats2,
            var6.flag2 ? var6.floats4 : null,
            var5
         );
         this.eAsaeZzlSOS3(
            var1,
            var2 + var7 + this.lab.u(8.0F),
            var3,
            var7,
            "Pitch: ты vs нейросеть",
            var6.floats3,
            var6.flag2 ? var6.floats5 : null,
            var5
         );
         if (!var6.flag2) {
            sOeZiY(
               "Модель не обучена — жми Обучить.",
               var1 + this.lab.u(10.0F),
               var2 + this.lab.u(22.0F),
               8.0F * var5,
               VzuRUL(255, 180, 110, 230)
            );
         }
      } else {
         this.dkL5WjLjmk(
            var1,
            var2,
            var3,
            var4,
            "Нет данных. Сначала запись и обучение."
         );
      }
   }

   public static void Pkq9oOcdg5pN(String var0, RzYgooUDyCGkrbrs var1, float var2, int var3) {
      sOeZiY(var0, var1.x() + (var1.w - CikdMz4(var0, var2)) * 0.5F, var1.y() + var1.h * 0.5F - var2 * 0.35F, var2, var3);
   }

   public void LqSB4y18tNl(RzYgooUDyCGkrbrs var1, int var2, float var3) {
      GuiRenderUtil.rect(var1.x(), var1.y(), var1.w, var1.h, var3, var2);
   }

   public void JCDB11HJ0hZ() {
      this.telemetry = AaIaeWV9fwmjabWI.resolve7();
      this.lastRefresh = System.currentTimeMillis();
   }
}
