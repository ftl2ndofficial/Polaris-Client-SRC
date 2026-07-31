package polaris.api.module.impl.misc;

import java.util.Locale;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.Text;
import net.minecraft.text.MutableText;
import net.minecraft.network.packet.s2c.play.DeathMessageS2CPacket;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.PacketEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;

public final class DeathCoords
extends Module {
    public DeathCoords() {
        super("Death Coords", "Prints death coordinates to chat.", ModuleCategory.MISC);
    }

    @SubscribeEvent
    private void onPacket(PacketEvent event) {
        if (!event.isReceive() || DeathCoords.mc.player == null || DeathCoords.mc.world == null) {
            return;
        }
        if (!(event.getPacket() instanceof DeathMessageS2CPacket)) {
            return;
        }
        String coords = String.format(Locale.ROOT, "%.0f %.0f %.0f", DeathCoords.mc.player.getX(), DeathCoords.mc.player.getY(), DeathCoords.mc.player.getZ());
        MutableText text = Text.literal((String)coords).styled(style -> style.withClickEvent((ClickEvent)new ClickEvent.CopyToClipboard(coords)));
        DeathCoords.mc.player.sendMessage((Text)text, false);
    }
}

