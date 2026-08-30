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


import java.util.Optional;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

@nGBvL
@esYAbDw
@dtp3NYrM8Z
@VaQXV
public final class hOJcTUNamDESUIG {
   public hOJcTUNamDESUIG() {
   }

   public static MinecraftClient EbOikSgf() {
      return MinecraftClient.getInstance();
   }

   public static Vec3d resolve4(float var0, float var1) {
      float var2 = -var1 * (float) (Math.PI / 180.0) - (float) Math.PI;
      float var3 = -var0 * (float) (Math.PI / 180.0);
      float var4 = MathHelper.cos(var2);
      float var5 = MathHelper.sin(var2);
      float var6 = -MathHelper.cos(var3);
      float var7 = MathHelper.sin(var3);
      return new Vec3d(var5 * var6, var7, var4 * var6);
   }

   public static HitResult resolve5(Vec3d var0, Vec3d var1, ShapeType var2, FluidHandling var3) {
      return EbOikSgf().world.raycast(new RaycastContext(var0, var1, var2, var3, EbOikSgf().player));
   }

   public static boolean check4(float var0, float var1, double var2, Entity var4, boolean var5) {
      if (EbOikSgf().player != null && EbOikSgf().world != null && var4 != null) {
         Vec3d var6 = EbOikSgf().player.getEyePos();
         Vec3d var7 = resolve4(var0, var1);
         Vec3d var8 = var6.add(var7.multiply(var2));
         Box var9 = var4.getBoundingBox().expand(var4.getTargetingMargin());
         Optional var10 = var9.raycast(var6, var8);
         if (var9.contains(var6)) {
            return true;
         }

         if (var10.isEmpty()) {
            return false;
         }

         if (var5) {
            return true;
         }

         HitResult var11 = resolve5(var6, var8, ShapeType.COLLIDER, FluidHandling.NONE);
         return var11.getType() == net.minecraft.util.hit.HitResult.Type.MISS || ((Vec3d)var10.get()).squaredDistanceTo(var6) < var11.getPos().squaredDistanceTo(var6);
      } else {
         return false;
      }
   }
}
