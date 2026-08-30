package polaris.module.visual;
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


import net.minecraft.util.Hand;
import net.minecraft.util.Arm;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.TridentItem;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.registry.Registries;

@nGBvL
public class SwingAnimationModule extends Module {
   public final ModeSetting onlySwing;
   public final StringSetting swingSpeed;
   private final KeybindSetting swingType = this.register(
      new KeybindSetting(
         "Type",
         "Swing animation type.",
         "Chop",
         "Chop",
         "Swipe",
         "Down",
         "Smooth",
         "Smooth 2",
         "Power",
         "Feast",
         "Twist",
         "Stab",
         "Helix",
         "Default"
      )
   );
   public final ModeSetting onlyAura;
   private final StringSetting hitStrength = this.register(
      new StringSetting(
         "Strength", "Swing animation strength.", 1.0, 0.5, 3.0, 0.05
      )
   );

   public SwingAnimationModule() {
      super(
         "Swing Animation",
         "Custom first-person swing animations.",
         Category.VISUAL
      );
      this.swingSpeed = this.register(
         new StringSetting(
            "Duration",
            "Swing animation duration multiplier.",
            1.0,
            0.5,
            4.0,
            0.05
         )
      );
      this.onlySwing = this.register(
         new ModeSetting(
            "Only Swing", "Animate only while the player swings.", false
         )
      );
      this.onlyAura = this.register(
         new ModeSetting(
            "Only Aura",
            "Animate only while Aura has a target.",
            false
         )
      );
   }

   public boolean HuB4dKqn1Z() {
      AuraModule var1 = AuraModule.getInstance();
      return !this.onlyAura.getValue() || var1 != null && var1.isEnabled() && AuraModule.target != null;
   }

   public boolean ESmCAOCDa1Y(ItemStack var1) {
      if (var1 == null || var1.isEmpty()) {
         return false;
      } else if (!(var1.getItem() instanceof CrossbowItem) && !(var1.getItem() instanceof TridentItem)) {
         String var2 = Registries.ITEM.getId(var1.getItem()).getPath();
         return var2.contains("spear");
      } else {
         return true;
      }
   }

   public boolean bXNK8pPm(Hand var1) {
      return mc.player != null && this.ESmCAOCDa1Y(mc.player.getStackInHand(var1));
   }

   @F2Bz9ynN4nZas
   public void PfDEacR(imCFoeC8igm var1) {
      if (!this.bXNK8pPm(Hand.MAIN_HAND) && !this.bXNK8pPm(Hand.OFF_HAND)) {
         if (this.HuB4dKqn1Z()) {
            var1.setAnimation(this.swingSpeed.getFloat());
            var1.cancel();
         }
      }
   }

   @F2Bz9ynN4nZas
   public void qV0fhWfhD(m6fgcuZcmGXdknDo var1) {
      if (mc.player != null && var1.getHand() == Hand.MAIN_HAND && !this.bXNK8pPm(var1.getHand()) && this.HuB4dKqn1Z()) {
         MatrixStack var2 = var1.getMatrices();
         float var3 = var1.getSwingProgress();
         int var4 = mc.player.getMainArm() == Arm.RIGHT ? 1 : -1;
         float var5 = MathHelper.sin(var3 * var3 * (float) Math.PI);
         float var6 = MathHelper.sin(MathHelper.sqrt(var3) * (float) Math.PI);
         float var7 = (float)(Math.sin(var3 * Math.PI) * 0.5);
         float var8 = this.hitStrength.getFloat();
         if (this.onlySwing.getValue() && mc.player.handSwingTicks == 0) {
            var2.translate(var4 * 0.56F, -0.52F, -0.72F);
         } else if (this.swingType.is("Chop")) {
            var2.translate(0.56F * var4, -0.44F, -0.72F);
            var2.translate(0.0F, -0.19800001F, 0.0F);
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(45.0F * var4));
            var2.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var6 * -20.0F * var4 * var8));
            var2.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var6 * -80.0F * var8));
            var2.translate(0.4F, 0.2F, 0.2F);
            var2.translate(-0.5F, 0.08F, 0.0F);
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(20.0F));
            var2.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-80.0F));
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(20.0F));
         } else if (this.swingType.is("Twist")) {
            var2.translate(var4 * 0.56F, -0.36F, -0.72F);
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(80.0F * var4));
            var2.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var6 * -90.0F * var8));
            var2.multiply(RotationAxis.POSITIVE_Z.rotationDegrees((var5 - var6) * 60.0F * var4 * var8));
            var2.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-30.0F));
            var2.translate(0.0F, -0.1F, 0.05F);
         } else if (this.swingType.is("Swipe")) {
            var2.translate(0.56F * var4, -0.32F, -0.72F);
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(70.0F * var4));
            var2.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-20.0F * var4));
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var6 * var5 * -5.0F * var8));
            var2.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var6 * var5 * -120.0F * var8));
            var2.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-70.0F));
         } else if (this.swingType.is("Default")) {
            var2.translate(var4 * 0.56F, -0.52F - var6 * 0.5F * var8, -0.72F);
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(45.0F * var4));
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-45.0F * var4));
         } else if (this.swingType.is("Down")) {
            var2.translate(var4 * 0.56F, -0.32F, -0.72F);
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(76.0F * var4));
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var6 * -5.0F * var8));
            var2.multiply(RotationAxis.NEGATIVE_X.rotationDegrees(var6 * -100.0F * var8));
            var2.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var6 * -155.0F * var8));
            var2.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-100.0F));
         } else if (this.swingType.is("Smooth")) {
            var2.translate(var4 * 0.56F, -0.42F, -0.72F);
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var4 * (45.0F + var5 * -20.0F * var8)));
            var2.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var4 * var6 * -20.0F * var8));
            var2.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var6 * -80.0F * var8));
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var4 * -45.0F));
            var2.translate(0.0F, -0.1F, 0.0F);
         } else if (this.swingType.is("Smooth 2")) {
            var2.translate(var4 * 0.56F, -0.42F, -0.72F);
            var2.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var6 * -80.0F * var8));
            var2.translate(0.0F, -0.1F, 0.0F);
         } else if (this.swingType.is("Power")) {
            var2.translate(var4 * 0.56F, -0.32F, -0.72F);
            var2.translate(-var7 * var7 * var5 * var4 * var8, 0.0F, 0.0F);
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(61.0F * var4));
            var2.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var6 * var8));
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var6 * var5 * -5.0F * var8));
            var2.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var6 * var5 * -30.0F * var8));
            var2.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-60.0F));
            var2.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var7 * -60.0F * var8));
         } else if (this.swingType.is("Feast")) {
            var2.translate(var4 * 0.56F, -0.32F, -0.72F);
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(30.0F * var4));
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var6 * 75.0F * var4 * var8));
            var2.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var6 * -45.0F * var8));
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(30.0F * var4));
            var2.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-80.0F));
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(35.0F * var4));
         } else if (this.swingType.is("Stab")) {
            var2.translate(var4 * 0.66F, -0.32F, -0.92F);
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(25 * var4));
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var6 * 90.0F * var4 * var8));
            var2.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var6 * -15.0F * var8));
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(50 * var4));
            var2.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90.0F));
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(70 * var4));
            var2.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(2 * var4));
         } else if (this.swingType.is("Helix")) {
            var2.translate(var4 * 0.66F, -0.32F, -0.92F);
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(35 * var4));
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var6 * 15.0F * var4 * var8));
            var2.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var6 * -55.0F * var8));
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(50 * var4));
            var2.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90.0F));
            var2.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(70 * var4));
            var2.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(2 * var4));
         }

         var1.cancel();
      }
   }
}
