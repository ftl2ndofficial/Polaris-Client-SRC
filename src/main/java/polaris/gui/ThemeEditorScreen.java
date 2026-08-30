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


import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;

@esYAbDw
@Ml5nP
@nGBvL
@dtp3NYrM8Z
public final class ThemeEditorScreen extends Screen {
   public static final int TEXT = ColorUtil.rgba(235, 237, 242, 255);
   public final QOIWdmvtIXpo bgAnim = new QOIWdmvtIXpo().duration(700).ease(GFy3RtFPl30.BOTH_SINE);
   public boolean hello;
   public final Q9xfDICleFJKEJ8 assetsLoader;
   public static final int FIRST = ColorUtil.rgba(14, 17, 21, 255);
   public static boolean LOADED;
   public static final int SECOND = ColorUtil.rgba(24, 28, 36, 255);
   public boolean finishHold;
   public static final int THIRD = ColorUtil.rgba(90, 110, 160, 255);
   public static boolean FINISH;
   public float spinTicks;
   public boolean start;
   public final QOIWdmvtIXpo showingAnim;
   public static final int TEXT_SECOND = ColorUtil.rgba(140, 146, 160, 255);
   public final QOIWdmvtIXpo showBgAnim = new QOIWdmvtIXpo().duration(650).ease(GFy3RtFPl30.BOTH_SINE);
   public long finishAtMs;
   public final QOIWdmvtIXpo logoAnim;
   public static boolean COMPLETED;
   public final I7jGdaws0tqqV yAnim;

   public ThemeEditorScreen() {
      super(Text.literal("Загрузка"));
      this.showingAnim = new QOIWdmvtIXpo().duration(420).ease(GFy3RtFPl30.OUT_CIRC);
      this.logoAnim = new QOIWdmvtIXpo().duration(420).ease(GFy3RtFPl30.OUT_CIRC);
      this.assetsLoader = new Q9xfDICleFJKEJ8();
      this.yAnim = new I7jGdaws0tqqV();
      FINISH = false;
      LgsA1fQPhxcXOUUWR.resetAll();
   }

   public void tick() {
      super.tick();
      this.spinTicks++;
      if (this.start && !this.assetsLoader.isFinished()) {
         this.assetsLoader.tick();
      }
   }

   public void close() {
   }

   public void bqtNc8(float var1, float var2, float var3) {
      float var4 = Math.max(1.0F, var1 / 15.0F);
      int var5 = ColorUtil.withAlpha(THIRD, Math.round(255.0F * var3));

      for (float var6 = 0.0F; var6 < var1; var6 += var4) {
         GuiRenderUtil.rect(var6, 0.0F, 1.0F, var2, 0.0F, var5);
      }

      for (float var7 = 0.0F; var7 < var2; var7 += var4) {
         GuiRenderUtil.rect(0.0F, var7, var1, 1.0F, 0.0F, var5);
      }
   }

   public void init() {
      super.init();
      LOADED = true;
   }

   public static float yAvDSWdvA(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      float var5 = GuiRenderUtil.getFixedScaledWidth();
      float var6 = GuiRenderUtil.getFixedScaledHeight();
      boolean var7 = false;
      if (FINISH) {
         if (!this.finishHold) {
            this.finishHold = true;
            this.finishAtMs = System.currentTimeMillis();
         }

         var7 = System.currentTimeMillis() - this.finishAtMs > 650L;
      }

      this.bgAnim.setForward(!var7);
      this.showBgAnim.setForward(this.bgAnim.get() > 0.7F && !var7);
      this.showingAnim.setForward(this.showBgAnim.isForward() && this.showBgAnim.get() > 0.8F && !var7);
      this.logoAnim.setForward(this.showingAnim.finished() && !var7);
      if (this.start && !this.assetsLoader.isFinished()) {
         this.assetsLoader.tick();
      }

      GuiRenderUtil.beginFrame(var1);
      float var8 = this.bgAnim.get();
      GuiRenderUtil.rect(0.0F, 0.0F, var5, var6, 0.0F, ColorUtil.withAlpha(FIRST, Math.round(255.0F * Math.max(var8, FINISH ? var8 : 1.0F))));
      if (var8 > 0.7F) {
         if (!this.start && this.logoAnim.finished()) {
            this.assetsLoader.start();
            this.start = true;
         }

         int var9 = 0;

         for (LgsA1fQPhxcXOUUWR var13 : LgsA1fQPhxcXOUUWR.values()) {
            if (var13 == LgsA1fQPhxcXOUUWR.current && LgsA1fQPhxcXOUUWR.afterReady.finished(300.0)) {
               this.yAnim.animateTo(var9 * 60.0F);
            }

            var9++;
         }

         this.yAnim.update();
         float var31 = this.yAnim.get();
         float var32 = this.logoAnim.get();
         float var33 = yAvDSWdvA(-LgsA1fQPhxcXOUUWR.values().length * 50.0F - 20.0F, var6 / 2.0F, var32);
         float var34 = var5 / 2.0F - var5 / 7.0F;
         float var14 = var34;
         float var15 = var34 + 18.0F;
         float var16 = 13.5F;
         float var17 = 9.5F;

         for (LgsA1fQPhxcXOUUWR var21 : LgsA1fQPhxcXOUUWR.values()) {
            float var22 = var21.getActiveAnim().get();
            float var23 = var21.getReadyAnim().get();
            float var24 = var33 - var31;
            KyeZXdL(var21.getTitle(), var15, var24, var16, ColorUtil.withAlpha(TEXT, Math.round(255.0F * var32)));
            String var25 = var21.getStage();
            if (var25 != null && !var25.isEmpty()) {
               KyeZXdL(var25, var15, var24 + 12.0F, var17, ColorUtil.withAlpha(TEXT_SECOND, Math.round(255.0F * var32 * var22)));
            }

            float var26 = var24 + 1.0F;
            float var27 = var32 * (1.0F - var22);
            if (var27 > 0.02F) {
               GuiRenderUtil.rect(var14 + 2.0F, var26 + 2.0F, 10.0F, 10.0F, 5.0F, ColorUtil.withAlpha(SECOND, Math.round(255.0F * var27)));
            }

            float var28 = var32 * var22 * (1.0F - var23);
            if (var28 > 0.02F) {
               this.msNdWXWzPk0(var14, var26 - 1.0F, var28);
            }

            float var29 = var32 * var23;
            if (var29 > 0.02F) {
               this.DYnPqdx(var14, var26 - 1.0F, var29);
            }

            var33 += 30.0F + 30.0F * var22;
         }

         int var35 = ColorUtil.withAlpha(FIRST, Math.round(255.0F * var32));
         int var36 = ColorUtil.withAlpha(FIRST, 0);
         float var37 = var6 / 4.0F;
         GuiRenderUtil.rect(0.0F, 0.0F, var5, var37, 0.0F, var35);
         GuiRenderUtil.rect(0.0F, var6 - var37, var5, var37, 0.0F, var35);
         GuiRenderUtil.rect(0.0F, var37 - 1.0F, var5, var37, 0.0F, var35, var35, var36, var36);
         GuiRenderUtil.rect(0.0F, var6 / 2.0F + 1.0F, var5, var37, 0.0F, var36, var36, var35, var35);
         this.bqtNc8(var5, var6, var8 * 0.1F);
      }

      GuiRenderUtil.flush();
      if (this.bgAnim.finished(false)) {
         if (!this.hello) {
            this.hello = true;
            COMPLETED = true;
         }

         MinecraftClient var30 = MinecraftClient.getInstance();
         if (var30 != null) {
            var30.setScreen(new CustomMainMenuScreen());
         }
      }
   }

   public static void KyeZXdL(String var0, float var1, float var2, float var3, int var4) {
      GuiRenderUtil.text("semibold", var0, var1, var2, var3, var4);
   }

   public void DYnPqdx(float var1, float var2, float var3) {
      float var4 = var1 + 3.0F;
      float var5 = var2 + 3.0F;
      GuiRenderUtil.rect(var4, var5, 9.0F, 9.0F, 4.5F, ColorUtil.rgba(0, 200, 90, Math.round(255.0F * var3)));
      GuiRenderUtil.rect(var4 + 1.6F, var5 + 4.2F, 2.6F, 1.3F, 0.6F, ColorUtil.rgba(255, 255, 255, Math.round(255.0F * var3)));
      GuiRenderUtil.rect(var4 + 3.2F, var5 + 2.2F, 1.3F, 4.2F, 0.6F, ColorUtil.rgba(255, 255, 255, Math.round(255.0F * var3)));
   }

   public void msNdWXWzPk0(float var1, float var2, float var3) {
      float var4 = 9.0F;
      float var5 = var1 + 3.0F;
      float var6 = var2 + 3.5F;
      float var7 = 1.4F;
      float var8 = this.spinTicks * 8.0F % 360.0F;
      GuiRenderUtil.arc(var5, var6, var4, var7, 360.0F, 0.0F, ColorUtil.rgba(220, 220, 220, Math.round(255.0F * var3 * 0.3F)));
      GuiRenderUtil.arc(var5, var6, var4, var7, 110.0F, var8, ColorUtil.rgba(255, 255, 255, Math.round(255.0F * var3)));
   }

   public boolean shouldCloseOnEsc() {
      return false;
   }
}
