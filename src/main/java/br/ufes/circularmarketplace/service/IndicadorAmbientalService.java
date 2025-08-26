package br.ufes.circularmarketplace.service;

import br.ufes.circularmarketplace.model.Item;

public class IndicadorAmbientalService {

    public void calcularIndicadores(Item item) {
        double gwpBase = item.getMassaKg() * fatorMaterial(item.getComposicao());
        double gwpAvoided = gwpBase * 0.95;
        item.setGwpBase(gwpBase);
        item.setGwpAvoided(gwpAvoided);

        double mci = calcularMci(item.getDefeitos());
        item.setMci(mci);
    }

    private double fatorMaterial(String material) {
        if (material == null) return 4.0;
        return switch (material.toLowerCase()) {
            case "algodão", "algodao" -> 5.2;
            case "poliéster", "poliester" -> 9.5;
            case "couro" -> 14.8;
            case "metal" -> 8.6;
            case "plástico", "plastico" -> 3.1;
            default -> 4.0;
        };
    }

    private double calcularMci(String defeitos) {
        double perda = 0.0;
        if (defeitos == null) return 1.0;
        String d = defeitos.toLowerCase();
        if (d.contains("rasgo")) perda += 0.30;
        if (d.contains("zíper") || d.contains("ziper")) perda += 0.15;
        if (d.contains("mancha")) perda += 0.20;
        return Math.max(0.1, 1 - perda);
    }
}
