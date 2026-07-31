package polaris.api.events.impl;

import polaris.api.events.CancellableEvent;

public final class PushEvent
extends CancellableEvent {
    private final Type type;

    public PushEvent(Type type) {
        this.type = type;
    }

    public Type getType() {
        return this.type;
    }

    public static enum Type {
        COLLISION,
        BLOCK,
        WATER;

    }
}

