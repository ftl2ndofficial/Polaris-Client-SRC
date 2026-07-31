package polaris.mixin;

import net.minecraft.screen.slot.Slot;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.api.events.impl.HandledScreenEvent;
import polaris.api.module.impl.visual.Animations;
import polaris.manager.Manager;

@Mixin(value={HandledScreen.class})
public abstract class HandledScreenMixin {
    @Shadow
    @Final
    protected int backgroundWidth;
    @Shadow
    @Final
    protected int backgroundHeight;
    @Shadow
    @Nullable
    protected Slot focusedSlot;
    @Unique
    private boolean cataclysm$screenScaled;

    @Inject(method={"renderMain(Lnet/minecraft/DrawContext;IIF)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/HandledScreen;drawSlots(Lnet/minecraft/DrawContext;II)V")}, require=0)
    private void cataclysm$beforeSlots(DrawContext graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        Manager.postEvent(new HandledScreenEvent(HandledScreenEvent.Phase.SLOTS_BACKGROUND, graphics, this.focusedSlot, this.backgroundWidth, this.backgroundHeight));
    }

    @Inject(method={"render(Lnet/minecraft/DrawContext;IIF)V"}, at={@At(value="RETURN")}, require=0)
    private void cataclysm$handledScreenRender(DrawContext graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        Manager.postEvent(new HandledScreenEvent(HandledScreenEvent.Phase.POST, graphics, this.focusedSlot, this.backgroundWidth, this.backgroundHeight));
    }

    @Inject(method={"render(Lnet/minecraft/DrawContext;IIF)V"}, at={@At(value="HEAD")}, require=0)
    private void cataclysm$animateScreenStart(DrawContext graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        this.cataclysm$screenScaled = false;
        Screen self = (Screen)this;
        if (!Animations.screenEnabled(self)) {
            return;
        }
        float scale = Animations.screenScale(self);
        float centerX = (float)graphics.getScaledWindowWidth() / 2.0f;
        float centerY = (float)graphics.getScaledWindowHeight() / 2.0f;
        graphics.getMatrices().pushMatrix();
        graphics.getMatrices().translate(centerX, centerY);
        graphics.getMatrices().scale(scale, scale);
        graphics.getMatrices().translate(-centerX, -centerY);
        this.cataclysm$screenScaled = true;
    }

    @Inject(method={"render(Lnet/minecraft/DrawContext;IIF)V"}, at={@At(value="TAIL")}, require=0)
    private void cataclysm$animateScreenEnd(DrawContext graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        if (this.cataclysm$screenScaled) {
            graphics.getMatrices().popMatrix();
            this.cataclysm$screenScaled = false;
        }
    }

    @Inject(method={"close()V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$animateScreenClose(CallbackInfo ci) {
        if (Animations.deferScreenClose((Screen)this)) {
            ci.cancel();
        }
    }

    @Inject(method={"removed()V"}, at={@At(value="HEAD")}, require=0)
    private void cataclysm$animateScreenRemoved(CallbackInfo ci) {
        Animations.resetScreenState();
    }
}

