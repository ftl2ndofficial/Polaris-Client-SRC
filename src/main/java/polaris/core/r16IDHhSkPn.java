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


@VaQXV
@esYAbDw
@nGBvL
public final class r16IDHhSkPn {
   public final String text;

   public r16IDHhSkPn(String var1) {
      this.text = var1;
   }

   public void rqfSDrlHQk(r7DHQIEpDxNakpKZ var1, float var2, float var3, float var4, float var5, int var6, float var7, float var8, float var9) {
      float var10 = var1.px(12.0F);
      float var11 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, this.text, var10);
      float var12 = var3 + var5 / 2.0F - 6.6000004F;
      GuiRenderUtil.text(FontFamily.SF_PRO_MEDIUM, this.text, var1.sx(var2), var1.sy(var12), var10, ColorUtil.multAlpha(var6, var7));
   }
}
