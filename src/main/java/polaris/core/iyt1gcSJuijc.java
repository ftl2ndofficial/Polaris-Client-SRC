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

@SRt3sbY
@Ml5nP
@dtp3NYrM8Z
public class iyt1gcSJuijc {
   public MatrixStack stack;

   public void translate(float var1, float var2, float var3) {
      if (this.stack != null) {
         this.stack.translate(var1, var2, var3);
      }
   }

   public void update(MatrixStack var1) {
      this.stack = var1;
   }

   public MatrixStack get() {
      return this.stack;
   }

   public void rotateXDegrees(float var1) {
      this.rotateX(var1);
   }

   public void push() {
      if (this.stack != null) {
         this.stack.push();
      }
   }

   public void rotate(float var1, float var2, float var3) {
      if (var3 != 0.0F) {
         this.rotateZ(var3);
      }

      if (var2 != 0.0F) {
         this.rotateY(var2);
      }

      if (var1 != 0.0F) {
         this.rotateX(var1);
      }
   }

   public void rotateZ(float var1) {
      if (this.stack != null && var1 != 0.0F) {
         this.stack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var1));
      }
   }

   public void scale(float var1, float var2, float var3) {
      if (this.stack != null) {
         this.stack.scale(var1, var2, var3);
      }
   }

   public void rotateX(float var1) {
      if (this.stack != null && var1 != 0.0F) {
         this.stack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var1));
      }
   }

   public void rotateZDegrees(float var1) {
      this.rotateZ(var1);
   }

   public void rotateY(float var1) {
      if (this.stack != null && var1 != 0.0F) {
         this.stack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var1));
      }
   }

   public void rotateDegrees(float var1, float var2, float var3) {
      this.rotate(var1, var2, var3);
   }

   public void rotateYDegrees(float var1) {
      this.rotateY(var1);
   }

   public void pop() {
      if (this.stack != null) {
         this.stack.pop();
      }
   }
}
