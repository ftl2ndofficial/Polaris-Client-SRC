package polaris.api.module.impl.movement;

import net.minecraft.client.util.InputUtil;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.KeyEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.bind.InputType;
import polaris.api.settings.bind.KeyBind;
import polaris.api.settings.impl.BindSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.sounds.SoundManager;

public final class ElytraTarget
extends Module {
    private static ElytraTarget instance;
    public static boolean shouldElytraTarget;
    private final NumberSetting elytraFindRange = this.register(new NumberSetting("\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f \u043d\u0430\u0432\u043e\u0434\u043a\u0438", "\u0414\u0430\u043b\u044c\u043d\u043e\u0441\u0442\u044c \u043f\u043e\u0438\u0441\u043a\u0430 \u0446\u0435\u043b\u0438 \u0432\u043e \u0432\u0440\u0435\u043c\u044f \u043f\u043e\u043b\u0435\u0442\u0430 \u043d\u0430 \u044d\u043b\u0438\u0442\u0440\u0435.", 32.0, 6.0, 64.0, 1.0));
    private final NumberSetting elytraForward = this.register(new NumberSetting("\u0417\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u043f\u0435\u0440\u0435\u0433\u043e\u043d\u0430", "\u0423\u043f\u0440\u0435\u0436\u0434\u0435\u043d\u0438\u0435 \u0446\u0435\u043b\u0438 \u0432\u043e \u0432\u0440\u0435\u043c\u044f \u044d\u043b\u0438\u0442\u0440\u0430 \u0442\u0430\u0440\u0433\u0435\u0442\u0430.", 3.0, 0.0, 6.0, 0.1));
    private final BindSetting forward = this.register(new BindSetting("\u041a\u043d\u043e\u043f\u043a\u0430 \u0432\u043a\u043b/\u0432\u044b\u043a\u043b \u043f\u0435\u0440\u0435\u0433\u043e\u043d\u0430", "", KeyBind.NONE));

    public ElytraTarget() {
        super("ElytraTarget", "Elytra Target", ModuleCategory.MOVEMENT);
        instance = this;
    }

    public static ElytraTarget getInstance() {
        return instance;
    }

    public static boolean isTargetingActive() {
        return instance != null && instance.isEnabled() && shouldElytraTarget;
    }

    @Override
    protected void onDisable() {
        shouldElytraTarget = false;
    }

    @SubscribeEvent
    private void onEventKey(KeyEvent event) {
        if (event.action() != 1 || !this.isKeyDown(event)) {
            return;
        }
        shouldElytraTarget = !shouldElytraTarget;
        SoundManager.playSound(shouldElytraTarget ? SoundManager.MODULE_ENABLE : SoundManager.MODULE_DISABLE, 1.0f, 1.0f);
    }

    public float getRange() {
        return this.elytraFindRange.getFloat();
    }

    public float getForward() {
        return this.elytraForward.getFloat();
    }

    private boolean isKeyDown(KeyEvent event) {
        KeyBind bind = (KeyBind)this.forward.getValue();
        if (!bind.isBound() || event.key() != bind.getCode()) {
            return false;
        }
        if (bind.getType() == InputType.KEYBOARD) {
            return event.type() == InputUtil.Type.KEYSYM;
        }
        if (bind.getType() == InputType.MOUSE) {
            return event.type() == InputUtil.Type.MOUSE;
        }
        return false;
    }
}

