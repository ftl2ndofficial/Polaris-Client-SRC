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
import net.minecraft.client.MinecraftClient;

@nGBvL
@VaQXV
public final class EF1j2hXl1uUKEg extends wFmxOAAtb8cJEPndeV {
   public EF1j2hXl1uUKEg() {
      super("AI");
   }

   public void reset() {
      AaIaeWV9fwmjabWI.invoke10();
      AaIaeWV9fwmjabWI.clearSilent();
   }

   @Override
   public Vec3d randomValue() {
      return Vec3d.ZERO;
   }

   @Override
   public AoE3L6jZfsNi4Co limitAngleChange(AoE3L6jZfsNi4Co var1, AoE3L6jZfsNi4Co var2, Vec3d var3, Entity var4) {
      MinecraftClient var5 = MinecraftClient.getInstance();
      if (var5.player != null && var4 instanceof LivingEntity var6) {
         AaIaeWV9fwmjabWI.invoke3(var6);
         AoE3L6jZfsNi4Co var7 = AaIaeWV9fwmjabWI.getSilentAngle();
         return var7 != null ? var7 : (var1 != null ? var1 : var2);
      } else {
         return var1;
      }
   }
}
