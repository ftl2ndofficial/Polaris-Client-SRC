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


import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.ClientPlayerEntity;

@nGBvL
@SRt3sbY
public final class Yks7iYRiPT {
   public static float floatValue3;
   public static int intValue;
   public static float floatValue2;
   public static qeVXYDfkPpDf rotationControllerState2 = qeVXYDfkPpDf.IDLE;
   public static vDSkQZjtar rotation;
   public static float floatValue4;
   public static int intValue3;
   public static int intValue2;
   public static boolean flag;
   public static float floatValue;

   public Yks7iYRiPT() {
   }

   public static void hardReset() {
      if (fssYvRCOloU.active || fssYvRCOloU.captureMouse) {
         fssYvRCOloU.release();
      } else if (rotationControllerState2 != qeVXYDfkPpDf.IDLE) {
         fssYvRCOloU.active = fssYvRCOloU.flag;
      }

      rotationControllerState2 = qeVXYDfkPpDf.IDLE;
      rotation = null;
      intValue = 0;
      intValue2 = 0;
      intValue3 = 0;
      flag = false;
   }

   public static void applyToPlayer(vDSkQZjtar var0, boolean var1) {
      ClientPlayerEntity var2 = MinecraftClient.getInstance().player;
      if (var2 != null && var0 != null) {
         float var3 = var2.getYaw();
         float var4 = var2.getPitch();
         float var5 = MathHelper.wrapDegrees(var0.floatValue - var3);
         float var6 = var0.floatValue2 - var4;
         float var7 = floatValue > 0.0F ? floatValue : 45.0F;
         float var8 = floatValue2 > 0.0F ? floatValue2 : 45.0F;
         if (var1 && Math.hypot(var5, var6) < 3.0) {
            var7 = 180.0F;
            var8 = 180.0F;
         }

         float var9 = MathHelper.clamp(var5, -var7, var7);
         float var10 = MathHelper.clamp(var6, -var8, var8);
         float var11 = var3 + var9;
         float var12 = MathHelper.clamp(var4 + var10, -90.0F, 90.0F);
         var2.setYaw(var11);
         var2.setPitch(var12);
         var2.lastYaw = var11;
         var2.lastPitch = var12;
         var2.headYaw = var11;
         var2.lastHeadYaw = var11;
         var2.bodyYaw = var11;
         var2.lastBodyYaw = var11;
      }
   }

   public static boolean check() {
      return !rotationControllerState2.equals(qeVXYDfkPpDf.IDLE);
   }

   public static void tickApply() {
      if (rotationControllerState2 == qeVXYDfkPpDf.AIM && rotation != null) {
         applyToPlayer(rotation, true);
      } else if (rotationControllerState2 == qeVXYDfkPpDf.RESET) {
         ClientPlayerEntity var0 = MinecraftClient.getInstance().player;
         if (var0 == null) {
            clear();
            return;
         }

         vDSkQZjtar var1 = new vDSkQZjtar(fssYvRCOloU.floatValue, fssYvRCOloU.floatValue2);
         applyToPlayer(var1, true);
         float var2 = Math.abs(MathHelper.wrapDegrees(var0.getYaw() - fssYvRCOloU.floatValue));
         float var3 = Math.abs(var0.getPitch() - fssYvRCOloU.floatValue2);
         if (Math.hypot(var2, var3) < 1.0) {
            clear();
         }
      }
   }

   public static void invoke3(vDSkQZjtar var0, float var1, float var2, float var3, float var4, int var5, int var6, boolean var7) {
      rotation = var0;
      floatValue = Math.max(0.05F, var1);
      floatValue2 = Math.max(0.05F, var2);
      floatValue3 = var3;
      floatValue4 = var4;
      intValue = var5;
      intValue2 = var6;
      flag = var7;
      if (var0 != null) {
         fssYvRCOloU.active = false;
         if (rotationControllerState2 == qeVXYDfkPpDf.IDLE) {
            fssYvRCOloU.beginMouseCapture();
         }

         rotationControllerState2 = qeVXYDfkPpDf.AIM;
         applyToPlayer(var0, false);
      } else {
         clear();
      }
   }

   public static void clear() {
      if (rotationControllerState2 != qeVXYDfkPpDf.IDLE && fssYvRCOloU.active) {
         fssYvRCOloU.restorePlayerLook();
         fssYvRCOloU.active = fssYvRCOloU.flag;
      }

      rotationControllerState2 = qeVXYDfkPpDf.IDLE;
      rotation = null;
      intValue = 0;
      flag = false;
   }
}
