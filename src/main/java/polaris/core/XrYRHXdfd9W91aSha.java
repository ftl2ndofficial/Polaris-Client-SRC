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


@esYAbDw
@nGBvL
@dtp3NYrM8Z
@VaQXV
public final class XrYRHXdfd9W91aSha extends LjcgbSdTEnGHbJ8oG {
   public final UVidinZSMAYE7hXK slider;
   public final StringSetting number;

   public XrYRHXdfd9W91aSha(StringSetting var1) {
      super(var1);
      this.number = var1;
      this.slider = new UVidinZSMAYE7hXK(
            () -> (float)((var1.getValue() - var1.getMin()) / (var1.getMax() - var1.getMin())),
            var1x -> var1.setValue(var1.getMin() + var1x * (var1.getMax() - var1.getMin())),
            ThemeColors.OUTLINES_SMALL,
            AccentManager.getAccent(),
            ColorUtil.WHITE
         )
         .step((float)(var1.getStep() / (var1.getMax() - var1.getMin())));
   }

   @Override
   public float labelRight() {
      float var1 = 11.0F;
      String var2 = RYKMgff4LlJgokK.numberValue(this.number);
      float var3 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_REGULAR, var2, var1);
      float var4 = this.controlX() - 5 - var3 - 8.0F;
      Integer var5 = warningColor(this.setting);
      if (var5 != null) {
         var4 -= 17.0F;
      }

      return var4;
   }

   @Override
   public boolean click(int var1, int var2) {
      this.host.closeOtherRows(this);
      return this.slider.handleClick(var1, var2);
   }

   @Override
   public int labelColor() {
      return ThemeColors.TEXT_TEXT;
   }

   @Override
   public void renderExtras() {
      float var1 = 11.0F;
      float var2 = this.centeredTextY(this.rowY + 18.0F, var1);
      this.textRight(
         this.controlX() - 5, var2, var1, RYKMgff4LlJgokK.numberValue(this.number), ThemeColors.SECONDARY_DARK, this.rowAlpha, FontFamily.SF_PRO_REGULAR
      );
   }

   @Override
   public void renderControl() {
      this.slider.render(this.mouseX, this.mouseY);
   }

   @Override
   public boolean scroll(int var1, int var2, double var3) {
      return this.slider.handleScroll(var1, var2, var3);
   }

   @Override
   public void drag(int var1) {
      this.slider.drag(var1);
   }

   @Override
   public int controlWidth() {
      return 128;
   }

   @Override
   public int controlHeight() {
      return 16;
   }

   @Override
   public void placeControl(r7DHQIEpDxNakpKZ var1) {
      this.slider
         .place(var1, this.controlX(), this.controlY(), this.controlWidth(), this.controlHeight())
         .style(ThemeColors.OUTLINES_SMALL, controlAccent(this.setting), ColorUtil.WHITE)
         .alpha(this.rowAlpha);
   }

   @Override
   public void releasePointer() {
      this.slider.releasePointer();
   }
}
