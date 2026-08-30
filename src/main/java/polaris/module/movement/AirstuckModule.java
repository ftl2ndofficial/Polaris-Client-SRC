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


import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.client.MinecraftClient;

@VaQXV
@Ml5nP
@dtp3NYrM8Z
public class AirstuckModule extends Module {
   public static final double RELEASE_FALL_VELOCITY = -0.0784;
   public Vec3d stuckPosition;

   public AirstuckModule() {
      super("AirStuck", "Air Stuck", Category.MOVEMENT);
   }

   @F2Bz9ynN4nZas
   public void ph6wfdc(DgEtuYpTZlq var1) {
      var1.inputNone();
   }

   @F2Bz9ynN4nZas
   public void NXEpJc(YTg1JxEMt7 var1) {
      if (var1.isSend() && var1.getPacket() instanceof PlayerMoveC2SPacket) {
         var1.setCancelled(true);
      }
   }

   public double Aw77ksrmZ6wI(double var1) {
      Box var3 = mc.player.getBoundingBox().offset(0.0, var1, 0.0);
      return mc.world.isSpaceEmpty(mc.player, var3) ? var1 : 0.0;
   }

   @Override
   public void onEnable() {
      this.YfyyWy4();
      this.WqimV4NcuJJ();
   }

   public void YfyyWy4() {
      if (mc.player != null) {
         this.stuckPosition = mc.player.getEntityPos();
      }
   }

   @Override
   public void onDisable() {
      this.dbBXmTY();
      this.stuckPosition = null;
   }

   @Override
   public void onTick(MinecraftClient var1) {
      this.WqimV4NcuJJ();
   }

   public void WqimV4NcuJJ() {
      if (mc.player != null && mc.world != null) {
         if (this.stuckPosition == null) {
            this.YfyyWy4();
         }

         mc.player.setVelocity(Vec3d.ZERO);
         mc.player.setPosition(this.stuckPosition.x, this.stuckPosition.y, this.stuckPosition.z);
         mc.player.setSprinting(false);
         mc.player.fallDistance = 0.0;
      } else {
         this.stuckPosition = null;
      }
   }

   public void dbBXmTY() {
      if (mc.player != null && mc.world != null) {
         double var1 = Math.min(mc.player.getVelocity().y, -0.0784);
         double var3 = this.Aw77ksrmZ6wI(var1);
         if (var3 != 0.0) {
            mc.player.setPosition(mc.player.getX(), mc.player.getY() + var3, mc.player.getZ());
         }

         mc.player.setVelocity(0.0, var1, 0.0);
         mc.player.setSprinting(false);
      }
   }

   @F2Bz9ynN4nZas
   public void WIzuYj(jT0LFfLajVSCd var1) {
      if (var1.isPre()) {
         this.WqimV4NcuJJ();
         var1.setMotion(Vec3d.ZERO);
         var1.setCancelled(true);
      }
   }

   @F2Bz9ynN4nZas
   public void SNMSKr5dR1HK(FKPigiXjLUwOf0 var1) {
      this.WqimV4NcuJJ();
   }
}
