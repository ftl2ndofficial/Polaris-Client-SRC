package polaris.mixin;

import net.minecraft.text.ClickEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.api.command.CommandManager;
import polaris.utils.string.chat.ChatMessage;

@Mixin(value={Screen.class})
public class ScreenMixin {
    @Inject(method={"handleBasicClickEvent(Lnet/minecraft/ClickEvent;Lnet/minecraft/MinecraftClient;Lnet/minecraft/Screen;)V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private static void cataclysm$handleClientClickEvent(ClickEvent clickEvent, MinecraftClient client, Screen screen, CallbackInfo ci) {
        if (clickEvent instanceof ClickEvent.CopyToClipboard) {
            ClickEvent.CopyToClipboard copyToClipboard = (ClickEvent.CopyToClipboard)clickEvent;
            String value = copyToClipboard.comp_3503();
            if (client != null && client.keyboard != null && value != null && !value.isEmpty()) {
                client.keyboard.setClipboard(value);
                ChatMessage.brandmessage("Copied to clipboard.");
                ci.cancel();
                return;
            }
        }
        if (clickEvent instanceof ClickEvent.RunCommand) {
            ClickEvent.RunCommand runCommand = (ClickEvent.RunCommand)clickEvent;
            String command = runCommand.comp_3506();
            CommandManager manager = CommandManager.getInstance();
            if (manager != null && command != null && command.startsWith(manager.getPrefix())) {
                manager.execute(command.substring(manager.getPrefix().length()));
                ci.cancel();
            }
        }
    }
}

