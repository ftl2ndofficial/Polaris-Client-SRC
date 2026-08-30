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


import java.util.List;

@nGBvL
@Ml5nP
public class nuvXIkd3YEZQ7PmIc4 {
   public float minDistance;
   public float maxDistance;
   public float minHealth;
   public float maxHealth;
   public int minArmor;
   public int maxArmor;
   public double minFov;
   public double maxFov;

   public nuvXIkd3YEZQ7PmIc4(float minDistance, float maxDistance, float minHealth, float maxHealth, int minArmor, int maxArmor, double minFov, double maxFov) {
      this.minDistance = minDistance;
      this.maxDistance = maxDistance;
      this.minHealth = minHealth;
      this.maxHealth = maxHealth;
      this.minArmor = minArmor;
      this.maxArmor = maxArmor;
      this.minFov = minFov;
      this.maxFov = maxFov;
   }
   public nuvXIkd3YEZQ7PmIc4() {}

   public float minDistance() { return this.minDistance; }
   public float maxDistance() { return this.maxDistance; }
   public float minHealth() { return this.minHealth; }
   public float maxHealth() { return this.maxHealth; }
   public int minArmor() { return this.minArmor; }
   public int maxArmor() { return this.maxArmor; }
   public double minFov() { return this.minFov; }
   public double maxFov() { return this.maxFov; }

   public static nuvXIkd3YEZQ7PmIc4 STNyAlAe(List<w83vxFbsuE> var0) {
      if (var0.isEmpty()) {
         return new nuvXIkd3YEZQ7PmIc4(0.0F, 0.0F, 0.0F, 0.0F, 0, 0, 0.0, 0.0);
      }

      float var1 = Float.MAX_VALUE;
      float var2 = -Float.MAX_VALUE;
      float var3 = Float.MAX_VALUE;
      float var4 = -Float.MAX_VALUE;
      int var5 = Integer.MAX_VALUE;
      int var6 = Integer.MIN_VALUE;
      double var7 = Double.MAX_VALUE;
      double var9 = -Double.MAX_VALUE;

      for (w83vxFbsuE var12 : (java.util.Collection<w83vxFbsuE>)(java.util.Collection<?>)var0) {
         var1 = Math.min(var1, var12.distance());
         var2 = Math.max(var2, var12.distance());
         var3 = Math.min(var3, var12.health());
         var4 = Math.max(var4, var12.health());
         var5 = Math.min(var5, var12.armor());
         var6 = Math.max(var6, var12.armor());
         var7 = Math.min(var7, var12.fov());
         var9 = Math.max(var9, var12.fov());
      }

      return new nuvXIkd3YEZQ7PmIc4(var1, var2, var3, var4, var5, var6, var7, var9);
   }

   public double sphN5dRt7Ix(w83vxFbsuE var1) {
      return this.iMbNLammHiQr(var1.distance(), this.minDistance, this.maxDistance)
         + this.iMbNLammHiQr(var1.health(), this.minHealth, this.maxHealth)
         + 1.0
         - this.iMbNLammHiQr(var1.armor(), this.minArmor, this.maxArmor)
         + this.iMbNLammHiQr(var1.fov(), this.minFov, this.maxFov);
   }

   public double iMbNLammHiQr(double var1, double var3, double var5) {
      return Double.compare(var5, var3) == 0 ? 0.0 : (var1 - var3) / (var5 - var3);
   }
}
