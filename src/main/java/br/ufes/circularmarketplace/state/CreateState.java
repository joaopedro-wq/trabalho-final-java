package br.ufes.circularmarketplace.state;

public class CreateState implements CrudState {
    public String nome() { return "CREATE"; }
    public boolean podeCriar() { return true; }
    public boolean podeLer() { return false; }
    public boolean podeAtualizar() { return false; }
    public boolean podeExcluir() { return false; }
}
