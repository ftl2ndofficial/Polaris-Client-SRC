package polaris.mixin;

import net.minecraft.client.gui.Click;
import net.minecraft.client.input.MouseInput;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import polaris.api.drag.core.ElementManager;
import polaris.api.module.impl.visual.Animations;
import polaris.api.module.impl.visual.Hud;
import polaris.utils.render.ui.Render2DCoordinateSpace;

@Mixin(value={ChatScreen.class})
public abstract class ChatScreenMixin {
    @Unique
    private boolean cataclysm$chatAnimated;

    @Inject(method={"mouseClicked(Lnet/minecraft/Click;Z)Z"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$dragMouseClicked(Click event, boolean doubled, CallbackInfoReturnable<Boolean> cir) {
        Click dragEvent = this.cataclysm$toDragEvent(event);
        Hud hud = Hud.getInstance();
        if (hud != null && hud.handleMouseClicked(dragEvent, doubled)) {
            cir.setReturnValue((Object)true);
            return;
        }
        if (ElementManager.getInstance().handleMouseClicked(dragEvent)) {
            cir.setReturnValue((Object)true);
        }
    }

    @Inject(method={"removed()V"}, at={@At(value="HEAD")}, require=0)
    private void cataclysm$cancelDragOnRemoved(CallbackInfo ci) {
        Animations.resetChatState();
        ElementManager.getInstance().cancelActiveElement();
    }

    @Inject(method={"close()V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$cancelDragOnClose(CallbackInfo ci) {
        if (Animations.deferChatClose()) {
            ci.cancel();
            return;
        }
        ElementManager.getInstance().cancelActiveElement();
    }

    @Inject(method={"render(Lnet/minecraft/DrawContext;IIF)V"}, at={@At(value="HEAD")}, require=0)
    private void cataclysm$animateChatStart(DrawContext graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        this.cataclysm$chatAnimated = false;
        if (!Animations.chatEnabled()) {
            return;
        }
        graphics.getMatrices().pushMatrix();
        graphics.getMatrices().translate(0.0f, Animations.chatOffset());
        this.cataclysm$chatAnimated = true;
    }

    @Inject(method={"render(Lnet/minecraft/DrawContext;IIF)V"}, at={@At(value="TAIL")}, require=0)
    private void cataclysm$animateChatEnd(DrawContext graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        if (this.cataclysm$chatAnimated) {
            graphics.getMatrices().popMatrix();
            this.cataclysm$chatAnimated = false;
        }
    }

    @Unique
    private Click cataclysm$toDragEvent(Click event) {
        float scale = Render2DCoordinateSpace.guiIndependentScale();
        if (Math.abs(scale - 1.0f) <= 1.0E-4f) {
            return event;
        }
        MouseInput info = new MouseInput(event.button(), event.comp_4797());
        return new Click(event.comp_4798() / (double)scale, event.comp_4799() / (double)scale, info);
    }
}

