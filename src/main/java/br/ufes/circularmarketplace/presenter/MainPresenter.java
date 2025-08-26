package br.ufes.circularmarketplace.presenter;

import br.ufes.circularmarketplace.command.AddItemCommand;
import br.ufes.circularmarketplace.command.CommandHistory;
import br.ufes.circularmarketplace.model.Item;
import br.ufes.circularmarketplace.repository.InMemoryItemRepository;
import br.ufes.circularmarketplace.repository.ItemRepository;
import br.ufes.circularmarketplace.service.IndicadorAmbientalService;
import br.ufes.circularmarketplace.service.PricingService;
import br.ufes.circularmarketplace.view.MainView;

import javax.swing.*;
import java.util.List;

public class MainPresenter {
    private final MainView view;
    private final ItemRepository itemRepo = new InMemoryItemRepository();
    private final IndicadorAmbientalService indicadorService = new IndicadorAmbientalService();
    private final PricingService pricingService = new PricingService();
    private final CommandHistory history = new CommandHistory();

    public MainPresenter(MainView view) {
        this.view = view;
        bind();
    }

    public void start() {
        view.setVisible(true);
    }

    private void bind() {
        view.getMiNovoItem().addActionListener(e -> criarItem());
        view.getMiListarItens().addActionListener(e -> listarItens());
    }

    private void criarItem() {
        Item novo = Item.sample();
        indicadorService.calcularIndicadores(novo);
        pricingService.calcularPrecoFinal(novo);

        AddItemCommand cmd = new AddItemCommand(itemRepo, novo);
        history.execute(cmd);

        JOptionPane.showMessageDialog(view, "Item criado: " + novo.getNome() + " (ID-C " + novo.getIdC() + ")");
    }

    private void listarItens() {
        List<Item> itens = itemRepo.findAll();
        JTextArea ta = new JTextArea();
        ta.setEditable(false);
        StringBuilder sb = new StringBuilder();
        for (Item i : itens) {
            sb.append(String.format("%s | %s | R$ %.2f | GWP: %.2f | MCI: %.2f%n",
                    i.getIdC(), i.getNome(), i.getPrecoFinal(), i.getGwpAvoided(), i.getMci()));
        }
        ta.setText(sb.toString().isEmpty() ? "Nenhum item cadastrado." : sb.toString());

        JInternalFrame frame = new JInternalFrame("Itens", true, true, true, true);
        frame.add(new JScrollPane(ta));
        frame.pack();
        frame.setSize(600, 400);
        frame.setVisible(true);
        view.getDesktop().add(frame);
        try { frame.setSelected(true); } catch (Exception ignored) {}
    }
}
