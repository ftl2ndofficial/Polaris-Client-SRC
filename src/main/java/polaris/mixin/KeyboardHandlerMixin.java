package polaris.mixin;

import net.minecraft.client.input.KeyInput;
import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.api.events.impl.KeyEvent;
import polaris.manager.Manager;
import polaris.screens.EmotionWheelScreen;

@Mixin(value={Keyboard.class})
public abstract class KeyboardHandlerMixin {
    @Shadow
    @Final
    private MinecraftClient client;

    @Inject(method={"onKey(JILnet/minecraft/KeyInput;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void cataclysm$toggleClickGui(long window, int action, KeyInput event, CallbackInfo ci) {
        boolean allowGuiBind = action == 1 && (event.comp_4795() == 344 || event.comp_4795() == 345);
        boolean emotionWheelOpen = this.client.currentScreen instanceof EmotionWheelScreen;
        if (event.comp_4795() != -1 && window == this.client.getWindow().getHandle() && (this.client.currentScreen == null || allowGuiBind || emotionWheelOpen)) {
            Manager.postEvent(new KeyEvent(this.client.currentScreen, InputUtil.Type.KEYSYM, event.comp_4795(), action));
        }
        if (action == 1 && Manager.handleClickGuiKeyPressed(this.client, event.comp_4795())) {
            ci.cancel();
        }
    }
}

