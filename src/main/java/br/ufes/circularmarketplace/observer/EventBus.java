package br.ufes.circularmarketplace.observer;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class EventBus {
    private final Map<EventType, List<Subscriber<?>>> subscribers = new EnumMap<>(EventType.class);

    public <T> void subscribe(EventType type, Subscriber<T> subscriber) {
        subscribers.computeIfAbsent(type, k -> new ArrayList<>()).add(subscriber);
    }

    @SuppressWarnings("unchecked")
    public <T> void publish(Event<T> event) {
        List<Subscriber<?>> subs = subscribers.get(event.getType());
        if (subs == null) return;
        for (Subscriber<?> s : subs) {
            ((Subscriber<T>) s).onEvent(event);
        }
    }
}
