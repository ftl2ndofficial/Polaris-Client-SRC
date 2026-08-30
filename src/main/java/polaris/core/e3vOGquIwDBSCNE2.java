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
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.text.Text;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;

@Ml5nP
@dtp3NYrM8Z
@SRt3sbY
public final class e3vOGquIwDBSCNE2 extends Screen {
   public static final float ROUND = 6.0F;
   public static final float MODULE_ROW_H = 18.0F;
   public static final float RAIL_X = 4.0F;
   public static final float TITLE_H = 16.0F;
   public final float[] moduleScroll;
   public float perUnitX;
   private static final String[] RIGHT_MODULES = new String[]{"Swing Animation"};
   public static final float HAND_ROW_H = 18.0F;
   public static final float GRAB_MIN = 24.0F;
   public static final float COL_W = 148.0F;
   public double grabOffsetX;
   public boolean handDragRight;
   public double grabOffsetY;
   public static final float SETTING_ROW_H = 16.0F;
   public static final float MIN_MODULE_PANEL_H = 58.0F;
   public final Screen parent;
   public static final float GRAB_HALF_X = 0.38F;
   public static final float GAP = 6.0F;
   public static final float TRACK_H = 3.0F;
   public static final float SCROLLBAR_GAP = 3.0F;
   public static final float RAIL_W = 1.5F;
   public boolean grabbingRight;
   public float perUnitY;
   public static final float SETTING_INDENT = 10.0F;
   public static final float PAD = 8.0F;
   public float settingDragPanelX;
   public kOTesuUal5NW settingDragRow;
   public static final float GRAB_HALF_Y = 0.34F;
   public static final float SCROLLBAR_W = 3.0F;
   public static final float MARGIN = 12.0F;
   private static final String[] LEFT_MODULES = new String[]{"Hands", "ShaderHand"};
   public static final float CHIP_H = 10.0F;
   private static final String[] HAND_LABELS = new String[]{
      "X",
      "Y",
      "Z",
      "Scale",
      "Pitch",
      "Yaw",
      "Roll"
   };
   public static final float FALLBACK_PER_UNIT = 320.0F;
   public static final float SETTING_SLIDER_H = 23.0F;
   public boolean grabbing;
   public static final float CHIP_PAD_X = 4.0F;
   public static final float BUTTON_H = 18.0F;
   public static final float VALUE_SIZE = 6.5F;
   public static final float LABEL_SIZE = 7.0F;
   public String expandedModule;
   public int handDragRow = -1;

   public e3vOGquIwDBSCNE2(Screen var1) {
      super(Text.literal("Hand Editor"));
      this.perUnitX = 320.0F;
      this.perUnitY = -320.0F;
      this.moduleScroll = new float[2];
      this.parent = var1;
   }

   public static String ASvz1XAv(Setting<?> var0) {
      if (var0 instanceof BooleanSetting var2) {
         return var2.selectedCount() + "/" + var2.getModes().size();
      } else {
         String var1 = String.valueOf(var0.getValue());
         return var1.length() > 12 ? var1.substring(0, 11) + ".." : var1;
      }
   }

   public static Module mlZLYNc(String var0) {
      uwxDcxudgh var1 = SEM94wVxyfftRmvERT.getModules();
      return var1 == null ? null : var1.getByName(var0).orElse(null);
   }

   public void minxYX(StringSetting var1, double var2, float var4) {
      float var5 = var4 + 8.0F;
      float var6 = 132.0F;
      double var7 = Math.clamp((var2 - var5) / var6, 0.0, 1.0);
      var1.setValue(var1.getMin() + (var1.getMax() - var1.getMin()) * var7);
   }

   public void Upm3ClZeyS(float var1, float var2, float var3, String var4, int var5, int var6) {
      float var7 = GuiRenderUtil.textWidth(FontFamily.INTER_SEMI, var4, 6.5F) + 8.0F;
      float var8 = var1 - var7;
      float var9 = var2 + (var3 - 10.0F) * 0.5F;
      GuiRenderUtil.rect(var8, var9, var7, 10.0F, 3.0F, var5);
      GuiRenderUtil.text(FontFamily.INTER_SEMI, var4, var8 + 4.0F, var9 + 1.75F + 0.5F, 6.5F, var6);
   }

   public float w1iHoj7() {
      return 32.0F;
   }

   public boolean W8sNBAWo(double var1, double var3, int var5) {
      for (boolean var9 : new boolean[]{false, true}) {
         float var10 = this.MpuHyGxYewF(var9);
         if (!(var1 < var10) && !(var1 > var10 + 148.0F) && !(var3 < 12.0) && !(var3 > 12.0F + this.WrfpyZlEug5T())) {
            float var11 = this.w1iHoj7();
            float var12 = this.RJbcQ0Dn();
            if (!(var3 < var11) && !(var3 > var11 + var12)) {
               float var13 = this.BibgXsKM7b(var9);
               float var14 = 132.0F - (this.wowCUJ8Alh(var9) > 0.0F ? 6.0F : 0.0F);

               for (kOTesuUal5NW var16 : this.PFSHQT6qMh(var9)) {
                  float var17 = var11 + var16.y - var13;
                  if (!(var3 < var17) && !(var3 >= var17 + var16.h)) {
                     if (var16.kind == HELucYJkuibR.MODULE) {
                        if (var16.module == null) {
                           return true;
                        }

                        if (var1 >= var10 + 8.0F + var14 - 17.0F) {
                           var16.module.toggle();
                        } else {
                           this.expandedModule = var16.label.equals(this.expandedModule) ? null : var16.label;
                        }

                        return true;
                     }

                     this.eppE1dwS(var16, var10, var17, var14, var1, var5);
                     return true;
                  }
               }

               return true;
            }

            return true;
         }
      }

      return false;
   }

   public void H7BmVuf0(int var1) {
      String var2 = "Drag the item itself  •  wheel = depth  •  click a module to unfold";
      float var3 = 7.5F;
      float var4 = GuiRenderUtil.textWidth(FontFamily.INTER_MEDIUM, var2, var3);
      float var5 = var4 + 16.0F;
      float var6 = 16.0F;
      float var7 = this.width * 0.5F - var5 * 0.5F;
      GuiRenderUtil.rect(var7, 12.0F, var5, var6, 4.0F, ColorUtil.rgba(10, 10, 13, 200));
      GuiRenderUtil.outline(var7, 12.0F, var5, var6, 4.0F, 0.7F, ColorUtil.withAlpha(var1, 90));
      GuiRenderUtil.text(FontFamily.INTER_MEDIUM, var2, var7 + 8.0F, 12.0F + (var6 - var3) * 0.5F + 0.5F, var3, ColorUtil.rgba(205, 208, 216, 255));
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      double var3 = var1.x();
      double var5 = var1.y();
      int var7 = var1.button();
      if (this.W8sNBAWo(var3, var5, var7)) {
         return true;
      }

      HandtweakerModule var8 = HandtweakerModule.getInstance();
      if (var8 != null && var7 == 0) {
         if (ArrQcr(var3, var5, this.uFwAlTB())) {
            var8.resetBoth();
            return true;
         }

         float[] var9 = null;
         boolean var10 = false;
         double var11 = Double.MAX_VALUE;

         for (boolean var16 : new boolean[]{true, false}) {
            float[] var17 = var8.projectHand(var16, this.width, this.height);
            if (var17 != null && this.YxKFIwLB(var3, var5, var17)) {
               double var18 = UogocXrzr(var3, var5, var17);
               if (var18 < var11) {
                  var11 = var18;
                  var9 = var17;
                  var10 = var16;
               }
            }
         }

         if (var9 != null) {
            this.grabbing = true;
            this.grabbingRight = var10;
            this.grabOffsetX = var3 - var9[0];
            this.grabOffsetY = var5 - var9[1];
            this.perUnitX = var9[2];
            this.perUnitY = var9[3];
            return true;
         }

         for (boolean var24 : new boolean[]{false, true}) {
            if (ArrQcr(var3, var5, this.O99yH3mWd(var24))) {
               var8.reset(var24);
               return true;
            }

            float var25 = this.MpuHyGxYewF(var24);
            if (!(var3 < var25) && !(var3 > var25 + 148.0F)) {
               StringSetting[] var26 = var8.all(var24);

               for (int var19 = 0; var19 < var26.length; var19++) {
                  float var20 = this.vPj1FQtt(var19);
                  if (var5 >= var20 && var5 <= var20 + 18.0F) {
                     this.handDragRow = var19;
                     this.handDragRight = var24;
                     this.minxYX(var26[var19], var3, var25);
                     return true;
                  }
               }

               if (var5 >= this.pNbdRH() && var5 <= this.pNbdRH() + this.vXRf48Bw1P()) {
                  return true;
               }
            }
         }

         return true;
      } else {
         return super.mouseClicked(var1, var2);
      }
   }

   public void close() {
      if (this.client != null) {
         this.client.setScreen(this.parent);
      } else {
         super.close();
      }
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      HandtweakerModule var5 = HandtweakerModule.getInstance();
      if (var5 == null) {
         this.close();
      } else {
         GuiRenderUtil.beginFrame(var1);
         int var6 = HQYMOA2zFW.current().accentColor;
         this.ozgcwKzbKvu3(var1, false, var2, var3, var6);
         this.ozgcwKzbKvu3(var1, true, var2, var3, var6);
         this.DIrOl3usoik(var5, false, var2, var3, var6);
         this.DIrOl3usoik(var5, true, var2, var3, var6);
         this.H7BmVuf0(var6);
         this.F6kLiQ(this.uFwAlTB(), "Reset both", ArrQcr(var2, var3, this.uFwAlTB()), var6);
         GuiRenderUtil.flush();
      }
   }

   public void ubqeFp4kpJ(kOTesuUal5NW var1, float var2, float var3, float var4, double var5) {
      float[] var7 = this.YIDhNPq(var1, var2, var3, var4);
      double var8 = Math.clamp((var5 - var7[0]) / var7[2], 0.0, 1.0);
      if (var1.kind == HELucYJkuibR.NUMBER) {
         StringSetting var14 = (StringSetting)var1.setting;
         var14.setValue(var14.getMin() + (var14.getMax() - var14.getMin()) * var8);
      } else {
         ListSetting var10 = (ListSetting)var1.setting;
         Color var11 = var10.getValue();
         float[] var12 = Color.RGBtoHSB(var11.getRed(), var11.getGreen(), var11.getBlue(), null);
         int var13 = Color.HSBtoRGB((float)var8, Math.max(0.15F, var12[1]), Math.max(0.25F, var12[2]));
         var10.setValue(new Color(var13 >> 16 & 0xFF, var13 >> 8 & 0xFF, var13 & 0xFF, var11.getAlpha()));
      }
   }

   public void RYdqZ4RJA6(float var1, float var2, String var3, int var4) {
      float var5 = GuiRenderUtil.textWidth(FontFamily.INTER_SEMI, var3, 7.5F);
      GuiRenderUtil.text(FontFamily.INTER_SEMI, var3, var1 + 148.0F - 8.0F - var5, var2 + 1.5F, 7.5F, var4);
   }

   public float vXRf48Bw1P() {
      return 16.0F + HAND_LABELS.length * 18.0F + 8.0F;
   }

   public void renderBackground(DrawContext var1, int var2, int var3, float var4) {
   }

   public static double UogocXrzr(double var0, double var2, float[] var4) {
      double var5 = var0 - var4[0];
      double var7 = var2 - var4[1];
      return var5 * var5 + var7 * var7;
   }

   public float WrfpyZlEug5T() {
      return Math.max(58.0F, this.pNbdRH() - 6.0F - 12.0F);
   }

   private static String[] WdTICdw(boolean var0) {
      return var0 ? RIGHT_MODULES : LEFT_MODULES;
   }

   public static HELucYJkuibR LFjVeuFvUnk(Setting<?> var0) {
      return switch (var0.getType()) {
         case BOOLEAN -> HELucYJkuibR.BOOL;
         case NUMBER -> HELucYJkuibR.NUMBER;
         case MODE -> HELucYJkuibR.MODE;
         case COLOR -> HELucYJkuibR.COLOR;
         case BUTTON -> HELucYJkuibR.BUTTON;
         default -> HELucYJkuibR.READONLY;
      };
   }

   public void aXQveofZL(float var1, float var2, String var3, int var4) {
      GuiRenderUtil.text(FontFamily.INTER_MEDIUM, var3, var1, var2 + 1.5F, 7.5F, var4);
   }

   public float vPj1FQtt(int var1) {
      return this.pNbdRH() + 16.0F + var1 * 18.0F;
   }

   public static void ZwQY1uB(StringSetting var0, double var1) {
      var0.setValue(Math.clamp(var1, var0.getMin(), var0.getMax()));
   }

   public void KbmnKh(float var1, float var2, String var3) {
      GuiRenderUtil.text(FontFamily.INTER_SEMI, var3, var1 + 8.0F, var2 + 4.25F + 0.5F, 7.5F, ColorUtil.rgba(238, 240, 246, 255));
      GuiRenderUtil.rect(var1 + 8.0F, var2 + 16.0F - 0.6F, 132.0F, 0.6F, ColorUtil.rgba(64, 64, 72, 215));
   }

   public boolean YxKFIwLB(double var1, double var3, float[] var5) {
      float[] var6 = this.Qr9oItssX5O(var5);
      return var1 >= var6[0] && var1 <= var6[0] + var6[2] && var3 >= var6[1] && var3 <= var6[1] + var6[3];
   }

   public void ZI4ftb(float var1, float var2, float var3, float var4) {
      GuiRenderUtil.rect(var1, var2, var3, var4, 6.0F, ColorUtil.rgba(10, 10, 13, 228));
      GuiRenderUtil.outline(var1, var2, var3, var4, 6.0F, 0.8F, ColorUtil.rgba(66, 66, 74, 234));
   }

   public boolean shouldPause() {
      return false;
   }

   public boolean keyPressed(KeyInput var1) {
      if (var1.key() == 256) {
         this.close();
         return true;
      } else {
         return super.keyPressed(var1);
      }
   }

   public float MpuHyGxYewF(boolean var1) {
      return var1 ? this.width - 12.0F - 148.0F : 12.0F;
   }

   public static void xb3yJY1zU(StringSetting var0, double var1) {
      double var3 = var0.getMax() - var0.getMin();
      ZwQY1uB(var0, var0.getValue() + var3 * var1);
   }

   public void cLeYFz0EBhvg(float[] var1, float var2, int var3, boolean var4) {
      GuiRenderUtil.rect(var1[0], var1[1], var1[2], 3.0F, 1.5F, ColorUtil.rgba(255, 255, 255, 20));
      GuiRenderUtil.rect(var1[0], var1[1], Math.max(3.0F, var1[2] * var2), 3.0F, 1.5F, var3);
      if (var4) {
         float var5 = 4.5F;
         GuiRenderUtil.rect(
            var1[0] + var1[2] * var2 - var5 * 0.5F, var1[1] + 1.5F - var5 * 0.5F, var5, var5, var5 * 0.5F, ColorUtil.rgba(245, 246, 250, 255)
         );
      }
   }

   public boolean mouseDragged(Click var1, double var2, double var4) {
      HandtweakerModule var6 = HandtweakerModule.getInstance();
      if (var6 == null) {
         return false;
      }

      double var7 = var1.x();
      double var9 = var1.y();
      if (this.settingDragRow != null) {
         boolean var14 = this.settingDragPanelX > this.width * 0.5F;
         float var15 = 132.0F - (this.wowCUJ8Alh(var14) > 0.0F ? 6.0F : 0.0F);
         this.ubqeFp4kpJ(this.settingDragRow, this.settingDragPanelX, this.w1iHoj7() + this.settingDragRow.y - this.BibgXsKM7b(var14), var15, var7);
         return true;
      }

      if (this.handDragRow >= 0) {
         this.minxYX(var6.all(this.handDragRight)[this.handDragRow], var7, this.MpuHyGxYewF(this.handDragRight));
         return true;
      }

      if (this.grabbing) {
         float[] var11 = var6.projectHand(this.grabbingRight, this.width, this.height);
         if (var11 == null) {
            xb3yJY1zU(var6.x(this.grabbingRight), var2 / 320.0);
            xb3yJY1zU(var6.y(this.grabbingRight), -var4 / 320.0);
            return true;
         } else {
            this.perUnitX = var11[2];
            this.perUnitY = var11[3];
            StringSetting var12 = var6.x(this.grabbingRight);
            StringSetting var13 = var6.y(this.grabbingRight);
            ZwQY1uB(var12, var12.getValue() + (var7 - this.grabOffsetX - var11[0]) / this.perUnitX);
            ZwQY1uB(var13, var13.getValue() + (var9 - this.grabOffsetY - var11[1]) / this.perUnitY);
            return true;
         }
      } else {
         return super.mouseDragged(var1, var2, var4);
      }
   }

   public void DIrOl3usoik(HandtweakerModule var1, boolean var2, int var3, int var4, int var5) {
      float var6 = this.MpuHyGxYewF(var2);
      float var7 = this.pNbdRH();
      float var8 = this.vXRf48Bw1P();
      this.ZI4ftb(var6, var7, 148.0F, var8);
      this.KbmnKh(var6, var7, var2 ? "Right hand" : "Left hand");
      StringSetting[] var9 = var1.all(var2);

      for (int var10 = 0; var10 < var9.length; var10++) {
         float var11 = this.vPj1FQtt(var10);
         StringSetting var12 = var9[var10];
         this.aXQveofZL(var6 + 8.0F, var11, HAND_LABELS[var10], ColorUtil.rgba(168, 171, 181, 255));
         this.RYdqZ4RJA6(var6, var11, hUEnjnm2(var12.getValue()), ColorUtil.rgba(230, 233, 240, 255));
         float[] var13 = this.OJB51OsUeupD(var6, var11, 18.0F, 0.0F, 0.0F);
         this.cLeYFz0EBhvg(var13, (float)SkXwRSH(var12), var5, true);
      }

      float[] var14 = this.O99yH3mWd(var2);
      this.F6kLiQ(var14, var2 ? "Reset right" : "Reset left", ArrQcr(var3, var4, var14), var5);
   }

   public float[] Qr9oItssX5O(float[] var1) {
      float var2 = Math.max(24.0F, Math.abs(var1[2]) * 0.38F);
      float var3 = Math.max(24.0F, Math.abs(var1[3]) * 0.34F);
      var2 = Math.min(var2, this.width * 0.35F);
      var3 = Math.min(var3, this.height * 0.4F);
      return new float[]{var1[0] - var2, var1[1] - var3, var2 * 2.0F, var3 * 2.0F};
   }

   public void ILBXv8VQXX5(kOTesuUal5NW var1, float var2, float var3, float var4, boolean var5, int var6) {
      boolean var7 = var1.module == null;
      boolean var8 = !var7 && var1.module.isEnabled();
      boolean var9 = !var7 && var1.label.equals(this.expandedModule);
      if (var5 && !var7) {
         GuiRenderUtil.rect(var2 + 3.0F, var3 + 1.0F, var4 + 16.0F - 6.0F, var1.h - 2.0F, 3.0F, ColorUtil.rgba(255, 255, 255, 16));
      }

      if (var9) {
         GuiRenderUtil.rect(var2 + 3.0F, var3 + 3.0F, 2.0F, var1.h - 6.0F, 1.0F, var6);
      }

      int var10 = var7 ? ColorUtil.rgba(108, 110, 118, 255) : (!var5 && !var9 ? ColorUtil.rgba(178, 181, 191, 255) : ColorUtil.rgba(240, 242, 248, 255));
      GuiRenderUtil.text(FontFamily.INTER_SEMI, var1.label, var2 + 8.0F + 4.0F, var3 + (var1.h - 7.0F) * 0.5F + 0.5F, 7.0F, var10);
      GuiRenderUtil.text(FontFamily.INTER_MEDIUM, var9 ? "-" : "+", var2 + 8.0F - 1.0F, var3 + (var1.h - 7.0F) * 0.5F + 0.5F, 7.0F, var10);
      if (!var7) {
         this.FXeFigJl7I1K(var2 + 8.0F + var4 - 14.0F, var3 + (var1.h - 7.0F) * 0.5F, 14.0F, 7.0F, var8, var6);
      }
   }

   public boolean mouseReleased(Click var1) {
      this.handDragRow = -1;
      this.grabbing = false;
      this.settingDragRow = null;
      return super.mouseReleased(var1);
   }

   public float wowCUJ8Alh(boolean var1) {
      return Math.max(0.0F, this.S3DgwgSd1j1k(var1) - this.RJbcQ0Dn());
   }

   public void eppE1dwS(kOTesuUal5NW var1, float var2, float var3, float var4, double var5, int var7) {
      switch (var1.kind) {
         case READONLY:
            ModeSetting var12 = (ModeSetting)var1.setting;
            var12.setValue(!Boolean.TRUE.equals(var12.getValue()));
            break;
         case BOOL:
         case NUMBER:
            this.settingDragRow = var1;
            this.settingDragPanelX = var2;
            this.ubqeFp4kpJ(var1, var2, var3, var4, var5);
            break;
         case MODE:
            KeybindSetting var8 = (KeybindSetting)var1.setting;
            List var9 = var8.getModes();
            if (var9.isEmpty()) {
               return;
            }

            int var10 = Math.max(0, var9.indexOf(var8.getValue()));
            int var11 = var7 == 1 ? (var10 - 1 + var9.size()) % var9.size() : (var10 + 1) % var9.size();
            var8.setValue((String)var9.get(var11));
            break;
         case BUTTON:
            ((ColorSetting)var1.setting).press();
      }
   }

   public void ozgcwKzbKvu3(DrawContext var1, boolean var2, int var3, int var4, int var5) {
      float var6 = this.MpuHyGxYewF(var2);
      float var7 = 12.0F;
      float var8 = this.WrfpyZlEug5T();
      float var9 = this.w1iHoj7();
      float var10 = this.RJbcQ0Dn();
      this.ZI4ftb(var6, var7, 148.0F, var8);
      this.KbmnKh(var6, var7, var2 ? "Hand FX" : "Hand modules");
      float var11 = this.BibgXsKM7b(var2);
      float var12 = this.wowCUJ8Alh(var2);
      float var13 = 132.0F - (var12 > 0.0F ? 6.0F : 0.0F);
      GuiRenderUtil.pushScissor(var1, var6, var9, 148.0F, var10);

      for (kOTesuUal5NW var15 : this.PFSHQT6qMh(var2)) {
         float var16 = var9 + var15.y - var11;
         if (!(var16 + var15.h < var9) && !(var16 > var9 + var10)) {
            boolean var17 = var3 >= var6 && var3 <= var6 + 148.0F && var4 >= var16 && var4 < var16 + var15.h && var4 >= var9 && var4 < var9 + var10;
            if (var15.kind == HELucYJkuibR.MODULE) {
               this.ILBXv8VQXX5(var15, var6, var16, var13, var17, var5);
            } else {
               this.WKP6VYYv2IhY(var15, var6, var16, var13, var17, var5);
            }
         }
      }

      GuiRenderUtil.popScissor(var1);
      if (var12 > 0.0F) {
         float var18 = var6 + 148.0F - 8.0F - 3.0F;
         float var19 = Math.max(14.0F, var10 * (var10 / (var10 + var12)));
         float var20 = var9 + var11 / var12 * (var10 - var19);
         GuiRenderUtil.rect(var18, var9, 3.0F, var10, 1.5F, ColorUtil.rgba(255, 255, 255, 16));
         GuiRenderUtil.rect(var18, var20, 3.0F, var19, 1.5F, ColorUtil.rgba(255, 255, 255, 62));
      }
   }

   public void F6kLiQ(float[] var1, String var2, boolean var3, int var4) {
      GuiRenderUtil.rect(var1[0], var1[1], var1[2], var1[3], 4.0F, var3 ? ColorUtil.withAlpha(var4, 60) : ColorUtil.rgba(255, 255, 255, 16));
      GuiRenderUtil.outline(var1[0], var1[1], var1[2], var1[3], 4.0F, 0.8F, var3 ? ColorUtil.withAlpha(var4, 190) : ColorUtil.rgba(255, 255, 255, 28));
      float var5 = 7.5F;
      float var6 = GuiRenderUtil.textWidth(FontFamily.INTER_SEMI, var2, var5);
      GuiRenderUtil.text(
         FontFamily.INTER_SEMI, var2, var1[0] + (var1[2] - var6) * 0.5F, var1[1] + (var1[3] - var5) * 0.5F + 0.5F, var5, ColorUtil.rgba(238, 240, 246, 255)
      );
   }

   public void WKP6VYYv2IhY(kOTesuUal5NW var1, float var2, float var3, float var4, boolean var5, int var6) {
      float var7 = var2 + 8.0F + 10.0F;
      float var8 = var2 + 8.0F + var4;
      boolean var9 = var1.kind == HELucYJkuibR.NUMBER || var1.kind == HELucYJkuibR.COLOR;
      float var10 = var9 ? var3 + 3.0F : var3 + (var1.h - 7.0F) * 0.5F + 0.5F;
      int var11 = var5 ? ColorUtil.rgba(226, 229, 237, 255) : ColorUtil.rgba(160, 163, 173, 255);
      if (var5) {
         GuiRenderUtil.rect(var2 + 4.0F + 1.5F + 2.0F, var3, var8 - var2 - 4.0F - 1.5F - 2.0F, var1.h, 3.0F, ColorUtil.rgba(255, 255, 255, 12));
      }

      GuiRenderUtil.rect(var2 + 4.0F, var3, 1.5F, var1.h, ColorUtil.withAlpha(var6, var5 ? 120 : 58));
      GuiRenderUtil.text(FontFamily.INTER_MEDIUM, var1.label, var7, var10, 7.0F, var11);
      switch (var1.kind) {
         case READONLY:
            boolean var21 = Boolean.TRUE.equals(((ModeSetting)var1.setting).getValue());
            this.FXeFigJl7I1K(var8 - 14.0F, var3 + (var1.h - 7.5F) * 0.5F, 14.0F, 7.5F, var21, var6);
            break;
         case BOOL:
            StringSetting var20 = (StringSetting)var1.setting;
            this.Upm3ClZeyS(
               var8,
               var3 + 3.0F - (var1.h - 10.0F) * 0.5F,
               var1.h,
               hUEnjnm2(var20.getValue()),
               ColorUtil.rgba(255, 255, 255, 16),
               ColorUtil.rgba(230, 233, 240, 255)
            );
            this.cLeYFz0EBhvg(this.YIDhNPq(var1, var2, var3, var4), (float)SkXwRSH(var20), var6, true);
            break;
         case MODE:
            this.Upm3ClZeyS(
               var8,
               var3,
               var1.h,
               String.valueOf(var1.setting.getValue()),
               var5 ? ColorUtil.withAlpha(var6, 46) : ColorUtil.rgba(255, 255, 255, 16),
               var5 ? ColorUtil.withAlpha(var6, 255) : ColorUtil.rgba(228, 231, 238, 255)
            );
            break;
         case NUMBER:
            Color var19 = ((ListSetting)var1.setting).getValue();
            float var22 = 9.0F;
            GuiRenderUtil.rect(var8 - var22, var3 + 2.5F, var22, var22, 2.5F, ColorUtil.withAlpha(var19.getRGB(), 255));
            GuiRenderUtil.outline(var8 - var22, var3 + 2.5F, var22, var22, 2.5F, 0.7F, ColorUtil.rgba(255, 255, 255, 40));
            float[] var14 = this.YIDhNPq(var1, var2, var3, var4);
            byte var15 = 16;
            float var16 = var14[2] / var15;

            for (int var17 = 0; var17 < var15; var17++) {
               GuiRenderUtil.rect(
                  var14[0] + var17 * var16, var14[1], var16 + 0.6F, 3.0F, ColorUtil.withAlpha(Color.HSBtoRGB((float)var17 / var15, 0.85F, 1.0F), 255)
               );
            }

            float[] var23 = Color.RGBtoHSB(var19.getRed(), var19.getGreen(), var19.getBlue(), null);
            float var18 = 4.5F;
            GuiRenderUtil.rect(
               var14[0] + var14[2] * var23[0] - var18 * 0.5F, var14[1] + 1.5F - var18 * 0.5F, var18, var18, var18 * 0.5F, ColorUtil.rgba(245, 246, 250, 255)
            );
            break;
         case BUTTON:
            this.Upm3ClZeyS(
               var8,
               var3,
               var1.h,
               "run",
               var5 ? ColorUtil.withAlpha(var6, 60) : ColorUtil.rgba(255, 255, 255, 16),
               var5 ? ColorUtil.withAlpha(var6, 255) : ColorUtil.rgba(196, 199, 208, 255)
            );
            break;
         default:
            String var12 = ASvz1XAv(var1.setting);
            float var13 = GuiRenderUtil.textWidth(FontFamily.INTER_MEDIUM, var12, 6.5F);
            GuiRenderUtil.text(FontFamily.INTER_MEDIUM, var12, var8 - var13, var3 + (var1.h - 6.5F) * 0.5F + 0.5F, 6.5F, ColorUtil.rgba(124, 127, 136, 255));
      }
   }

   public float S3DgwgSd1j1k(boolean var1) {
      List var2 = this.PFSHQT6qMh(var1);
      if (var2.isEmpty()) {
         return 0.0F;
      }

      kOTesuUal5NW var3 = (kOTesuUal5NW)var2.get(var2.size() - 1);
      return var3.y + var3.h;
   }

   public float[] YIDhNPq(kOTesuUal5NW var1, float var2, float var3, float var4) {
      float var5 = var2 + 8.0F + 10.0F;
      float var6 = var4 - 10.0F;
      return new float[]{var5, var3 + var1.h - 3.0F - 5.0F, Math.max(4.0F, var6)};
   }

   public float[] O99yH3mWd(boolean var1) {
      return new float[]{this.MpuHyGxYewF(var1), this.pNbdRH() + this.vXRf48Bw1P() + 6.0F, 148.0F, 18.0F};
   }

   public static String hUEnjnm2(double var0) {
      return Math.abs(var0 - Math.rint(var0)) < 0.005
         ? String.valueOf((int)Math.rint(var0))
         : String.format(Locale.ROOT, "%.2f", var0);
   }

   public List<kOTesuUal5NW> PFSHQT6qMh(boolean var1) {
      ArrayList var2 = new ArrayList();
      float var3 = 0.0F;

      for (String var7 : WdTICdw(var1)) {
         Module var8 = mlZLYNc(var7);
         var2.add(new kOTesuUal5NW(HELucYJkuibR.MODULE, var3, 18.0F, var8, null, var7));
         var3 += 18.0F;
         if (var8 != null && var7.equals(this.expandedModule)) {
            for (Setting var10 : var8.getSettings()) {
               if (var10.isVisible()) {
                  HELucYJkuibR var11 = LFjVeuFvUnk(var10);
                  float var12 = var11 != HELucYJkuibR.NUMBER && var11 != HELucYJkuibR.COLOR ? 16.0F : 23.0F;
                  var2.add(new kOTesuUal5NW(var11, var3, var12, var8, var10, var10.getName()));
                  var3 += var12;
               }
            }

            var3 += 2.0F;
         }
      }

      return var2;
   }

   public static double SkXwRSH(StringSetting var0) {
      double var1 = var0.getMax() - var0.getMin();
      return var1 <= 0.0 ? 0.0 : Math.clamp((var0.getValue() - var0.getMin()) / var1, 0.0, 1.0);
   }

   public float[] OJB51OsUeupD(float var1, float var2, float var3, float var4, float var5) {
      float var6 = var1 + 8.0F + var4;
      float var7 = 132.0F - var4 - var5;
      return new float[]{var6, var2 + var3 - 3.0F - 3.5F, Math.max(4.0F, var7)};
   }

   public float RJbcQ0Dn() {
      return this.WrfpyZlEug5T() - 16.0F - 4.0F - 4.0F;
   }

   public static boolean ArrQcr(double var0, double var2, float[] var4) {
      return var0 >= var4[0] && var0 <= var4[0] + var4[2] && var2 >= var4[1] && var2 <= var4[1] + var4[3];
   }

   public float[] uFwAlTB() {
      float var1 = 140.0F;
      return new float[]{this.width * 0.5F - var1 * 0.5F, this.height - 12.0F - 18.0F, var1, 18.0F};
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (var7 == 0.0) {
         return false;
      }

      for (boolean var12 : new boolean[]{false, true}) {
         float var13 = this.MpuHyGxYewF(var12);
         if (var1 >= var13 && var1 <= var13 + 148.0F && var3 >= 12.0 && var3 <= 12.0F + this.WrfpyZlEug5T()) {
            int var14 = var12 ? 1 : 0;
            this.moduleScroll[var14] = Math.clamp(this.moduleScroll[var14] - (float)var7 * 14.0F, 0.0F, this.wowCUJ8Alh(var12));
            return true;
         }
      }

      HandtweakerModule var15 = HandtweakerModule.getInstance();
      if (var15 == null) {
         return false;
      }

      boolean var16 = var1 >= this.width * 0.5;
      StringSetting var17 = var15.z(var16);
      xb3yJY1zU(var17, var7 * var17.getStep() * 2.0 / (var17.getMax() - var17.getMin()));
      return true;
   }

   public void FXeFigJl7I1K(float var1, float var2, float var3, float var4, boolean var5, int var6) {
      GuiRenderUtil.rect(var1, var2, var3, var4, var4 * 0.5F, var5 ? ColorUtil.withAlpha(var6, 222) : ColorUtil.rgba(255, 255, 255, 22));
      float var7 = var4 - 2.6F;
      float var8 = var5 ? var1 + var3 - var7 - 1.3F : var1 + 1.3F;
      GuiRenderUtil.rect(var8, var2 + 1.3F, var7, var7, var7 * 0.5F, var5 ? ColorUtil.rgba(250, 251, 255, 255) : ColorUtil.rgba(150, 152, 162, 255));
   }

   public float BibgXsKM7b(boolean var1) {
      int var2 = var1 ? 1 : 0;
      this.moduleScroll[var2] = Math.clamp(this.moduleScroll[var2], 0.0F, this.wowCUJ8Alh(var1));
      return this.moduleScroll[var2];
   }

   public float pNbdRH() {
      return Math.max(76.0F, this.height * 0.5F - this.vXRf48Bw1P() * 0.5F);
   }
}
