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
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

@dtp3NYrM8Z
public final class QlIbLHlhCbysTY0X6 extends wFmxOAAtb8cJEPndeV {
   public long lastSpeedRollMs;
   public static final MinecraftClient mc = MinecraftClient.getInstance();
   public float smoothing = iskoiM4Y9z.getRandom(9.0F, 15.0F);

   public QlIbLHlhCbysTY0X6() {
      super("SpookyTime");
      this.lastSpeedRollMs = 0L;
   }

   public void reset() {
      this.lastSpeedRollMs = 0L;
   }

   @Override
   public Vec3d randomValue() {
      return new Vec3d(0.2F, 0.0, 5.0);
   }

   @Override
   public AoE3L6jZfsNi4Co limitAngleChange(AoE3L6jZfsNi4Co var1, AoE3L6jZfsNi4Co var2, Vec3d var3, Entity var4) {
      if (var1 != null && var2 != null) {
         AuraModule var5 = AuraModule.getInstance();
         if (var5 == null) {
            Object var10000 = null;
         } else {
            var5.getAttackHandlerRaw();
         }

         long var7 = System.currentTimeMillis();
         if (var7 - this.lastSpeedRollMs > 400L) {
            this.smoothing = iskoiM4Y9z.getRandom(9.0F, 15.0F);
            this.lastSpeedRollMs = var7;
         }

         float var9 = LNCzKtjtHK.smoothRandom(-2.0F, 2.0F, 12.0F);
         float var10 = LNCzKtjtHK.smoothRandom(-2.0F, 2.0F, 12.0F);
         float var11 = var2.getYaw() + var9;
         float var12 = MathHelper.clamp(var2.getPitch() + var10, -89.0F, 89.0F);
         if (var4 != null && HntqhStC9KtpO.rayTrace(16.0, var4.getBoundingBox())) {
            var11 = var1.getYaw();
            var12 = var1.getPitch();
         }

         return vgBAIAkmzBJoW6l.spooky(this.smoothing, QlIbLHlhCbysTY0X6.class).apply(var1, var11, var12);
      } else {
         return var1;
      }
   }
}
