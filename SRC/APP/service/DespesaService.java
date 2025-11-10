package SRC.APP.service;

import SRC.APP.Despesa;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Gerencia a lógica de negócios e persistência de Despesas.
 * É aqui que o Polimorfismo é mais visível (List<Despesa>).
 */
public class DespesaService {

    /**
     * Requisito: Polimorfismo.
     * Esta lista pode conter DespesaAlimentacao, DespesaTransporte, etc.
     */
    private List<Despesa> despesas;
    private static final String ARQUIVO_DESPESAS = "despesas.txt";

    public DespesaService() {
        this.despesas = new ArrayList<>();
        // TODO: Chamar carregarDeArquivo()
    }
    
    public void entrarDespesa(Despesa novaDespesa) {
        this.despesas.add(novaDespesa);
        System.out.println("Despesa adicionada!");
        // TODO: Chamar salvarEmArquivo()
    }
    
    public void anotarPagamento(int idDespesa, LocalDate dataPagamento) {
        // TODO: Encontrar despesa pelo ID
        // if (despesaEncontrada != null) {
        //     despesaEncontrada.realizarPagamento(dataPagamento);
        // }
    }
    
    public void listarDespesasEmAberto(LocalDate inicio, LocalDate fim) {
        System.out.println("--- Despesas em Aberto ---");
        // TODO: Filtrar this.despesas por (d.isPaga() == false) E (data no período)
    }
    
    public void listarDespesasPagas(LocalDate inicio, LocalDate fim) {
        System.out.println("--- Despesas Pagas ---");
        // TODO: Filtrar this.despesas por (d.isPaga() == true) E (data no período)
    }

    public void editarDespesa(int id) {
        // TODO: Implementar lógica
    }
    
    public void excluirDespesa(int id) {
        // TODO: Implementar lógica
    }
    
    public void salvarEmArquivo() {
        // TODO: Implementar lógica (Este é o mais complexo)
        // Você precisa salvar o TIPO da despesa para poder recriá-la.
        // Formato: id;descricao;valor;vencimento;paga;dataPagamento;tipoId;TIPO_CLASSE
        // Ex: 1;Gasolina;150.0;2025-11-20;false;null;1;DespesaTransporte
    }
    
    public void carregarDeArquivo() {
        // TODO: Implementar lógica (O mais complexo)
        // Ao ler a linha, usar o "TIPO_CLASSE" para instanciar o objeto correto.
        // if (tipoClasse.equals("DespesaTransporte")) {
        //    despesas.add(new DespesaTransporte(...));
        // }
    }
}