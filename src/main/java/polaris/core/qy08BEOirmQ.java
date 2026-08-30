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


import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;

@VaQXV
@dtp3NYrM8Z
@nGBvL
public abstract class qy08BEOirmQ implements sYwjxOjZLwaMMcz9 {
   public static final float ROW_APPEAR = 0.36F;
   public static final float ROW_SLIDE_IN = 16.0F;
   public static final float CORNER_SMALL = 3.0F;
   public static final float ROW_SPAWN_Y = 12.0F;
   public static final float CORNER_TINY = 2.0F;
   public static final int BAR_BG = ColorUtil.rgba(45, 45, 45, 255);
   public static final int MUTED_COLOR = ColorUtil.rgba(155, 155, 155, 215);
   public static final int BG_SECONDARY = ColorUtil.rgba(6, 6, 9, 245);
   public static final FontFamily TITLE_FONT = FontFamily.BOLD;
   public static final float ROW_LEAVE = 0.28F;
   public final vCSHtlC24eI7J drag;
   public static final int BORDER_COLOR = ColorUtil.rgba(40, 40, 48, 220);
   public static final int TEXT_SECONDARY = ColorUtil.rgba(155, 155, 155, 255);
   public final String elementName;
   public float animatedHeight;
   public static final float CORNER_MEDIUM = 5.0F;
   public boolean enabled;
   public static final float ROW_MOVE = 0.32F;
   public static final float OUTLINE_THICKNESS = 0.5F;
   public static final float ROW_SLIDE_OUT = 10.0F;
   public static final FontFamily TEXT_FONT = FontFamily.BOLD;
   public static final int TEXT_TERTIARY = ColorUtil.rgba(165, 165, 165, 255);
   public final MinecraftClient mc = MinecraftClient.getInstance();
   public static final float CONTENT_ANIM = 0.24F;
   public float animatedWidth;
   public final zxqxHGXdTV contentAnimation;
   public long lastFrameMs = System.currentTimeMillis();
   private static final String[] ASCII_CHARS = new String[128];
   public static final int TEXT_COLOR = ColorUtil.rgba(255, 255, 255, 255);
   public static final int BG_PRIMARY = ColorUtil.rgba(6, 6, 9, 245);
   public static final float CORNER_LARGE = 8.0F;

   static {
      for (int var0 = 0; var0 < ASCII_CHARS.length; var0++) {
         ASCII_CHARS[var0] = Character.toString((char)var0);
      }
   }

   public qy08BEOirmQ(String var1, String var2, float var3, float var4, float var5, float var6) {
      this.contentAnimation = new zxqxHGXdTV();
      this.enabled = true;
      this.elementName = var2;
      this.drag = NWjyHf4OjQs.getInstance().register("hud." + var1, var2, var3, var4).minimumSize(12.0F, 12.0F);
      this.animatedWidth = var5;
      this.animatedHeight = var6;
   }

   public static void drawPanel(float var0, float var1, float var2, float var3, int var4, float var5) {
      drawBackground(var0, var1, var2, var3, var4, var5);
      drawShine(var0, var1, var2, var3, var5, Math.max(0, Math.min(255, var4)) / 255.0F);
      drawOutline(var0, var1, var2, var3, 0.5F, var4, var5);
   }

   public String trimToWidth(String var1, FontFamily var2, float var3, float var4) {
      if (var1 == null) {
         return "";
      }

      if (GuiRenderUtil.textWidth(var2, var1, var3) <= var4) {
         return var1;
      }

      String var5 = "..";
      if (GuiRenderUtil.textWidth(var2, var5, var3) > var4) {
         return var5;
      }

      int var6 = 0;
      int var7 = var1.length();
      int var8 = 0;

      while (var6 <= var7) {
         int var9 = var6 + var7 >>> 1;
         String var10 = var1.substring(0, var9) + var5;
         if (GuiRenderUtil.textWidth(var2, var10, var3) <= var4) {
            var8 = var9;
            var6 = var9 + 1;
         } else {
            var7 = var9 - 1;
         }
      }

      return var8 <= 0 ? var5 : var1.substring(0, var8) + var5;
   }

   public static void drawShine(float var0, float var1, float var2, float var3, float var4, float var5) {
      if (!(var5 <= 0.01F) && !(var2 <= 1.0F) && !(var3 <= 1.0F)) {
         if (HudModule.isShineEnabled()) {
            float var6 = HudModule.themeShineIntensity();
            if (!(var6 <= 0.001F)) {
               long var7 = 3600L;
               float var9 = (float)(System.currentTimeMillis() % var7) / (float)var7;
               float var10 = cQUvqbA(var4);
               GuiRenderUtil.shine(var0, var1, var2, var3, var10, 1.2F, var9, -1.0F, -1.0F, 0.32F, var5 * var6, -1);
            }
         }
      }
   }

   public void contentVisible(boolean var1) {
      this.drag.visible(this.enabled && var1);
   }

   public float cTwMgN() {
      long var1 = System.currentTimeMillis();
      float var3 = Math.min(0.1F, Math.max(0.0F, (float)(var1 - this.lastFrameMs) / 1000.0F));
      this.lastFrameMs = var1;
      return var3;
   }

   public static float cQUvqbA(float var0) {
      float var1 = HQYMOA2zFW.current().hudRounding;
      return var1 <= 0.0F ? var0 : var1;
   }

   public static float clamp(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public static void drawIosIndicator(float var0, float var1, float var2, float var3, int var4) {
      float var5 = Math.min(40.0F, var2 * 0.32F);
      float var6 = 2.2F;
      float var7 = var0 + (var2 - var5) / 2.0F;
      float var8 = var1 + var3 - var6 - 1.5F;
      int var9 = HQYMOA2zFW.current().accentWithAlpha(Math.max(0, Math.min(255, var4)));
      GuiRenderUtil.rect(var7, var8, var5, var6, var6 / 2.0F, var9);
   }

   public void setHudVisible(boolean var1) {
      this.enabled = var1;
      this.drag.visible(var1);
   }

   public static void drawPanelHeader(float var0, float var1, float var2, String var3, String var4, int var5) {
      float var6 = 8.0F;
      float var7 = 8.0F;
      float var8 = 8.0F;
      float var9 = 20.0F;
      float var10 = var1 + 6.5F;
      GuiRenderUtil.text(TEXT_FONT, var3, var0 + var7, var10, var6, withAlpha(TEXT_COLOR, var5));
      if (var4 != null && !var4.isEmpty()) {
         float var11 = 8.5F;
         float var12 = GuiRenderUtil.textWidth(FontFamily.MAINMENUSCREEN, var4, var11);
         float var13 = var0 + var2 - var8 - var12;
         float var14 = var1 + (var9 - var11) * 0.5F + 0.4F;
         GuiRenderUtil.text(FontFamily.MAINMENUSCREEN, var4, var13, var14, var11, withAlpha(accentColor(), var5));
      }

      float var15 = var1 + var9 - 1.0F;
      float var16 = 0.7F;
      int var17 = Math.max(0, Math.min(255, Math.round(var5 * 0.14F)));
      GuiRenderUtil.rect(var0, var15, var2, var16, 0.0F, ColorUtil.rgba(255, 255, 255, var17));
   }

   public static void drawBackground(float var0, float var1, float var2, float var3, int var4, float var5) {
      int var6 = Math.max(0, Math.min(255, var4));
      HQYMOA2zFW var7 = HQYMOA2zFW.current();
      int var8 = Math.round(var6 * var7.hudOpacity);
      int var9 = var7.backgroundWithAlpha(var8);
      frjNbUbs2zkFZF.background(var0, var1, var2, var3, cQUvqbA(var5), HQYMOA2zFW.BLUR_RADIUS, 1.2F, var9);
   }

   public static String timerText(int var0) {
      if (var0 < 0) {
         return "**:**";
      }

      int var1 = Math.max(0, var0 / 20);
      int var2 = Math.min(99, var1 / 60);
      int var3 = var1 % 60;
      return twoDigits(var2) + ":" + twoDigits(var3);
   }

   public String shortBind(BGQxgKlDWAZ9mTia var1) {
      return var1 != null && var1.isBound()
         ? var1.getDisplayName()
            .replace("MOUSE ", "M")
            .replace("L SHIFT", "LSH")
            .replace("R SHIFT", "RSH")
            .replace("L CTRL", "LCT")
            .replace("R CTRL", "RCT")
            .replace("SPACE", "SPC")
         : "None";
   }

   public boolean selected() {
      return this.enabled;
   }

   public String elementName() {
      return this.elementName;
   }

   public static void drawOutline(float var0, float var1, float var2, float var3, float var4, int var5, float var6) {
      if (!HudModule.isGlassMode()) {
         int var7 = Math.max(0, Math.min(255, var5));
         float var8 = Math.max(var4, 0.0F);
         if (!(var8 <= 0.0F)) {
            int var9 = HQYMOA2zFW.current().outlineWithAlpha((int)(var7 * 0.55F));
            GuiRenderUtil.outline(var0, var1, var2, var3, cQUvqbA(var6), var8, var9);
         }
      }
   }

   public String formatDurationTicks(int var1) {
      if (var1 < 0) {
         return "inf";
      }

      int var2 = Math.max(0, var1 / 20);
      return var2 / 60 + ":" + twoDigits(var2 % 60);
   }

   public static int accentColor() {
      return HQYMOA2zFW.current().accentColor;
   }

   public void size(float var1, float var2) {
      float var3 = this.cTwMgN();
      float var4 = var1 > this.animatedWidth ? 10.0F : 8.0F;
      float var5 = var2 > this.animatedHeight ? 11.0F : 8.5F;
      this.animatedWidth = smooth(this.animatedWidth, var1, var3, var4);
      this.animatedHeight = smooth(this.animatedHeight, var2, var3, var5);
      if (Math.abs(this.animatedWidth - var1) < 0.2F) {
         this.animatedWidth = var1;
      }

      if (Math.abs(this.animatedHeight - var2) < 0.2F) {
         this.animatedHeight = var2;
      }

      this.drag.size((float)Math.ceil(this.animatedWidth), (float)Math.ceil(this.animatedHeight));
      this.drag.clamp(q2y9iFDJBK8G0EVxSF.current());
   }

   public static float rowAppearLift(float var0) {
      float var1 = Math.max(0.0F, Math.min(1.0F, var0));
      return (1.0F - var1) * 6.0F;
   }

   public static float smooth(float var0, float var1, float var2, float var3) {
      float var4 = (float)(1.0 - Math.pow(0.001, Math.max(0.0F, var2) * var3));
      return var0 + (var1 - var0) * var4;
   }

   public boolean editPreview() {
      return this.mc.currentScreen instanceof ChatScreen;
   }

   public static int withAlpha(int var0, int var1) {
      return var0 & 16777215 | Math.max(0, Math.min(255, var1)) << 24;
   }

   public float contentAlpha(boolean var1) {
      this.contentAnimation.update();
      this.contentAnimation.run(var1 ? 1.0 : 0.0, 0.24F, var1 ? iWqUxwe7xRJ2JQOd.EXPO_OUT : iWqUxwe7xRJ2JQOd.EXPO_IN, true);
      float var2 = this.contentAnimation.get();
      this.contentVisible(var1 || var2 > 0.01F || this.contentAnimation.isAlive());
      return var2;
   }

   public static String charText(char var0) {
      return var0 < ASCII_CHARS.length ? ASCII_CHARS[var0] : Character.toString(var0);
   }

   public static String twoDigits(int var0) {
      int var1 = Math.max(0, Math.min(99, var0));
      return ASCII_CHARS[48 + var1 / 10] + ASCII_CHARS[48 + var1 % 10];
   }
}
