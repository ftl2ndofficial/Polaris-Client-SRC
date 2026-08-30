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


@Ml5nP
@dtp3NYrM8Z
@VaQXV
@esYAbDw
public final class ebLIUXAMVy {
   public float sliderProgress;
   public float saturation;
   public float sliderX;
   public float optionHeight;
   public float optionX;
   public float sliderY;
   public float hueY;
   public float rowWidth;
   public float optionWidth;
   public float hueX;
   public final sKLQwTagTtoIZm booleanAnimation;
   public float boxWidth;
   public float rowX;
   public float boxX;
   public String text;
   public float colorHeight;
   public float popupWidth;
   public final sKLQwTagTtoIZm colorPickerAnimation;
   public float popupHeight;
   public float boxHeight;
   public float hue;
   public int cursor;
   public float boxY;
   public float optionY;
   public final sKLQwTagTtoIZm expandAnimation = lg2iJxzWMkOQ8.createAnimation(180, lRPvEPWyeCfKmH.BACKWARDS);
   public float hueHeight;
   public float paletteX;
   public float hueWidth;
   public final Setting<?> setting;
   public float visibilityProgress;
   public int optionCount;
   public float rowHeight;
   public float sliderHeight;
   public float rowY;
   public float colorX;
   public boolean selectedAll;
   public float brightness;
   public boolean visible;
   public float sliderWidth;
   public boolean colorSynced;
   public float paletteSize;
   public float paletteY;
   public float colorY;
   public final sKLQwTagTtoIZm visibilityAnimation;
   public float popupY;
   public float colorWidth;
   public boolean expanded;
   public float popupX;

   public ebLIUXAMVy(Setting<?> var1) {
      this.booleanAnimation = lg2iJxzWMkOQ8.createAnimation(180, lRPvEPWyeCfKmH.BACKWARDS);
      this.colorPickerAnimation = lg2iJxzWMkOQ8.createAnimation(180, lRPvEPWyeCfKmH.BACKWARDS);
      this.text = "";
      this.saturation = 1.0F;
      this.brightness = 1.0F;
      this.setting = var1;
      this.visibilityAnimation = lg2iJxzWMkOQ8.createAnimation(190, var1.isVisible() ? lRPvEPWyeCfKmH.FORWARDS : lRPvEPWyeCfKmH.BACKWARDS);
      this.visibilityProgress = var1.isVisible() ? 1.0F : 0.0F;
      if (var1 instanceof GroupSetting var2) {
         this.text = var2.getValue();
         this.cursor = this.text.length();
      }

      if (var1 instanceof StringSetting var7) {
         double var3 = var7.getMin();
         double var5 = var7.getMax();
         this.sliderProgress = var5 == var3 ? 0.0F : (float)((var7.getValue() - var3) / (var5 - var3));
      }

      if (var1 instanceof ModeSetting var8 && var8.getValue()) {
         this.booleanAnimation.setDirection(lRPvEPWyeCfKmH.FORWARDS);
         this.booleanAnimation.reset();
      }
   }

   public void slider(float var1, float var2, float var3, float var4) {
      this.sliderX = var1;
      this.sliderY = var2;
      this.sliderWidth = var3;
      this.sliderHeight = var4;
   }

   public void options(float var1, float var2, float var3, float var4, int var5) {
      this.optionX = var1;
      this.optionY = var2;
      this.optionWidth = var3;
      this.optionHeight = var4;
      this.optionCount = var5;
   }

   public void box(float var1, float var2, float var3, float var4) {
      this.boxX = var1;
      this.boxY = var2;
      this.boxWidth = var3;
      this.boxHeight = var4;
   }

   public void row(float var1, float var2, float var3, float var4) {
      this.rowX = var1;
      this.rowY = var2;
      this.rowWidth = var3;
      this.rowHeight = var4;
      this.visible = true;
   }
}
