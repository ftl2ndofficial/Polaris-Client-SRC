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


import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;

@SRt3sbY
public class mseKyDg5hScWdk {
   public final DbRMRVmvr4azURqL predictor;
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public boolean predictionEnabled;
   public float height = 30.0F;

   public mseKyDg5hScWdk(DbRMRVmvr4azURqL var1) {
      this.predictor = var1;
   }

   public AoE3L6jZfsNi4Co calculateAngle(LivingEntity var1, XkKvmK6MRjHyQ4 var2) {
      if (var1 != null && MC.player != null) {
         Vec3d var3 = this.getTargetPosition(var1, var2);
         if (var2 == XkKvmK6MRjHyQ4.FLYING_UP) {
            return OFww0FhIhm17IKBU.fromVec3d(var3.add(0.0, this.height, 0.0).subtract(MC.player.getEyePos()));
         } else {
            return var2 != XkKvmK6MRjHyQ4.TARGETTING && var2 != XkKvmK6MRjHyQ4.ATTACKING
               ? OFww0FhIhm17IKBU.cameraAngle()
               : OFww0FhIhm17IKBU.fromVec3d(var3.subtract(MC.player.getEyePos()));
         }
      } else {
         return OFww0FhIhm17IKBU.cameraAngle();
      }
   }

   public void setPredictionEnabled(boolean var1) {
      this.predictionEnabled = var1;
   }

   public void setHeight(float var1) {
      this.height = var1;
   }

   public Vec3d getTargetPosition(LivingEntity var1, XkKvmK6MRjHyQ4 var2) {
      if (var1 == null) {
         return Vec3d.ZERO;
      } else {
         return this.predictionEnabled && this.predictor.isMoving() ? this.predictor.getPredictedPosition(var1, var2) : var1.getEyePos();
      }
   }
}
