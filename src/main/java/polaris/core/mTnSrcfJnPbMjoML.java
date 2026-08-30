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


import java.util.Locale;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.BlockState;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;

@SRt3sbY
public final class mTnSrcfJnPbMjoML extends Module {
   public final HoHb6zipGTKw sellWatch = new HoHb6zipGTKw();
   public final StringSetting payAmount;
   public final ModeSetting restart;
   public static final int SEARCH_RANGE = 6;
   public final GroupSetting payName;
   public static final int STOP_PACKETS_PER_TICK = 3;
   public BlockPos currentTarget;
   public static final double MILLIS_PER_MINUTE = 60000.0;
   public final StringSetting delay;
   public final ModeSetting autoPay;
   public final StringSetting restartDelay;
   public static final double SEARCH_RANGE_SQUARED = 36.0;
   public final HoHb6zipGTKw restartWatch;
   public final HoHb6zipGTKw payWatch = new HoHb6zipGTKw();
   public BlockPos breakingTarget;

   public mTnSrcfJnPbMjoML() {
      super("Auto Les", "Automates routines on /warp les.", Category.MISC);
      this.restartWatch = new HoHb6zipGTKw();
      this.autoPay = this.register(new ModeSetting("Auto Pay", "Send money.", false));
      this.payName = this.register(
         new GroupSetting("Name", "Pay target nickname.", "nick", 32)
      );
      this.payAmount = this.register(
         new StringSetting("Amount", "Pay amount.", 1000.0, 500.0, 25000.0, 100.0)
      );
      this.delay = this.register(
         new StringSetting("Delay", "Delay in seconds.", 20.0, 1.0, 60.0, 1.0)
      );
      this.restart = this.register(
         new ModeSetting("Restart", "Restart module by timer.", false)
      );
      this.restartDelay = this.register(
         new StringSetting(
            "Restart Time", "Restart delay in minutes.", 5.0, 1.0, 30.0, 1.0
         )
      );
      this.payName.visibleWhen(this.autoPay::getValue);
      this.payAmount.visibleWhen(this.autoPay::getValue);
      this.delay.visibleWhen(this.autoPay::getValue);
      this.restartDelay.visibleWhen(this.restart::getValue);
   }

   public BlockPos zgtBbOTPA(BlockPos var1, ClientWorld var2) {
      ClientPlayerEntity var3 = MinecraftClient.getInstance().player;
      if (var3 == null) {
         return null;
      }

      BlockPos var4 = null;
      double var5 = Double.MAX_VALUE;

      for (int var7 = -6; var7 <= 6; var7++) {
         for (int var8 = -6; var8 <= 6; var8++) {
            for (int var9 = -6; var9 <= 6; var9++) {
               BlockPos var10 = var1.add(var7, var8, var9);
               if (this.Bnfhxfn9H(var10, var2)) {
                  double var11 = var3.squaredDistanceTo(Vec3d.ofCenter(var10));
                  if (var11 < var5) {
                     var4 = var10;
                     var5 = var11;
                  }
               }
            }
         }
      }

      return var4;
   }

   @Override
   public void onTick(MinecraftClient var1) {
      if (!buxJI5KPIcLGo.isReallyWorld()) {
         this.setEnabled(false);
      } else {
         ClientPlayerEntity var2 = var1.player;
         ClientWorld var3 = var1.world;
         ClientPlayNetworkHandler var4 = var1.getNetworkHandler();
         if (var2 != null && var3 != null && var4 != null) {
            this.oXseBi2zpYfi();
            if (this.isEnabled()) {
               this.lcKcPL(var2);
               this.uRmep2tQSHhq(var2);
               this.JYGg9EVezVt(var2, var3, var4);
            }
         } else {
            this.Xzt83m0();
         }
      }
   }

   public boolean diDweSmKu(BlockState var1) {
      String var2 = var1.getBlock().getTranslationKey().toLowerCase(Locale.ROOT);
      return var2.contains("log") || var2.contains("wood") || var2.contains("stem") || var1.isIn(BlockTags.LOGS);
   }

   public void IUAfEyKPt() {
      this.de6P2arjh(true);
   }

   public boolean g4syp4MYrG(BlockPos var1) {
      ClientPlayerEntity var2 = MinecraftClient.getInstance().player;
      return var2 != null && var2.squaredDistanceTo(Vec3d.ofCenter(var1)) <= 36.0;
   }

   public void jj8LGWnGZ() {
      this.setEnabled(false);
      this.setEnabled(true);
   }

   public boolean W4DlJkEW1d1(BlockState var1, ClientWorld var2, BlockPos var3) {
      return !var1.isAir() && var1.getHardness(var2, var3) >= 0.0F;
   }

   public void de6P2arjh(boolean var1) {
      ClientPlayNetworkHandler var2 = MinecraftClient.getInstance().getNetworkHandler();
      if (var1 && this.breakingTarget != null && var2 != null) {
         this.IBX201yrHqd(var2, Action.ABORT_DESTROY_BLOCK, this.breakingTarget);
      }

      this.breakingTarget = null;
   }

   public void CTuSjVZr() {
      this.sellWatch.reset();
      this.payWatch.reset();
      this.restartWatch.reset();
   }

   public BlockPos oBUtJmz(BlockPos var1, ClientWorld var2) {
      return this.currentTarget != null && this.Bnfhxfn9H(this.currentTarget, var2) ? this.currentTarget : this.zgtBbOTPA(var1, var2);
   }

   @Override
   public void onEnable() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (buxJI5KPIcLGo.isReallyWorld() && var1.player != null && var1.world != null && var1.getNetworkHandler() != null) {
         this.CTuSjVZr();
         this.Xzt83m0();
      } else {
         this.setEnabled(false);
      }
   }

   @Override
   public void onDisable() {
      this.CTuSjVZr();
      this.Xzt83m0();
   }

   public void IBX201yrHqd(ClientPlayNetworkHandler var1, Action var2, BlockPos var3) {
      var1.sendPacket(new PlayerActionC2SPacket(var2, var3, Direction.UP));
   }

   public void uRmep2tQSHhq(ClientPlayerEntity var1) {
      if (this.autoPay.getValue()) {
         String var2 = this.payName.getValue() == null ? "" : this.payName.getValue().trim();
         if (!var2.isEmpty()) {
            if (this.payWatch.finished(this.delay.getValue() * 500.0 + 200.0)) {
               var1.networkHandler.sendChatCommand("pay " + var2 + " " + this.payAmount.getValue().intValue());
               this.payWatch.reset();
            }
         }
      }
   }

   public void lcKcPL(ClientPlayerEntity var1) {
      if (this.sellWatch.finished(70500.0)) {
         var1.networkHandler.sendChatCommand("sellwood");
         this.sellWatch.reset();
      }
   }

   public void Xzt83m0() {
      this.currentTarget = null;
      this.IUAfEyKPt();
   }

   public void oXseBi2zpYfi() {
      if (!this.restart.getValue()) {
         this.restartWatch.reset();
      } else {
         if (this.restartWatch.finished(this.restartDelay.getValue() * 60000.0)) {
            this.jj8LGWnGZ();
         }
      }
   }

   public void JYGg9EVezVt(ClientPlayerEntity var1, ClientWorld var2, ClientPlayNetworkHandler var3) {
      BlockPos var4 = this.oBUtJmz(var1.getBlockPos(), var2);
      if (var4 == null) {
         this.currentTarget = null;
         this.IUAfEyKPt();
      } else {
         if (!var4.equals(this.currentTarget)) {
            this.IUAfEyKPt();
            this.currentTarget = var4;
         }

         BlockPos var5 = this.currentTarget;
         if (var5 != null && this.Bnfhxfn9H(var5, var2)) {
            if (!var5.equals(this.breakingTarget)) {
               this.IBX201yrHqd(var3, Action.START_DESTROY_BLOCK, var5);
               this.breakingTarget = var5;
            }

            for (int var6 = 0; var6 < 3; var6++) {
               if (var2.getBlockState(var5).isAir()) {
                  this.currentTarget = null;
                  this.de6P2arjh(false);
                  return;
               }

               this.IBX201yrHqd(var3, Action.STOP_DESTROY_BLOCK, var5);
            }

            if (var2.getBlockState(var5).isAir()) {
               this.currentTarget = null;
               this.de6P2arjh(false);
            } else {
               var1.swingHand(Hand.MAIN_HAND);
            }
         } else {
            this.currentTarget = null;
            this.IUAfEyKPt();
         }
      }
   }

   public boolean Bnfhxfn9H(BlockPos var1, ClientWorld var2) {
      if (!this.g4syp4MYrG(var1)) {
         return false;
      }

      BlockState var3 = var2.getBlockState(var1);
      return this.diDweSmKu(var3) && this.W4DlJkEW1d1(var3, var2, var1);
   }
}
