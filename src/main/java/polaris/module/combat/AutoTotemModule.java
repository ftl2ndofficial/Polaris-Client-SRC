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


import java.util.Locale;
import java.util.function.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;

@Ml5nP
@VaQXV
@SRt3sbY
public class AutoTotemModule extends Module {
   public boolean wasForwardPressed;
   public final BooleanSetting triggers;
   public final StringSetting fallHeight;
   public static final long RESTORE_SLOT_DELAY_MS = 25L;
   public float fallStartY;
   public int previousOffhandSourceSlot;
   public boolean wasLeftPressed;
   public final StringSetting crystalHeight;
   public boolean keysOverridden;
   public long actionStartTime;
   public final ModeSetting maceIgnoreFriends;
   private final StringSetting healthThreshold = this.register(
      new StringSetting("Health", "Health threshold.", 4.5, 1.0, 20.0, 0.5)
   );
   public static final long SLOWING_DOWN_DELAY_MS = 1L;
   public static final long SPEEDING_UP_DELAY_MS = 25L;
   public boolean wasSprintPressed;
   public final ModeSetting maceOnlyAir;
   public ItemStack previousOffhandStack;
   public boolean wasBackPressed;
   public boolean wasFalling;
   public int savedSlot;
   public boolean wasRightPressed;
   public int totemSlot;
   public static final long AWAIT_SWITCH_TIMEOUT_MS = 50L;
   public final StringSetting maceDistance;
   public final ModeSetting returnItem;
   public static final long EQUIP_ATTEMPT_COOLDOWN_MS = 250L;
   public long lastEquipAttemptMs;
   private final StringSetting elytraHealth = this.register(
      new StringSetting(
         "Elytra Health", "Elytra health threshold.", 8.5, 1.0, 20.0, 0.5
      )
   );
   public DsjNHmUEfv0cjPbBx phase;
   public boolean wasJumpPressed;
   public boolean needsReturn;
   public static final long SWAP_DELAY_MS = 25L;
   public final StringSetting crystalDistance;

   public AutoTotemModule() {
      super("Auto Totem", "Automatically equips totems.", Category.COMBAT);
      this.triggers = this.register(
         new BooleanSetting(
            "Triggers",
            "Totem equip triggers.",
            new String[]{
               "Crystal",
               "Fall",
               "Elytra",
               "Mace"
            },
            "Crystal",
            "Fall",
            "Elytra",
            "Mace"
         )
      );
      this.returnItem = this.register(
         new ModeSetting("Return Item", "Return offhand item after danger.", true)
      );
      this.crystalDistance = this.register(
         new StringSetting(
            "Crystal Distance", "Danger crystal distance.", 4.0, 1.0, 6.0, 0.5
         )
      );
      this.crystalHeight = this.register(
         new StringSetting(
            "Crystal Height",
            "Danger crystal vertical distance.",
            2.5,
            0.5,
            8.0,
            0.5
         )
      );
      this.fallHeight = this.register(
         new StringSetting("Fall Height", "Danger fall height.", 15.0, 5.0, 50.0, 1.0)
      );
      this.maceDistance = this.register(
         new StringSetting(
            "Mace Distance",
            "Horizontal radius around you to watch for mace players.",
            6.0,
            2.0,
            12.0,
            0.5
         )
      );
      this.maceOnlyAir = this.register(
         new ModeSetting(
            "Mace Only Air",
            "React only when the mace player is airborne (diving). Off = any nearby mace.",
            true
         )
      );
      this.maceIgnoreFriends = this.register(
         new ModeSetting(
            "Mace Ignore Friends",
            "Do not treat friends holding a mace as a threat.",
            true
         )
      );
      this.savedSlot = -1;
      this.totemSlot = -1;
      this.previousOffhandSourceSlot = -1;
      this.previousOffhandStack = ItemStack.EMPTY;
      this.phase = DsjNHmUEfv0cjPbBx.READY;
      this.crystalDistance.visibleWhen(() -> this.triggers.isSelected("Crystal"));
      this.crystalHeight.visibleWhen(() -> this.triggers.isSelected("Crystal"));
      this.fallHeight.visibleWhen(() -> this.triggers.isSelected("Fall"));
      this.elytraHealth.visibleWhen(() -> this.triggers.isSelected("Elytra"));
      this.maceDistance.visibleWhen(() -> this.triggers.isSelected("Mace"));
      this.maceOnlyAir.visibleWhen(() -> this.triggers.isSelected("Mace"));
      this.maceIgnoreFriends.visibleWhen(() -> this.triggers.isSelected("Mace"));
   }

   @Override
   public void onTick(MinecraftClient var1) {
      if (var1.player != null && var1.interactionManager != null && var1.world != null) {
         this.Nj7cwd(var1);
         if (this.phase != DsjNHmUEfv0cjPbBx.READY) {
            this.ftKgKpaq(var1);
         } else {
            boolean var2 = this.s3xGtD1(var1);
            if (var2) {
               long var3 = System.currentTimeMillis();
               if (var3 - this.lastEquipAttemptMs >= 250L) {
                  this.IrvAkz9(var1);
               }
            } else {
               if (this.needsReturn && this.returnItem.getValue() && !this.previousOffhandStack.isEmpty()) {
                  if (this.NwHymP(var1)) {
                     this.bwt1MzHe(var1);
                  } else {
                     this.e5E4Pko();
                  }
               }
            }
         }
      } else {
         this.CipiSVJaxK();
         this.e5E4Pko();
      }
   }

   public void hU7ZufU5gl8(MinecraftClient var1) {
      this.VioEGro(var1);
      this.phase = DsjNHmUEfv0cjPbBx.SLOWING_DOWN;
      this.actionStartTime = System.currentTimeMillis();
      this.keysOverridden = false;
   }

   public boolean UPUwsfOmcBMQ(MinecraftClient var1) {
      double var2 = this.crystalDistance.getValue();
      double var4 = this.crystalHeight.getValue();

      for (Entity var7 : var1.world.getEntities()) {
         if (var7 instanceof EndCrystalEntity) {
            double var8 = Math.abs(var7.getY() - var1.player.getY());
            if (!(var8 > var4)) {
               double var10 = Math.hypot(var7.getX() - var1.player.getX(), var7.getZ() - var1.player.getZ());
               if (var10 <= var2) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public void VioEGro(MinecraftClient var1) {
      this.wasForwardPressed = this.WVDblxkM6(var1, var1.options.forwardKey);
      this.wasBackPressed = this.WVDblxkM6(var1, var1.options.backKey);
      this.wasLeftPressed = this.WVDblxkM6(var1, var1.options.leftKey);
      this.wasRightPressed = this.WVDblxkM6(var1, var1.options.rightKey);
      this.wasJumpPressed = this.WVDblxkM6(var1, var1.options.jumpKey);
      this.wasSprintPressed = this.WVDblxkM6(var1, var1.options.sprintKey);
   }

   public boolean WudIk9PXWKj(MinecraftClient var1, int var2, Slot var3) {
      return var3 != null && var3.inventory == var1.player.getInventory() && var2 != 45 && var2 != 46;
   }

   public int oIUrOt(MinecraftClient var1, Slot var2) {
      if (var2 == null) {
         return -1;
      }

      for (int var3 = 0; var3 < var1.player.playerScreenHandler.slots.size(); var3++) {
         if (var1.player.playerScreenHandler.getSlot(var3) == var2) {
            return var3;
         }
      }

      return -1;
   }

   public boolean mQfrQ3(MinecraftClient var1, int var2) {
      return var2 >= 0 && var2 < var1.player.playerScreenHandler.slots.size();
   }

   public boolean aqE27V(MinecraftClient var1) {
      if (!this.NwHymP(var1)) {
         return false;
      }

      ItemStack var2 = var1.player.getOffHandStack();
      return this.erbROshy(var2) || this.KQbIQ2ZpWP4(var1, this::erbROshy) == null;
   }

   public boolean NwHymP(MinecraftClient var1) {
      return var1.player.getOffHandStack().getItem() == Items.TOTEM_OF_UNDYING;
   }

   public boolean WVDblxkM6(MinecraftClient var1, KeyBinding var2) {
      return var1.getWindow() != null && var2 != null
         ? InputUtil.isKeyPressed(var1.getWindow(), InputUtil.fromTranslationKey(var2.getBoundKeyTranslationKey()).getCode())
         : false;
   }

   public void xmTGm1QSA45J(MinecraftClient var1) {
      var1.player.setSprinting(false);
      if (var1.options != null) {
         var1.options.forwardKey.setPressed(false);
         var1.options.backKey.setPressed(false);
         var1.options.leftKey.setPressed(false);
         var1.options.rightKey.setPressed(false);
         var1.options.jumpKey.setPressed(false);
         var1.options.sprintKey.setPressed(false);
         this.keysOverridden = true;
      }
   }

   public Slot KQbIQ2ZpWP4(MinecraftClient var1, Predicate<ItemStack> var2) {
      for (int var3 = 0; var3 < var1.player.playerScreenHandler.slots.size(); var3++) {
         Slot var4 = var1.player.playerScreenHandler.getSlot(var3);
         if (this.WudIk9PXWKj(var1, var3, var4)) {
            ItemStack var5 = var4.getStack();
            if (!var5.isEmpty() && var2.test(var5)) {
               return var4;
            }
         }
      }

      return null;
   }

   public void DEUs1slHk(MinecraftClient var1) {
      if (this.keysOverridden && var1.options != null) {
         var1.options.forwardKey.setPressed(this.wasForwardPressed && this.WVDblxkM6(var1, var1.options.forwardKey));
         var1.options.backKey.setPressed(this.wasBackPressed && this.WVDblxkM6(var1, var1.options.backKey));
         var1.options.leftKey.setPressed(this.wasLeftPressed && this.WVDblxkM6(var1, var1.options.leftKey));
         var1.options.rightKey.setPressed(this.wasRightPressed && this.WVDblxkM6(var1, var1.options.rightKey));
         var1.options.jumpKey.setPressed(this.wasJumpPressed && this.WVDblxkM6(var1, var1.options.jumpKey));
         var1.options.sprintKey.setPressed(this.wasSprintPressed && this.WVDblxkM6(var1, var1.options.sprintKey));
         this.keysOverridden = false;
      }
   }

   public void e5E4Pko() {
      this.previousOffhandStack = ItemStack.EMPTY;
      this.previousOffhandSourceSlot = -1;
      this.needsReturn = false;
   }

   public boolean qzFCsf(MinecraftClient var1) {
      if (this.returnItem.getValue() && !this.previousOffhandStack.isEmpty() && this.NwHymP(var1)) {
         if (this.mQfrQ3(var1, this.previousOffhandSourceSlot)) {
            Slot var2 = var1.player.playerScreenHandler.getSlot(this.previousOffhandSourceSlot);
            if (this.lopeDi4e(var2.getStack())) {
               return this.rLZMBu(var1, this.previousOffhandSourceSlot);
            }
         }

         Slot var4 = this.KQbIQ2ZpWP4(var1, this::lopeDi4e);
         if (var4 != null) {
            return this.rLZMBu(var1, this.oIUrOt(var1, var4));
         }

         Slot var3 = this.KQbIQ2ZpWP4(var1, var1x -> !var1x.isEmpty() && var1x.getItem() == this.previousOffhandStack.getItem());
         return var3 != null && this.rLZMBu(var1, this.oIUrOt(var1, var3));
      } else {
         return false;
      }
   }

   public boolean hYCqa3JYmn(PlayerEntity var1) {
      return var1.getMainHandStack().getItem() == Items.MACE || var1.getOffHandStack().getItem() == Items.MACE;
   }

   public void Nj7cwd(MinecraftClient var1) {
      boolean var2 = var1.player.getVelocity().y < -0.1
         && !var1.player.isOnGround()
         && !var1.player.isClimbing()
         && !var1.player.isTouchingWater();
      if (var2 && !this.wasFalling) {
         this.fallStartY = (float)var1.player.getY();
      }

      if (var1.player.isOnGround() || var1.player.isTouchingWater() || var1.player.isClimbing()) {
         this.fallStartY = (float)var1.player.getY();
      }

      this.wasFalling = var2;
   }

   public void CipiSVJaxK() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.player != null) {
         this.DEUs1slHk(var1);
      }

      this.savedSlot = -1;
      this.totemSlot = -1;
      this.actionStartTime = 0L;
      this.phase = DsjNHmUEfv0cjPbBx.READY;
      this.keysOverridden = false;
   }

   public boolean lopeDi4e(ItemStack var1) {
      return var1 != null && !var1.isEmpty() && !this.previousOffhandStack.isEmpty()
         ? var1.getItem() == this.previousOffhandStack.getItem()
            && var1.hasEnchantments() == this.previousOffhandStack.hasEnchantments()
            && var1.getName().getString().equals(this.previousOffhandStack.getName().getString())
         : false;
   }

   public boolean rLZMBu(MinecraftClient var1, int var2) {
      if (!this.mQfrQ3(var1, var2)) {
         return false;
      }

      var1.interactionManager.clickSlot(var1.player.playerScreenHandler.syncId, var2, 40, SlotActionType.SWAP, var1.player);
      return true;
   }

   public void ftKgKpaq(MinecraftClient var1) {
      if (var1.player != null && var1.interactionManager != null && var1.currentScreen == null) {
         long var2 = System.currentTimeMillis() - this.actionStartTime;
         switch (this.phase) {
            case RETURN_ITEM:
            default:
               break;
            case RESTORE_SLOT:
               this.xmTGm1QSA45J(var1);
               if (var2 > 1L) {
                  this.phase = DsjNHmUEfv0cjPbBx.SWAP_TOTEM;
                  this.actionStartTime = System.currentTimeMillis();
               }
               break;
            case SPEEDING_UP:
               this.xmTGm1QSA45J(var1);
               if (var2 <= 25L) {
                  return;
               }

               if (this.totemSlot == -1 || !this.rLZMBu(var1, this.totemSlot)) {
                  this.CipiSVJaxK();
                  return;
               }

               this.phase = DsjNHmUEfv0cjPbBx.AWAIT_SWITCH;
               this.actionStartTime = System.currentTimeMillis();
               break;
            case SLOWING_DOWN:
               this.xmTGm1QSA45J(var1);
               if (this.NwHymP(var1) || var2 > 50L) {
                  this.phase = DsjNHmUEfv0cjPbBx.RESTORE_SLOT;
                  this.actionStartTime = System.currentTimeMillis();
               }
               break;
            case RETURN_SLOWING_DOWN:
               this.xmTGm1QSA45J(var1);
               if (var2 <= 25L) {
                  return;
               }

               if (this.savedSlot >= 0 && this.savedSlot <= 8) {
                  xAMMaal5bV.switchTo(this.savedSlot);
               }

               this.phase = DsjNHmUEfv0cjPbBx.SPEEDING_UP;
               this.actionStartTime = System.currentTimeMillis();
               break;
            case READY:
               this.xmTGm1QSA45J(var1);
               if (var2 > 1L) {
                  this.phase = DsjNHmUEfv0cjPbBx.RETURN_ITEM;
                  this.actionStartTime = System.currentTimeMillis();
               }
               break;
            case AWAIT_SWITCH:
               this.xmTGm1QSA45J(var1);
               if (var2 <= 25L) {
                  return;
               }

               if (this.qzFCsf(var1)) {
                  this.e5E4Pko();
                  this.phase = DsjNHmUEfv0cjPbBx.SPEEDING_UP;
                  this.actionStartTime = System.currentTimeMillis();
               } else {
                  this.CipiSVJaxK();
                  this.e5E4Pko();
               }
               break;
            case SWAP_TOTEM:
               if (var2 >= 25L) {
                  this.DEUs1slHk(var1);
                  this.CipiSVJaxK();
               }
         }
      } else {
         this.CipiSVJaxK();
      }
   }

   public Slot O1tOvwY1e(MinecraftClient var1) {
      Slot var2 = this.KQbIQ2ZpWP4(var1, this::erbROshy);
      if (var2 != null) {
         return var2;
      }

      Slot var3 = this.KQbIQ2ZpWP4(var1, this::N7FQNmfzacJy);
      return var3 != null ? var3 : this.KQbIQ2ZpWP4(var1, var0 -> var0.getItem() == Items.TOTEM_OF_UNDYING);
   }

   public void bwt1MzHe(MinecraftClient var1) {
      this.VioEGro(var1);
      this.phase = DsjNHmUEfv0cjPbBx.RETURN_SLOWING_DOWN;
      this.actionStartTime = System.currentTimeMillis();
      this.keysOverridden = false;
   }

   public boolean s3xGtD1(MinecraftClient var1) {
      if (var1.player.getHealth() <= this.healthThreshold.getFloat()) {
         return true;
      } else if (this.triggers.isSelected("Elytra")
         && var1.player.isGliding()
         && var1.player.getHealth() <= this.elytraHealth.getFloat()) {
         return true;
      } else if (this.triggers.isSelected("Fall")
         && this.fallStartY - (float)var1.player.getY() >= this.fallHeight.getFloat()
         && var1.player.getVelocity().y < -0.1) {
         return true;
      } else {
         return this.triggers.isSelected("Mace") && this.itJM3LwT(var1)
            ? true
            : this.triggers.isSelected("Crystal") && this.UPUwsfOmcBMQ(var1);
      }
   }

   @Override
   public void onDisable() {
      this.CipiSVJaxK();
      this.e5E4Pko();
   }

   public boolean erbROshy(ItemStack var1) {
      return this.N7FQNmfzacJy(var1) && !var1.hasEnchantments();
   }

   public boolean N7FQNmfzacJy(ItemStack var1) {
      return var1.getItem() == Items.TOTEM_OF_UNDYING && !this.HKEnlWaS(var1);
   }

   public boolean HKEnlWaS(ItemStack var1) {
      if (var1.getItem() != Items.TOTEM_OF_UNDYING) {
         return false;
      }

      String var2 = var1.getName().getString().toLowerCase(Locale.ROOT);
      return var2.contains("sphere");
   }

   public void IrvAkz9(MinecraftClient var1) {
      if (this.phase == DsjNHmUEfv0cjPbBx.READY && var1.currentScreen == null && !this.aqE27V(var1)) {
         this.lastEquipAttemptMs = System.currentTimeMillis();
         Slot var2 = this.O1tOvwY1e(var1);
         if (var2 != null) {
            int var3 = this.oIUrOt(var1, var2);
            if (var3 != -1) {
               this.savedSlot = var1.player.getInventory().getSelectedSlot();
               this.totemSlot = var3;
               this.previousOffhandStack = var1.player.getOffHandStack().copy();
               this.previousOffhandSourceSlot = var3;
               this.needsReturn = !this.previousOffhandStack.isEmpty();
               this.hU7ZufU5gl8(var1);
            }
         }
      }
   }

   public boolean itJM3LwT(MinecraftClient var1) {
      double var2 = this.maceDistance.getValue();

      for (PlayerEntity var5 : var1.world.getPlayers()) {
         if (var5 != var1.player
            && var5.isAlive()
            && !var5.isSpectator()
            && (!this.maceIgnoreFriends.getValue() || !XLOymh3OITXWHWZBBe.isFriend(var5))
            && !AntiBotModule.shouldIgnore(var5)
            && this.hYCqa3JYmn(var5)) {
            double var6 = var5.getY() - var1.player.getY();
            if (!(var6 < -2.0)) {
               double var8 = Math.hypot(var5.getX() - var1.player.getX(), var5.getZ() - var1.player.getZ());
               if (!(var8 > var2) && (!this.maceOnlyAir.getValue() || !var5.isOnGround())) {
                  return true;
               }
            }
         }
      }

      return false;
   }
}
