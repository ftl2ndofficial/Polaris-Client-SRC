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

@esYAbDw
@dtp3NYrM8Z
@Ml5nP
public final class gsYavNXgwNHYvVnD extends SliderWidget {
   public final AutoAuctionBot autoBuy;

   public gsYavNXgwNHYvVnD(AutoAuctionBot var1, int var2, int var3, int var4, int var5) {
      super(var2, var3, var4, var5, WSzLWXHkfT(var1), CzDopR43ROX(var1));
      this.autoBuy = var1;
   }

   public static Text WSzLWXHkfT(AutoAuctionBot var0) {
      return Text.literal("Наценка: " + var0.sellMarkupPercent() + "%");
   }

   public void applyValue() {
      StringSetting var1 = this.autoBuy.sellMarkupSetting();
      var1.setValue((double)OKYexpomEV6(var1, this.value));
      this.updateMessage();
   }

   public static double CzDopR43ROX(AutoAuctionBot var0) {
      StringSetting var1 = var0.sellMarkupSetting();
      double var2 = var1.getMin();
      double var4 = var1.getMax();
      return var4 <= var2 ? 0.0 : Math.max(0.0, Math.min(1.0, (var1.getValue() - var2) / (var4 - var2)));
   }

   public void syncFromSetting() {
      this.value = CzDopR43ROX(this.autoBuy);
      this.updateMessage();
   }

   public static int OKYexpomEV6(StringSetting var0, double var1) {
      double var3 = Math.max(0.0, Math.min(1.0, var1));
      double var5 = var0.getMin() + var3 * (var0.getMax() - var0.getMin());
      double var7 = var0.getStep();
      if (var7 > 0.0) {
         var5 = Math.round(var5 / var7) * var7;
      }

      return (int)Math.round(Math.max(var0.getMin(), Math.min(var0.getMax(), var5)));
   }

   public void updateMessage() {
      this.setMessage(WSzLWXHkfT(this.autoBuy));
   }
}
