package polaris.mixin;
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


import polaris.core.mSzKA0jZtZ;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ClickableWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClickableWidget.class)
public abstract class AbstractWidgetMixin {
   @Unique
   private static final float CATACLYSM$HOVER_SCALE = 1.03F;
   @Unique
   private float cataclysm$hover;
   @Unique
   private long cataclysm$lastFrame;
   @Unique
   private boolean cataclysm$widgetScaled;

   @Shadow
   public abstract int getX();

   @Shadow
   public abstract int getY();

   @Shadow
   public abstract int getWidth();

   @Shadow
   public abstract int getHeight();

   @Shadow
   public abstract boolean isHovered();

   @Inject(
      method = "render(Lnet/minecraft/client/gui/DrawContext;IIF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/widget/ClickableWidget;renderWidget(Lnet/minecraft/client/gui/DrawContext;IIF)V"),
      require = 0
   )
   private void cataclysm$widgetHoverStart(DrawContext graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
      this.cataclysm$widgetScaled = false;
      if (!mSzKA0jZtZ.buttonsEnabled()) {
         this.cataclysm$hover = 0.0F;
         this.cataclysm$lastFrame = 0L;
      } else {
         long now = System.currentTimeMillis();
         if (this.cataclysm$lastFrame == 0L) {
            this.cataclysm$lastFrame = now;
         }

         float delta = Math.min((float)(now - this.cataclysm$lastFrame) / 1000.0F, 0.1F);
         this.cataclysm$lastFrame = now;
         float target = this.isHovered() ? 1.0F : 0.0F;
         this.cataclysm$hover = this.cataclysm$hover + (target - this.cataclysm$hover) * Math.min(1.0F, delta * mSzKA0jZtZ.buttonRate());
         if (Math.abs(target - this.cataclysm$hover) < 0.002F) {
            this.cataclysm$hover = target;
         }

         if (!(this.cataclysm$hover <= 0.0F)) {
            float scale = 1.0F + 0.029999971F * this.cataclysm$hover;
            float centerX = this.getX() + this.getWidth() * 0.5F;
            float centerY = this.getY() + this.getHeight() * 0.5F;
            graphics.getMatrices().pushMatrix();
            graphics.getMatrices().translate(centerX, centerY);
            graphics.getMatrices().scale(scale, scale);
            graphics.getMatrices().translate(-centerX, -centerY);
            this.cataclysm$widgetScaled = true;
         }
      }
   }

   @Inject(
      method = "render(Lnet/minecraft/client/gui/DrawContext;IIF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/widget/ClickableWidget;renderWidget(Lnet/minecraft/client/gui/DrawContext;IIF)V", shift = Shift.AFTER),
      require = 0
   )
   private void cataclysm$widgetHoverEnd(DrawContext graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
      if (this.cataclysm$widgetScaled) {
         graphics.getMatrices().popMatrix();
         this.cataclysm$widgetScaled = false;
      }
   }
}
