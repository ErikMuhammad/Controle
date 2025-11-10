package SRC.APP.service;

import SRC.APP.Usuario;
import SRC.APP.util.CriptografiaUtil;
import SRC.APP.util.GerenciadorDeArquivos;

import java.util.ArrayList;
import java.util.List;

/**
 * Gerencia a lógica de negócios e persistência de Usuários.
 * Requisito: Gerenciar Usuários, Criptografia, Arquivos.
 */
public class UsuarioService {
    
    private List<Usuario> usuarios;
    private static final String ARQUIVO_USUARIOS = "usuarios.txt";

    public UsuarioService() {
        this.usuarios = new ArrayList<>();
        // TODO: Chamar o método carregarDeArquivo() aqui
    }

    public void cadastrarUsuario(String login, String senha) {
        String senhaCriptografada = CriptografiaUtil.criptografar(senha);
        // TODO: Gerar um novo ID (ex: usuarios.size() + 1)
        int id = 1; // Placeholder
        Usuario novoUsuario = new Usuario(id, login, senhaCriptografada);
        this.usuarios.add(novoUsuario);
        System.out.println("Usuário cadastrado!");
        // TODO: Chamar salvarEmArquivo()
    }
    
    public void editarUsuario(int id, String novoLogin, String novaSenha) {
        // TODO: Encontrar usuário pelo ID e atualizar
    }

    public void listarUsuarios() {
        for (Usuario u : usuarios) {
            System.out.println("ID: " + u.getId() + ", Login: " + u.getLogin());
        }
    }
    
    public void salvarEmArquivo() {
        List<String> linhas = new ArrayList<>();
        // TODO: Converter cada 'Usuario' para uma linha de String
        // Formato: id;login;senhaCriptografada
        GerenciadorDeArquivos.escreverArquivo(ARQUIVO_USUARIOS, linhas);
    }
    
    public void carregarDeArquivo() {
        List<String> linhas = GerenciadorDeArquivos.lerArquivo(ARQUIVO_USUARIOS);
        // TODO: Limpar a lista 'usuarios'
        // TODO: Fazer o parse de cada linha para um objeto 'Usuario'
        // Ex: String[] dados = linha.split(";");
    }
}