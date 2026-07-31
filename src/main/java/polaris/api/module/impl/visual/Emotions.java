package polaris.api.module.impl.visual;

import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.bind.KeyBind;
import polaris.api.settings.impl.BindSetting;
import polaris.emotions.EmotionWheelManager;

public class Emotions
extends Module {
    private static Emotions instance;
    private final BindSetting wheelBind = this.register(new BindSetting("\u041a\u043e\u043b\u0435\u0441\u043e \u044d\u043c\u043e\u0446\u0438\u0439", "\u0423\u0434\u0435\u0440\u0436\u0438\u0432\u0430\u0439, \u0447\u0442\u043e\u0431\u044b \u043e\u0442\u043a\u0440\u044b\u0442\u044c \u043a\u043e\u043b\u0435\u0441\u043e \u0432\u044b\u0431\u043e\u0440\u0430 \u044d\u043c\u043e\u0446\u0438\u0438.", KeyBind.keyboard(86)));

    public Emotions() {
        super("Emotions", "Emotion wheel with animated player poses.", ModuleCategory.VISUAL);
        instance = this;
        this.setEnabled(true);
    }

    public static Emotions getInstance() {
        return instance;
    }

    public BindSetting getWheelBind() {
        return this.wheelBind;
    }

    @Override
    protected void onDisable() {
        EmotionWheelManager manager = EmotionWheelManager.getInstance();
        if (manager != null) {
            manager.closeWheel(true);
        }
    }
}

