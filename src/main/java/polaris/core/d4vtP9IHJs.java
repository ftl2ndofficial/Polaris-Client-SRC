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


import net.minecraft.client.gui.DrawContext;

@SRt3sbY
@nGBvL
@dtp3NYrM8Z
public final class d4vtP9IHJs extends sH62HiRJr2OZjQ4loE {
   public final mTLiVBFDiqoL<?> setting;

   public d4vtP9IHJs(mTLiVBFDiqoL<?> var1) {
      this.setting = var1;
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      if (var5 == 0 && this.inside(var1, var3)) {
         this.setting.press();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, float var4) {
      this.panel(5.0F, this.inside(var2, var3) ? PrA69dBpdf.ACCENT_SOFT : PrA69dBpdf.CONTROL, var4);
      this.centeredText("Run", 6.5F, PrA69dBpdf.alpha(PrA69dBpdf.TEXT, var4));
   }
}
