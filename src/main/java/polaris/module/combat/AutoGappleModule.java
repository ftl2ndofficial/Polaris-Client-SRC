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


import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.client.MinecraftClient;

@SRt3sbY
public class AutoGappleModule extends Module {
   private final StringSetting healthThreshold = this.register(
      new StringSetting("Health", "Health threshold.", 16.0, 3.0, 20.0, 0.5)
   );
   private final ModeSetting smartMode = this.register(
      new ModeSetting("Smart", "Use hotbar apples, otherwise offhand only.", true)
   );
   public final ModeSetting returnSlot;
   public boolean eating;
   private final ModeSetting goldenHearts = this.register(
      new ModeSetting("Golden Hearts", "Count absorption hearts.", true)
   );
   public int previousSlot;

   public AutoGappleModule() {
      super(
         "Auto GApple",
         "Automatically eats golden apples.",
         Category.COMBAT
      );
      this.returnSlot = this.register(
         new ModeSetting("Return Slot", "Return previous slot after eating.", true)
      );
      this.previousSlot = -1;
   }

   public void rxf6uUEQk(MinecraftClient var1) {
      if (!this.eating && !var1.options.useKey.isPressed()) {
         var1.options.useKey.setPressed(true);
         this.eating = true;
      }
   }

   @Override
   public void onDisable() {
      this.nDM1sp8(MinecraftClient.getInstance());
   }

   public boolean kRfJSAGBfWdz(MinecraftClient var1) {
      return !var1.player.isDead() && var1.player.isUsingItem() && var1.player.getActiveItem().getItem() == Items.GOLDEN_APPLE;
   }

   public int SXMynrQIMg9(MinecraftClient var1) {
      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = var1.player.getInventory().getStack(var2);
         if (var3.getItem() == Items.GOLDEN_APPLE) {
            return var2;
         }
      }

      return -1;
   }

   public void U4jRAik(MinecraftClient var1) {
      int var2 = this.SXMynrQIMg9(var1);
      int var3 = var1.player.getInventory().getSelectedSlot();
      if (var2 != -1 && var3 != var2) {
         if (this.previousSlot == -1 && this.returnSlot.getValue()) {
            this.previousSlot = var3;
         }

         var1.player.getInventory().setSelectedSlot(var2);
      }
   }

   public void ThupFzYJF(MinecraftClient var1) {
      if (this.EZS1QTKM4r(var1)) {
         if (this.smartMode.getValue() && !this.cVq4a4H(var1)) {
            this.U4jRAik(var1);
         }

         this.rxf6uUEQk(var1);
      } else if (this.eating && !this.kRfJSAGBfWdz(var1)) {
         this.nDM1sp8(var1);
      }
   }

   @Override
   public void onTick(MinecraftClient var1) {
      if (var1.player != null && var1.world != null) {
         this.ThupFzYJF(var1);
      }
   }

   public boolean cVq4a4H(MinecraftClient var1) {
      return var1.player.getMainHandStack().getItem() == Items.GOLDEN_APPLE;
   }

   public boolean qCRvYjnL(MinecraftClient var1) {
      return var1.player.getOffHandStack().getItem() == Items.GOLDEN_APPLE;
   }

   public void nDM1sp8(MinecraftClient var1) {
      if (this.eating) {
         var1.options.useKey.setPressed(false);
         this.eating = false;
         if (var1.player != null && this.previousSlot != -1 && this.returnSlot.getValue()) {
            var1.player.getInventory().setSelectedSlot(this.previousSlot);
            this.previousSlot = -1;
         }
      }
   }

   public boolean XLzGq6UcelIg(MinecraftClient var1) {
      return this.qCRvYjnL(var1) || this.SXMynrQIMg9(var1) != -1;
   }

   public boolean EZS1QTKM4r(MinecraftClient var1) {
      if (var1.player.isDead() || var1.player.getItemCooldownManager().isCoolingDown(Items.GOLDEN_APPLE.getDefaultStack())) {
         return false;
      }

      if (this.smartMode.getValue() ? this.XLzGq6UcelIg(var1) : this.qCRvYjnL(var1)) {
         float var2 = var1.player.getHealth();
         if (this.goldenHearts.getValue()) {
            var2 += var1.player.getAbsorptionAmount();
         }

         return var2 <= this.healthThreshold.getFloat();
      } else {
         return false;
      }
   }

   @Override
   public void onEnable() {
      this.eating = false;
      this.previousSlot = -1;
   }
}
