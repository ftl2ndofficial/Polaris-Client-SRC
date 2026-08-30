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


@dtp3NYrM8Z
@SRt3sbY
@nGBvL
public abstract class sH62HiRJr2OZjQ4loE implements rveXhEhOrcZvgy2pcQ {
   public float x;
   public float height;
   public float y;
   public float width;
   public DND1FTOdUMF host;

   @Override
   public void layout(DND1FTOdUMF var1, float var2, float var3, float var4, float var5) {
      this.host = var1;
      this.x = var2;
      this.y = var3;
      this.width = var4;
      this.height = var5;
   }

   public boolean inside(double var1, double var3) {
      return gXNOLU8QYAReq.inside(var1, var3, this.x, this.y, this.width, this.height);
   }

   public void centeredText(String var1, float var2, int var3) {
      float var4 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var1, var2);
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var1, this.x + Math.max(4.0F, (this.width - var4) * 0.5F), this.y + (this.height - var2) * 0.5F, var2, var3);
   }

   public void panel(float var1, int var2, float var3) {
      GuiRenderUtil.rect(this.x, this.y, this.width, this.height, var1, PrA69dBpdf.alpha(var2, var3));
      GuiRenderUtil.outline(this.x, this.y, this.width, this.height, var1, 0.6F, PrA69dBpdf.alpha(PrA69dBpdf.OUTLINE, var3));
   }
}
