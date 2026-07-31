package polaris.api.module.impl.misc;

import java.util.Locale;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.PacketEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;
import polaris.utils.repository.friend.FriendUtils;

public final class AutoTpAccept
extends Module {
    private static final String[] TELEPORT_MESSAGES = new String[]{"has requested teleport", "\u043f\u0440\u043e\u0441\u0438\u0442 \u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0438\u0440\u043e\u0432\u0430\u0442\u044c\u0441\u044f", "\u0445\u043e\u0447\u0435\u0442 \u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0438\u0440\u043e\u0432\u0430\u0442\u044c\u0441\u044f \u043a \u0432\u0430\u043c", "\u043f\u0440\u043e\u0441\u0438\u0442 \u043a \u0432\u0430\u043c \u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0438\u0440\u043e\u0432\u0430\u0442\u044c\u0441\u044f"};
    private final BooleanSetting friendsOnly = this.register(new BooleanSetting("Only Friends", "Accept teleport requests only from friends.", false));
    private boolean canAccept;

    public AutoTpAccept() {
        super("Auto Accept", "Automatically accepts teleport requests.", ModuleCategory.MISC);
    }

    @Override
    protected void onEnable() {
        this.canAccept = false;
    }

    @Override
    protected void onDisable() {
        this.canAccept = false;
    }

    @SubscribeEvent
    private void onPacket(PacketEvent event) {
        String lower;
        Packet<?> packet2;
        if (!event.isReceive() || !((packet2 = event.getPacket()) instanceof GameMessageS2CPacket)) {
            return;
        }
        GameMessageS2CPacket packet = (GameMessageS2CPacket)packet2;
        if (this.isOverlay(packet)) {
            return;
        }
        String message = packet.comp_763().getString();
        String string = lower = message == null ? "" : message.toLowerCase(Locale.ROOT);
        if (!this.isTeleportMessage(lower)) {
            return;
        }
        this.canAccept = (Boolean)this.friendsOnly.getValue() == false || this.containsFriendName(lower);
    }

    @SubscribeEvent
    private void onTick(TickEvent event) {
        if (AutoTpAccept.mc.player == null || AutoTpAccept.mc.player.networkHandler == null || !this.canAccept) {
            return;
        }
        AutoTpAccept.mc.player.networkHandler.sendChatCommand("tpaccept");
        this.canAccept = false;
    }

    private boolean isTeleportMessage(String message) {
        for (String pattern : TELEPORT_MESSAGES) {
            if (!message.contains(pattern.toLowerCase(Locale.ROOT))) continue;
            return true;
        }
        return false;
    }

    private boolean containsFriendName(String message) {
        for (String friend : FriendUtils.friends()) {
            if (friend == null || !message.contains(friend.toLowerCase(Locale.ROOT))) continue;
            return true;
        }
        return false;
    }

    private boolean isOverlay(GameMessageS2CPacket packet) {
        try {
            return packet.comp_906();
        }
        catch (Throwable ignored) {
            return false;
        }
    }
}

