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


import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;

@esYAbDw
@nGBvL
@SRt3sbY
public class uU0G6GQ7pKQ {
   public static void moveToPivot(yeEMwKTIEPkuLJG var0, MatrixStack var1) {
      var1.translate(var0.pivot.getX() / 16.0F, var0.pivot.getY() / 16.0F, var0.pivot.getZ() / 16.0F);
   }

   public static void moveBackFromPivot(uZIUVyHzmA var0, MatrixStack var1) {
      var1.translate(-var0.getPivotX() / 16.0F, -var0.getPivotY() / 16.0F, -var0.getPivotZ() / 16.0F);
   }

   public static void scale(uZIUVyHzmA var0, MatrixStack var1) {
      if (var0.getScaleX() != 1.0F || var0.getScaleY() != 1.0F || var0.getScaleZ() != 1.0F) {
         var1.scale(var0.getScaleX(), var0.getScaleY(), var0.getScaleZ());
      }
   }

   public static void moveBackFromPivot(yeEMwKTIEPkuLJG var0, MatrixStack var1) {
      var1.translate(-var0.pivot.getX() / 16.0F, -var0.pivot.getY() / 16.0F, -var0.pivot.getZ() / 16.0F);
   }

   public static void moveToPivot(uZIUVyHzmA var0, MatrixStack var1) {
      var1.translate(var0.getPivotX() / 16.0F, var0.getPivotY() / 16.0F, var0.getPivotZ() / 16.0F);
   }

   public static void rotate(yeEMwKTIEPkuLJG var0, MatrixStack var1) {
      if (var0.rotation.getZ() != 0.0F) {
         var1.multiply(RotationAxis.POSITIVE_Z.rotation(var0.rotation.getZ()));
      }

      if (var0.rotation.getY() != 0.0F) {
         var1.multiply(RotationAxis.POSITIVE_Y.rotation(var0.rotation.getY()));
      }

      if (var0.rotation.getX() != 0.0F) {
         var1.multiply(RotationAxis.POSITIVE_X.rotation(var0.rotation.getX()));
      }
   }

   public static void translate(uZIUVyHzmA var0, MatrixStack var1) {
      var1.translate(-var0.getPositionX() / 16.0F, var0.getPositionY() / 16.0F, var0.getPositionZ() / 16.0F);
   }

   public static void rotate(uZIUVyHzmA var0, MatrixStack var1) {
      if (var0.getRotationZ() != 0.0F) {
         var1.multiply(RotationAxis.POSITIVE_Z.rotation(var0.getRotationZ()));
      }

      if (var0.getRotationY() != 0.0F) {
         var1.multiply(RotationAxis.POSITIVE_Y.rotation(var0.getRotationY()));
      }

      if (var0.getRotationX() != 0.0F) {
         var1.multiply(RotationAxis.POSITIVE_X.rotation(var0.getRotationX()));
      }
   }
}
