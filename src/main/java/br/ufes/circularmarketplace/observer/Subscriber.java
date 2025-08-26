package br.ufes.circularmarketplace.observer;

public interface Subscriber<T> {
    void onEvent(Event<T> event);
}
