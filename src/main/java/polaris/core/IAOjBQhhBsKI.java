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

@esYAbDw
@Ml5nP
public final class IAOjBQhhBsKI {
   public static final float OVERSHOOT_C3 = 2.70158F;
   public long lastTickMs;
   public float smoothing = 6.0F;
   public static final float OVERSHOOT_C1 = 1.70158F;

   public IAOjBQhhBsKI() {
      this.lastTickMs = -1L;
   }

   public AoE3L6jZfsNi4Co apply(AoE3L6jZfsNi4Co var1, float var2, float var3) {
      long var4 = System.currentTimeMillis();
      float var6 = this.lastTickMs < 0L ? 0.05F : MathHelper.clamp((float)(var4 - this.lastTickMs) / 1000.0F, 0.02F, 0.25F);
      this.lastTickMs = var4;
      AoE3L6jZfsNi4Co var7 = OFww0FhIhm17IKBU.calculateDelta(var1, new AoE3L6jZfsNi4Co(var2, var3));
      float var8 = 1.0F - (float)Math.exp(-this.smoothing * var6);
      float var9 = gHJnJ8Dxvq15(var8);
      float var10 = var1.getYaw() + var7.getYaw() * var9;
      float var11 = var1.getPitch() + var7.getPitch() * var9;
      return new AoE3L6jZfsNi4Co(var10, MathHelper.clamp(var11, -90.0F, 90.0F));
   }

   public static float gHJnJ8Dxvq15(float var0) {
      float var1 = MathHelper.clamp(var0, 0.0F, 1.0F) - 1.0F;
      return 1.0F + 2.70158F * (float)Math.pow(var1, 3.0) + 1.70158F * (float)Math.pow(var1, 2.0);
   }

   public IAOjBQhhBsKI jrKSKaatdW(float var1) {
      this.smoothing = Math.max(0.1F, var1);
      return this;
   }
}
