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


import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;

@dtp3NYrM8Z
@esYAbDw
@nGBvL
@VaQXV
public class vD3LvPFHHSq2 {
   public Identifier id;
   public TextureSetup setup;
   public boolean nearestFilter;
   public int width;
   public int height;

   public vD3LvPFHHSq2(Identifier id, TextureSetup setup, boolean nearestFilter, int width, int height) {
      this.id = id;
      this.setup = setup;
      this.nearestFilter = nearestFilter;
      this.width = width;
      this.height = height;
   }
   public vD3LvPFHHSq2() {}

   public Identifier id() { return this.id; }
   public TextureSetup setup() { return this.setup; }
   public boolean nearestFilter() { return this.nearestFilter; }
   public int width() { return this.width; }
   public int height() { return this.height; }

   public float drawHeight(float var1) {
      return this.width > 0 && this.height > 0 && this.height < this.width ? var1 * ((float)this.height / this.width) : var1;
   }

   public float drawWidth(float var1) {
      return this.width > 0 && this.height > 0 && this.width < this.height ? var1 * ((float)this.width / this.height) : var1;
   }
}
