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
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.MinecraftClient;

@VaQXV
@dtp3NYrM8Z
@esYAbDw
@SRt3sbY
public class TunocCgx6wmgLGaRe6 {
   public final Set<String> targetSettings;

   public TunocCgx6wmgLGaRe6(Set<String> var1) {
      this.targetSettings = var1;
   }

   public boolean isValid(LivingEntity var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player == null || var1 == var2.player || !var1.isAlive() || var1.getHealth() <= 0.0F) {
         return false;
      }

      if (var1.isInvisible() && !this.targetSettings.contains("Invisible")) {
         return false;
      }

      if (var1 instanceof PlayerEntity var3) {
         if (AntiBotModule.shouldIgnore(var3)) {
            return false;
         } else {
            return XLOymh3OITXWHWZBBe.isFriend(var3)
               ? this.targetSettings.contains("Friends")
               : this.targetSettings.contains("Players");
         }
      } else if (var1 instanceof AnimalEntity) {
         return this.targetSettings.contains("Animals");
      } else if (var1 instanceof MobEntity) {
         return this.targetSettings.contains("Mobs");
      } else {
         return var1 instanceof ArmorStandEntity ? this.targetSettings.contains("Armor Stands") : false;
      }
   }
}
