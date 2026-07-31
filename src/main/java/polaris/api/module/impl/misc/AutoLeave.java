package polaris.api.module.impl.misc;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.network.Network;
import polaris.utils.repository.friend.FriendUtils;

public final class AutoLeave
extends Module {
    private final ModeSetting leaveType = this.register(new ModeSetting("Leave Type", "Leave action.", "Disconnect", "Hub", "Disconnect"));
    private final MultiModeSetting triggers = this.register(new MultiModeSetting("Triggers", "Auto leave triggers.", new String[]{"Players", "Staff", "HP"}, "Players", "Staff"));
    private final NumberSetting distance = this.register(new NumberSetting("Max Distance", "Player trigger distance.", 10.0, 5.0, 40.0, 1.0));
    private final NumberSetting hp = this.register(new NumberSetting("Minimum HP", "Health trigger threshold.", 8.0, 1.0, 40.0, 1.0));

    public AutoLeave() {
        super("Auto Leave", "Leaves the server when selected danger triggers fire.", ModuleCategory.MISC);
        this.distance.visibleWhen(() -> this.triggers.isSelected("Players"));
        this.hp.visibleWhen(() -> this.triggers.isSelected("HP"));
    }

    @SubscribeEvent
    private void onTick(TickEvent event) {
        float health;
        if (AutoLeave.mc.player == null || AutoLeave.mc.world == null || mc.getNetworkHandler() == null) {
            return;
        }
        if (this.triggers.isSelected("HP") && (health = Network.getResolvedHealth((LivingEntity)AutoLeave.mc.player, true)) > 0.0f && health <= this.hp.getFloat()) {
            this.leave((Text)Text.literal((String)(" - HP dropped to " + Network.formatHealthValue(health))));
            return;
        }
        if (Network.isPvp()) {
            return;
        }
        if (this.triggers.isSelected("Players")) {
            for (PlayerEntity player : AutoLeave.mc.world.getPlayers()) {
                if (player == AutoLeave.mc.player || FriendUtils.isFriend((Entity)player) || AutoLeave.mc.player.distanceTo((Entity)player) >= this.distance.getFloat()) continue;
                this.leave((Text)player.getName().copy().append(" - appeared nearby " + Math.round(AutoLeave.mc.player.distanceTo((Entity)player)) + "m"));
                return;
            }
        }
    }

    private void leave(Text text) {
        if (mc.getNetworkHandler() == null) {
            return;
        }
        if (this.leaveType.is("Hub")) {
            mc.getNetworkHandler().sendChatCommand("hub");
        } else {
            mc.getNetworkHandler().getConnection().disconnect((Text)Text.of((String)"[Auto Leave]\n").copy().append(text));
        }
        this.setEnabled(false);
    }
}

