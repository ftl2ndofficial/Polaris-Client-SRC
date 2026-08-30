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


import net.minecraft.item.ItemStack;

@SRt3sbY
@VaQXV
@dtp3NYrM8Z
@nGBvL
public class qKEtizNxSv {
   public float x;
   public float y;
   public float slot;
   public float gap;
   public float fullX;
   public float fullWidth;
   public float paddingX;
   public float paddingY;
   public float selectedX;
   public float offhandX;
   public float offhandAlpha;
   public ItemStack offhandStack;

   public qKEtizNxSv(float x, float y, float slot, float gap, float fullX, float fullWidth, float paddingX, float paddingY, float selectedX, float offhandX, float offhandAlpha, ItemStack offhandStack) {
      this.x = x;
      this.y = y;
      this.slot = slot;
      this.gap = gap;
      this.fullX = fullX;
      this.fullWidth = fullWidth;
      this.paddingX = paddingX;
      this.paddingY = paddingY;
      this.selectedX = selectedX;
      this.offhandX = offhandX;
      this.offhandAlpha = offhandAlpha;
      this.offhandStack = offhandStack;
   }
   public qKEtizNxSv() {}

   public float x() { return this.x; }
   public float y() { return this.y; }
   public float slot() { return this.slot; }
   public float gap() { return this.gap; }
   public float fullX() { return this.fullX; }
   public float fullWidth() { return this.fullWidth; }
   public float paddingX() { return this.paddingX; }
   public float paddingY() { return this.paddingY; }
   public float selectedX() { return this.selectedX; }
   public float offhandX() { return this.offhandX; }
   public float offhandAlpha() { return this.offhandAlpha; }
   public ItemStack offhandStack() { return this.offhandStack; }

}
