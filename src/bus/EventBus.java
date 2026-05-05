package bus;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class EventBus {

    private final Map<Class<?>, List<EventSubscriber<?>>> subscribers = new ConcurrentHashMap<>();

    public <T> void suscribir(Class<T> eventType, EventSubscriber<T> subscriber) {
        subscribers
                .computeIfAbsent(eventType, key -> new CopyOnWriteArrayList<>())
                .add(subscriber);
    }

    public <T> void desuscribir(Class<T> eventType, EventSubscriber<T> subscriber) {
        List<EventSubscriber<?>> eventSubscribers = subscribers.get(eventType);

        if (eventSubscribers != null) {
            eventSubscribers.remove(subscriber);
        }
    }

    @SuppressWarnings("unchecked")
    public <T> void publicar(T event) {
        if (event == null) {
            return;
        }

        Class<?> eventType = event.getClass();
        List<EventSubscriber<?>> eventSubscribers = subscribers.get(eventType);

        if (eventSubscribers == null || eventSubscribers.isEmpty()) {
            return;
        }

        for (EventSubscriber<?> subscriber : eventSubscribers) {
            ((EventSubscriber<T>) subscriber).onEvent(event);
        }
    }
}