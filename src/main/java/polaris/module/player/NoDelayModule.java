package polaris.module.player;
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


import net.minecraft.item.Items;
import net.minecraft.client.MinecraftClient;
import polaris.mixin.accessor.LivingEntityAccessor;
import polaris.mixin.accessor.MinecraftAccessor;
import polaris.mixin.accessor.MultiPlayerGameModeAccessor;

@VaQXV
@esYAbDw
public final class NoDelayModule extends Module {
   private final BooleanSetting ignoreSetting = this.register(
      new BooleanSetting(
         "Type",
         "Client delays to remove.",
         new String[]{
            "Jump",
            "Right Click",
            "Break Delay",
            "Experience Bottle"
         },
         "Jump",
         "Experience Bottle"
      )
   );
   public static NoDelayModule instance;

   public NoDelayModule() {
      super("No Delay", "Removes selected client delays.", Category.PLAYER);
      instance = this;
   }

   public static NoDelayModule getInstance() {
      return instance;
   }

   public boolean shouldBypassExperienceBottleUse() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      return this.isEnabled()
         && var1.player != null
         && this.ignoreSetting.isSelected("Experience Bottle")
         && (var1.player.getMainHandStack().getItem() == Items.EXPERIENCE_BOTTLE || var1.player.getOffHandStack().getItem() == Items.EXPERIENCE_BOTTLE);
   }

   public boolean shouldBypassItemUseCooldown() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (this.isEnabled() && var1.player != null) {
         return this.ignoreSetting.isSelected("Right Click") ? true : this.shouldBypassExperienceBottleUse();
      } else {
         return false;
      }
   }

   @Override
   public void onTick(MinecraftClient var1) {
      if (var1.player != null) {
         if (this.ignoreSetting.isSelected("Break Delay") && var1.interactionManager != null) {
            ((MultiPlayerGameModeAccessor)var1.interactionManager).cataclysm$setDestroyDelay(0);
         }

         if (this.ignoreSetting.isSelected("Jump")) {
            ((LivingEntityAccessor)var1.player).cataclysm$setJumpingCooldown(0);
         }

         if (this.shouldBypassItemUseCooldown()) {
            ((MinecraftAccessor)var1).cataclysm$setRightClickDelay(0);
         }
      }
   }
}
