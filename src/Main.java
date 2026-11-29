import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        try {
            BancoDeDados.inicializar();
            System.out.println("Banco de dados pronto.");
        } catch (java.sql.SQLException erro) {
            System.out.println("Erro ao abrir o banco: " + erro.getMessage());
            return;
        }

        Scanner scanner = new Scanner(System.in);

        ArrayList<Produto> produtos;

        try {
            produtos = BancoDeDados.listarProdutos();
        } catch (java.sql.SQLException erro) {
            System.out.println("Erro ao carregar produtos: " + erro.getMessage());
            return;
        }

        int opcao;

        do {
            System.out.println("\n--- Controle de Estoque ---");
            System.out.println("1 - Registrar venda");
            System.out.println("2 - Registrar entrada");
            System.out.println("3 - Consultar estoque:");
            System.out.println("4 - Cadastras produto");
            System.out.println("0 - Sair");

            opcao = lerInteiro(scanner, "Escolha uma opção: ");

            Produto produtoSelecionado = null;

            if (opcao == 1 || opcao == 2) {

                int codigoDigitado = lerInteiro(scanner, "Digite o código do produto: ");

                for (Produto item : produtos) {
                    if (item.codigo == codigoDigitado) {
                        produtoSelecionado = item;
                        break;
                    }
                }

                if (produtoSelecionado == null) {
                    System.out.println("Produto não encontrado.");
                    continue;
                }
            }

            if (opcao == 1) {
                System.out.println("Quantas unidades você quer vender? ");

                int quantidadeVendida = lerInteiro(scanner, "Quantas unidades você quer vernder: ");

                if (quantidadeVendida <= 0) {
                    System.out.println("Digite uma quantidade maior que zero.");
                } else if (quantidadeVendida > produtoSelecionado.quantidadeEmEstoque) {
                    System.out.println("Estoque insuficiente.");
                } else {
                    int novoSaldo = produtoSelecionado.quantidadeEmEstoque - quantidadeVendida;

                    try {
                        BancoDeDados.atualizarSaldo(produtoSelecionado.codigo, novoSaldo);
                        produtoSelecionado.quantidadeEmEstoque = novoSaldo;
                        System.out.println("Venda registrada. Saldo atual: " + novoSaldo);
                    } catch (java.sql.SQLException erro) {
                        System.out.println("Erro ao salvar venda: " + erro.getMessage());
                    }
                }
            } else if (opcao == 2) {
                System.out.println("Quantas unidades chegaram? ");

                int quantidadeEntrada = lerInteiro(scanner, "Quantas unidades chegaram? ");

                if (quantidadeEntrada <= 0) {
                    System.out.println("Digite uma quantidade maior que zero.");
                } else {
                    int novoSaldo = produtoSelecionado.quantidadeEmEstoque + quantidadeEntrada;

                    try {
                        BancoDeDados.atualizarSaldo(produtoSelecionado.codigo, novoSaldo);
                        produtoSelecionado.quantidadeEmEstoque = novoSaldo;
                        System.out.println("Entrada registrada. Saldo atual: " + novoSaldo);
                    } catch (java.sql.SQLException erro) {
                        System.out.println("Erro ao salvar entrada: " + erro.getMessage());
                    }
                }
            } else if (opcao == 3) {
                for (Produto item : produtos) {
                    System.out.println(item.codigo + " - " + item.nome + " - " + item.quantidadeEmEstoque + " unidades");
                }
            } else if (opcao == 4) {
                scanner.nextLine();
                System.out.print("Nome do produto: ");
                String nomeNovo = scanner.nextLine().trim();

                if (nomeNovo.isEmpty()) {
                    System.out.println("O nome do produto é obrigatório.");
                } else {

                    try {
                        int codigo = BancoDeDados.cadastrarProduto(nomeNovo);
                        produtos.add(new Produto(codigo, nomeNovo, 0));
                        System.out.println("Produto cadastrado com o código " + codigo);
                    } catch (java.sql.SQLException erro) {
                        System.out.println("Erro ao cadastrar produto: " + erro.getMessage());
                    }
                }
            } else if (opcao != 0) {
                System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        System.out.println("Programa encerrado.");
        }

        private static int lerInteiro(Scanner scanner, String mensagem) {
        System.out.print(mensagem);

        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Digite um número inteiro: ");
        }

        return scanner.nextInt();
        }
    }