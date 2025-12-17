package SistemadeVendasComAutenticação;

import java.util.Scanner;

public class Programa {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ServicoDeVenda sistema = new ServicoDeVenda();

        int opcaoInicial = -1;
        int opcaoMenu = -1;


        sistema.cadastrarProduto(1, "Teclado", 150.0, 10);
        sistema.cadastrarProduto(2, "Mouse RGB", 80.0, 5);
        sistema.cadastrarProduto(3, "Monitor 24'", 900.0, 6);

        //Login
        sistema.cadastrarUsuario("admin", "123");

        while (opcaoInicial != 0) {

            System.out.println("\n=== BEM-VINDO AO SISTEMA DE VENDAS ===");
            System.out.println("1 - Já tenho login");
            System.out.println("2 - Criar novo usuário");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcaoInicial = sc.nextInt();
            sc.nextLine(); 

            switch (opcaoInicial) {

                case 1 -> {
                    System.out.print("Usuário: ");
                    String usuario = sc.nextLine();

                    System.out.print("Senha: ");
                    String senha = sc.nextLine();

                    if (!sistema.autenticarUsuario(usuario, senha)) {
                        System.out.println("Login inválido.");
                        break;
                    }


                    opcaoMenu = -1;
                    while (opcaoMenu != 0) {

                        System.out.println("\n=== MENU PRINCIPAL ===");
                        System.out.println("1 - Realizar venda");
                        System.out.println("2 - Relatório de vendas");
                        System.out.println("3 - Cadastrar produto");
                        System.out.println("4 - Listar produtos");
                        System.out.println("0 - Sair");
                        System.out.print("Escolha: ");
                        opcaoMenu = sc.nextInt();
                        sc.nextLine();

                        switch (opcaoMenu) {

                            case 1 -> {
                                System.out.print("Código do produto: ");
                                int codigo = sc.nextInt();
                                sc.nextLine();

                                Produto produto = sistema.buscarProdutoPorCodigo(codigo);

                                if (produto == null) {
                                    System.out.println("Produto não encontrado.");
                                    break;
                                }

                                System.out.print("Quantidade: ");
                                int quantidade = sc.nextInt();
                                sc.nextLine();

                                sistema.realizarVenda(produto, quantidade);
                            }

                            case 2 -> sistema.exibirRelatorioVendas();

                            case 3 -> {
                                System.out.println("\n=== CADASTRO DE PRODUTO ===");

                                System.out.print("Código: ");
                                int codigo = sc.nextInt();
                                sc.nextLine();

                                System.out.print("Nome: ");
                                String nome = sc.nextLine();

                                System.out.print("Preço: ");
                                double preco = sc.nextDouble();
                                sc.nextLine();

                                System.out.print("Quantidade em estoque: ");
                                int quantidade = sc.nextInt();
                                sc.nextLine();

                                sistema.cadastrarProduto(codigo, nome, preco, quantidade);
                                System.out.println("Produto cadastrado com sucesso!");
                            }

                            case 4 -> sistema.listarProdutos();

                            case 0 -> System.out.println("Saindo.");

                            default -> System.out.println("Opção inválida.");
                        }
                    }
                }

                case 2 -> {
                    System.out.println("\n=== CADASTRO DE USUÁRIO ===");

                    System.out.print("Novo usuário: ");
                    String novoUsuario = sc.nextLine();

                    System.out.print("Senha: ");
                    String novaSenha = sc.nextLine();

                    sistema.cadastrarUsuario(novoUsuario, novaSenha);
                    System.out.println("Usuário cadastrado com sucesso!");
                }

                case 0 -> System.out.println("Encerrando o sistema...");

                default -> System.out.println("Opção inválida.");
            }
        }

        sc.close();
    }
}
