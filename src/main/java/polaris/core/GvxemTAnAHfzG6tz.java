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


import java.math.BigDecimal;
import net.minecraft.client.gui.DrawContext;

@Ml5nP
@SRt3sbY
@esYAbDw
@dtp3NYrM8Z
@nGBvL
public final class GvxemTAnAHfzG6tz extends sH62HiRJr2OZjQ4loE {
   public final mTLiVBFDiqoL<Double> setting;
   public boolean dragging;

   public GvxemTAnAHfzG6tz(mTLiVBFDiqoL<Double> var1) {
      this.setting = var1;
   }

   @Override
   public boolean mouseReleased(double var1, double var3, int var5) {
      boolean var6 = this.dragging;
      this.dragging = false;
      return var6;
   }

   public void wLOqjiCWEQPG(double var1) {
      float var3 = KUdOVStHS3.dQq8RxZkDz((float)((var1 - this.x) / this.width));
      this.setting.value(this.setting.min() + var3 * (this.setting.max() - this.setting.min()));
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      if (var5 == 0 && this.inside(var1, var3)) {
         this.dragging = true;
         this.wLOqjiCWEQPG(var1);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, float var4) {
      double var5 = this.setting.max() - this.setting.min();
      float var7 = var5 <= 0.0 ? 0.0F : KUdOVStHS3.dQq8RxZkDz((float)((this.setting.value() - this.setting.min()) / var5));
      float var8 = this.y + this.height - 5.0F;
      GuiRenderUtil.rect(this.x, var8, this.width, 3.0F, 1.5F, PrA69dBpdf.alpha(PrA69dBpdf.CONTROL, var4));
      GuiRenderUtil.rect(this.x, var8, this.width * var7, 3.0F, 1.5F, PrA69dBpdf.alpha(PrA69dBpdf.ACCENT, var4));
      GuiRenderUtil.rect(this.x + this.width * var7 - 2.5F, var8 - 1.0F, 5.0F, 5.0F, 2.5F, PrA69dBpdf.alpha(PrA69dBpdf.TEXT, var4));
      String var9 = BigDecimal.valueOf(this.setting.value()).stripTrailingZeros().toPlainString();
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var9, this.x, this.y, 6.5F, PrA69dBpdf.alpha(PrA69dBpdf.MUTED, var4));
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (this.inside(var1, var3) && var7 != 0.0) {
         this.setting.value(this.setting.value() + Math.copySign(this.setting.step(), var7));
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean mouseDragged(double var1, double var3, int var5, double var6, double var8) {
      if (!this.dragging) {
         return false;
      }

      this.wLOqjiCWEQPG(var1);
      return true;
   }
}
