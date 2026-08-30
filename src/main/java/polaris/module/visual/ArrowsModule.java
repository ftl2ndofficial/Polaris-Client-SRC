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


import java.awt.Color;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.network.AbstractClientPlayerEntity;

@SRt3sbY
@Ml5nP
public final class ArrowsModule extends Module {
   public final ModeSetting hideOnScreen;
   public final ListSetting friendColor;
   public static final String ARROW_TEXTURE = "cataclysm:textures/features/arrows.png";
   public final zxqxHGXdTV radiusAnim;
   private final Map<PlayerEntity, TxKwXvYg1GWy> states;
   public final StringSetting smooth;
   public final StringSetting arrowSize;
   public final ListSetting arrowColor;
   private final StringSetting radius = this.register(
      new StringSetting(
         "Radius",
         "Distance from screen center.",
         50.0,
         30.0,
         100.0,
         1.0
      )
   );
   public final ModeSetting ignoreNaked;
   public long lastNs;

   public ArrowsModule() {
      super(
         "Arrows",
         "Direction arrows for nearby players.",
         Category.VISUAL
      );
      this.arrowSize = this.register(
         new StringSetting("Size", "Arrow size (px).", 16.0, 8.0, 28.0, 1.0)
      );
      this.smooth = this.register(
         new StringSetting(
            "Smooth", "Angle smoothing.", 14.0, 4.0, 30.0, 0.5
         )
      );
      this.arrowColor = this.register(
         new ListSetting("Color", "Arrow color.", new Color(255, 255, 255, 255))
      );
      this.friendColor = this.register(
         new ListSetting(
            "Friend Color",
            "Friend arrow color.",
            new Color(70, 255, 120, 255)
         )
      );
      this.ignoreNaked = this.register(
         new ModeSetting("Ignore Naked", "Hide players without armor.", true)
      );
      this.hideOnScreen = this.register(
         new ModeSetting(
            "Hide On-Screen",
            "Fade arrows for on-screen players.",
            true
         )
      );
      this.states = new IdentityHashMap<>();
      this.radiusAnim = new zxqxHGXdTV();
      this.lastNs = System.nanoTime();
      this.radiusAnim.set(50.0);
   }

   public static double pmSvKs() {
      return MinecraftClient.getInstance().player.getZ();
   }

   public static double H6jgZwGe() {
      return MinecraftClient.getInstance().player.lastX;
   }

   public static float XinRrFe9adXm(PlayerEntity var0, float var1) {
      double var2 = MathHelper.lerp(var1, var0.lastX, var0.getX()) - MathHelper.lerp(var1, H6jgZwGe(), TMwfu5QZW());
      double var4 = MathHelper.lerp(var1, var0.lastZ, var0.getZ()) - MathHelper.lerp(var1, VSovjv(), pmSvKs());
      return (float)(-(Math.atan2(var2, var4) * (180.0 / Math.PI)));
   }

   @F2Bz9ynN4nZas(priority = JjI1v3ojHD.MONITOR)
   public void VMGebry(Render3DEvent var1) {
      if (mc.player != null && mc.world != null && mc.options.getPerspective() == Perspective.FIRST_PERSON) {
         if (var1.getLayer() == PaO3kDfKOoHekHFY.GAME && !mc.options.hudHidden) {
            long var2 = System.nanoTime();
            float var4 = Math.min(0.05F, (float)(var2 - this.lastNs) / 1.0E9F);
            this.lastNs = var2;
            float var5 = 0.0F;
            if (mc.currentScreen instanceof InventoryScreen) {
               var5 = 80.0F;
            } else if (mc.currentScreen instanceof GenericContainerScreen) {
               var5 = 100.0F;
            } else if (mc.player.isSprinting()) {
               var5 = 12.0F;
            }

            float var6 = this.radius.getFloat() + var5;
            this.radiusAnim.update();
            this.radiusAnim.run(var6, 0.15, iWqUxwe7xRJ2JQOd.CUBIC_OUT);
            float var7 = this.radiusAnim.get();

            for (TxKwXvYg1GWy var9 : this.states.values()) {
               var9.alive = false;
            }

            float var27 = var1.getPartialTicks();
            float var28 = mc.getWindow().getScaledWidth() * 0.5F;
            float var10 = mc.getWindow().getScaledHeight() * 0.5F;
            float var11 = this.arrowSize.getFloat();
            float var12 = Math.min(1.0F, var4 * this.smooth.getFloat());
            float var13 = mc.player.getYaw();

            for (AbstractClientPlayerEntity var16 : (java.util.List<AbstractClientPlayerEntity>)(java.util.List<?>)new ArrayList(mc.world.getPlayers())) {
               if (var16 != mc.player && !var16.isRemoved() && var16.isAlive() && (!this.ignoreNaked.getValue() || !iztBYbIi1ua(var16))) {
                  float var17 = XinRrFe9adXm(var16, var27);
                  float var18 = MathHelper.wrapDegrees(var17 - var13);
                  TxKwXvYg1GWy var19 = this.states.computeIfAbsent(var16, var1x -> new TxKwXvYg1GWy(var18));
                  var19.alive = true;
                  var19.player = var16;
                  float var20 = MathHelper.wrapDegrees(var18 - var19.angle);
                  var19.angle += var20 * var12;
                  var19.angle = MathHelper.wrapDegrees(var19.angle);
                  float var21 = var19.angle - 90.0F;
                  boolean var22 = this.kryHIrKJZsE(var16, var27);
                  var19.targetAlpha = this.hideOnScreen.getValue() && var22 ? 0.0F : 1.0F;
                  var19.alpha = var19.alpha + (var19.targetAlpha - var19.alpha) * Math.min(1.0F, var4 * 12.0F);
                  var19.screenAngle = var21;
               }
            }

            Iterator var29 = this.states.entrySet().iterator();

            while (var29.hasNext()) {
               TxKwXvYg1GWy var30 = (TxKwXvYg1GWy)((Entry)var29.next()).getValue();
               if (!var30.alive) {
                  var30.alpha = var30.alpha + (0.0F - var30.alpha) * Math.min(1.0F, var4 * 10.0F);
                  if (var30.alpha <= 0.02F) {
                     var29.remove();
                  }
               }
            }

            for (TxKwXvYg1GWy var32 : this.states.values()) {
               if (!(var32.alpha <= 0.02F)) {
                  float var33 = var32.angle;
                  float var34 = (float)Math.toRadians(var33);
                  float var35 = var28 + MathHelper.sin(var34) * var7;
                  float var36 = var10 - MathHelper.cos(var34) * var7;
                  int var37 = XLOymh3OITXWHWZBBe.isFriend(var32.player) ? this.friendColor.getValue().getRGB() : this.arrowColor.getValue().getRGB();
                  int var23 = ColorUtil.multAlpha(var37, var32.alpha);
                  int var24 = ColorUtil.multAlpha(var37, var32.alpha * 0.35F);
                  float var25 = var11 * 1.3F;
                  float var26 = var33;
                  GuiRenderUtil.image(
                     "cataclysm:textures/features/arrows.png", var35 - var25 * 0.5F, var36 - var25 * 0.5F, var25, 0.0F, var26, var35, var36, var24
                  );
                  GuiRenderUtil.image(
                     "cataclysm:textures/features/arrows.png", var35 - var11 * 0.5F, var36 - var11 * 0.5F, var11, 0.0F, var26, var35, var36, var23
                  );
               }
            }
         }
      }
   }

   public static double VSovjv() {
      return MinecraftClient.getInstance().player.lastZ;
   }

   public static double TMwfu5QZW() {
      return MinecraftClient.getInstance().player.getX();
   }

   public boolean kryHIrKJZsE(PlayerEntity var1, float var2) {
      Vec3d var3 = mc.player.getCameraPosVec(var2);
      Vec3d var4 = mc.player.getRotationVec(var2);
      Vec3d var5 = var1.getCameraPosVec(var2).subtract(var3).normalize();
      return var4.dotProduct(var5) > 0.55;
   }

   @Override
   public void onDisable() {
      this.states.clear();
   }

   public static boolean iztBYbIi1ua(PlayerEntity var0) {
      for (EquipmentSlot var4 : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
         ItemStack var5 = var0.getEquippedStack(var4);
         if (var5 != null && !var5.isEmpty()) {
            return false;
         }
      }

      return true;
   }
}
