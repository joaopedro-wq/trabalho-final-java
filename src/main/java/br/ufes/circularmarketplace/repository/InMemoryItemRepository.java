package br.ufes.circularmarketplace.repository;

import br.ufes.circularmarketplace.model.Item;

import java.util.*;

public class InMemoryItemRepository implements ItemRepository {
    private final Map<String, Item> data = new LinkedHashMap<>();

    @Override
    public void save(Item item) {
        data.put(item.getIdC(), item);
    }

    @Override
    public Item findByIdC(String idC) {
        return data.get(idC);
    }

    @Override
    public List<Item> findAll() {
        return new ArrayList<>(data.values());
    }

    @Override
    public void delete(String idC) {
        data.remove(idC);
    }
}
