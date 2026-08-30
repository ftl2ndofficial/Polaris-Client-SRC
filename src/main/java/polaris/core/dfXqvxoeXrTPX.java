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


import java.util.Set;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;

@nGBvL
@esYAbDw
@dtp3NYrM8Z
public class dfXqvxoeXrTPX {
   public final boolean multiPoints;
   public final Box box;
   public final LivingEntity target;
   public final boolean legacyPvp;
   public final AoE3L6jZfsNi4Co angle;
   public final KeybindSetting aimMode;
   public final boolean shouldUnPressShield;
   public final boolean shouldBreakShield;
   public final float maximumRange;
   public final boolean tpsSync;
   public final boolean ignoreWalls;
   public final boolean onlyCritical;
   public final boolean eatAndAttack;

   public dfXqvxoeXrTPX(
      LivingEntity var1, AoE3L6jZfsNi4Co var2, float var3, Set<String> var4, KeybindSetting var5, Box var6, boolean var7, boolean var8, boolean var9
   ) {
      Set var10 = var4 == null ? Set.of() : var4;
      this.target = var1;
      this.angle = var2;
      this.maximumRange = var3;
      this.onlyCritical = var7;
      this.shouldBreakShield = var10.contains("Break Shield");
      this.shouldUnPressShield = var10.contains("Release Shield");
      this.eatAndAttack = var10.contains("Pause While Using");
      this.multiPoints = var10.contains("Multi Points");
      this.ignoreWalls = var10.contains("Ignore Walls");
      this.tpsSync = var8;
      this.legacyPvp = var9;
      this.box = var6;
      this.aimMode = var5;
   }

   public dfXqvxoeXrTPX(LivingEntity var1, AoE3L6jZfsNi4Co var2, float var3, Set<String> var4, KeybindSetting var5, Box var6, boolean var7) {
      this(var1, var2, var3, var4, var5, var6, var7, false, false);
   }

   public dfXqvxoeXrTPX(LivingEntity var1, AoE3L6jZfsNi4Co var2, float var3, Set<String> var4, KeybindSetting var5, Box var6) {
      this(var1, var2, var3, var4, var5, var6, var4.contains("Only Crits"), false, false);
   }

   public float getMaximumRange() {
      return this.maximumRange;
   }

   public boolean isMultiPoints() {
      return this.multiPoints;
   }

   public boolean isShouldUnPressShield() {
      return this.shouldUnPressShield;
   }

   public Box getBox() {
      return this.box;
   }

   public boolean isTpsSync() {
      return this.tpsSync;
   }

   public boolean isShouldBreakShield() {
      return this.shouldBreakShield;
   }

   public boolean isEatAndAttack() {
      return this.eatAndAttack;
   }

   public AoE3L6jZfsNi4Co getAngle() {
      return this.angle;
   }

   public boolean isIgnoreWalls() {
      return this.ignoreWalls;
   }

   public boolean isOnlyCritical() {
      return this.onlyCritical;
   }

   public boolean isLegacyPvp() {
      return this.legacyPvp;
   }

   public LivingEntity getTarget() {
      return this.target;
   }

   public KeybindSetting getAimMode() {
      return this.aimMode;
   }
}
