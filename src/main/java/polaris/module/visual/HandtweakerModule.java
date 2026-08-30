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
import net.minecraft.item.CrossbowItem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;
import org.joml.Vector4f;

@nGBvL
@dtp3NYrM8Z
@SRt3sbY
public final class HandtweakerModule extends Module {
   public final StringSetting offZ;
   public final StringSetting mainZ;
   public static final long CAPTURE_TTL_MS = 250L;
   public final StringSetting offY;
   public final StringSetting offRoll;
   public static final float ARM_BASE_Y = -0.52F;
   public final StringSetting offX;
   private static final long[] handCapturedAt = new long[2];
   public final StringSetting mainY;
   public final StringSetting offScale;
   public final StringSetting mainX;
   public static final float ARM_BASE_Z = -0.72F;
   private final ColorSetting editor = this.register(
      new ColorSetting(
         "Open Editor",
         "Hide the menu and place the hands by dragging them.",
         HandtweakerModule::DmBzB7eheU
      )
   );
   public final StringSetting offYaw;
   public final StringSetting mainScale;
   public static final Matrix4f projection = new Matrix4f();
   public final StringSetting mainYaw;
   public static HandtweakerModule instance;
   public final StringSetting offPitch;
   public final StringSetting mainPitch;
   private static final Matrix4f[] handPose = new Matrix4f[]{new Matrix4f(), new Matrix4f()};
   public static final float ARM_BASE_X = 0.56F;
   public final StringSetting mainRoll;
   private final ModeSetting skipCrossbow = this.register(
      new ModeSetting(
         "Skip Crossbow",
         "Leave the crossbow at its vanilla position.",
         true
      )
   );
   public static long projectionCapturedAt;

   public HandtweakerModule() {
      super(
         "HandTweaker",
         "Place the first-person hands by hand.",
         Category.VISUAL
      );
      this.mainX = this.register(
         new StringSetting(
            "Main X", "Main hand X offset.", 0.0, -1.5, 1.5, 0.01
         )
      );
      this.mainY = this.register(
         new StringSetting("Main Y", "Main hand Y offset.", 0.0, -1.5, 1.5, 0.01)
      );
      this.mainZ = this.register(
         new StringSetting(
            "Main Z", "Main hand Z offset.", 0.0, -2.5, 2.5, 0.01
         )
      );
      this.mainScale = this.register(
         new StringSetting("Main Scale", "Main hand scale.", 1.0, 0.3, 2.0, 0.01)
      );
      this.mainPitch = this.register(
         new StringSetting(
            "Main Pitch", "Main hand pitch.", 0.0, -90.0, 90.0, 1.0
         )
      );
      this.mainYaw = this.register(
         new StringSetting("Main Yaw", "Main hand yaw.", 0.0, -90.0, 90.0, 1.0)
      );
      this.mainRoll = this.register(
         new StringSetting(
            "Main Roll", "Main hand roll.", 0.0, -90.0, 90.0, 1.0
         )
      );
      this.offX = this.register(
         new StringSetting("Off X", "Off hand X offset.", 0.0, -1.5, 1.5, 0.01)
      );
      this.offY = this.register(
         new StringSetting("Off Y", "Off hand Y offset.", 0.0, -1.5, 1.5, 0.01)
      );
      this.offZ = this.register(
         new StringSetting(
            "Off Z", "Off hand Z offset.", 0.0, -2.5, 2.5, 0.01
         )
      );
      this.offScale = this.register(
         new StringSetting("Off Scale", "Off hand scale.", 1.0, 0.3, 2.0, 0.01)
      );
      this.offPitch = this.register(
         new StringSetting(
            "Off Pitch", "Off hand pitch.", 0.0, -90.0, 90.0, 1.0
         )
      );
      this.offYaw = this.register(
         new StringSetting("Off Yaw", "Off hand yaw.", 0.0, -90.0, 90.0, 1.0)
      );
      this.offRoll = this.register(
         new StringSetting(
            "Off Roll", "Off hand roll.", 0.0, -90.0, 90.0, 1.0
         )
      );
      instance = this;
   }

   public static void DmBzB7eheU() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0 != null && var0.player != null && var0.world != null) {
         var0.setScreen(new e3vOGquIwDBSCNE2(var0.currentScreen));
      }
   }

   public float[] projectHand(boolean var1, float var2, float var3) {
      int var4 = var1 ? 0 : 1;
      long var5 = System.currentTimeMillis();
      if (var5 - handCapturedAt[var4] <= 250L && var5 - projectionCapturedAt <= 250L) {
         float var7 = (float)this.x(var1).getValue().doubleValue() + (var1 ? 0.56F : -0.56F);
         float var8 = (float)this.y(var1).getValue().doubleValue() + -0.52F;
         float var9 = (float)this.z(var1).getValue().doubleValue() + -0.72F;
         float[] var10 = Vbaoa3XmVm(var4, var7, var8, var9, var2, var3);
         if (var10 == null) {
            return null;
         } else {
            float[] var11 = Vbaoa3XmVm(var4, var7 + 1.0F, var8, var9, var2, var3);
            float[] var12 = Vbaoa3XmVm(var4, var7, var8 + 1.0F, var9, var2, var3);
            if (var11 != null && var12 != null) {
               float var13 = var11[0] - var10[0];
               float var14 = var12[1] - var10[1];
               return !(Math.abs(var13) < 0.001F) && !(Math.abs(var14) < 0.001F) ? new float[]{var10[0], var10[1], var13, var14} : null;
            } else {
               return null;
            }
         }
      } else {
         return null;
      }
   }

   @F2Bz9ynN4nZas
   public void Rbn8kRY(mJBrQ2OXWWz var1) {
      boolean var2 = var1.getHand() == Hand.MAIN_HAND;
      if (!var2 || !this.skipCrossbow.getValue() || !(var1.getStack().getItem() instanceof CrossbowItem)) {
         MatrixStack var3 = var1.getMatrices();
         ZkdamM7fHSlk(var2, var3.peek().getPositionMatrix());
         var3.translate(this.x(var2).getValue(), this.y(var2).getValue(), this.z(var2).getValue());
         float var4 = this.pitch(var2).getFloat();
         float var5 = this.yaw(var2).getFloat();
         float var6 = this.roll(var2).getFloat();
         if (var4 != 0.0F) {
            var3.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var4));
         }

         if (var5 != 0.0F) {
            var3.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var5));
         }

         if (var6 != 0.0F) {
            var3.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var6));
         }

         float var7 = this.scale(var2).getFloat();
         if (var7 != 1.0F) {
            var1.setScale(var7);
         }
      }
   }

   public StringSetting y(boolean var1) {
      return var1 ? this.mainY : this.offY;
   }

   public StringSetting yaw(boolean var1) {
      return var1 ? this.mainYaw : this.offYaw;
   }

   public StringSetting x(boolean var1) {
      return var1 ? this.mainX : this.offX;
   }

   public StringSetting roll(boolean var1) {
      return var1 ? this.mainRoll : this.offRoll;
   }

   public void reset(boolean var1) {
      for (StringSetting var5 : this.all(var1)) {
         var5.reset();
      }
   }

   private static float[] Vbaoa3XmVm(int var0, float var1, float var2, float var3, float var4, float var5) {
      Vector4f var6 = new Vector4f(var1, var2, var3, 1.0F);
      handPose[var0].transform(var6);
      projection.transform(var6);
      if (var6.w <= 1.0E-4F) {
         return null;
      }

      float var7 = var6.x / var6.w;
      float var8 = var6.y / var6.w;
      return new float[]{(var7 * 0.5F + 0.5F) * var4, (1.0F - (var8 * 0.5F + 0.5F)) * var5};
   }

   public StringSetting z(boolean var1) {
      return var1 ? this.mainZ : this.offZ;
   }

   public void resetBoth() {
      this.reset(true);
      this.reset(false);
   }

   public static HandtweakerModule getInstance() {
      return instance;
   }

   public static void ZkdamM7fHSlk(boolean var0, Matrix4f var1) {
      int var2 = var0 ? 0 : 1;
      handPose[var2].set(var1);
      handCapturedAt[var2] = System.currentTimeMillis();
   }

   public StringSetting scale(boolean var1) {
      return var1 ? this.mainScale : this.offScale;
   }

   public static void captureProjection(Matrix4f var0) {
      if (var0 != null) {
         projection.set(var0);
         projectionCapturedAt = System.currentTimeMillis();
      }
   }

   public StringSetting[] all(boolean var1) {
      return new StringSetting[]{this.x(var1), this.y(var1), this.z(var1), this.scale(var1), this.pitch(var1), this.yaw(var1), this.roll(var1)};
   }

   public StringSetting pitch(boolean var1) {
      return var1 ? this.mainPitch : this.offPitch;
   }
}
