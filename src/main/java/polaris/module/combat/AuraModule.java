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


import net.minecraft.util.PlayerInput;
import net.minecraft.util.Hand;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.Pair;

@nGBvL
@dtp3NYrM8Z
public class AuraModule extends Module {
   public float tps;
   public boolean packetsHeld;
   public final KeybindSetting snapMode;
   public final fpicem3SVE2x funTimeAngle;
   public final EF1j2hXl1uUKEg aiAngle;
   public final ModeSetting smartCriticals;
   public final ColorSetting aiLabButton;
   public final KeybindSetting mode;
   public final ColorSetting customBuilderButton;
   public final StringSetting lookRange;
   public final KeybindSetting moveFix;
   public boolean keysOverridden;
   public final StringSetting attackRange;
   public boolean inventoryOpened;
   public final qzbYuwoKdxsIbMJ fovSnapAngle;
   public final LLcfYrT5qNbCAfe snapSmooth;
   public final a4SfWVQ1NLnGwq pointFinder;
   public final QZBEEJwEjr linearSmooth;
   public final QlIbLHlhCbysTY0X6 spookyAngle;
   public boolean wasForwardPressed;
   public final ModeSetting onlyCriticals;
   public boolean wasJumpPressed;
   public final BooleanSetting targetType;
   public static LivingEntity target;
   public int reducedHitboxAttackCounter;
   public float adjustTicks;
   public static AuraModule instance;
   public final ModeSetting aiHumanMisses;
   public final BooleanSetting options;
   public final zjtyZGdePST8nUwV legitAngle;
   public long activationTimeMs;
   public final StringSetting legitSpeed;
   public boolean wasLeftPressed;
   public final hilUKKrNtCmcKQD customAngle;
   private final PWgCeCkKKuJjOqEaAR targetSelector = new PWgCeCkKKuJjOqEaAR();
   public final StringSetting funTimeFov;
   public final TDKGdFgYeJg matrixSmooth;
   public final KeybindSetting targetPriority;
   public boolean wasBackPressed;
   public boolean wasRightPressed;
   public final StringSetting aiJitter;
   public final ModeSetting aiDebugLog;
   public LivingEntity lastTarget;
   public long timestamp;
   public final wqeWtJUwZFikvGWn7P attackPerpetrator;

   public AuraModule() {
      super(
         "Aura",
         "Automatically attacks nearby targets.",
         Category.COMBAT
      );
      this.pointFinder = new a4SfWVQ1NLnGwq();
      this.attackPerpetrator = new wqeWtJUwZFikvGWn7P();
      this.mode = this.register(
         new KeybindSetting(
            "Mode",
            "Aura rotation mode.",
            "Matrix",
            "Matrix",
            "Snap",
            "Legit",
            "FOV",
            "Custom",
            "FunTime",
            "SpookyTime"
         )
      );
      this.snapMode = this.register(
         new KeybindSetting(
            "Snap Style",
            "FOV/Snap sub-style.",
            "Fast",
            "Fast",
            "Smooth",
            "Random"
         )
      );
      this.legitSpeed = this.register(
         new StringSetting(
            "Legit Speed",
            "Legit yaw blend speed (metaculture DirectAimStrategy).",
            0.08,
            0.02,
            0.4,
            0.01
         )
      );
      this.aiJitter = this.register(
         new StringSetting(
            "AI Jitter", "AI residual jitter strength.", 1.0, 0.0, 2.0, 0.05
         )
      );
      this.aiHumanMisses = this.register(
         new ModeSetting(
            "AI Human Misses",
            "Occasionally overshoot like a human.",
            false
         )
      );
      this.aiDebugLog = this.register(
         new ModeSetting("AI Debug Log", "Log AI train/replay debug to chat and file.", false)
      );
      this.aiLabButton = this.register(
         new ColorSetting(
            "AI Lab",
            "Open AI Lab (train / learn / compare).",
            () -> MinecraftClient.getInstance().execute(() -> MinecraftClient.getInstance().setScreen(new ClickGuiScreen()))
         )
      );
      this.customBuilderButton = this.register(
         new ColorSetting(
            "Конструктор ротации",
            "Open Custom rotation builder.",
            () -> MinecraftClient.getInstance().execute(() -> MinecraftClient.getInstance().setScreen(new HOx54icvwXA8u()))
         )
      );
      this.funTimeFov = this.register(
         new StringSetting(
            "FOV",
            "FOV cone radius from crosshair (degrees).",
            90.0,
            5.0,
            180.0,
            1.0
         )
      );
      this.attackRange = this.register(
         new StringSetting(
            "Range", "Maximum attack distance.", 3.0, 2.5, 6.0, 0.1
         )
      );
      this.lookRange = this.register(
         new StringSetting(
            "Look Range", "Extra target search distance.", 1.5, 0.5, 10.0, 0.1
         )
      );
      this.targetType = this.register(
         new BooleanSetting(
            "Targets",
            "Target type filter.",
            new String[]{
               "Players",
               "Friends",
               "Mobs",
               "Animals",
               "Invisible",
               "Armor Stands"
            },
            "Players"
         )
      );
      this.targetPriority = this.register(
         new KeybindSetting(
            "Priority",
            "Target sort priority.",
            "Distance",
            "Distance",
            "Health",
            "Armor",
            "FOV",
            "Combined"
         )
      );
      this.options = this.register(
         new BooleanSetting(
            "Options",
            "Aura options.",
            new String[]{
               "Pause While Using",
               "Ignore Walls",
               "Release Shield",
               "Sync TPS"
            },
            "Pause While Using"
         )
      );
      this.moveFix = this.register(
         new KeybindSetting(
            "Move Fix",
            "Movement correction mode.",
            "Focused",
            "Focused",
            "Free",
            "Chase",
            "Target"
         )
      );
      this.onlyCriticals = this.register(
         new ModeSetting(
            "Only Crits", "Attack only with critical hits.", true
         )
      );
      this.smartCriticals = this.register(
         new ModeSetting(
            "Smart Crits",
            "Only force smart criticals while jumping.",
            false
         )
      );
      this.matrixSmooth = new TDKGdFgYeJg();
      this.snapSmooth = new LLcfYrT5qNbCAfe();
      this.legitAngle = new zjtyZGdePST8nUwV();
      this.fovSnapAngle = new qzbYuwoKdxsIbMJ();
      this.customAngle = new hilUKKrNtCmcKQD();
      this.funTimeAngle = new fpicem3SVE2x();
      this.spookyAngle = new QlIbLHlhCbysTY0X6();
      this.aiAngle = new EF1j2hXl1uUKEg();
      this.linearSmooth = new QZBEEJwEjr();
      this.tps = 20.0F;
      this.snapMode
         .visibleWhen(() -> this.mode.is("FOV") || this.mode.is("Snap"));
      this.legitSpeed.visibleWhen(() -> this.mode.is("Legit"));
      this.aiJitter.visibleWhen(() -> this.mode.is("AI"));
      this.aiHumanMisses.visibleWhen(() -> this.mode.is("AI"));
      this.aiDebugLog.visibleWhen(() -> this.mode.is("AI"));
      this.aiLabButton.visibleWhen(() -> this.mode.is("AI"));
      this.customBuilderButton.visibleWhen(() -> this.mode.is("Custom"));
      this.funTimeFov.visibleWhen(() -> this.mode.is("FOV"));
      this.smartCriticals.visibleWhen(this.onlyCriticals::getValue);
      instance = this;
   }

   @F2Bz9ynN4nZas
   public void lKeAUaHNad(Gx3VqTGaVlt var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.isEnabled() && var2.player != null && var2.world != null) {
         if (var1.getPhase() != iSrxRwNm36.PRE) {
            if (var1.getPhase() == iSrxRwNm36.POST && target != null && this.isTargetInsideFov(target)) {
               this.zjAnBjND(this.getConfig());
            }
         } else {
            target = this.hrUI6WhB4chP();
            if (target != null && this.isTargetInsideFov(target)) {
               this.M8S7L4eC(this.getConfig());
               this.lastTarget = target;
            } else {
               if (target != null && !this.isTargetInsideFov(target)) {
                  this.targetSelector.releaseTarget();
                  target = null;
               }

               if (this.lastTarget != null) {
                  this.lastTarget = null;
                  this.gZQyb8E();
               }
            }
         }
      }
   }

   public float attackDistance() {
      return this.attackRange.getFloat();
   }

   public Box os8plb(Box var1) {
      if (var1 != null && this.LlPpaRH()) {
         Vec3d var2 = var1.getCenter();
         double var3 = Math.max(var1.getLengthX() * 0.4, 0.01);
         double var5 = Math.max(var1.getLengthZ() * 0.4, 0.01);
         return new Box(var2.x - var3, var1.minY, var2.z - var5, var2.x + var3, var1.maxY, var2.z + var5);
      } else {
         return var1;
      }
   }

   public LivingEntity hrUI6WhB4chP() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.world == null) {
         this.targetSelector.releaseTarget();
         return null;
      } else {
         TunocCgx6wmgLGaRe6 var2 = new TunocCgx6wmgLGaRe6(this.targetType.getValue());
         float var3 = this.isFunTimeFovMode() ? this.funTimeFov.getFloat() : 360.0F;
         this.targetSelector
            .searchTargets(
               var1.world.getEntities(),
               this.finalDistance(),
               var3,
               this.options.isSelected("Ignore Walls"),
               var2::isValid
            );
         this.targetSelector.validateTarget(var2::isValid);
         LivingEntity var4 = this.targetSelector.getCurrentTarget();
         if (var4 != null && this.isFunTimeFovMode() && !this.isTargetInsideFov(var4)) {
            this.targetSelector.releaseTarget();
            return null;
         } else {
            return this.targetSelector.getCurrentTarget();
         }
      }
   }

   public ModeSetting getSmartCrits() {
      return this.smartCriticals;
   }

   public boolean isLegitMode() {
      return this.mode.is("Legit");
   }

   public StringSetting getAimAssistSmoothness() {
      return null;
   }

   public boolean hasQueuedAttack() {
      return false;
   }

   public StringSetting getFunTimeFov() {
      return this.funTimeFov;
   }

   public boolean isTargetInsideFov(LivingEntity var1) {
      if (this.isFunTimeFovMode() && var1 != null) {
         MinecraftClient var2 = MinecraftClient.getInstance();
         if (var2.player == null) {
            return false;
         }

         AoE3L6jZfsNi4Co var3 = OFww0FhIhm17IKBU.calculateAngle(var1.getBoundingBox().getCenter());
         double var4 = RotationManager.computeRotationDifference(OFww0FhIhm17IKBU.cameraAngle(), var3);
         return var4 <= this.funTimeFov.getValue();
      } else {
         return true;
      }
   }

   public StringSetting getLegitSpeed() {
      return this.legitSpeed;
   }

   public GQrheGCXjYl getAttackHandlerRaw() {
      return this.attackPerpetrator.getAttackHandler();
   }

   public KeybindSetting getTargetPriority() {
      return this.targetPriority;
   }

   public void aEPAlkRn() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.player != null && var1.world != null && var1.currentScreen == null && var1.getWindow() != null) {
         int var2 = var1.getWindow().getScaledWidth();
         int var3 = var1.getWindow().getScaledHeight();
         float var4 = this.NrcNNrSFLM(var2, var3);
         if (!(var4 < 1.0F)) {
            float var5 = var4 * 2.0F;
            boolean var6 = target != null && target.isAlive() && this.isTargetInsideFov(target);
            int var7 = var6 ? ColorUtil.rgba(127, 242, 255, 165) : ColorUtil.rgba(255, 255, 255, 95);
            GuiRenderUtil.outline360(var2 * 0.5F - var4, var3 * 0.5F - var4, var5, var5, var4, 1.2F, var7, GuiRenderUtil.outline360Range(0.0F, 360.0F, var7));
         }
      }
   }

   public ModeSetting getAiDebugLog() {
      return this.aiDebugLog;
   }

   @Override
   public void onEnable() {
      this.activationTimeMs = System.currentTimeMillis();
      this.timestamp = System.nanoTime();
      this.tps = 20.0F;
      this.adjustTicks = 0.0F;
      this.reducedHitboxAttackCounter = 0;
      pC1LttxlWygQ05e9jv var1 = pC1LttxlWygQ05e9jv.getInstance();
      var1.setCdMinecraft(83L);
      var1.hitContentClear();
   }

   @F2Bz9ynN4nZas
   public void bNRQ3gbzNqaL(Render3DEvent var1) {
      if (this.isEnabled() && var1.getLayer() == PaO3kDfKOoHekHFY.GAME) {
         if (this.mode.is("Legit") && target != null && target.isAlive()) {
            MinecraftClient var2 = MinecraftClient.getInstance();
            if (var2.player != null) {
               fssYvRCOloU.beginMouseCapture();
               AoE3L6jZfsNi4Co var3 = this.legitAngle.stepFrame(target);
               var2.player.setYaw(var3.getYaw());
               var2.player.headYaw = var3.getYaw();
            }
         }

         if (this.mode.is("FOV")) {
            this.aEPAlkRn();
         }
      }
   }

   public float NrcNNrSFLM(int var1, int var2) {
      float var3 = Math.max(0.0F, Math.min(var1, var2) * 0.5F - 2.0F);
      if (var3 <= 0.0F) {
         return 0.0F;
      }

      MinecraftClient var4 = MinecraftClient.getInstance();
      double var5 = MathHelper.clamp(this.funTimeFov.getValue(), 0.1, 89.9);
      double var7 = MathHelper.clamp(((Integer)var4.options.getFov().getValue()).intValue(), 30.0, 170.0);
      double var9 = MathHelper.clamp(var7 * 0.5, 1.0, 89.9);
      if (var5 >= var9) {
         return var3;
      }

      double var11 = Math.tan(Math.toRadians(var5)) / Math.tan(Math.toRadians(var9)) * (Math.min(var1, var2) * 0.5);
      return (float)MathHelper.clamp(var11, 0.0, var3);
   }

   public float getAdjustTicks() {
      return this.adjustTicks;
   }

   public static float activeTps() {
      return instance == null ? 20.0F : instance.tps;
   }

   public double GY3ZbmgoENyR(double var1, int var3) {
      return Math.round(var1 * Math.pow(10.0, var3)) / Math.pow(10.0, var3);
   }

   public ModeSetting getAiHumanMisses() {
      return this.aiHumanMisses;
   }

   public dfXqvxoeXrTPX getConfig() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (target != null && var1.player != null) {
         Pair var11 = this.pointFinder
            .computeVector(
               target,
               this.attackDistance(),
               RotationManager.INSTANCE.getRotation(),
               this.getSmoothMode().randomValue(),
               this.options.isSelected("Ignore Walls")
            );
         Vec3d var3 = (Vec3d)var11.getLeft();
         Box var4 = this.os8plb((Box)var11.getRight());
         if (var1.player.isGliding() && target.isGliding()) {
            Vec3d var5 = target.getVelocity();
            double var6 = var5.horizontalLength();
            float var8 = 0.0F;
            ElytratargetModule var9 = ElytratargetModule.getInstance();
            if (ElytratargetModule.shouldElytraTarget && var9 != null && var9.isEnabled()) {
               var8 = var9.getForward();
            }

            if (var6 > 0.35) {
               Vec3d var10 = target.getEntityPos().add(var5.multiply(var8));
               var3 = var10.add(0.0, target.getHeight() / 2.0, 0.0);
               var4 = this.os8plb(
                  new Box(
                     var10.x - target.getWidth() / 2.0,
                     var10.y,
                     var10.z - target.getWidth() / 2.0,
                     var10.x + target.getWidth() / 2.0,
                     var10.y + target.getHeight(),
                     var10.z + target.getWidth() / 2.0
                  )
               );
            }
         }

         AoE3L6jZfsNi4Co var12 = OFww0FhIhm17IKBU.fromVec3d(var3.subtract(var1.player.getEyePos()));
         return new dfXqvxoeXrTPX(
            target,
            var12,
            this.attackDistance(),
            this.options.getValue(),
            this.mode,
            var4,
            this.onlyCriticals.getValue(),
            this.options.isSelected("Sync TPS"),
            false
         );
      } else {
         Box var2 = var1.player != null ? var1.player.getBoundingBox() : new Box(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
         return new dfXqvxoeXrTPX(
            var1.player, OFww0FhIhm17IKBU.cameraAngle(), this.attackDistance(), this.options.getValue(), this.mode, var2, this.onlyCriticals.getValue()
         );
      }
   }

   public void zjAnBjND(dfXqvxoeXrTPX var1) {
      if (this.isTargetInsideFov(target)) {
         GQrheGCXjYl var2 = this.attackPerpetrator.getAttackHandler();
         int var3 = var2.getCount();
         this.attackPerpetrator.performAttack(var1);
         int var4 = var2.getCount() - var3;
         if (var4 > 0) {
            this.reducedHitboxAttackCounter += var4;
         }
      }
   }

   public void BbxsZt(DgEtuYpTZlq var1, MinecraftClient var2) {
      LivingEntity var3 = target;
      if (var3 != null && var3.isAlive() && !var2.player.isTouchingWater() && !var2.player.isSubmergedInWater()) {
         if (this.moveFix.is("Target")
            || this.moveFix.is("Chase")
            || this.moveFix.is("Focused")) {
            GQrheGCXjYl var4 = this.getAttackHandlerRaw();
            if (var4 != null) {
               boolean var5 = var4.canAttack(this.getConfig(), 1) && var2.player.distanceTo(var3) <= this.attackDistance();
               if (this.moveFix.is("Focused")) {
                  if (var5) {
                     var1.setDirectionalLow(false, false, false, false);
                  }
               } else if (this.moveFix.is("Target")) {
                  this.ZwH7UBo8(var1, var2.player.getEntityPos(), var3.getEntityPos(), RotationManager.INSTANCE.getMoveRotation().getYaw());
               } else {
                  PlayerInput var6 = var1.getInput();
                  if (var6.forward() || var6.backward() || var6.left() || var6.right()) {
                     Vec3d var7 = var2.player.getEntityPos();
                     Vec3d var8 = var3.getBoundingBox().getCenter();
                     float var9 = var3.getYaw();
                     double var10 = Math.toRadians(var9);
                     Vec3d var12 = new Vec3d(-Math.sin(var10), 0.0, Math.cos(var10)).normalize();
                     Vec3d var13 = new Vec3d(-var12.z, 0.0, var12.x).normalize();
                     Vec3d var14 = Vec3d.ZERO;
                     if (var6.forward()) {
                        var14 = var14.add(var12);
                     }

                     if (var6.backward()) {
                        var14 = var14.add(var12.multiply(-1.0));
                     }

                     if (var6.left()) {
                        var14 = var14.add(var13.multiply(-1.0));
                     }

                     if (var6.right()) {
                        var14 = var14.add(var13);
                     }

                     double var15 = var3.getWidth() / 2.0 + 0.1;
                     Vec3d var17 = var14.lengthSquared() > 0.0 ? var8.add(var14.normalize().multiply(var15)) : var8;
                     this.ZwH7UBo8(var1, var7, var17, RotationManager.INSTANCE.getMoveRotation().getYaw());
                  }
               }
            }
         }
      }
   }

   public ModeSetting getOnlyCriticals() {
      return this.onlyCriticals;
   }

   public StringSetting getRange() {
      return this.attackRange;
   }

   public KeybindSetting getMode() {
      return this.mode;
   }

   public boolean isTargetInsideAuraFov(LivingEntity var1) {
      return this.isTargetInsideFov(var1);
   }

   public void M8S7L4eC(dfXqvxoeXrTPX var1) {
      if (!this.isLegitMode()) {
         RotationManager var2 = RotationManager.INSTANCE;
         lLHR8UMw5r var3 = new lLHR8UMw5r(var1.getAngle(), var1.getAngle().toVector());
         var2.rotateTo(var3, target, 1, this.getRotationConfig(), DC4uNG7wp8kfVyE3.HIGH_IMPORTANCE_1, this);
      }
   }

   public boolean shouldBlockUseInteractions() {
      return false;
   }

   public boolean shouldCancelInteractBlock() {
      if (this.shouldCancelUseInteractions()) {
         return true;
      }

      GQrheGCXjYl var1 = this.getAttackHandler();
      return var1 != null && var1.shouldCancelUseItemOn();
   }

   public StringSetting getLookRange() {
      return this.lookRange;
   }

   public GQrheGCXjYl getAttackHandler() {
      return this.isEnabled() ? this.attackPerpetrator.getAttackHandler() : null;
   }

   public boolean shouldPauseForUse() {
      return false;
   }

   public ModeSetting getOnlyCrits() {
      return this.onlyCriticals;
   }

   public BooleanSetting getTargets() {
      return this.targetType;
   }

   public BooleanSetting getOptions() {
      return this.options;
   }

   public void flushQueuedAttack() {
   }

   @F2Bz9ynN4nZas
   public void AfZg1CHix(YTg1JxEMt7 var1) {
      this.attackPerpetrator.onPacket(var1);
      if (this.isSyncWithTpsEnabled() && var1.isReceive() && var1.getPacket() instanceof WorldTimeUpdateS2CPacket) {
         long var2 = System.nanoTime();
         if (this.timestamp == 0L) {
            this.timestamp = var2;
         } else {
            long var4 = var2 - this.timestamp;
            if (var4 <= 0L) {
               this.timestamp = var2;
            } else {
               float var6 = MathHelper.clamp(20.0F * (1.0E9F / (float)var4), 0.0F, 20.0F);
               this.tps = (float)this.GY3ZbmgoENyR(var6, 2);
               this.adjustTicks = var6 - 20.0F;
               this.timestamp = var2;
            }
         }
      }
   }

   public void ZwH7UBo8(DgEtuYpTZlq var1, Vec3d var2, Vec3d var3, float var4) {
      Vec3d var5 = new Vec3d(var3.x, var2.y, var3.z);
      Vec3d var6 = var5.subtract(var2);
      if (var6.lengthSquared() < 1.0E-7) {
         var1.setDirectionalLow(false, false, false, false);
      } else {
         float var7 = (float)Math.toDegrees(Math.atan2(var6.z, var6.x)) - 90.0F;
         float var8 = MathHelper.wrapDegrees(var7 - var4);
         boolean var9 = false;
         boolean var10 = false;
         boolean var11 = false;
         boolean var12 = false;
         if (var8 >= -22.5F && var8 < 22.5F) {
            var9 = true;
         } else if (var8 >= 22.5F && var8 < 67.5F) {
            var9 = true;
            var12 = true;
         } else if (var8 >= 67.5F && var8 < 112.5F) {
            var12 = true;
         } else if (var8 >= 112.5F && var8 < 157.5F) {
            var10 = true;
            var12 = true;
         } else if (var8 >= -67.5F && var8 < -22.5F) {
            var9 = true;
            var11 = true;
         } else if (var8 >= -112.5F && var8 < -67.5F) {
            var11 = true;
         } else if (var8 >= -157.5F && var8 < -112.5F) {
            var10 = true;
            var11 = true;
         } else {
            var10 = true;
         }

         var1.setDirectionalLow(var9, var10, var11, var12);
      }
   }

   @F2Bz9ynN4nZas
   public void wBvUXRmE(DgEtuYpTZlq var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.isEnabled() && var2.player != null && var2.world != null && var1.getInput() != null) {
         PlayerInput var3 = var1.getInput();
         if (target != null && target.isAlive()) {
            boolean var4 = var2.player.isTouchingWater() || var2.player.isSubmergedInWater();
            GQrheGCXjYl var5 = this.getAttackHandlerRaw();
            var5.syncShieldState();
            boolean var6 = this.moveFix.is("Target");
            boolean var7 = this.moveFix.is("Chase");
            boolean var8 = this.moveFix.is("Focused");
            dfXqvxoeXrTPX var9 = this.getConfig();
            float var10 = var2.player.distanceTo(target);
            boolean var11 = var5.canAttack(var9, 1) && var10 <= this.attackDistance() && !var4;
            if (var8 && var11) {
               var1.setDirectionalLow(false, false, false, false);
            }

            if (!var8 && var11) {
               var1.setSprinting(false);
               var2.player.setSprinting(false);
            }

            if (target != null && var5.canAttack(var9, 1) && var2.player.distanceTo(target) <= this.attackDistance() && !var2.player.isSwimming()) {
               var1.setDirectionalLow(false, false, false, false);
            }

            if (!var8 && !var6 && !var7) {
               PlayerInput var12 = var1.getInput();
               var1.setInput(
                  new PlayerInput(var3.forward(), var3.backward(), var3.left(), var3.right(), var3.jump(), var3.sneak(), var12.sprint())
               );
            }

            if (var8 && var11) {
               var1.setDirectionalLow(false, false, false, false);
            }

            boolean var29 = var2.options.forwardKey.isPressed();
            boolean var13 = var2.options.backKey.isPressed();
            boolean var14 = var2.options.leftKey.isPressed();
            boolean var15 = var2.options.rightKey.isPressed();
            if (!var4) {
               if (!var6
                  || !var2.options.forwardKey.isPressed()
                     && !var2.options.backKey.isPressed()
                     && !var2.options.leftKey.isPressed()
                     && !var2.options.rightKey.isPressed()) {
                  if (var7) {
                     if (var29 || var13 || var14 || var15) {
                        Vec3d var16 = var2.player.getEntityPos();
                        Box var17 = target.getBoundingBox();
                        Vec3d var18 = var17.getCenter();
                        float var19 = target.getYaw();
                        double var20 = Math.toRadians(var19);
                        Vec3d var22 = new Vec3d(-Math.sin(var20), 0.0, Math.cos(var20)).normalize();
                        Vec3d var23 = new Vec3d(-var22.z, 0.0, var22.x).normalize();
                        Vec3d var24 = var23.multiply(-1.0);
                        double var25 = target.getWidth() / 2.0 + 0.1;
                        Vec3d var27 = Vec3d.ZERO;
                        if (var29) {
                           var27 = var27.add(var22);
                        }

                        if (var13) {
                           var27 = var27.add(var22.multiply(-1.0));
                        }

                        if (var14) {
                           var27 = var27.add(var24);
                        }

                        if (var15) {
                           var27 = var27.add(var23);
                        }

                        Vec3d var28 = var18;
                        if (var27.lengthSquared() > 0.0) {
                           var28 = var18.add(var27.normalize().multiply(var25));
                        }

                        this.ZwH7UBo8(var1, var16, var28, RotationManager.INSTANCE.getRotation().getYaw());
                     }
                  }
               } else {
                  this.ZwH7UBo8(var1, var2.player.getEntityPos(), target.getEntityPos(), RotationManager.INSTANCE.getRotation().getYaw());
               }
            }
         }
      }
   }

   public void gZQyb8E() {
      fssYvRCOloU.syncFromPlayer();
      Yks7iYRiPT.hardReset();
      AaIaeWV9fwmjabWI.clearSilent();
      RotationManager.INSTANCE.restoreVanillaLook();
      this.legitAngle.reset();
      this.snapSmooth.reset();
      this.fovSnapAngle.reset();
   }

   public KeybindSetting getSnapMode() {
      return this.snapMode;
   }

   public boolean isSyncWithTpsEnabled() {
      return this.options.isSelected("Sync TPS");
   }

   public float finalDistance() {
      ElytratargetModule var1 = ElytratargetModule.getInstance();
      MinecraftClient var2 = MinecraftClient.getInstance();
      return var2.player != null && var2.player.isGliding() && var1 != null && var1.isEnabled()
         ? var1.getRange()
         : this.attackDistance() + this.lookRange.getFloat();
   }

   public wFmxOAAtb8cJEPndeV getSmoothMode() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      ElytratargetModule var2 = ElytratargetModule.getInstance();
      if (var1.player != null && var1.player.isGliding() && var2 != null && var2.isEnabled()) {
         return this.linearSmooth;
      }

      return switch ((String)this.mode.getValue()) {
         case "Matrix" -> this.matrixSmooth;
         case "Snap" -> this.snapSmooth;
         case "Legit" -> this.legitAngle;
         case "FOV" -> this.fovSnapAngle;
         case "Custom" -> this.customAngle;
         case "FunTime" -> this.funTimeAngle;
         case "SpookyTime" -> this.spookyAngle;
         default -> this.linearSmooth;
      };
   }

   public StringSetting getAiJitter() {
      return this.aiJitter;
   }

   public boolean shouldSuppressBlockUsePacket() {
      return this.shouldCancelInteractBlock();
   }

   public boolean LlPpaRH() {
      return this.reducedHitboxAttackCounter % 4 < 2;
   }

   public StringSetting getAimAssistSpeed() {
      return null;
   }

   public KeybindSetting getMoveFix() {
      return this.moveFix;
   }

   @Override
   public void onTick(MinecraftClient var1) {
      if (var1 == null || var1.player == null || var1.world == null) {
         this.targetSelector.releaseTarget();
         target = null;
         this.gZQyb8E();
      }
   }

   public float getTps() {
      return this.tps;
   }

   public boolean shouldSuppressAirUsePacket(Hand var1) {
      return this.shouldCancelInteractItem(var1);
   }

   public boolean shouldSuppressEntityUsePacket() {
      return this.shouldCancelEntityInteraction();
   }

   public ModeSetting getSmartCriticals() {
      return this.smartCriticals;
   }

   public void uKqPjhB(MinecraftClient var1) {
      this.gZQyb8E();
   }

   @Override
   public void onDisable() {
      this.activationTimeMs = 0L;
      this.timestamp = 0L;
      this.tps = 20.0F;
      this.adjustTicks = 0.0F;
      this.reducedHitboxAttackCounter = 0;
      this.targetSelector.releaseTarget();
      target = null;
      this.lastTarget = null;
      this.attackPerpetrator.getAttackHandler().resetPendingState();
      pC1LttxlWygQ05e9jv.getInstance().hitContentClear();
      this.lastTarget = null;
      this.legitAngle.reset();
      this.snapSmooth.reset();
      this.fovSnapAngle.reset();
      this.customAngle.reset();
      this.funTimeAngle.reset();
      this.spookyAngle.reset();
      this.aiAngle.reset();
      this.uKqPjhB(MinecraftClient.getInstance());
   }

   public muAcguSsgkLoLygyj getRotationConfig() {
      return new muAcguSsgkLoLygyj(this.getSmoothMode(), true, this.moveFix.is("Free"));
   }

   public boolean shouldCancelUseInteractions() {
      return false;
   }

   @F2Bz9ynN4nZas(priority = JjI1v3ojHD.HIGHEST)
   public void Wc5c9WQJC(FKPigiXjLUwOf0 var1) {
      MinecraftClient var2 = var1.getClient();
      if (var2 != null && var2.player != null && var2.world != null) {
         this.attackPerpetrator.tick();
      }
   }

   public boolean isLegitPitchCorrecting() {
      return false;
   }

   public boolean isFunTimeFovMode() {
      return this.mode.is("FOV");
   }

   public static AuraModule getInstance() {
      return instance;
   }

   public long getActivationTimeMs() {
      return this.activationTimeMs;
   }

   public boolean shouldCancelEntityInteraction() {
      if (this.shouldCancelUseInteractions()) {
         return true;
      }

      GQrheGCXjYl var1 = this.getAttackHandler();
      return var1 != null && var1.shouldCancelEntityInteraction();
   }

   public boolean shouldCancelInteractItem(Hand var1) {
      if (this.shouldCancelUseInteractions()) {
         return true;
      }

      GQrheGCXjYl var2 = this.getAttackHandler();
      return var2 != null && var2.shouldCancelShieldUse(var1);
   }
}
