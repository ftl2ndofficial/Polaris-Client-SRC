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


import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.Items;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;

@esYAbDw
@nGBvL
@Ml5nP
public class AutoCrystalModule extends Module {
   public final StringSetting attackCooldown;
   public final StringSetting addCooldown;
   public int restoreInventoryDelay;
   public int pendingInventorySlot;
   public final StringSetting attackRange;
   public int previousCrystalSlot;
   public int restoreHotbarSlot;
   public int restoreInventorySlot;
   public int restoreSlot;
   public int restoreDelay;
   private final ModeSetting autoAddCrystal = this.register(
      new ModeSetting("Auto Place", "Automatically places end crystals.", true)
   );
   public int addCrystalCooldown;
   public int attackCrystalCooldown;
   public int pendingHotbarSlot;

   public AutoCrystalModule() {
      super(
         "Auto Crystal",
         "Places and attacks end crystals.",
         Category.COMBAT
      );
      this.addCooldown = this.register(
         new StringSetting(
            "Place Delay",
            "Delay between crystal placements in ticks.",
            0.0,
            0.0,
            5.0,
            1.0
         )
      );
      this.attackCooldown = this.register(
         new StringSetting(
            "Attack Delay",
            "Delay between crystal attacks in ticks.",
            0.0,
            0.0,
            5.0,
            1.0
         )
      );
      this.attackRange = this.register(
         new StringSetting(
            "Attack Range", "Range for 360 crystal attacks.", 6.0, 1.0, 6.0, 0.1
         )
      );
      this.previousCrystalSlot = -1;
      this.restoreSlot = -1;
      this.pendingInventorySlot = -1;
      this.pendingHotbarSlot = -1;
      this.restoreInventorySlot = -1;
      this.restoreHotbarSlot = -1;
   }

   public boolean ZEWdG1wBR(MinecraftClient var1, BlockPos var2) {
      BlockPos var3 = var2.up();
      Box var4 = new Box(
            var3.getX(), var3.getY(), var3.getZ(), var3.getX() + 1.0, var3.getY() + 2.0, var3.getZ() + 1.0
         )
         .expand(0.1);

      for (Entity var6 : var1.world.getOtherEntities(var1.player, var4, var0 -> var0 instanceof EndCrystalEntity)) {
         if (var6.isAlive()) {
            return true;
         }
      }

      return false;
   }

   public boolean isH0FWMPrlK() {
      if (this.restoreInventorySlot == -1 || this.restoreHotbarSlot == -1) {
         return false;
      } else if (this.restoreInventoryDelay > 0) {
         this.restoreInventoryDelay--;
         return true;
      } else {
         int var1 = this.restoreInventorySlot;
         int var2 = this.restoreHotbarSlot;
         this.restoreInventorySlot = -1;
         this.restoreHotbarSlot = -1;
         KZapcWnjSNNlJ.click(var1, var2, SlotActionType.SWAP);
         return true;
      }
   }

   public void EVu7Xs34() {
      if (this.pendingInventorySlot != -1 && this.pendingHotbarSlot != -1 && this.restoreInventorySlot == -1) {
         this.restoreInventorySlot = this.pendingInventorySlot;
         this.restoreHotbarSlot = this.pendingHotbarSlot;
         this.restoreInventoryDelay = 1;
         this.pendingInventorySlot = -1;
         this.pendingHotbarSlot = -1;
      }
   }

   public void uJyZGNy0bgD() {
      if (this.pendingInventorySlot != -1 && this.pendingHotbarSlot != -1) {
         this.restoreInventorySlot = this.pendingInventorySlot;
         this.restoreHotbarSlot = this.pendingHotbarSlot;
         this.restoreInventoryDelay = 2;
         this.pendingInventorySlot = -1;
         this.pendingHotbarSlot = -1;
      }
   }

   @F2Bz9ynN4nZas
   public void yU6ZQOkFUcI(FKPigiXjLUwOf0 var1) {
      MinecraftClient var2 = var1.getClient();
      if (var2.player != null && var2.world != null && var2.interactionManager != null) {
         boolean var3 = this.isH0FWMPrlK() | this.qWouFJJdwOep(var2);
         if (!var3 && this.autoAddCrystal.getValue()) {
            this.TZkU9u4k(var2);
         }

         this.HaAAtIFD(var2);
      } else {
         this.GxJLBHmlnHDg();
      }
   }

   public EndCrystalEntity MkpiTDe2ALCB(MinecraftClient var1) {
      double var2 = this.attackRange.getValue();
      double var4 = var2 * var2;
      EndCrystalEntity var6 = null;
      double var7 = Double.MAX_VALUE;

      for (Entity var10 : var1.world.getOtherEntities(var1.player, var1.player.getBoundingBox().expand(var2), var0 -> var0 instanceof EndCrystalEntity)) {
         if (var10 instanceof EndCrystalEntity var11 && var11.isAlive()) {
            double var12 = var1.player.squaredDistanceTo(var11);
            if (!(var12 > var4) && !(var12 >= var7)) {
               var7 = var12;
               var6 = var11;
            }
         }
      }

      return var6;
   }

   public void erCqIVUI0u2(MinecraftClient var1, int var2) {
      if (this.pendingInventorySlot == -1 && this.restoreInventorySlot == -1) {
         int var3 = var1.player.getInventory().getSelectedSlot();
         int var4 = KZapcWnjSNNlJ.wrapSlot(var2);
         this.pendingInventorySlot = var4;
         this.pendingHotbarSlot = var3;
         KZapcWnjSNNlJ.click(var4, var3, SlotActionType.SWAP);
      }
   }

   public void TZkU9u4k(MinecraftClient var1) {
      if (var1.crosshairTarget instanceof BlockHitResult var2) {
         BlockPos var8 = var2.getBlockPos();
         BlockState var4 = var1.world.getBlockState(var8);
         if (var4.getBlock() != Blocks.OBSIDIAN && var4.getBlock() != Blocks.BEDROCK) {
            this.EVu7Xs34();
         } else if (this.addCrystalCooldown < this.addCooldown.getValue()) {
            this.addCrystalCooldown++;
         } else if (this.ZEWdG1wBR(var1, var8)) {
            this.EVu7Xs34();
         } else {
            int var5 = KZapcWnjSNNlJ.findHotbarItem(Items.END_CRYSTAL);
            if (var5 == -1) {
               int var9 = KZapcWnjSNNlJ.findItemInInventory(Items.END_CRYSTAL);
               if (var9 == -1) {
                  this.EVu7Xs34();
               } else {
                  this.erCqIVUI0u2(var1, var9);
               }
            } else {
               int var6 = var1.player.getInventory().getSelectedSlot();
               if (var6 != var5) {
                  this.previousCrystalSlot = var6;
                  KZapcWnjSNNlJ.syncSelectedHotbarSlot(var5);
               } else {
                  ActionResult var7 = var1.interactionManager.interactBlock(var1.player, Hand.MAIN_HAND, var2);
                  if (var7.isAccepted()) {
                     var1.player.swingHand(Hand.MAIN_HAND);
                     this.ewhseSP();
                     this.uJyZGNy0bgD();
                  }

                  this.addCrystalCooldown = 0;
               }
            }
         }
      } else {
         this.EVu7Xs34();
      }
   }

   public void HaAAtIFD(MinecraftClient var1) {
      if (this.attackCrystalCooldown < this.attackCooldown.getValue()) {
         this.attackCrystalCooldown++;
      } else {
         EndCrystalEntity var2 = this.MkpiTDe2ALCB(var1);
         if (var2 != null) {
            var1.interactionManager.attackEntity(var1.player, var2);
            var1.player.swingHand(Hand.MAIN_HAND);
            this.attackCrystalCooldown = 0;
         }
      }
   }

   public void ewhseSP() {
      if (this.previousCrystalSlot != -1) {
         this.restoreSlot = this.previousCrystalSlot;
         this.restoreDelay = 2;
         this.previousCrystalSlot = -1;
      }
   }

   public void GxJLBHmlnHDg() {
      this.attackCrystalCooldown = 0;
      this.addCrystalCooldown = 0;
      this.previousCrystalSlot = -1;
      this.restoreSlot = -1;
      this.restoreDelay = 0;
      this.pendingInventorySlot = -1;
      this.pendingHotbarSlot = -1;
      this.restoreInventorySlot = -1;
      this.restoreHotbarSlot = -1;
      this.restoreInventoryDelay = 0;
   }

   public boolean qWouFJJdwOep(MinecraftClient var1) {
      if (this.restoreSlot == -1) {
         return false;
      }

      if (this.restoreDelay > 0) {
         this.restoreDelay--;
         return true;
      }

      int var2 = this.restoreSlot;
      this.restoreSlot = -1;
      if (var1.player.getInventory().getSelectedSlot() != var2) {
         KZapcWnjSNNlJ.syncSelectedHotbarSlot(var2);
      }

      return true;
   }

   @Override
   public void onEnable() {
      this.GxJLBHmlnHDg();
   }
}
