package polaris.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.Click;
import net.minecraft.client.input.MouseInput;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.api.drag.core.ElementManager;
import polaris.api.events.impl.HotBarScrollEvent;
import polaris.api.events.impl.KeyEvent;
import polaris.api.events.impl.MouseRotationEvent;
import polaris.manager.Manager;
import polaris.screens.clickgui.ClickGui;
import polaris.screens.clickgui.impl.ClickGuiController;
import polaris.utils.modules.warden.rotation.FreeLookController;
import polaris.utils.render.ui.Render2DCoordinateSpace;

@Mixin(value={Mouse.class})
public class MouseMixin {
    @Shadow
    @Final
    private MinecraftClient client;

    @Inject(method={"onMouseButton(JLnet/minecraft/MouseInput;I)V"}, at={@At(value="HEAD")})
    private void cataclysm$onMouseButton(long window, MouseInput buttonInfo, int action, CallbackInfo ci) {
        int button = buttonInfo.comp_4801();
        if (button != -1 && window == this.client.getWindow().getHandle()) {
            if (this.client.currentScreen == null) {
                Manager.postEvent(new KeyEvent(this.client.currentScreen, InputUtil.Type.MOUSE, button, action));
            }
            if (action == 0 && this.client.currentScreen instanceof ChatScreen) {
                Click event = new Click(this.client.mouse.getScaledX(this.client.getWindow()), this.client.mouse.getScaledY(this.client.getWindow()), buttonInfo);
                ElementManager.getInstance().handleMouseReleased(MouseMixin.cataclysm$toDragEvent(event));
            }
        }
    }

    @Inject(method={"onMouseScroll(JDD)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void cataclysm$onMouseScroll(long window, double horizontal, double vertical, CallbackInfo ci) {
        if (window == this.client.getWindow().getHandle() && this.client.currentScreen instanceof ClickGui) {
            double mouseX = this.client.mouse.getScaledX(this.client.getWindow());
            double mouseY = this.client.mouse.getScaledY(this.client.getWindow());
            ClickGuiController.mouseScrolled(mouseX, mouseY, horizontal, vertical);
            ci.cancel();
            return;
        }
        if (window == this.client.getWindow().getHandle() && this.client.currentScreen != null) {
            return;
        }
        HotBarScrollEvent event = Manager.postEvent(new HotBarScrollEvent(horizontal, vertical));
        if (event.isCancelled()) {
            ci.cancel();
        }
    }

    @WrapOperation(method={"updateMouse(D)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/ClientPlayerEntity;changeLookDirection(DD)V")}, require=0)
    private void cataclysm$modifyMouseRotationInput(ClientPlayerEntity player, double cursorDeltaX, double cursorDeltaY, Operation<Void> original) {
        MouseRotationEvent event = Manager.postEvent(new MouseRotationEvent((float)cursorDeltaX, (float)cursorDeltaY));
        if (event.isCancelled()) {
            return;
        }
        double dx = event.getCursorDeltaX();
        double dy = event.getCursorDeltaY();
        if (FreeLookController.redirectsMouse()) {
            FreeLookController.applyMouseDelta(dx, dy);
            return;
        }
        if (FreeLookController.captureMouse) {
            FreeLookController.applyMouseDelta(dx, dy);
        }
        original.call(new Object[]{player, dx, dy});
    }

    @Unique
    private static Click cataclysm$toDragEvent(Click event) {
        float scale = Render2DCoordinateSpace.guiIndependentScale();
        if (Math.abs(scale - 1.0f) <= 1.0E-4f) {
            return event;
        }
        MouseInput info = new MouseInput(event.button(), event.comp_4797());
        return new Click(event.comp_4798() / (double)scale, event.comp_4799() / (double)scale, info);
    }
}

