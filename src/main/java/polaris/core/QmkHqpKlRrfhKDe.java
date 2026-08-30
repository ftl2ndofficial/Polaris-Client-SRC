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
@VaQXV
@nGBvL
public final class QmkHqpKlRrfhKDe extends sH62HiRJr2OZjQ4loE {
   public final mTLiVBFDiqoL<Boolean> setting;

   public QmkHqpKlRrfhKDe(mTLiVBFDiqoL<Boolean> var1) {
      this.setting = var1;
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      if (var5 == 0 && this.inside(var1, var3)) {
         this.setting.value(!Boolean.TRUE.equals(this.setting.value()));
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, float var4) {
      boolean var5 = Boolean.TRUE.equals(this.setting.value());
      GuiRenderUtil.rect(
         this.x,
         this.y + 2.0F,
         this.width,
         this.height - 4.0F,
         (this.height - 4.0F) * 0.5F,
         PrA69dBpdf.alpha(var5 ? PrA69dBpdf.ACCENT : PrA69dBpdf.CONTROL, var4)
      );
      float var6 = this.height - 8.0F;
      GuiRenderUtil.rect(
         var5 ? this.x + this.width - var6 - 2.0F : this.x + 2.0F, this.y + 4.0F, var6, var6, var6 * 0.5F, PrA69dBpdf.alpha(PrA69dBpdf.TEXT, var4)
      );
   }
}
