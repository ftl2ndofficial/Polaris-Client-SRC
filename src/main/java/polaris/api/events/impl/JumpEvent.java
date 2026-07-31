package polaris.api.events.impl;

import net.minecraft.entity.player.PlayerEntity;
import polaris.api.events.CancellableEvent;

public final class JumpEvent
extends CancellableEvent {
    private final PlayerEntity player;

    public JumpEvent(PlayerEntity player) {
        this.player = player;
    }

    public PlayerEntity getPlayer() {
        return this.player;
    }
}

