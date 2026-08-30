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


import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

@VaQXV
@Ml5nP
@dtp3NYrM8Z
@nGBvL
public final class OFww0FhIhm17IKBU {
   public OFww0FhIhm17IKBU() {
   }

   public static AoE3L6jZfsNi4Co calculateAngle(Vec3d var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      return var1 != null && var1.player != null ? fromVec3d(var0.subtract(var1.player.getEyePos())) : AoE3L6jZfsNi4Co.DEFAULT;
   }

   public static AoE3L6jZfsNi4Co fromVec3d(Vec3d var0) {
      return new AoE3L6jZfsNi4Co(
         (float)MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(var0.z, var0.x)) - 90.0),
         (float)MathHelper.wrapDegrees(Math.toDegrees(-Math.atan2(var0.y, Math.hypot(var0.x, var0.z))))
      );
   }

   public static AoE3L6jZfsNi4Co calculateDelta(AoE3L6jZfsNi4Co var0, AoE3L6jZfsNi4Co var1) {
      return new AoE3L6jZfsNi4Co(MathHelper.wrapDegrees(var1.getYaw() - var0.getYaw()), MathHelper.wrapDegrees(var1.getPitch() - var0.getPitch()));
   }

   public static AoE3L6jZfsNi4Co fromVec2f(Vec2f var0) {
      return new AoE3L6jZfsNi4Co(var0.y, var0.x);
   }

   public static double difference(AoE3L6jZfsNi4Co var0, AoE3L6jZfsNi4Co var1) {
      if (var0 != null && var1 != null) {
         AoE3L6jZfsNi4Co var2 = calculateDelta(var0, var1);
         return Math.hypot(var2.getYaw(), var2.getPitch());
      } else {
         return 0.0;
      }
   }

   public static AoE3L6jZfsNi4Co fromTo(Vec3d var0, Vec3d var1) {
      return fromVec3d(var1.subtract(var0));
   }

   public static AoE3L6jZfsNi4Co cameraAngle() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      return var0 != null && var0.player != null
         ? new AoE3L6jZfsNi4Co(var0.player.getYaw(), var0.player.getPitch())
         : AoE3L6jZfsNi4Co.DEFAULT;
   }
}
