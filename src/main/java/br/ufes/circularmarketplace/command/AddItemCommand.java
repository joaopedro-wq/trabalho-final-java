package br.ufes.circularmarketplace.command;

import br.ufes.circularmarketplace.model.Item;
import br.ufes.circularmarketplace.repository.ItemRepository;

public class AddItemCommand implements Command {
    private final ItemRepository repo;
    private final Item item;

    public AddItemCommand(ItemRepository repo, Item item) {
        this.repo = repo;
        this.item = item;
    }

    @Override
    public void execute() { repo.save(item); }

    @Override
    public void undo() { repo.delete(item.getIdC()); }
}
