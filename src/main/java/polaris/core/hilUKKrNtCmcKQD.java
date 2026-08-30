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
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;

@esYAbDw
@Ml5nP
@nGBvL
public final class hilUKKrNtCmcKQD extends wFmxOAAtb8cJEPndeV {
   public hilUKKrNtCmcKQD() {
      super("Custom");
   }

   @Override
   public AoE3L6jZfsNi4Co limitAngleChange(AoE3L6jZfsNi4Co var1, AoE3L6jZfsNi4Co var2, Vec3d var3, Entity var4) {
      return var4 instanceof LivingEntity var5 ? wyg5PcljdtSZ.aim(var5, var1) : var1;
   }

   public void reset() {
      wyg5PcljdtSZ.reset();
   }

   @Override
   public Vec3d randomValue() {
      return new Vec3d(iskoiM4Y9z.getRandom(-0.05F, 0.05F), iskoiM4Y9z.getRandom(-0.05F, 0.05F), iskoiM4Y9z.getRandom(-0.05F, 0.05F));
   }
}
