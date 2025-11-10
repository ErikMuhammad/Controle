package SRC.APP;

import java.time.LocalDate;

public interface Pagavel {
    void realizarPagamento(LocalDate dataPagamento);
    boolean isPaga();
    double getValorPendente();
}