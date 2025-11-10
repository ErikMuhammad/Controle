package SRC;

import SRC.APP.service.DespesaService;
import SRC.APP.service.TipoDespesaService;
import SRC.APP.service.UsuarioService;
import java.util.Scanner;

public class Aplicacao {

    // Instancia os serviços que contêm as regras de negócio
    private static DespesaService despesaService = new DespesaService();
    private static TipoDespesaService tipoService = new TipoDespesaService();
    private static UsuarioService usuarioService = new UsuarioService();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean executando = true;

        System.out.println("--- Bem-vindo ao Sistema de Controle de Despesas ---");
        while (executando) {
            exibirMenu();
            int opcao = scanner.nextInt();
            scanner.nextLine();
            switch (opcao) {
                case 1:
                    System.out.println("Opção 1: Entrar Despesa");
                    break;
                case 2:
                    System.out.println("Opção 2: Anotar Pagamento");
                    break;
                case 3:
                    System.out.println("Opção 3: Listar Despesas em Aberto");
                    break;
                case 4:
                    System.out.println("Opção 4: Listar Despesas Pagas");
                    break;
                case 5:
                    gerenciarTipos(scanner); 
                    break;
                    
                case 6:
                    System.out.println("Opção 6: Gerenciar Usuários");
                    break;
                case 7:
                    System.out.println("Saindo...");
                    executando = false;
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
        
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
    
private static void gerenciarTipos(Scanner scanner) {
    boolean rodando = true;
    while (rodando) {
        System.out.println("\n--- Gerenciar Tipos de Despesa ---");
        System.out.println("1. Listar Tipos");
        System.out.println("2. Criar Novo Tipo");
        System.out.println("3. Editar Tipo");
        System.out.println("4. Excluir Tipo");
        System.out.println("5. Voltar ao Menu Principal");
        System.out.print("Escolha uma opção: ");

        int opcao = scanner.nextInt();
        scanner.nextLine(); 
        switch (opcao) {
            case 1:
                tipoService.listarTipos();
                break;
            case 2:
                System.out.print("Digite o nome do novo tipo: ");
                String nome = scanner.nextLine();
                tipoService.criarTipo(nome);
                break;
            case 3:
                System.out.print("Digite o ID do tipo a editar: ");
                int idEditar = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Digite o novo nome: ");
                String novoNome = scanner.nextLine();
                tipoService.editarTipo(idEditar, novoNome);
                break;
            case 4:
                System.out.print("Digite o ID do tipo a excluir: ");
                int idExcluir = scanner.nextInt();
                scanner.nextLine();
                tipoService.excluirTipo(idExcluir);
                break;
            case 5:
                rodando = false; 
                break;
            default:
                System.out.println("Opção inválida.");
        }
    }
}
}