package SRC.APP.model;

import SRC.APP.Despesa;
import SRC.APP.TipoDeDespesa;
import java.time.LocalDate;

/**
 * Exemplo de subclasse com sobrescrita de regra de negócio.
 */
public class DespesaTransporte extends Despesa {

    public DespesaTransporte(int id, String descricao, double valor, LocalDate vencimento, TipoDeDespesa tipo) {
        super(id, descricao, valor, vencimento, tipo);
    }

    @Override
    public String getCategoriaDespesa() {
        return "Transporte";
    }

    /**
     * Requisito: Sobrescrita de método concreto da classe pai.
     * Exemplo: Despesa de transporte atrasada tem juros de 5%.
     */
    @Override
    public double getValorPendente() {
        if (!isPaga() && LocalDate.now().isAfter(dataVencimento)) {
            return valor * 1.05; // Adiciona 5% de juros
        }
        return super.getValorPendente();
    }
}