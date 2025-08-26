package br.ufes.circularmarketplace.model;

import br.ufes.circularmarketplace.util.IdGenerator;

import java.time.LocalDateTime;
import java.util.Objects;

public class Item {
    private final String idC; // Identificador Circular
    private String nome;
    private String tipo;
    private double precoBase;
    private double precoFinal;
    private double massaKg;
    private String composicao;
    private String defeitos;
    private double gwpBase;
    private double gwpAvoided;
    private double mci;
    private LocalDateTime dataPublicacao;

    public Item(String nome, String tipo, double precoBase, double massaKg, String composicao, String defeitos) {
        this.idC = IdGenerator.generate();
        this.nome = nome;
        this.tipo = tipo;
        this.precoBase = precoBase;
        this.massaKg = massaKg;
        this.composicao = composicao;
        this.defeitos = defeitos;
        this.dataPublicacao = LocalDateTime.now();
    }

    public static Item sample() {
        return new Item("Jaqueta Vintage", "Vestimenta", 120.0, 0.6, "algodão", "mancha leve");
    }

    // getters / setters essenciais
    public String getIdC() { return idC; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public double getPrecoBase() { return precoBase; }
    public void setPrecoBase(double precoBase) { this.precoBase = precoBase; }
    public double getPrecoFinal() { return precoFinal; }
    public void setPrecoFinal(double precoFinal) { this.precoFinal = precoFinal; }
    public double getMassaKg() { return massaKg; }
    public void setMassaKg(double massaKg) { this.massaKg = massaKg; }
    public String getComposicao() { return composicao; }
    public void setComposicao(String composicao) { this.composicao = composicao; }
    public String getDefeitos() { return defeitos; }
    public void setDefeitos(String defeitos) { this.defeitos = defeitos; }
    public double getGwpBase() { return gwpBase; }
    public void setGwpBase(double gwpBase) { this.gwpBase = gwpBase; }
    public double getGwpAvoided() { return gwpAvoided; }
    public void setGwpAvoided(double gwpAvoided) { this.gwpAvoided = gwpAvoided; }
    public double getMci() { return mci; }
    public void setMci(double mci) { this.mci = mci; }
    public LocalDateTime getDataPublicacao() { return dataPublicacao; }
    public void setDataPublicacao(LocalDateTime dataPublicacao) { this.dataPublicacao = dataPublicacao; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Item)) return false;
        Item item = (Item) o;
        return Objects.equals(idC, item.idC);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idC);
    }
}
