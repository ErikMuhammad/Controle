package SRC.APP.util;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;

/**
 * Classe utilitária para ler e escrever em arquivos de texto.
 * Requisito: Banco de Dados em Arquivos de Texto.
 */
public class GerenciadorDeArquivos {

    public static List<String> lerArquivo(String nomeArquivo) {
        try {
            return Files.readAllLines(Paths.get(nomeArquivo));
        } catch (IOException e) {
            System.err.println("Erro ao ler arquivo: " + nomeArquivo);
            return Collections.emptyList(); // Retorna lista vazia em caso de erro
        }
    }

    public static void escreverArquivo(String nomeArquivo, List<String> linhas) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nomeArquivo))) {
            for (String linha : linhas) {
                writer.write(linha);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Erro ao escrever arquivo: " + nomeArquivo);
        }
    }
}