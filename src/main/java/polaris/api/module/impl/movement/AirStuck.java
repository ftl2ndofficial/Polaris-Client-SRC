package polaris.api.module.impl.movement;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.client.MinecraftClient;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.InputEvent;
import polaris.api.events.impl.PacketEvent;
import polaris.api.events.impl.PlayerTravelEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;

public class AirStuck
extends Module {
    private static final double RELEASE_FALL_VELOCITY = -0.0784;
    private Vec3d stuckPosition;

    public AirStuck() {
        super("AirStuck", "Air Stuck", ModuleCategory.MOVEMENT);
    }

    @Override
    protected void onEnable() {
        this.capturePosition();
        this.freezePlayer();
    }

    @Override
    protected void onDisable() {
        this.releasePlayer();
        this.stuckPosition = null;
    }

    @Override
    public void onTick(MinecraftClient client) {
        this.freezePlayer();
    }

    @SubscribeEvent
    private void onPreTick(TickEvent.Pre event) {
        this.freezePlayer();
    }

    @SubscribeEvent
    private void onInput(InputEvent event) {
        event.inputNone();
    }

    @SubscribeEvent
    private void onTravel(PlayerTravelEvent event) {
        if (!event.isPre()) {
            return;
        }
        this.freezePlayer();
        event.setMotion(Vec3d.ZERO);
        event.setCancelled(true);
    }

    @SubscribeEvent
    private void onPacket(PacketEvent event) {
        if (event.isSend() && event.getPacket() instanceof PlayerMoveC2SPacket) {
            event.setCancelled(true);
        }
    }

    private void freezePlayer() {
        if (AirStuck.mc.player == null || AirStuck.mc.world == null) {
            this.stuckPosition = null;
            return;
        }
        if (this.stuckPosition == null) {
            this.capturePosition();
        }
        AirStuck.mc.player.setVelocity(Vec3d.ZERO);
        AirStuck.mc.player.setPosition(this.stuckPosition.x, this.stuckPosition.y, this.stuckPosition.z);
        AirStuck.mc.player.setSprinting(false);
        AirStuck.mc.player.fallDistance = 0.0;
    }

    private void capturePosition() {
        if (AirStuck.mc.player != null) {
            this.stuckPosition = AirStuck.mc.player.getEntityPos();
        }
    }

    private void releasePlayer() {
        if (AirStuck.mc.player == null || AirStuck.mc.world == null) {
            return;
        }
        double fallVelocity = Math.min(AirStuck.mc.player.getVelocity().y, -0.0784);
        double releaseMoveY = this.getReleaseMoveY(fallVelocity);
        if (releaseMoveY != 0.0) {
            AirStuck.mc.player.setPosition(AirStuck.mc.player.getX(), AirStuck.mc.player.getY() + releaseMoveY, AirStuck.mc.player.getZ());
        }
        AirStuck.mc.player.setVelocity(0.0, fallVelocity, 0.0);
        AirStuck.mc.player.setSprinting(false);
    }

    private double getReleaseMoveY(double moveY) {
        Box movedBox = AirStuck.mc.player.getBoundingBox().offset(0.0, moveY, 0.0);
        return AirStuck.mc.world.isSpaceEmpty((Entity)AirStuck.mc.player, movedBox) ? moveY : 0.0;
    }
}

