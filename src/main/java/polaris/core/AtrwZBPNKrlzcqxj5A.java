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


import net.minecraft.util.math.MathHelper;

@Ml5nP
@SRt3sbY
@nGBvL
@esYAbDw
public final class AtrwZBPNKrlzcqxj5A {
   public final AmgpzcF0Ecy bounds;
   public final float min;
   public final rXMtQOJzA2v2kmQ7 get;
   public final boolean whole;
   public final float max;
   public final OAENBkuVwfO set;

   public AtrwZBPNKrlzcqxj5A(float var1, float var2, boolean var3, rXMtQOJzA2v2kmQ7 var4, OAENBkuVwfO var5, AmgpzcF0Ecy var6) {
      this.min = var1;
      this.max = var2;
      this.whole = var3;
      this.get = var4;
      this.set = var5;
      this.bounds = var6;
   }

   public void apply(float var1) {
      float var2 = MathHelper.clamp((var1 - this.bounds.x) / Math.max(1.0F, this.bounds.w), 0.0F, 1.0F);
      float var3 = this.min + var2 * (this.max - this.min);
      if (this.whole) {
         var3 = Math.round(var3);
      } else {
         var3 = Math.round(var3 * 100.0F) / 100.0F;
      }

      this.set.set(MathHelper.clamp(var3, this.min, this.max));
   }
}
