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


import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;

@dtp3NYrM8Z
@SRt3sbY
@esYAbDw
@VaQXV
public class CriticalsModule extends Module {
   private final KeybindSetting mode = this.register(
      new KeybindSetting(
         "Mode",
         "Critical bypass mode.",
         "ReallyWorld",
         "ReallyWorld"
      )
   );
   public static CriticalsModule instance;

   public CriticalsModule() {
      super("Criticals", "Forces critical hits.", Category.COMBAT);
      instance = this;
   }

   @F2Bz9ynN4nZas
   @h18MEQrWdH8Bdum
   public void ORWsGN9Fnz(yWEoGzoRQFHKL5 var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null && var2.world != null && !var2.player.isTouchingWater() && this.mode.is("ReallyWorld")) {
         if (var2.world.getBlockState(var2.player.getBlockPos()).isOf(Blocks.COBWEB)) {
            if (!var2.player.isOnGround() && var2.player.fallDistance == 0.0) {
               var2.player.fallDistance = uCcFbpZJZ(1.0E-5F, 1.0E-4F);
               var2.player
                  .networkHandler
                  .sendPacket(
                     new Full(
                        var2.player.getX(),
                        var2.player.getY() - var2.player.fallDistance,
                        var2.player.getZ(),
                        RotationManager.INSTANCE.getPacketYaw(),
                        RotationManager.INSTANCE.getPacketPitch(),
                        false,
                        false
                     )
                  );
            }
         }
      }
   }

   public static float uCcFbpZJZ(float var0, float var1) {
      return (float)ThreadLocalRandom.current().nextDouble(var0, var1);
   }

   public static CriticalsModule getInstance() {
      return instance;
   }
}
