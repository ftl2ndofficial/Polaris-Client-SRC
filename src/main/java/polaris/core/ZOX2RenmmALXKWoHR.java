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

@VaQXV
@Ml5nP
public final class ZOX2RenmmALXKWoHR implements Event {
   public Vec3d velocity;
   public final float speed;
   public final float yaw;
   public final Vec3d movementInput;

   public ZOX2RenmmALXKWoHR(Vec3d var1, float var2, float var3, Vec3d var4) {
      this.movementInput = var1;
      this.speed = var2;
      this.yaw = var3;
      this.velocity = var4;
   }

   public void setVelocity(Vec3d var1) {
      this.velocity = var1;
   }

   public float getSpeed() {
      return this.speed;
   }

   public Vec3d getMovementInput() {
      return this.movementInput;
   }

   public float getYaw() {
      return this.yaw;
   }

   public Vec3d getVelocity() {
      return this.velocity;
   }
}
