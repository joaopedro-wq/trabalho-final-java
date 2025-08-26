package br.ufes.circularmarketplace.repository;

import br.ufes.circularmarketplace.model.Item;
import java.util.List;

public interface ItemRepository {
    void save(Item item);
    Item findByIdC(String idC);
    List<Item> findAll();
    void delete(String idC);
}
