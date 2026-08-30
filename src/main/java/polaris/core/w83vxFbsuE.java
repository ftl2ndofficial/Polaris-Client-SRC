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

@nGBvL
@Ml5nP
public class w83vxFbsuE {
   public LivingEntity entity;
   public float distance;
   public float health;
   public int armor;
   public double fov;

   public w83vxFbsuE(LivingEntity entity, float distance, float health, int armor, double fov) {
      this.entity = entity;
      this.distance = distance;
      this.health = health;
      this.armor = armor;
      this.fov = fov;
   }
   public w83vxFbsuE() {}

   public LivingEntity entity() { return this.entity; }
   public float distance() { return this.distance; }
   public float health() { return this.health; }
   public int armor() { return this.armor; }
   public double fov() { return this.fov; }

}
