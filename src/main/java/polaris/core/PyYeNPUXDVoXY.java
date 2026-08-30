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
import net.minecraft.util.math.MathHelper;

@esYAbDw
@dtp3NYrM8Z
@SRt3sbY
@VaQXV
public class PyYeNPUXDVoXY extends wFmxOAAtb8cJEPndeV {
   public final float speed;

   public PyYeNPUXDVoXY(float var1) {
      super("UseBack");
      this.speed = MathHelper.clamp(var1, 0.05F, 1.0F);
   }

   @Override
   public AoE3L6jZfsNi4Co limitAngleChange(AoE3L6jZfsNi4Co var1, AoE3L6jZfsNi4Co var2, Vec3d var3, Entity var4) {
      AoE3L6jZfsNi4Co var5 = OFww0FhIhm17IKBU.calculateDelta(var1, var2);
      float var6 = var5.getYaw() * this.speed;
      float var7 = var5.getPitch() * this.speed;
      if (Math.abs(var6) < 0.01F) {
         var6 = var5.getYaw();
      }

      if (Math.abs(var7) < 0.01F) {
         var7 = var5.getPitch();
      }

      return new AoE3L6jZfsNi4Co(var1.getYaw() + var6, var1.getPitch() + var7);
   }

   @Override
   public Vec3d randomValue() {
      return Vec3d.ZERO;
   }
}
