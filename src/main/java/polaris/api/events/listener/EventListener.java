package polaris.api.events.listener;

import polaris.api.events.Event;

@FunctionalInterface
public interface EventListener<T extends Event> {
    public void invoke(T var1) throws Exception;
}

