package polaris.utils.inventory.item;

import java.lang.runtime.SwitchBootstraps;
import java.util.Objects;
import net.minecraft.util.Hand;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
import net.minecraft.network.packet.c2s.play.ClientStatusC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import polaris.IMinecraft;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.PacketEvent;
import polaris.utils.inventory.interaction.PlayerInteractionHelper;

public class ItemToolkit
implements IMinecraft {
    public static final ItemToolkit INSTANCE = new ItemToolkit();
    private boolean useItem;
    private boolean releaseItem = true;

    private ItemToolkit() {
    }

    public boolean isUseItem() {
        return this.useItem;
    }

    public void setUseItem(boolean useItem) {
        this.useItem = useItem;
    }

    public boolean isReleaseItem() {
        return this.releaseItem;
    }

    public void setReleaseItem(boolean releaseItem) {
        this.releaseItem = releaseItem;
    }

    @SubscribeEvent
    public void onPacket(PacketEvent event) {
        Packet<?> packet;
        Packet<?> packet2 = packet = event.getPacket();
        Objects.requireNonNull(packet2);
        Packet<?> packet3 = packet2;
        int n = 0;
        block6: while (true) {
            switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{PlayerActionC2SPacket.class, ClientStatusC2SPacket.class, PlayerRespawnS2CPacket.class, GameJoinS2CPacket.class}, packet3, n)) {
                case 0: {
                    PlayerActionC2SPacket actionPacket = (PlayerActionC2SPacket)packet3;
                    if (actionPacket.getAction() != PlayerActionC2SPacket.Action.RELEASE_USE_ITEM) {
                        n = 1;
                        continue block6;
                    }
                    this.releaseItem = true;
                    break block6;
                }
                case 1: {
                    ClientStatusC2SPacket statusPacket = (ClientStatusC2SPacket)packet3;
                    if (statusPacket.getMode() != ClientStatusC2SPacket.Mode.PERFORM_RESPAWN) {
                        n = 2;
                        continue block6;
                    }
                    this.releaseItem = true;
                    break block6;
                }
                case 2: {
                    PlayerRespawnS2CPacket ignored = (PlayerRespawnS2CPacket)packet3;
                    this.releaseItem = true;
                    break block6;
                }
                case 3: {
                    GameJoinS2CPacket ignored = (GameJoinS2CPacket)packet3;
                    this.releaseItem = true;
                    break block6;
                }
            }
            break;
        }
    }

    public void useHand(Hand hand) {
        if (ItemToolkit.mc.player == null || ItemToolkit.mc.interactionManager == null || hand == null) {
            return;
        }
        if (this.releaseItem) {
            PlayerInteractionHelper.interactItem(hand);
            this.releaseItem = false;
        }
        this.useItem = true;
    }
}

