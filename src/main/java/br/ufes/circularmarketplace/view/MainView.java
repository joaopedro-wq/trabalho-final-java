package br.ufes.circularmarketplace.view;

import javax.swing.*;
import java.awt.*;

public class MainView extends JFrame {
    private final JDesktopPane desktop = new JDesktopPane();
    private final JMenuItem miNovoItem = new JMenuItem("Novo Item");
    private final JMenuItem miListarItens = new JMenuItem("Listar Itens");

    public MainView() {
        setTitle("Circular Marketplace - MVP");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        add(desktop, BorderLayout.CENTER);

        JMenuBar bar = new JMenuBar();
        JMenu itemMenu = new JMenu("Itens");
        itemMenu.add(miNovoItem);
        itemMenu.add(miListarItens);
        bar.add(itemMenu);
        setJMenuBar(bar);
    }

    public JDesktopPane getDesktop() { return desktop; }
    public JMenuItem getMiNovoItem() { return miNovoItem; }
    public JMenuItem getMiListarItens() { return miListarItens; }
}
