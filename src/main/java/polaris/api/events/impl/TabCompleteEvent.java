package polaris.api.events.impl;

import polaris.api.events.CancellableEvent;

public final class TabCompleteEvent
extends CancellableEvent {
    private final String prefix;
    private String[] completions;

    public TabCompleteEvent(String prefix) {
        this.prefix = prefix == null ? "" : prefix;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public String[] getCompletions() {
        return this.completions;
    }

    public void setCompletions(String[] completions) {
        this.completions = completions == null ? new String[]{} : completions;
    }
}

