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


import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

@esYAbDw
@SRt3sbY
@nGBvL
public final class oDsz1q3BbXiSNUm {
   public oDsz1q3BbXiSNUm() {
   }

   public static Vec3d hitbox(Entity var0, float var1, float var2, float var3, float var4) {
      MinecraftClient var5 = MinecraftClient.getInstance();
      double var6 = var0.getWidth() / var4;
      double var8 = MathHelper.clamp(var0.getEyeY() - var0.getY(), 0.0, var0.getHeight());
      double var10 = MathHelper.clamp(var5.player.getX() - var0.getX(), -var6, var6);
      double var12 = MathHelper.clamp(var5.player.getZ() - var0.getZ(), -var6, var6);
      return new Vec3d(var0.getX() + var10 / var1, var0.getY() + var8 / var2, var0.getZ() + var12 / var3);
   }
}
