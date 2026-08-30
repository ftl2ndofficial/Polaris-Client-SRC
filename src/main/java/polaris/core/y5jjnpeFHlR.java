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


import java.awt.Color;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;

@esYAbDw
public class y5jjnpeFHlR implements MinecraftInstance {
   public static final int BG_PANEL_BLUR = new Color(10, 10, 12, 250).getRGB();
   public String searchQuery;
   public float panelOpenAnim;
   public final Map<String, Float> animMap;
   public final List<sBCftt9vCHkCzPFp> moduleComponents = new ArrayList<>();
   public float hoveredY;
   public BindSetting bindingSetting;
   public float y;
   public static final Map<Category, Float> PERSISTED_SETTINGS_SCROLL = new HashMap<>();
   public static final Map<String, String> PERSISTED_EXPANDED_COLOR = new HashMap<>();
   public static final int OUTLINE = new Color(48, 48, 56, 180).getRGB();
   public long lastSliderSoundMs;
   public float settingsScrollTarget;
   public final Category category;
   public static final float SETTING_PADDING = 5.0F;
   public final int panelIndex;
   public boolean draggingHue;
   public final float height;
   public float settingsScroll;
   public float modulesScrollTarget;
   public static final float MODULE_HEIGHT = 14.0F;
   public final HudEditorScreen screen;
   public static final int BG_HEADER = new Color(28, 28, 33, 250).getRGB();
   public boolean draggingAlpha;
   public Module bindingModule;
   public static final int BG_HEADER_BLUR = new Color(12, 12, 15, 255).getRGB();
   public static final int TEXT_DIM = new Color(140, 140, 150).getRGB();
   public float hoveredX;
   public sBCftt9vCHkCzPFp lastSelected;
   public static final float FONT_ICON = 6.0F;
   public sBCftt9vCHkCzPFp selectedModule;
   public static final float FONT_SETTING = 5.5F;
   public static final int ACCENT_FALLBACK = new Color(123, 92, 250).getRGB();
   public float x;
   public GroupSetting focusedText;
   public static final int BG_SETTING = new Color(38, 38, 44).getRGB();
   public StringSetting draggingSlider;
   public static final Map<Category, String> PERSISTED_SELECTED_MODULE = new HashMap<>();
   public boolean draggingPalette;
   public final float width;
   public sBCftt9vCHkCzPFp hoveredModule;
   public float currentDt;
   public static final float HEADER_HEIGHT = 18.0F;
   public int panelMouseY;
   public static final int TEXT = new Color(225, 225, 230).getRGB();
   public float animatedX;
   public static final int BG_PANEL = new Color(22, 22, 26, 235).getRGB();
   public ListSetting expandedColor;
   public long lastRenderMs;
   public float modulesScroll;
   public float animatedY;
   public static final float FONT_MODULE = 6.0F;
   public static final Map<Category, Float> PERSISTED_MODULES_SCROLL = new HashMap<>();
   public float settingsMaxScroll;
   public float swapAnim;
   public static final float FONT_HEADER = 7.0F;
   public float modulesMaxScroll;
   public int panelMouseX;
   public static final float FONT_SMALL = 5.0F;
   public static final int BG_ROW = new Color(30, 30, 35).getRGB();

   public y5jjnpeFHlR(HudEditorScreen var1, Category var2, int var3, float var4, float var5, float var6, float var7) {
      this.animMap = new HashMap<>();
      this.panelOpenAnim = 0.0F;
      this.currentDt = 0.016666668F;
      this.searchQuery = "";
      this.lastSliderSoundMs = 0L;
      this.screen = var1;
      this.category = var2;
      this.panelIndex = var3;
      this.x = var4;
      this.y = var5;
      this.animatedX = var4;
      this.animatedY = var5;
      this.width = var6;
      this.height = var7;
      this.pbIqFfc();
   }

   public void fXy2BKw(ListSetting var1, double var2, double var4, float var6, float var7, float var8, float var9) {
      float var10 = MathHelper.clamp((float)((var2 - var6) / var8), 0.0F, 1.0F);
      float var11 = 1.0F - MathHelper.clamp((float)((var4 - var7) / var9), 0.0F, 1.0F);
      Color var12 = var1.getValue();
      float[] var13 = Color.RGBtoHSB(var12.getRed(), var12.getGreen(), var12.getBlue(), null);
      int var14 = Color.HSBtoRGB(var13[0], var10, var11);
      var1.setValue(new Color(var14 >> 16 & 0xFF, var14 >> 8 & 0xFF, var14 & 0xFF, var12.getAlpha()));
   }

   public float pdLE6voNF(BooleanSetting var1, float var2, float var3, float var4, float var5) {
      GuiRenderUtil.text(FontFamily.GUI_ICONS, "I", var2 + 2.0F, var3 + 2.0F, 7.0F, OTkR4Z(TEXT_DIM, var5));
      String var6 = var1.getName() + " (" + var1.selectedCount() + "/" + var1.getModes().size() + ")";
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var6, var2 + 11.0F, var3 + 3.0F, 5.5F, OTkR4Z(TEXT, var5));
      float var7 = var3 + 11.0F;
      float var8 = var1.getModes().size() * 8.0F + 4.0F;
      GuiRenderUtil.rect(var2 + 3.0F, var7, var4 - 6.0F, var8, 3.0F, OTkR4Z(BG_SETTING, var5 * 0.8F));
      float var9 = var7 + 2.0F;

      for (String var11 : var1.getModes()) {
         boolean var12 = var1.isSelected(var11);
         String var13 = "ms:" + var1.getName() + ":" + var11;
         float var14 = this.XHYeLsgoq83U(var13, var12 ? 1.0F : 0.0F);
         int var15 = ct1cTskHsA(TEXT_DIM, TEXT, var14);
         if (var14 > 0.01F) {
            GuiRenderUtil.rect(var2 + 4.0F, var9, 1.0F, 7.0F, 0.5F, OTkR4Z(SQmMAGU(), var14 * var5));
         }

         GuiRenderUtil.text(FontFamily.SEMIBOLD, var11, var2 + 7.0F, var9 + 1.5F, 5.0F, OTkR4Z(var15, var5));
         if (var14 > 0.5F) {
            GuiRenderUtil.text(FontFamily.GUI_ICONS, "o", var2 + var4 - 14.0F, var9 - 1.0F, 9.0F, OTkR4Z(SQmMAGU(), var14 * var5));
         }

         var9 += 8.0F;
      }

      return var3 + 12.0F + var8 + 2.0F;
   }

   public boolean rxDWaw(sBCftt9vCHkCzPFp var1) {
      return this.searchQuery.isEmpty() ? true : var1.module.getName().toLowerCase().contains(this.searchQuery);
   }

   public void tlCRJ6vqxVK(sBCftt9vCHkCzPFp var1, float var2, float var3, int var4, int var5, float var6) {
      Module var7 = var1.module;
      boolean var8 = RwjYVr(var4, var5, var2, var3, this.width, 14.0F);
      if (var8 && var1.filterAnim > 0.5F) {
         this.hoveredModule = var1;
         this.hoveredX = var2 + this.width;
         this.hoveredY = var3;
      }

      var1.hoverAnim = GUrlxYHV(var1.hoverAnim, var8 ? 1.0F : 0.0F, 14.0F, this.currentDt);
      var1.enableAnim = GUrlxYHV(var1.enableAnim, var7.isEnabled() ? 1.0F : 0.0F, 14.0F, this.currentDt);
      if (var1.hoverAnim > 0.01F) {
         GuiRenderUtil.rect(var2 + 3.0F, var3 + 1.0F, this.width - 6.0F, 12.0F, 3.0F, OTkR4Z(BG_ROW, var1.hoverAnim * 0.6F * var6));
      }

      if (var1.enableAnim > 0.01F) {
         GuiRenderUtil.rect(var2 + 3.0F, var3 + 3.0F, 1.5F, 8.0F, 1.0F, OTkR4Z(SQmMAGU(), var1.enableAnim * var6));
      }

      String var9 = var7.getName();
      int var10 = ct1cTskHsA(TEXT_DIM, TEXT, var1.enableAnim);
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var9, var2 + 8.0F, var3 + 4.0F, 6.0F, OTkR4Z(var10, var6));
      float var11 = var2 + this.width - 6.0F;
      if (!var7.getSettings().isEmpty()) {
         GuiRenderUtil.text(FontFamily.SEMIBOLD, "...", var11 - 5.0F, var3 + 1.0F, 6.0F, OTkR4Z(TEXT_DIM, 0.6F * var6));
         var11 -= 9.0F;
      }

      if (this.bindingModule == var7) {
         String var12 = "[...]";
         float var13 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var12, 5.0F);
         GuiRenderUtil.text(FontFamily.SEMIBOLD, var12, var11 - var13, var3 + 4.5F, 5.0F, OTkR4Z(SQmMAGU(), var6));
      } else if (var7.getBind() != null && var7.getBind().isBound()) {
         String var14 = "[" + trOAw8GEessyNHC.getShortKeyName(var7.getBind()) + "]";
         float var15 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var14, 5.0F);
         GuiRenderUtil.text(FontFamily.SEMIBOLD, var14, var11 - var15, var3 + 4.5F, 5.0F, OTkR4Z(TEXT_DIM, var6));
      }
   }

   public boolean mouseScrolled(double var1, double var3, double var5) {
      if (!RwjYVr(var1, var3, this.animatedX, this.animatedY, this.width, this.height)) {
         return false;
      }

      float var7 = (float)var5 * 14.0F;
      if (this.selectedModule != null) {
         this.settingsScrollTarget = MathHelper.clamp(this.settingsScrollTarget + var7, -this.settingsMaxScroll, 0.0F);
      } else {
         this.modulesScrollTarget = MathHelper.clamp(this.modulesScrollTarget + var7, -this.modulesMaxScroll, 0.0F);
      }

      return true;
   }

   public float uivDpSv(BindSetting var1, float var2, float var3, float var4, float var5) {
      GuiRenderUtil.text(FontFamily.GUI_ICONS, "L", var2 + 2.0F, var3 + 2.0F, 7.0F, OTkR4Z(TEXT_DIM, var5));
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var1.getName(), var2 + 11.0F, var3 + 3.0F, 5.5F, OTkR4Z(TEXT, var5));
      String var6 = this.bindingSetting == var1 ? "..." : trOAw8GEessyNHC.getShortKeyName(var1.getValue());
      String var7 = "[" + var6 + "]";
      float var8 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var7, 5.0F);
      GuiRenderUtil.rect(var2 + var4 - var8 - 8.0F, var3 + 2.5F, var8 + 5.0F, 7.0F, 2.0F, OTkR4Z(BG_SETTING, var5));
      GuiRenderUtil.text(
         FontFamily.SEMIBOLD, var7, var2 + var4 - var8 - 5.5F, var3 + 4.0F, 5.0F, OTkR4Z(this.bindingSetting == var1 ? SQmMAGU() : TEXT, var5)
      );
      return var3 + 12.0F;
   }

   public void Eg2F3gFfzkva(ListSetting var1, double var2, float var4, float var5) {
      float var6 = MathHelper.clamp((float)((var2 - var4) / var5), 0.0F, 1.0F);
      Color var7 = var1.getValue();
      float[] var8 = Color.RGBtoHSB(var7.getRed(), var7.getGreen(), var7.getBlue(), null);
      int var9 = Color.HSBtoRGB(var6, var8[1], var8[2]);
      var1.setValue(new Color(var9 >> 16 & 0xFF, var9 >> 8 & 0xFF, var9 & 0xFF, var7.getAlpha()));
   }

   public static int SQmMAGU() {
      try {
         return HQYMOA2zFW.current().accentColor;
      } catch (Throwable var1) {
         return ACCENT_FALLBACK;
      }
   }

   public float iojb7TYKsdH(ListSetting var1) {
      Color var2 = var1.getValue();
      float[] var3 = Color.RGBtoHSB(var2.getRed(), var2.getGreen(), var2.getBlue(), null);
      return var3[1];
   }

   public float g3EUXBN82F(Setting<?> var1, float var2) {
      if (var1 instanceof ModeSetting) {
         return var2 + 13.0F;
      } else if (var1 instanceof StringSetting) {
         return var2 + 16.0F;
      } else if (var1 instanceof KeybindSetting var7) {
         float var9 = var7.getModes().size() * 8.0F + 4.0F;
         return var2 + 12.0F + var9 + 2.0F;
      } else if (var1 instanceof BooleanSetting var6) {
         float var8 = var6.getModes().size() * 8.0F + 4.0F;
         return var2 + 12.0F + var8 + 2.0F;
      } else {
         if (var1 instanceof BindSetting) {
            return var2 + 12.0F;
         }

         if (var1 instanceof GroupSetting) {
            return var2 + 19.0F;
         }

         if (var1 instanceof ListSetting) {
            if (this.expandedColor == var1) {
               float var3 = 12.0F;
               float var4 = 60.0F;
               float var5 = var4 + 6.0F + 14.0F + 12.0F;
               return var2 + var3 + var5 + 2.0F;
            } else {
               return var2 + 12.0F;
            }
         } else {
            return var1 instanceof ColorSetting ? var2 + 14.0F : var2 + 12.0F;
         }
      }
   }

   public void U3OFth(float var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = var2 + var4 * (1.0F - var5);
      float var8 = 2.5F;
      GuiRenderUtil.rect(var1 - 1.0F, var7 - var8 / 2.0F, var3 + 2.0F, var8, var8 / 2.0F, OTkR4Z(-1, var6));
   }

   public void aQpOvsYEoqyI(DrawContext var1, float var2, float var3, int var4, int var5, float var6) {
      float var7 = var3 + 18.0F + 2.0F;
      float var8 = this.height - 18.0F - 4.0F;
      this.hoveredModule = null;
      float var9 = var7 + this.modulesScroll;
      float var10 = 0.0F;

      for (sBCftt9vCHkCzPFp var12 : this.moduleComponents) {
         float var13 = this.rxDWaw(var12) ? 1.0F : 0.0F;
         var12.filterAnim = GUrlxYHV(var12.filterAnim, var13, 14.0F, this.currentDt);
         float var14 = 14.0F * var12.filterAnim;
         if (var12.filterAnim > 0.01F && var9 + var14 >= var7 && var9 <= var7 + var8) {
            this.tlCRJ6vqxVK(var12, var2, var9, var4, var5, var6 * var12.filterAnim);
         }

         var9 += var14;
         var10 += var14;
      }

      this.modulesMaxScroll = Math.max(0.0F, var10 - var8);
   }

   public void uLdyHKr(float var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = var2 + var4 * var5;
      float var8 = 2.5F;
      GuiRenderUtil.rect(var1 - 1.0F, var7 - var8 / 2.0F, var3 + 2.0F, var8, var8 / 2.0F, OTkR4Z(-1, var6));
   }

   public boolean LKYmdqA(Setting<?> var1, float var2, float var3, float var4, double var5, double var7, int var9) {
      if (var1 instanceof ModeSetting var10 && var9 == 0 && RwjYVr(var5, var7, var2, var3, var4, 13.0F)) {
         var10.setValue(!var10.getValue());
         return true;
      } else if (var1 instanceof StringSetting var25 && var9 == 0 && RwjYVr(var5, var7, var2, var3 + 8.0F, var4, 8.0F)) {
         this.draggingSlider = var25;
         this.pwHCeCzSCy(var5, var25);
         return true;
      } else {
         if (var1 instanceof KeybindSetting var26 && var9 == 0) {
            float var11 = var3 + 11.0F;
            float var12 = var11 + 2.0F;

            for (String var14 : var26.getModes()) {
               if (RwjYVr(var5, var7, var2 + 3.0F, var12, var4 - 6.0F, 8.0F)) {
                  var26.setValue(var14);
                  return true;
               }

               var12 += 8.0F;
            }
         }

         if (var1 instanceof BooleanSetting var27 && var9 == 0) {
            float var32 = var3 + 11.0F;
            float var34 = var32 + 2.0F;

            for (String var38 : var27.getModes()) {
               if (RwjYVr(var5, var7, var2 + 3.0F, var34, var4 - 6.0F, 8.0F)) {
                  var27.setSelected(var38, !var27.isSelected(var38));
                  return true;
               }

               var34 += 8.0F;
            }
         }

         if (var1 instanceof BindSetting var28 && var9 == 0 && RwjYVr(var5, var7, var2, var3, var4, 12.0F)) {
            this.bindingSetting = var28;
            return true;
         } else if (var1 instanceof GroupSetting var29 && var9 == 0 && RwjYVr(var5, var7, var2 + 3.0F, var3 + 9.0F, var4 - 6.0F, 8.0F)) {
            this.focusedText = var29;
            return true;
         } else {
            if (var1 instanceof ListSetting var30 && var9 == 0) {
               if (RwjYVr(var5, var7, var2 + var4 - 12.0F, var3 + 1.5F, 9.0F, 9.0F)) {
                  this.expandedColor = this.expandedColor == var30 ? null : var30;
                  return true;
               }

               if (this.expandedColor == var30) {
                  float var33 = var2 + 1.0F;
                  float var35 = var3 + 12.0F + 1.0F;
                  float var37 = var4 - 2.0F;
                  float var39 = 3.0F;
                  float var15 = 6.0F;
                  float var16 = 60.0F;
                  float var17 = var15 * 2.0F + var39;
                  float var18 = var37 - var17 - var39 * 3.0F;
                  float var19 = var33 + var39;
                  float var20 = var35 + var39;
                  if (RwjYVr(var5, var7, var19, var20, var15, var16)) {
                     this.draggingHue = true;
                     this.Eg2F3gFfzkva(var30, var7, var20, var16);
                     return true;
                  }

                  float var21 = var19 + var15 + var39;
                  if (RwjYVr(var5, var7, var21, var20, var15, var16)) {
                     this.draggingAlpha = true;
                     this.bqJOGG5wIF(var30, var7, var20, var16);
                     return true;
                  }

                  float var22 = var21 + var15 + var39;
                  if (RwjYVr(var5, var7, var22, var20, var18, var16)) {
                     this.draggingPalette = true;
                     this.fXy2BKw(var30, var5, var7, var22, var20, var18, var16);
                     return true;
                  }

                  float var23 = var20 + var16 + var39;
                  float var24 = var23 + 12.0F + 1.0F;
                  if (RwjYVr(var5, var7, var19, var24 - 1.0F, var37 - var39 * 2.0F, 10.0F)) {
                     var30.setSyncTheme(!var30.isSyncTheme());
                     return true;
                  }
               }
            }

            if (var1 instanceof ColorSetting var31 && var9 == 0 && RwjYVr(var5, var7, var2 + 3.0F, var3 + 1.0F, var4 - 6.0F, 11.0F)) {
               var31.press();
               return true;
            } else {
               return false;
            }
         }
      }
   }

   public float Xi6bIq(ListSetting var1) {
      Color var2 = var1.getValue();
      float[] var3 = Color.RGBtoHSB(var2.getRed(), var2.getGreen(), var2.getBlue(), null);
      return var3[0];
   }

   public float m6xUYV(ListSetting var1) {
      Color var2 = var1.getValue();
      float[] var3 = Color.RGBtoHSB(var2.getRed(), var2.getGreen(), var2.getBlue(), null);
      return var3[2];
   }

   public void aDsgypP() {
      float var1 = 0.92F + (float)Math.random() * 0.16F;
      vqvJiHgFexTE4hcl.playSoundDirect(vqvJiHgFexTE4hcl.SEARCH_TYPING, 0.6F, var1);
   }

   public void setSearchQuery(String var1) {
      this.searchQuery = var1 == null ? "" : var1.toLowerCase();
   }

   public float VxW6HN(StringSetting var1, float var2, float var3, float var4, float var5) {
      GuiRenderUtil.text(FontFamily.GUI_ICONS, "H", var2 + 2.0F, var3 + 2.0F, 7.0F, OTkR4Z(TEXT_DIM, var5));
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var1.getName(), var2 + 11.0F, var3 + 3.0F, 5.5F, OTkR4Z(TEXT, var5));
      String var6 = this.KthY0UukYAa(var1);
      float var7 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var6, 5.0F);
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var6, var2 + var4 - var7 - 3.0F, var3 + 3.0F, 5.0F, OTkR4Z(TEXT_DIM, var5));
      float var8 = var2 + 3.0F;
      float var9 = var3 + 10.0F;
      float var10 = var4 - 6.0F;
      float var11 = 2.5F;
      double var12 = var1.getMax() - var1.getMin();
      float var14 = MathHelper.clamp((float)((var1.getValue() - var1.getMin()) / Math.max(1.0E-4, var12)), 0.0F, 1.0F);
      GuiRenderUtil.rect(var8, var9, var10, var11, 1.25F, OTkR4Z(BG_SETTING, var5));
      GuiRenderUtil.rect(var8, var9, var10 * var14, var11, 1.25F, OTkR4Z(SQmMAGU(), var5));
      float var15 = 5.0F;
      float var16 = var8 + var10 * var14 - var15 / 2.0F;
      float var17 = var9 + var11 / 2.0F - var15 / 2.0F;
      GuiRenderUtil.rect(var16, var17, var15, var15, var15 / 2.0F, OTkR4Z(TEXT, var5));
      return var3 + 16.0F;
   }

   public void pwHCeCzSCy(double var1, StringSetting var3) {
      Module var4 = this.selectedModule != null ? this.selectedModule.module : (this.lastSelected != null ? this.lastSelected.module : null);
      if (var4 != null) {
         float var5 = this.animatedX + 4.0F;
         float var6 = this.width - 8.0F;
         float var7 = this.animatedY + 18.0F + 2.0F + 14.0F + this.settingsScroll;

         for (Setting var9 : var4.getSettings()) {
            if (var9.isVisible()) {
               if (var9 == var3) {
                  float var10 = var5 + 3.0F;
                  float var11 = var6 - 6.0F;
                  float var12 = MathHelper.clamp((float)((var1 - var10) / var11), 0.0F, 1.0F);
                  double var13 = var3.getMin() + (var3.getMax() - var3.getMin()) * var12;
                  double var15 = Math.max(var3.getMin(), Math.min(var3.getMax(), var13));
                  double var17 = Math.round(var15 / var3.getStep()) * var3.getStep();
                  if (var17 != var3.getValue()) {
                     var3.setValue(var17);
                     this.YGtUOb2E();
                  }

                  return;
               }

               var7 = this.g3EUXBN82F(var9, var7);
            }
         }
      }
   }

   public static int OTkR4Z(int var0, float var1) {
      return ColorUtil.scaleAlpha(var0, var1);
   }

   public float pdGcNcUKkS(ListSetting var1, float var2, float var3, float var4, float var5) {
      GuiRenderUtil.text(FontFamily.GUI_ICONS, "R", var2 + 2.0F, var3 + 2.0F, 7.0F, OTkR4Z(TEXT_DIM, var5));
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var1.getName(), var2 + 11.0F, var3 + 3.0F, 5.5F, OTkR4Z(TEXT, var5));
      float var6 = 9.0F;
      float var7 = 9.0F;
      float var8 = var2 + var4 - var6 - 3.0F;
      float var9 = var3 + 1.5F;
      boolean var10 = RwjYVr(this.panelMouseX, this.panelMouseY, var8, var9, var6, var7);
      String var11 = "colorpreview:" + var1.getName();
      float var12 = this.XHYeLsgoq83U(var11, var10 ? 1.0F : 0.0F);
      GuiRenderUtil.rect(var8 - 0.5F, var9 - 0.5F, var6 + 1.0F, var7 + 1.0F, var6 / 2.0F, OTkR4Z(-8553091, var5));
      GuiRenderUtil.rect(var8, var9, var6, var7, var6 / 2.0F, OTkR4Z(var1.getValue().getRGB(), var5));
      float var13 = 12.0F;
      if (this.expandedColor != var1) {
         return var3 + var13;
      }

      float var14 = var2 + 1.0F;
      float var15 = var3 + var13 + 1.0F;
      float var16 = var4 - 2.0F;
      float var17 = 3.0F;
      float var18 = 6.0F;
      float var19 = 60.0F;
      float var20 = var18 * 2.0F + var17;
      float var21 = var16 - var20 - var17 * 3.0F;
      float var22 = var19 + var17 * 2.0F + 14.0F + 12.0F;
      GuiRenderUtil.rect(var14, var15, var16, var22, 4.0F, OTkR4Z(BG_SETTING, var5));
      GuiRenderUtil.outline(var14, var15, var16, var22, 4.0F, 0.5F, OTkR4Z(OUTLINE, var5));
      float var23 = var14 + var17;
      float var24 = var15 + var17;
      this.f6LXPAyv(var23, var24, var18, var19, var5);
      this.uLdyHKr(var23, var24, var18, var19, this.Xi6bIq(var1), var5);
      float var25 = var23 + var18 + var17;
      this.hQyITg(var25, var24, var18, var19, var1, var5);
      this.U3OFth(var25, var24, var18, var19, var1.getValue().getAlpha() / 255.0F, var5);
      float var26 = var25 + var18 + var17;
      this.gamXY97yvr(var26, var24, var21, var19, this.Xi6bIq(var1), var5);
      this.kqtJHsuvN1j(var26, var24, var21, var19, this.iojb7TYKsdH(var1), this.m6xUYV(var1), var5);
      float var27 = var24 + var19 + var17;
      GuiRenderUtil.rect(var23, var27, var16 - var17 * 2.0F, 12.0F, 2.5F, OTkR4Z(-15066593, var5));
      GuiRenderUtil.text(FontFamily.GUI_ICONS, "V", var23 + 2.0F, var27 + 1.5F, 9.0F, OTkR4Z(TEXT_DIM, var5));
      int var28 = var1.getValue().getRGB();
      String var29 = String.format(
         "#%02X%02X%02X%02X", var28 >> 16 & 0xFF, var28 >> 8 & 0xFF, var28 & 0xFF, var28 >> 24 & 0xFF
      );
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var29, var23 + 12.0F, var27 + 3.5F, 5.0F, OTkR4Z(TEXT, var5));
      float var30 = 8.0F;
      float var31 = var23 + (var16 - var17 * 2.0F) - var30 - 3.0F;
      float var32 = var27 + (12.0F - var30) / 2.0F;
      GuiRenderUtil.rect(var31 - 0.5F, var32 - 0.5F, var30 + 1.0F, var30 + 1.0F, var30 / 2.0F, OTkR4Z(-7829368, var5));
      GuiRenderUtil.rect(var31, var32, var30, var30, var30 / 2.0F, OTkR4Z(var1.getValue().getRGB(), var5));
      float var33 = var27 + 12.0F + 1.0F;
      float var34 = 8.0F;
      boolean var35 = var1.isSyncTheme();
      GuiRenderUtil.rect(var23, var33, var34, var34, 2.0F, OTkR4Z(var35 ? SQmMAGU() : -15066593, var5));
      GuiRenderUtil.outline(var23, var33, var34, var34, 2.0F, 0.5F, OTkR4Z(OUTLINE, var5));
      if (var35) {
         GuiRenderUtil.text(FontFamily.GUI_ICONS, "o", var23 + 0.5F, var33 - 1.5F, 9.0F, OTkR4Z(-1, var5));
      }

      GuiRenderUtil.text(
         FontFamily.SEMIBOLD, "Sync theme", var23 + var34 + 4.0F, var33 + 1.5F, 5.0F, OTkR4Z(var35 ? TEXT : TEXT_DIM, var5)
      );
      return var3 + var13 + var22 + 2.0F;
   }

   public float DOcFLEEv2V(
      String var1, String var2, List<String> var3, KeybindSetting var4, BindSetting var5, float var6, float var7, float var8, float var9
   ) {
      GuiRenderUtil.text(FontFamily.GUI_ICONS, "J", var6 + 2.0F, var7 + 2.0F, 7.0F, OTkR4Z(TEXT_DIM, var9));
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var1, var6 + 11.0F, var7 + 3.0F, 5.5F, OTkR4Z(TEXT, var9));
      float var10 = var7 + 11.0F;
      float var11 = var3.size() * 8.0F + 4.0F;
      GuiRenderUtil.rect(var6 + 3.0F, var10, var8 - 6.0F, var11, 3.0F, OTkR4Z(BG_SETTING, var9 * 0.8F));
      float var12 = var10 + 2.0F;

      for (String var14 : var3) {
         boolean var15 = var14.equals(var2);
         String var16 = "sel:" + var1 + ":" + var14;
         float var17 = this.XHYeLsgoq83U(var16, var15 ? 1.0F : 0.0F);
         int var18 = ct1cTskHsA(TEXT_DIM, TEXT, var17);
         if (var17 > 0.01F) {
            GuiRenderUtil.rect(var6 + 4.0F, var12, 1.0F, 7.0F, 0.5F, OTkR4Z(SQmMAGU(), var17 * var9));
         }

         GuiRenderUtil.text(FontFamily.SEMIBOLD, var14, var6 + 7.0F, var12 + 1.5F, 5.0F, OTkR4Z(var18, var9));
         if (var17 > 0.5F) {
            GuiRenderUtil.text(FontFamily.GUI_ICONS, "o", var6 + var8 - 14.0F, var12 - 1.0F, 9.0F, OTkR4Z(SQmMAGU(), var17 * var9));
         }

         var12 += 8.0F;
      }

      return var7 + 12.0F + var11 + 2.0F;
   }

   public boolean keyPressed(int var1, int var2, int var3) {
      if (this.bindingModule != null) {
         this.bindingModule.setBind(var1 != 256 && var1 != 261 ? BGQxgKlDWAZ9mTia.keyboard(var1) : BGQxgKlDWAZ9mTia.NONE);
         this.bindingModule = null;
         return true;
      }

      if (this.bindingSetting == null) {
         if (this.focusedText != null) {
            String var4 = this.focusedText.getValue() == null ? "" : this.focusedText.getValue();
            if (var1 == 256 || var1 == 257 || var1 == 335) {
               this.focusedText = null;
               return true;
            }

            if (var1 == 259 && !var4.isEmpty()) {
               this.focusedText.setValue(var4.substring(0, var4.length() - 1));
               this.aDsgypP();
               return true;
            }

            if ((var3 & 2) != 0 && var1 == 86) {
               try {
                  long var5 = 0L;

                  try {
                     Method var7 = mc.getWindow().getClass().getMethod("getHandle");
                     var5 = (Long)var7.invoke(mc.getWindow());
                  } catch (Exception var12) {
                     try {
                        Method var8 = mc.getWindow().getClass().getMethod("getWindow");
                        var5 = (Long)var8.invoke(mc.getWindow());
                     } catch (Exception var11) {
                        try {
                           Field var9 = mc.getWindow().getClass().getDeclaredField("window");
                           var9.setAccessible(true);
                           var5 = (Long)var9.get(mc.getWindow());
                        } catch (Exception var10) {
                           return true;
                        }
                     }
                  }

                  String var15 = GLFW.glfwGetClipboardString(var5);
                  if (var15 != null) {
                     this.focusedText.setValue(var4 + var15);
                     this.aDsgypP();
                  }
               } catch (Exception var13) {
               }

               return true;
            } else {
               return true;
            }
         } else {
            return false;
         }
      } else {
         this.bindingSetting.setValue(var1 != 256 && var1 != 261 ? BGQxgKlDWAZ9mTia.keyboard(var1) : BGQxgKlDWAZ9mTia.NONE);
         this.bindingSetting = null;
         return true;
      }
   }

   public void RpvNNeuxUv() {
      vqvJiHgFexTE4hcl.playSoundDirect(vqvJiHgFexTE4hcl.SLIDER, 0.45F, 1.4F);
   }

   public static boolean eIzo0yXwPAq8() {
      try {
         long var0 = 0L;

         try {
            Method var2 = mc.getWindow().getClass().getMethod("getHandle");
            var0 = (Long)var2.invoke(mc.getWindow());
         } catch (Exception var7) {
            try {
               Method var3 = mc.getWindow().getClass().getMethod("getWindow");
               var0 = (Long)var3.invoke(mc.getWindow());
            } catch (Exception var6) {
               try {
                  Field var4 = mc.getWindow().getClass().getDeclaredField("window");
                  var4.setAccessible(true);
                  var0 = (Long)var4.get(mc.getWindow());
               } catch (Exception var5) {
                  return false;
               }
            }
         }

         return GLFW.glfwGetKey(var0, 341) == 1 || GLFW.glfwGetKey(var0, 345) == 1;
      } catch (Exception var8) {
         return false;
      }
   }

   public void mouseReleased(double var1, double var3, int var5) {
      this.draggingSlider = null;
      this.draggingPalette = false;
      this.draggingHue = false;
      this.draggingAlpha = false;
   }

   public static boolean RwjYVr(double var0, double var2, float var4, float var5, float var6, float var7) {
      return var0 >= var4 && var0 <= var4 + var6 && var2 >= var5 && var2 <= var5 + var7;
   }

   public String getHoveredDescription() {
      if (this.hoveredModule == null) {
         return null;
      }

      String var1 = this.hoveredModule.module.getDescription();
      return var1 != null && !var1.isEmpty() ? var1 : null;
   }

   public void f6LXPAyv(float var1, float var2, float var3, float var4, float var5) {
      int var6 = OTkR4Z(-65536, var5);
      int var7 = OTkR4Z(-256, var5);
      int var8 = OTkR4Z(-16711936, var5);
      int var9 = OTkR4Z(-16711681, var5);
      int var10 = OTkR4Z(-16776961, var5);
      int var11 = OTkR4Z(-65281, var5);
      int[] var12 = new int[]{var6, var7, var8, var9, var10, var11, var6};
      float var13 = var4 / 6.0F;

      for (int var14 = 0; var14 < 6; var14++) {
         int var15 = var12[var14];
         int var16 = var12[var14 + 1];
         float var17 = var2 + var14 * var13;
         float var18 = var14 == 0 ? 2.0F : 0.0F;
         float var19 = var14 == 0 ? 2.0F : 0.0F;
         float var20 = var14 == 5 ? 2.0F : 0.0F;
         float var21 = var14 == 5 ? 2.0F : 0.0F;
         GuiRenderUtil.rect(var1, var17, var3, var13 + 0.5F, var18, var19, var20, var21, var15, var15, var16, var16);
      }

      GuiRenderUtil.outline(var1, var2, var3, var4, 2.0F, 0.4F, OTkR4Z(OUTLINE, var5 * 0.6F));
   }

   public float hAAoB5TZ(Setting<?> var1, float var2, float var3, float var4, float var5) {
      if (var1 instanceof ModeSetting var13) {
         return this.RrROOL(var13, var2, var3, var4, var5);
      } else if (var1 instanceof StringSetting var12) {
         return this.VxW6HN(var12, var2, var3, var4, var5);
      } else if (var1 instanceof KeybindSetting var11) {
         return this.DOcFLEEv2V(var11.getName(), var11.getValue(), var11.getModes(), var11, null, var2, var3, var4, var5);
      } else if (var1 instanceof BooleanSetting var10) {
         return this.pdLE6voNF(var10, var2, var3, var4, var5);
      } else if (var1 instanceof BindSetting var9) {
         return this.uivDpSv(var9, var2, var3, var4, var5);
      } else if (var1 instanceof GroupSetting var8) {
         return this.cA7Co8(var8, var2, var3, var4, var5);
      } else if (var1 instanceof ListSetting var7) {
         return this.pdGcNcUKkS(var7, var2, var3, var4, var5);
      } else {
         return var1 instanceof ColorSetting var6 ? this.HiO5G8gC(var6, var2, var3, var4, var5) : var3 + 12.0F;
      }
   }

   public void persistState() {
      if (this.selectedModule != null) {
         PERSISTED_SELECTED_MODULE.put(this.category, this.selectedModule.module.getName());
      } else {
         PERSISTED_SELECTED_MODULE.remove(this.category);
      }

      PERSISTED_MODULES_SCROLL.put(this.category, this.modulesScroll);
      PERSISTED_SETTINGS_SCROLL.put(this.category, this.settingsScroll);
      if (this.selectedModule != null) {
         String var1 = this.HRiQceiyDfP(this.selectedModule.module.getName());
         if (this.expandedColor != null) {
            PERSISTED_EXPANDED_COLOR.put(var1, this.expandedColor.getName());
         } else {
            PERSISTED_EXPANDED_COLOR.remove(var1);
         }
      }
   }

   public void IVIr8dDoc(int var1, int var2) {
      if (this.expandedColor != null) {
         if (this.draggingPalette || this.draggingHue || this.draggingAlpha) {
            Module var3 = this.selectedModule != null ? this.selectedModule.module : (this.lastSelected != null ? this.lastSelected.module : null);
            if (var3 != null) {
               float var4 = this.animatedX + 4.0F;
               float var5 = this.width - 8.0F;
               float var6 = this.animatedY + 18.0F + 2.0F + 14.0F + this.settingsScroll;

               for (Setting var8 : var3.getSettings()) {
                  if (var8.isVisible()) {
                     if (var8 == this.expandedColor) {
                        float var9 = var4 + 1.0F;
                        float var10 = var6 + 12.0F + 1.0F;
                        float var11 = var5 - 2.0F;
                        float var12 = 3.0F;
                        float var13 = 6.0F;
                        float var14 = 60.0F;
                        float var15 = var13 * 2.0F + var12;
                        float var16 = var11 - var15 - var12 * 3.0F;
                        float var17 = var9 + var12;
                        float var18 = var10 + var12;
                        if (this.draggingHue) {
                           this.Eg2F3gFfzkva(this.expandedColor, var2, var18, var14);
                        } else if (this.draggingAlpha) {
                           this.bqJOGG5wIF(this.expandedColor, var2, var18, var14);
                        } else if (this.draggingPalette) {
                           float var19 = var17 + var13 + var12 + var13 + var12;
                           this.fXy2BKw(this.expandedColor, var1, var2, var19, var18, var16, var14);
                        }

                        return;
                     }

                     var6 = this.g3EUXBN82F(var8, var6);
                  }
               }
            }
         }
      }
   }

   public void resetForOpen() {
      this.panelOpenAnim = 0.0F;
      this.lastRenderMs = 0L;
      this.animatedX = this.x;
      this.animatedY = this.y + 8.0F;
      String var1 = PERSISTED_SELECTED_MODULE.get(this.category);
      sBCftt9vCHkCzPFp var2 = null;
      if (var1 != null) {
         for (sBCftt9vCHkCzPFp var4 : this.moduleComponents) {
            if (var4.module.getName().equals(var1)) {
               var2 = var4;
               break;
            }
         }
      }

      this.selectedModule = var2;
      this.lastSelected = var2;
      this.swapAnim = var2 != null ? 1.0F : 0.0F;
      this.modulesScroll = PERSISTED_MODULES_SCROLL.getOrDefault(this.category, 0.0F);
      this.modulesScrollTarget = this.modulesScroll;
      this.settingsScroll = PERSISTED_SETTINGS_SCROLL.getOrDefault(this.category, 0.0F);
      this.settingsScrollTarget = this.settingsScroll;
      this.expandedColor = null;
      if (var2 != null) {
         String var7 = PERSISTED_EXPANDED_COLOR.get(this.HRiQceiyDfP(var2.module.getName()));
         if (var7 != null) {
            for (Setting var5 : var2.module.getSettings()) {
               if (var5 instanceof ListSetting var6 && var6.getName().equals(var7)) {
                  this.expandedColor = var6;
                  break;
               }
            }
         }
      }

      this.focusedText = null;
      this.bindingModule = null;
      this.bindingSetting = null;
   }

   public boolean mouseClicked(double var1, double var3, int var5) {
      if (this.bindingModule != null) {
         if (var5 == 1) {
            this.bindingModule.setBind(BGQxgKlDWAZ9mTia.NONE);
         } else {
            this.bindingModule.setBind(BGQxgKlDWAZ9mTia.mouse(var5));
         }

         this.bindingModule = null;
         return true;
      } else if (this.bindingSetting != null) {
         if (var5 == 1) {
            this.bindingSetting.setValue(BGQxgKlDWAZ9mTia.NONE);
         } else {
            this.bindingSetting.setValue(BGQxgKlDWAZ9mTia.mouse(var5));
         }

         this.bindingSetting = null;
         return true;
      } else {
         if (!RwjYVr(var1, var3, this.animatedX, this.animatedY, this.width, this.height)) {
            this.focusedText = null;
            this.expandedColor = null;
            return false;
         }

         if (this.selectedModule == null) {
            float var13 = this.animatedY + 18.0F + 2.0F;
            float var14 = var13 + this.modulesScroll;

            for (sBCftt9vCHkCzPFp var16 : this.moduleComponents) {
               float var17 = 14.0F * var16.filterAnim;
               if (var16.filterAnim > 0.5F && RwjYVr(var1, var3, this.animatedX, var14, this.width, 14.0F)) {
                  if (var5 == 0) {
                     if (eIzo0yXwPAq8()) {
                        var16.module.setStarred(!var16.module.isStarred());
                        this.YGtUOb2E();
                        return true;
                     }

                     var16.module.toggle();
                     return true;
                  }

                  if (var5 == 1) {
                     if (!var16.module.getSettings().isEmpty()) {
                        this.selectedModule = var16;
                        this.settingsScroll = 0.0F;
                        this.settingsScrollTarget = 0.0F;
                        this.RpvNNeuxUv();
                     }

                     return true;
                  }

                  if (var5 == 2) {
                     this.bindingModule = var16.module;
                     this.RpvNNeuxUv();
                     return true;
                  }
               }

               var14 += var17;
            }

            return false;
         } else {
            float var6 = this.animatedY + 18.0F + 2.0F;
            if (var5 == 0 && RwjYVr(var1, var3, this.animatedX, var6, this.width, 12.0F)) {
               this.selectedModule = null;
               this.expandedColor = null;
               this.settingsScroll = 0.0F;
               this.settingsScrollTarget = 0.0F;
               this.RpvNNeuxUv();
               return true;
            }

            float var7 = this.animatedX + 4.0F;
            float var8 = this.width - 8.0F;
            float var9 = var6 + 14.0F + this.settingsScroll;

            for (Setting var11 : this.selectedModule.module.getSettings()) {
               if (var11.isVisible()) {
                  float var12 = this.g3EUXBN82F(var11, var9);
                  if (this.LKYmdqA(var11, var7, var9, var8, var1, var3, var5)) {
                     return true;
                  }

                  var9 = var12;
               }
            }

            this.focusedText = null;
            return false;
         }
      }
   }

   public void pbIqFfc() {
      this.moduleComponents.clear();
      ArrayList var1 = new ArrayList<>(this.screen.getModulesForCategory(this.category));
      var1.sort(Comparator.comparing(Module::getName, String.CASE_INSENSITIVE_ORDER));

      for (Module var3 : (List<Module>) (Object) var1) {
         this.moduleComponents.add(new sBCftt9vCHkCzPFp(var3));
      }
   }

   public float getHoveredX() {
      return this.hoveredX;
   }

   public void kqtJHsuvN1j(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = var1 + var3 * var5;
      float var9 = var2 + var4 * (1.0F - var6);
      float var10 = 5.0F;
      GuiRenderUtil.rect(var8 - var10 / 2.0F, var9 - var10 / 2.0F, var10, var10, var10 / 2.0F, OTkR4Z(-1, var7));
   }

   public static int ct1cTskHsA(int var0, int var1, float var2) {
      return ColorUtil.lerpColor(var0, var1, var2);
   }

   public float getHoveredY() {
      return this.hoveredY;
   }

   public void render(DrawContext var1, int var2, int var3, float var4, float var5) {
      this.panelMouseX = var2;
      this.panelMouseY = var3;
      long var6 = System.currentTimeMillis();
      float var8;
      if (this.lastRenderMs == 0L) {
         var8 = 0.016666668F;
         this.panelOpenAnim = 0.0F;
      } else {
         var8 = (float)(var6 - this.lastRenderMs) / 1000.0F;
      }

      this.lastRenderMs = var6;
      var8 = MathHelper.clamp(var8, 0.001F, 0.1F);
      this.currentDt = var8;
      float var9 = 12.0F;
      float var10 = 14.0F;
      float var11 = 11.0F;
      float var12 = 10.0F;
      this.panelOpenAnim = GUrlxYHV(this.panelOpenAnim, 1.0F, 10.0F, var8);
      this.animatedX = GUrlxYHV(this.animatedX, this.x, 12.0F, var8);
      this.animatedY = GUrlxYHV(this.animatedY, this.y + (1.0F - var5) * 8.0F, 12.0F, var8);
      this.modulesScroll = GUrlxYHV(this.modulesScroll, this.modulesScrollTarget, 14.0F, var8);
      this.settingsScroll = GUrlxYHV(this.settingsScroll, this.settingsScrollTarget, 14.0F, var8);
      this.swapAnim = GUrlxYHV(this.swapAnim, this.selectedModule != null ? 1.0F : 0.0F, 11.0F, var8);
      float var13 = Math.min(0.24F, this.panelIndex * 0.045F);
      float var14 = MathHelper.clamp((var5 - var13) / Math.max(0.001F, 1.0F - var13), 0.0F, 1.0F);
      float var15 = 1.0F - (float)Math.pow(1.0F - var14, 3.0);
      float var16 = MathHelper.clamp(var15 * this.panelOpenAnim, 0.0F, 1.0F);
      float var17 = (1.0F - var16) * 12.0F;
      float var18 = this.animatedX;
      float var19 = this.animatedY + var17;
      int var20 = (int)(255.0F * var16);
      GuiRenderUtil.blur(var18, var19, this.width, this.height, 6.0F, 16.0F, 1.0F, OTkR4Z(BG_PANEL_BLUR, var16));
      GuiRenderUtil.outline(var18, var19, this.width, this.height, 6.0F, 0.5F, OTkR4Z(OUTLINE, var16));
      GuiRenderUtil.blur(new GKtZViVewNPta6(var18, var19, this.width, 18.0F, 6.0F, 6.0F, 0.0F, 0.0F, 1.0F, 16.0F, OTkR4Z(BG_HEADER_BLUR, var16)));
      GuiRenderUtil.text(FontFamily.SEMIBOLD, this.screen.getCategoryLabel(this.category), var18 + 7.0F, var19 + 6.0F, 7.0F, OTkR4Z(TEXT, var16));
      String var21 = this.screen.getCategoryIcon(this.category);
      float var22 = GuiRenderUtil.textWidth(FontFamily.MAINMENUSCREEN, var21, 6.0F);
      GuiRenderUtil.text(FontFamily.MAINMENUSCREEN, var21, var18 + this.width - var22 - 7.0F, var19 + 6.0F, 6.0F, OTkR4Z(SQmMAGU(), var16));
      GuiRenderUtil.rect(var18 + 1.0F, var19 + 18.0F, this.width - 2.0F, 0.5F, 0.0F, OTkR4Z(OUTLINE, var16));
      if (this.selectedModule != null) {
         this.lastSelected = this.selectedModule;
      }

      float var23;
      if (this.swapAnim < 0.5F) {
         var23 = 4.0F * this.swapAnim * this.swapAnim * this.swapAnim;
      } else {
         float var24 = 2.0F * this.swapAnim - 2.0F;
         var23 = 1.0F + var24 * var24 * var24 / 2.0F;
      }

      float var27 = var19 + 18.0F + 2.0F;
      float var25 = this.height - 18.0F - 4.0F;
      GuiRenderUtil.pushScissor(var1, var18 + 1.0F, var27, this.width - 2.0F, var25);
      if (this.swapAnim < 0.99F) {
         this.aQpOvsYEoqyI(var1, var18 + this.width * var23, var19, var2, var3, var16);
      }

      if (this.swapAnim > 0.01F && this.lastSelected != null) {
         this.SHLnBjmw(var1, var18 + this.width * (1.0F - var23), var19, this.lastSelected, var16);
      }

      GuiRenderUtil.popScissor(var1);
      if (this.draggingSlider != null) {
         this.pwHCeCzSCy(var2, this.draggingSlider);
      }

      if (this.expandedColor != null) {
         this.IVIr8dDoc(var2, var3);
      }
   }

   public void updateLayout(float var1, float var2) {
      this.x = var1;
      this.y = var2;
   }

   public sBCftt9vCHkCzPFp getHoveredModule() {
      return this.hoveredModule;
   }

   public float RrROOL(ModeSetting var1, float var2, float var3, float var4, float var5) {
      GuiRenderUtil.text(FontFamily.GUI_ICONS, "T", var2 + 2.0F, var3 + 2.0F, 7.0F, OTkR4Z(TEXT_DIM, var5));
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var1.getName(), var2 + 11.0F, var3 + 3.0F, 5.5F, OTkR4Z(TEXT, var5));
      String var6 = "bool:" + var1.getName();
      float var7 = this.XHYeLsgoq83U(var6, var1.getValue() ? 1.0F : 0.0F);
      float var8 = 14.0F;
      float var9 = 7.0F;
      float var10 = var2 + var4 - var8 - 3.0F;
      float var11 = var3 + 2.5F;
      int var12 = var1.getValue() ? ct1cTskHsA(BG_SETTING, SQmMAGU(), var7) : OTkR4Z(BG_SETTING, 0.7F);
      GuiRenderUtil.rect(var10, var11, var8, var9, var9 / 2.0F, OTkR4Z(var12, var5));
      float var13 = var9 - 2.0F;
      float var14 = var10 + 1.0F + (var8 - var13 - 2.0F) * var7;
      GuiRenderUtil.rect(var14, var11 + 1.0F, var13, var13, var13 / 2.0F, OTkR4Z(TEXT, var5));
      return var3 + 13.0F;
   }

   public String KthY0UukYAa(StringSetting var1) {
      double var2 = var1.getValue();
      return var1.getStep() >= 1.0 ? String.valueOf((long)var2) : String.format("%.2f", var2);
   }

   public void bqJOGG5wIF(ListSetting var1, double var2, float var4, float var5) {
      float var6 = MathHelper.clamp(1.0F - (float)((var2 - var4) / var5), 0.0F, 1.0F);
      Color var7 = var1.getValue();
      var1.setValue(new Color(var7.getRed(), var7.getGreen(), var7.getBlue(), Math.round(var6 * 255.0F)));
   }

   public float cA7Co8(GroupSetting var1, float var2, float var3, float var4, float var5) {
      GuiRenderUtil.text(FontFamily.GUI_ICONS, "S", var2 + 2.0F, var3 + 2.0F, 7.0F, OTkR4Z(TEXT_DIM, var5));
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var1.getName(), var2 + 11.0F, var3 + 3.0F, 5.5F, OTkR4Z(TEXT, var5));
      GuiRenderUtil.rect(var2 + 3.0F, var3 + 9.0F, var4 - 6.0F, 8.0F, 2.0F, OTkR4Z(BG_SETTING, var5));
      String var6 = var1.getValue() == null ? "" : var1.getValue();
      if (this.focusedText == var1 && System.currentTimeMillis() % 1000L < 500L) {
         var6 = var6 + "|";
      }

      String var7 = var6.isEmpty() ? "Type..." : var6;
      int var8 = var6.isEmpty() ? TEXT_DIM : TEXT;
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var7, var2 + 5.0F, var3 + 11.0F, 5.0F, OTkR4Z(var8, var5));
      return var3 + 19.0F;
   }

   public static float GUrlxYHV(float var0, float var1, float var2, float var3) {
      float var4 = 1.0F - (float)Math.exp(-var2 * var3);
      return var0 + (var1 - var0) * var4;
   }

   public Category getCategory() {
      return this.category;
   }

   public String getHoveredName() {
      return this.hoveredModule == null ? null : this.hoveredModule.module.getName();
   }

   public void gamXY97yvr(float var1, float var2, float var3, float var4, float var5, float var6) {
      int var7 = Color.HSBtoRGB(var5, 1.0F, 1.0F) | 0xFF000000;
      int var8 = OTkR4Z(-1, var6);
      int var9 = OTkR4Z(-16777216, var6);
      int var10 = OTkR4Z(var7, var6);
      GuiRenderUtil.rect(var1, var2, var3, var4, 2.0F, var8, var10, var9, var9);
      GuiRenderUtil.outline(var1, var2, var3, var4, 2.0F, 0.4F, OTkR4Z(OUTLINE, var6 * 0.6F));
   }

   public String HRiQceiyDfP(String var1) {
      return this.category.name() + "::" + var1;
   }

   public boolean isBinding() {
      return this.bindingModule != null || this.bindingSetting != null;
   }

   public void SHLnBjmw(DrawContext var1, float var2, float var3, sBCftt9vCHkCzPFp var4, float var5) {
      float var6 = var3 + 18.0F + 2.0F;
      GuiRenderUtil.text(FontFamily.GUI_ICONS, "M", var2 + 5.0F, var6 + 1.0F, 8.0F, OTkR4Z(TEXT, var5));
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var4.module.getName(), var2 + 16.0F, var6 + 3.0F, 6.0F, OTkR4Z(TEXT, var5));
      GuiRenderUtil.rect(var2 + 1.0F, var6 + 12.0F, this.width - 2.0F, 0.5F, OTkR4Z(OUTLINE, var5));
      float var7 = var6 + 14.0F;
      float var8 = this.height - (var7 - var3) - 2.0F;
      float var9 = var7 + this.settingsScroll;
      float var10 = var9;

      for (Setting var12 : var4.module.getSettings()) {
         if (var12.isVisible()) {
            var9 = this.hAAoB5TZ(var12, var2 + 4.0F, var9, this.width - 8.0F, var5);
         }
      }

      this.settingsMaxScroll = Math.max(0.0F, var9 - var10 - var8 + 4.0F);
   }

   public void YGtUOb2E() {
      long var1 = System.currentTimeMillis();
      if (var1 - this.lastSliderSoundMs >= 35L) {
         this.lastSliderSoundMs = var1;
         float var3 = 1.4F + (float)Math.random() * 0.3F;
         vqvJiHgFexTE4hcl.playSoundDirect(vqvJiHgFexTE4hcl.SLIDER, 0.35F, var3);
      }
   }

   public float XHYeLsgoq83U(String var1, float var2) {
      Float var3 = this.animMap.get(var1);
      float var4 = var3 == null ? var2 : var3;
      float var5 = GUrlxYHV(var4, var2, 14.0F, this.currentDt);
      this.animMap.put(var1, var5);
      return var5;
   }

   public void hQyITg(float var1, float var2, float var3, float var4, ListSetting var5, float var6) {
      int var7 = OTkR4Z(-13421773, var6);
      int var8 = OTkR4Z(-11184811, var6);
      GuiRenderUtil.rect(var1, var2, var3, var4, 2.0F, var7);
      float var9 = 3.0F;
      int var10 = (int)Math.ceil(var4 / var9);
      int var11 = (int)Math.ceil(var3 / var9);

      for (int var12 = 0; var12 < var10; var12++) {
         for (int var13 = 0; var13 < var11; var13++) {
            if ((var12 + var13 & 1) != 0) {
               float var14 = var1 + var13 * var9;
               float var15 = var2 + var12 * var9;
               float var16 = Math.min(var9, var1 + var3 - var14);
               float var17 = Math.min(var9, var2 + var4 - var15);
               if (var16 > 0.0F && var17 > 0.0F) {
                  GuiRenderUtil.rect(var14, var15, var16, var17, 0.0F, var8);
               }
            }
         }
      }

      int var18 = OTkR4Z(var5.getValue().getRGB() | 0xFF000000, var6);
      int var19 = var5.getValue().getRGB() & 16777215;
      GuiRenderUtil.rect(var1, var2, var3, var4, 2.0F, var18, var18, var19, var19);
      GuiRenderUtil.outline(var1, var2, var3, var4, 2.0F, 0.4F, OTkR4Z(OUTLINE, var6 * 0.6F));
   }

   public boolean charTyped(char var1) {
      if (this.focusedText != null && !Character.isISOControl(var1)) {
         String var2 = this.focusedText.getValue() == null ? "" : this.focusedText.getValue();
         this.focusedText.setValue(var2 + var1);
         this.aDsgypP();
         return true;
      } else {
         return false;
      }
   }

   public float HiO5G8gC(ColorSetting var1, float var2, float var3, float var4, float var5) {
      String var6 = var1.getName();
      boolean var7 = RwjYVr(this.panelMouseX, this.panelMouseY, var2 + 3.0F, var3 + 1.0F, var4 - 6.0F, 11.0F);
      String var8 = "btn:" + var6;
      float var9 = this.XHYeLsgoq83U(var8, var7 ? 1.0F : 0.0F);
      int var10 = ct1cTskHsA(BG_SETTING, SQmMAGU(), var9 * 0.5F);
      GuiRenderUtil.rect(var2 + 3.0F, var3 + 1.0F, var4 - 6.0F, 11.0F, 2.5F, OTkR4Z(var10, var5));
      float var11 = 7.0F;
      float var12 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var6, 5.5F);
      float var13 = var11 + 2.0F + var12;
      float var14 = var2 + (var4 - var13) / 2.0F;
      GuiRenderUtil.text(FontFamily.GUI_ICONS, "U", var14, var3 + 0.5F, 8.0F, OTkR4Z(TEXT, var5));
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var6, var14 + var11 + 2.0F, var3 + 3.5F, 5.5F, OTkR4Z(TEXT, var5));
      return var3 + 14.0F;
   }
}
