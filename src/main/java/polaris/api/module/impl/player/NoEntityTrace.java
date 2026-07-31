package polaris.api.module.impl.player;

import java.util.Locale;
import net.minecraft.item.ItemStack;
import net.minecraft.client.MinecraftClient;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;

public final class NoEntityTrace
extends Module {
    private static NoEntityTrace instance;
    private final BooleanSetting noSword = this.register(new BooleanSetting("Disable With Sword", "Do not ignore entities while holding sword.", true));

    public NoEntityTrace() {
        super("No Entity Trace", "Ignores entities while raycasting blocks.", ModuleCategory.PLAYER);
        instance = this;
    }

    public static NoEntityTrace getInstance() {
        return instance;
    }

    public boolean shouldIgnoreEntityTrace() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!this.isEnabled() || client.player == null) {
            return false;
        }
        if (!((Boolean)this.noSword.getValue()).booleanValue()) {
            return true;
        }
        ItemStack stack = client.player.getMainHandStack();
        String key = stack.getItem().getTranslationKey().toLowerCase(Locale.ROOT);
        return !key.contains("sword");
    }
}

