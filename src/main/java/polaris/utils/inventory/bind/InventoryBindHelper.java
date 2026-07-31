package polaris.utils.inventory.bind;

import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;
import polaris.api.events.impl.HotBarScrollEvent;
import polaris.api.settings.bind.InputType;
import polaris.api.settings.bind.KeyBind;
import polaris.api.settings.impl.BindSetting;

public final class InventoryBindHelper {
    public static final int SCROLL_UP_BIND = 1000;
    public static final int SCROLL_DOWN_BIND = 1001;
    public static final int MIDDLE_MOUSE_BIND = 1002;

    private InventoryBindHelper() {
    }

    public static boolean isHeld(MinecraftClient mc, BindSetting bind) {
        if (mc == null || mc.getWindow() == null || bind == null) {
            return false;
        }
        KeyBind keyBind = (KeyBind)bind.getValue();
        if (keyBind == null || !keyBind.isBound()) {
            return false;
        }
        if (keyBind.getCode() == 1002) {
            return GLFW.glfwGetMouseButton((long)mc.getWindow().getHandle(), (int)2) == 1;
        }
        return keyBind.isDown(mc.getWindow().getHandle());
    }

    public static boolean matchesScroll(HotBarScrollEvent event, BindSetting bind) {
        if (event == null || bind == null) {
            return false;
        }
        KeyBind keyBind = (KeyBind)bind.getValue();
        if (keyBind == null || keyBind.getType() != InputType.NONE) {
            return false;
        }
        if (keyBind.getCode() == 1000 && event.getVertical() > 0.0) {
            return true;
        }
        return keyBind.getCode() == 1001 && event.getVertical() < 0.0;
    }
}

