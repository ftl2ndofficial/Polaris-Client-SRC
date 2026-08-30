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


import net.minecraft.entity.LivingEntity;
import net.minecraft.client.MinecraftClient;

@nGBvL
@VaQXV
public final class RpucpMPARus {
   public final int entityId;
   public long expiresAt;
   public LivingEntity entity;
   public boolean triggered;

   public RpucpMPARus(LivingEntity var1) {
      this.entity = var1;
      this.entityId = var1.getId();
      this.expiresAt = System.currentTimeMillis() + 950L;
   }

   public void pOJcyZ9ZIF() {
      this.triggered = true;
      this.expiresAt = System.currentTimeMillis() + 300L;
   }

   public boolean OWVAiU7() {
      return System.currentTimeMillis() <= this.expiresAt;
   }

   public boolean Yszrxkv() {
      return yFxwtaAK(this.entity);
   }

   public boolean cyjDah9FgjBf(LivingEntity var1) {
      return var1.getId() == this.entityId;
   }

   public void ldpmxTAvn(LivingEntity var1) {
      if (!yFxwtaAK(this.entity)) {
         this.entity = var1;
         this.triggered = false;
         this.expiresAt = System.currentTimeMillis() + 950L;
      }
   }

   public static boolean yFxwtaAK(LivingEntity var0) {
      return var0 != null && (var0.getHealth() <= 0.0F || var0.isDead() || var0.deathTime > 0);
   }

   public boolean geXwTr0nWU(MinecraftClient var1) {
      if (yFxwtaAK(this.entity)) {
         return false;
      } else if (var1.world == null) {
         return true;
      } else {
         return this.entity.isRemoved() ? true : var1.world.getEntityById(this.entityId) == null;
      }
   }
}
