package polaris.api.events.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import polaris.api.events.types.EventPriority;

@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.METHOD})
public @interface SubscribeEvent {
    public EventPriority priority() default EventPriority.NORMAL;

    public boolean receiveCancelled() default false;
}

