package SRC.APP;

public class Usuario {
    
    private int id;
    private String login;
    private String senhaCriptografada;

    // Construtor
    public Usuario(int id, String login, String senhaCriptografada) {
        this.id = id;
        this.login = login;
        this.senhaCriptografada = senhaCriptografada;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public String getSenhaCriptografada() {
        return senhaCriptografada;
    }

    // (O Setter da senha só deve ser usado pelo UsuarioService)
    public void setSenhaCriptografada(String senhaCriptografada) {
        this.senhaCriptografada = senhaCriptografada;
    }
}