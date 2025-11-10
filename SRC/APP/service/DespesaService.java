package SRC.APP.service;

import SRC.APP.Despesa;
import SRC.APP.TipoDeDespesa;
import SRC.APP.model.DespesaAlimentacao;
import SRC.APP.model.DespesaSuperflua;
import SRC.APP.model.DespesaTransporte;
import SRC.APP.util.GerenciadorDeArquivos;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors; // Usaremos para filtros

public class DespesaService {

    private List<Despesa> despesas;
    private static final String ARQUIVO_DESPESAS = "despesas.txt";
    private int proximoId;
    
    // Dependência injetada para buscar Tipos de Despesa
    private TipoDespesaService tipoService;

    public DespesaService(TipoDespesaService tipoService) {
        this.despesas = new ArrayList<>();
        this.tipoService = tipoService; // Armazena a referência
        this.proximoId = 1;
        carregarDeArquivo();
    }
    
    public int getProximoId() {
        // O proximoId é incrementado ANTES de salvar
        return this.proximoId;
    }

    /**
     * Adiciona uma nova despesa (criada na Aplicação) à lista.
     */
    public void entrarDespesa(Despesa novaDespesa) {
        this.despesas.add(novaDespesa);
        this.proximoId++; // Incrementa o ID para a próxima
        System.out.println("Despesa adicionada com sucesso!");
        salvarEmArquivo();
    }
    
    /**
     * Marca uma despesa como paga.
     */
    public void anotarPagamento(int idDespesa, LocalDate dataPagamento) {
        Optional<Despesa> despesaOpt = buscarPorId(idDespesa);
        
        if (!despesaOpt.isPresent()) {
            System.out.println("Erro: Despesa com ID " + idDespesa + " não encontrada.");
            return;
        }
        
        Despesa despesa = despesaOpt.get();
        if (despesa.isPaga()) {
            System.out.println("Erro: Esta despesa já foi paga.");
            return;
        }
        
        despesa.realizarPagamento(dataPagamento);
        System.out.println("Pagamento da despesa '" + despesa.getDescricao() + "' anotado.");
        salvarEmArquivo();
    }
    
    /**
     * Lista despesas filtrando por status (pagas ou em aberto) e período.
     */
    public List<Despesa> listarDespesas(boolean pagas, LocalDate inicio, LocalDate fim) {
        // Usando Stream para filtrar a lista
        return despesas.stream()
            .filter(d -> d.isPaga() == pagas) // Filtra por status (paga ou não)
            .filter(d -> !d.getDataVencimento().isBefore(inicio)) // Vencimento >= inicio
            .filter(d -> !d.getDataVencimento().isAfter(fim)) // Vencimento <= fim
            .collect(Collectors.toList());
    }

    public void editarDespesa(int id, String novaDesc, double novoValor) {
        Optional<Despesa> despesaOpt = buscarPorId(id);
        if (despesaOpt.isPresent()) {
            Despesa d = despesaOpt.get();
            // TODO: Adicionar lógica para editar (ex: d.setDescricao(novaDesc))
            // Lembre-se de criar os setters na classe Despesa.
            System.out.println("Despesa " + id + " atualizada.");
            salvarEmArquivo();
        } else {
            System.out.println("Despesa " + id + " não encontrada.");
        }
    }
    
    public void excluirDespesa(int id) {
        Optional<Despesa> despesaOpt = buscarPorId(id);
        if (despesaOpt.isPresent()) {
            despesas.remove(despesaOpt.get());
            System.out.println("Despesa " + id + " excluída.");
            salvarEmArquivo();
        } else {
            System.out.println("Despesa " + id + " não encontrada.");
        }
    }

    public Optional<Despesa> buscarPorId(int id) {
        return despesas.stream().filter(d -> d.getId() == id).findFirst();
    }
    
    /**
     * Salva a lista de despesas no arquivo.
     * Formato: id;descricao;valor;vencimento;paga;dataPagamento;tipoId;NOME_SIMPLES_CLASSE
     */
    public void salvarEmArquivo() {
        List<String> linhas = new ArrayList<>();
        for (Despesa d : despesas) {
            String linha = String.join(";",
                String.valueOf(d.getId()),
                d.getDescricao(),
                String.valueOf(d.getValor()),
                d.getDataVencimento().toString(),
                String.valueOf(d.isPaga()),
                d.isPaga() ? d.getDataPagamento().toString() : "null", // Salva 'null' se não paga
                d.getTipo() != null ? String.valueOf(d.getTipo().getId()) : "null",
                d.getClass().getSimpleName() // Salva o nome da classe (Ex: "DespesaTransporte")
            );
            linhas.add(linha);
        }
        GerenciadorDeArquivos.escreverArquivo(ARQUIVO_DESPESAS, linhas);
    }
    
    /**
     * Carrega as despesas do arquivo.
     * Usa o NOME_SIMPLES_CLASSE para instanciar o objeto correto (Polimorfismo).
     */
    public void carregarDeArquivo() {
        List<String> linhas = GerenciadorDeArquivos.lerArquivo(ARQUIVO_DESPESAS);
        
        this.despesas.clear();
        int maiorId = 0;
        
        for (String linha : linhas) {
            String[] dados = linha.split(";");
            if (dados.length < 8) continue; // Pula linha mal formatada

            try {
                int id = Integer.parseInt(dados[0]);
                String descricao = dados[1];
                double valor = Double.parseDouble(dados[2]);
                LocalDate vencimento = LocalDate.parse(dados[3]);
                boolean paga = Boolean.parseBoolean(dados[4]);
                LocalDate dataPagamento = dados[5].equals("null") ? null : LocalDate.parse(dados[5]);
                int tipoId = dados[6].equals("null") ? -1 : Integer.parseInt(dados[6]);
                String tipoClasse = dados[7];

                // Busca o TipoDeDespesa correspondente
                TipoDeDespesa tipo = null;
                if (tipoId != -1) {
                    tipo = tipoService.buscarPorId(tipoId).orElse(null);
                }

                Despesa despesa = null;

                // Requisito: Polimorfismo na carga
                // Instancia a classe correta baseado no nome salvo
                switch (tipoClasse) {
                    case "DespesaTransporte":
                        despesa = new DespesaTransporte(id, descricao, valor, vencimento, tipo);
                        break;
                    case "DespesaAlimentacao":
                        despesa = new DespesaAlimentacao(id, descricao, valor, vencimento, tipo);
                        break;
                    case "DespesaSuperflua":
                        despesa = new DespesaSuperflua(id, descricao, valor, vencimento, tipo);
                        break;
                    // TODO: Adicionar outros tipos de despesa aqui
                    default:
                        System.err.println("Classe de despesa desconhecida: " + tipoClasse);
                }

                if (despesa != null) {
                    if (paga && dataPagamento != null) {
                        despesa.realizarPagamento(dataPagamento);
                    }
                    this.despesas.add(despesa);
                    if (id > maiorId) {
                        maiorId = id;
                    }
                }

            } catch (DateTimeParseException | NumberFormatException e) {
                System.err.println("Erro ao carregar despesa: " + linha);
            }
        }
        this.proximoId = maiorId + 1;
    }
}