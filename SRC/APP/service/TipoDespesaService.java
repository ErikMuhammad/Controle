package SRC.APP.service;

import SRC.APP.TipoDeDespesa;
import SRC.APP.util.GerenciadorDeArquivos;
import java.util.ArrayList;
import java.util.List;

/**
 * Gerencia a lógica de negócios e persistência de Tipos de Despesa.
 * Requisito: Gerenciar Tipos de Despesa.
 */
public class TipoDespesaService {

    private List<TipoDeDespesa> tipos;
    private static final String ARQUIVO_TIPOS = "tipos_despesa.txt";

    public TipoDespesaService() {
        this.tipos = new ArrayList<>();
        // TODO: Chamar carregarDeArquivo()
    }
    
    public void criarTipo(String nome) {
        // TODO: Implementar lógica
    }
    
    public void editarTipo(int id, String novoNome) {
        // TODO: Implementar lógica
    }
    
    public void listarTipos() {
        // TODO: Implementar lógica
    }

    public void excluirTipo(int id) {
        // TODO: Implementar lógica
    }
    
    public void salvarEmArquivo() {
        // TODO: Implementar lógica (similar ao UsuarioService)
        // Formato: id;nome
    }
    
    public void carregarDeArquivo() {
        // TODO: Implementar lógica (similar ao UsuarioService)
    }
}