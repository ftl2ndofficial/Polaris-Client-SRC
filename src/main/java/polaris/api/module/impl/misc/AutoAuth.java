package polaris.api.module.impl.misc;

import java.util.Locale;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.PacketEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.StringSetting;

public final class AutoAuth
extends Module {
    private final StringSetting password = this.register(new StringSetting("Password", "Server auth password.", "cataclysmPass123", 64));

    public AutoAuth() {
        super("Auto Auth", "Automatically sends /login and /register commands.", ModuleCategory.MISC);
    }

    @SubscribeEvent
    private void onPacket(PacketEvent event) {
        String pass;
        if (!event.isReceive() || AutoAuth.mc.player == null || AutoAuth.mc.world == null || AutoAuth.mc.player.networkHandler == null) {
            return;
        }
        Packet<?> packet2 = event.getPacket();
        if (!(packet2 instanceof GameMessageS2CPacket)) {
            return;
        }
        GameMessageS2CPacket packet = (GameMessageS2CPacket)packet2;
        String string = pass = this.password.getValue() == null ? "" : ((String)this.password.getValue()).trim();
        if (pass.length() < 4) {
            return;
        }
        String message = packet.comp_763().getString().toLowerCase(Locale.ROOT);
        if (message.contains("\u0432\u043e\u0439\u0434\u0438\u0442\u0435") || message.contains("/login")) {
            AutoAuth.mc.player.networkHandler.sendChatCommand("login " + pass);
            return;
        }
        if (message.contains("\u0437\u0430\u0440\u0435\u0433\u0438\u0441\u0442\u0440\u0438\u0440\u0443\u0439\u0442\u0435\u0441\u044c") || message.contains("\u0440\u0435\u0433\u0438\u0441\u0442\u0440\u0430\u0446\u0438\u044f") || message.contains("/reg")) {
            AutoAuth.mc.player.networkHandler.sendChatCommand("reg " + pass + " " + pass);
        }
    }
}

