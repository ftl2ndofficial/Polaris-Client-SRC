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
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Pair;

@dtp3NYrM8Z
@nGBvL
@SRt3sbY
public class TriggerbotModule extends Module implements Fb82VLQO034WeatV {
   public final StringSetting attackDelay;
   private final PWgCeCkKKuJjOqEaAR targetSelector = new PWgCeCkKKuJjOqEaAR();
   public static TriggerbotModule instance;
   public final ModeSetting tpsSync;
   public LivingEntity target;
   public final wqeWtJUwZFikvGWn7P attackPerpetrator;
   private final a4SfWVQ1NLnGwq pointFinder = new a4SfWVQ1NLnGwq();
   public final StringSetting attackRange;
   public final ModeSetting smartCrits;
   public final BooleanSetting targetType;
   public final StringSetting hitChance;
   public int sprintSuppressUntilTick;
   public final BooleanSetting attackSetting;
   public final KeybindSetting sprintReset;

   public TriggerbotModule() {
      super("TriggerBot", "Trigger Bot", Category.COMBAT);
      this.attackPerpetrator = new wqeWtJUwZFikvGWn7P();
      this.sprintSuppressUntilTick = -1;
      this.attackRange = this.register(
         new StringSetting(
            "Attack Range", "Attack distance to the target.", 3.0, 1.0, 6.0, 0.1
         )
      );
      this.attackDelay = this.register(
         new StringSetting(
            "Attack Delay",
            "Minimum delay between attacks.",
            0.0,
            0.0,
            1000.0,
            10.0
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
            "Players",
            "Mobs",
            "Animals"
         )
      );
      this.attackSetting = this.register(
         new BooleanSetting(
            "Options",
            "Attack options.",
            new String[]{
               "Only Critical",
               "Break Shield",
               "Release Shield",
               "Pause While Using",
               "Ignore Walls",
               "Hit Chance"
            },
            "Only Critical",
            "Break Shield"
         )
      );
      this.hitChance = this.register(
         new StringSetting(
            "Hit Chance", "Chance to attack the target.", 100.0, 1.0, 100.0, 1.0
         )
      );
      this.smartCrits = this.register(
         new ModeSetting(
            "Smart Crits",
            "Allow smart ground hits while waiting for critical timing.",
            false
         )
      );
      this.tpsSync = this.register(
         new ModeSetting(
            "Sync TPS", "Adjust attack timing to current server TPS.", true
         )
      );
      this.sprintReset = this.register(
         new KeybindSetting(
            "Sprint Reset",
            "Sprint reset mode before attack.",
            "Legit",
            "Legit",
            "SpookyTime"
         )
      );
      instance = this;
      this.hitChance.visibleWhen(() -> this.attackSetting.isSelected("Hit Chance"));
      this.smartCrits.visibleWhen(() -> this.attackSetting.isSelected("Only Critical"));
   }

   @Override
   public long getActivationTimeMs() {
      return 0L;
   }

   public boolean isResetSprintPacket() {
      return false;
   }

   @Override
   public boolean isResetSprintLegit() {
      return this.sprintReset.is("Legit");
   }

   public LivingEntity GqzyxH96b(MinecraftClient var1) {
      TunocCgx6wmgLGaRe6 var2 = new TunocCgx6wmgLGaRe6(this.targetType.getValue());
      float var3 = this.attackRange.getFloat();
      this.targetSelector
         .searchTargets(var1.world.getEntities(), var3, 360.0F, this.TxFgbF6Twkj("Ignore Walls"), var2::isValid);
      this.targetSelector.validateTarget(var2::isValid);
      return this.targetSelector.getCurrentTarget();
   }

   public boolean TxFgbF6Twkj(String... var1) {
      for (String var5 : var1) {
         if (this.attackSetting.isSelected(var5)) {
            return true;
         }
      }

      return false;
   }

   public boolean shouldPreventSprinting() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (!this.isEnabled() || this.target == null || var1.player == null || !this.isOnlyCrits()) {
         return false;
      }

      if (var1.player.age <= this.sprintSuppressUntilTick) {
         return true;
      }

      dfXqvxoeXrTPX var2 = this.getConfig(var1);
      GQrheGCXjYl var3 = this.attackPerpetrator.getAttackHandler();
      boolean var4 = var3.canAttack(var2, 4) && !var3.canCrit(var2, 4);
      if (var4) {
         this.sprintSuppressUntilTick = var1.player.age + 1;
      }

      return var4;
   }

   public static TriggerbotModule getInstance() {
      return instance;
   }

   @Override
   public boolean isOnlyCrits() {
      return this.TxFgbF6Twkj("Only Critical");
   }

   @F2Bz9ynN4nZas
   public void qj8qTYVJs(Gx3VqTGaVlt var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null && var2.world != null) {
         if (var1.getPhase() == iSrxRwNm36.PRE) {
            this.target = this.GqzyxH96b(var2);
         } else {
            if (var1.getPhase() == iSrxRwNm36.POST && this.target != null) {
               this.attackPerpetrator.performTriggerAttack(this.getConfig(var2), this);
            }
         }
      } else {
         this.targetSelector.releaseTarget();
         this.target = null;
      }
   }

   public KeybindSetting getSprintReset() {
      return this.sprintReset;
   }

   @Override
   public void onDisable() {
      this.target = null;
      this.sprintSuppressUntilTick = -1;
      this.attackPerpetrator.getAttackHandler().resetPendingState();
   }

   @Override
   public boolean isSmartCritsEnabled() {
      return this.isOnlyCrits() && this.smartCrits.getValue();
   }

   @F2Bz9ynN4nZas
   public void XpGlYoHtcH5c(FKPigiXjLUwOf0 var1) {
      MinecraftClient var2 = var1.getClient();
      if (var2 != null && var2.player != null && var2.world != null) {
         this.attackPerpetrator.tick();
      } else {
         this.targetSelector.releaseTarget();
         this.target = null;
      }
   }

   public dfXqvxoeXrTPX getConfig(MinecraftClient var1) {
      float var2 = this.attackRange.getFloat();
      Pair var3 = this.pointFinder
         .computeVector(
            this.target,
            var2,
            RotationManager.INSTANCE.getRotation(),
            this.getSmoothMode().randomValue(),
            this.TxFgbF6Twkj("Ignore Walls")
         );
      Vec3d var4 = (Vec3d)var3.getLeft();
      Box var5 = (Box)var3.getRight();
      AoE3L6jZfsNi4Co var6 = OFww0FhIhm17IKBU.fromVec3d(var4.subtract(var1.player.getEyePos()));
      return new dfXqvxoeXrTPX(
         this.target,
         var6,
         var2,
         this.attackSetting.getValue(),
         null,
         var5,
         this.TxFgbF6Twkj("Only Critical"),
         this.tpsSync.getValue(),
         false
      );
   }

   public wFmxOAAtb8cJEPndeV getSmoothMode() {
      return QZBEEJwEjr.INSTANCE;
   }

   public boolean isRandomizeCrit() {
      return false;
   }

   @F2Bz9ynN4nZas
   public void tVQJ2dgy(YTg1JxEMt7 var1) {
      this.attackPerpetrator.onPacket(var1);
   }

   @Override
   public boolean shouldPassHitChance() {
      return !this.TxFgbF6Twkj("Hit Chance") || iskoiM4Y9z.getRandom(0.0F, 100.0F) < this.hitChance.getFloat();
   }

   @Override
   public int getAttackDelayMs() {
      return Math.max(0, this.attackDelay.getValue().intValue());
   }
}
