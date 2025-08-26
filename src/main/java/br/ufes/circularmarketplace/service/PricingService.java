package br.ufes.circularmarketplace.service;

import br.ufes.circularmarketplace.model.Item;

public class PricingService {

    public void calcularPrecoFinal(Item item) {
        double preco = item.getPrecoBase();

        // Desconto por MCI baixo
        if (item.getMci() < 0.7) {
            preco *= 0.90; // -10%
        }
        // Desconto por GWP evitado alto (benefício ambiental)
        if (item.getGwpAvoided() > 2.0) {
            preco *= 0.95; // -5%
        }

        // Taxa de plataforma simulada (3%)
        preco *= 1.03;

        item.setPrecoFinal(Math.max(1.0, preco));
    }
}
