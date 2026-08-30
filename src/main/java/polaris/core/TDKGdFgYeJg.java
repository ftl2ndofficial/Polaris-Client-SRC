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
import net.minecraft.util.math.Vec3d;

@dtp3NYrM8Z
@Ml5nP
public class TDKGdFgYeJg extends wFmxOAAtb8cJEPndeV {
   public TDKGdFgYeJg() {
      super("Matrix");
   }

   @Override
   public Vec3d randomValue() {
      return Vec3d.ZERO;
   }

   @Override
   public AoE3L6jZfsNi4Co limitAngleChange(AoE3L6jZfsNi4Co var1, AoE3L6jZfsNi4Co var2, Vec3d var3, Entity var4) {
      AuraModule var5 = AuraModule.getInstance();
      if (var5 == null) {
         return var1;
      }

      GQrheGCXjYl var6 = var5.getAttackHandlerRaw();
      if (var6 == null) {
         return var1;
      }

      dfXqvxoeXrTPX var7 = var5.getConfig();
      AoE3L6jZfsNi4Co var8 = OFww0FhIhm17IKBU.calculateDelta(var1, var2);
      float var9 = var8.getYaw();
      float var10 = var8.getPitch();
      float var11 = (float)Math.hypot(Math.abs(var9), Math.abs(var10));
      if (var11 < 1.0E-4F) {
         var11 = 1.0E-4F;
      }

      boolean var12 = var4 != null && var6.canAttack(var7, 2);
      boolean var13 = var4 != null && var6.canAttack(var7, 0);
      boolean var14 = var4 != null && var6.canAttack(var7, 5);
      boolean var15 = var4 != null && HntqhStC9KtpO.rayTrace(var5.attackDistance(), var7.getBox());
      float var16 = Math.abs(var9 / var11) * (var13 ? 100.0F : iskoiM4Y9z.getRandom(25.0F, 50.0F));
      float var17 = Math.abs(var10 / var11) * (var13 ? 100.0F : iskoiM4Y9z.getRandom(5.0F, 25.0F));
      if (!var6.getAttackTimer().finished(iskoiM4Y9z.getRandom(0.0F, 300.0F))) {
         var17 = 0.0F;
         var16 = 0.0F;
      }

      float var18 = var14 ? (!var15 && var12 ? 0.0F : iskoiM4Y9z.getRandom(3.0F, -3.0F)) : 0.0F;
      float var19 = var14 ? (!var15 && var12 ? 0.0F : iskoiM4Y9z.getRandom(3.0F, -3.0F)) : 0.0F;
      return new AoE3L6jZfsNi4Co(
         var1.getYaw() + Math.min(Math.max(var9, -var16), var16) + var19, var1.getPitch() + Math.min(Math.max(var10, -var17), var17) + var18
      );
   }
}
