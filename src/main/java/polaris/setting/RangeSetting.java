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


import java.awt.Color;
import java.util.List;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;

@esYAbDw
@dtp3NYrM8Z
@Ml5nP
@SRt3sbY
@nGBvL
public abstract class RangeSetting<T extends Setting<?>> {
   public final ebLIUXAMVy state;
   public final T setting;

   public RangeSetting(T var1) {
      this.setting = (T)var1;
      this.state = new ebLIUXAMVy(var1);
   }

   public ebLIUXAMVy state() {
      return this.state;
   }

   public boolean alive() {
      return this.setting.isVisible() || this.state.visibilityProgress > 0.01F;
   }

   public boolean hasDescription() {
      return !this.setting.getDescription().isBlank();
   }

   public List<String> descriptionLines(XUkVOzMB6JtuxT7pO5 var1, float var2) {
      return this.hasDescription() ? var1.wrapText(FontFamily.SEMIBOLD, this.setting.getDescription(), 5.0F, var2, 2) : List.of();
   }

   public void renderFloatingOverlay(DrawContext var1, XUkVOzMB6JtuxT7pO5 var2) {
   }

   public T setting() {
      return this.setting;
   }

   public float descriptionOffset(XUkVOzMB6JtuxT7pO5 var1, float var2) {
      return this.descriptionOffset(this.descriptionLines(var1, var2).size());
   }

   public boolean charTyped(CharInput var1, XUkVOzMB6JtuxT7pO5 var2) {
      return false;
   }

   public boolean mouseClicked(Click var1, boolean var2, XUkVOzMB6JtuxT7pO5 var3) {
      return false;
   }

   public void markRow(float var1, float var2, float var3) {
      this.state.row(var1 + 8.0F, var2, 162.0F, var3);
   }

   public void hide() {
      this.state.visible = false;
   }

   public boolean mouseDragged(Click var1, double var2, double var4, XUkVOzMB6JtuxT7pO5 var6) {
      return false;
   }

   public float animatedHeight(XUkVOzMB6JtuxT7pO5 var1) {
      return this.height(var1) * this.state.visibilityProgress;
   }

   public float descriptionOffset(int var1) {
      return var1 <= 0 ? 0.0F : 7.0F + (var1 - 1) * 5.5F;
   }

   public boolean mouseClickedOverlay(Click var1, XUkVOzMB6JtuxT7pO5 var2) {
      return false;
   }

   public void renderNameAndDescription(DrawContext var1, XUkVOzMB6JtuxT7pO5 var2, float var3, float var4, float var5, float var6) {
      var2.renderClippedText(var1, FontFamily.SEMIBOLD, this.setting.getName(), var3, var4, var5, 6.0F, new Color(225, 225, 225, 255).getRGB());
      List var7 = this.descriptionLines(var2, var6);
      if (!var7.isEmpty()) {
         var2.renderWrappedText(var1, FontFamily.SEMIBOLD, var7, var3, var4 + 8.5F, var6, 5.0F, 5.5F, new Color(145, 145, 145, 190).getRGB());
      }
   }

   public boolean keyPressed(KeyInput var1, XUkVOzMB6JtuxT7pO5 var2) {
      return false;
   }

   public abstract float height(XUkVOzMB6JtuxT7pO5 var1);

   public abstract int order();

   public float layoutHeight(XUkVOzMB6JtuxT7pO5 var1) {
      return this.height(var1);
   }

   public boolean mouseReleased(Click var1, XUkVOzMB6JtuxT7pO5 var2) {
      return false;
   }

   public void renderOverlay(DrawContext var1, XUkVOzMB6JtuxT7pO5 var2) {
   }

   public float animatedLayoutHeight(XUkVOzMB6JtuxT7pO5 var1) {
      return this.layoutHeight(var1) * this.state.visibilityProgress;
   }

   public boolean visible() {
      return this.setting.isVisible();
   }

   public abstract void render(DrawContext var1, XUkVOzMB6JtuxT7pO5 var2, float var3, float var4, int var5, int var6);

   public void renderAnimated(DrawContext var1, XUkVOzMB6JtuxT7pO5 var2, float var3, float var4, int var5, int var6) {
      float var7 = this.state.visibilityProgress;
      if (!(var7 <= 0.01F)) {
         float var8 = this.height(var2);
         float var9 = Math.max(0.0F, var8 * var7);
         float var10 = (1.0F - var7) * -5.0F;
         GuiRenderUtil.pushScissor(var1, var3, var4 - 4.0F, 180.0F, var9 + 8.0F);
         float var11 = var2.visualAlpha();
         var2.setVisualAlpha(var11 * var7);
         this.render(var1, var2, var3, var4 + var10, var5, var6);
         var2.setVisualAlpha(var11);
         GuiRenderUtil.popScissor(var1);
         this.state.visible = this.setting.isVisible() && var7 > 0.55F;
      }
   }

   public void updateVisibility() {
      this.state.visibilityAnimation.setDirection(this.setting.isVisible() ? lRPvEPWyeCfKmH.FORWARDS : lRPvEPWyeCfKmH.BACKWARDS);
      this.state.visibilityProgress = Math.max(0.0F, Math.min(1.0F, this.state.visibilityAnimation.getOutput().floatValue()));
   }
}
