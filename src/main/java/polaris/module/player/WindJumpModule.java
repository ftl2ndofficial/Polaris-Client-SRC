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
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;

@nGBvL
@esYAbDw
@dtp3NYrM8Z
@Ml5nP
public final class WindJumpModule extends Module {
   public static final long USE_TIMEOUT_MS = 750L;
   public int rotationTicks;
   public static final int ROTATION_WAIT_TICKS = 2;
   public static final float THROW_PITCH = 90.0F;
   public long lastThrowTime;
   public boolean lastBindDown;
   private final BindSetting keySetting = this.register(
      new BindSetting("Key", "Wind charge key.", BGQxgKlDWAZ9mTia.keyboard(-1))
   );
   public long useStartedAt;
   private gcUxeblG1O phase = gcUxeblG1O.IDLE;

   public WindJumpModule() {
      super("Wind Jump", "Wind charge jump helper.", Category.PLAYER);
   }

   public void bWn1LubEs() {
      this.phase = gcUxeblG1O.IDLE;
      this.rotationTicks = 0;
      this.useStartedAt = 0L;
   }

   public void iUQgQW() {
      RotationManager.INSTANCE.startReturning();
      this.bWn1LubEs();
   }

   public boolean isRunning() {
      return this.phase != gcUxeblG1O.IDLE;
   }

   @Override
   public void onTick(MinecraftClient var1) {
      if (var1.player != null && var1.world != null) {
         this.WRXdNfUZ(var1);
         if (this.phase != gcUxeblG1O.ROTATING) {
            if (this.phase == gcUxeblG1O.USING) {
               if (xAMMaal5bV.isSwapAndUseIdle() && dnDbeO1iju1PmjV.isIdle() && System.currentTimeMillis() - this.useStartedAt >= 50L) {
                  this.iUQgQW();
                  return;
               }

               if (System.currentTimeMillis() - this.useStartedAt > 750L) {
                  this.iUQgQW();
               }
            }
         } else {
            AoE3L6jZfsNi4Co var2 = new AoE3L6jZfsNi4Co(var1.player.getYaw(), 90.0F);
            RotationManager.INSTANCE.rotateTo(var2, 3, new muAcguSsgkLoLygyj(new QZBEEJwEjr(), true, true), DC4uNG7wp8kfVyE3.HIGH_IMPORTANCE_1, this);
            this.rotationTicks++;
            AoE3L6jZfsNi4Co var3 = RotationManager.INSTANCE.getRotation();
            boolean var4 = var3 != null && var3.getPitch() >= 80.0F;
            boolean var5 = this.rotationTicks >= 2;
            if (var4 && var5) {
               this.MhNeq1RQ(var1);
               this.phase = gcUxeblG1O.USING;
               this.useStartedAt = System.currentTimeMillis();
            } else {
               if (this.rotationTicks > 10) {
                  this.iUQgQW();
               }
            }
         }
      } else {
         this.bWn1LubEs();
      }
   }

   public void IugsMmXST(MinecraftClient var1) {
      if (System.currentTimeMillis() - this.lastThrowTime >= 100L) {
         boolean var2 = KZapcWnjSNNlJ.findItemInHotbar(Items.WIND_CHARGE) != -1;
         boolean var3 = KZapcWnjSNNlJ.findItemInInventory(Items.WIND_CHARGE) != -1;
         if (!var2 && !var3) {
            var1.player.sendMessage(Text.literal("Wind Charge not found"), false);
         } else {
            this.lastThrowTime = System.currentTimeMillis();
            this.phase = gcUxeblG1O.ROTATING;
            this.rotationTicks = 0;
            this.useStartedAt = 0L;
            RotationManager.INSTANCE.forcePacketRotation(1);
         }
      }
   }

   @Override
   public void onDisable() {
      RotationManager.INSTANCE.startReturning();
      this.bWn1LubEs();
      this.lastBindDown = false;
   }

   public void MhNeq1RQ(MinecraftClient var1) {
      AoE3L6jZfsNi4Co var2 = new AoE3L6jZfsNi4Co(var1.player.getYaw(), 90.0F);
      int var3 = KZapcWnjSNNlJ.findItemInHotbar(Items.WIND_CHARGE);
      if (var3 != -1) {
         xAMMaal5bV.useHotbarItem(var3, var1.player.getInventory().getSelectedSlot(), true);
      } else {
         xAMMaal5bV.swapAndUse(Items.WIND_CHARGE, true, var2);
      }
   }

   public void WRXdNfUZ(MinecraftClient var1) {
      if (var1.currentScreen == null && this.phase == gcUxeblG1O.IDLE && var1.getWindow() != null) {
         boolean var2 = this.keySetting.getValue().isDown(var1.getWindow().getHandle());
         if (var2 && !this.lastBindDown) {
            this.IugsMmXST(var1);
         }

         this.lastBindDown = var2;
      } else {
         this.lastBindDown = false;
      }
   }
}
