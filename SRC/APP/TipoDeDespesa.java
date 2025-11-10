package SRC.APP;

public class TipoDeDespesa {
    
    private int id;
    private String nome;

    // Construtor
    public TipoDeDespesa(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return id + ": " + nome;
    }
}