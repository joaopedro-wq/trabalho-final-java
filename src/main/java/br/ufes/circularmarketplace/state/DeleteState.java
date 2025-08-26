package br.ufes.circularmarketplace.state;

public class DeleteState implements CrudState {
    public String nome() { return "DELETE"; }
    public boolean podeCriar() { return false; }
    public boolean podeLer() { return false; }
    public boolean podeAtualizar() { return false; }
    public boolean podeExcluir() { return true; }
}
