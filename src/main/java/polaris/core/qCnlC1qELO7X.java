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


import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

@nGBvL
@Ml5nP
@SRt3sbY
public final class qCnlC1qELO7X {
   public static final Matrix4f projection = new Matrix4f();
   public static Vec3d cameraPosition = Vec3d.ZERO;
   public static final Matrix4f view = new Matrix4f();

   public qCnlC1qELO7X() {
   }

   public static Vec3d cameraPosition() {
      return cameraPosition;
   }

   public static Matrix4f projection() {
      return new Matrix4f(projection);
   }

   public static void capture(Matrix4fc var0, Matrix4fc var1, Vec3d var2) {
      if (var0 != null) {
         projection.set(var0);
      }

      if (var1 != null) {
         view.set(var1);
      }

      cameraPosition = var2 == null ? Vec3d.ZERO : var2;
   }

   public static Matrix4f view() {
      return new Matrix4f(view);
   }
}
