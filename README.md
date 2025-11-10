# Controle

Sistema de Controle de Despesas
📝 Descrição do Projeto

O Sistema de Controle de Despesas é uma aplicação em Java que permite ao usuário gerenciar despesas e pagamentos de forma organizada. O sistema realiza a conciliação das despesas, possibilita cadastro de usuários com senhas criptografadas e mantém o histórico das despesas utilizando arquivos de texto como banco de dados.

⚙️ Funcionalidades
Menu Principal

O menu principal oferece acesso rápido às principais funcionalidades do sistema:

Entrar Despesa: Adicionar novas despesas com descrição, valor, data de vencimento e categoria.

Anotar Pagamento: Registrar pagamentos de despesas, incluindo data e valor.

Listar Despesas em Aberto: Filtrar despesas pendentes por período.

Listar Despesas Pagas: Filtrar despesas pagas por período.

Gerenciar Tipos de Despesa: Criar, editar, listar e excluir categorias de despesas.

Gerenciar Usuários: Cadastrar e gerenciar usuários com login e senha criptografada.

Sair: Encerrar o sistema.

💰 Entrar Despesa

Permite adicionar uma nova despesa com os seguintes detalhes:

Descrição

Valor

Data de vencimento

Categoria (Ex: Alimentação, Transporte, etc.)

💵 Anotar Pagamento

Permite registrar pagamentos de despesas específicas, informando:

Data do pagamento

Valor pago

📊 Listar Despesas

Visualiza todas as despesas, filtradas por status ou categoria.
Após listar, oferece um submenu:

Editar despesa

Excluir despesa

Voltar ao menu principal

🗂 Gerenciar Tipos de Despesa

Permite criar, editar, listar e excluir categorias de despesas.

Tipos de despesas são armazenados em arquivo de texto separado.

👤 Gerenciar Usuários

Cadastro e gerenciamento de usuários com login e senha criptografada.

Senhas são armazenadas de forma segura em arquivo de texto separado.

🏗 Estrutura Técnica

Banco de Dados: Arquivos de texto para armazenamento de despesas, tipos de despesa e usuários.

Classes e Herança: Classes abstratas e concretas representam diferentes categorias de despesas (Transporte, Eventual, Supérfluo, etc.).

Interfaces e Polimorfismo: Interface Pagável define contratos comuns, e polimorfismo permite objetos se comportarem como suas classes pai.

Sobrecarga e Sobrescrita de Construtor: Permite criar despesas com diferentes detalhes e personalizar comportamentos nas subclasses.

Métodos e Atributos Estáticos: Mantêm informações globais, como contagem total de despesas.

Criptografia de Senhas: Garante a segurança das senhas dos usuários.

🖼 Fluxo do Sistema

Menu Principal
│
├─ Entrar Despesa
│    └─ Registrar nova despesa
│
├─ Anotar Pagamento
│    └─ Registrar pagamento de despesa
│
├─ Listar Despesas
│    ├─ Despesas Pendentes
│    └─ Despesas Pagas
│         └─ Editar / Excluir / Voltar
│
├─ Gerenciar Tipos de Despesa
│    └─ Criar / Editar / Listar / Excluir
│
├─ Gerenciar Usuários
│    └─ Cadastrar / Editar / Listar
│
└─ Sair

💻 Exemplos de Uso
// Exemplo de criação de uma despesa
Despesa transporte = new Transporte("Passagem de ônibus", 15.0, "10/11/2025");

// Exemplo de pagamento de despesa
transporte.anotarPagamento("10/11/2025", 15.0);

// Listar despesas pendentes
despesaController.listarDespesas(Status.PENDENTE);

🛠 Tecnologias Utilizadas

Java – Linguagem de programação
Arquivos de Texto – Armazenamento de dados persistente

🚀 Como Executar
Clone o repositório:    git clone https://github.com/ErikMuhammad/Controle.git
Compile o projeto:      javac src/app/Main.java
Execute o sistema:      java -cp src app.Main
