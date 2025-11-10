package SRC.APP.service;

import SRC.APP.TipoDeDespesa;
import SRC.APP.util.GerenciadorDeArquivos;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional; // Usado para buscas seguras

/**
 * Gerencia a lógica de negócios e persistência de Tipos de Despesa.
 * Requisito: Gerenciar Tipos de Despesa.
 */
public class TipoDespesaService {

    private List<TipoDeDespesa> tipos;
    private static final String ARQUIVO_TIPOS = "tipos_despesa.txt";
    private int proximoId; // Gerencia o ID automático

    public TipoDespesaService() {
        this.tipos = new ArrayList<>();
        this.proximoId = 1; // Inicia o contador de ID
        carregarDeArquivo(); // Carrega os dados ao iniciar o serviço
    }

    /**
     * Cria um novo tipo de despesa.
     */
    public void criarTipo(String nome) {
        // Verifica se já existe um tipo com esse nome
        for (TipoDeDespesa tipo : tipos) {
            if (tipo.getNome().equalsIgnoreCase(nome)) {
                System.out.println("Erro: Já existe um tipo de despesa com este nome.");
                return;
            }
        }
        
        TipoDeDespesa novoTipo = new TipoDeDespesa(proximoId, nome);
        this.tipos.add(novoTipo);
        this.proximoId++; // Incrementa o ID para o próximo
        System.out.println("Tipo de despesa criado: " + novoTipo);
        salvarEmArquivo(); // Salva a mudança no arquivo
    }

    /**
     * Edita o nome de um tipo de despesa existente.
     */
    public void editarTipo(int id, String novoNome) {
        Optional<TipoDeDespesa> tipoParaEditar = buscarPorId(id);
        
        if (tipoParaEditar.isPresent()) {
            TipoDeDespesa tipo = tipoParaEditar.get();
            tipo.setNome(novoNome);
            System.out.println("Tipo de despesa atualizado: " + tipo);
            salvarEmArquivo();
        } else {
            System.out.println("Erro: Tipo de despesa com ID " + id + " não encontrado.");
        }
    }

    /**
     * Lista todos os tipos de despesa cadastrados.
     */
    public void listarTipos() {
        if (tipos.isEmpty()) {
            System.out.println("Nenhum tipo de despesa cadastrado.");
            return;
        }
        System.out.println("--- Tipos de Despesa ---");
        for (TipoDeDespesa tipo : tipos) {
            System.out.println(tipo); // Usa o método toString()
        }
    }

    /**
     * Exclui um tipo de despesa pelo ID.
     */
    public void excluirTipo(int id) {
        // TODO: Adicionar verificação (não deixar excluir se estiver em uso por uma Despesa)
        
        Optional<TipoDeDespesa> tipoParaExcluir = buscarPorId(id);
        
        if (tipoParaExcluir.isPresent()) {
            this.tipos.remove(tipoParaExcluir.get());
            System.out.println("Tipo de despesa com ID " + id + " excluído.");
            salvarEmArquivo();
        } else {
            System.out.println("Erro: Tipo de despesa com ID " + id + " não encontrado.");
        }
    }

    /**
     * Método auxiliar para encontrar um tipo pelo ID.
     */
    public Optional<TipoDeDespesa> buscarPorId(int id) {
        for (TipoDeDespesa tipo : tipos) {
            if (tipo.getId() == id) {
                return Optional.of(tipo);
            }
        }
        return Optional.empty();
    }
    
    /**
     * Salva a lista de tipos no arquivo de texto.
     * Formato: id;nome
     */
    public void salvarEmArquivo() {
        List<String> linhas = new ArrayList<>();
        for (TipoDeDespesa tipo : tipos) {
            // Formato: id;nome
            String linha = tipo.getId() + ";" + tipo.getNome();
            linhas.add(linha);
        }
        GerenciadorDeArquivos.escreverArquivo(ARQUIVO_TIPOS, linhas);
    }

    /**
     * Carrega a lista de tipos do arquivo de texto.
     */
    public void carregarDeArquivo() {
        List<String> linhas = GerenciadorDeArquivos.lerArquivo(ARQUIVO_TIPOS);
        
        this.tipos.clear(); // Limpa a lista em memória
        int maiorId = 0;
        
        for (String linha : linhas) {
            String[] dados = linha.split(";");
            if (dados.length == 2) {
                try {
                    int id = Integer.parseInt(dados[0]);
                    String nome = dados[1];
                    this.tipos.add(new TipoDeDespesa(id, nome));
                    
                    if (id > maiorId) {
                        maiorId = id;
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Erro ao carregar tipo de despesa: " + linha);
                }
            }
        }
        // Garante que o próximo ID seja maior que o maior ID carregado
        this.proximoId = maiorId + 1;
    }
}