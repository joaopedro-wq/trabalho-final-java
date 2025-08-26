package br.ufes.circularmarketplace.state;

public class UpdateState implements CrudState {
    public String nome() { return "UPDATE"; }
    public boolean podeCriar() { return false; }
    public boolean podeLer() { return true; }
    public boolean podeAtualizar() { return true; }
    public boolean podeExcluir() { return false; }
}
