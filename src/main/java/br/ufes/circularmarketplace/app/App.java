package br.ufes.circularmarketplace.app;

import br.ufes.circularmarketplace.presenter.MainPresenter;
import br.ufes.circularmarketplace.view.MainView;

import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainView view = new MainView();
            new MainPresenter(view).start();
        });
    }
}
