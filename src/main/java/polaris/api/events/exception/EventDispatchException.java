package polaris.api.events.exception;

import polaris.api.events.Event;
import polaris.api.events.exception.EventException;

public class EventDispatchException
extends EventException {
    public EventDispatchException(Event event, Throwable cause) {
        super("Failed to dispatch event: " + (event == null ? "null" : event.getClass().getName()), cause);
    }
}

