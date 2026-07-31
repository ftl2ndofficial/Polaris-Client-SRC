package polaris.api.events.bus;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import polaris.api.events.Cancellable;
import polaris.api.events.Event;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.bus.EventSubscription;
import polaris.api.events.exception.EventDispatchException;
import polaris.api.events.exception.EventRegistrationException;
import polaris.api.events.listener.EventListener;
import polaris.api.events.listener.RegisteredListener;
import polaris.api.events.types.EventPriority;

public final class EventBus {
    private final Map<Class<? extends Event>, CopyOnWriteArrayList<RegisteredListener<?>>> listeners = new ConcurrentHashMap();
    private final Map<Class<? extends Event>, CachedListeners> listenerCache = new ConcurrentHashMap<Class<? extends Event>, CachedListeners>();
    private final Map<Object, List<EventSubscription>> ownerSubscriptions = Collections.synchronizedMap(new IdentityHashMap());
    private final AtomicLong orderCounter = new AtomicLong();
    private final AtomicLong registryVersion = new AtomicLong();
    private final Set<String> reportedFailures = ConcurrentHashMap.newKeySet();

    public <T extends Event> EventSubscription subscribe(Class<T> eventType, EventListener<? super T> listener) {
        return this.subscribe(eventType, EventPriority.NORMAL, false, listener, listener);
    }

    public <T extends Event> EventSubscription subscribe(Class<T> eventType, EventPriority priority, EventListener<? super T> listener) {
        return this.subscribe(eventType, priority, false, listener, listener);
    }

    public <T extends Event> EventSubscription subscribe(Class<T> eventType, EventPriority priority, boolean receiveCancelled, EventListener<? super T> listener) {
        return this.subscribe(eventType, priority, receiveCancelled, listener, listener);
    }

    public void register(Object owner) {
        if (owner == null) {
            throw new EventRegistrationException("Event owner cannot be null");
        }
        this.unregister(owner);
        ArrayList<EventSubscription> subscriptions = new ArrayList<EventSubscription>();
        for (Method method : this.collectHandlers(owner.getClass())) {
            subscriptions.add(this.registerMethod(owner, method, method.getAnnotation(SubscribeEvent.class)));
        }
        if (!subscriptions.isEmpty()) {
            this.ownerSubscriptions.put(owner, subscriptions);
        }
    }

    public void unregister(Object owner) {
        if (owner == null) {
            return;
        }
        List<EventSubscription> subscriptions = this.ownerSubscriptions.remove(owner);
        if (subscriptions == null) {
            return;
        }
        for (EventSubscription subscription : subscriptions) {
            subscription.unsubscribe();
        }
    }

    public <T extends Event> T post(T event) {
        RegisteredListener<?>[] eventListeners;
        if (event == null) {
            throw new EventDispatchException(null, (Throwable)new NullPointerException("event"));
        }
        for (RegisteredListener<?> listener : eventListeners = this.getListeners(event.getClass())) {
            Cancellable cancellable;
            if (event instanceof Cancellable && (cancellable = (Cancellable)((Object)event)).isCancelled() && !listener.isReceiveCancelled()) continue;
            this.invoke(listener, event);
        }
        return event;
    }

    private <T extends Event> EventSubscription subscribe(Class<T> eventType, EventPriority priority, boolean receiveCancelled, EventListener<? super T> listener, Object owner) {
        if (eventType == null) {
            throw new EventRegistrationException("Event type cannot be null");
        }
        if (listener == null) {
            throw new EventRegistrationException("Event listener cannot be null");
        }
        RegisteredListener<? super T> registered = new RegisteredListener<T>(eventType, listener, priority == null ? EventPriority.NORMAL : priority, receiveCancelled, owner, this.orderCounter.incrementAndGet());
        this.listeners.computeIfAbsent(eventType, ignored -> new CopyOnWriteArrayList()).add(registered);
        this.invalidateCache();
        return new EventSubscription(this, eventType, registered);
    }

    private List<Method> collectHandlers(Class<?> type) {
        ArrayList<Method> handlers = new ArrayList<Method>();
        HashSet<CallSite> seenSignatures = new HashSet<CallSite>();
        for (Class<?> current = type; current != null && current != Object.class; current = current.getSuperclass()) {
            for (Method method : current.getDeclaredMethods()) {
                if (method.isSynthetic() || Modifier.isStatic(method.getModifiers()) || !seenSignatures.add((CallSite)((Object)(method.getName() + Arrays.toString(method.getParameterTypes())))) || method.getAnnotation(SubscribeEvent.class) == null) continue;
                handlers.add(method);
            }
        }
        return handlers;
    }

    void unsubscribe(Class<? extends Event> eventType, RegisteredListener<?> listener) {
        CopyOnWriteArrayList<RegisteredListener<?>> registeredListeners = this.listeners.get(eventType);
        if (registeredListeners == null) {
            return;
        }
        registeredListeners.remove(listener);
        if (registeredListeners.isEmpty()) {
            this.listeners.remove(eventType);
        }
        this.invalidateCache();
    }

    private void invalidateCache() {
        this.registryVersion.incrementAndGet();
        this.listenerCache.clear();
    }

    private EventSubscription registerMethod(Object owner, Method method, SubscribeEvent annotation) {
        MethodHandle handle;
        if (method.getParameterCount() != 1) {
            throw new EventRegistrationException("@SubscribeEvent method must have exactly one event parameter: " + String.valueOf(method));
        }
        Class<?> parameterType = method.getParameterTypes()[0];
        if (!Event.class.isAssignableFrom(parameterType)) {
            throw new EventRegistrationException("@SubscribeEvent parameter must implement Event: " + String.valueOf(method));
        }
        method.setAccessible(true);
        Class<?> eventType = parameterType;
        try {
            handle = MethodHandles.privateLookupIn(method.getDeclaringClass(), MethodHandles.lookup()).unreflect(method).bindTo(owner);
        }
        catch (IllegalAccessException exception) {
            throw new EventRegistrationException("Cannot access @SubscribeEvent method: " + String.valueOf(method), exception);
        }
        EventListener<Event> reflectedListener = event -> {
            try {
                handle.invoke(event);
            }
            catch (Throwable throwable) {
                if (throwable instanceof Exception) {
                    Exception exception = (Exception)throwable;
                    throw exception;
                }
                if (throwable instanceof Error) {
                    Error error = (Error)throwable;
                    throw error;
                }
                throw new EventDispatchException(event, throwable);
            }
        };
        return this.subscribe(eventType, annotation.priority(), annotation.receiveCancelled(), reflectedListener, owner);
    }

    private RegisteredListener<?>[] getListeners(Class<? extends Event> eventType) {
        long version = this.registryVersion.get();
        CachedListeners cached = this.listenerCache.get(eventType);
        if (cached != null && cached.version() == version) {
            return cached.listeners();
        }
        RegisteredListener<?>[] resolved = this.resolveListeners(eventType);
        if (this.registryVersion.get() == version) {
            this.listenerCache.put(eventType, new CachedListeners(version, resolved));
        }
        return resolved;
    }

    private RegisteredListener<?>[] resolveListeners(Class<? extends Event> eventType) {
        ArrayList<RegisteredListener> resolved = new ArrayList<RegisteredListener>();
        for (Map.Entry<Class<Event>, CopyOnWriteArrayList<RegisteredListener<?>>> entry : this.listeners.entrySet()) {
            if (!entry.getKey().isAssignableFrom(eventType)) continue;
            resolved.addAll((Collection)entry.getValue());
        }
        resolved.sort(Comparator.comparingInt(listener -> listener.getPriority().getOrder()).thenComparingLong(RegisteredListener::getOrder));
        return (RegisteredListener[])resolved.toArray(RegisteredListener[]::new);
    }

    private void invoke(RegisteredListener<?> listener, Event event) {
        try {
            listener.getListener().invoke(event);
        }
        catch (Throwable throwable) {
            this.reportDispatchFailure(listener, event, throwable);
        }
    }

    private void reportDispatchFailure(RegisteredListener<?> listener, Event event, Throwable throwable) {
        Object owner = listener.getOwner();
        String key = (owner == null ? "?" : owner.getClass().getName()) + "#" + (event == null ? "?" : event.getClass().getName()) + "#" + throwable.getClass().getName();
        if (!this.reportedFailures.add(key)) {
            return;
        }
        System.err.println("[Polaris] Listener threw while handling " + (event == null ? "null" : event.getClass().getSimpleName()) + " (owner: " + (owner == null ? "unknown" : owner.getClass().getSimpleName()) + "). Further identical failures are suppressed.");
        new EventDispatchException(event, throwable).printStackTrace();
    }

    private record CachedListeners(long version, RegisteredListener<?>[] listeners) {
    }
}

