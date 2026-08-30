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

@nGBvL
@Ml5nP
@dtp3NYrM8Z
@esYAbDw
public final class kQJ1yKDrlIErHU extends sH62HiRJr2OZjQ4loE {
   public final mTLiVBFDiqoL<BGQxgKlDWAZ9mTia> setting;
   public boolean listening;

   public kQJ1yKDrlIErHU(mTLiVBFDiqoL<BGQxgKlDWAZ9mTia> var1) {
      this.setting = var1;
   }

   @Override
   public void closeTransient() {
      this.listening = false;
   }

   @Override
   public boolean keyPressed(int var1, int var2, int var3) {
      if (!this.listening) {
         return false;
      } else if (var1 == 256) {
         this.listening = false;
         return true;
      } else {
         this.setting.bind(var1 != 259 && var1 != 261 ? BGQxgKlDWAZ9mTia.keyboard(var1) : BGQxgKlDWAZ9mTia.NONE);
         this.listening = false;
         return true;
      }
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      if (this.listening) {
         this.setting.bind(BGQxgKlDWAZ9mTia.mouse(var5));
         this.listening = false;
         return true;
      }

      if (!this.inside(var1, var3)) {
         return false;
      }

      if (var5 == 1) {
         this.setting.bind(BGQxgKlDWAZ9mTia.NONE);
      } else if (var5 == 0) {
         this.listening = true;
      }

      return true;
   }

   @Override
   public boolean capturesMouse() {
      return this.listening;
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, float var4) {
      this.panel(5.0F, this.listening ? PrA69dBpdf.ACCENT_SOFT : PrA69dBpdf.CONTROL, var4);
      this.centeredText(
         this.listening ? "Press input" : this.setting.bind().getDisplayName(), 6.5F, PrA69dBpdf.alpha(PrA69dBpdf.TEXT, var4)
      );
   }
}
