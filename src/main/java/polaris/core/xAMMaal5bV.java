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


import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import net.minecraft.util.Hand;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.text.Text;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.component.DataComponentTypes;

@esYAbDw
@VaQXV
public final class xAMMaal5bV implements MinecraftInstance {
   public static final eiWpOwQC0R5ish4 SWAP_AND_USE_SCRIPT = new eiWpOwQC0R5ish4();
   public static final eiWpOwQC0R5ish4 HOTBAR_USE_SCRIPT = new eiWpOwQC0R5ish4();

   public xAMMaal5bV() {
   }

   public static void swapHand(Slot var0, Hand var1, boolean var2) {
      swapHand(var0, var1, var2, false);
   }

   public static void swapSlot(Slot var0, boolean var1) {
      int var2 = getMenuSlotId(var0);
      if (var0 != null && var2 != -1) {
         int var3 = var2 >= 36 && var2 <= 44 ? var2 - 36 : var0.id;
         Runnable var4 = () -> switchTo(var3);
         if (var1) {
            dnDbeO1iju1PmjV.addTask(var4);
         } else {
            var4.run();
         }
      }
   }

   public static Slot getSlot(Item var0, Predicate<Slot> var1) {
      return getSlot(var0, Comparator.comparingInt(var0x -> 0), var1);
   }

   public static boolean isSwapAndUseIdle() {
      return SWAP_AND_USE_SCRIPT.isFinished() && HOTBAR_USE_SCRIPT.isFinished();
   }

   public static Slot getFoodMaxSaturationSlot() {
      return slots()
         .filter(var0 -> {
            FoodComponent var1 = (FoodComponent)var0.getStack().get(DataComponentTypes.FOOD);
            return var1 != null && !var1.canAlwaysEat();
         })
         .max(
            Comparator.comparingDouble(
               var0 -> ((FoodComponent)Objects.requireNonNull((FoodComponent)var0.getStack().get(DataComponentTypes.FOOD))).saturation()
            )
         )
         .orElse(null);
   }

   public static void useHotbarItem(int var0, int var1, int var2, int var3) {
      if (mc.player != null && mc.interactionManager != null && var0 >= 0 && var0 <= 8) {
         int var4 = Math.max(0, var2);
         int var5 = Math.max(1, var3);
         HOTBAR_USE_SCRIPT.cleanup().addTickStep(0, () -> switchTo(var0)).addTickStep(var4, () -> {
            if (mc.player != null) {
               sMogy9Rf9lD8m.interactItem(Hand.MAIN_HAND);
               mc.player.swingHand(Hand.MAIN_HAND);
            }
         }).addTickStep(var4 + var5, () -> {
            if (var1 != var0) {
               switchTo(var1);
            }
         });
      }
   }

   public static int getCount(Predicate<Slot> var0) {
      return slots().filter(var0).mapToInt(var0x -> var0x.getStack().getCount()).sum();
   }

   public static void swapSlot(Item var0, boolean var1) {
      swapSlot(getSlot(var0), var1);
   }

   public static int findFreeHotbarSlot() {
      if (mc.player == null) {
         return -1;
      }

      for (int var0 = 0; var0 < 9; var0++) {
         if (mc.player.getInventory().getStack(var0).isEmpty()) {
            return var0;
         }
      }

      return 8;
   }

   public static void updateSwapAndUseScript() {
      SWAP_AND_USE_SCRIPT.update();
      HOTBAR_USE_SCRIPT.update();
   }

   public static Slot getPotion(RegistryEntry<StatusEffect> var0) {
      return slots()
         .filter(
            var1 -> {
               PotionContentsComponent var2 = (PotionContentsComponent)var1.getStack().get(DataComponentTypes.POTION_CONTENTS);
               return var2 == null
                  ? false
                  : StreamSupport.<StatusEffectInstance>stream(var2.getEffects().spliterator(), false).anyMatch(var1x -> var1x.getEffectType().equals(var0));
            }
         )
         .findFirst()
         .orElse(null);
   }

   public static void swapHand(Slot var0, Hand var1, boolean var2, boolean var3) {
      int var4 = getMenuSlotId(var0);
      if (var0 != null && var4 != -1 && mc.player != null) {
         int var5 = var1 == Hand.MAIN_HAND ? mc.player.getInventory().getSelectedSlot() : 40;
         Runnable var6 = () -> swap(var4, var5, var3);
         if (var2) {
            dnDbeO1iju1PmjV.addTask(var6);
         } else {
            var6.run();
         }
      }
   }

   public static boolean isMoveMode(String var0) {
      return var0 != null && var0.equals(CvECCGj6wkBx());
   }

   public static Stream<Slot> slots() {
      return mc.player == null ? Stream.empty() : mc.player.currentScreenHandler.slots.stream();
   }

   public static void swapSlot(Item var0) {
      swapSlot(getSlot(var0));
   }

   public static void selectCompass() {
      Slot var0 = getSlot(Items.COMPASS);
      if (var0 != null && mc.player != null) {
         int var1 = getMenuSlotId(var0);
         if (var1 >= 36 && var1 <= 44) {
            KZapcWnjSNNlJ.syncSelectedHotbarSlot(var1 - 36);
         } else {
            KZapcWnjSNNlJ.syncSelectedHotbarSlot(0);
            swapHand(var0, Hand.MAIN_HAND, false, true);
         }
      }
   }

   public static int getHotbarItems(List<Item> var0) {
      return mc.player == null
         ? -1
         : IntStream.range(0, 9).filter(var1 -> var0.contains(mc.player.getInventory().getStack(var1).getItem())).findFirst().orElse(-1);
   }

   public static void clickSlot(int var0, int var1, int var2, SlotActionType var3, boolean var4) {
      clickSlot(var0, var1, var2, var3, var4, false);
   }

   public static void swapSlots(int var0, int var1) {
      if (mc.interactionManager != null && mc.player != null) {
         mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, var0, var1, SlotActionType.SWAP, mc.player);
      }
   }

   public static Slot getPotionFromCategory(StatusEffectCategory var0) {
      return slots()
         .filter(
            var1 -> {
               ItemStack var2 = var1.getStack();
               PotionContentsComponent var3 = (PotionContentsComponent)var2.get(DataComponentTypes.POTION_CONTENTS);
               if (var2.getItem().equals(Items.SPLASH_POTION) && var3 != null) {
                  StatusEffectCategory var4 = var0 == StatusEffectCategory.BENEFICIAL ? StatusEffectCategory.HARMFUL : StatusEffectCategory.BENEFICIAL;
                  long var5 = StreamSupport.<StatusEffectInstance>stream(var3.getEffects().spliterator(), false)
                     .filter(var1x -> ((StatusEffect)var1x.getEffectType().value()).getCategory() == var0)
                     .count();
                  long var7 = StreamSupport.<StatusEffectInstance>stream(var3.getEffects().spliterator(), false)
                     .filter(var1x -> ((StatusEffect)var1x.getEffectType().value()).getCategory() == var4)
                     .count();
                  return var5 >= var7;
               } else {
                  return false;
               }
            }
         )
         .findFirst()
         .orElse(null);
   }

   public static void useItemFromSlotMOMENTALNO(int var0) {
      if (mc.player != null && mc.interactionManager != null) {
         ItemStack var1 = mc.player.getInventory().getStack(var0);
         if (!var1.isEmpty() && !mc.player.getItemCooldownManager().isCoolingDown(var1)) {
            int var2 = mc.player.getInventory().getSelectedSlot();
            KZapcWnjSNNlJ.syncSelectedHotbarSlot(var0);
            sMogy9Rf9lD8m.interactItem(Hand.MAIN_HAND);
            mc.player.swingHand(Hand.MAIN_HAND);
            KZapcWnjSNNlJ.syncSelectedHotbarSlot(var2);
         }
      }
   }

   public static void swapSlot(Slot var0) {
      swapSlot(var0, false);
   }

   public static String CvECCGj6wkBx() {
      InventoryMoveModule var0 = InventoryMoveModule.getInstance();
      return var0 != null && var0.isEnabled() ? oQDBDSxlxxnT(var0.getSelectedMode()) : "Normal";
   }

   public static int findHotbarSlot(Item var0) {
      if (mc.player == null) {
         return -1;
      }

      for (int var1 = 0; var1 < 9; var1++) {
         if (mc.player.getInventory().getStack(var1).isOf(var0)) {
            return var1;
         }
      }

      return -1;
   }

   public static void useHotbarItem(int var0, int var1, boolean var2) {
      if (mc.player != null) {
         int var3 = switch (CvECCGj6wkBx()) {
            case "HolyWorld" -> var2 ? 1 : 3;
            case "FunTime", "SpookyTime", "GrimAC" -> var2 ? 1 : 2;
            default -> var2 ? 0 : 1;
         };
         int var6 = var2 ? 1 : 2;
         useHotbarItem(var0, var1, var3, var6);
      }
   }

   public static void swapAndUse(Item var0, boolean var1) {
      swapAndUse(var0, var1, null);
   }

   public static void moveItem(Slot var0, int var1) {
      if (var0 != null) {
         moveItem(getMenuSlotId(var0), var1, false, false);
      }
   }

   public static void swapAndUse(Slot var0, String var1, boolean var2) {
      if (var0 == null) {
         Bh6VZ2uTGrXY.brandmessage(var1 + " - не найден!");
      } else {
         Runnable var3 = () -> swapAndUse(var0);
         if (var2) {
            dnDbeO1iju1PmjV.addTask(var3);
         } else {
            var3.run();
         }
      }
   }

   public static Slot getSlot(List<Item> var0) {
      return slots().filter(var1 -> var0.contains(var1.getStack().getItem())).findFirst().orElse(null);
   }

   public static void swapAndUse(Slot var0, AoE3L6jZfsNi4Co var1) {
      byte var2;
      byte var3;
      switch (CvECCGj6wkBx()) {
         case "HolyWorld":
            var2 = 2;
            var3 = 1;
            break;
         case "FunTime":
            var2 = 0;
            var3 = 1;
            break;
         default:
            var2 = 0;
            var3 = 0;
      }

      SWAP_AND_USE_SCRIPT.cleanup()
         .addTickStep(0, () -> swapHand(var0, Hand.MAIN_HAND, false))
         .addTickStep(var2, () -> sMogy9Rf9lD8m.interactItem(Hand.MAIN_HAND, var1))
         .addTickStep(var3, () -> swapHand(var0, Hand.MAIN_HAND, false, true));
   }

   public static void clickSlot(int var0, int var1, SlotActionType var2, boolean var3) {
      if (mc.player != null) {
         clickSlot(mc.player.currentScreenHandler.syncId, var0, var1, var2, var3, false);
      }
   }

   public static boolean isServerScreen() {
      return slots().toList().size() != 46;
   }

   public static Slot mainHandSlot() {
      if (mc.player == null) {
         return null;
      }

      List var0 = slots().toList();
      int var1 = var0.size();
      int var2 = var1 == 46 ? 10 : 9;
      int var3 = var1 - var2 + mc.player.getInventory().getSelectedSlot();
      return var3 >= 0 && var3 < var0.size() ? (Slot)var0.get(var3) : null;
   }

   public static void moveItem(Slot var0, int var1, boolean var2) {
      if (var0 != null) {
         moveItem(getMenuSlotId(var0), var1, var2, false);
      }
   }

   public static void switchTo(int var0) {
      if (mc.player != null && var0 >= 0 && var0 <= 8) {
         KZapcWnjSNNlJ.syncSelectedHotbarSlot(var0);
      }
   }

   public static Slot getSlot(Item var0, Comparator<Slot> var1, Predicate<Slot> var2) {
      return slots().filter(var1x -> var1x.getStack().getItem().equals(var0)).filter(var2).max(var1).orElse(null);
   }

   public static int findInventorySlot(Item var0) {
      if (mc.player == null) {
         return -1;
      }

      for (int var1 = 9; var1 < 36; var1++) {
         if (mc.player.getInventory().getStack(var1).isOf(var0)) {
            return var1;
         }
      }

      return -1;
   }

   public static void clickSlot(int var0, int var1, SlotActionType var2, boolean var3, boolean var4) {
      if (mc.player != null) {
         clickSlot(mc.player.currentScreenHandler.syncId, var0, var1, var2, var3, var4);
      }
   }

   public static void closeScreen(boolean var0) {
      if (mc.player != null) {
         if (var0) {
            if (mc.getNetworkHandler() != null) {
               mc.getNetworkHandler().sendPacket(new CloseHandledScreenC2SPacket(mc.player.currentScreenHandler.syncId));
            }
         } else {
            mc.player.closeHandledScreen();
         }
      }
   }

   public static String oQDBDSxlxxnT(String var0) {
      if (var0 == null) {
         return "Normal";
      }

      return switch (var0) {
         case "ФанТайм", "Фантайм" -> cAyujzNKropfjv.jwvbW7YkpjX42L(
            "QoFQzL8/agA2bYI="
         );
         case "СпукиТайм" -> "SpookyTime";
         case "ХолиВорлд" -> "HolyWorld";
         case "РиллиВорлд" -> "ReallyWorld";
         case "КопиТайм" -> "CopyTime";
         default -> var0;
      };
   }

   public static void moveItem(int var0, int var1, boolean var2) {
      clickSlot(var0, 0, SlotActionType.SWAP, false);
      clickSlot(var1, 0, SlotActionType.SWAP, false);
      clickSlot(var0, 0, SlotActionType.SWAP, false);
      if (var2) {
         updateSlots();
      }
   }

   public static void swap(int var0, int var1, boolean var2) {
      clickSlot(var0, var1, SlotActionType.SWAP, false);
      if (var2 && "FunTime".equals(CvECCGj6wkBx())) {
         updateSlots();
      }
   }

   public static void updateSlots() {
      if (mc.player != null && mc.interactionManager != null) {
         mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, 0, 0, SlotActionType.PICKUP_ALL, mc.player);
      }
   }

   public static void moveItem(Slot var0, int var1, boolean var2, boolean var3) {
      if (var0 != null) {
         moveItem(getMenuSlotId(var0), var1, var2, var3);
      }
   }

   public static int getMenuSlotId(Slot var0) {
      if (var0 != null && mc.player != null && mc.player.currentScreenHandler != null) {
         DefaultedList var1 = mc.player.currentScreenHandler.slots;

         for (int var2 = 0; var2 < var1.size(); var2++) {
            if (var1.get(var2) == var0) {
               return var2;
            }
         }

         return var0.id;
      } else {
         return -1;
      }
   }

   public static Slot getSlot(Predicate<Slot> var0) {
      return slots().filter(var0).findFirst().orElse(null);
   }

   public static int getHotbarSlotId(IntPredicate var0) {
      return IntStream.range(0, 9).filter(var0).findFirst().orElse(-1);
   }

   public static void clickSlot(Slot var0, int var1, SlotActionType var2, boolean var3) {
      if (var0 != null) {
         clickSlot(getMenuSlotId(var0), var1, var2, var3);
      }
   }

   public static String getMoveMode() {
      return CvECCGj6wkBx();
   }

   public static void swapAndUse(Slot var0) {
      swapAndUse(var0, null);
   }

   public static void clickSlot(int var0, int var1, int var2, SlotActionType var3, boolean var4, boolean var5) {
      Runnable var6 = () -> {
         if (mc.interactionManager != null && mc.player != null) {
            int var4x = mc.player.currentScreenHandler.syncId;
            if (var0 == var4x) {
               mc.interactionManager.clickSlot(var4x, var1, var2, var3, mc.player);
            }
         }
      };
      if (var5) {
         dnDbeO1iju1PmjV.addTask(var6);
      } else {
         var6.run();
      }
   }

   public static void moveItem(int var0, int var1, boolean var2, boolean var3) {
      if (var0 != var1 && var0 != -1) {
         int var4 = Math.toIntExact(slots().count()) - 10;
         if (var0 >= var4 && var4 == 36) {
            Runnable var5 = () -> clickSlot(var1, var0 - var4, SlotActionType.SWAP, false);
            if (var2) {
               dnDbeO1iju1PmjV.addTask(var5);
            } else {
               var5.run();
            }
         } else {
            if (var2) {
               dnDbeO1iju1PmjV.addTask(() -> moveItem(var0, var1, var3));
            } else {
               moveItem(var0, var1, var3);
            }
         }
      }
   }

   public static Slot slotByIndex(int var0) {
      if (mc.player == null) {
         return null;
      } else {
         return var0 >= 0 && var0 < mc.player.currentScreenHandler.slots.size() ? mc.player.currentScreenHandler.getSlot(var0) : null;
      }
   }

   public static Slot getSlot(Predicate<Slot> var0, Comparator<Slot> var1) {
      return slots().filter(var0).max(var1).orElse(null);
   }

   public static Slot getSlot(Item var0) {
      return getSlot(var0, var0x -> true);
   }

   public static int getInventoryCount(Item var0) {
      return mc.player == null
         ? 0
         : IntStream.range(0, mc.player.getInventory().size())
            .filter(var1 -> mc.player.getInventory().getStack(var1).getItem().equals(var0))
            .map(var0x -> mc.player.getInventory().getStack(var0x).getCount())
            .sum();
   }

   public static void swapAndUse(Item var0, boolean var1, AoE3L6jZfsNi4Co var2) {
      Slot var3 = getSlot(var0);
      if (var3 == null) {
         Bh6VZ2uTGrXY.brandmessage(var0.getName(var0.getDefaultStack()).getString() + " - не найден!");
      } else {
         Runnable var4 = () -> swapAndUse(var3, var2);
         if (var1) {
            dnDbeO1iju1PmjV.addTask(var4);
         } else {
            var4.run();
         }
      }
   }

   public static String getCleanName(Text var0) {
      if (var0 == null) {
         return "";
      }

      String var1 = var0.getString();
      return var1 == null ? "" : var1.replaceAll("(?i)§[0-9A-FK-OR]", "").toLowerCase();
   }

   public static void clickSlot(int var0, int var1, SlotActionType var2) {
      if (var0 != -1 && mc.interactionManager != null && mc.player != null) {
         mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, var0, var1, var2, mc.player);
      }
   }

   public static void swapSlots(int var0, int var1, boolean var2) {
      if (mc.interactionManager != null && mc.player != null) {
         Runnable var3 = () -> mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, var0, var1, SlotActionType.SWAP, mc.player);
         if (var2) {
            dnDbeO1iju1PmjV.addTask(var3);
         } else {
            var3.run();
         }
      }
   }
}
