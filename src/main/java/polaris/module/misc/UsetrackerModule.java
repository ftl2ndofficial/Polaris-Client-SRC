package polaris.module.misc;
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


import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.UUID;
import net.minecraft.util.Formatting;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.PotionEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.consume.UseAction;
import net.minecraft.util.math.Box;
import net.minecraft.text.Text;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;

@Ml5nP
@SRt3sbY
public final class UsetrackerModule extends Module {
   private final Map<UUID, ItemStack> activeUseItem;
   private final Map<Integer, BhFJXJTPSNzKAb56z> trackedPotions;
   public final ModeSetting trackPotions;
   private final ModeSetting trackTotem = this.register(
      new ModeSetting(
         "Снос тотема",
         "Трекать снос тотема у игроков.",
         true
      )
   );
   private final Map<UUID, Integer> useStartTick;
   public final StringSetting radius;
   public final ModeSetting trackConsume;

   public UsetrackerModule() {
      super(
         "UseTracker",
         "Tracks player totems, potions and consumed items.",
         Category.MISC
      );
      this.trackPotions = this.register(
         new ModeSetting(
            "Полученные зелья",
            "Трекать попадания брошенных зелий.",
            true
         )
      );
      this.trackConsume = this.register(
         new ModeSetting(
            "Съеденный предмет",
            "Трекать еду и выпитые предметы игроков.",
            true
         )
      );
      this.radius = this.register(
         new StringSetting(
            "Радиус зелий",
            "Радиус отслеживания брошенных зелий.",
            100.0,
            10.0,
            100.0,
            1.0
         )
      );
      this.trackedPotions = new HashMap<>();
      this.activeUseItem = new HashMap<>();
      this.useStartTick = new HashMap<>();
      this.radius.setVisible(false);
   }

   public void xi86zoo(MinecraftClient var1) {
      for (PlayerEntity var3 : var1.world.getPlayers()) {
         if (!var3.getUuid().equals(var1.player.getUuid())) {
            UUID var4 = var3.getUuid();
            if (var3.isUsingItem()) {
               this.activeUseItem.computeIfAbsent(var4, var1x -> var3.getActiveItem().copy());
               this.useStartTick.putIfAbsent(var4, var3.age);
            } else {
               ItemStack var5 = this.activeUseItem.remove(var4);
               Integer var6 = this.useStartTick.remove(var4);
               if (var5 != null && !var5.isEmpty() && var6 != null && var3.age - var6 >= 31) {
                  UseAction var7 = var5.getUseAction();

                  String var8 = switch (var7) {
                     case DRINK -> "выпил";
                     case EAT -> "съел";
                     default -> null;
                  };
                  if (var8 != null) {
                     String var9 = f1MjeGBo(var5.getName().getString());
                     this.y33FJvmyDr(
                        Formatting.WHITE + var3.getName().getString() + Formatting.GRAY + " " + var8 + " " + Formatting.WHITE + var9
                     );
                  }
               }
            }
         }
      }
   }

   @F2Bz9ynN4nZas
   public void OQImLsMoT(YTg1JxEMt7 var1) {
      if (var1.isReceive() && mc.world != null && mc.player != null) {
         if (this.trackTotem.getValue() && var1.getPacket() instanceof EntityStatusS2CPacket var2 && var2.getStatus() == 35) {
            if (var2.getEntity(mc.world) instanceof PlayerEntity var4 && !var4.getUuid().equals(mc.player.getUuid())) {
               ItemStack var5 = var4.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)
                  ? var4.getOffHandStack()
                  : (var4.getMainHandStack().isOf(Items.TOTEM_OF_UNDYING) ? var4.getMainHandStack() : var4.getOffHandStack());
               Object var6 = var5.isEmpty()
                  ? Text.literal("Тотем бессмертия")
                  : var5.getName();
               boolean var7 = var4.getOffHandStack().hasEnchantments() || var4.getMainHandStack().hasEnchantments();
               MutableText var8 = Text.literal(
                     var7
                        ? "зачарованный"
                        : "незачарованный"
                  )
                  .formatted(var7 ? Formatting.GREEN : Formatting.RED);
               this.BiR7FtBsAYm(
                  Text.empty()
                     .append(Text.literal(var4.getName().getString()).formatted(Formatting.WHITE))
                     .append(Text.literal(" потерял ").formatted(Formatting.GRAY))
                     .append((Text)var6)
                     .append(Text.literal(" (").formatted(Formatting.GRAY))
                     .append(var8)
                     .append(Text.literal(")").formatted(Formatting.GRAY))
               );
            }
         }
      }
   }

   public void y33FJvmyDr(String var1) {
      if (mc.player != null) {
         this.BiR7FtBsAYm(RZnnXw(var1));
      }
   }

   public static String f1MjeGBo(String var0) {
      String var1 = Formatting.strip(var0);
      return var1 == null ? var0 : var1;
   }

   @Override
   public void onTick(MinecraftClient var1) {
      if (var1.player != null && var1.world != null) {
         if (this.trackConsume.getValue()) {
            this.xi86zoo(var1);
         }

         if (this.trackPotions.getValue()) {
            this.LWFL4h92(var1);
         }
      }
   }

   public void LWFL4h92(MinecraftClient var1) {
      HashSet var2 = new HashSet();
      float var3 = this.radius.getFloat();

      for (Entity var5 : var1.world.getEntities()) {
         if (var5 instanceof PotionEntity var6 && !(var1.player.distanceTo(var6) > var3)) {
            int var7 = var6.getId();
            var2.add(var7);
            BhFJXJTPSNzKAb56z var8 = this.trackedPotions.get(var7);
            if (var8 == null) {
               this.trackedPotions
                  .put(var7, new BhFJXJTPSNzKAb56z(var6.getStack().copy(), var6.getX(), var6.getY(), var6.getZ()));
            } else {
               var8.lastX = var6.getX();
               var8.lastY = var6.getY();
               var8.lastZ = var6.getZ();
            }
         }
      }

      HashSet var9 = new HashSet<>(this.trackedPotions.keySet());
      var9.removeAll(var2);

      for (int var11 : (java.util.List<Integer>)(java.util.List<?>)var9) {
         BhFJXJTPSNzKAb56z var12 = this.trackedPotions.remove(var11);
         if (var12 != null) {
            this.RH5RBYfy(var1, var12);
         }
      }
   }

   public void RH5RBYfy(MinecraftClient var1, BhFJXJTPSNzKAb56z var2) {
      Box var3 = new Box(var2.lastX - 4.0, var2.lastY - 2.0, var2.lastZ - 4.0, var2.lastX + 4.0, var2.lastY + 2.0, var2.lastZ + 4.0);

      for (LivingEntity var5 : var1.world.getEntitiesByClass(LivingEntity.class, var3, var0 -> true)) {
         if (var5 instanceof PlayerEntity var6) {
            double var7 = var6.getX() - var2.lastX;
            double var9 = var6.getZ() - var2.lastZ;
            double var11 = Math.sqrt(var7 * var7 + var9 * var9);
            if (!(var11 > 4.0)) {
               double var13 = Math.max(0.0, 1.0 - var11 / 4.0) * 100.0;
               Formatting var15 = var13 >= 65.0 ? Formatting.GREEN : (var13 >= 35.0 ? Formatting.YELLOW : Formatting.RED);
               this.BiR7FtBsAYm(
                  Text.empty()
                     .append(Text.literal(var6.getName().getString()).formatted(Formatting.WHITE))
                     .append(Text.literal(" получил ").formatted(Formatting.GRAY))
                     .append(var2.stack.getName())
                     .append(Text.literal(" (").formatted(Formatting.GRAY))
                     .append(Text.literal(String.format("%.0f%%", var13)).formatted(var15))
                     .append(Text.literal(")").formatted(Formatting.GRAY))
               );
            }
         }
      }
   }

   @Override
   public void onDisable() {
      this.trackedPotions.clear();
      this.activeUseItem.clear();
      this.useStartTick.clear();
   }

   public static MutableText RZnnXw(String var0) {
      MutableText var1 = Text.empty();
      Formatting var2 = null;
      boolean var3 = false;
      StringBuilder var4 = new StringBuilder();

      for (int var5 = 0; var5 < var0.length(); var5++) {
         char var6 = var0.charAt(var5);
         if (var6 == 167 && var5 + 1 < var0.length()) {
            cUIkUggsf(var1, var4, var2, var3);
            var4.setLength(0);
            Formatting var7 = Formatting.byCode(var0.charAt(++var5));
            if (var7 != null) {
               if (var7 == Formatting.BOLD) {
                  var3 = true;
               } else if (var7 == Formatting.RESET) {
                  var2 = null;
                  var3 = false;
               } else if (var7.isColor()) {
                  var2 = var7;
               }
            }
         } else {
            var4.append(var6);
         }
      }

      cUIkUggsf(var1, var4, var2, var3);
      return var1;
   }

   public static void cUIkUggsf(MutableText var0, StringBuilder var1, Formatting var2, boolean var3) {
      if (!var1.isEmpty()) {
         MutableText var4 = Text.literal(var1.toString());
         if (var2 != null) {
            var4.formatted(var2);
         }

         if (var3) {
            var4.formatted(Formatting.BOLD);
         }

         var0.append(var4);
      }
   }

   public void BiR7FtBsAYm(Text var1) {
      if (mc.player != null) {
         MutableText var2 = Text.empty()
            .append(
               Text.literal("Polaris").styled(var0 -> var0.withBold(true).withColor(8385279))
            )
            .append(Text.literal(" В» ").formatted(Formatting.DARK_GRAY))
            .append(var1);
         mc.player.sendMessage(var2, false);
      }
   }
}
