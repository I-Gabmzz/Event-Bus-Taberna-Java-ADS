package bus;

import java.util.*;

public class EventBus {

    private final Map<Class<?>, List<EventSubscriber<?>>> subscribers = new HashMap<>();

    public <T> void suscribir(Class<T> eventType, EventSubscriber<T> subscriber) {
        subscribers
                .computeIfAbsent(eventType, key -> new ArrayList<>())
                .add(subscriber);
    }

    public <T> void desuscribir(Class<T> eventType, EventSubscriber<T> subscriber) {
        List<EventSubscriber<?>> lista = subscribers.get(eventType);

        if (lista != null) {
            lista.remove(subscriber);
        }
    }

    @SuppressWarnings("unchecked")
    public <T> void publicar(T event) {
        Class<?> eventType = event.getClass();
        List<EventSubscriber<?>> lista = subscribers.get(eventType);

        if (lista != null) {
            for (EventSubscriber<?> subscriber : lista) {
                ((EventSubscriber<T>) subscriber).onEvent(event);
            }
        }
    }
}