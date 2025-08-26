package br.ufes.circularmarketplace.state;

public interface CrudState {
    String nome();
    boolean podeCriar();
    boolean podeLer();
    boolean podeAtualizar();
    boolean podeExcluir();
}
