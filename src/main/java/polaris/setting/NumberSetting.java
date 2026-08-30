package polaris.setting;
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


@SRt3sbY
@Ml5nP
@esYAbDw
public abstract class NumberSetting<T extends Setting<?>> {
   public static boolean suppressVisibilityAnim = false;
   public boolean wasHovered;
   public static final float SETTING_ROW_PAD = 2.5F;
   public static final float MARQUEE_SPEED_PX_PER_SEC = 28.0F;
   public float width;
   public final jodMFxaV2CR visibilityAnim;
   public boolean visibilityInit;
   public static final float MARQUEE_GAP = 24.0F;
   public static final long MARQUEE_PAUSE_MS = 3000L;
   public long hoverStartTime;
   public static final float SETTING_ICON_GAP = 3.0F;
   public static final String ICON_STRING = "S";
   public static final String ICON_BOOLEAN = "Z";
   public static final float BIND_ICON_SIZE = 7.0F;
   public static float layoutScale = 1.0F;
   public static NumberSetting<?> listeningBooleanComp = null;
   public static final float SETTING_ICON_SIZE = 8.0F;
   public static int themeAccent = -8866561;
   public static final String ICON_COLOR = "R";
   public final jodMFxaV2CR hoverAnimation = new jodMFxaV2CR(150L);
   public static final String ICON_MODE = "b";
   public static int suppressFramesRemaining = 0;
   public static NumberSetting<?> listeningBindComp = null;
   public static final String ICON_NUMBER = "H";
   public static final String ICON_MULTI = "I";
   public static final String ICON_BIND = "a";
   public float height;
   public static final String ICON_BUTTON = "U";
   public boolean lastVisible;
   public final T setting;

   public NumberSetting(T var1, float var2) {
      this.visibilityAnim = new jodMFxaV2CR(300L);
      this.lastVisible = true;
      this.visibilityInit = false;
      this.hoverStartTime = 0L;
      this.wasHovered = false;
      this.setting = (T)var1;
      this.width = var2;
      this.height = 16.0F;
   }

   public float contentX(float var1) {
      return var1 + this.rowPad() + this.iconSize() + this.iconGap();
   }

   public void drawSettingIcon(String var1, float var2, float var3, float var4, int var5, float var6) {
      this.drawSettingIcon(var1, var2, var3, var4, var5, var6, FontFamily.MAINMENUSCREEN);
   }

   public static float textWidth(FontFamily var0, String var1, float var2) {
      return GuiRenderUtil.textWidth(var0, var1, var2);
   }

   public void updateHoverState(boolean var1) {
      if (var1) {
         this.hoverAnimation.show();
         if (!this.wasHovered) {
            this.wasHovered = true;
            this.hoverStartTime = System.currentTimeMillis();
         }
      } else {
         this.hoverAnimation.hide();
         this.wasHovered = false;
      }
   }

   public static float drawKeycap(String var0, float var1, float var2, int var3, boolean var4, boolean var5) {
      String var6;
      if (var5) {
         var6 = "...";
      } else if (var0 != null
         && !var0.isEmpty()
         && !var0.equalsIgnoreCase("NONE")
         && !var0.equalsIgnoreCase("None")) {
         var6 = var0;
      } else {
         var6 = "—";
      }

      float var7 = sc(8.0F);
      float var8 = sc(5.0F);
      float var9 = sc(14.0F);
      float var10 = textWidth(FontFamily.INTER_SEMI, var6, var7);
      float var11 = Math.max(var9, var10 + var8 * 2.0F);
      float var12 = var1 - var11;
      float var13 = var2 - var9 * 0.5F;
      float var14 = sc(3.5F);
      boolean var15 = var6.equals("—");
      int var16;
      if (var5) {
         var16 = themeAccent(Math.round(var3 * 0.88F));
      } else if (var4) {
         var16 = themeAccent(Math.round(var3 * 0.5F));
      } else {
         var16 = rgba(255, 255, 255, Math.round(var3 * 0.08F));
      }

      GuiRenderUtil.rect(var12, var13, var11, var9, var14, var16);
      int var17 = var5 ? rgba(255, 255, 255, Math.round(var3 * 0.55F)) : rgba(255, 255, 255, Math.round(var3 * (var15 ? 0.28F : 0.22F)));
      GuiRenderUtil.outline(var12, var13, var11, var9, var14, 1.0F, var17);
      int var18;
      if (var5 || var4) {
         var18 = rgba(255, 255, 255, var3);
      } else if (var15) {
         var18 = withAlpha(-8749432, var3);
      } else {
         var18 = withAlpha(-3091750, var3);
      }

      GuiRenderUtil.text(FontFamily.INTER_SEMI, var6, var12 + (var11 - var10) * 0.5F, var13 + (var9 - var7) * 0.5F, var7, var18);
      return var11;
   }

   public float rowPad() {
      return sc(2.5F);
   }

   public static void drawClippedText(FontFamily var0, String var1, float var2, float var3, float var4, float var5, int var6) {
      if (var1 != null && !var1.isEmpty() && !(var4 <= 2.0F)) {
         float var7 = textWidth(var0, var1, var5);
         if (var7 <= var4) {
            GuiRenderUtil.text(var0, var1, var2, var3, var5, var6);
         } else {
            String var8 = "…";
            float var9 = textWidth(var0, var8, var5);
            if (!(var9 >= var4)) {
               String var10 = var1;

               while (var10.length() > 1 && textWidth(var0, var10, var5) + var9 > var4) {
                  var10 = var10.substring(0, var10.length() - 1);
               }

               GuiRenderUtil.text(var0, var10 + var8, var2, var3, var5, var6);
            }
         }
      }
   }

   public boolean hovered(float var1, float var2, int var3, int var4) {
      return var3 >= var1 && var3 <= var1 + this.width && var4 >= var2 && var4 <= var2 + this.height;
   }

   public static int withAlpha(int var0, int var1) {
      return ColorUtil.withAlpha(var0, var1);
   }

   public float getWidth() {
      return this.width;
   }

   public void drawSettingIcon(String var1, float var2, float var3, float var4, int var5) {
      this.drawSettingIcon(var1, var2, var3, var4, var5, this.iconSize());
   }

   public static void tickSuppressVisibility() {
      if (suppressFramesRemaining > 0) {
         suppressFramesRemaining--;
         if (suppressFramesRemaining <= 0) {
            suppressVisibilityAnim = false;
         }
      }
   }

   public float iconSize() {
      return sc(8.0F);
   }

   public float bindIconSize() {
      return sc(7.0F);
   }

   public static void drawCheckMark(float var0, float var1, float var2, float var3, int var4) {
      float var5 = Math.min(var2, var3);
      if (!(var5 < 4.0F)) {
         float var6 = var0 + var2 * 0.22F;
         float var7 = var1 + var3 * 0.52F;
         float var8 = var0 + var2 * 0.42F;
         float var9 = var1 + var3 * 0.7F;
         float var10 = var0 + var2 * 0.78F;
         float var11 = var1 + var3 * 0.3F;
         float var12 = Math.max(1.35F, var5 * 0.16F);
         ftGlxlTdr(var6, var7, var8, var9, var12, var4);
         ftGlxlTdr(var8, var9, var10, var11, var12, var4);
      }
   }

   public static NumberSetting<?> create(Setting<?> var0, float var1) {
      return switch (var0.getType()) {
         case BOOLEAN -> new MqTBtN6kLVX1FteQc((ModeSetting)var0, var1);
         case NUMBER -> new XLQDhXEGACAsnAK3z((StringSetting)var0, var1);
         case MODE -> new GknWAoGgVu((KeybindSetting)var0, var1);
         case MULTI_MODE -> new mO4SWtZjUmlqUK((BooleanSetting)var0, var1);
         case BIND -> new PmeUOlrXFefLfhI((BindSetting)var0, var1);
         case STRING -> new OjIZgjhZCIC((GroupSetting)var0, var1);
         case COLOR -> new ntMAruAUkOyTmO((ListSetting)var0, var1);
         case BUTTON -> new rRsdrpHr1uSo((ColorSetting)var0, var1);
      };
   }

   public void drawSettingIcon(String var1, float var2, float var3, float var4, int var5, float var6, FontFamily var7) {
      float var8 = var3 + (var4 - var6) * 0.5F + sc(1.0F);
      int var9 = withAlpha(-7696744, var5);
      GuiRenderUtil.text(var7, var1, var2 + this.rowPad(), var8, var6, var9);
   }

   public static int rgba(int var0, int var1, int var2, int var3) {
      return ColorUtil.rgba(var0, var1, var2, var3);
   }

   public static void requestSuppressVisibility(int var0) {
      suppressFramesRemaining = Math.max(suppressFramesRemaining, var0);
      suppressVisibilityAnim = true;
   }

   public float iconGap() {
      return sc(3.0F);
   }

   public abstract void mouseClicked(double var1, double var3, int var5, float var6, float var7);

   public static void setLayoutScale(float var0) {
      if (Float.isFinite(var0) && !(var0 <= 0.0F)) {
         layoutScale = Math.max(0.5F, Math.min(2.0F, var0));
      } else {
         layoutScale = 1.0F;
      }
   }

   public float contentWidth() {
      return Math.max(sc(8.0F), this.width - (this.rowPad() + this.iconSize() + this.iconGap()) - this.rowPad());
   }

   public void setWidth(float var1) {
      this.width = var1;
   }

   public T getSetting() {
      return this.setting;
   }

   public static int themeAccent(int var0) {
      return withAlpha(themeAccent, var0);
   }

   public static int scaleAlpha(int var0, float var1) {
      return ColorUtil.scaleAlpha(var0, var1);
   }

   public static float sc(float var0) {
      return var0 * layoutScale;
   }

   public abstract void draw(float var1, float var2, int var3, int var4, int var5);

   public void drawAnimatedSettingText(FontFamily var1, String var2, float var3, float var4, float var5, float var6, int var7) {
      float var8 = textWidth(var1, var2, var6);
      if (var8 <= var5) {
         GuiRenderUtil.text(var1, var2, var3, var4, var6, var7);
      } else {
         float var9 = this.getMarqueeOffset(var8, var5);
         GuiRenderUtil.pushScissor(null, var3, var4, var5, var6 * 1.5F);
         GuiRenderUtil.text(var1, var2, var3 - var9, var4, var6, var7);
         if (var9 > 0.0F) {
            GuiRenderUtil.text(var1, var2, var3 - var9 + var8 + 24.0F, var4, var6, var7);
         }

         GuiRenderUtil.popScissor(null);
      }
   }

   public float getMarqueeOffset(float var1, float var2) {
      if (var1 <= var2) {
         return 0.0F;
      }

      long var3 = System.currentTimeMillis() - this.hoverStartTime;
      if (var3 < 3000L) {
         return 0.0F;
      }

      float var5 = (float)(var3 - 3000L) / 1000.0F;
      float var6 = var1 + 24.0F;
      float var7 = var5 * 28.0F;
      return var7 % var6;
   }

   public static int blend(int var0, int var1, float var2) {
      return ColorUtil.lerpColor(var0, var1, var2);
   }

   public static void ftGlxlTdr(float var0, float var1, float var2, float var3, float var4, int var5) {
      float var6 = var2 - var0;
      float var7 = var3 - var1;
      float var8 = (float)Math.sqrt(var6 * var6 + var7 * var7);
      if (!(var8 < 0.01F)) {
         int var9 = Math.max(8, Math.round(var8 * 2.2F));
         float var10 = var4 * 0.5F;

         for (int var11 = 0; var11 <= var9; var11++) {
            float var12 = (float)var11 / var9;
            float var13 = var0 + var6 * var12;
            float var14 = var1 + var7 * var12;
            GuiRenderUtil.rect(var13 - var10, var14 - var10, var4, var4, var10, var5);
         }
      }
   }

   public void updateVisibility(boolean var1) {
      if (!this.visibilityInit) {
         this.visibilityInit = true;
         this.lastVisible = var1;
         if (suppressVisibilityAnim) {
            this.visibilityAnim.setImmediate(var1);
         } else if (var1) {
            this.visibilityAnim.show();
         } else {
            this.visibilityAnim.hide();
         }
      } else {
         if (var1 != this.lastVisible) {
            this.lastVisible = var1;
            if (suppressVisibilityAnim) {
               this.visibilityAnim.setImmediate(var1);
            } else if (var1) {
               this.visibilityAnim.show();
            } else {
               this.visibilityAnim.hide();
            }
         }
      }
   }

   public float getHeight() {
      return this.height;
   }

   public float getVisibilityAlpha() {
      return this.visibilityAnim.getProgress();
   }
}
