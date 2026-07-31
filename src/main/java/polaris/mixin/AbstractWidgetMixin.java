package polaris.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ClickableWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.api.module.impl.visual.Animations;

@Mixin(value={ClickableWidget.class})
public abstract class AbstractWidgetMixin {
    @Unique
    private static final float CATACLYSM$HOVER_SCALE = 1.03f;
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

    @Inject(method={"render(Lnet/minecraft/DrawContext;IIF)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/ClickableWidget;renderWidget(Lnet/minecraft/DrawContext;IIF)V")}, require=0)
    private void cataclysm$widgetHoverStart(DrawContext graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        this.cataclysm$widgetScaled = false;
        if (!Animations.buttonsEnabled()) {
            this.cataclysm$hover = 0.0f;
            this.cataclysm$lastFrame = 0L;
            return;
        }
        long now = System.currentTimeMillis();
        if (this.cataclysm$lastFrame == 0L) {
            this.cataclysm$lastFrame = now;
        }
        float delta = Math.min((float)(now - this.cataclysm$lastFrame) / 1000.0f, 0.1f);
        this.cataclysm$lastFrame = now;
        float target = this.isHovered() ? 1.0f : 0.0f;
        this.cataclysm$hover += (target - this.cataclysm$hover) * Math.min(1.0f, delta * Animations.buttonRate());
        if (Math.abs(target - this.cataclysm$hover) < 0.002f) {
            this.cataclysm$hover = target;
        }
        if (this.cataclysm$hover <= 0.0f) {
            return;
        }
        float scale = 1.0f + 0.029999971f * this.cataclysm$hover;
        float centerX = (float)this.getX() + (float)this.getWidth() * 0.5f;
        float centerY = (float)this.getY() + (float)this.getHeight() * 0.5f;
        graphics.getMatrices().pushMatrix();
        graphics.getMatrices().translate(centerX, centerY);
        graphics.getMatrices().scale(scale, scale);
        graphics.getMatrices().translate(-centerX, -centerY);
        this.cataclysm$widgetScaled = true;
    }

    @Inject(method={"render(Lnet/minecraft/DrawContext;IIF)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/ClickableWidget;renderWidget(Lnet/minecraft/DrawContext;IIF)V", shift=At.Shift.AFTER)}, require=0)
    private void cataclysm$widgetHoverEnd(DrawContext graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        if (this.cataclysm$widgetScaled) {
            graphics.getMatrices().popMatrix();
            this.cataclysm$widgetScaled = false;
        }
    }
}

