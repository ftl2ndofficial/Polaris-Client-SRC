package polaris.api.module.impl.movement;

import java.util.Locale;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.client.MinecraftClient;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.PlayerTravelEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.move.MoveUtil;

public final class Speed
extends Module {
    private final ModeSetting mode = this.register(new ModeSetting("Mode", "Speed mode.", "Grim", "Vanilla", "Grim", "FunTime", "HolyWorld"));
    private final NumberSetting speed = this.register(new NumberSetting("Speed", "Vanilla speed.", 1.5, 1.0, 5.0, 0.1));

    public Speed() {
        super("Speed", "Changes player movement speed.", ModuleCategory.MOVEMENT);
        this.speed.visibleWhen(() -> this.mode.is("Vanilla"));
    }

    @SubscribeEvent
    private void onTick(TickEvent event) {
        if (this.mode.is("Vanilla")) {
            MoveUtil.setVelocity((Double)this.speed.getValue() / 3.0);
        }
    }

    @SubscribeEvent
    private void onMotion(PlayerTravelEvent event) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!event.isPre() || client.player == null || client.world == null || !MoveUtil.hasPlayerMovement()) {
            return;
        }
        if (this.mode.is("FunTime")) {
            this.handleFunTimeMode(client);
        } else if (this.mode.is("Grim")) {
            this.handleGrimMode(client);
        } else if (this.mode.is("HolyWorld")) {
            this.handleHolyWorldMode(client);
        }
    }

    private void handleFunTimeMode(MinecraftClient client) {
        if (!client.player.isSwimming() && !client.player.isGliding() && !client.player.isSneaking() && client.player.getBoundingBox().getLengthY() < 1.5) {
            MoveUtil.setVelocity(client.player.hasStatusEffect(StatusEffects.SPEED) ? (double)0.32f : (double)0.28f);
        }
    }

    private void handleGrimMode(MinecraftClient client) {
        int collisions = 0;
        for (Entity entity : client.world.getEntities()) {
            if (!this.isValidCollisionBoostEntity(client, entity) || !client.player.getBoundingBox().expand(0.5).intersects(entity.getBoundingBox())) continue;
            ++collisions;
        }
        double[] motion = MoveUtil.forward(0.07 * (double)collisions);
        client.player.addVelocity(motion[0], 0.0, motion[1]);
    }

    private void handleHolyWorldMode(MinecraftClient client) {
        int collisions = 0;
        for (Entity entity : client.world.getEntities()) {
            if (!this.isValidCollisionBoostEntity(client, entity) || !client.player.getBoundingBox().expand((double)0.35f).intersects(entity.getBoundingBox())) continue;
            ++collisions;
        }
        double[] motion = MoveUtil.forward(0.0205 * (double)collisions);
        client.player.addVelocity(motion[0], 0.0, motion[1]);
    }

    private boolean isValidCollisionBoostEntity(MinecraftClient client, Entity entity) {
        if (entity == null || entity == client.player || entity instanceof ArmorStandEntity) {
            return false;
        }
        return entity instanceof LivingEntity || entity.getType().toString().toLowerCase(Locale.ROOT).contains("boat");
    }
}

