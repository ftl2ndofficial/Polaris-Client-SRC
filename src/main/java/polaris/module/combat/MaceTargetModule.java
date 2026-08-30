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


import net.minecraft.entity.LivingEntity;
import net.minecraft.client.MinecraftClient;

@SRt3sbY
@esYAbDw
public class MaceTargetModule extends Module {
   public LivingEntity target;
   private final KeybindSetting serverMode = this.register(
      new KeybindSetting(
         "Server",
         "Server mode.",
         "Standard",
         "Standard",
         "ReallyWorld"
      )
   );
   public final BooleanSetting targetType;
   public final hRFlzWP8VhEsVk5U fireworkHandler;
   public final ModeSetting autoEquipChest;
   public final ModeSetting predictMovement;
   public final jrEZgjgBLG9tSo armorSwapHandler;
   public final HoHb6zipGTKw fireworkTimer;
   public final mseKyDg5hScWdk flightController;
   private final StringSetting height = this.register(
      new StringSetting(
         "Height", "Flight height above target.", 30.0, 20.0, 60.0, 1.0
      )
   );
   public static MaceTargetModule instance;
   public final PWgCeCkKKuJjOqEaAR targetFinder;
   public final AxIQkWDSwDUAsYX attackHandler;
   public final DbRMRVmvr4azURqL predictor;
   public final rCWKCD2fTrqHAfz stageHandler;

   public MaceTargetModule() {
      super(
         "Mace Target",
         "Mace combat target helper.",
         Category.COMBAT
      );
      this.targetType = this.register(
         new BooleanSetting(
            "Targets",
            "Target type filter.",
            new String[]{
               "Players", "Mobs", "Animals"
            },
            "Players"
         )
      );
      this.autoEquipChest = this.register(
         new ModeSetting(
            "Auto Chestplate",
            "Equip chestplate on disable when possible.",
            true
         )
      );
      this.predictMovement = this.register(
         new ModeSetting("Predict", "Predict target movement.", true)
      );
      this.predictor = new DbRMRVmvr4azURqL();
      this.flightController = new mseKyDg5hScWdk(this.predictor);
      this.attackHandler = new AxIQkWDSwDUAsYX();
      this.armorSwapHandler = new jrEZgjgBLG9tSo(this::rkbJcGfT);
      this.fireworkHandler = new hRFlzWP8VhEsVk5U(this::rkbJcGfT);
      this.fireworkTimer = new HoHb6zipGTKw();
      this.stageHandler = new rCWKCD2fTrqHAfz(this.armorSwapHandler, this.fireworkHandler, this.attackHandler, this.fireworkTimer);
      this.targetFinder = new PWgCeCkKKuJjOqEaAR();
      instance = this;
   }

   public void KGYxPKxtesAr() {
      this.armorSwapHandler.reset();
      this.fireworkHandler.reset();
      this.attackHandler.reset();
      this.predictor.reset();
      this.target = null;
      this.targetFinder.releaseTarget();
      this.stageHandler.reset();
   }

   public void aqJykD9mid() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.world == null) {
         this.targetFinder.releaseTarget();
         this.target = null;
      } else {
         TunocCgx6wmgLGaRe6 var2 = new TunocCgx6wmgLGaRe6(this.targetType.getValue());
         this.targetFinder.searchTargets(var1.world.getEntities(), 128.0F, 360.0F, true);
         this.targetFinder.validateTarget(var2::isValid);
         this.target = this.targetFinder.getCurrentTarget();
      }
   }

   public void wKIFqXlsn4() {
      if (KZapcWnjSNNlJ.hasElytra()) {
         int var1 = KZapcWnjSNNlJ.findChestArmorSlot();
         if (var1 != -1) {
            KZapcWnjSNNlJ.swap(KZapcWnjSNNlJ.wrapSlot(var1), 6);
            KZapcWnjSNNlJ.closeScreen();
         }
      }
   }

   public void yhTfXtSiS() {
      boolean var1 = KZapcWnjSNNlJ.hasElytra();
      switch (this.stageHandler.getStage()) {
         case PREPARE:
            this.stageHandler.handlePrepare(var1);
            break;
         case FLYING_UP:
            this.stageHandler.handleFlyingUp(this.target, var1);
            break;
         case TARGETTING:
            this.stageHandler.handleTargetting(this.target);
            break;
         case ATTACKING:
            this.stageHandler.handleAttacking(this.target, var1);
      }
   }

   @Override
   public void onEnable() {
      this.stageHandler.reset();
      this.target = null;
      this.attackHandler.reset();
      this.armorSwapHandler.reset();
      this.fireworkHandler.reset();
      this.predictor.reset();
      this.fireworkTimer.reset();
   }

   @F2Bz9ynN4nZas
   public void xcplunmZBt(Gx3VqTGaVlt var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null && var2.world != null) {
         if (var1.getPhase() != iSrxRwNm36.PRE) {
            if (var1.getPhase() == iSrxRwNm36.POST) {
               this.uHPHUTo7IqDu();
            }
         } else {
            this.RnPX1pq5();
            if (this.target == null || !this.target.isAlive()) {
               this.aqJykD9mid();
            }

            if (this.target != null) {
               this.predictor.update(this.target);
               XkKvmK6MRjHyQ4 var3 = this.stageHandler.getStage();
               if (var3 == XkKvmK6MRjHyQ4.FLYING_UP) {
                  if (KZapcWnjSNNlJ.hasElytra() && var2.player.isGliding()) {
                     this.Pok09H5ZS4b1(this.flightController.calculateAngle(this.target, var3));
                  }
               } else if (var3 == XkKvmK6MRjHyQ4.TARGETTING || var3 == XkKvmK6MRjHyQ4.ATTACKING) {
                  this.Pok09H5ZS4b1(this.flightController.calculateAngle(this.target, var3));
               }
            }
         }
      }
   }

   @F2Bz9ynN4nZas
   public void X3ITiB3H(DgEtuYpTZlq var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null) {
         if (this.armorSwapHandler.getMovement().isBlocked() || this.fireworkHandler.getMovement().isBlocked()) {
            var1.setDirectionalLow(false, false, false, false);
            var1.setJumping(false);
            var1.setSprinting(false);
            var2.player.setSprinting(false);
         }

         if (this.target != null && KZapcWnjSNNlJ.hasElytra() && this.stageHandler.getStage() == XkKvmK6MRjHyQ4.FLYING_UP) {
            if (var2.player.isOnGround()) {
               var1.setJumping(true);
            } else if (!var2.player.isGliding() && !var2.player.getAbilities().flying) {
               var1.setJumping(var2.player.age % 2 == 0);
            }
         }
      }
   }

   public DYYMacSudriHuEw rkbJcGfT() {
      return DYYMacSudriHuEw.instant();
   }

   public void Pok09H5ZS4b1(AoE3L6jZfsNi4Co var1) {
      RotationManager.INSTANCE
         .rotateTo(
            new lLHR8UMw5r(var1, var1.toVector()),
            this.target,
            1,
            new muAcguSsgkLoLygyj(new QZBEEJwEjr(), true, false),
            DC4uNG7wp8kfVyE3.HIGH_IMPORTANCE_1,
            this
         );
   }

   @Override
   public void onDisable() {
      if (this.autoEquipChest.getValue() && MinecraftClient.getInstance().player != null) {
         this.wKIFqXlsn4();
      }

      this.armorSwapHandler.forceRestore();
      this.fireworkHandler.forceRestore();
      this.target = null;
      this.targetFinder.releaseTarget();
      this.armorSwapHandler.reset();
      this.fireworkHandler.reset();
      this.attackHandler.reset();
      this.predictor.reset();
      this.stageHandler.reset();
      RotationManager.INSTANCE.startReturning();
   }

   public static MaceTargetModule getInstance() {
      return instance;
   }

   @Override
   public void onTick(MinecraftClient var1) {
      if (var1.player != null && var1.world != null) {
         this.armorSwapHandler.processLoop();
         this.fireworkHandler.processLoop();
         if (!this.armorSwapHandler.isActive() && !this.fireworkHandler.isActive()) {
            if (this.target != null && this.target.isAlive()) {
               this.yhTfXtSiS();
            }
         }
      } else {
         this.KGYxPKxtesAr();
      }
   }

   public void uHPHUTo7IqDu() {
      if (this.attackHandler.isPendingAttack()) {
         this.attackHandler.performAttack(this.target);
         this.attackHandler.setPendingAttack(false);
         if (this.attackHandler.isShouldDisableAfterAttack()) {
            this.attackHandler.setShouldDisableAfterAttack(false);
            this.setEnabled(false);
         }
      }
   }

   public void RnPX1pq5() {
      this.stageHandler.setSilentMode(true);
      this.stageHandler.setReallyWorldMode(this.serverMode.is("ReallyWorld"));
      this.stageHandler.setHeight(this.height.getFloat());
      this.flightController.setPredictionEnabled(this.predictMovement.getValue());
      this.flightController.setHeight(this.height.getFloat());
   }
}
