package polaris.api.events;

import polaris.api.events.Cancellable;
import polaris.api.events.Event;

public abstract class CancellableEvent
implements Event,
Cancellable {
    private boolean cancelled;

    @Override
    public boolean isCancelled() {
        return this.cancelled;
    }

    @Override
    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }
}

