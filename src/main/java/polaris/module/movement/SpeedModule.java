package polaris.module.movement;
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
import net.minecraft.util.Hand;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;

@esYAbDw
@SRt3sbY
@Ml5nP
public final class SpeedModule extends Module {
   public final StringSetting speed;
   public long boostUntilMs;
   public final KeybindSetting elytraType;
   private final KeybindSetting mode = this.register(
      new KeybindSetting(
         "Mode",
         "Speed mode.",
         "Grim",
         "Vanilla",
         "Grim",
         "FunTime",
         "FunTime Элитра",
         "HolyWorld"
      )
   );

   public SpeedModule() {
      super("Speed", "Changes player movement speed.", Category.MOVEMENT);
      this.speed = this.register(
         new StringSetting("Speed", "Vanilla speed.", 1.5, 1.0, 5.0, 0.1)
      );
      this.elytraType = this.register(
         new KeybindSetting(
            "Elytra Type",
            "Which elytra the FunTime Elytra mode uses.",
            "Сломанная",
            "Сломанная",
            "Целая"
         )
      );
      this.boostUntilMs = 0L;
      this.speed.visibleWhen(() -> this.mode.is("Vanilla"));
      this.elytraType.visibleWhen(() -> this.mode.is("FunTime Элитра"));
   }

   public int CFvrNCJu(boolean var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player == null) {
         return -1;
      }

      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var4 = var2.player.getInventory().getStack(var3);
         if (var4.getItem() == Items.ELYTRA) {
            boolean var5 = var4.getMaxDamage() > 0 && var4.getDamage() >= var4.getMaxDamage() - 1;
            if (var1 ? !var5 : var5) {
               return var3;
            }
         }
      }

      return -1;
   }

   public boolean isFunTimeElytraMode() {
      return this.mode.is("FunTime Элитра");
   }

   public void KysohrT4(MinecraftClient var1) {
      int var2 = 0;

      for (Entity var4 : var1.world.getEntities()) {
         if (this.pHXBy2VwVO2(var1, var4) && var1.player.getBoundingBox().expand(0.5).intersects(var4.getBoundingBox())) {
            var2++;
         }
      }

      double[] var5 = qivZ0AmtpvWKgoI.forward(0.07 * var2);
      var1.player.addVelocity(var5[0], 0.0, var5[1]);
   }

   public boolean pHXBy2VwVO2(MinecraftClient var1, Entity var2) {
      return var2 != null && var2 != var1.player && !(var2 instanceof ArmorStandEntity)
         ? var2 instanceof LivingEntity || var2.getType().toString().toLowerCase(Locale.ROOT).contains("boat")
         : false;
   }

   @F2Bz9ynN4nZas
   public void qwrdp69luyC(jT0LFfLajVSCd var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var1.isPre() && var2.player != null && var2.world != null && qivZ0AmtpvWKgoI.hasPlayerMovement()) {
         if (this.mode.is("FunTime")) {
            this.J9LrzUWTAhmH(var2);
         } else if (this.mode.is("FunTime Элитра")) {
            this.FV7jvSFQviX2(var2);
         } else if (this.mode.is("Grim")) {
            this.KysohrT4(var2);
         } else if (this.mode.is("HolyWorld")) {
            this.T6ndKl(var2);
         }
      }
   }

   @F2Bz9ynN4nZas
   public void IAWFuHAB(TickEvent var1) {
      if (this.mode.is("Vanilla")) {
         qivZ0AmtpvWKgoI.setVelocity(this.speed.getValue() / 3.0);
      }

      if (this.boostUntilMs > 0L && System.currentTimeMillis() >= this.boostUntilMs) {
         this.boostUntilMs = 0L;
         this.setEnabled(false);
      }
   }

   public void T6ndKl(MinecraftClient var1) {
      int var2 = 0;

      for (Entity var4 : var1.world.getEntities()) {
         if (this.pHXBy2VwVO2(var1, var4) && var1.player.getBoundingBox().expand(0.35F).intersects(var4.getBoundingBox())) {
            var2++;
         }
      }

      double[] var5 = qivZ0AmtpvWKgoI.forward(0.0205 * var2);
      var1.player.addVelocity(var5[0], 0.0, var5[1]);
   }

   public void J9LrzUWTAhmH(MinecraftClient var1) {
      if (!var1.player.isSwimming()
         && !var1.player.isGliding()
         && !var1.player.isSneaking()
         && var1.player.getBoundingBox().getLengthY() < 1.5) {
         qivZ0AmtpvWKgoI.setVelocity(var1.player.hasStatusEffect(StatusEffects.SPEED) ? 0.32F : 0.28F);
      }
   }

   @Override
   public void onDisable() {
      this.boostUntilMs = 0L;
      Yks7iYRiPT.hardReset();
   }

   public void FV7jvSFQviX2(MinecraftClient var1) {
      if (this.boostUntilMs > 0L) {
         Yks7iYRiPT.invoke3(new vDSkQZjtar(fssYvRCOloU.floatValue, 70.0F), 360.0F, 360.0F, 360.0F, 360.0F, 0, 1000, false);
         fssYvRCOloU.active = true;
      } else if (var1.player.isGliding()) {
         this.setEnabled(false);
      } else {
         boolean var2 = this.elytraType.is("Целая");
         boolean var3 = var2 && KZapcWnjSNNlJ.isElytraEquipped() && KZapcWnjSNNlJ.isElytraUsable();
         int var4 = var3 ? -1 : this.CFvrNCJu(var2);
         if (var4 == -1 && !var3) {
            Bh6VZ2uTGrXY.brandmessage(
               "Для использования данного режима Speed вам нужна "
                  + (var2 ? "ЦЕЛАЯ" : "ПОЛОМАННАЯ")
                  + " элитра в хотбаре!"
            );
            this.setEnabled(false);
         } else {
            int var5 = var1.player.getInventory().getSelectedSlot();

            try {
               if (!var3) {
                  KZapcWnjSNNlJ.sendHeldItemChange(var4);
                  KZapcWnjSNNlJ.sendUsePacket(Hand.MAIN_HAND, var1.player.getYaw(), 70.0F);
                  KZapcWnjSNNlJ.sendUsePacket(Hand.MAIN_HAND, var1.player.getYaw(), 70.0F);
               }

               if (var1.getNetworkHandler() != null) {
                  var1.getNetworkHandler().sendPacket(new ClientCommandC2SPacket(var1.player, Mode.START_FALL_FLYING));
               }

               Yks7iYRiPT.invoke3(new vDSkQZjtar(fssYvRCOloU.floatValue, 70.0F), 360.0F, 360.0F, 360.0F, 360.0F, 0, 1000, false);
               fssYvRCOloU.active = true;
               this.boostUntilMs = System.currentTimeMillis() + 1000L;
            } finally {
               if (!var3) {
                  KZapcWnjSNNlJ.sendHeldItemChange(var5);
               }
            }
         }
      }
   }
}
