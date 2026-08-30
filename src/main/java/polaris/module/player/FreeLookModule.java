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


import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

@dtp3NYrM8Z
@Ml5nP
@nGBvL
public final class FreeLookModule extends Module {
   public static final BindSetting FREE_LOOK_BIND = new BindSetting(
      "Free Look", "Free look key.", BGQxgKlDWAZ9mTia.keyboard(342)
   );
   public static FreeLookModule instance;
   public AoE3L6jZfsNi4Co angle;

   public FreeLookModule() {
      super(
         "Free Look",
         "Free camera look while holding bind.",
         Category.PLAYER
      );
      instance = this;
      this.register(FREE_LOOK_BIND);
   }

   @F2Bz9ynN4nZas
   public void tsIQNEKMTRG(bpfUFhlWM1Nd3lXDWl var1) {
      if (this.unIYBDtlw(MinecraftClient.getInstance()) && this.angle != null) {
         var1.setAngle(this.angle);
         var1.setCancelled(true);
      }
   }

   @Override
   public void onDisable() {
      this.mJNELc6xTb3();
   }

   public boolean unIYBDtlw(MinecraftClient var1) {
      return var1 != null && var1.currentScreen == null && var1.getWindow() != null && FREE_LOOK_BIND.getValue().isDown(var1.getWindow().getHandle());
   }

   public void mJNELc6xTb3() {
      this.angle = null;
   }

   @Override
   public void onTick(MinecraftClient var1) {
      if (this.unIYBDtlw(var1)) {
         this.oxqfwNC(var1);
      } else if (this.angle != null) {
         this.mJNELc6xTb3();
      }
   }

   public static AoE3L6jZfsNi4Co getActiveAngle() {
      FreeLookModule var0 = instance;
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var0 != null && var0.isEnabled() && var0.unIYBDtlw(var1)) {
         var0.oxqfwNC(var1);
         return var0.angle;
      } else {
         return null;
      }
   }

   @F2Bz9ynN4nZas
   public void tyfXgBA(bMJaKQqgfVGKKVKQK var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (!this.unIYBDtlw(var2)) {
         this.angle = null;
      } else {
         if (this.angle == null) {
            this.angle = OFww0FhIhm17IKBU.cameraAngle();
         }

         this.angle.setYaw(this.angle.getYaw() + var1.getCursorDeltaX() * 0.15F);
         this.angle.setPitch(MathHelper.clamp(this.angle.getPitch() + var1.getCursorDeltaY() * 0.15F, -90.0F, 90.0F));
         var1.setCancelled(true);
      }
   }

   public void oxqfwNC(MinecraftClient var1) {
      if (this.angle == null) {
         this.angle = OFww0FhIhm17IKBU.cameraAngle();
      }
   }
}
