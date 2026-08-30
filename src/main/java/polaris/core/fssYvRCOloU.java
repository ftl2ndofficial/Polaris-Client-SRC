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

@SRt3sbY
public final class fssYvRCOloU {
   public static boolean flag;
   public static float floatValue;
   public static boolean active;
   public static boolean captureMouse;
   public static float floatValue2;

   public fssYvRCOloU() {
   }

   public static void syncFromPlayer() {
      ClientPlayerEntity var0 = MinecraftClient.getInstance().player;
      if (var0 != null) {
         floatValue = var0.getYaw();
         floatValue2 = var0.getPitch();
      }
   }

   public static void beginMouseCapture() {
      if (!captureMouse && !active) {
         syncFromPlayer();
         captureMouse = true;
      }
   }

   public static void applyMouseDelta(double var0, double var2) {
      floatValue += (float)var0 * 0.15F;
      floatValue2 = MathHelper.clamp(floatValue2 + (float)var2 * 0.15F, -90.0F, 90.0F);
   }

   public static boolean tracksMouse() {
      return active || captureMouse;
   }

   public static void enableCameraDetach() {
      if (!active) {
         syncFromPlayer();
         active = true;
      }

      captureMouse = false;
   }

   public static boolean redirectsMouse() {
      return active;
   }

   public static void release() {
      if (active || captureMouse) {
         restorePlayerLook();
      }

      active = flag;
      captureMouse = false;
   }

   public static void restorePlayerLook() {
      ClientPlayerEntity var0 = MinecraftClient.getInstance().player;
      if (var0 != null) {
         var0.setYaw(floatValue);
         var0.setPitch(floatValue2);
         var0.lastYaw = floatValue;
         var0.lastPitch = floatValue2;
         var0.headYaw = floatValue;
         var0.lastHeadYaw = floatValue;
         var0.bodyYaw = floatValue;
         var0.lastBodyYaw = floatValue;
      }
   }
}
