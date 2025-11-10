package SRC.APP.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Formatter;

/**
 * Classe utilitária para criptografar senhas.
 * Requisito: Criptografia de Senhas.
 */
public class CriptografiaUtil {

    /**
     * Criptografa uma senha usando SHA-256.
     */
    public static String criptografar(String senha) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(senha.getBytes());
            
            // Converte o byte array para Hex String
            Formatter formatter = new Formatter();
            for (byte b : hash) {
                formatter.format("%02x", b);
            }
            return formatter.toString();
            
        } catch (NoSuchAlgorithmException e) {
            System.err.println("Algoritmo de Criptografia não encontrado.");
            // Em um app real, tratar isso de forma mais robusta.
            return null;
        }
    }

    /**
     * Verifica se a senha digitada corresponde ao hash armazenado.
     */
    public static boolean verificarSenha(String senhaDigitada, String hashArmazenado) {
        String hashDaSenhaDigitada = criptografar(senhaDigitada);
        return hashDaSenhaDigitada != null && hashDaSenhaDigitada.equals(hashArmazenado);
    }
}