package polaris.api.module.impl.movement;

import net.minecraft.client.util.Window;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.screens.clickgui.ClickGui;

public final class AutoSprint
extends Module {
    public AutoSprint() {
        super("Auto Sprint", "Keeps sprint enabled while moving.", ModuleCategory.MOVEMENT);
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player == null || client.options == null || client.getWindow() == null) {
            return;
        }
        if (client.currentScreen != null) {
            boolean movingInClickGui = client.currentScreen instanceof ClickGui && (this.isPressed(client, client.options.forwardKey) || this.isPressed(client, client.options.backKey) || this.isPressed(client, client.options.leftKey) || this.isPressed(client, client.options.rightKey));
            client.options.sprintKey.setPressed(movingInClickGui);
            if (client.player.isSprinting() != movingInClickGui) {
                client.player.setSprinting(movingInClickGui);
            }
            return;
        }
        boolean moving = this.isPressed(client, client.options.forwardKey) || this.isPressed(client, client.options.backKey) || this.isPressed(client, client.options.leftKey) || this.isPressed(client, client.options.rightKey);
        client.options.sprintKey.setPressed(moving);
        if (!moving && client.currentScreen != null && client.player.isSprinting()) {
            client.player.setSprinting(false);
        }
    }

    private boolean isPressed(MinecraftClient client, KeyBinding key) {
        InputUtil.Key inputKey = InputUtil.fromTranslationKey((String)key.getBoundKeyTranslationKey());
        long handle = client.getWindow().getHandle();
        return switch (inputKey.getCategory()) {
            case InputUtil.Type.KEYSYM -> InputUtil.isKeyPressed((Window)client.getWindow(), (int)inputKey.getCode());
            case InputUtil.Type.MOUSE -> {
                if (GLFW.glfwGetMouseButton((long)handle, (int)inputKey.getCode()) == 1) {
                    yield true;
                }
                yield false;
            }
            default -> false;
        };
    }
}

