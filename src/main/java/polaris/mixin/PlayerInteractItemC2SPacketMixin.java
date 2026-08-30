package polaris.mixin;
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


import polaris.manager.RotationManager;
import net.minecraft.util.Hand;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerInteractItemC2SPacket.class)
public abstract class PlayerInteractItemC2SPacketMixin {
   @Mutable
   @Shadow
   @Final
   private float yaw;
   @Mutable
   @Shadow
   @Final
   private float pitch;

   @Inject(method = "<init>(Lnet/minecraft/util/Hand;IFF)V", at = @At("RETURN"), require = 0)
   private void cataclysm$modifyUseItemRotation(Hand hand, int sequence, float yaw, float pitch, CallbackInfo ci) {
      RotationManager controller = RotationManager.INSTANCE;
      if (controller.shouldApplyPacketRotation()) {
         this.yaw = controller.getPacketYaw();
         this.pitch = controller.getPacketPitch();
      }
   }
}
