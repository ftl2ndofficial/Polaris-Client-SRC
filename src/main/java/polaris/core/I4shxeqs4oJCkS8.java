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


import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

@nGBvL
@VaQXV
@dtp3NYrM8Z
@SRt3sbY
public final class I4shxeqs4oJCkS8 {
   public Vec3d position;
   public final float scale;
   public final float rotationSpeed;
   public final long spawnMs;
   public float rotation;
   public Vec3d motion;
   public final Identifier texture;
   public final long lifetimeMs;
   public final int color;

   public I4shxeqs4oJCkS8(Identifier var1, Vec3d var2, Vec3d var3, long var4, long var6, int var8, float var9, double var10, float var12) {
      this.texture = var1;
      this.position = var2;
      this.motion = var3;
      this.spawnMs = var4;
      this.lifetimeMs = Math.max(1L, var6);
      this.color = var8;
      this.rotation = var9;
      this.rotationSpeed = (float)var10;
      this.scale = var12;
   }

   public int PoJ30HBofEW() {
      return this.color;
   }

   public float J3iROqu(long var1) {
      float var3 = MathHelper.clamp((float)(var1 - this.spawnMs) / (float)this.lifetimeMs, 0.0F, 1.0F);
      if (var3 < 0.18F) {
         return var3 / 0.18F;
      } else if (var3 > 0.62F) {
         float var4 = (var3 - 0.62F) / 0.38F;
         return 1.0F - var4 * var4 * (3.0F - 2.0F * var4);
      } else {
         return 1.0F;
      }
   }

   public float Wt5pMrjN() {
      return this.scale;
   }

   public void wugikJ(float var1) {
      this.position = this.position.add(this.motion.multiply(var1));
      this.motion = this.motion.multiply(Math.pow(0.985, var1)).add(0.0, -0.0018 * var1, 0.0);
      this.rotation = this.rotation + this.rotationSpeed * var1;
   }

   public float kXksGIHcDRB() {
      return this.rotation;
   }

   public boolean sIJQ1wcC(long var1) {
      return var1 - this.spawnMs >= this.lifetimeMs;
   }

   public Vec3d SUMPIDxpAxBi() {
      return this.position;
   }

   public Identifier QaYsxY() {
      return this.texture;
   }
}
