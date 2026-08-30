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


import java.awt.Color;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;

@nGBvL
@esYAbDw
@VaQXV
public final class HpDtiqlfpGdGV {
   public double motionY;
   public final long createdMillis = System.currentTimeMillis();
   public double posX;
   public double prevX;
   public final float baseSize;
   public double posZ;
   public double posY;
   public double prevZ;
   public final float gravity;
   public double prevY;
   public final int maxTime;
   public double motionX;
   public final int baseColor;
   public double motionZ;

   public HpDtiqlfpGdGV(Vec3d var1, int var2, float var3, float var4, float var5) {
      this.posX = var1.x;
      this.posY = var1.y;
      this.posZ = var1.z;
      this.prevX = var1.x;
      this.prevY = var1.y;
      this.prevZ = var1.z;
      this.motionX = lg2iJxzWMkOQ8.getRandom(-var3, var3);
      this.motionY = lg2iJxzWMkOQ8.getRandom(-var4 / 4.0F, var4);
      this.motionZ = lg2iJxzWMkOQ8.getRandom(-var3, var3);
      this.maxTime = var2;
      this.gravity = var5;
      this.baseColor = Color.HSBtoRGB(0.0F, 0.0F, yoWci4chSkrUFYggVQ.expoInOut(ThreadLocalRandom.current().nextFloat()));
      this.baseSize = (float)lg2iJxzWMkOQ8.getRandom(0.035, 0.08);
   }

   public boolean ZVuyk4B8Ycc() {
      this.prevX = this.posX;
      this.prevY = this.posY;
      this.prevZ = this.posZ;
      this.posX = this.posX + this.motionX;
      this.posY = this.posY + this.motionY;
      this.posZ = this.posZ + this.motionZ;
      this.motionX *= 0.99;
      this.motionY = (this.motionY - this.gravity) * 0.994;
      this.motionZ *= 0.99;
      return System.currentTimeMillis() - this.createdMillis >= this.maxTime;
   }

   public double D3zHROq5v(float var1) {
      float var2 = Math.clamp(var1, 0.0F, 1.0F);
      return MathHelper.lerp(var2, this.prevY, this.posY);
   }

   public int vRTbfH() {
      float var1 = this.hDsuyOq();
      return ColorUtil.rgba(
         Math.round(ColorUtil.getRed(this.baseColor) * var1),
         Math.round(ColorUtil.getGreen(this.baseColor) * var1),
         Math.round(ColorUtil.getBlue(this.baseColor) * var1),
         Math.round(255.0F * var1)
      );
   }

   public double gjEtAhIh(float var1) {
      float var2 = Math.clamp(var1, 0.0F, 1.0F);
      return MathHelper.lerp(var2, this.prevX, this.posX);
   }

   public float KRTQEjFJkk() {
      return this.baseSize;
   }

   public double c0ANEBI(float var1) {
      float var2 = Math.clamp(var1, 0.0F, 1.0F);
      return MathHelper.lerp(var2, this.prevZ, this.posZ);
   }

   public float hDsuyOq() {
      return 1.0F - Math.min((float)(System.currentTimeMillis() - this.createdMillis) / this.maxTime, 1.0F);
   }
}
