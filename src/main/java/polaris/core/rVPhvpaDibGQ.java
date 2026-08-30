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


@nGBvL
@SRt3sbY
@esYAbDw
public final class rVPhvpaDibGQ extends r7DHQIEpDxNakpKZ {
   public float backgroundRadius;
   public int disabledTint;
   public float alpha;
   public final Runnable action;
   public float mouseX;
   public int hoverTint;
   public boolean enabled;
   public Integer activeBackground;
   public int idleTint;
   public float iconSize = 16.0F;
   public Integer activeHoverBackground;
   public String icon;
   public boolean active;
   public int activeTint;
   public float mouseY;
   public Integer hoverBackground;

   public rVPhvpaDibGQ(String var1, float var2, Runnable var3) {
      this.backgroundRadius = 6.0F;
      this.idleTint = ThemeColors.ICON;
      this.hoverTint = ThemeColors.TEXT_TITLE;
      this.activeTint = ThemeColors.TEXT_TITLE;
      this.disabledTint = ThemeColors.ICON_GHOST;
      this.enabled = true;
      this.alpha = 1.0F;
      this.icon = var1;
      this.iconSize = var2;
      this.action = var3 == null ? () -> {} : var3;
   }

   public rVPhvpaDibGQ tint(int var1, int var2) {
      this.idleTint = var1;
      this.hoverTint = var2;
      return this;
   }

   public rVPhvpaDibGQ icon(String var1) {
      this.icon = var1;
      return this;
   }

   public void render(float var1, float var2) {
      this.mouseX = var1;
      this.mouseY = var2;
      boolean var3 = this.hovered();
      Integer var4 = this.xRnLmxaIKG(var3);
      if (var4 != null) {
         GuiRenderUtil.rect(
            this.sx(this.x),
            this.sy(this.y),
            this.px(this.width),
            this.px(this.height),
            this.px(this.backgroundRadius),
            ColorUtil.multAlpha(var4, this.alpha)
         );
      }

      float var5 = this.px(this.iconSize);
      float var6 = (this.width - this.iconSize) / 2.0F;
      String var7 = QJfrKsqUBj.get(this.icon, this.px(this.iconSize), this.px(this.iconSize)).toString();
      GuiRenderUtil.image(
         var7,
         this.sx(this.x + var6),
         this.sy(this.y + (this.height - this.iconSize) / 2.0F),
         this.px(this.iconSize),
         this.px(this.iconSize),
         0.0F,
         ColorUtil.multAlpha(this.OE0odZ92Y(var3), this.alpha)
      );
   }

   public rVPhvpaDibGQ place(r7DHQIEpDxNakpKZ var1, float var2, float var3, float var4, float var5, float var6) {
      this.attach(var1, var2, var3, var4, var4);
      this.mouseX = var5;
      this.mouseY = var6;
      return this;
   }

   public boolean hovered() {
      return this.enabled && this.contains(this.mouseX, this.mouseY);
   }

   public rVPhvpaDibGQ enabled(boolean var1) {
      this.enabled = var1;
      return this;
   }

   public rVPhvpaDibGQ alpha(float var1) {
      this.alpha = var1;
      return this;
   }

   public rVPhvpaDibGQ iconSize(float var1) {
      this.iconSize = var1;
      return this;
   }

   public rVPhvpaDibGQ hoverBackground(Integer var1) {
      this.hoverBackground = var1;
      return this;
   }

   public rVPhvpaDibGQ activeBackground(Integer var1, Integer var2) {
      this.activeBackground = var1;
      this.activeHoverBackground = var2;
      return this;
   }

   public rVPhvpaDibGQ disabledTint(int var1) {
      this.disabledTint = var1;
      return this;
   }

   public boolean handleClick(float var1, float var2) {
      if (this.enabled && this.contains(var1, var2)) {
         this.action.run();
         return true;
      } else {
         return false;
      }
   }

   public rVPhvpaDibGQ activeTint(int var1) {
      this.activeTint = var1;
      return this;
   }

   public rVPhvpaDibGQ placeAt(r7DHQIEpDxNakpKZ var1, float var2, float var3, float var4, float var5, float var6) {
      this.attach(var1, var2, var3, var4, var4);
      this.mouseX = var5;
      this.mouseY = var6;
      return this;
   }

   public int OE0odZ92Y(boolean var1) {
      if (!this.enabled) {
         return this.disabledTint;
      } else if (this.active) {
         return this.activeTint;
      } else {
         return var1 ? this.hoverTint : this.idleTint;
      }
   }

   public Integer xRnLmxaIKG(boolean var1) {
      if (!this.active) {
         return var1 ? this.hoverBackground : null;
      } else {
         return var1 && this.activeHoverBackground != null ? this.activeHoverBackground : this.activeBackground;
      }
   }

   public rVPhvpaDibGQ active(boolean var1) {
      this.active = var1;
      return this;
   }

   public rVPhvpaDibGQ radius(float var1) {
      this.backgroundRadius = var1;
      return this;
   }
}
