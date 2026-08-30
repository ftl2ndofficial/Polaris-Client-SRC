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


import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;

@SRt3sbY
@esYAbDw
public final class UsYaBJOV43B {
   public int intValue = -1;

   public void invoke(vDSkQZjtar var1, LivingEntity var2, float var3, float var4) {
      if (var2.getId() != this.intValue) {
         this.intValue = var2.getId();
      }

      float var5 = var1.floatValue + var3;
      float var6 = MathHelper.clamp(var1.floatValue2 + var4, -90.0F, 90.0F);
      Yks7iYRiPT.invoke3(new vDSkQZjtar(var5, var6), Math.abs(var3), Math.abs(var4), 20.0F, 20.0F, 1, 15, false);
   }

   public void invoke2(vDSkQZjtar var1, float var2, float var3, int var4, int var5) {
      this.invoke3(var1, var2, var3, 20.0F, 20.0F, var4, var5);
   }

   public void invoke3(vDSkQZjtar var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      this.intValue = -1;
      Yks7iYRiPT.invoke3(var1, var2, var3, var4, var5, var6, var7, false);
   }

   public void invoke4() {
      this.intValue = -1;
      Yks7iYRiPT.rotationControllerState2 = qeVXYDfkPpDf.IDLE;
      Yks7iYRiPT.rotation = null;
      Yks7iYRiPT.intValue = 0;
   }
}
