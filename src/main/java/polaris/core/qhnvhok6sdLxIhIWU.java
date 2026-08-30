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


import org.joml.Matrix3x2f;

@esYAbDw
@nGBvL
@SRt3sbY
@Ml5nP
public class qhnvhok6sdLxIhIWU {
   public float m00;
   public float m01;
   public float m10;
   public float m11;
   public float m20;
   public float m21;

   public qhnvhok6sdLxIhIWU(float m00, float m01, float m10, float m11, float m20, float m21) {
      this.m00 = m00;
      this.m01 = m01;
      this.m10 = m10;
      this.m11 = m11;
      this.m20 = m20;
      this.m21 = m21;
   }
   public qhnvhok6sdLxIhIWU() {}

   public float m00() { return this.m00; }
   public float m01() { return this.m01; }
   public float m10() { return this.m10; }
   public float m11() { return this.m11; }
   public float m20() { return this.m20; }
   public float m21() { return this.m21; }

   public static qhnvhok6sdLxIhIWU of(Matrix3x2f var0) {
      return new qhnvhok6sdLxIhIWU(var0.m00(), var0.m01(), var0.m10(), var0.m11(), var0.m20(), var0.m21());
   }
}
