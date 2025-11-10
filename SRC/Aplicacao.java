package SRC;

import SRC.APP.service.DespesaService;
import SRC.APP.service.TipoDespesaService;
import SRC.APP.service.UsuarioService;
import java.util.Scanner;

/**
 * Classe principal que executa o sistema e exibe o Menu.
 * Requisito: Menu Principal.
 */
public class Aplicacao {

    // Instancia os serviços que contêm as regras de negócio
    private static DespesaService despesaService = new DespesaService();
    private static TipoDespesaService tipoService = new TipoDespesaService();
    private static UsuarioService usuarioService = new UsuarioService();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean executando = true;

        System.out.println("--- Bem-vindo ao Sistema de Controle de Despesas ---");
        // TODO: Implementar tela de Login (chamar usuarioService.autenticar())
        
        while (executando) {
            exibirMenu();
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Consumir o "Enter"

            switch (opcao) {
                case 1:
                    System.out.println("Opção 1: Entrar Despesa");
                    // TODO: Chamar método para 'entrarDespesa(scanner)'
                    break;
                case 2:
                    System.out.println("Opção 2: Anotar Pagamento");
                    // TODO: Chamar método para 'anotarPagamento(scanner)'
                    break;
                case 3:
                    System.out.println("Opção 3: Listar Despesas em Aberto");
                    // TODO: Chamar método para 'listarDespesasEmAberto(scanner)'
                    break;
                case 4:
                    System.out.println("Opção 4: Listar Despesas Pagas");
                    // TODO: Chamar método para 'listarDespesasPagas(scanner)'
                    break;
                case 5:
                    System.out.println("Opção 5: Gerenciar Tipos de Despesa");
                    // TODO: Chamar método para 'gerenciarTipos(scanner)'
                    break;
                case 6:
                    System.out.println("Opção 6: Gerenciar Usuários");
                    // TODO: Chamar método para 'gerenciarUsuarios(scanner)'
                    break;
                case 7:
                    System.out.println("Saindo...");
                    executando = false;
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
        
        // TODO: Antes de sair, chamar os métodos salvarEmArquivo() de todos os serviços.
        // ex: despesaService.salvarEmArquivo();
        
        scanner.close();
        System.out.println("Sistema encerrado.");
    }

    private static void exibirMenu() {
        System.out.println("\n--- Menu Principal ---");
        System.out.println("1. Entrar Despesa");
        System.out.println("2. Anotar Pagamento");
        System.out.println("3. Listar Despesas em Aberto no período");
        System.out.println("4. Listar Despesas Pagas no período");
        System.out.println("5. Gerenciar Tipos de Despesa");
        System.out.println("6. Gerenciar Usuários");
        System.out.println("7. Sair");
        System.out.print("Escolha uma opção: ");
    }
    
    // TODO: Criar os métodos auxiliares que o menu chama
    // Ex: private static void gerenciarUsuarios(Scanner scanner) { ... }
    // Ex: private static void entrarDespesa(Scanner scanner) { ... }
}