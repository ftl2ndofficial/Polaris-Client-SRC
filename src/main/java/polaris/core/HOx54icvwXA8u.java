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
import java.util.Locale;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.screen.Screen;

@Ml5nP
@SRt3sbY
public final class HOx54icvwXA8u extends Screen {
   public int previewIdx;
   public float crossY;
   private static final String[] ENGINES = Nxht0batnPKC.FUNTIME;
   public Aried2JZ0Y dragging;
   public float crossX;
   public int selectedPoint;
   public float modelW;
   public float modelH;
   public static final float DW = 620.0F;
   public float modelOy;
   public long lastPointCycle;
   public boolean closing;
   public int dragPoint;
   public final OQaTyTlqxGKXBT lab = new OQaTyTlqxGKXBT();
   public final cOqUO6qSTLDP store;
   public float contentScroll;
   public AukJVzmHeQugc0We8 closeBtn;
   public int page;
   public final List<UURcGfhoKyG7> buttons;
   public final Nxht0batnPKC pm = Nxht0batnPKC.resolve();
   public float modelOx;
   public static final float DH = 380.0F;
   public final List<UCCVnajoTHfISf> cycles;
   public final List<Aried2JZ0Y> sliders;
   public float openAnim;
   public AukJVzmHeQugc0We8 preview;

   public HOx54icvwXA8u() {
      super(Text.literal("Rotation Builder"));
      this.store = cOqUO6qSTLDP.getINSTANCE();
      this.sliders = new ArrayList<>();
      this.buttons = new ArrayList<>();
      this.cycles = new ArrayList<>();
      this.closeBtn = AukJVzmHeQugc0We8.ZERO;
      this.preview = AukJVzmHeQugc0We8.ZERO;
      this.dragPoint = -1;
      this.selectedPoint = -1;
   }

   public void ifOqbAuC(AukJVzmHeQugc0We8 var1, int var2, float var3) {
      GuiRenderUtil.rect(var1.x(), var1.y(), var1.w, var1.h, var3, var2);
   }

   public void wzrn44p3mZa(int var1) {
      if (this.pm.items != null) {
         for (int var2 = 0; var2 < this.pm.items.size(); var2++) {
            CoQ8qNdGxiR0ZEJf var3 = this.pm.items.get(var2);
            float var4 = this.modelOx + var3.floatValue * this.modelW;
            float var5 = this.modelOy - var3.floatValue2 * this.modelH;
            float var6 = (var2 == this.selectedPoint ? 5.0F : 3.5F) * this.lab.s;
            if (var2 == this.selectedPoint) {
               GuiRenderUtil.rect(var4 - var6 - 2.0F, var5 - var6 - 2.0F, (var6 + 2.0F) * 2.0F, (var6 + 2.0F) * 2.0F, 5.0F, EBKLWdTKrsv(95, 210, 255, 70));
            }

            GuiRenderUtil.rect(var4 - var6, var5 - var6, var6 * 2.0F, var6 * 2.0F, 5.0F, var1);
         }
      }
   }

   public static void Ep0v1SBPpm(String var0, AukJVzmHeQugc0We8 var1, float var2, int var3) {
      KZGtUdOkxcv(var0, var1.x() + (var1.w - SlZ0xLn(var0, var2)) * 0.5F, var1.y() + var1.h * 0.5F - var2 * 0.35F, var2, var3);
   }

   public void JvwhkA79it(float var1, float var2, float var3, float var4, float var5) {
      float var6 = (var3 - this.lab.u(8.0F)) * 0.5F;
      float var7 = this.lab.u(26.0F);
      float var8 = var2;
      this.WmaBDvvOt(
         var1,
         var8,
         var6,
         "Смещ. Yaw",
         -30.0F,
         30.0F,
         true,
         () -> this.pm.floatValue15,
         var1x -> this.pm.floatValue15 = var1x
      );
      var8 += var7;
      this.WmaBDvvOt(
         var1,
         var8,
         var6,
         "Смещ. Pitch",
         -30.0F,
         30.0F,
         true,
         () -> this.pm.floatValue16,
         var1x -> this.pm.floatValue16 = var1x
      );
      var8 += var7;
      this.WmaBDvvOt(
         var1,
         var8,
         var6,
         "Pitch min",
         -90.0F,
         0.0F,
         true,
         () -> this.pm.floatValue17,
         var1x -> this.pm.floatValue17 = var1x
      );
      var8 += var7;
      this.WmaBDvvOt(
         var1,
         var8,
         var6,
         "Pitch max",
         0.0F,
         90.0F,
         true,
         () -> this.pm.floatValue18,
         var1x -> this.pm.floatValue18 = var1x
      );
      var8 += var7;
      this.WmaBDvvOt(
         var1,
         var8,
         var6,
         "Упреждение",
         0.0F,
         0.6F,
         false,
         () -> this.pm.floatValue19,
         var1x -> this.pm.floatValue19 = var1x
      );
      float var9 = var1 + var6 + this.lab.u(8.0F);
      float var10 = var2;
      this.ai5QWghTX(var9, var10, var6, "Отвод", () -> this.pm.flag2, var1x -> this.pm.flag2 = var1x);
      var10 += this.lab.u(22.0F);
      this.WmaBDvvOt(
         var9,
         var10,
         var6,
         "Угол отвода",
         0.0F,
         90.0F,
         true,
         () -> this.pm.floatValue23,
         var1x -> this.pm.floatValue23 = var1x
      );
      var10 += var7;
      this.WmaBDvvOt(
         var9,
         var10,
         var6,
         "Интервал",
         1.5F,
         15.0F,
         false,
         () -> this.pm.floatValue24,
         var1x -> this.pm.floatValue24 = var1x
      );
      var10 += var7;
      this.NaQIwdZBkS(var9, var10, var6, "Pitch", Nxht0batnPKC.SMOOTH, () -> this.pm.smooth, var1x -> this.pm.smooth = var1x);
      var10 += this.lab.u(20.0F);
      this.NaQIwdZBkS(
         var9,
         var10,
         var6,
         "Точка",
         Nxht0batnPKC.MULTIPOINT,
         () -> this.pm.multipoint,
         var1x -> this.pm.multipoint = var1x
      );
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      float var3 = (float)var1.x();
      float var4 = (float)var1.y();
      int var5 = var1.button();
      if (this.closeBtn.contains(var3, var4)) {
         this.close();
         return true;
      }

      if (this.preview.contains(var3, var4)) {
         int var6 = this.sSFsQrZnk2(var3, var4);
         if (var5 == 1) {
            if (var6 >= 0) {
               this.pm.invoke4(this.pm.items.get(var6));
               this.selectedPoint = -1;
               Nxht0batnPKC.invoke10();
            }

            return true;
         }

         if (var5 == 0) {
            if (var6 >= 0) {
               this.selectedPoint = var6;
               this.dragPoint = var6;
               return true;
            }

            if (this.cqemXZDUetJA(var3, var4) && this.pm.items.size() < 12) {
               this.pm.invoke2(Hm3EJw2((var3 - this.modelOx) / this.modelW, -0.5F, 0.5F), Hm3EJw2((this.modelOy - var4) / this.modelH, 0.0F, 1.0F));
               this.selectedPoint = this.pm.items.size() - 1;
               Nxht0batnPKC.invoke10();
               return true;
            }
         }
      }

      for (Aried2JZ0Y var7 : this.sliders) {
         if (var7.bounds.contains(var3, var4)) {
            this.dragging = var7;
            var7.apply(var3);
            return true;
         }
      }

      for (UCCVnajoTHfISf var11 : this.cycles) {
         if (var11.bounds.contains(var3, var4)) {
            var11.next();
            Nxht0batnPKC.invoke10();
            return true;
         }
      }

      for (UURcGfhoKyG7 var12 : this.buttons) {
         if (var12.bounds.contains(var3, var4)) {
            var12.action.run();
            return true;
         }
      }

      return super.mouseClicked(var1, var2);
   }

   public boolean shouldPause() {
      return false;
   }

   public void WmaBDvvOt(float var1, float var2, float var3, String var4, float var5, float var6, boolean var7, WM3gzPSf0tNLx var8, mwJy9xLfeZbMng8f var9) {
      float var10 = var8.get();
      float var11 = 8.0F * this.lab.s;
      KZGtUdOkxcv(
         var4 + " " + String.format(Locale.ROOT, var7 ? "%.0f" : "%.2f", var10),
         var1,
         var2,
         var11,
         EBKLWdTKrsv(190, 198, 214, 220)
      );
      float var12 = var2 + this.lab.u(11.0F);
      float var13 = Math.max(3.0F, this.lab.u(4.0F));
      GuiRenderUtil.rect(var1, var12, var3, var13, var13 * 0.5F, EBKLWdTKrsv(255, 255, 255, 28));
      float var14 = Hm3EJw2((var10 - var5) / (var6 - var5), 0.0F, 1.0F);
      GuiRenderUtil.rect(var1, var12, var3 * var14, var13, var13 * 0.5F, this.lab.accent(230));
      GuiRenderUtil.rect(
         var1 + var3 * var14 - this.lab.u(3.0F),
         var12 - this.lab.u(2.0F),
         this.lab.u(6.0F),
         this.lab.u(8.0F),
         3.0F * this.lab.s,
         EBKLWdTKrsv(235, 242, 255, 245)
      );
      this.sliders.add(new Aried2JZ0Y(var5, var6, var7, var8, var9, new AukJVzmHeQugc0We8(var1, var12 - this.lab.u(8.0F), var3, this.lab.u(20.0F))));
   }

   public boolean cqemXZDUetJA(float var1, float var2) {
      return this.modelW <= 1.0F ? false : dISktrB0tX3pazQse.hitModel((var1 - this.modelOx) / this.modelW, (this.modelOy - var2) / this.modelH);
   }

   public boolean keyPressed(KeyInput var1) {
      if (var1.key() == 256) {
         this.close();
         return true;
      } else {
         return super.keyPressed(var1);
      }
   }

   public static float Hm3EJw2(float var0, float var1, float var2) {
      return OQaTyTlqxGKXBT.clamp(var0, var1, var2);
   }

   public static int EBKLWdTKrsv(int var0, int var1, int var2, int var3) {
      return ColorUtil.rgba(var0, var1, var2, var3);
   }

   public static void KZGtUdOkxcv(String var0, float var1, float var2, float var3, int var4) {
      GuiRenderUtil.text(FontFamily.BOLD, var0, var1, var2, var3, var4);
   }

   public boolean mouseReleased(Click var1) {
      if (this.dragging != null) {
         Nxht0batnPKC.invoke10();
         this.dragging = null;
      }

      if (this.dragPoint >= 0) {
         Nxht0batnPKC.invoke10();
         this.dragPoint = -1;
      }

      return super.mouseReleased(var1);
   }

   public boolean mouseDragged(Click var1, double var2, double var4) {
      float var6 = (float)var1.x();
      float var7 = (float)var1.y();
      if (this.dragging != null) {
         this.dragging.apply(var6);
         return true;
      } else if (this.dragPoint >= 0 && this.dragPoint < this.pm.items.size()) {
         CoQ8qNdGxiR0ZEJf var8 = this.pm.items.get(this.dragPoint);
         var8.floatValue = Hm3EJw2((var6 - this.modelOx) / this.modelW, -0.5F, 0.5F);
         var8.floatValue2 = Hm3EJw2((this.modelOy - var7) / this.modelH, 0.0F, 1.0F);
         return true;
      } else {
         return super.mouseDragged(var1, var2, var4);
      }
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      this.openAnim = MathHelper.clamp(this.openAnim + (this.closing ? -0.12F : 0.16F), 0.0F, 1.0F);
      if (this.closing && this.openAnim <= 0.02F) {
         Nxht0batnPKC.invoke10();
         MinecraftClient.getInstance().setScreen(null);
      } else {
         GuiRenderUtil.beginFrame(var1);
         this.lab.begin(620.0F, 380.0F, var2, var3);
         this.lab.drawShell(this.openAnim);
         this.sliders.clear();
         this.buttons.clear();
         this.cycles.clear();
         float var5 = this.lab.s;
         int var6 = this.lab.text(Math.round(246.0F * this.openAnim));
         int var7 = EBKLWdTKrsv(150, 156, 168, Math.round(210.0F * this.openAnim));
         int var8 = this.lab.accent(Math.round(220.0F * this.openAnim));
         KZGtUdOkxcv("Rotation Builder", this.lab.px(14.0F), this.lab.py(16.0F), 13.0F * var5, var6);
         KZGtUdOkxcv("Engine " + this.pm.funtime2 + "  ·  " + this.pm.items.size() + "/12", this.lab.px(14.0F), this.lab.py(30.0F), 8.0F * var5, var7);
         this.closeBtn = new AukJVzmHeQugc0We8(this.lab.px(592.0F), this.lab.py(10.0F), this.lab.u(18.0F), this.lab.u(18.0F));
         this.ifOqbAuC(
            this.closeBtn,
            this.closeBtn.contains(this.lab.mouseX, this.lab.mouseY) ? EBKLWdTKrsv(230, 70, 80, 230) : EBKLWdTKrsv(255, 255, 255, 18),
            5.0F * var5
         );
         Ep0v1SBPpm("x", this.closeBtn, 9.0F * var5, var6);
         float var9 = this.lab.px(14.0F);
         float var10 = this.lab.py(48.0F);
         float var11 = this.lab.u(15.0F);
         float var12 = this.lab.x + this.lab.w - this.lab.u(14.0F);

         for (String var16 : ENGINES) {
            float var17 = SlZ0xLn(var16, 8.0F * var5) + this.lab.u(10.0F);
            if (var9 + var17 > var12) {
               break;
            }

            AukJVzmHeQugc0We8 var18 = new AukJVzmHeQugc0We8(var9, var10, var17, var11);
            boolean var19 = var16.equals(this.pm.funtime2) || var16.equals(this.pm.funtime3);
            this.ifOqbAuC(var18, var19 ? var8 : EBKLWdTKrsv(255, 255, 255, var18.contains(this.lab.mouseX, this.lab.mouseY) ? 28 : 12), 4.0F * var5);
            Ep0v1SBPpm(var16, var18, 8.0F * var5, var6);
            this.buttons.add(new UURcGfhoKyG7(var18, () -> {
               this.pm.invoke5(var16);
               Nxht0batnPKC.invoke10();
            }));
            var9 += var17 + this.lab.u(4.0F);
         }

         float var24 = this.lab.py(70.0F);
         float var25 = this.lab.h - this.lab.u(70.0F) - this.lab.u(36.0F);
         float var26 = this.lab.u(170.0F);
         this.preview = new AukJVzmHeQugc0We8(this.lab.px(12.0F), var24, var26, var25);
         this.ifOqbAuC(this.preview, EBKLWdTKrsv(255, 255, 255, 10), 8.0F * var5);
         this.TpIgQAZPWAi3(this.preview, EBKLWdTKrsv(255, 255, 255, 18), 8.0F * var5);
         KZGtUdOkxcv(
            "ЛКМ точка · ПКМ удалить",
            this.preview.x + this.lab.u(8.0F),
            this.preview.y + this.lab.u(8.0F),
            7.0F * var5,
            var7
         );
         this.modelH = var25 * 0.7F;
         this.modelW = this.modelH * 0.42F;
         this.modelOx = this.preview.x + this.preview.w * 0.5F;
         this.modelOy = this.preview.y + this.preview.h - this.lab.u(20.0F);
         dISktrB0tX3pazQse.drawModel(this.modelOx, this.modelOy, this.modelW, this.modelH, this.openAnim);
         this.JvQhyULV8ZCU(var4);
         this.wzrn44p3mZa(var8);
         this.ifOqbAuC(new AukJVzmHeQugc0We8(this.crossX - 5.0F, this.crossY - 0.6F, 10.0F, 1.2F), EBKLWdTKrsv(255, 90, 110, 220), 0.0F);
         this.ifOqbAuC(new AukJVzmHeQugc0We8(this.crossX - 0.6F, this.crossY - 5.0F, 1.2F, 10.0F), EBKLWdTKrsv(255, 90, 110, 220), 0.0F);
         this.Gv0twfCAp(
            new AukJVzmHeQugc0We8(this.preview.x + this.lab.u(8.0F), this.preview.y + this.preview.h - this.lab.u(20.0F), this.lab.u(66.0F), this.lab.u(14.0F)),
            "Очистить",
            true,
            this.pm::invoke3
         );
         float var27 = this.preview.x + this.preview.w + this.lab.u(10.0F);
         float var28 = this.lab.x + this.lab.w - this.lab.u(12.0F) - var27;
         String[] var29 = new String[]{
            "Скорости",
            "Смещения",
            "Пресеты"
         };
         float var30 = (var28 - this.lab.u(8.0F)) / 3.0F;

         for (int var20 = 0; var20 < 3; var20++) {
            AukJVzmHeQugc0We8 var21 = new AukJVzmHeQugc0We8(var27 + var20 * (var30 + this.lab.u(4.0F)), var24, var30, this.lab.u(17.0F));
            boolean var22 = this.page == var20;
            this.ifOqbAuC(var21, var22 ? var8 : EBKLWdTKrsv(255, 255, 255, var21.contains(this.lab.mouseX, this.lab.mouseY) ? 26 : 12), 5.0F * var5);
            Ep0v1SBPpm(var29[var20], var21, 8.0F * var5, var6);
            int var23 = var20;
            this.buttons.add(new UURcGfhoKyG7(var21, () -> {
               this.page = var23;
               this.contentScroll = 0.0F;
            }));
         }

         float var31 = var24 + this.lab.u(22.0F);
         float var32 = var25 - this.lab.u(22.0F);
         if (this.page == 0) {
            this.XOxiqL(var27, var31, var28, var32, var5);
         } else if (this.page == 1) {
            this.JvwhkA79it(var27, var31, var28, var32, var5);
         } else {
            this.XWsQbgblbk6b(var27, var31, var28, var32, var5);
         }

         float var33 = this.lab.y + this.lab.h - this.lab.u(26.0F);
         this.Gv0twfCAp(
            new AukJVzmHeQugc0We8(this.lab.px(12.0F), var33, this.lab.u(70.0F), this.lab.u(16.0F)),
            "Сброс",
            true,
            this.pm::invoke7
         );
         this.Gv0twfCAp(
            new AukJVzmHeQugc0We8(this.lab.px(88.0F), var33, this.lab.u(78.0F), this.lab.u(16.0F)),
            "Сохранить",
            false,
            () -> {
               Nxht0batnPKC.invoke10();
               vgyNmWZgGeCBq.brandmessage("Custom rotation сохранён.");
            }
         );
         this.Gv0twfCAp(
            new AukJVzmHeQugc0We8(this.lab.px(172.0F), var33, this.lab.u(84.0F), this.lab.u(16.0F)),
            "Копировать",
            false,
            () -> {
               MinecraftClient.getInstance().keyboard.setClipboard(this.pm.resolve4());
               vgyNmWZgGeCBq.brandmessage("Код скопирован.");
            }
         );
         this.Gv0twfCAp(
            new AukJVzmHeQugc0We8(this.lab.px(262.0F), var33, this.lab.u(78.0F), this.lab.u(16.0F)),
            "Вставить",
            false,
            () -> {
               boolean var0 = Nxht0batnPKC.check3(MinecraftClient.getInstance().keyboard.getClipboard());
               vgyNmWZgGeCBq.brandmessage(
                  var0
                     ? "Пресет импортирован."
                     : "Неверный код."
               );
            }
         );
         GuiRenderUtil.flush();
         super.render(var1, var2, var3, var4);
      }
   }

   public void XWsQbgblbk6b(float var1, float var2, float var3, float var4, float var5) {
      KZGtUdOkxcv("Сохранённые пресеты", var1, var2, 9.0F * var5, EBKLWdTKrsv(200, 208, 222, 230));
      this.Gv0twfCAp(
         new AukJVzmHeQugc0We8(var1, var2 + this.lab.u(14.0F), this.lab.u(96.0F), this.lab.u(15.0F)),
         "Сохранить",
         false,
         () -> {
            YiyZmUjJyr var1x = this.store.resolve2("preset", this.pm);
            vgyNmWZgGeCBq.brandmessage(var1x != null ? "Сохранено: " + var1x.name() : "Ошибка.");
         }
      );
      float var6 = var2 + this.lab.u(34.0F);
      float var7 = this.lab.u(18.0F);

      for (YiyZmUjJyr var9 : this.store.resolve()) {
         if (var6 + var7 > var2 + var4) {
            break;
         }

         AukJVzmHeQugc0We8 var10 = new AukJVzmHeQugc0We8(var1, var6, var3, var7);
         this.ifOqbAuC(var10, EBKLWdTKrsv(255, 255, 255, 12), 4.0F * var5);
         KZGtUdOkxcv(var9.name(), var10.x + this.lab.u(6.0F), var10.y + this.lab.u(5.0F), 8.0F * var5, EBKLWdTKrsv(220, 226, 236, 230));
         this.Gv0twfCAp(
            new AukJVzmHeQugc0We8(var10.x + var10.w - this.lab.u(96.0F), var10.y + this.lab.u(2.0F), this.lab.u(44.0F), this.lab.u(14.0F)),
            "Load",
            false,
            () -> vgyNmWZgGeCBq.brandmessage(
               this.store.check(var9.id()) ? "Загружено" : "Ошибка"
            )
         );
         this.Gv0twfCAp(
            new AukJVzmHeQugc0We8(var10.x + var10.w - this.lab.u(48.0F), var10.y + this.lab.u(2.0F), this.lab.u(40.0F), this.lab.u(14.0F)),
            "Del",
            true,
            () -> this.store.check2(var9.id())
         );
         var6 += var7 + this.lab.u(4.0F);
      }
   }

   public void JvQhyULV8ZCU(float var1) {
      long var2 = System.currentTimeMillis();
      float var4;
      float var5;
      if (this.pm.items != null && !this.pm.items.isEmpty()) {
         if (var2 >= this.lastPointCycle) {
            this.previewIdx = "Random".equals(this.pm.cycle)
               ? (int)(Math.random() * this.pm.items.size())
               : (this.previewIdx + 1) % this.pm.items.size();
            this.lastPointCycle = var2 + (long)(this.pm.floatValue14 * 1000.0F / Math.max(0.1F, this.pm.floatValue22));
         }

         CoQ8qNdGxiR0ZEJf var7 = this.pm.items.get(MathHelper.clamp(this.previewIdx, 0, this.pm.items.size() - 1));
         var4 = this.modelOx + var7.floatValue * this.modelW;
         var5 = this.modelOy - var7.floatValue2 * this.modelH;
      } else {
         float[] var6 = dISktrB0tX3pazQse.toScreen(this.modelOx, this.modelOy, this.modelW, this.modelH, 0.0F, 0.5625F);
         var4 = var6[0];
         var5 = var6[1];
      }

      float var8 = MathHelper.clamp(var1 * 12.0F, 0.05F, 1.0F);
      if (this.crossX == 0.0F && this.crossY == 0.0F) {
         this.crossX = var4;
         this.crossY = var5;
      } else {
         this.crossX = this.crossX + (var4 - this.crossX) * var8;
         this.crossY = this.crossY + (var5 - this.crossY) * var8;
      }
   }

   public void TpIgQAZPWAi3(AukJVzmHeQugc0We8 var1, int var2, float var3) {
      GuiRenderUtil.outline(var1.x(), var1.y(), var1.w, var1.h, var3, Math.max(1.0F, this.lab.s), var2);
   }

   public void close() {
      this.closing = true;
   }

   public void XOxiqL(float var1, float var2, float var3, float var4, float var5) {
      float var6 = (var3 - this.lab.u(8.0F)) * 0.5F;
      float var7 = this.lab.u(26.0F);
      float var8 = var2;
      this.WmaBDvvOt(
         var1, var8, var6, "Yaw мин", 0.0F, 180.0F, true, () -> this.pm.floatValue, var1x -> this.pm.floatValue = var1x
      );
      var8 += var7;
      this.WmaBDvvOt(
         var1,
         var8,
         var6,
         "Yaw макс",
         0.0F,
         180.0F,
         true,
         () -> this.pm.floatValue2,
         var1x -> this.pm.floatValue2 = var1x
      );
      var8 += var7;
      this.WmaBDvvOt(
         var1,
         var8,
         var6,
         "Pitch мин",
         0.0F,
         120.0F,
         true,
         () -> this.pm.floatValue3,
         var1x -> this.pm.floatValue3 = var1x
      );
      var8 += var7;
      this.WmaBDvvOt(
         var1,
         var8,
         var6,
         "Pitch макс",
         0.0F,
         120.0F,
         true,
         () -> this.pm.floatValue4,
         var1x -> this.pm.floatValue4 = var1x
      );
      var8 += var7;
      this.WmaBDvvOt(
         var1,
         var8,
         var6,
         "Удар Yaw",
         0.0F,
         240.0F,
         true,
         () -> this.pm.floatValue5,
         var1x -> this.pm.floatValue5 = var1x
      );
      var8 += var7;
      this.WmaBDvvOt(
         var1,
         var8,
         var6,
         "Удар Pitch",
         0.0F,
         240.0F,
         true,
         () -> this.pm.floatValue6,
         var1x -> this.pm.floatValue6 = var1x
      );
      var8 += var7;
      if (var8 < var2 + var4 - var7) {
         this.WmaBDvvOt(
            var1,
            var8,
            var6,
            "Рандом Y",
            0.0F,
            20.0F,
            false,
            () -> this.pm.floatValue7,
            var1x -> this.pm.floatValue7 = var1x
         );
         var8 += var7;
      }

      if (var8 < var2 + var4 - var7) {
         this.WmaBDvvOt(
            var1,
            var8,
            var6,
            "Рандом P",
            0.0F,
            20.0F,
            false,
            () -> this.pm.floatValue8,
            var1x -> this.pm.floatValue8 = var1x
         );
      }

      float var9 = var1 + var6 + this.lab.u(8.0F);
      float var10 = var2;
      this.WmaBDvvOt(
         var9, var10, var6, "Осц. X", 0.0F, 1.0F, false, () -> this.pm.floatValue9, var1x -> this.pm.floatValue9 = var1x
      );
      var10 += var7;
      this.WmaBDvvOt(
         var9, var10, var6, "Осц. Y", 0.0F, 1.0F, false, () -> this.pm.floatValue10, var1x -> this.pm.floatValue10 = var1x
      );
      var10 += var7;
      this.WmaBDvvOt(
         var9,
         var10,
         var6,
         "Частота",
         0.2F,
         3.0F,
         false,
         () -> this.pm.floatValue11,
         var1x -> this.pm.floatValue11 = var1x
      );
      var10 += var7;
      this.WmaBDvvOt(
         var9,
         var10,
         var6,
         "Бок. точка",
         0.0F,
         0.6F,
         false,
         () -> this.pm.floatValue12,
         var1x -> this.pm.floatValue12 = var1x
      );
      var10 += var7;
      this.WmaBDvvOt(
         var9,
         var10,
         var6,
         "Возврат",
         5.0F,
         120.0F,
         true,
         () -> this.pm.floatValue13,
         var1x -> this.pm.floatValue13 = var1x
      );
      var10 += var7;
      this.WmaBDvvOt(
         var9,
         var10,
         var6,
         "Смена тчк",
         0.1F,
         3.0F,
         false,
         () -> this.pm.floatValue14,
         var1x -> this.pm.floatValue14 = var1x
      );
      var10 += var7;
      if (var10 < var2 + var4 - this.lab.u(20.0F)) {
         this.NaQIwdZBkS(var9, var10, var6, "Цикл", Nxht0batnPKC.CYCLE, () -> this.pm.cycle, var1x -> this.pm.cycle = var1x);
         var10 += this.lab.u(20.0F);
      }

      if (var10 < var2 + var4 - this.lab.u(18.0F)) {
         this.ai5QWghTX(var9, var10, var6, "Голова", () -> this.pm.flag, var1x -> this.pm.flag = var1x);
      }
   }

   public int sSFsQrZnk2(float var1, float var2) {
      if (this.pm.items == null) {
         return -1;
      }

      for (int var3 = this.pm.items.size() - 1; var3 >= 0; var3--) {
         CoQ8qNdGxiR0ZEJf var4 = this.pm.items.get(var3);
         float var5 = this.modelOx + var4.floatValue * this.modelW;
         float var6 = this.modelOy - var4.floatValue2 * this.modelH;
         if (Math.hypot(var1 - var5, var2 - var6) <= 8.0 * this.lab.s) {
            return var3;
         }
      }

      return -1;
   }

   public static float SlZ0xLn(String var0, float var1) {
      return GuiRenderUtil.textWidth(FontFamily.BOLD, var0, var1);
   }

   public void ai5QWghTX(float var1, float var2, float var3, String var4, PoBJWYkHOMaEYFRTxE var5, dmA8NC4CUIc var6) {
      KZGtUdOkxcv(var4, var1, var2 + this.lab.u(2.0F), 8.0F * this.lab.s, EBKLWdTKrsv(190, 198, 214, 220));
      AukJVzmHeQugc0We8 var7 = new AukJVzmHeQugc0We8(var1 + var3 - this.lab.u(52.0F), var2, this.lab.u(52.0F), this.lab.u(15.0F));
      boolean var8 = var5.get();
      this.ifOqbAuC(var7, var8 ? this.lab.accent(210) : EBKLWdTKrsv(255, 255, 255, 14), 4.0F * this.lab.s);
      Ep0v1SBPpm(var8 ? "ON" : "OFF", var7, 8.0F * this.lab.s, EBKLWdTKrsv(235, 240, 250, 235));
      this.buttons.add(new UURcGfhoKyG7(var7, () -> {
         var6.set(!var5.get());
         Nxht0batnPKC.invoke10();
      }));
   }

   public void NaQIwdZBkS(float var1, float var2, float var3, String var4, String[] var5, LFHfC39YBcRzKtFNJB var6, S7jgiwBY2dSbYDCKq var7) {
      KZGtUdOkxcv(var4, var1, var2 + this.lab.u(2.0F), 8.0F * this.lab.s, EBKLWdTKrsv(190, 198, 214, 220));
      AukJVzmHeQugc0We8 var8 = new AukJVzmHeQugc0We8(var1 + var3 - this.lab.u(90.0F), var2, this.lab.u(90.0F), this.lab.u(15.0F));
      this.ifOqbAuC(var8, EBKLWdTKrsv(255, 255, 255, var8.contains(this.lab.mouseX, this.lab.mouseY) ? 28 : 14), 4.0F * this.lab.s);
      Ep0v1SBPpm(var6.get(), var8, 8.0F * this.lab.s, EBKLWdTKrsv(235, 240, 250, 235));
      this.cycles.add(new UCCVnajoTHfISf(var8, var5, var6, var7));
   }

   public void Gv0twfCAp(AukJVzmHeQugc0We8 var1, String var2, boolean var3, Runnable var4) {
      boolean var5 = var1.contains(this.lab.mouseX, this.lab.mouseY);
      int var6 = var3 ? (var5 ? EBKLWdTKrsv(230, 78, 90, 220) : EBKLWdTKrsv(140, 48, 56, 160)) : (var5 ? this.lab.accent(200) : EBKLWdTKrsv(255, 255, 255, 16));
      this.ifOqbAuC(var1, var6, 4.0F * this.lab.s);
      Ep0v1SBPpm(var2, var1, 8.0F * this.lab.s, EBKLWdTKrsv(238, 242, 250, 240));
      this.buttons.add(new UURcGfhoKyG7(var1, () -> {
         var4.run();
         Nxht0batnPKC.invoke10();
      }));
   }
}
