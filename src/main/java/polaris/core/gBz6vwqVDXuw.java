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


import java.util.List;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;

@nGBvL
@SRt3sbY
public class gBz6vwqVDXuw {
   public float settingsProgress;
   public float rowWidth;
   public final List<wTtMjzFDowzSrcf> settings;
   public float rowY;
   public float rowClickWidth;
   public boolean rowInteractive;
   public final zxqxHGXdTV bindAnimation;
   public boolean binding;
   public float rowHeight;
   public boolean settingsExpanded;
   public final zxqxHGXdTV enabledAnimation;
   public final zxqxHGXdTV settingsAnimation = new zxqxHGXdTV();
   public float rowX;
   public final Module module;
   public float bindProgress;
   public float rowClickX;
   public float rowClickY;
   public final BindSetting bindSetting;
   public float rowClickHeight;
   public static final float OPTION_GAP = 1.0F;
   public static final float AFTER_OPTIONS_GAP = -2.0F;

   public gBz6vwqVDXuw(Module var1, List<wTtMjzFDowzSrcf> var2) {
      this.bindAnimation = new zxqxHGXdTV();
      this.enabledAnimation = new zxqxHGXdTV();
      this.module = var1;
      this.settings = var2 == null ? List.of() : var2;
      this.bindSetting = var1.getBindSetting();
      this.settingsAnimation.set(0.0);
      this.bindAnimation.set(0.0);
      this.enabledAnimation.set(var1.isEnabled() ? 1.0 : 0.0);
   }

   public boolean mouseDragged(Click var1, double var2, double var4) {
      if (this.hasSettings() && !(this.settingsProgress <= 0.01F)) {
         for (int var6 = this.settings.size() - 1; var6 >= 0; var6--) {
            wTtMjzFDowzSrcf var7 = this.settings.get(var6);
            if (var7.isVisibleForInteraction() && var7.mouseDragged(var1, var2, var4)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean mouseClickedRow(Click var1, boolean var2) {
      if (var1.button() == 2 && this.dENlMbSByz(var1.x(), var1.y())) {
         this.vFbNFJrfi8();
         return true;
      }

      if (this.binding) {
         if (var1.button() != 2) {
            this.Tdy5qxrfA(BGQxgKlDWAZ9mTia.mouse(var1.button()));
         }

         return true;
      } else if (var1.button() == 0 && this.dENlMbSByz(var1.x(), var1.y())) {
         this.module.toggle();
         return true;
      } else if (var1.button() == 1 && this.dENlMbSByz(var1.x(), var1.y()) && this.hasSettings()) {
         this.settingsExpanded = !this.settingsExpanded;
         this.settingsAnimation.run(this.settingsExpanded ? 1.0 : 0.0, 0.24, iWqUxwe7xRJ2JQOd.CUBIC_OUT);
         this.QK7ZsOIOBOae(null);
         return true;
      } else {
         return false;
      }
   }

   public boolean mouseClickedPopup(Click var1, boolean var2) {
      if (this.hasSettings() && !(this.settingsProgress <= 0.01F)) {
         boolean var3 = false;
         wTtMjzFDowzSrcf var4 = null;

         for (int var5 = this.settings.size() - 1; var5 >= 0; var5--) {
            wTtMjzFDowzSrcf var6 = this.settings.get(var5);
            if (var6.isVisibleForRender() && var6.hasOpenPopup()) {
               var3 = true;
               if (var6.wantsMousePriority(var1) && var6.mouseClicked(var1, var2)) {
                  var4 = var6;
                  break;
               }
            }
         }

         if (var4 != null) {
            this.QK7ZsOIOBOae(var4);
            return true;
         } else if (var3) {
            this.QK7ZsOIOBOae(null);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void vFbNFJrfi8() {
      this.binding = true;
      this.bindAnimation.run(1.0, 0.18, iWqUxwe7xRJ2JQOd.CUBIC_OUT);
      this.QK7ZsOIOBOae(null);
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      return this.mouseClickedSettings(var1, var2) ? true : this.mouseClickedRow(var1, var2);
   }

   public void updateAnimation() {
      this.settingsAnimation.run(this.settingsExpanded ? 1.0 : 0.0, 0.24, iWqUxwe7xRJ2JQOd.CUBIC_OUT, true);
      this.settingsAnimation.update();
      this.settingsProgress = this.settingsAnimation.get();
      this.bindAnimation.run(this.binding ? 1.0 : 0.0, 0.18, iWqUxwe7xRJ2JQOd.CUBIC_OUT, true);
      this.bindAnimation.update();
      this.bindProgress = this.bindAnimation.get();
      this.enabledAnimation.run(this.module.isEnabled() ? 1.0 : 0.0, 0.22, iWqUxwe7xRJ2JQOd.CUBIC_OUT, true);
      this.enabledAnimation.update();

      for (wTtMjzFDowzSrcf var2 : this.settings) {
         var2.updateVisibility();
      }
   }

   public void beginInteractionFrame() {
      this.rowInteractive = false;
      this.rowClickX = 0.0F;
      this.rowClickY = 0.0F;
      this.rowClickWidth = 0.0F;
      this.rowClickHeight = 0.0F;

      for (wTtMjzFDowzSrcf var2 : this.settings) {
         var2.resetInteractionFrame();
      }
   }

   public float yvhNAq() {
      float var1 = 0.0F;

      for (wTtMjzFDowzSrcf var3 : this.settings) {
         float var4 = var3.visibilityProgress();
         if (!(var4 <= 0.01F)) {
            var1 += (var3.getHeight() + 1.0F) * var4;
         }
      }

      return var1 <= 0.01F ? 0.0F : var1 + 1.0F;
   }

   public boolean keyPressed(KeyInput var1) {
      if (!this.binding) {
         if (this.hasSettings() && !(this.settingsProgress <= 0.01F)) {
            for (int var2 = this.settings.size() - 1; var2 >= 0; var2--) {
               wTtMjzFDowzSrcf var3 = this.settings.get(var2);
               if (var3.isVisibleForInteraction() && var3.keyPressed(var1)) {
                  return true;
               }
            }

            return false;
         } else {
            return false;
         }
      } else {
         if (var1.key() != 261 && var1.key() != 259 && var1.key() != 256) {
            this.Tdy5qxrfA(BGQxgKlDWAZ9mTia.keyboard(var1.key()));
         } else {
            this.Tdy5qxrfA(BGQxgKlDWAZ9mTia.NONE);
         }

         return true;
      }
   }

   public float renderSettings(DrawContext var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = this.renderSettingsBackground(var2, var3, var4, var5, var6, var7);
      this.renderSettingsContent(var1, var2, var3, var4, var5, var6, var7);
      return var8;
   }

   public void renderSettingsContent(DrawContext var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      if (this.hasSettings() && !(this.settingsProgress <= 0.01F)) {
         float var8 = var2 + 5.0F * var5;
         float var9 = var3 + 2.0F * var5;
         float var10 = var4 - 10.0F * var5;
         float var11 = this.yvhNAq();
         if (!(var11 <= 0.01F)) {
            float var12 = var11 * var5;
            float var13 = var12 * this.settingsProgress;
            float var14 = Math.max(0.0F, Math.min(var13, var7 - var9));
            if (!(var14 <= 0.0F)) {
               GuiRenderUtil.pushScissor(var1, var8, var9, var10, var14);

               try {
                  float var15 = var9;

                  for (wTtMjzFDowzSrcf var17 : this.settings) {
                     float var18 = var17.visibilityProgress();
                     float var19 = (var17.getHeight() + 1.0F) * var5;
                     if (var18 > 0.01F) {
                        var17.setFadeMultiplier(this.settingsProgress * var18);
                        float var20 = var15 - (1.0F - var18) * 5.0F * var5;
                        var17.render(var1, var2 + 6.0F * var5, var20, var4 / var5 - 12.0F, var5, var6);
                     }

                     var15 += var19 * var18;
                  }
               } finally {
                  GuiRenderUtil.popScissor(var1);
               }
            }
         }
      }
   }

   public void renderOverlay(DrawContext var1) {
      if (this.hasSettings() && !(this.settingsProgress <= 0.01F)) {
         for (wTtMjzFDowzSrcf var3 : this.settings) {
            float var4 = var3.visibilityProgress();
            if (!(var4 <= 0.01F)) {
               var3.setFadeMultiplier(this.settingsProgress * var4);
               var3.renderOverlay(var1);
            }
         }
      }
   }

   public float getAnimatedExtraHeight() {
      if (!this.hasSettings()) {
         return 0.0F;
      }

      float var1 = this.yvhNAq();
      return var1 <= 0.01F ? 0.0F : (var1 + -2.0F + 2.0F) * this.settingsProgress;
   }

   public void renderRow(float var1, float var2, float var3, float var4, float var5, float var6) {
      this.rowX = var1;
      this.rowY = var2;
      this.rowWidth = var3;
      this.rowHeight = var4 * var5;
      this.rowInteractive = var6 > 0.01F && var3 > 0.0F && this.rowHeight > 0.0F;
      float var7 = this.enabledAnimation.get();
      int var8 = Math.round(185.0F + 70.0F * var7);
      int var9 = this.WsUGmpg(var8, var8, var8, (int)(255.0F * (1.0F - this.bindProgress)), var6);
      float var10 = var1 + 11.0F * var5;
      float var11 = var2 + 5.3F * var5;
      float var12 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, this.module.getName(), 8.0F);
      float var13 = 3.0F * var5;
      this.rowClickX = var10;
      this.rowClickY = var11 - var13;
      this.rowClickWidth = var12;
      this.rowClickHeight = 8.0F + var13 * 2.0F;
      GuiRenderUtil.rect(
         var1 + 7.5F * var5,
         var2 + 6.5F * var5,
         1.0F * var5,
         8.0F * var5,
         0.0F,
         this.WsUGmpg(var8, var8, var8, (int)(50.0F * (1.0F - this.bindProgress)), var6)
      );
      GuiRenderUtil.text(FontFamily.SEMIBOLD, this.module.getName(), var10, var11, 8.0F, var9);
      if (this.hasSettings()) {
         String var14 = "...";
         float var15 = 9.0F;
         float var16 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var14, var15);
         GuiRenderUtil.text(FontFamily.SEMIBOLD, var14, var1 + var3 - var16 - 14.0F * var5, var2 + 2.5F * var5, var15, this.WsUGmpg(255, 255, 255, 210, var6));
      }

      if (this.bindProgress > 0.01F) {
         String var17 = this.SRaCdjuQukcp();
         float var18 = 8.0F;
         GuiRenderUtil.text(FontFamily.SEMIBOLD, var17, var10, var11, var18, this.WsUGmpg(255, 255, 255, (int)(255.0F * this.bindProgress), var6));
      }
   }

   public void Tdy5qxrfA(BGQxgKlDWAZ9mTia var1) {
      this.bindSetting.setValue(var1);
      this.binding = false;
      this.bindAnimation.run(0.0, 0.18, iWqUxwe7xRJ2JQOd.CUBIC_OUT);
   }

   public String SRaCdjuQukcp() {
      return !this.bindSetting.getValue().isBound() ? "..." : this.bindSetting.getValue().getDisplayName() + "...";
   }

   public void QK7ZsOIOBOae(wTtMjzFDowzSrcf var1) {
      for (wTtMjzFDowzSrcf var3 : this.settings) {
         if (var3 != var1) {
            var3.closePopup();
         }
      }
   }

   public void revealSettings() {
      if (this.hasSettings()) {
         this.settingsExpanded = true;
         this.settingsAnimation.run(1.0, 0.18, iWqUxwe7xRJ2JQOd.CUBIC_OUT);
      }
   }

   public int WsUGmpg(int var1, int var2, int var3, int var4, float var5) {
      return ColorUtil.rgba(var1, var2, var3, (int)(var4 * var5));
   }

   public boolean mouseClickedSettings(Click var1, boolean var2) {
      if (this.hasSettings() && !(this.settingsProgress <= 0.85F)) {
         wTtMjzFDowzSrcf var3 = null;

         for (wTtMjzFDowzSrcf var5 : this.settings) {
            if (var5.isVisibleForInteraction() && var5.wantsMousePriority(var1) && var5.mouseClicked(var1, var2)) {
               var3 = var5;
               break;
            }
         }

         if (var3 == null) {
            for (int var6 = this.settings.size() - 1; var6 >= 0; var6--) {
               wTtMjzFDowzSrcf var7 = this.settings.get(var6);
               if (var7.isVisibleForInteraction() && var7.mouseClicked(var1, var2)) {
                  var3 = var7;
                  break;
               }
            }
         }

         if (var3 != null) {
            this.QK7ZsOIOBOae(var3);
            return true;
         } else {
            this.QK7ZsOIOBOae(null);
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean charTyped(CharInput var1) {
      if (this.hasSettings() && !(this.settingsProgress <= 0.01F)) {
         for (int var2 = this.settings.size() - 1; var2 >= 0; var2--) {
            wTtMjzFDowzSrcf var3 = this.settings.get(var2);
            if (var3.isVisibleForInteraction() && var3.charTyped(var1)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean hasSettings() {
      return !this.settings.isEmpty();
   }

   public boolean mouseReleased(Click var1) {
      if (this.hasSettings() && !(this.settingsProgress <= 0.01F)) {
         for (int var2 = this.settings.size() - 1; var2 >= 0; var2--) {
            wTtMjzFDowzSrcf var3 = this.settings.get(var2);
            if (var3.isVisibleForInteraction() && var3.mouseReleased(var1)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean dENlMbSByz(double var1, double var3) {
      return this.rowInteractive
         && var1 >= this.rowClickX
         && var1 <= this.rowClickX + this.rowClickWidth
         && var3 >= this.rowClickY
         && var3 <= this.rowClickY + this.rowClickHeight;
   }

   public float renderSettingsBackground(float var1, float var2, float var3, float var4, float var5, float var6) {
      if (this.hasSettings() && !(this.settingsProgress <= 0.01F)) {
         float var7 = var1 + 5.0F * var4;
         float var8 = var2 + 2.0F * var4;
         float var9 = var3 - 10.0F * var4;
         float var10 = this.yvhNAq();
         if (var10 <= 0.01F) {
            return 0.0F;
         }

         float var11 = var10 * var4;
         float var12 = var11 * this.settingsProgress;
         float var13 = var5 * this.settingsProgress;
         float var14 = Math.max(0.0F, Math.min(var12, var6 - var8));
         float var15 = (var10 + -2.0F + 2.0F) * var4 * this.settingsProgress;
         if (var14 <= 0.0F) {
            return var15;
         }

         GuiRenderUtil.rect(var7, var8, var9, var14, 4.0F, this.WsUGmpg(128, 128, 128, (int)(25.0F * (1.0F - this.bindProgress)), var5));
         return var15;
      } else {
         return 0.0F;
      }
   }
}
