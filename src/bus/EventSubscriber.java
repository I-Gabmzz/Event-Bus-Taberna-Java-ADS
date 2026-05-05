package bus;

@FunctionalInterface
public interface EventSubscriber<T> {
    void onEvent(T event);
}