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


import net.minecraft.text.Text;
import net.minecraft.client.gui.widget.SliderWidget;

@VaQXV
@dtp3NYrM8Z
@Ml5nP
public final class Bx5oUDqG2rGzyxUO1A extends SliderWidget {
   public final AutoAuctionBot autoBuy;

   public Bx5oUDqG2rGzyxUO1A(AutoAuctionBot var1, int var2, int var3, int var4, int var5) {
      super(var2, var3, var4, var5, lFyPnc1jimS(var1), WyF7YOwE(var1));
      this.autoBuy = var1;
   }

   public void syncFromSetting() {
      this.value = WyF7YOwE(this.autoBuy);
      this.updateMessage();
   }

   public void updateMessage() {
      this.setMessage(lFyPnc1jimS(this.autoBuy));
   }

   public static double WyF7YOwE(AutoAuctionBot var0) {
      StringSetting var1 = var0.parseDiscountSetting();
      double var2 = var1.getMin();
      double var4 = var1.getMax();
      return var4 <= var2 ? 0.0 : Math.max(0.0, Math.min(1.0, (var1.getValue() - var2) / (var4 - var2)));
   }

   public static int wZMmmwm1(StringSetting var0, double var1) {
      double var3 = Math.max(0.0, Math.min(1.0, var1));
      double var5 = var0.getMin() + var3 * (var0.getMax() - var0.getMin());
      double var7 = var0.getStep();
      if (var7 > 0.0) {
         var5 = Math.round(var5 / var7) * var7;
      }

      return (int)Math.round(Math.max(var0.getMin(), Math.min(var0.getMax(), var5)));
   }

   public void applyValue() {
      StringSetting var1 = this.autoBuy.parseDiscountSetting();
      var1.setValue((double)wZMmmwm1(var1, this.value));
      this.updateMessage();
   }

   public static Text lFyPnc1jimS(AutoAuctionBot var0) {
      return Text.literal("Discount: " + var0.parseDiscountPercent() + "%");
   }
}
