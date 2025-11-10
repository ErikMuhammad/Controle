package SRC.APP;

import java.time.LocalDate;

/**
 * Classe ABSTRATA que representa a base de uma despesa.
 * Implementa a interface Pagavel.
 * Requisitos: Classe Abstrata, Herança, Interface, Estático, Sobrecarga.
 */
public abstract class Despesa implements Pagavel {

    // Atributos
    protected int id;
    protected String descricao;
    protected double valor;
    protected LocalDate dataVencimento;
    protected LocalDate dataPagamento;
    protected boolean paga;
    protected TipoDeDespesa tipo;

    /**
     * Requisito: Atributo Estático para contagem global.
     */
    private static int contadorDespesas = 0;

    /**
     * Requisito: Construtor 1 (Sobrecarga).
     */
    public Despesa(int id, String descricao, double valor, LocalDate vencimento, TipoDeDespesa tipo) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
        this.dataVencimento = vencimento;
        this.tipo = tipo;
        this.paga = false;
        contadorDespesas++; // Incrementa o contador global
    }

    /**
     * Requisito: Construtor 2 (Sobrecarga).
     */
    public Despesa(int id, String descricao, double valor, LocalDate vencimento) {
        this(id, descricao, valor, vencimento, null); // Chama o outro construtor
    }

    // --- Métodos da Interface Pagavel ---

    /**
     * Requisito: Sobrescrita de método da interface.
     */
    @Override
    public void realizarPagamento(LocalDate dataPagamento) {
        this.dataPagamento = dataPagamento;
        this.paga = true;
    }

    @Override
    public boolean isPaga() {
        return paga;
    }

    @Override
    public double getValorPendente() {
        // Lógica padrão. Subclasses podem sobrescrever (Ex: com juros).
        return valor;
    }

    // --- Método Abstrato ---
    /**
     * Obriga as subclasses a implementarem este método.
     */
    public abstract String getCategoriaDespesa();

    // --- Getters e Setters (padrão) ---
    
    public int getId() { return id; }
    public String getDescricao() { return descricao; }
    public double getValor() { return valor; }
    public LocalDate getDataVencimento() { return dataVencimento; }
    public TipoDeDespesa getTipo() { return tipo; }
    
    public static int getContadorDespesas() {
        return contadorDespesas;
    }
}