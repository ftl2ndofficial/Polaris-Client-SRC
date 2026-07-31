package polaris.api.module.impl.movement;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.FireworkEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.aura.AngleConnection;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.NumberSetting;

public final class SuperFireWork
extends Module {
    private final ModeSetting modeSetting = this.register(new ModeSetting("Mode", "Firework boost mode.", "BravoHvH", "BravoHvH", "ReallyWorld", "PulseHVH", "Custom"));
    private final NumberSetting customSpeedSetting = this.register(new NumberSetting("Speed", "Custom firework speed.", 1.963, 1.5, 3.0, 0.001));
    private final BooleanSetting nearBoostSetting = this.register(new BooleanSetting("Near Boost", "Boosts when a player is close.", false));

    public SuperFireWork() {
        super("Super Fire Work", "Amplifies elytra firework boost.", ModuleCategory.MOVEMENT);
        this.customSpeedSetting.visibleWhen(() -> this.modeSetting.is("Custom"));
    }

    @SubscribeEvent
    private void onFirework(FireworkEvent event) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || !client.player.isGliding()) {
            return;
        }
        float yaw = AngleConnection.INSTANCE.getRotation().getYaw() % 360.0f;
        if (yaw < 0.0f) {
            yaw += 360.0f;
        }
        if (this.modeSetting.is("ReallyWorld")) {
            this.handleReallyWorldMode(event, yaw);
        } else if (this.modeSetting.is("BravoHvH")) {
            this.handleBravoHvHMode(client, event, yaw);
        } else if (this.modeSetting.is("PulseHVH")) {
            this.handlePulseHVHMode(client, event, yaw);
        } else if (this.modeSetting.is("Custom")) {
            this.handleCustomMode(client, event, yaw);
        }
    }

    private void handleReallyWorldMode(FireworkEvent event, float yaw) {
        float closestDiff = 180.0f;
        for (float diagonal : new float[]{45.0f, 135.0f, 225.0f, 315.0f}) {
            float diff = Math.abs(yaw - diagonal);
            if (!((diff = Math.min(diff, 360.0f - diff)) < closestDiff)) continue;
            closestDiff = diff;
        }
        double speedXZ = 1.5;
        double speedY = 1.5;
        if (closestDiff <= 4.0f) {
            speedXZ = 2.2;
        } else if (closestDiff <= 8.0f) {
            speedXZ = 2.06;
        } else if (closestDiff <= 12.0f) {
            speedXZ = 1.98;
        } else if (closestDiff <= 16.0f) {
            speedXZ = 1.87;
        } else if (closestDiff <= 20.0f) {
            speedXZ = 1.8;
        } else if (closestDiff <= 24.0f) {
            speedXZ = 1.74;
        } else if (closestDiff <= 28.0f) {
            speedXZ = 1.7;
        } else if (closestDiff <= 32.0f) {
            speedXZ = 1.65;
        } else if (closestDiff <= 36.0f) {
            speedXZ = 1.63;
        } else {
            speedXZ = 1.61;
            speedY = 1.61;
        }
        this.applyFireworkVelocity(event, speedXZ, speedY);
    }

    private void handleBravoHvHMode(MinecraftClient client, FireworkEvent event, float yaw) {
        double speedXZ;
        boolean diagonal = this.checkDiagonal(yaw, 16.0f);
        boolean nearPlayer = this.checkNearPlayer(client, 4.0f);
        double speedY = 1.66;
        if (diagonal) {
            speedXZ = 1.963;
        } else if (((Boolean)this.nearBoostSetting.getValue()).booleanValue() && nearPlayer) {
            speedXZ = 1.82;
            speedY = 1.67;
        } else {
            speedXZ = 1.675;
        }
        this.applyFireworkVelocity(event, speedXZ, speedY);
    }

    private void handlePulseHVHMode(MinecraftClient client, FireworkEvent event, float yaw) {
        double speedXZ;
        boolean diagonal = this.checkDiagonal(yaw, 16.0f);
        boolean nearPlayer = this.checkNearPlayer(client, 5.0f);
        double speedY = 1.66;
        if (diagonal) {
            speedXZ = 1.963;
        } else if (((Boolean)this.nearBoostSetting.getValue()).booleanValue() && nearPlayer) {
            speedXZ = 1.82;
            speedY = 1.67;
        } else {
            speedXZ = 1.675;
        }
        this.applyFireworkVelocity(event, speedXZ, speedY);
    }

    private void handleCustomMode(MinecraftClient client, FireworkEvent event, float yaw) {
        double speedXZ;
        boolean diagonal = this.checkDiagonal(yaw, 16.0f);
        boolean nearPlayer = this.checkNearPlayer(client, 5.0f);
        double speedY = 1.66;
        if (diagonal) {
            speedXZ = (Double)this.customSpeedSetting.getValue();
        } else if (((Boolean)this.nearBoostSetting.getValue()).booleanValue() && nearPlayer) {
            speedXZ = (Double)this.customSpeedSetting.getValue() - 0.1;
            speedY = 1.67;
        } else {
            speedXZ = 1.675;
        }
        this.applyFireworkVelocity(event, speedXZ, speedY);
    }

    private boolean checkDiagonal(float yaw, float threshold) {
        for (float diagonal : new float[]{45.0f, 135.0f, 225.0f, 315.0f}) {
            float diff = Math.abs(yaw - diagonal);
            if (!((diff = Math.min(diff, 360.0f - diff)) <= threshold)) continue;
            return true;
        }
        return false;
    }

    private boolean checkNearPlayer(MinecraftClient client, float distance) {
        if (!((Boolean)this.nearBoostSetting.getValue()).booleanValue() || client.world == null || client.player == null) {
            return false;
        }
        for (PlayerEntity player : client.world.getPlayers()) {
            if (player == client.player || !(player.distanceTo((Entity)client.player) <= distance)) continue;
            return true;
        }
        return false;
    }

    private void applyFireworkVelocity(FireworkEvent event, double speedXZ, double speedY) {
        Vec3d rotationVector = AngleConnection.INSTANCE.getMoveRotation().toVector();
        Vec3d currentVelocity = event.getVector();
        event.setVector(currentVelocity.add(rotationVector.x * 0.1 + (rotationVector.x * speedXZ - currentVelocity.x) * 0.5, rotationVector.y * 0.1 + (rotationVector.y * speedY - currentVelocity.y) * 0.5, rotationVector.z * 0.1 + (rotationVector.z * speedXZ - currentVelocity.z) * 0.5));
    }
}

