package polaris.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import polaris.api.module.impl.visual.ShaderChams;
import polaris.screens.mainmenu.CustomMultiplayerScreen;
import polaris.screens.mainmenu.MainMenuScreen;
import polaris.screens.mainmenu.loading.LoadingScreen;
import polaris.utils.window.WindowStyle;

@Mixin(value={MinecraftClient.class})
public abstract class MinecraftMixin {
    @Inject(method={"hasOutline(Lnet/minecraft/Entity;)Z"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$shaderChamsGlow(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (ShaderChams.shouldForceGlow(entity)) {
            cir.setReturnValue((Object)true);
        }
    }

    @Inject(method={"onResolutionChanged()V"}, at={@At(value="TAIL")})
    private void applyDarkMode(CallbackInfo ci) {
        MinecraftMixin.applyWindowTitle();
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null && client.getWindow() != null) {
            WindowStyle.setDarkMode(client.getWindow().getHandle(), true);
        }
    }

    @Inject(method={"updateWindowTitle()V"}, at={@At(value="TAIL")})
    private void applyCustomTitle(CallbackInfo ci) {
        MinecraftMixin.applyWindowTitle();
    }

    @Inject(method={"setScreen(Lnet/minecraft/Screen;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void polaris$replaceTitleScreen(Screen screen, CallbackInfo ci) {
        MinecraftClient self = (MinecraftClient)this;
        if (screen instanceof TitleScreen && !(screen instanceof MainMenuScreen) && !(screen instanceof LoadingScreen)) {
            if (!LoadingScreen.COMPLETED) {
                self.setScreen((Screen)new LoadingScreen());
            } else {
                self.setScreen((Screen)new MainMenuScreen());
            }
            ci.cancel();
            return;
        }
        if (screen instanceof MultiplayerScreen && !(screen instanceof CustomMultiplayerScreen)) {
            MainMenuScreen parent;
            try {
                parent = self.currentScreen instanceof MainMenuScreen || self.currentScreen instanceof CustomMultiplayerScreen ? self.currentScreen : new MainMenuScreen();
            }
            catch (Throwable ignored) {
                parent = new MainMenuScreen();
            }
            self.setScreen((Screen)new CustomMultiplayerScreen(parent != null ? parent : new MainMenuScreen()));
            ci.cancel();
        }
    }

    private static void applyWindowTitle() {
        String user;
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.getWindow() == null) {
            return;
        }
        String string = user = client.getSession() == null ? "User" : client.getSession().getUsername();
        if (user == null || user.isBlank()) {
            user = "User";
        }
        client.getWindow().setTitle("Polaris Client - (" + user + ")");
    }
}

