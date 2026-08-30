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

@SRt3sbY
@VaQXV
@dtp3NYrM8Z
@esYAbDw
public class QZBEEJwEjr extends wFmxOAAtb8cJEPndeV {
   public static final QZBEEJwEjr INSTANCE = new QZBEEJwEjr();

   public QZBEEJwEjr() {
      super("Linear");
   }

   @Override
   public Vec3d randomValue() {
      return Vec3d.ZERO;
   }

   @Override
   public AoE3L6jZfsNi4Co limitAngleChange(AoE3L6jZfsNi4Co var1, AoE3L6jZfsNi4Co var2, Vec3d var3, Entity var4) {
      AoE3L6jZfsNi4Co var5 = OFww0FhIhm17IKBU.calculateDelta(var1, var2);
      float var6 = var5.getYaw();
      float var7 = var5.getPitch();
      float var8 = (float)Math.hypot(var6, var7);
      if (var8 < 1.0E-4F) {
         var8 = 1.0E-4F;
      }

      float var9 = Math.abs(var6 / var8) * 360.0F;
      float var10 = Math.abs(var7 / var8) * 360.0F;
      return new AoE3L6jZfsNi4Co(var1.getYaw() + Math.min(Math.max(var6, -var9), var9), var1.getPitch() + Math.min(Math.max(var7, -var10), var10));
   }
}
