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


import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

@esYAbDw
@SRt3sbY
@Ml5nP
@VaQXV
public final class vDSkQZjtar {
   public float floatValue2;
   public float floatValue;

   public vDSkQZjtar(float var1, float var2) {
      this.floatValue = var1;
      this.floatValue2 = var2;
   }

   public vDSkQZjtar(Entity var1) {
      this.floatValue = var1.getYaw();
      this.floatValue2 = var1.getPitch();
   }

   public float measure(vDSkQZjtar var1) {
      float var2 = MathHelper.wrapDegrees(var1.floatValue - this.floatValue);
      float var3 = var1.floatValue2 - this.floatValue2;
      return (float)Math.hypot(Math.abs(var2), Math.abs(var3));
   }

   public double measure2(vDSkQZjtar var1) {
      double var2 = MathHelper.wrapDegrees(var1.floatValue - this.floatValue);
      double var4 = MathHelper.wrapDegrees(var1.floatValue2 - this.floatValue2);
      return Math.hypot(var2, var4);
   }
}
