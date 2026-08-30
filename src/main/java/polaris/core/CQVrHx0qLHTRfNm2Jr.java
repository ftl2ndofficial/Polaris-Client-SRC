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

@nGBvL
@SRt3sbY
public final class CQVrHx0qLHTRfNm2Jr {
   public CQVrHx0qLHTRfNm2Jr() {
   }

   public static Vec3d celestialPoint(Entity var0) {
      return m6GHiKl7dwD.closest(var0);
   }

   public static Vec3d expensiveUpgradePoint(Entity var0) {
      return m6GHiKl7dwD.hitbox(var0, 1.0F, 1.0F, 1.0F, 4.0F);
   }

   public static Vec3d randomPoint(Entity var0) {
      return m6GHiKl7dwD.custom(var0, 75, 1000.0F);
   }

   public static Vec3d expensivePoint(Entity var0) {
      return m6GHiKl7dwD.brain(var0, 2.0F, 3.0F);
   }

   public static Vec3d mincedPoint(Entity var0) {
      return m6GHiKl7dwD.getBestPoint(MinecraftClient.getInstance().player.getEyePos(), var0);
   }
}
