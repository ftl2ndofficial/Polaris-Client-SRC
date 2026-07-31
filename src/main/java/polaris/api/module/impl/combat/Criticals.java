package polaris.api.module.impl.combat;

import com.adl.nativeprotect.Native;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.block.Blocks;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.client.MinecraftClient;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.AttackEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.aura.AngleConnection;
import polaris.api.settings.impl.ModeSetting;

public class Criticals
extends Module {
    private static Criticals instance;
    private final ModeSetting mode = this.register(new ModeSetting("Mode", "Critical bypass mode.", "ReallyWorld", "ReallyWorld"));

    public Criticals() {
        super("Criticals", "Forces critical hits.", ModuleCategory.COMBAT);
        instance = this;
    }

    public static Criticals getInstance() {
        return instance;
    }

    @SubscribeEvent
    @Native
    private void onAttack(AttackEvent event) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null || client.player.isTouchingWater() || !this.mode.is("ReallyWorld")) {
            return;
        }
        if (!client.world.getBlockState(client.player.getBlockPos()).isOf(Blocks.COBWEB)) {
            return;
        }
        if (!client.player.isOnGround() && client.player.fallDistance == 0.0) {
            client.player.fallDistance = Criticals.random(1.0E-5f, 1.0E-4f);
            client.player.networkHandler.sendPacket((Packet)new PlayerMoveC2SPacket.Full(client.player.getX(), client.player.getY() - client.player.fallDistance, client.player.getZ(), AngleConnection.INSTANCE.getPacketYaw(), AngleConnection.INSTANCE.getPacketPitch(), false, false));
        }
    }

    private static float random(float min, float max) {
        return (float)ThreadLocalRandom.current().nextDouble(min, max);
    }
}

