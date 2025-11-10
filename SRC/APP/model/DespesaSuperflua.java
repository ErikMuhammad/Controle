package SRC.APP.model;

import SRC.APP.Despesa;
import SRC.APP.TipoDeDespesa;
import java.time.LocalDate;

public class DespesaSuperflua extends Despesa {

    public DespesaSuperflua(int id, String descricao, double valor, LocalDate vencimento, TipoDeDespesa tipo) {
        super(id, descricao, valor, vencimento, tipo);
    }

    @Override
    public String getCategoriaDespesa() {
        return "Supérfluo";
    }
}