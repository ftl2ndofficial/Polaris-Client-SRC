package polaris.api.settings.bind;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Locale;
import java.util.Objects;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;
import polaris.api.settings.bind.InputType;

public final class KeyBind {
    public static final KeyBind NONE = new KeyBind(InputType.NONE, -1);
    private final InputType type;
    private final int code;

    private KeyBind(InputType type, int code) {
        this.type = type == null ? InputType.NONE : type;
        this.code = code;
    }

    public static KeyBind keyboard(int key) {
        return key < 0 ? NONE : new KeyBind(InputType.KEYBOARD, key);
    }

    public static KeyBind mouse(int button) {
        return button < 0 ? NONE : new KeyBind(InputType.MOUSE, button);
    }

    public static KeyBind of(InputType type, int code) {
        return switch (type == null ? InputType.NONE : type) {
            default -> throw new MatchException(null, null);
            case InputType.KEYBOARD -> KeyBind.keyboard(code);
            case InputType.MOUSE -> KeyBind.mouse(code);
            case InputType.NONE -> NONE;
        };
    }

    public InputType getType() {
        return this.type;
    }

    public int getCode() {
        return this.code;
    }

    public boolean isBound() {
        return this.type != InputType.NONE && this.code >= 0;
    }

    public boolean isDown(long windowHandle) {
        MinecraftClient minecraft = MinecraftClient.getInstance();
        if (minecraft != null && minecraft.currentScreen != null) {
            return false;
        }
        return switch (this.type) {
            default -> throw new MatchException(null, null);
            case InputType.KEYBOARD -> {
                if (GLFW.glfwGetKey((long)windowHandle, (int)this.code) == 1) {
                    yield true;
                }
                yield false;
            }
            case InputType.MOUSE -> {
                if (GLFW.glfwGetMouseButton((long)windowHandle, (int)this.code) == 1) {
                    yield true;
                }
                yield false;
            }
            case InputType.NONE -> false;
        };
    }

    public String getDisplayName() {
        if (!this.isBound()) {
            return "None";
        }
        if (this.type == InputType.MOUSE) {
            return switch (this.code) {
                case 0 -> "MOUSE 1";
                case 1 -> "MOUSE 2";
                case 2 -> "MOUSE 3";
                default -> "MOUSE " + (this.code + 1);
            };
        }
        return switch (this.code) {
            case 340 -> "L SHIFT";
            case 344 -> "R SHIFT";
            case 341 -> "L CTRL";
            case 345 -> "R CTRL";
            case 342 -> "L ALT";
            case 346 -> "R ALT";
            case 32 -> "SPACE";
            case 258 -> "TAB";
            case 257, 335 -> "ENTER";
            case 280 -> "CAPS";
            case 265 -> "UP";
            case 264 -> "DOWN";
            case 263 -> "LEFT";
            case 262 -> "RIGHT";
            case 260 -> "INSERT";
            case 261 -> "DELETE";
            case 268 -> "HOME";
            case 269 -> "END";
            case 266 -> "PAGE UP";
            case 267 -> "PAGE DOWN";
            default -> KeyBind.keyboardName(this.code);
        };
    }

    public JsonObject toJson() {
        JsonObject object = new JsonObject();
        object.addProperty("type", this.type.name().toLowerCase(Locale.ROOT));
        object.addProperty("code", (Number)this.code);
        object.addProperty("name", this.getDisplayName());
        return object;
    }

    public static KeyBind fromJson(JsonElement element) {
        InputType type;
        if (element == null || !element.isJsonObject()) {
            return NONE;
        }
        JsonObject object = element.getAsJsonObject();
        String typeName = object.has("type") ? object.get("type").getAsString() : "none";
        int code = object.has("code") ? object.get("code").getAsInt() : -1;
        try {
            type = InputType.valueOf(typeName.toUpperCase(Locale.ROOT));
        }
        catch (IllegalArgumentException ignored) {
            type = InputType.NONE;
        }
        return KeyBind.of(type, code);
    }

    private static String keyboardName(int key) {
        String name = GLFW.glfwGetKeyName((int)key, (int)-1);
        if (name != null && !name.isBlank()) {
            return name.toUpperCase(Locale.ROOT);
        }
        if (key >= 290 && key <= 314) {
            return "F" + (key - 290 + 1);
        }
        return "KEY " + key;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof KeyBind)) {
            return false;
        }
        KeyBind keyBind = (KeyBind)object;
        return this.code == keyBind.code && this.type == keyBind.type;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.type, this.code});
    }
}

