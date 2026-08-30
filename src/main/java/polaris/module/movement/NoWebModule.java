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


import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;

@Ml5nP
@VaQXV
public final class NoWebModule extends Module {
   private final KeybindSetting webMode = this.register(
      new KeybindSetting(
         "Mode",
         "Cobweb bypass mode.",
         "Grim",
         "Grim"
      )
   );

   public NoWebModule() {
      super("No Web", "Reduces cobweb slowdown.", Category.MOVEMENT);
   }

   @Override
   public void onTick(MinecraftClient var1) {
      if (var1.player != null && var1.world != null) {
         if (this.webMode.is("Grim") && sMogy9Rf9lD8m.isPlayerInBlock(Blocks.COBWEB)) {
            double[] var2 = qivZ0AmtpvWKgoI.calculateDirection(0.35);
            var1.player.addVelocity(var2[0], 0.0, var2[1]);
            var1.player
               .setVelocity(var2[0], var1.options.jumpKey.isPressed() ? 0.65 : (var1.options.sneakKey.isPressed() ? -0.65 : 0.0), var2[1]);
         }
      }
   }
}
