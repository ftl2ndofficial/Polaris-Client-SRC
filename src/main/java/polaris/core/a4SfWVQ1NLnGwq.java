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


import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.Pair;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.world.RaycastContext.ShapeType;

@esYAbDw
@nGBvL
@dtp3NYrM8Z
@VaQXV
public class a4SfWVQ1NLnGwq implements MinecraftInstance {
   public static final int DATASET_SWITCH_MIN_HITS = 15;
   public double aimAssistNextPointZ;
   public double aimAssistCurrentPointY;
   public final Random random = new Random();
   public double aimAssistCurrentPointX;
   public int lockedCandidateIndex;
   public double aimAssistPointLerpSpeed;
   public int lockedEntityId;
   public double aimAssistNextPointX;
   public static final int POINT_SWITCH_MAX_TICKS = 45;
   public static final oKappqV4tko SPOOKY_PRESET = XU8gu4BY3mP();
   public int nextPointSwitchTicks;
   public int pointHoldTicks;
   public static final double AIM_ASSIST_HEIGHT = 0.85;
   public static final int DATASET_SWITCH_MAX_HITS = 17;
   public int lockedDatasetIndex;
   public double aimAssistHeightNoise;
   public static final oKappqV4tko DEFAULT_PRESET = new oKappqV4tko(
      new OPtwefIO3onPfehJA(0.0, 0.94, 0.0),
      new OPtwefIO3onPfehJA(0.0, 0.86, 0.0),
      new OPtwefIO3onPfehJA(0.0, 0.78, 0.0),
      new OPtwefIO3onPfehJA(0.0, 0.7, 0.0),
      new OPtwefIO3onPfehJA(0.0, 0.62, 0.0),
      new OPtwefIO3onPfehJA(0.0, 0.54, 0.0),
      new OPtwefIO3onPfehJA(0.0, 0.46, 0.0),
      new OPtwefIO3onPfehJA(0.24, 0.86, 0.0),
      new OPtwefIO3onPfehJA(-0.24, 0.86, 0.0),
      new OPtwefIO3onPfehJA(0.0, 0.86, 0.24),
      new OPtwefIO3onPfehJA(0.0, 0.86, -0.24),
      new OPtwefIO3onPfehJA(0.24, 0.78, 0.24),
      new OPtwefIO3onPfehJA(0.24, 0.78, -0.24),
      new OPtwefIO3onPfehJA(-0.24, 0.78, 0.24),
      new OPtwefIO3onPfehJA(-0.24, 0.78, -0.24),
      new OPtwefIO3onPfehJA(0.36, 0.7, 0.0),
      new OPtwefIO3onPfehJA(-0.36, 0.7, 0.0),
      new OPtwefIO3onPfehJA(0.0, 0.7, 0.36),
      new OPtwefIO3onPfehJA(0.0, 0.7, -0.36),
      new OPtwefIO3onPfehJA(0.22, 0.62, 0.22),
      new OPtwefIO3onPfehJA(0.22, 0.62, -0.22),
      new OPtwefIO3onPfehJA(-0.22, 0.62, 0.22),
      new OPtwefIO3onPfehJA(-0.22, 0.62, -0.22)
   );
   private static final S340NzCNnGW[] DATASETS = new S340NzCNnGW[]{
      new S340NzCNnGW(0.14, 0.94, 0.7, 6, 0.24, true, 0.25, 0.0, 0.12, 0.16, 0.78),
      new S340NzCNnGW(0.24, 0.98, 0.84, 10, 0.32, true, 0.2, 0.01, 0.16, 0.2, 0.66),
      new S340NzCNnGW(0.1, 0.86, 0.54, 8, 0.38, true, 0.28, 0.02, 0.18, 0.24, 0.62),
      new S340NzCNnGW(0.34, 0.99, 0.9, 12, 0.28, true, 0.18, 0.0, 0.14, 0.18, 0.7),
      new S340NzCNnGW(0.42, 0.96, 0.78, 7, 0.18, false, 0.35, 0.03, 0.08, 0.1, 0.74),
      new S340NzCNnGW(0.18, 0.74, 0.58, 9, 0.44, true, 0.22, 0.01, 0.22, 0.26, 0.58),
      new S340NzCNnGW(0.52, 1.0, 0.92, 11, 0.2, true, 0.42, 0.0, 0.1, 0.14, 0.72),
      new S340NzCNnGW(0.06, 0.68, 0.42, 7, 0.34, true, 0.3, 0.04, 0.2, 0.22, 0.6),
      new S340NzCNnGW(0.3, 0.88, 0.64, 13, 0.46, true, 0.16, 0.02, 0.26, 0.28, 0.52),
      new S340NzCNnGW(0.6, 0.99, 0.86, 6, 0.4, true, 0.24, 0.0, 0.18, 0.2, 0.64),
      new S340NzCNnGW(0.12, 0.98, 0.76, 15, 0.12, false, 0.12, 0.06, 0.14, 0.12, 0.8),
      new S340NzCNnGW(0.2, 0.9, 0.7, 5, 0.5, true, 0.26, 0.0, 0.3, 0.3, 0.48),
      new S340NzCNnGW(0.36, 0.82, 0.72, 8, 0.26, true, 0.38, 0.02, 0.12, 0.18, 0.68),
      new S340NzCNnGW(0.08, 0.52, 0.36, 6, 0.42, true, 0.32, 0.03, 0.24, 0.24, 0.56),
      new S340NzCNnGW(0.7, 1.0, 0.94, 9, 0.3, true, 0.34, 0.01, 0.16, 0.16, 0.76),
      new S340NzCNnGW(0.16, 0.92, 0.62, 12, 0.56, true, 0.18, 0.01, 0.34, 0.32, 0.44),
      new S340NzCNnGW(0.28, 0.94, 0.82, 10, 0.08, false, 0.48, 0.08, 0.06, 0.08, 0.86),
      new S340NzCNnGW(0.04, 0.98, 0.5, 16, 0.36, true, 0.1, 0.03, 0.28, 0.26, 0.5),
      new S340NzCNnGW(0.48, 0.98, 0.88, 14, 0.52, true, 0.2, 0.0, 0.32, 0.34, 0.46),
      new S340NzCNnGW(0.22, 0.78, 0.66, 4, 0.16, false, 0.55, 0.1, 0.04, 0.06, 0.9),
      new S340NzCNnGW(0.1, 1.0, 0.8, 18, 0.48, true, 0.14, 0.02, 0.36, 0.36, 0.42),
      new S340NzCNnGW(0.4, 0.9, 0.56, 9, 0.6, true, 0.24, 0.0, 0.4, 0.38, 0.4),
      new S340NzCNnGW(0.58, 0.98, 0.74, 7, 0.24, true, 0.3, 0.04, 0.18, 0.18, 0.66)
   };
   public static final double MAX_OFFSET_LENGTH = 0.5;
   public double aimAssistNextPointY;
   public long aimAssistHeightNoiseUpdatedAtMs;
   public int datasetIndex;
   public int aimAssistEntityId;
   public int nextDatasetSwitchHitCount;
   public Vec3d offset = Vec3d.ZERO;
   public static final int POINT_SWITCH_MIN_TICKS = 41;
   public long aimAssistNextPointChangeAtMs;
   public double aimAssistCurrentPointZ;
   public int lastAttackCount;
   public static final int TELEPORT_TOP_CANDIDATES = 4;

   public a4SfWVQ1NLnGwq() {
      this.datasetIndex = 0;
      this.lockedCandidateIndex = -1;
      this.lockedDatasetIndex = -1;
      this.lockedEntityId = -1;
      this.pointHoldTicks = 0;
      this.nextPointSwitchTicks = 0;
      this.lastAttackCount = 0;
      this.nextDatasetSwitchHitCount = -1;
      this.aimAssistEntityId = -1;
   }

   public Vec3d V0xgzov0Q(List<Vec3d> var1, AoE3L6jZfsNi4Co var2) {
      if (mc.player == null) {
         return null;
      }

      Vec3d var3 = mc.player.getEyePos();
      return var1.stream().min(Comparator.comparingDouble(var3x -> this.tdMiilMp(var3, var3x, var2))).orElse(null);
   }

   public int zwaGsTpjFG() {
      return 15 + this.random.nextInt(3);
   }

   public static void SaAR6AW(List<OPtwefIO3onPfehJA> var0, double var1, double var3) {
      var0.add(new OPtwefIO3onPfehJA(var3, var1, 0.0));
      var0.add(new OPtwefIO3onPfehJA(-var3, var1, 0.0));
      var0.add(new OPtwefIO3onPfehJA(0.0, var1, var3));
      var0.add(new OPtwefIO3onPfehJA(0.0, var1, -var3));
   }

   public int wdhZkP4(List<Vec3d> var1, Box var2, AoE3L6jZfsNi4Co var3, S340NzCNnGW var4, int var5) {
      ArrayList var6 = new ArrayList();
      if (mc.player == null) {
         return 0;
      }

      Vec3d var7 = mc.player.getEyePos();

      for (int var8 = 0; var8 < var1.size(); var8++) {
         double var9 = this.ceEfQRJYEz(var7, (Vec3d)var1.get(var8), var2, var3, var4);
         var6.add(new bsh8ZG1PbfKS1(var8, var9));
      }

      var6.sort(Comparator.comparingDouble(bsh8ZG1PbfKS1::score));
      int var13 = Math.min(4, var6.size());
      if (var13 <= 1) {
         return ((bsh8ZG1PbfKS1)var6.getFirst()).index();
      }

      ArrayList var14 = new ArrayList();
      Vec3d var10 = var5 >= 0 && var5 < var1.size() ? (Vec3d)var1.get(var5) : null;

      for (int var11 = 0; var11 < var13; var11++) {
         int var12 = ((bsh8ZG1PbfKS1)var6.get(var11)).index();
         if (var12 != var5 && (var10 == null || !(var10.distanceTo((Vec3d)var1.get(var12)) < 0.045))) {
            var14.add(var12);
         }
      }

      if (var14.isEmpty()) {
         for (int var15 = 0; var15 < var13; var15++) {
            int var16 = ((bsh8ZG1PbfKS1)var6.get(var15)).index();
            if (var16 != var5) {
               var14.add(var16);
            }
         }
      }

      return var14.isEmpty() ? ((bsh8ZG1PbfKS1)var6.getFirst()).index() : (Integer)var14.get(this.random.nextInt(var14.size()));
   }

   public Vec3d LAEOICajy(List<Vec3d> var1, Box var2, AoE3L6jZfsNi4Co var3, S340NzCNnGW var4) {
      if (mc.player == null) {
         return null;
      }

      Vec3d var5 = mc.player.getEyePos();
      return var1.stream().min(Comparator.comparingDouble(var5x -> this.ceEfQRJYEz(var5, var5x, var2, var3, var4))).orElse(null);
   }

   public void pVpCjCpQTf7W(LivingEntity var1) {
      long var2 = System.currentTimeMillis();
      if (this.aimAssistEntityId != var1.getId()) {
         this.aimAssistEntityId = var1.getId();
         this.aimAssistCurrentPointX = 0.0;
         this.aimAssistCurrentPointY = 0.0;
         this.aimAssistCurrentPointZ = 0.0;
         this.aimAssistHeightNoise = this.JPMkgu9r(-0.02, 0.02);
         this.aimAssistHeightNoiseUpdatedAtMs = var2;
         this.aimAssistPointLerpSpeed = this.JPMkgu9r(0.025, 0.065);
         this.HadxGWcnxWw(var2);
      }

      if (var2 - this.aimAssistHeightNoiseUpdatedAtMs > this.fjWou3lyE(180L, 450L)) {
         this.aimAssistHeightNoise = MathHelper.clamp(this.aimAssistHeightNoise + this.JPMkgu9r(-0.006, 0.006), -0.025, 0.025);
         this.aimAssistHeightNoiseUpdatedAtMs = var2;
      }

      if (var2 >= this.aimAssistNextPointChangeAtMs) {
         this.HadxGWcnxWw(var2);
      }

      double var4 = this.aimAssistPointLerpSpeed + this.JPMkgu9r(-0.002, 0.002);
      this.aimAssistCurrentPointX = this.aimAssistCurrentPointX + (this.aimAssistNextPointX - this.aimAssistCurrentPointX) * var4;
      this.aimAssistCurrentPointY = this.aimAssistCurrentPointY + (this.aimAssistNextPointY - this.aimAssistCurrentPointY) * var4;
      this.aimAssistCurrentPointZ = this.aimAssistCurrentPointZ + (this.aimAssistNextPointZ - this.aimAssistCurrentPointZ) * var4;
   }

   public long fjWou3lyE(long var1, long var3) {
      return var1 + (long)(this.random.nextDouble() * (var3 - var1 + 1L));
   }

   public Pair<Vec3d, Box> computeVector(LivingEntity var1, float var2, AoE3L6jZfsNi4Co var3, Vec3d var4, boolean var5) {
      if (mc.player == null) {
         return new Pair(var1.getEyePos(), var1.getBoundingBox());
      }

      if (this.s9kRnyhwzcI()) {
         Pair var10 = this.umNKjVhbEr(var1, var2, var5);
         Vec3d var11 = this.bgM3YgihYFGq(var1, (List<Vec3d>)var10.getLeft(), (Box)var10.getRight(), var3, this.maAyYBCi67h());
         this.offset = Vec3d.ZERO;
         Vec3d var12 = var1.getEyePos();
         return new Pair((var11 == null ? var12 : var11).add(this.offset), (Box)var10.getRight());
      }

      if (this.mHZQHo4lWHLg()) {
         return this.UfRCAeGXI(var1, var2, var5);
      }

      S340NzCNnGW var6 = this.maAyYBCi67h();
      Pair var7 = this.TacbF5AdL(var1, var2, var5, this.kqyiDieQbHso());
      Vec3d var8 = this.bgM3YgihYFGq(var1, (List<Vec3d>)var7.getLeft(), (Box)var7.getRight(), var3, var6);
      Vec3d var9 = var1.getEyePos();
      return new Pair(var8 == null ? var9 : var8, (Box)var7.getRight());
   }

   public Vec3d oVBuFcJTt(Vec3d var1) {
      double var2 = var1.length();
      return !(var2 <= 0.5) && var2 != 0.0 ? var1.multiply(0.5 / var2) : var1;
   }

   public Pair<List<Vec3d>, Box> generateCandidatePoints(LivingEntity var1, float var2, boolean var3) {
      if (this.s9kRnyhwzcI()) {
         return this.umNKjVhbEr(var1, var2, var3);
      } else if (this.mHZQHo4lWHLg()) {
         Pair var4 = this.UfRCAeGXI(var1, var2, var3);
         return new Pair(List.of((Vec3d)var4.getLeft()), (Box)var4.getRight());
      } else {
         return this.TacbF5AdL(var1, var2, var3, this.kqyiDieQbHso());
      }
   }

   public void kvsOsvMP() {
      this.lockedCandidateIndex = -1;
      this.lockedDatasetIndex = -1;
      this.lockedEntityId = -1;
      this.pointHoldTicks = 0;
      this.nextPointSwitchTicks = 0;
   }

   public double tdMiilMp(Vec3d var1, Vec3d var2, AoE3L6jZfsNi4Co var3) {
      AoE3L6jZfsNi4Co var4 = OFww0FhIhm17IKBU.fromVec3d(var2.subtract(var1));
      AoE3L6jZfsNi4Co var5 = OFww0FhIhm17IKBU.calculateDelta(var3, var4);
      return Math.hypot(var5.getYaw(), var5.getPitch());
   }

   private Pair<List<Vec3d>, Box> umNKjVhbEr(LivingEntity var1, float var2, boolean var3) {
      Box var4 = var1.getBoundingBox();
      double var5 = var4.getLengthY() / 10.0;
      double var7 = var5 <= 0.0 ? 0.1 : var5;
      ArrayList var9 = new ArrayList();
      if (mc.player == null) {
         return new Pair(var9, var4);
      }

      Vec3d var10 = mc.player.getEyePos();
      Vec3d var11 = var4.getCenter();

      for (double var12 = var4.minY; var12 <= var4.maxY + 1.0E-4; var12 += var7) {
         Vec3d var14 = new Vec3d(var11.x, var12, var11.z);
         if (this.pztLAnNKq2(var10, var14, var2, var3)) {
            var9.add(var14);
         }
      }

      return new Pair(var9, var4);
   }

   private Pair<List<Vec3d>, Box> TacbF5AdL(LivingEntity var1, float var2, boolean var3, oKappqV4tko var4) {
      Box var5 = var1.getBoundingBox();
      Vec3d var6 = var5.getCenter();
      double var7 = Math.max(var5.getLengthY(), 0.1);
      double var9 = var5.getLengthX() * 0.5;
      double var11 = var5.getLengthZ() * 0.5;
      ArrayList var13 = new ArrayList();
      if (mc.player == null) {
         return new Pair(var13, var5);
      }

      Vec3d var14 = mc.player.getEyePos();

      for (OPtwefIO3onPfehJA var18 : var4.points) {
         Vec3d var19 = new Vec3d(var6.x + var9 * var18.x, var5.minY + var7 * var18.y, var6.z + var11 * var18.z);
         this.VkmHEuZM(var13, var14, var19, var2, var3);
      }

      return new Pair(var13, var5);
   }

   public static oKappqV4tko XU8gu4BY3mP() {
      ArrayList var0 = new ArrayList();
      double[] var1 = new double[]{0.98, 0.94, 0.9, 0.86, 0.82, 0.78, 0.74, 0.7, 0.66, 0.62, 0.58, 0.54};

      for (double var5 : var1) {
         var0.add(new OPtwefIO3onPfehJA(0.0, var5, 0.0));
      }

      double[] var10 = new double[]{0.94, 0.9, 0.86};
      double[] var11 = new double[]{0.8, 0.74};
      double[] var12 = new double[]{0.68, 0.6};

      for (double var8 : var10) {
         SaAR6AW(var0, var8, 0.12);
         SaAR6AW(var0, var8, 0.2);
         yRu5rfKFeeC(var0, var8, 0.14);
      }

      for (double var20 : var11) {
         SaAR6AW(var0, var20, 0.16);
         SaAR6AW(var0, var20, 0.28);
         SaAR6AW(var0, var20, 0.38);
         yRu5rfKFeeC(var0, var20, 0.18);
         yRu5rfKFeeC(var0, var20, 0.28);
      }

      for (double var21 : var12) {
         SaAR6AW(var0, var21, 0.18);
         SaAR6AW(var0, var21, 0.32);
         yRu5rfKFeeC(var0, var21, 0.22);
         yRu5rfKFeeC(var0, var21, 0.32);
      }

      return new oKappqV4tko((OPtwefIO3onPfehJA[]) (Object) var0.toArray(OPtwefIO3onPfehJA[]::new));
   }

   public void HadxGWcnxWw(long var1) {
      this.aimAssistNextPointX = this.JPMkgu9r(-0.35, 0.35);
      this.aimAssistNextPointY = this.JPMkgu9r(-0.12, 0.12);
      this.aimAssistNextPointZ = this.JPMkgu9r(-0.35, 0.35);
      this.aimAssistNextPointChangeAtMs = var1 + this.fjWou3lyE(600L, 1900L);
      this.aimAssistPointLerpSpeed = this.JPMkgu9r(0.008, 0.025);
   }

   public oKappqV4tko kqyiDieQbHso() {
      AuraModule var1 = AuraModule.getInstance();
      return var1 == null
            || !var1.isEnabled()
            || !var1.getMode().is("SpookyTime")
               && !var1.getMode().is("FunTime")
               && !var1.getMode().is("FunTime FOV")
         ? DEFAULT_PRESET
         : SPOOKY_PRESET;
   }

   public double JPMkgu9r(double var1, double var3) {
      return var1 + this.random.nextDouble() * (var3 - var1);
   }

   public void YXV7ZH(Vec3d var1, S340NzCNnGW var2) {
      Vec3d var3 = new Vec3d(
         this.random.nextGaussian() * var2.offsetScale * 0.45,
         this.random.nextGaussian() * var2.offsetScale * 0.22,
         this.random.nextGaussian() * var2.offsetScale * 0.45
      );
      if (var1 == null) {
         this.offset = this.oVBuFcJTt(this.offset.multiply(var2.offsetRetention).add(var3));
      } else {
         Vec3d var4 = new Vec3d(
            this.random.nextGaussian() * var1.x * var2.offsetScale * 2.0,
            this.random.nextGaussian() * var1.y * var2.offsetScale * 1.35,
            this.random.nextGaussian() * var1.z * var2.offsetScale * 2.0
         );
         this.offset = this.oVBuFcJTt(this.offset.multiply(var2.offsetRetention).add(var4).add(var3));
      }
   }

   public static void yRu5rfKFeeC(List<OPtwefIO3onPfehJA> var0, double var1, double var3) {
      var0.add(new OPtwefIO3onPfehJA(var3, var1, var3));
      var0.add(new OPtwefIO3onPfehJA(var3, var1, -var3));
      var0.add(new OPtwefIO3onPfehJA(-var3, var1, var3));
      var0.add(new OPtwefIO3onPfehJA(-var3, var1, -var3));
   }

   public S340NzCNnGW maAyYBCi67h() {
      AuraModule var1 = AuraModule.getInstance();
      GQrheGCXjYl var2 = var1 == null ? null : var1.getAttackHandlerRaw();
      int var3 = var2 == null ? this.lastAttackCount : var2.getCount();
      if (this.nextDatasetSwitchHitCount >= 0 && var3 >= this.lastAttackCount) {
         this.lastAttackCount = var3;
         if (var3 < this.nextDatasetSwitchHitCount) {
            return DATASETS[this.datasetIndex];
         }

         int var4 = 1 + this.random.nextInt(DATASETS.length - 1);
         this.datasetIndex = (this.datasetIndex + var4) % DATASETS.length;
         this.kvsOsvMP();
         this.nextDatasetSwitchHitCount = var3 + this.zwaGsTpjFG();
         return DATASETS[this.datasetIndex];
      } else {
         this.lastAttackCount = var3;
         this.nextDatasetSwitchHitCount = var3 + this.zwaGsTpjFG();
         return DATASETS[this.datasetIndex];
      }
   }

   public boolean pztLAnNKq2(Vec3d var1, Vec3d var2, float var3, boolean var4) {
      if (var1.squaredDistanceTo(var2) > var3 * var3) {
         return false;
      }

      if (var4) {
         return true;
      }

      BlockHitResult var5 = HntqhStC9KtpO.raycast(var1, var2, ShapeType.COLLIDER);
      return var5 == null || var5.getType() != net.minecraft.util.hit.HitResult.Type.BLOCK;
   }

   public boolean s9kRnyhwzcI() {
      AuraModule var1 = AuraModule.getInstance();
      return var1 != null && var1.isEnabled() && var1.getMode().is("FunTime");
   }

   public int VixYKLiINCBZ() {
      return 41 + this.random.nextInt(5);
   }

   public Vec3d bgM3YgihYFGq(LivingEntity var1, List<Vec3d> var2, Box var3, AoE3L6jZfsNi4Co var4, S340NzCNnGW var5) {
      if (var2.isEmpty()) {
         this.kvsOsvMP();
         return null;
      }

      this.pointHoldTicks++;
      boolean var6 = this.lockedEntityId != var1.getId();
      boolean var7 = this.nextPointSwitchTicks <= 0 || this.pointHoldTicks >= this.nextPointSwitchTicks;
      if (var6 || this.lockedDatasetIndex != this.datasetIndex || this.lockedCandidateIndex < 0 || this.lockedCandidateIndex >= var2.size() || var7) {
         this.lockedCandidateIndex = this.wdhZkP4(var2, var3, var4, var5, this.lockedCandidateIndex);
         this.lockedDatasetIndex = this.datasetIndex;
         this.lockedEntityId = var1.getId();
         this.pointHoldTicks = 0;
         this.nextPointSwitchTicks = this.VixYKLiINCBZ();
      }

      return (Vec3d)var2.get(this.lockedCandidateIndex);
   }

   public boolean mHZQHo4lWHLg() {
      AuraModule var1 = AuraModule.getInstance();
      return var1 != null && var1.isEnabled() && var1.getMode().is("AimAssist");
   }

   private Pair<List<Vec3d>, Box> noKHx78(LivingEntity var1, float var2, boolean var3, S340NzCNnGW var4) {
      Box var5 = var1.getBoundingBox();
      Vec3d var6 = var5.getCenter();
      double var7 = Math.max(var5.getLengthY(), 0.1);
      double var9 = var5.minY + var7 * var4.minHeight;
      double var11 = var5.minY + var7 * var4.maxHeight;
      double var13 = Math.max((var11 - var9) / Math.max(var4.verticalSamples, 1), 0.05);
      double var15 = Math.min(var5.getLengthX(), var5.getLengthZ()) * var4.lateralRadius;
      ArrayList var17 = new ArrayList();
      if (mc.player == null) {
         return new Pair(var17, var5);
      }

      Vec3d var18 = mc.player.getEyePos();

      for (double var19 = var9; var19 <= var11 + 1.0E-4; var19 += var13) {
         this.VkmHEuZM(var17, var18, new Vec3d(var6.x, var19, var6.z), var2, var3);
         if (!(var15 <= 0.0)) {
            this.VkmHEuZM(var17, var18, new Vec3d(var6.x + var15, var19, var6.z), var2, var3);
            this.VkmHEuZM(var17, var18, new Vec3d(var6.x - var15, var19, var6.z), var2, var3);
            this.VkmHEuZM(var17, var18, new Vec3d(var6.x, var19, var6.z + var15), var2, var3);
            this.VkmHEuZM(var17, var18, new Vec3d(var6.x, var19, var6.z - var15), var2, var3);
            if (var4.diagonalPoints) {
               double var21 = var15 * 0.70710678118;
               this.VkmHEuZM(var17, var18, new Vec3d(var6.x + var21, var19, var6.z + var21), var2, var3);
               this.VkmHEuZM(var17, var18, new Vec3d(var6.x + var21, var19, var6.z - var21), var2, var3);
               this.VkmHEuZM(var17, var18, new Vec3d(var6.x - var21, var19, var6.z + var21), var2, var3);
               this.VkmHEuZM(var17, var18, new Vec3d(var6.x - var21, var19, var6.z - var21), var2, var3);
            }
         }
      }

      return new Pair(var17, var5);
   }

   public boolean hasValidPoint(LivingEntity var1, float var2, boolean var3) {
      if (mc.player == null) {
         return false;
      } else if (this.s9kRnyhwzcI()) {
         return !((List)this.umNKjVhbEr(var1, var2, var3).getLeft()).isEmpty();
      } else {
         return this.mHZQHo4lWHLg()
            ? this.pztLAnNKq2(mc.player.getEyePos(), (Vec3d)this.UfRCAeGXI(var1, var2, var3).getLeft(), var2, var3)
            : !((List)this.noKHx78(var1, var2, var3, this.maAyYBCi67h()).getLeft()).isEmpty();
      }
   }

   private Pair<Vec3d, Box> UfRCAeGXI(LivingEntity var1, float var2, boolean var3) {
      Box var4 = var1.getBoundingBox();
      if (mc.player == null) {
         return new Pair(var1.getEyePos(), var4);
      }

      this.pVpCjCpQTf7W(var1);
      double var5 = var1.getWidth() * 0.5;
      double var7 = MathHelper.clamp(0.85 + this.aimAssistHeightNoise + this.aimAssistCurrentPointY, 0.05, 0.95);
      Vec3d var9 = var1.getEntityPos().add(this.aimAssistCurrentPointX * var5, var1.getHeight() * var7, this.aimAssistCurrentPointZ * var5);
      if (!this.pztLAnNKq2(mc.player.getEyePos(), var9, var2, var3)) {
         Vec3d var10 = var1.getEyePos();
         if (this.pztLAnNKq2(mc.player.getEyePos(), var10, var2, var3)) {
            return new Pair(var10, var4);
         }
      }

      return new Pair(var9, var4);
   }

   public void VkmHEuZM(List<Vec3d> var1, Vec3d var2, Vec3d var3, float var4, boolean var5) {
      if (this.pztLAnNKq2(var2, var3, var4, var5)) {
         var1.add(var3);
      }
   }

   public double ceEfQRJYEz(Vec3d var1, Vec3d var2, Box var3, AoE3L6jZfsNi4Co var4, S340NzCNnGW var5) {
      double var6 = this.tdMiilMp(var1, var2, var4);
      double var8 = Math.max(var3.getLengthY(), 0.1);
      double var10 = (var2.y - var3.minY) / var8;
      double var12 = Math.abs(var10 - var5.preferredHeight) * var5.heightBias;
      double var14 = Math.hypot(var2.x - var3.getCenter().x, var2.z - var3.getCenter().z);
      double var16 = var14 * var5.lateralBias;
      double var18 = this.random.nextDouble() * var5.randomScore;
      return var6 + var12 + var16 + var18;
   }

   public void ScVMzDDDRmlS(Vec3d var1) {
      if (var1 == null) {
         this.offset = Vec3d.ZERO;
      } else {
         this.offset = new Vec3d(
            this.random.nextGaussian() * var1.x, this.random.nextGaussian() * var1.y, this.random.nextGaussian() * var1.z
         );
      }
   }
}
