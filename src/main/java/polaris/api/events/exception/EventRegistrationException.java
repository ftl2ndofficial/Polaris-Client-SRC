package polaris.api.events.exception;

import polaris.api.events.exception.EventException;

public class EventRegistrationException
extends EventException {
    public EventRegistrationException(String message) {
        super(message);
    }

    public EventRegistrationException(String message, Throwable cause) {
        super(message, cause);
    }
}

