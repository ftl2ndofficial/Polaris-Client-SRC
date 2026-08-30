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
public class q682VXU8lImpKOsoCc {
   public FontFamily font;
   public String text;
   public int color;
   public float yOffset;

   public q682VXU8lImpKOsoCc(FontFamily font, String text, int color, float yOffset) {
      this.font = font;
      this.text = text;
      this.color = color;
      this.yOffset = yOffset;
   }
   public q682VXU8lImpKOsoCc() {}

   public FontFamily font() { return this.font; }
   public String text() { return this.text; }
   public int color() { return this.color; }
   public float yOffset() { return this.yOffset; }

   public q682VXU8lImpKOsoCc(FontFamily var1, String var2, int var3) {
      this(var1, var2, var3, 0.0F);
   }

   public q682VXU8lImpKOsoCc withYOffset(float var1) {
      return new q682VXU8lImpKOsoCc(this.font, this.text, this.color, var1);
   }
}
