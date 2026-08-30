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


import java.util.ArrayList;
import java.util.Comparator;
import net.minecraft.util.Hand;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.registry.Registries;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifiersComponent.Entry;

@dtp3NYrM8Z
@VaQXV
@nGBvL
public class AutoswapModule extends Module {
   public final GroupSetting tripleSlotTwoName;
   public Text lastSwapDisplayName;
   private final KeybindSetting mode = this.register(
      new KeybindSetting(
         "Mode",
         "Swap mode.",
         "Double",
         "Double",
         "Triple"
      )
   );
   public ItemStack savedOffhandItem;
   public boolean swapBindWasDown;
   public Integer selectingSlotIndex;
   public final GroupSetting tripleSlotThreeId;
   public final KeybindSetting secondItem;
   public final OFObdSUDX6WOzG8jGV[] wheelSlots;
   public final GroupSetting tripleSlotOneId;
   public boolean autoDamageActive;
   public final GroupSetting tripleSlotThreeName;
   public long lastSwapTimeMs;
   public final StringSetting lowHpThreshold;
   public final GroupSetting tripleSlotOneName;
   public final GroupSetting tripleSlotTwoId;
   private final KeybindSetting firstItem = this.register(
      new KeybindSetting(
         "First Item",
         "First offhand item.",
         "Totem",
         "Totem",
         "Head",
         "GApple",
         "Shield"
      )
   );
   public final BindSetting swapBind;
   public final ModeSetting autoDamage;
   public static AutoswapModule instance;
   public final BooleanSetting autoDamageConditions;

   public AutoswapModule() {
      super(
         "AutoSwap", "Quickly swaps combat offhand items.", Category.COMBAT
      );
      this.secondItem = this.register(
         new KeybindSetting(
            "Second Item",
            "Second offhand item.",
            "Totem",
            "Totem",
            "Head",
            "GApple",
            "Shield"
         )
      );
      this.swapBind = this.register(
         new BindSetting(
            "Swap Bind",
            "Uses AutoSwap without toggling the module.",
            BGQxgKlDWAZ9mTia.NONE
         )
      );
      this.autoDamage = this.register(
         new ModeSetting(
            "Auto Damage", "Swaps to max-damage item by conditions.", false
         )
      );
      this.autoDamageConditions = this.register(
         new BooleanSetting(
            "Conditions",
            "Auto damage conditions.",
            new String[]{"Target Low HP", "Target No Sword"},
            "Target Low HP"
         )
      );
      this.lowHpThreshold = this.register(
         new StringSetting(
            "HP Threshold", "Low target HP threshold.", 10.0, 1.0, 20.0, 1.0
         )
      );
      this.tripleSlotOneId = this.Trn9TX("TripleSlotOneId");
      this.tripleSlotOneName = this.Trn9TX("TripleSlotOneName");
      this.tripleSlotTwoId = this.Trn9TX("TripleSlotTwoId");
      this.tripleSlotTwoName = this.Trn9TX("TripleSlotTwoName");
      this.tripleSlotThreeId = this.Trn9TX("TripleSlotThreeId");
      this.tripleSlotThreeName = this.Trn9TX("TripleSlotThreeName");
      this.wheelSlots = new OFObdSUDX6WOzG8jGV[3];
      this.savedOffhandItem = ItemStack.EMPTY;
      instance = this;
      this.autoDamageConditions.visibleWhen(this.autoDamage::getValue);
      this.lowHpThreshold
         .visibleWhen(() -> this.autoDamage.getValue() && this.autoDamageConditions.isSelected("Target Low HP"));
      this.FuZ5clt1kts();
   }

   public Item getItemByType(String var1) {
      return switch (var1) {
         case "Totem" -> Items.TOTEM_OF_UNDYING;
         case "Head" -> Items.PLAYER_HEAD;
         case "GApple" -> Items.GOLDEN_APPLE;
         case "Shield" -> Items.SHIELD;
         default -> Items.AIR;
      };
   }

   public void startSwapToItemStack(ItemStack var1) {
      this.uv045uyBUwL(var1);
   }

   public void MGKIswT() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.player != null && var1.world != null && var1.currentScreen == null) {
         if (!this.mode.isSelected("Triple")) {
            Slot var2 = this.wr0ZmsBKU(this.getItemByType(this.firstItem.getValue()));
            Slot var3 = this.wr0ZmsBKU(this.getItemByType(this.secondItem.getValue()));
            Slot var4 = var2 != null && var1.player.getOffHandStack().getItem() != var2.getStack().getItem() ? var2 : var3;
            if (var4 != null) {
               this.JSXLGKX7v(var4);
            }
         } else if (!this.LvyRxhLUBopd() || this.lvkt4nc02G()) {
            var1.setScreen(new Md81ZRLWHP9kDaA8(this));
         }
      }
   }

   public void setWheelSlotItem(int var1, Item var2, String var3) {
      if (var1 >= 0 && var1 < this.wheelSlots.length) {
         if (var2 != null && var2 != Items.AIR) {
            String var4 = var3 == null ? "" : var3;
            this.wheelSlots[var1] = new OFObdSUDX6WOzG8jGV(var2, var4);
            this.ICfGIMTXo(var1, Registries.ITEM.getId(var2).toString(), var4);
         } else {
            this.wheelSlots[var1] = null;
            this.ICfGIMTXo(var1, "", "");
         }
      }
   }

   public ItemStack getWheelSlotStack(int var1) {
      this.FuZ5clt1kts();
      if (var1 >= 0 && var1 < this.wheelSlots.length) {
         OFObdSUDX6WOzG8jGV var2 = this.wheelSlots[var1];
         if (var2 != null && var2.item() != null && var2.item() != Items.AIR) {
            MinecraftClient var3 = MinecraftClient.getInstance();
            if (var3.player == null) {
               return ItemStack.EMPTY;
            }

            PlayerInventory var4 = var3.player.getInventory();
            ItemStack var5 = ItemStack.EMPTY;

            for (int var6 = 0; var6 < var4.size(); var6++) {
               ItemStack var7 = var4.getStack(var6);
               if (!var7.isEmpty() && var7.getItem() == var2.item()) {
                  if (var7.getName().getString().equals(var2.itemName())) {
                     return var7;
                  }

                  if (var5.isEmpty()) {
                     var5 = var7;
                  }
               }
            }

            return var5;
         } else {
            return ItemStack.EMPTY;
         }
      } else {
         return ItemStack.EMPTY;
      }
   }

   public String E7wTKwdLp(GroupSetting var1) {
      return var1.getValue() == null ? "" : var1.getValue().trim();
   }

   public void gLRNgONjUBWO() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.player != null && var1.world != null && var1.currentScreen == null) {
         LivingEntity var2 = AuraModule.target;
         boolean var3 = false;
         if (var2 != null && var2.isAlive()) {
            boolean var4 = this.autoDamageConditions.isSelected("Target Low HP")
               && var2.getHealth() <= this.lowHpThreshold.getFloat()
               && var2.getHealth() < var1.player.getHealth();
            boolean var5 = this.autoDamageConditions.isSelected("Target No Sword")
               && var2 instanceof PlayerEntity var6
               && this.B2wvcWaPNmdc(var6.getMainHandStack()) <= 0.0;
            var3 = this.autoDamageConditions.getValue().isEmpty() || var4 || var5;
         }

         if (var3 && !this.autoDamageActive) {
            this.savedOffhandItem = var1.player.getOffHandStack().copy();
            ItemStack var7 = this.MLH5fEJa1p();
            if (!var7.isEmpty()) {
               this.uv045uyBUwL(var7);
               this.autoDamageActive = true;
            }
         } else {
            if (!var3 && this.autoDamageActive) {
               if (!this.savedOffhandItem.isEmpty()) {
                  this.uv045uyBUwL(this.savedOffhandItem);
               }

               this.autoDamageActive = false;
               this.savedOffhandItem = ItemStack.EMPTY;
            }
         }
      }
   }

   public GroupSetting Trn9TX(String var1) {
      GroupSetting var2 = new GroupSetting(var1, "", "", 256);
      var2.visibleWhen(() -> false);
      return this.register(var2);
   }

   public double B2wvcWaPNmdc(ItemStack var1) {
      AttributeModifiersComponent var2 = (AttributeModifiersComponent)var1.get(DataComponentTypes.ATTRIBUTE_MODIFIERS);
      if (var2 == null) {
         return 0.0;
      }

      double var3 = 0.0;

      for (Entry var6 : var2.modifiers()) {
         if (var6.attribute().value() == EntityAttributes.ATTACK_DAMAGE.value()) {
            var3 += var6.modifier().value();
         }
      }

      return var3;
   }

   public void FuZ5clt1kts() {
      this.jNLfFtSvNNh(0, this.tripleSlotOneId, this.tripleSlotOneName);
      this.jNLfFtSvNNh(1, this.tripleSlotTwoId, this.tripleSlotTwoName);
      this.jNLfFtSvNNh(2, this.tripleSlotThreeId, this.tripleSlotThreeName);
   }

   public void Lh66gpFBw(ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         this.lastSwapTimeMs = System.currentTimeMillis();
         this.lastSwapDisplayName = var1.getName();
      }
   }

   public Slot wr0ZmsBKU(Item var1) {
      return xAMMaal5bV.getSlot(var1, Comparator.comparing(var0 -> var0.getStack().hasGlint()), this::OgkrKrWQ);
   }

   public void jNLfFtSvNNh(int var1, GroupSetting var2, GroupSetting var3) {
      String var4 = this.E7wTKwdLp(var2);
      String var5 = this.E7wTKwdLp(var3);
      if (var4.isEmpty()) {
         this.wheelSlots[var1] = null;
      } else {
         Identifier var6 = Identifier.tryParse(var4);
         if (var6 != null && Registries.ITEM.containsId(var6)) {
            Item var7 = (Item)Registries.ITEM.get(var6);
            OFObdSUDX6WOzG8jGV var8 = this.wheelSlots[var1];
            if (var8 == null || var8.item() != var7 || !var8.itemName().equals(var5)) {
               this.wheelSlots[var1] = new OFObdSUDX6WOzG8jGV(var7, var5);
            }
         } else {
            this.wheelSlots[var1] = null;
         }
      }
   }

   public void uRXkbf8k(MinecraftClient var1) {
      if (var1.player != null && var1.player.currentScreenHandler != var1.player.playerScreenHandler) {
         if (var1.getNetworkHandler() != null) {
            sMogy9Rf9lD8m.sendPacketWithOutEvent(new CloseHandledScreenC2SPacket(var1.player.currentScreenHandler.syncId));
         }

         var1.player.currentScreenHandler = var1.player.playerScreenHandler;
      }
   }

   @Override
   public void onTick(MinecraftClient var1) {
      this.FuZ5clt1kts();
      if (var1.player != null && var1.world != null && var1.getWindow() != null) {
         boolean var2 = this.swapBind.getValue().isDown(var1.getWindow().getHandle());
         if (var1.currentScreen != null) {
            this.swapBindWasDown = var2;
         } else {
            if (var2 && !this.swapBindWasDown) {
               this.MGKIswT();
            }

            this.swapBindWasDown = var2;
            if (this.autoDamage.getValue()) {
               this.gLRNgONjUBWO();
            }
         }
      }
   }

   public static AutoswapModule getInstance() {
      return instance;
   }

   public boolean OgkrKrWQ(Slot var1) {
      int var2 = xAMMaal5bV.getMenuSlotId(var1);
      return var2 != 45 && var2 != 46;
   }

   public void uv045uyBUwL(ItemStack var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.currentScreen == null) {
         if (var1 != null && !var1.isEmpty()) {
            Slot var3 = this.phpY2LeOqOx(var1);
            if (var3 != null) {
               this.JSXLGKX7v(var3);
            }
         }
      }
   }

   public GroupSetting dT7NIhdwJtCh(int var1) {
      return switch (var1) {
         case 0 -> this.tripleSlotOneName;
         case 1 -> this.tripleSlotTwoName;
         case 2 -> this.tripleSlotThreeName;
         default -> throw new IllegalArgumentException("Invalid wheel slot index: " + var1);
      };
   }

   public boolean lvkt4nc02G() {
      for (int var1 = 0; var1 < this.wheelSlots.length; var1++) {
         if (!this.getWheelSlotStack(var1).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   public void startSelectingItem(int var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      this.selectingSlotIndex = var1;
      if (var2.player != null) {
         this.uRXkbf8k(var2);
         var2.setScreen(new InventoryScreen(var2.player));
      }
   }

   public boolean LvyRxhLUBopd() {
      this.FuZ5clt1kts();

      for (OFObdSUDX6WOzG8jGV var4 : this.wheelSlots) {
         if (var4 != null && var4.item() != null && var4.item() != Items.AIR) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void onDisable() {
      this.selectingSlotIndex = null;
      this.autoDamageActive = false;
      this.savedOffhandItem = ItemStack.EMPTY;
      this.lastSwapDisplayName = null;
      this.lastSwapTimeMs = 0L;
      this.swapBindWasDown = false;
   }

   public void ICfGIMTXo(int var1, String var2, String var3) {
      this.hBRZYsLAx(var1).setValue(var2);
      this.dT7NIhdwJtCh(var1).setValue(var3);
   }

   public void JSXLGKX7v(Slot var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.currentScreen == null && var2.player != null && var1 != null && var1.hasStack() && this.OgkrKrWQ(var1)) {
         ItemStack var3 = var1.getStack().copy();
         var2.player.setSprinting(false);
         xAMMaal5bV.swapHand(var1, Hand.OFF_HAND, true, true);
         this.Lh66gpFBw(var3);
      }
   }

   public Slot phpY2LeOqOx(ItemStack var1) {
      return xAMMaal5bV.slots()
         .filter(this::OgkrKrWQ)
         .filter(var1x -> var1x.getStack().getItem() == var1.getItem())
         .filter(var1x -> var1x.getStack().getName().getString().equals(var1.getName().getString()))
         .findFirst()
         .or(() -> xAMMaal5bV.slots().filter(this::OgkrKrWQ).filter(var1xx -> var1xx.getStack().getItem() == var1.getItem()).findFirst())
         .orElse(null);
   }

   public GroupSetting hBRZYsLAx(int var1) {
      return switch (var1) {
         case 0 -> this.tripleSlotOneId;
         case 1 -> this.tripleSlotTwoId;
         case 2 -> this.tripleSlotThreeId;
         default -> throw new IllegalArgumentException("Invalid wheel slot index: " + var1);
      };
   }

   public ItemStack MLH5fEJa1p() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.player == null) {
         return ItemStack.EMPTY;
      }

      ArrayList var2 = new ArrayList();
      PlayerInventory var3 = var1.player.getInventory();

      for (int var4 = 0; var4 < var3.size(); var4++) {
         ItemStack var5 = var3.getStack(var4);
         if (!var5.isEmpty()
            && (var5.getItem() == Items.PLAYER_HEAD || var5.getItem() == Items.TOTEM_OF_UNDYING)
            && this.B2wvcWaPNmdc(var5) > 0.0) {
            var2.add(var5);
         }
      }

      return ((java.util.List<net.minecraft.item.ItemStack>)var2).stream().max(Comparator.comparingDouble(this::B2wvcWaPNmdc)).orElse(ItemStack.EMPTY);
   }

   @F2Bz9ynN4nZas
   public void ik7ah9(CV11LCO2PtUEtCO var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.selectingSlotIndex != null && var2.currentScreen instanceof InventoryScreen && var2.player != null) {
         Slot var3 = var1.getSlotId() >= 0 && var1.getSlotId() < var2.player.currentScreenHandler.slots.size()
            ? var2.player.currentScreenHandler.getSlot(var1.getSlotId())
            : null;
         if (var3 != null && var3.hasStack() && var3.inventory == var2.player.getInventory()) {
            ItemStack var4 = var3.getStack();
            if (!var4.isEmpty()) {
               this.setWheelSlotItem(this.selectingSlotIndex, var4.getItem(), var4.getName().getString());
               this.selectingSlotIndex = null;
               var1.cancel();
               var2.setScreen(null);
            }
         }
      }
   }
}
