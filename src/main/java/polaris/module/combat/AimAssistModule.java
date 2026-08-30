package polaris.module.combat;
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


import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.TridentItem;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.registry.RegistryKey;
import net.minecraft.item.MaceItem;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

@Ml5nP
@nGBvL
@esYAbDw
@SRt3sbY
@dtp3NYrM8Z
public class AimAssistModule extends Module {
   public double aimYawVelocity;
   public final ModeSetting noAimInInventorySetting;
   public double aimPitchVelocity;
   public double previousPitchStep;
   public double pitchWaveSpeed;
   public final ModeSetting onlyArmoredSetting;
   public long targetAcquiredAtMs;
   public Entity target;
   public final StringSetting smoothnessSetting;
   public final ModeSetting wallCheckSetting;
   public final StringSetting aimHeightSetting;
   public final KeybindSetting prioritySetting;
   public double yawWavePhase;
   public static AimAssistModule instance;
   public final ModeSetting hitInvisibleSetting;
   public long heightNoiseUpdatedAtMs;
   public long lastFrameNs;
   public double yawWaveSpeed;
   public long lastRenderAimNs;
   public double pitchWavePhase;
   public double pointLerpSpeed;
   public double currentPointY;
   public final ModeSetting disableOnWorldChangeSetting;
   public double nextPointZ;
   public final ModeSetting microMovementsSetting;
   public double speedMultiplier;
   public double nextPointX;
   public final ModeSetting onlyYawSetting;
   public long nextPointChangeAtMs;
   public final ModeSetting onlyPlayersSetting;
   public double currentPointZ;
   public double heightNoise;
   public double currentPointX;
   public RegistryKey<World> worldKey;
   public final StringSetting distanceSetting;
   public final ModeSetting ignoreNakedSetting;
   public final StringSetting speedSetting;
   public final ModeSetting drawFovRadiusSetting;
   public final StringSetting fovSetting;
   public final ModeSetting onlyWithWeaponSetting;
   private final BooleanSetting targetType = this.register(
      new BooleanSetting(
         "Targets",
         "Target type filter.",
         new String[]{
            "Players",
            "Naked Players",
            "Mobs",
            "Animals",
            "Friends",
            "Invisible",
            "Armor Stands"
         },
         "Players",
         "Mobs",
         "Animals"
      )
   );
   public final ModeSetting multipointSetting;
   public double nextPointY;
   public double previousYawStep;

   public AimAssistModule() {
      super(
         "Aim Assist",
         "Smoothly assists aiming at nearby targets.",
         Category.COMBAT
      );
      this.distanceSetting = this.register(
         new StringSetting("Distance", "Maximum target distance.", 6.0, 1.0, 6.0, 0.1)
      );
      this.fovSetting = this.register(
         new StringSetting(
            "FOV", "Target capture field of view.", 360.0, 20.0, 360.0, 1.0
         )
      );
      this.drawFovRadiusSetting = this.register(
         new ModeSetting("Draw FOV", "Draws aim assist FOV circle.", false)
      );
      this.speedSetting = this.register(
         new StringSetting("Speed", "Base aiming speed.", 4.0, 0.5, 10.0, 0.1)
      );
      this.smoothnessSetting = this.register(
         new StringSetting(
            "Smoothness", "Aiming smoothing amount.", 6.0, 1.0, 10.0, 0.1
         )
      );
      this.aimHeightSetting = this.register(
         new StringSetting(
            "Aim Height", "Aim point height on target.", 0.85, 0.0, 1.0, 0.01
         )
      );
      this.prioritySetting = this.register(
         new KeybindSetting(
            "Priority",
            "Target priority.",
            "Distance",
            "Distance",
            "Health"
         )
      );
      this.onlyWithWeaponSetting = this.register(
         new ModeSetting("Only Weapon", "Aim only while holding a weapon.", false)
      );
      this.onlyPlayersSetting = this.register(
         new ModeSetting("Only Players", "Aim only at players.", false)
      );
      this.noAimInInventorySetting = this.register(
         new ModeSetting(
            "No Inventory Aim",
            "Do not aim while a container screen is open.",
            true
         )
      );
      this.hitInvisibleSetting = this.register(
         new ModeSetting("Invisible", "Aim at invisible entities.", false)
      );
      this.onlyArmoredSetting = this.register(
         new ModeSetting("Only Armored", "Aim only at armored players.", false)
      );
      this.ignoreNakedSetting = this.register(
         new ModeSetting("Ignore Naked", "Ignore players without armor.", false)
      );
      this.onlyYawSetting = this.register(
         new ModeSetting("Only Yaw", "Only change horizontal rotation.", false)
      );
      this.multipointSetting = this.register(
         new ModeSetting(
            "Multipoint", "Use randomized aim points inside the hitbox.", true
         )
      );
      this.wallCheckSetting = this.register(
         new ModeSetting("Wall Check", "Skip targets behind full blocks.", false)
      );
      this.disableOnWorldChangeSetting = this.register(
         new ModeSetting(
            "Disable On World", "Disable module after world change.", false
         )
      );
      this.microMovementsSetting = this.register(
         new ModeSetting(
            "Micro Movements",
            "Adds small aiming noise and profile variation.",
            true
         )
      );
      this.ignoreNakedSetting.visibleWhen(() -> !this.onlyArmoredSetting.getValue());
      instance = this;
   }

   public float bkHKItGcXDVH(int var1, int var2) {
      float var3 = Math.max(0.0F, Math.min(var1, var2) * 0.5F - 2.0F);
      if (var3 <= 0.0F) {
         return 0.0F;
      }

      double var4 = this.fovSetting.getValue();
      double var6 = MathHelper.clamp(((Integer)mc.options.getFov().getValue()).intValue(), 30.0, 170.0);
      if (var4 >= var6) {
         return var3;
      }

      double var8 = MathHelper.clamp(var4 * 0.5, 0.1, 89.9);
      double var10 = MathHelper.clamp(var6 * 0.5, 1.0, 89.9);
      double var12 = Math.tan(Math.toRadians(var8)) / Math.tan(Math.toRadians(var10)) * (Math.min(var1, var2) * 0.5);
      return (float)MathHelper.clamp(var12, 0.0, var3);
   }

   public boolean Bvoo7RGjxf(MinecraftClient var1, Vec3d var2, Vec3d var3) {
      if (var1.world == null) {
         return false;
      }

      BlockHitResult var4 = var1.world.raycast(new RaycastContext(var2, var3, ShapeType.COLLIDER, FluidHandling.NONE, var1.player));
      if (var4.getType() == net.minecraft.util.hit.HitResult.Type.MISS) {
         return false;
      }

      BlockState var5 = var1.world.getBlockState(var4.getBlockPos());
      return var5.isFullCube(var1.world, var4.getBlockPos()) && var5.isOpaqueFullCube();
   }

   public Vec3d XEQFRp6Q(Entity var1) {
      return var1.getEntityPos().add(0.0, var1.getHeight() * this.aimHeightSetting.getValue(), 0.0);
   }

   public void LO8XdWYJLQ(MinecraftClient var1) {
      if (var1 != null && var1.player != null && var1.world != null) {
         RegistryKey var2 = var1.world.getRegistryKey();
         if (this.worldKey == null) {
            this.worldKey = var2;
         } else if (!this.worldKey.equals(var2)) {
            if (this.disableOnWorldChangeSetting.getValue()) {
               this.setEnabled(false);
               return;
            }

            this.ibPM6uTBw();
            this.worldKey = var2;
            return;
         }

         if ((!this.onlyWithWeaponSetting.getValue() || this.RUB1DW(var1))
            && (!this.noAimInInventorySetting.getValue() || !(var1.currentScreen instanceof HandledScreen))) {
            long var3 = System.nanoTime();
            double var5 = this.lastFrameNs > 0L ? (var3 - this.lastFrameNs) / 1.66666667E7 : 1.0;
            var5 = MathHelper.clamp(var5, 0.05, 3.0);
            this.lastFrameNs = var3;
            Entity var7 = this.QWCTPBQR(var1);
            if (var7 == null) {
               if (this.target != null) {
                  this.ibPM6uTBw();
               }
            } else {
               if (var7 != this.target) {
                  this.target = var7;
                  this.targetAcquiredAtMs = System.currentTimeMillis();
                  this.TJvqghd();
               }

               this.HFzyEap9Aa(var1, var7, var5);
            }
         } else {
            this.ibPM6uTBw();
         }
      } else {
         this.vcPVDNCSkG();
      }
   }

   public void TJvqghd() {
      ThreadLocalRandom var1 = ThreadLocalRandom.current();
      this.yawWavePhase = var1.nextDouble(Math.PI * 2);
      this.pitchWavePhase = var1.nextDouble(Math.PI * 2);
      this.yawWaveSpeed = var1.nextDouble(0.08, 0.25);
      this.pitchWaveSpeed = var1.nextDouble(0.06, 0.2);
      this.speedMultiplier = var1.nextDouble(0.75, 1.25);
      this.heightNoise = var1.nextDouble(-0.02, 0.02);
      this.heightNoiseUpdatedAtMs = System.currentTimeMillis();
      this.pointLerpSpeed = var1.nextDouble(0.025, 0.065);
      this.txvjHQwKp(var1);
   }

   public void txvjHQwKp(ThreadLocalRandom var1) {
      this.nextPointX = var1.nextDouble(-0.35, 0.35);
      this.nextPointY = var1.nextDouble(-0.12, 0.12);
      this.nextPointZ = var1.nextDouble(-0.35, 0.35);
      this.nextPointChangeAtMs = System.currentTimeMillis() + var1.nextLong(600L, 1900L);
      this.pointLerpSpeed = var1.nextDouble(0.008, 0.025);
   }

   public double[] qMAT4TKmXCd(MinecraftClient var1, Entity var2) {
      Vec3d var3 = var1.player.getEyePos();
      boolean var4 = this.microMovementsSetting.getValue();
      double var5 = this.aimHeightSetting.getValue();
      double var7 = var4 ? var5 + this.heightNoise : var5;
      double var9 = 0.0;
      double var11 = 0.0;
      double var13 = 0.0;
      if (this.multipointSetting.getValue()) {
         double var15 = var2.getWidth() * 0.5;
         var9 = this.currentPointX * var15;
         var11 = this.currentPointY;
         var13 = this.currentPointZ * var15;
      }

      double var32 = MathHelper.clamp(var7 + var11, 0.05, 0.95);
      Vec3d var17 = var2.getEntityPos().add(var9, var2.getHeight() * var32, var13);
      double var18 = var17.x - var3.x;
      double var20 = var17.y - var3.y;
      double var22 = var17.z - var3.z;
      double var24 = Math.sqrt(var18 * var18 + var22 * var22);
      double var26 = var24 < 0.001 ? var1.player.getYaw() : Math.toDegrees(Math.atan2(-var18, var22));
      double var28 = Math.sqrt(var18 * var18 + var20 * var20 + var22 * var22);
      double var30 = var28 < 0.001 ? var1.player.getPitch() : -Math.toDegrees(Math.asin(MathHelper.clamp(var20 / var28, -1.0, 1.0)));
      return new double[]{var26, var30};
   }

   public double gdDAAgx(Vec3d var1, Vec3d var2, Entity var3) {
      Vec3d var4 = this.XEQFRp6Q(var3).subtract(var1);
      double var5 = var4.length();
      if (var5 < 0.001) {
         return 0.0;
      }

      var4 = var4.multiply(1.0 / var5);
      double var7 = var2.x * var4.x + var2.y * var4.y + var2.z * var4.z;
      return Math.toDegrees(Math.acos(MathHelper.clamp(var7, -1.0, 1.0)));
   }

   @F2Bz9ynN4nZas
   public void HtenKyFw(Render3DEvent var1) {
      if (var1.getLayer() == PaO3kDfKOoHekHFY.GAME) {
         this.lastRenderAimNs = System.nanoTime();
         this.LO8XdWYJLQ(MinecraftClient.getInstance());
      }

      this.GwDWfT();
   }

   @Override
   public void onDisable() {
      this.vcPVDNCSkG();
   }

   @Override
   public void onEnable() {
      this.vcPVDNCSkG();
   }

   public boolean hkM6RMPNGwEr(MinecraftClient var1, Entity var2, LivingEntity var3) {
      if (var2.isAlive() && this.sj4koWZSrq(var2, var3)) {
         double var4 = var1.player.distanceTo(var2);
         if (!(var4 > this.distanceSetting.getValue()) && !(var4 < 0.5)) {
            Vec3d var6 = var1.player.getEyePos();
            Vec3d var7 = var1.player.getRotationVector();
            return this.gdDAAgx(var6, var7, var2) > this.fovSetting.getValue() / 2.0
               ? false
               : !this.wallCheckSetting.getValue() || !this.Bvoo7RGjxf(var1, var6, this.XEQFRp6Q(var2));
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void vcPVDNCSkG() {
      this.worldKey = null;
      this.ibPM6uTBw();
   }

   public void GwDWfT() {
      if (this.drawFovRadiusSetting.getValue() && mc.player != null && mc.world != null && mc.currentScreen == null && mc.getWindow() != null) {
         int var1 = mc.getWindow().getScaledWidth();
         int var2 = mc.getWindow().getScaledHeight();
         float var3 = this.bkHKItGcXDVH(var1, var2);
         if (!(var3 < 1.0F)) {
            float var4 = var3 * 2.0F;
            int var5 = this.target != null ? ColorUtil.rgba(127, 242, 255, 165) : ColorUtil.rgba(255, 255, 255, 95);
            GuiRenderUtil.outline360(var1 * 0.5F - var3, var2 * 0.5F - var3, var4, var4, var3, 1.2F, var5, GuiRenderUtil.outline360Range(0.0F, 360.0F, var5));
         }
      }
   }

   public void HFzyEap9Aa(MinecraftClient var1, Entity var2, double var3) {
      ThreadLocalRandom var5 = ThreadLocalRandom.current();
      boolean var6 = this.microMovementsSetting.getValue();
      long var7 = System.currentTimeMillis();
      if (var6 && var7 - this.heightNoiseUpdatedAtMs > var5.nextLong(180L, 450L)) {
         this.heightNoise = MathHelper.clamp(this.heightNoise + var5.nextDouble(-0.006, 0.006), -0.025, 0.025);
         this.heightNoiseUpdatedAtMs = var7;
      }

      if (this.multipointSetting.getValue() && var7 >= this.nextPointChangeAtMs) {
         this.txvjHQwKp(var5);
      }

      if (this.multipointSetting.getValue()) {
         double var9 = this.pointLerpSpeed + (var6 ? var5.nextDouble(-0.002, 0.002) : 0.0);
         this.currentPointX = this.currentPointX + (this.nextPointX - this.currentPointX) * var9;
         this.currentPointY = this.currentPointY + (this.nextPointY - this.currentPointY) * var9;
         this.currentPointZ = this.currentPointZ + (this.nextPointZ - this.currentPointZ) * var9;
      }

      double[] var53 = this.qMAT4TKmXCd(var1, var2);
      float var10 = var1.player.getYaw();
      float var11 = var1.player.getPitch();
      boolean var12 = this.onlyYawSetting.getValue();
      double var13 = MathHelper.wrapDegrees(var53[0] - var10);
      double var15 = var53[1] - var11;
      double var17;
      if (var12) {
         double var19 = var6 ? 8.0 + var5.nextDouble(4.0) : 10.0;
         double var21 = Math.abs(var15);
         if (var21 > var19) {
            double var23 = var6 ? 0.06 + var5.nextDouble(0.06) : 0.08;
            var17 = (var15 - Math.signum(var15) * var19) * var23;
         } else {
            var17 = 0.0;
         }
      } else {
         var17 = var15;
      }

      double var54 = var12 ? Math.abs(var13) : Math.sqrt(var13 * var13 + var17 * var17);
      if (var54 < 0.05) {
         this.aimYawVelocity *= 0.35;
         this.aimPitchVelocity *= 0.35;
      } else {
         double var55 = this.speedSetting.getValue() * (var6 ? this.speedMultiplier : 1.0);
         double var56 = MathHelper.clamp((this.smoothnessSetting.getValue() - 1.0) / 9.0, 0.0, 1.0);
         double var25 = MathHelper.clamp(var54 / 35.0, 0.0, 1.0);
         double var27 = 1.0 - var56 * 0.18 + var25 * 0.18;
         double var29 = 1.0 - var56 * 0.85;
         double var31 = MathHelper.clamp((var7 - this.targetAcquiredAtMs) / 180.0, 0.0, 1.0);
         double var33 = (0.012 + var55 * 0.0026) * (0.45 + var31 * 0.55) * var27;
         double var35 = (var6 ? 0.74 : 0.78) - var56 * 0.035;
         double var37 = (0.55 + var55 * 0.5) * (1.0 + var25 * 0.55 - var56 * 0.04);
         double var39 = (0.36 + var55 * 0.36) * (1.0 + var25 * 0.42 - var56 * 0.04);
         if (var54 > 25.0) {
            double var41 = MathHelper.clamp((var54 - 25.0) / 55.0, 0.0, 1.0);
            var33 *= 1.0 + var41 * 0.55;
            var37 *= 1.0 + var41 * 0.35;
            var39 *= 1.0 + var41 * 0.25;
         }

         this.aimYawVelocity += var13 * var33 * var3;
         this.aimPitchVelocity += var17 * var33 * var3;
         this.aimYawVelocity *= var35;
         this.aimPitchVelocity *= var35;
         this.aimYawVelocity = MathHelper.clamp(this.aimYawVelocity, -var37, var37);
         this.aimPitchVelocity = MathHelper.clamp(this.aimPitchVelocity, -var39, var39);
         if (Math.abs(var13) < 1.2) {
            this.aimYawVelocity *= 0.55;
         }

         if (Math.abs(var17) < 1.2) {
            this.aimPitchVelocity *= 0.55;
         }

         double var57 = this.aimYawVelocity;
         double var43 = this.aimPitchVelocity;
         if (var6) {
            this.yawWavePhase = this.yawWavePhase + this.yawWaveSpeed * 0.45;
            this.pitchWavePhase = this.pitchWavePhase + this.pitchWaveSpeed * 0.45;
            var57 += Math.sin(this.yawWavePhase) * 0.012 * var29;
            var43 += Math.cos(this.pitchWavePhase) * 0.008 * var29;
         }

         double var45 = 0.62 - var56 * 0.22 + var25 * 0.22;
         var57 = this.pE4SD7XZvw(this.previousYawStep, var57, var45);
         var43 = this.pE4SD7XZvw(this.previousPitchStep, var43, var45);
         double var47 = 1.0 - var56 * 0.1 + var25 * 0.3;
         double var49 = (var6 ? 0.2 + var55 * 0.22 : 0.2 + var55 * 0.26) * var47;
         double var51 = (var6 ? 0.1 + var55 * 0.16 : 0.1 + var55 * 0.2) * var47;
         var57 = this.HfKvtlyzQyL(var57, this.previousYawStep, var49);
         var43 = this.HfKvtlyzQyL(var43, this.previousPitchStep, var51);
         var57 = this.pRwlxna(var57, var13);
         var43 = this.pRwlxna(var43, var17);
         this.previousYawStep = var57;
         this.previousPitchStep = var43;
         if (!(Math.abs(var57) < 0.003) || !(Math.abs(var43) < 0.003)) {
            var1.player.setYaw(var10 + (float)var57);
            var1.player.setPitch(MathHelper.clamp(var11 + (float)var43, -90.0F, 90.0F));
         }
      }
   }

   @Override
   public void onTick(MinecraftClient var1) {
      long var2 = System.nanoTime();
      if (this.lastRenderAimNs == 0L || var2 - this.lastRenderAimNs > 75000000L) {
         this.LO8XdWYJLQ(var1);
      }
   }

   public double HfKvtlyzQyL(double var1, double var3, double var5) {
      double var7 = var1 - var3;
      return Math.abs(var7) > var5 ? var3 + Math.signum(var7) * var5 : var1;
   }

   public double pRwlxna(double var1, double var3) {
      return Math.abs(var1) > Math.abs(var3) ? var3 : var1;
   }

   public boolean RUB1DW(MinecraftClient var1) {
      if (var1.player == null) {
         return false;
      }

      Item var2 = var1.player.getMainHandStack().getItem();
      return var2 == Items.WOODEN_SWORD
         || var2 == Items.STONE_SWORD
         || var2 == Items.IRON_SWORD
         || var2 == Items.GOLDEN_SWORD
         || var2 == Items.DIAMOND_SWORD
         || var2 == Items.NETHERITE_SWORD
         || var2 instanceof AxeItem
         || var2 instanceof TridentItem
         || var2 instanceof MaceItem;
   }

   public void ibPM6uTBw() {
      this.target = null;
      this.targetAcquiredAtMs = 0L;
      this.lastFrameNs = 0L;
      this.lastRenderAimNs = 0L;
      this.previousYawStep = 0.0;
      this.previousPitchStep = 0.0;
      this.aimYawVelocity = 0.0;
      this.aimPitchVelocity = 0.0;
      this.currentPointX = 0.0;
      this.currentPointY = 0.0;
      this.currentPointZ = 0.0;
      this.nextPointX = 0.0;
      this.nextPointY = 0.0;
      this.nextPointZ = 0.0;
      this.nextPointChangeAtMs = 0L;
      this.TJvqghd();
   }

   public boolean xQHKX5s() {
      return this.hitInvisibleSetting.getValue() || this.targetType.isSelected("Invisible");
   }

   public boolean leEba0d(LivingEntity var1) {
      for (EquipmentSlot var5 : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
         ItemStack var6 = var1.getEquippedStack(var5);
         if (!var6.isEmpty()) {
            return true;
         }
      }

      return false;
   }

   public static AimAssistModule getInstance() {
      return instance;
   }

   public boolean sj4koWZSrq(Entity var1, LivingEntity var2) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var3.player == null || var1 == var3.player || !var1.isAlive() || var2.getHealth() <= 0.0F) {
         return false;
      }

      if (this.onlyPlayersSetting.getValue() && !(var1 instanceof PlayerEntity)) {
         return false;
      }

      if (var2.isInvisible() && !this.xQHKX5s()) {
         return false;
      }

      if (var1 instanceof PlayerEntity var4) {
         if (!AntiBotModule.shouldIgnore(var4) || var4.isInvisible() && this.xQHKX5s()) {
            boolean var5 = this.leEba0d(var2);
            if (this.onlyArmoredSetting.getValue() && !var5) {
               return false;
            } else if (this.ignoreNakedSetting.getValue() && !var5) {
               return false;
            } else {
               return XLOymh3OITXWHWZBBe.isFriend(var4)
                  ? this.targetType.isSelected("Friends")
                  : this.targetType.isSelected("Players")
                     || !var5 && this.targetType.isSelected("Naked Players");
            }
         } else {
            return false;
         }
      } else if (var1 instanceof AnimalEntity) {
         return this.targetType.isSelected("Animals");
      } else if (var1 instanceof MobEntity) {
         return this.targetType.isSelected("Mobs");
      } else {
         return var1 instanceof ArmorStandEntity ? this.targetType.isSelected("Armor Stands") : false;
      }
   }

   public double pE4SD7XZvw(double var1, double var3, double var5) {
      double var7 = MathHelper.clamp(var5, 0.05, 1.0);
      return var1 + (var3 - var1) * var7;
   }

   public Entity QWCTPBQR(MinecraftClient var1) {
      if (this.target instanceof LivingEntity var2 && this.hkM6RMPNGwEr(var1, this.target, var2)) {
         return this.target;
      } else {
         double var19 = this.distanceSetting.getValue();
         double var4 = this.fovSetting.getValue() / 2.0;
         boolean var6 = this.prioritySetting.isSelected("Health");
         Entity var7 = null;
         double var8 = Double.MAX_VALUE;
         Vec3d var10 = var1.player.getEyePos();
         Vec3d var11 = var1.player.getRotationVector();

         for (Entity var13 : var1.world.getEntities()) {
            if (var13 instanceof LivingEntity var14 && this.sj4koWZSrq(var13, var14)) {
               double var15 = var1.player.distanceTo(var13);
               if (!(var15 > var19)
                  && !(var15 < 0.5)
                  && (!this.wallCheckSetting.getValue() || !this.Bvoo7RGjxf(var1, var10, this.XEQFRp6Q(var13)))
                  && !(this.gdDAAgx(var10, var11, var13) > var4)) {
                  double var17 = var6 ? var14.getHealth() : var15;
                  if (var17 < var8) {
                     var8 = var17;
                     var7 = var13;
                  }
               }
            }
         }

         return var7;
      }
   }
}
