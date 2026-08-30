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


import net.minecraft.client.gui.DrawContext;
import org.joml.Matrix3x2f;

@dtp3NYrM8Z
@VaQXV
@Ml5nP
@esYAbDw
public final class UWRUdIr9TKXr {
   public DrawContext graphics;
   public Matrix3x2f pose;
   public float m21;
   public float m10;
   public float m11;
   public float scale;
   public float m00;
   public float m20;
   public float m01;

   public UWRUdIr9TKXr() {
   }

   public void aXASz2u(DrawContext var1, Matrix3x2f var2, float var3, Matrix3x2f var4) {
      this.graphics = var1;
      this.pose = var4;
      this.scale = var3;
      this.m00 = var2.m00();
      this.m01 = var2.m01();
      this.m10 = var2.m10();
      this.m11 = var2.m11();
      this.m20 = var2.m20();
      this.m21 = var2.m21();
   }

   public boolean XrqaRhU(DrawContext var1, Matrix3x2f var2, float var3) {
      return this.graphics == var1
         && this.pose != null
         && this.scale == var3
         && this.m00 == var2.m00()
         && this.m01 == var2.m01()
         && this.m10 == var2.m10()
         && this.m11 == var2.m11()
         && this.m20 == var2.m20()
         && this.m21 == var2.m21();
   }
}
