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


import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;

@VaQXV
@SRt3sbY
@Ml5nP
public final class FlyModule extends Module {
   private final KeybindSetting mode = this.register(
      new KeybindSetting(
         "Mode",
         "Flight mode.",
         "Vanilla",
         "Vanilla",
         "Dragon"
      )
   );
   private final StringSetting horizontal = this.register(
      new StringSetting("Horizontal", "Horizontal speed.", 1.0, 0.1, 5.0, 0.1)
   );
   private final StringSetting vertical = this.register(
      new StringSetting("Vertical", "Vertical speed.", 0.6, 0.1, 3.0, 0.1)
   );

   public FlyModule() {
      super("Fly", "Flight movement module.", Category.MOVEMENT);
   }

   @Override
   public void onTick(MinecraftClient var1) {
      if (var1.player != null) {
         if (!this.mode.is("Dragon") || var1.player.getAbilities().allowFlying && var1.player.getAbilities().flying
            )
          {
            double[] var2 = qivZ0AmtpvWKgoI.calculateDirection(this.horizontal.getValue());
            double var3 = 0.0;
            if (var1.options.jumpKey.isPressed()) {
               var3 += this.vertical.getValue();
            }

            if (var1.options.sneakKey.isPressed()) {
               var3 -= this.vertical.getValue();
            }

            if (!qivZ0AmtpvWKgoI.hasPlayerMovement()) {
               var2[0] = 0.0;
               var2[1] = 0.0;
            }

            var1.player.setVelocity(new Vec3d(var2[0], var3, var2[1]));
         }
      }
   }
}
