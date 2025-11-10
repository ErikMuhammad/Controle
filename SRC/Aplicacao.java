package SRC;

import SRC.APP.Despesa;
import SRC.APP.TipoDeDespesa;
import SRC.APP.model.DespesaAlimentacao;
import SRC.APP.model.DespesaSuperflua;
import SRC.APP.model.DespesaTransporte;
import SRC.APP.service.DespesaService;
import SRC.APP.service.TipoDespesaService;
import SRC.APP.service.UsuarioService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Aplicacao {

    private static TipoDespesaService tipoService = new TipoDespesaService();
    private static DespesaService despesaService = new DespesaService(tipoService);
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
                    entrarDespesa(scanner);
                    break;
                case 2:
                    anotarPagamento(scanner);
                    break;
                case 3:
                    listarDespesas(scanner, false);
                    break;
                case 4:
                   listarDespesas(scanner, true);
                    break;
                case 5:
                    gerenciarTipos(scanner); 
                    break;
                    
                case 6:
                    gerenciarUsuarios(scanner);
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
        /**
     * Sub-menu para Gerenciar Usuários.
     */
    private static void gerenciarUsuarios(Scanner scanner) {
        boolean rodando = true;
        while (rodando) {
            System.out.println("\n--- Gerenciar Usuários ---");
            System.out.println("1. Listar Usuários");
            System.out.println("2. Cadastrar Novo Usuário");
            System.out.println("3. Editar Senha de Usuário");
            System.out.println("4. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine(); // Consumir o "Enter"

            switch (opcao) {
                case 1:
                    usuarioService.listarUsuarios();
                    break;
                case 2:
                    System.out.print("Digite o login do novo usuário: ");
                    String login = scanner.nextLine();
                    System.out.print("Digite a senha: ");
                    String senha = scanner.nextLine();
                    usuarioService.cadastrarUsuario(login, senha);
                    break;
                case 3:
                    System.out.print("Digite o ID do usuário a editar: ");
                    int idEditar = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Digite a nova senha: ");
                    String novaSenha = scanner.nextLine();
                    usuarioService.editarUsuario(idEditar, null, novaSenha); // (null para novoLogin, não vamos alterar por enquanto)
                    break;
                case 4:
                    rodando = false; // Sai do loop e volta ao menu principal
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }
    /**
     * Método auxiliar para ler uma data do usuário.
     */
    private static LocalDate lerData(Scanner scanner, String prompt) {
        while (true) {
            try {
                System.out.print(prompt + " (AAAA-MM-DD): ");
                return LocalDate.parse(scanner.nextLine());
            } catch (DateTimeParseException e) {
                System.out.println("Data inválida. Use o formato AAAA-MM-DD.");
            }
        }
    }

    /**
     * Opção 1: Entrar Despesa.
     */
    private static void entrarDespesa(Scanner scanner) {
        System.out.println("\n--- Entrar Nova Despesa ---");
        
        // 1. Escolher o Tipo (Categoria)
        System.out.println("Escolha o Tipo de Despesa:");
        tipoService.listarTipos();
        System.out.print("Digite o ID do Tipo: ");
        int tipoId = scanner.nextInt();
        scanner.nextLine(); // Consome o Enter
        
        Optional<TipoDeDespesa> tipoOpt = tipoService.buscarPorId(tipoId);
        if (!tipoOpt.isPresent()) {
            System.out.println("Erro: Tipo de despesa não encontrado.");
            return;
        }
        TipoDeDespesa tipo = tipoOpt.get();

        // 2. Escolher a Categoria (Sub-classe)
        System.out.println("Escolha a Categoria (1=Alimentação, 2=Transporte, 3=Supérfluo): ");
        int categoria = scanner.nextInt();
        scanner.nextLine(); // Consome o Enter
        
        // 3. Pegar dados comuns
        System.out.print("Digite a descrição: ");
        String descricao = scanner.nextLine();
        System.out.print("Digite o valor: ");
        double valor = scanner.nextDouble();
        scanner.nextLine(); // Consome o Enter
        LocalDate vencimento = lerData(scanner, "Digite a data de vencimento");
        
        int novoId = despesaService.getProximoId();
        Despesa novaDespesa = null;
        
        // 4. Instanciar o objeto correto (Polimorfismo)
        switch (categoria) {
            case 1:
                novaDespesa = new DespesaAlimentacao(novoId, descricao, valor, vencimento, tipo);
                break;
            case 2:
                novaDespesa = new DespesaTransporte(novoId, descricao, valor, vencimento, tipo);
                break;
            case 3:
                novaDespesa = new DespesaSuperflua(novoId, descricao, valor, vencimento, tipo);
                break;
            default:
                System.out.println("Categoria inválida.");
                return;
        }
        
        // 5. Enviar para o serviço
        despesaService.entrarDespesa(novaDespesa);
    }

    /**
     * Opção 2: Anotar Pagamento.
     */
    private static void anotarPagamento(Scanner scanner) {
        System.out.println("\n--- Anotar Pagamento ---");
        System.out.print("Digite o ID da despesa a ser paga: ");
        int idDespesa = scanner.nextInt();
        scanner.nextLine(); // Consome o Enter
        
        LocalDate dataPagamento = lerData(scanner, "Digite a data do pagamento");
        
        despesaService.anotarPagamento(idDespesa, dataPagamento);
    }

    /**
     * Opção 3 e 4: Listar Despesas (em aberto ou pagas).
     */
    private static void listarDespesas(Scanner scanner, boolean pagas) {
        String titulo = pagas ? "Pagas" : "em Aberto";
        System.out.println("\n--- Listar Despesas " + titulo + " ---");
        
        LocalDate inicio = lerData(scanner, "Digite a data de INÍCIO do período");
        LocalDate fim = lerData(scanner, "Digite a data de FIM do período");
        
        List<Despesa> lista = despesaService.listarDespesas(pagas, inicio, fim);
        
        if (lista.isEmpty()) {
            System.out.println("Nenhuma despesa encontrada para este período.");
            return;
        }
        
        // Imprime o cabeçalho
        System.out.printf("%-5s %-20s %-10s %-12s %-15s%n", 
            "ID", "Descrição", "Valor", "Vencimento", "Categoria");
        System.out.println("------------------------------------------------------------------");
        
        for (Despesa d : lista) {
            System.out.printf("%-5d %-20s %-10.2f %-12s %-15s%n",
                d.getId(),
                d.getDescricao(),
                d.getValorPendente(), // Usa o método polimórfico (pode ter juros)
                d.getDataVencimento().toString(),
                d.getCategoriaDespesa() // Usa o método polimórfico
            );
        }
        
        // Submenu (Requisito: Editar/Excluir)
        System.out.println("\n--- Submenu de Ações ---");
        System.out.println("1. Editar Despesa");
        System.out.println("2. Excluir Despesa");
        System.out.println("3. Voltar ao Menu Principal");
        System.out.print("Escolha uma opção: ");
        
        int opcao = scanner.nextInt();
        scanner.nextLine(); // Consome o Enter
        
        switch (opcao) {
            case 1:
                System.out.print("Digite o ID da despesa para EDITAR: ");
                int idEditar = scanner.nextInt();
                scanner.nextLine();
                // TODO: Pedir novos dados (descrição, valor)
                // despesaService.editarDespesa(idEditar, novaDesc, novoValor);
                System.out.println("Funcionalidade 'Editar' ainda em construção.");
                break;
            case 2:
                System.out.print("Digite o ID da despesa para EXCLUIR: ");
                int idExcluir = scanner.nextInt();
                scanner.nextLine();
                despesaService.excluirDespesa(idExcluir);
                break;
            case 3:
                return;
            default:
                System.out.println("Opção inválida.");
        }
    }
}