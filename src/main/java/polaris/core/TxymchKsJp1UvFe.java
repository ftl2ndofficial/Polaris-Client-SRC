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


import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

@dtp3NYrM8Z
@esYAbDw
@VaQXV
public class TxymchKsJp1UvFe {
   public BlockPos pos;
   public Direction face;
   public int graffitiId;
   public String dimension;
   public int rotation;

   public TxymchKsJp1UvFe(BlockPos pos, Direction face, int graffitiId, String dimension, int rotation) {
      this.pos = pos;
      this.face = face;
      this.graffitiId = graffitiId;
      this.dimension = dimension;
      this.rotation = rotation;
   }
   public TxymchKsJp1UvFe() {}

   public BlockPos pos() { return this.pos; }
   public Direction face() { return this.face; }
   public int graffitiId() { return this.graffitiId; }
   public String dimension() { return this.dimension; }
   public int rotation() { return this.rotation; }

   public boolean sameFace(TxymchKsJp1UvFe var1) {
      return var1 != null && this.pos.equals(var1.pos) && this.face == var1.face && this.dimension.equals(var1.dimension);
   }
}
