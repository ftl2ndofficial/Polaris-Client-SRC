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


import net.minecraft.util.math.Vec3d;

@dtp3NYrM8Z
public enum ZSTMHYPKXA9TD {
   SECOND {
      @Override
      public Vec3d make(double var1, double var3) {
         return new Vec3d(-var1, var1, -var3);
      }
   },
   FIRST {
      @Override
      public Vec3d make(double var1, double var3) {
         return new Vec3d(var1, var3, -var3);
      }
   },
   THIRD {
      @Override
      public Vec3d make(double var1, double var3) {
         return new Vec3d(-var1, -var1, var3);
      }
   };

   public abstract Vec3d make(double var1, double var3);
}
