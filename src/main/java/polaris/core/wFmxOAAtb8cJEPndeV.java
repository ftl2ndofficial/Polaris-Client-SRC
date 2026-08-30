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

@SRt3sbY
public abstract class wFmxOAAtb8cJEPndeV {
   public final String name;

   public wFmxOAAtb8cJEPndeV(String var1) {
      this.name = var1;
   }

   public AoE3L6jZfsNi4Co limitAngleChange(AoE3L6jZfsNi4Co var1, AoE3L6jZfsNi4Co var2) {
      return this.limitAngleChange(var1, var2, null, null);
   }

   public AoE3L6jZfsNi4Co limitAngleChange(AoE3L6jZfsNi4Co var1, AoE3L6jZfsNi4Co var2, Vec3d var3) {
      return this.limitAngleChange(var1, var2, var3, null);
   }

   public String getName() {
      return this.name;
   }

   public abstract Vec3d randomValue();

   public abstract AoE3L6jZfsNi4Co limitAngleChange(AoE3L6jZfsNi4Co var1, AoE3L6jZfsNi4Co var2, Vec3d var3, Entity var4);
}
