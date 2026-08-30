package polaris.event;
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

@esYAbDw
@SRt3sbY
@dtp3NYrM8Z
public class Render3DEvent implements Event {
   public DrawContext graphics;
   public float partialTicks;
   public PaO3kDfKOoHekHFY layer;

   public Render3DEvent(DrawContext graphics, float partialTicks, PaO3kDfKOoHekHFY layer) {
      this.graphics = graphics;
      this.partialTicks = partialTicks;
      this.layer = layer;
   }
   public Render3DEvent() {}

   public DrawContext graphics() { return this.graphics; }
   public float partialTicks() { return this.partialTicks; }
   public PaO3kDfKOoHekHFY layer() { return this.layer; }

   public Render3DEvent(DrawContext var1, float var2) {
      this(var1, var2, PaO3kDfKOoHekHFY.GAME);
   }

   public PaO3kDfKOoHekHFY getLayer() {
      return this.layer;
   }

   public float getPartialTicks() {
      return this.partialTicks;
   }

   public DrawContext getGraphics() {
      return this.graphics;
   }

   public boolean isScreenBackgroundLayer() {
      return this.layer == PaO3kDfKOoHekHFY.SCREEN_BACKGROUND;
   }
}
