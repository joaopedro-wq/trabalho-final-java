package br.ufes.circularmarketplace.state;

public class ReadState implements CrudState {
    public String nome() { return "READ"; }
    public boolean podeCriar() { return false; }
    public boolean podeLer() { return true; }
    public boolean podeAtualizar() { return false; }
    public boolean podeExcluir() { return false; }
}
