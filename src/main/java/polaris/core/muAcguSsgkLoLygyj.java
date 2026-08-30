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

@dtp3NYrM8Z
@nGBvL
@VaQXV
@Ml5nP
public class muAcguSsgkLoLygyj {
   public static final muAcguSsgkLoLygyj DEFAULT = new muAcguSsgkLoLygyj(new QZBEEJwEjr(), true, true);
   public final int resetThreshold = 1;
   public final boolean freeCorrection;
   public final boolean moveCorrection;
   public final wFmxOAAtb8cJEPndeV angleSmooth;

   public muAcguSsgkLoLygyj(boolean var1, boolean var2) {
      this(new QZBEEJwEjr(), var1, var2);
   }

   public muAcguSsgkLoLygyj(wFmxOAAtb8cJEPndeV var1, boolean var2, boolean var3) {
      this.angleSmooth = var1;
      this.moveCorrection = var2;
      this.freeCorrection = var3;
   }

   public Rpm0VAQxLVn7 createRotationPlan(AoE3L6jZfsNi4Co var1, Vec3d var2, Entity var3, int var4) {
      return new Rpm0VAQxLVn7(var1, var2, var3, this.angleSmooth, var4, 1.0F, this.moveCorrection, this.freeCorrection);
   }
}
