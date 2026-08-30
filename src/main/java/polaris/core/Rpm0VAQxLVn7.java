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
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;

@esYAbDw
@nGBvL
@SRt3sbY
public class Rpm0VAQxLVn7 {
   public boolean changeLook;
   public final wFmxOAAtb8cJEPndeV angleSmooth;
   public final boolean freeCorrection;
   public final AoE3L6jZfsNi4Co angle;
   public final Entity entity;
   public final float resetThreshold;
   public final Vec3d vec3d;
   public final int ticksUntilReset;
   public final boolean moveCorrection;

   public Rpm0VAQxLVn7(AoE3L6jZfsNi4Co var1, Vec3d var2, Entity var3, wFmxOAAtb8cJEPndeV var4, int var5, float var6, boolean var7, boolean var8) {
      this.angle = var1;
      this.vec3d = var2;
      this.entity = var3;
      this.angleSmooth = var4;
      this.ticksUntilReset = var5;
      this.resetThreshold = var6;
      this.moveCorrection = var7;
      this.freeCorrection = var8;
   }

   public void setChangeLook(boolean var1) {
      this.changeLook = var1;
   }

   public Entity getEntity() {
      return this.entity;
   }

   public boolean isChangeLook() {
      return this.changeLook;
   }

   public float getResetThreshold() {
      return this.resetThreshold;
   }

   public Vec3d getVec3d() {
      return this.vec3d;
   }

   public AoE3L6jZfsNi4Co getAngle() {
      return this.angle;
   }

   public boolean isMoveCorrection() {
      return this.moveCorrection;
   }

   public AoE3L6jZfsNi4Co nextRotation(AoE3L6jZfsNi4Co var1, boolean var2) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var2 && var3 != null && var3.player != null) {
         Vec2f var4 = var3.player.getRotationClient();
         return this.angleSmooth.limitAngleChange(var1, OFww0FhIhm17IKBU.fromVec2f(var4));
      } else {
         return this.angleSmooth.limitAngleChange(var1, this.angle, this.vec3d, this.entity);
      }
   }

   public int getTicksUntilReset() {
      return this.ticksUntilReset;
   }

   public boolean isFreeCorrection() {
      return this.freeCorrection;
   }
}
