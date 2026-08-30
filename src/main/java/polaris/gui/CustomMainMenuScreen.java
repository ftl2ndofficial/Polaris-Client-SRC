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


import com.mojang.authlib.GameProfile;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.function.Supplier;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.client.gui.Click;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.session.Session;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.entity.player.SkinTextures;

@dtp3NYrM8Z
@nGBvL
@SRt3sbY
public final class CustomMainMenuScreen extends Screen {
   public static final float BASE_BTN_GAP = 6.0F;
   public float contentY;
   public float contentX;
   public Supplier<SkinTextures> skinLookup;
   public final List<zPeyDK8WjshHM> buttons;
   public static final float BASE_BTN_R = 7.0F;
   public float lastDw;
   public float lastDh;
   public static final float BASE_PRIMARY_W = 210.0F;
   public static final float MAX_PRIMARY_FRAC = 0.28F;
   public static final float REF_W = 960.0F;
   public static final float BASE_BTN_H = 26.0F;
   public float uiScale;
   public String cachedPlayerName;
   public static final float BASE_ROW_BTN_W = 64.0F;
   public static final float REF_H = 540.0F;
   public final MinecraftClient mc = MinecraftClient.getInstance();
   public kWorMjMNhE backgroundGif;

   public CustomMainMenuScreen() {
      super(Text.literal("Main Menu"));
      this.buttons = new ArrayList<>();
      this.uiScale = 1.0F;
      this.lastDw = -1.0F;
      this.lastDh = -1.0F;
      this.cachedPlayerName = "Player";
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      float var5 = this.oO2rosroa();
      float var6 = this.Z1zuPTABcH();
      float var7 = this.ZXKbEbC(var2);
      float var8 = this.qwhdWsbR7as(var3);
      if (this.buttons.isEmpty() || Math.abs(var5 - this.lastDw) > 0.5F || Math.abs(var6 - this.lastDh) > 0.5F) {
         this.iNXxLhEFZ();
      }

      GuiRenderUtil.beginFrame(var1);
      GuiRenderUtil.rect(0.0F, 0.0F, var5, var6, 0.0F, ColorUtil.rgba(6, 8, 12, 255));
      GuiRenderUtil.image("ui/back.png", 0.0F, 0.0F, var5, var6, 0.0F, ColorUtil.rgba(255, 255, 255, 255));
      GuiRenderUtil.rect(
         0.0F,
         0.0F,
         var5 * 0.52F,
         var6,
         0.0F,
         ColorUtil.rgba(0, 0, 0, 125),
         ColorUtil.rgba(0, 0, 0, 0),
         ColorUtil.rgba(0, 0, 0, 0),
         ColorUtil.rgba(0, 0, 0, 135)
      );
      GuiRenderUtil.rect(0.0F, var6 - 64.0F * this.uiScale, var5, 64.0F * this.uiScale, 0.0F, ColorUtil.rgba(0, 0, 0, 80));
      this.imajpYviGhU();
      this.qaUQWYs9();
      this.jHAMVy(var7, var8);
      this.vXUjZkktz();
      GuiRenderUtil.flush();
   }

   public String KIVGYHDU() {
      try {
         if (this.mc.getSession() != null && this.mc.getSession().getUsername() != null && !this.mc.getSession().getUsername().isBlank()) {
            return this.mc.getSession().getUsername();
         }
      } catch (Throwable var2) {
      }

      return this.cachedPlayerName != null ? this.cachedPlayerName : "Player";
   }

   public float qwhdWsbR7as(double var1) {
      return (float)GuiRenderUtil.guiToFixed(var1);
   }

   public float Z1zuPTABcH() {
      return GuiRenderUtil.getFixedScaledHeight();
   }

   public void close() {
   }

   public void S27uPO() {
      this.cachedPlayerName = this.KIVGYHDU();

      try {
         Session var1 = this.mc.getSession();
         if (var1 == null) {
            this.skinLookup = DefaultSkinHelper::getSteve;
            return;
         }

         UUID var2 = var1.getUuidOrNull();
         String var3 = var1.getUsername() != null ? var1.getUsername() : "Player";
         GameProfile var4 = new GameProfile(var2, var3);
         this.skinLookup = this.mc.getSkinProvider().supplySkinTextures(var4, true);
      } catch (Throwable var5) {
         this.skinLookup = DefaultSkinHelper::getSteve;
      }
   }

   public void iNXxLhEFZ() {
      this.buttons.clear();
      float var1 = this.oO2rosroa();
      float var2 = this.Z1zuPTABcH();
      this.uiScale = this.gVxrnJqMMdW(var1, var2);
      this.lastDw = var1;
      this.lastDh = var2;
      float var3 = this.uiScale;
      float var4 = 26.0F * var3;
      float var5 = 6.0F * var3;
      float var6 = Math.min(210.0F * var3, var1 * 0.28F);
      var6 = Math.max(var6, 150.0F * var3);
      this.contentX = Math.max(28.0F * var3, var1 * 0.065F);
      this.contentY = var2 * 0.28F;
      float var7 = this.contentY + 66.0F * var3;
      this.buttons
         .add(
            new zPeyDK8WjshHM(
               "multi",
               "Многопользовательская игра",
               this.contentX,
               var7,
               var6,
               var4,
               true,
               true,
               false
            )
         );
      var7 += var4 + var5;
      this.buttons
         .add(
            new zPeyDK8WjshHM(
               "single", "Одиночная игра", this.contentX, var7, var6, var4, false, true, false
            )
         );
      var7 += var4 + var5;
      this.buttons
         .add(
            new zPeyDK8WjshHM(
               "account", "Сменить аккаунт", this.contentX, var7, var6, var4, false, true, true
            )
         );
      var7 += var4 + var5 + 2.0F * var3;
      float var8 = 64.0F * var3;
      float var9 = Math.max(18.0F, var4 - 2.0F * var3);
      float var10 = 5.0F * var3;
      this.buttons
         .add(new zPeyDK8WjshHM("options", "Опции", this.contentX, var7, var8 + 8.0F * var3, var9, false, false, false));
      this.buttons
         .add(
            new zPeyDK8WjshHM(
               "quit", "Выход", this.contentX + var8 + 8.0F * var3 + var10, var7, var8, var9, false, false, false
            )
         );
   }

   public void imajpYviGhU() {
      String var1 = this.KIVGYHDU();
      float var2 = this.uiScale;
      float var3 = 16.0F * var2;
      float var4 = 12.0F * var2;
      float var5 = 20.0F * var2;
      float var6 = 14.0F * var2;
      float var7 = 7.5F * var2;
      float var8 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var1, var7);
      float var9 = 7.0F * var2 + var6 + 6.0F * var2 + var8 + 10.0F * var2;
      GuiRenderUtil.rect(var3, var4, var9, var5, var5 * 0.5F, ColorUtil.rgba(0, 0, 0, 70));
      GuiRenderUtil.outline(var3, var4, var9, var5, var5 * 0.5F, 0.5F, ColorUtil.rgba(255, 255, 255, 18));
      float var10 = var3 + 3.0F * var2;
      float var11 = var4 + (var5 - var6) * 0.5F;
      this.LqxZJSD9rsV(var10, var11, var6);
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var1, var10 + var6 + 5.0F * var2, var4 + (var5 - var7) * 0.48F, var7, ColorUtil.rgba(220, 222, 230, 240));
   }

   public boolean shouldCloseOnEsc() {
      return false;
   }

   public float gVxrnJqMMdW(float var1, float var2) {
      float var3 = Math.min(var1 / 960.0F, var2 / 540.0F);
      return Math.max(0.7F, Math.min(var3, 1.2F));
   }

   public void qaUQWYs9() {
      String var1 = this.KIVGYHDU().toUpperCase(Locale.ROOT);
      float var2 = this.uiScale;
      float var3 = this.contentX;
      float var4 = this.contentY;
      GuiRenderUtil.text(FontFamily.SEMIBOLD, "ДАВНО НЕ ВИДЕЛИСЬ, " + var1 + " !", var3, var4, 6.0F * var2, ColorUtil.rgba(130, 160, 255, 210));
      var4 += 12.0F * var2;
      GuiRenderUtil.text(
         FontFamily.SEMIBOLD,
         "Приветствуем тебя в",
         var3,
         var4,
         14.5F * var2,
         ColorUtil.rgba(245, 246, 250, 255)
      );
      var4 += 17.0F * var2;
      GuiRenderUtil.text(
         FontFamily.SEMIBOLD, "Polaris Client!", var3, var4, 16.0F * var2, ColorUtil.rgba(255, 255, 255, 255)
      );
      var4 += 20.0F * var2;
      GuiRenderUtil.text(
         FontFamily.REGULARNEW,
         "Есть план или доверимся случайному направлению?",
         var3,
         var4,
         7.5F * var2,
         ColorUtil.rgba(175, 178, 188, 200)
      );
   }

   public float oO2rosroa() {
      return GuiRenderUtil.getFixedScaledWidth();
   }

   public void vXUjZkktz() {
      float var1 = this.Z1zuPTABcH();
      float var2 = this.uiScale;
      float var3 = this.contentX;
      float var4 = var1 - 52.0F * var2;
      GuiRenderUtil.rect(var3, var4, 6.0F * var2, 6.0F * var2, 3.0F * var2, ColorUtil.rgba(70, 210, 120, 255));
      GuiRenderUtil.text(
         FontFamily.SEMIBOLD,
         "ALL SYSTEMS OPERATIONAL",
         var3 + 10.0F * var2,
         var4 - 0.5F * var2,
         6.5F * var2,
         ColorUtil.rgba(90, 200, 130, 220)
      );
      var4 += 12.0F * var2;
      GuiRenderUtil.text(
         FontFamily.REGULARNEW,
         "Продукты Polaris Client не связаны с Mojang и Microsoft.",
         var3,
         var4,
         6.5F * var2,
         ColorUtil.rgba(140, 144, 155, 170)
      );
      var4 += 10.0F * var2;
      GuiRenderUtil.text(
         FontFamily.REGULARNEW,
         "Не является официальным продуктом Minecraft.",
         var3,
         var4,
         6.5F * var2,
         ColorUtil.rgba(140, 144, 155, 150)
      );
   }

   public void jHAMVy(float var1, float var2) {
      float var3 = this.uiScale;
      float var4 = 7.0F * var3;

      for (zPeyDK8WjshHM var6 : this.buttons) {
         boolean var7 = var6.contains(var1, var2);
         float var8 = var7 ? 22.0F : 18.0F;
         if (var6.primary) {
            int var9 = var7 ? ColorUtil.rgba(100, 120, 245, 95) : ColorUtil.rgba(90, 110, 230, 72);
            GuiRenderUtil.blur(var6.x, var6.y, var6.w, var6.h, var4, var8, 1.1F, var9);
            GuiRenderUtil.rect(var6.x, var6.y, var6.w, var6.h, var4, var7 ? ColorUtil.rgba(120, 140, 255, 38) : ColorUtil.rgba(100, 120, 240, 22));
            GuiRenderUtil.outline(var6.x, var6.y, var6.w, var6.h, var4, 0.65F, ColorUtil.rgba(180, 195, 255, var7 ? 90 : 55));
            float var10 = 9.0F * var3;
            GuiRenderUtil.text(
               FontFamily.SEMIBOLD, var6.label, var6.x + 12.0F * var3, var6.y + (var6.h - var10) * 0.48F, var10, ColorUtil.rgba(255, 255, 255, 255)
            );
            float var11 = 11.0F * var3;
            GuiRenderUtil.rect(
               var6.x + var6.w - 20.0F * var3, var6.y + (var6.h - var11) * 0.5F, var11, var11, 3.5F * var3, ColorUtil.rgba(255, 255, 255, 40)
            );
         } else {
            int var15 = var7 ? ColorUtil.rgba(255, 255, 255, 48) : ColorUtil.rgba(0, 0, 0, 55);
            GuiRenderUtil.blur(var6.x, var6.y, var6.w, var6.h, var4, var8, 1.1F, var15);
            GuiRenderUtil.rect(var6.x, var6.y, var6.w, var6.h, var4, var7 ? ColorUtil.rgba(255, 255, 255, 18) : ColorUtil.rgba(0, 0, 0, 28));
            GuiRenderUtil.outline(var6.x, var6.y, var6.w, var6.h, var4, 0.6F, ColorUtil.rgba(255, 255, 255, var7 ? 55 : 28));
            float var16 = (var6.wide ? 9.0F : 8.0F) * var3;
            float var17 = 12.0F * var3;
            if (var6.showHead) {
               float var12 = Math.min(14.0F * var3, var6.h - 8.0F * var3);
               float var13 = var6.x + var6.w - var12 - 8.0F * var3;
               float var14 = var6.y + (var6.h - var12) * 0.5F;
               this.LqxZJSD9rsV(var13, var14, var12);
            }

            float var18 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var6.label, var16);
            float var19 = var6.wide ? var6.x + (var6.w - var18) * 0.5F : var6.x + 24.0F;
            GuiRenderUtil.text(FontFamily.SEMIBOLD, var6.label, var19, var6.y + (var6.h - var16) * 0.48F, var16, ColorUtil.rgba(235, 237, 242, 245));
         }
      }
   }

   public float ZXKbEbC(double var1) {
      return (float)GuiRenderUtil.guiToFixed(var1);
   }

   public boolean shouldPause() {
      return false;
   }

   public void LqxZJSD9rsV(float var1, float var2, float var3) {
      float var4 = Math.max(2.5F, var3 * 0.22F);

      try {
         if (this.mc.player != null) {
            String var10 = this.mc.player.getSkin().body().texturePath().toString();
            this.m2jkZXnRKU(var10, var1, var2, var3, var4);
            return;
         }

         if (this.skinLookup == null) {
            this.S27uPO();
         }

         if (this.skinLookup != null) {
            SkinTextures var5 = this.skinLookup.get();
            if (var5 != null && var5.body() != null) {
               Identifier var6 = var5.body().texturePath();
               if (var6 != null) {
                  this.m2jkZXnRKU(var6.toString(), var1, var2, var3, var4);
                  return;
               }
            }
         }

         try {
            UUID var9 = this.mc.getSession() != null ? this.mc.getSession().getUuidOrNull() : null;
            SkinTextures var11 = var9 != null ? DefaultSkinHelper.getSkinTextures(var9) : DefaultSkinHelper.getSteve();
            if (var11 != null && var11.body() != null) {
               this.m2jkZXnRKU(var11.body().texturePath().toString(), var1, var2, var3, var4);
               return;
            }
         } catch (Throwable var7) {
         }
      } catch (Throwable var8) {
      }

      GuiRenderUtil.rect(var1, var2, var3, var3, var4, ColorUtil.rgba(50, 54, 64, 230));
   }

   public void removed() {
      super.removed();
   }

   public void m2jkZXnRKU(String var1, float var2, float var3, float var4, float var5) {
      int var6 = ColorUtil.rgba(255, 255, 255, 255);
      GuiRenderUtil.imageUvNearest(var1, var2, var3, var4, var4, var5, 0.8F, 0.125F, 0.125F, 0.25F, 0.25F, var6);
      GuiRenderUtil.imageUvNearest(var1, var2, var3, var4, var4, var5, 0.8F, 0.625F, 0.125F, 0.75F, 0.25F, var6);
   }

   public void yTZv9s(String var1) {
      switch (var1) {
         case "multi":
            this.mc.setScreen(new MultiplayerScreen(this));
            break;
         case "single":
            this.mc.setScreen(new SelectWorldScreen(this));
            break;
         case "options":
            this.mc.setScreen(new OptionsScreen(this, this.mc.options));
            break;
         case "account":
            this.BTeRAcZVj();
            break;
         case "quit":
            this.mc.scheduleStop();
      }
   }

   public void BTeRAcZVj() {
      pjJoSwekBRSlk var1 = new pjJoSwekBRSlk(this);
      var1.openPage(VQqTBtrwqhLuwJ7nGK.ACCOUNTS);
      this.mc.setScreen(var1);
   }

   public void init() {
      super.init();
      this.backgroundGif = kki8Ea4kipwyorrJYV.background();
      if (this.backgroundGif != null && !this.backgroundGif.isReady() && !this.backgroundGif.isFailed()) {
         this.backgroundGif.ensureLoaded();
      }

      this.S27uPO();
      this.iNXxLhEFZ();
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      if (var1.button() != 0) {
         return super.mouseClicked(var1, var2);
      }

      float var3 = this.ZXKbEbC(var1.x());
      float var4 = this.qwhdWsbR7as(var1.y());

      for (zPeyDK8WjshHM var6 : this.buttons) {
         if (var6.contains(var3, var4)) {
            this.yTZv9s(var6.id);
            return true;
         }
      }

      return super.mouseClicked(var1, var2);
   }
}
