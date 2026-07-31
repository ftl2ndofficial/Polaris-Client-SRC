package polaris.screens.clickgui.dropdown;

import org.lwjgl.glfw.GLFW;
import polaris.api.settings.bind.InputType;
import polaris.api.settings.bind.KeyBind;

public final class KeyDisplayHelper {
    private KeyDisplayHelper() {
    }

    public static String getShortKeyName(KeyBind bind) {
        if (bind == null || !bind.isBound()) {
            return "N";
        }
        return KeyDisplayHelper.getShortKeyName(bind.getType(), bind.getCode());
    }

    public static String getShortKeyName(InputType type, int code) {
        if (type == InputType.NONE || code < 0) {
            return "N";
        }
        if (type == InputType.MOUSE) {
            return switch (code) {
                case 0 -> "LMB";
                case 1 -> "RMB";
                case 2 -> "MMB";
                default -> "M" + (code + 1);
            };
        }
        return switch (code) {
            case 340, 344 -> "SHIFT";
            case 341, 345 -> "CTRL";
            case 342, 346 -> "ALT";
            case 32 -> "SPC";
            case 258 -> "TAB";
            case 257, 335 -> "ENT";
            case 259 -> "BSPC";
            case 261 -> "DEL";
            case 256 -> "ESC";
            case 265 -> "UP";
            case 264 -> "DOWN";
            case 263 -> "LEFT";
            case 262 -> "RIGHT";
            default -> KeyDisplayHelper.shortKeyboardName(code);
        };
    }

    private static String shortKeyboardName(int key) {
        String name = GLFW.glfwGetKeyName((int)key, (int)-1);
        if (name != null && !name.isBlank()) {
            return name.toUpperCase();
        }
        if (key >= 290 && key <= 314) {
            return "F" + (key - 290 + 1);
        }
        return String.valueOf(key);
    }
}

