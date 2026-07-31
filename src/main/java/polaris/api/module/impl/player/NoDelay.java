package polaris.api.module.impl.player;

import net.minecraft.item.Items;
import net.minecraft.client.MinecraftClient;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.mixin.accessor.LivingEntityAccessor;
import polaris.mixin.accessor.MinecraftAccessor;
import polaris.mixin.accessor.MultiPlayerGameModeAccessor;

public final class NoDelay
extends Module {
    private static NoDelay instance;
    private final MultiModeSetting ignoreSetting = this.register(new MultiModeSetting("Type", "Client delays to remove.", new String[]{"Jump", "Right Click", "Break Delay", "Experience Bottle"}, "Jump", "Experience Bottle"));

    public NoDelay() {
        super("No Delay", "Removes selected client delays.", ModuleCategory.PLAYER);
        instance = this;
    }

    public static NoDelay getInstance() {
        return instance;
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player == null) {
            return;
        }
        if (this.ignoreSetting.isSelected("Break Delay") && client.interactionManager != null) {
            ((MultiPlayerGameModeAccessor)client.interactionManager).cataclysm$setDestroyDelay(0);
        }
        if (this.ignoreSetting.isSelected("Jump")) {
            ((LivingEntityAccessor)client.player).cataclysm$setJumpingCooldown(0);
        }
        if (this.shouldBypassItemUseCooldown()) {
            ((MinecraftAccessor)client).cataclysm$setRightClickDelay(0);
        }
    }

    public boolean shouldBypassItemUseCooldown() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!this.isEnabled() || client.player == null) {
            return false;
        }
        if (this.ignoreSetting.isSelected("Right Click")) {
            return true;
        }
        return this.shouldBypassExperienceBottleUse();
    }

    public boolean shouldBypassExperienceBottleUse() {
        MinecraftClient client = MinecraftClient.getInstance();
        return this.isEnabled() && client.player != null && this.ignoreSetting.isSelected("Experience Bottle") && (client.player.getMainHandStack().getItem() == Items.EXPERIENCE_BOTTLE || client.player.getOffHandStack().getItem() == Items.EXPERIENCE_BOTTLE);
    }
}

