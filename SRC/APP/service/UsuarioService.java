package SRC.APP.service;

import SRC.APP.Usuario;
import SRC.APP.util.CriptografiaUtil;
import SRC.APP.util.GerenciadorDeArquivos;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Gerencia a lógica de negócios e persistência de Usuários.
 * Requisito: Gerenciar Usuários, Criptografia, Arquivos.
 */
public class UsuarioService {
    
    private List<Usuario> usuarios;
    private static final String ARQUIVO_USUARIOS = "usuarios.txt";
    private int proximoId;

    public UsuarioService() {
        this.usuarios = new ArrayList<>();
        this.proximoId = 1;
        carregarDeArquivo(); // Carrega os usuários ao iniciar
    }

    /**
     * Cadastra um novo usuário com senha criptografada.
     */
    public void cadastrarUsuario(String login, String senha) {
        // Verifica se o login já existe
        for (Usuario u : usuarios) {
            if (u.getLogin().equalsIgnoreCase(login)) {
                System.out.println("Erro: O login '" + login + "' já está em uso.");
                return;
            }
        }
        
        String senhaCriptografada = CriptografiaUtil.criptografar(senha);
        
        Usuario novoUsuario = new Usuario(proximoId, login, senhaCriptografada);
        this.usuarios.add(novoUsuario);
        this.proximoId++; // Incrementa o ID para o próximo
        
        System.out.println("Usuário cadastrado com sucesso! ID: " + novoUsuario.getId());
        salvarEmArquivo(); // Salva a mudança no arquivo
    }
    
    /**
     * Edita o login e/ou senha de um usuário existente.
     */
    public void editarUsuario(int id, String novoLogin, String novaSenha) {
        Optional<Usuario> usuarioParaEditar = buscarPorId(id);
        
        if (!usuarioParaEditar.isPresent()) {
            System.out.println("Erro: Usuário com ID " + id + " não encontrado.");
            return;
        }

        Usuario usuario = usuarioParaEditar.get();
        usuario.getLogin(); // (Aqui você poderia atualizar o login, se quisesse)

        if (novaSenha != null && !novaSenha.isEmpty()) {
            String senhaCriptografada = CriptografiaUtil.criptografar(novaSenha);
            usuario.setSenhaCriptografada(senhaCriptografada);
            System.out.println("Senha do usuário " + id + " atualizada.");
        }
        
        salvarEmArquivo();
    }

    /**
     * Lista todos os usuários cadastrados (sem a senha).
     */
    public void listarUsuarios() {
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }
        System.out.println("--- Usuários Cadastrados ---");
        for (Usuario u : usuarios) {
            System.out.println("ID: " + u.getId() + ", Login: " + u.getLogin());
        }
    }

    /**
     * Autentica um usuário comparando o hash da senha.
     * (Ainda não vamos usar no menu, mas é essencial para o Login)
     */
    public boolean autenticarUsuario(String login, String senhaDigitada) {
        for (Usuario u : usuarios) {
            if (u.getLogin().equalsIgnoreCase(login)) {
                return CriptografiaUtil.verificarSenha(senhaDigitada, u.getSenhaCriptografada());
            }
        }
        return false; // Usuário não encontrado
    }

    /**
     * Método auxiliar para encontrar um usuário pelo ID.
     */
    public Optional<Usuario> buscarPorId(int id) {
        for (Usuario u : usuarios) {
            if (u.getId() == id) {
                return Optional.of(u);
            }
        }
        return Optional.empty();
    }
    
    /**
     * Salva a lista de usuários no arquivo de texto.
     * Formato: id;login;senhaCriptografada
     */
    public void salvarEmArquivo() {
        List<String> linhas = new ArrayList<>();
        for (Usuario u : usuarios) {
            // Formato: id;login;senhaCriptografada
            String linha = u.getId() + ";" + u.getLogin() + ";" + u.getSenhaCriptografada();
            linhas.add(linha);
        }
        GerenciadorDeArquivos.escreverArquivo(ARQUIVO_USUARIOS, linhas);
    }
    
    /**
     * Carrega a lista de usuários do arquivo de texto.
     */
    public void carregarDeArquivo() {
        List<String> linhas = GerenciadorDeArquivos.lerArquivo(ARQUIVO_USUARIOS);
        
        this.usuarios.clear();
        int maiorId = 0;
        
        for (String linha : linhas) {
            String[] dados = linha.split(";");
            if (dados.length == 3) {
                try {
                    int id = Integer.parseInt(dados[0]);
                    String login = dados[1];
                    String senhaCriptografada = dados[2];
                    
                    this.usuarios.add(new Usuario(id, login, senhaCriptografada));
                    
                    if (id > maiorId) {
                        maiorId = id;
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Erro ao carregar usuário: " + linha);
                }
            }
        }
        this.proximoId = maiorId + 1; // Garante o próximo ID correto
    }
}