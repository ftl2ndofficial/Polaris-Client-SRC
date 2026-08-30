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
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;

@esYAbDw
public class TargetEspModule extends Module {
   public final KeybindSetting mode;
   public final StringSetting vortexSize;
   public static TargetEspModule instance;
   public final ListSetting color1;
   public long lastFrameTime;
   public float chainImpactProgress;
   private final zxqxHGXdTV alphaAnimation = new zxqxHGXdTV();
   public final StringSetting vortexSpeed;
   public final ModeSetting vortexRed;
   public float hurtProgress;
   public LivingEntity lastTarget;
   public Vec3d smoothedPos;
   public final ListSetting color2;

   public TargetEspModule() {
      super(
         "Target ESP",
         "Highlights the current Aura target.",
         Category.VISUAL
      );
      this.mode = this.register(
         new KeybindSetting(
            "Mode",
            "Target highlight type.",
            "Crystals",
            "Crystals",
            "Rhomb",
            "Rhomb 2",
            "Ghost",
            "Chain",
            "Skull",
            "Jello",
            "Vortex",
            "Brackets"
         )
      );
      this.color1 = this.register(
         new ListSetting(
            "Color 1", "Primary target ESP color.", new Color(127, 242, 255, 136)
         )
      );
      this.color2 = this.register(
         new ListSetting(
            "Color 2", "Secondary target ESP color.", new Color(255, 50, 150, 255)
         )
      );
      this.vortexSize = this.register(
         new StringSetting("Plane Size", "Zenith Vortex/Brackets plane scale.", 1.2, 0.3, 3.0, 0.05)
      );
      this.vortexSpeed = this.register(
         new StringSetting("Plane Speed", "Zenith Vortex/Brackets spin speed.", 1.0, 0.0, 4.0, 0.05)
      );
      this.vortexRed = this.register(new ModeSetting("Plane Hurt Red", "Tint Vortex/Brackets red on hit (Zenith).", true));
      this.lastFrameTime = System.currentTimeMillis();
      instance = this;
      this.alphaAnimation.set(0.0);
      this.vortexSize.visibleWhen(() -> this.mode.is("Vortex") || this.mode.is("Brackets"));
      this.vortexSpeed.visibleWhen(() -> this.mode.is("Vortex") || this.mode.is("Brackets"));
      this.vortexRed.visibleWhen(() -> this.mode.is("Vortex") || this.mode.is("Brackets"));
   }

   public float zPkQw8v(LivingEntity var1, Vec3d var2, Vec3d var3) {
      Box var4 = var1.getBoundingBox().expand(0.35);
      if (var4.contains(var2)) {
         return 0.0F;
      }

      double var5 = var2.distanceTo(var3);
      float var7 = Math.max(1.25F, var1.getWidth() * 1.6F);
      float var8 = var7 + 0.9F;
      return MathHelper.clamp((float)((var5 - var7) / (var8 - var7)), 0.0F, 1.0F);
   }

   public void xVDFSptRap7Y(LivingEntity var1, float var2) {
      Vec3d var3 = var1.getLerpedPos(var2);
      float var4 = Math.min(1.0F, Math.max(0.12F, var2 * 1.5F));
      this.smoothedPos = new Vec3d(
         this.smoothedPos.x + (var3.x - this.smoothedPos.x) * var4,
         this.smoothedPos.y + (var3.y - this.smoothedPos.y) * var4,
         this.smoothedPos.z + (var3.z - this.smoothedPos.z) * var4
      );
   }

   @Override
   public void onDisable() {
      this.alphaAnimation.set(0.0);
      this.smoothedPos = null;
      this.lastTarget = null;
      this.hurtProgress = 0.0F;
      this.chainImpactProgress = 0.0F;
      UCTs1ZDrLcLW1a.reset();
      qFdJeTC1Qd.reset();
   }

   public static TargetEspModule getInstance() {
      return instance;
   }

   @F2Bz9ynN4nZas
   public void VBFddy(eCxp6c9nLhwvCfxAZ var1) {
      long var2 = System.currentTimeMillis();
      float var4 = Math.max(1.0F, Math.min((float)(var2 - this.lastFrameTime), 100.0F)) / 16.666666F;
      this.lastFrameTime = var2;
      LivingEntity var5 = null;
      if (AuraModule.getInstance() != null && AuraModule.getInstance().isEnabled() && AuraModule.target != null) {
         var5 = AuraModule.target;
      } else if (LegitauraModule.getInstance() != null
         && LegitauraModule.getInstance().isEnabled()
         && LegitauraModule.getInstance().triggerTarget != null) {
         var5 = LegitauraModule.getInstance().triggerTarget;
      }

      if (var5 != null && var5.isAlive()) {
         if (this.lastTarget == var5 && this.smoothedPos != null) {
            this.xVDFSptRap7Y(var5, var1.getPartialTicks());
         } else {
            this.lastTarget = var5;
            this.smoothedPos = var5.getLerpedPos(var1.getPartialTicks());
         }

         this.alphaAnimation.run(1.0, 0.25, iWqUxwe7xRJ2JQOd.CUBIC_OUT, true);
      } else {
         this.alphaAnimation.run(0.0, 0.25, iWqUxwe7xRJ2JQOd.CUBIC_OUT, true);
      }

      this.alphaAnimation.update();
      float var6 = MathHelper.clamp(this.alphaAnimation.get(), 0.0F, 1.0F);
      if (!(var6 <= 0.01F) && this.lastTarget != null && this.smoothedPos != null) {
         this.hurtProgress = this.lastTarget.hurtTime > 0 ? this.lastTarget.hurtTime / 10.0F : Math.max(0.0F, this.hurtProgress - 0.1F * var4);
         float var7 = this.lastTarget.hurtTime > 0 ? 1.0F : 0.0F;
         float var8 = (var7 > this.chainImpactProgress ? 0.3F : 0.1F) * var4;
         this.chainImpactProgress = wyIFiDuO4oree.approach(this.chainImpactProgress, var7, var8);
         Vec3d var9 = mc.gameRenderer.getCamera().getCameraPos();
         float var10 = this.zPkQw8v(this.lastTarget, var9, this.smoothedPos);
         float var11 = var6 * var10;
         if (!(var11 <= 0.01F)) {
            MatrixStack var12 = var1.getStack();
            Immediate var13 = mc.getBufferBuilders().getEntityVertexConsumers();
            var12.push();
            var12.translate(
               this.smoothedPos.x - var9.x, this.smoothedPos.y - var9.y, this.smoothedPos.z - var9.z
            );
            RHIT19a1xBYS var14 = new RHIT19a1xBYS(
               this.lastTarget,
               this.smoothedPos,
               var11,
               var1.getPartialTicks(),
               var2,
               this.color1.getValue().getRGB(),
               this.color2.getValue().getRGB(),
               this.hurtProgress,
               this.chainImpactProgress
            );
            if (this.mode.is("Crystals")) {
               mzvp3YNrvFowvc7XY.render(var12, var13, var14);
            } else if (this.mode.is("Rhomb")) {
               RwFsTxu2qo39hx.render(var12, var13, var14);
               RwFsTxu2qo39hx.endBatch(var13);
            } else if (this.mode.is("Rhomb 2")) {
               OnscoUjgsmiQgAZv.render(var12, var13, var14);
               OnscoUjgsmiQgAZv.endBatch(var13);
            } else if (this.mode.is("Ghost")) {
               SeKUvQDOVHmq2p.render(var12, var13, var14);
               SeKUvQDOVHmq2p.endBatch(var13);
            } else if (this.mode.is("Chain")) {
               mGn3oWozlRwpsWBjK.render(var12, var13, var14);
               mGn3oWozlRwpsWBjK.endBatch(var13);
            } else if (this.mode.is("Skull")) {
               HyYFAnXbRzig.render(var12, var13, var14);
               HyYFAnXbRzig.endBatch(var13);
            } else if (this.mode.is("Jello")) {
               UCTs1ZDrLcLW1a.render(var12, var13, var14);
               UCTs1ZDrLcLW1a.endBatch(var13);
            } else if (this.mode.is("Vortex")) {
               qFdJeTC1Qd.configure(this.vortexSize.getFloat(), this.vortexSpeed.getFloat(), this.vortexRed.getValue(), qFdJeTC1Qd.TEXTURE_VORTEX);
               qFdJeTC1Qd.render(var12, var13, var14);
               qFdJeTC1Qd.endBatch(var13);
            } else if (this.mode.is("Brackets")) {
               qFdJeTC1Qd.configure(this.vortexSize.getFloat(), this.vortexSpeed.getFloat(), this.vortexRed.getValue(), qFdJeTC1Qd.TEXTURE_BRACKETS);
               qFdJeTC1Qd.render(var12, var13, var14);
               qFdJeTC1Qd.endBatch(var13);
            }

            var12.pop();
         }
      }
   }
}
