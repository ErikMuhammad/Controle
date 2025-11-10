package SRC.APP.model;

import SRC.APP.Despesa;
import SRC.APP.TipoDeDespesa;
import java.time.LocalDate;

/**
 * Exemplo de subclasse.
 * Requisito: Herança e Sobrescrita.
 */
public class DespesaAlimentacao extends Despesa {

    public DespesaAlimentacao(int id, String descricao, double valor, LocalDate vencimento, TipoDeDespesa tipo) {
        super(id, descricao, valor, vencimento, tipo);
    }

    /**
     * Requisito: Sobrescrita do método abstrato da classe pai.
     */
    @Override
    public String getCategoriaDespesa() {
        return "Alimentação";
    }
}