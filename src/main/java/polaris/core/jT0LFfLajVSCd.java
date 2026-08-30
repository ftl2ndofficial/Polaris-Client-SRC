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

@SRt3sbY
@nGBvL
@Ml5nP
@esYAbDw
public final class jT0LFfLajVSCd extends gFrlt9SkbfghUUHL {
   public Vec3d motion;
   public final boolean pre;

   public jT0LFfLajVSCd(Vec3d var1, boolean var2) {
      this.motion = var1;
      this.pre = var2;
   }

   public boolean isPost() {
      return !this.pre;
   }

   public void setMotion(Vec3d var1) {
      this.motion = var1;
   }

   public boolean isPre() {
      return this.pre;
   }

   public Vec3d getMotion() {
      return this.motion;
   }
}
