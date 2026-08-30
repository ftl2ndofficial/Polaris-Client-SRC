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


import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;

@SRt3sbY
@VaQXV
public abstract class wTtMjzFDowzSrcf {
   public float fadeMultiplier;
   public float width;
   public float scale;
   public float alpha;
   public BooleanSupplier visibleSupplier;
   public boolean interactiveThisFrame;
   public final Map<String, zxqxHGXdTV> textScrollAnimations;
   public float y;
   public float height;
   public float animationAlpha;
   public static final float HEIGHT = 22.0F;
   public float x;
   public final zxqxHGXdTV visibilityAnimation = new zxqxHGXdTV();
   public final String name;

   public wTtMjzFDowzSrcf(String var1) {
      this.textScrollAnimations = new HashMap<>();
      this.visibleSupplier = () -> true;
      this.fadeMultiplier = 1.0F;
      this.name = var1;
      this.visibilityAnimation.set(1.0);
   }

   public float textWidth(String var1, float var2) {
      return GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var1, var2);
   }

   public boolean mouseDragged(Click var1, double var2, double var4) {
      return false;
   }

   public void renderGlassControl(float var1, float var2, float var3, float var4, float var5, float var6) {
      GuiRenderUtil.glass(
         var1,
         var2,
         var3,
         var4,
         var5,
         this.color(255, 255, 255, 72, var6),
         0.64F * var6,
         42.0F,
         this.color(255, 255, 255, 150, var6),
         0.16F * var6,
         true,
         0.22F,
         0.003F,
         1.0F,
         0.0F
      );
      GuiRenderUtil.glassOutline(
         var1,
         var2,
         var3,
         var4,
         var5,
         0.5F,
         this.color(255, 255, 255, 176, var6),
         1.0F,
         35.0F,
         this.color(168, 168, 174, 118, var6),
         0.42F * var6,
         false,
         0.45F,
         0.0015F,
         1.0F,
         0.0F
      );
   }

   public void setSetting(Setting<?> var1) {
      if (var1 == null) {
         this.setVisibleSupplier(null);
      } else {
         this.setVisibleSupplier(var1::isVisible);
      }
   }

   public boolean keyPressed(KeyInput var1) {
      return false;
   }

   public int color(int var1, int var2, int var3, int var4, float var5) {
      return ColorUtil.rgba(var1, var2, var3, (int)(var4 * var5));
   }

   public void renderOverlay(DrawContext var1) {
   }

   public void renderGuiIcon(String var1, float var2, float var3, float var4, float var5) {
      GuiRenderUtil.text(FontFamily.GUI_ICONS, var1, var2, var3, var4 * var5, this.iconColor());
   }

   public void setVisibleSupplier(BooleanSupplier var1) {
      this.visibleSupplier = var1 == null ? () -> true : var1;
      this.visibilityAnimation.set(this.visibleSupplier.getAsBoolean() ? 1.0 : 0.0);
   }

   public void updateVisibility() {
      boolean var1 = this.visibleSupplier.getAsBoolean();
      this.visibilityAnimation.run(var1 ? 1.0 : 0.0, 0.2, iWqUxwe7xRJ2JQOd.CUBIC_OUT, true);
      this.visibilityAnimation.update();
      if (!var1) {
         this.closePopup();
      }
   }

   public void resetInteractionFrame() {
      this.interactiveThisFrame = false;
   }

   public boolean isVisibleForRender() {
      return this.visibilityProgress() > 0.01F;
   }

   public float visibilityProgress() {
      return this.clamp(this.visibilityAnimation.get(), 0.0F, 1.0F);
   }

   public boolean mouseReleased(Click var1) {
      return false;
   }

   public abstract void renderControl(DrawContext var1, float var2, float var3, float var4, float var5, float var6, float var7);

   public boolean charTyped(CharInput var1) {
      return false;
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      return false;
   }

   public void renderScrollingText(
      DrawContext var1,
      String var2,
      String var3,
      float var4,
      float var5,
      float var6,
      int var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15
   ) {
      if (var3 != null && !var3.isEmpty() && !(var10 <= 0.25F) && !(var11 <= 0.25F)) {
         float var16 = this.textWidth(var3, var6);
         float var17 = Math.max(0.0F, var16 - var10 + 3.0F * this.scale);
         zxqxHGXdTV var18 = this.textScrollAnimations.computeIfAbsent(var2, var0 -> {
            zxqxHGXdTV var1x = new zxqxHGXdTV();
            var1x.set(0.0);
            return var1x;
         });
         boolean var19 = var17 > 0.25F && this.hovered(B2cNyYWxuFhWtcmvL.mouseX(), B2cNyYWxuFhWtcmvL.mouseY(), var12, var13, var14, var15);
         float var20 = 0.0F;
         if (var19) {
            long var21 = Math.max(950L, 1200L + Math.round(var17 * 18.0F));
            var20 = (System.currentTimeMillis() / var21 & 1L) == 0L ? -var17 : 0.0F;
         }

         var18.run(var20, var19 ? 0.55 : 0.22, iWqUxwe7xRJ2JQOd.CUBIC_OUT, true);
         var18.update();
         float var25 = var18.get();
         float var22 = Math.min(10.0F * this.scale, Math.max(2.0F, var10 * 0.35F));
         float var23 = var17 > 0.25F && var25 < -0.4F ? 0.78F : 0.0F;
         float var24 = var17 > 0.25F && var25 > -var17 + 0.4F ? 0.88F : 0.0F;
         GuiRenderUtil.pushScissor(var1, var8, var9, var10, var11);
         if (!(var23 > 0.0F) && !(var24 > 0.0F)) {
            GuiRenderUtil.text(FontFamily.SEMIBOLD, var3, var4 + var25, var5, var6, var7);
         } else {
            GuiRenderUtil.textFade(FontFamily.SEMIBOLD, var3, var4 + var25, var5, var6, var7, var8, var8 + var10, var22, var23, var24);
         }

         GuiRenderUtil.popScissor(var1);
      }
   }

   public int mixColor(int var1, int var2, int var3, int var4, int var5, int var6, float var7, float var8) {
      float var9 = this.clamp(var7, 0.0F, 1.0F);
      int var10 = Math.round(var1 + (var4 - var1) * var9);
      int var11 = Math.round(var2 + (var5 - var2) * var9);
      int var12 = Math.round(var3 + (var6 - var3) * var9);
      return this.color(var10, var11, var12, 255, var8);
   }

   public void closePopup() {
   }

   public void setFadeMultiplier(float var1) {
      this.fadeMultiplier = this.clamp(var1, 0.0F, 1.0F);
   }

   public final void render(DrawContext var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = var4 * var5;
      float var8 = 22.0F * var5;
      this.x = var2;
      this.y = var3;
      this.width = var7;
      this.height = var8;
      this.scale = var5;
      this.animationAlpha = var6;
      this.alpha = var6 * this.fadeMultiplier;
      this.interactiveThisFrame = this.alpha > 0.01F && var7 > 0.0F && var8 > 0.0F;
      this.renderControl(var1, var2, var3, var7, var8, var5, this.alpha);
   }

   public int iconColor() {
      float var1 = this.alpha >= 0.98F ? 1.0F : this.alpha;
      return ColorUtil.rgba(175, 175, 175, Math.round(255.0F * var1));
   }

   public String name() {
      return this.name;
   }

   public float getHeight() {
      return 22.0F;
   }

   public int labelColor() {
      float var1 = this.alpha >= 0.98F ? 1.0F : this.alpha;
      return ColorUtil.rgba(255, 255, 255, Math.round(255.0F * var1));
   }

   public boolean isVisibleForInteraction() {
      return this.interactiveThisFrame && this.visibleSupplier.getAsBoolean() && this.visibilityProgress() > 0.85F;
   }

   public float clamp(float var1, float var2, float var3) {
      return Math.max(var2, Math.min(var3, var1));
   }

   public boolean wantsMousePriority(Click var1) {
      return false;
   }

   public boolean hovered(double var1, double var3, float var5, float var6, float var7, float var8) {
      return var1 >= var5 && var1 <= var5 + var7 && var3 >= var6 && var3 <= var6 + var8;
   }

   public void renderOptionLabel(DrawContext var1, String var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = Math.max(0.0F, var6 - var3);
      this.renderScrollingText(var1, "label:" + var2, this.name(), var3, var4, var5, this.labelColor(), var3, var7, var9, var8, var3, var7, var9, var8);
   }

   public boolean hasOpenPopup() {
      return false;
   }
}
