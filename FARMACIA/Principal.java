import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Farmacia farmacia = new Farmacia();
        int opcao;

        do {
            System.out.println("\n=== SISTEMA DE FARMÁCIA ===");
            System.out.println("1 - Adicionar produto");
            System.out.println("2 - Remover produto");
            System.out.println("3 - Listar produtos");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); 

            switch (opcao) {
                case 1:
                    adicionarProduto(sc, farmacia);
                    break;

                case 2:
                    System.out.print("Digite o código do produto: ");
                    int codigo = sc.nextInt();
                    farmacia.removerProduto(codigo);
                    break;

                case 3:
                    farmacia.listarProdutos();
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }

    // ========teste para add================================

    private static void adicionarProduto(Scanner sc, Farmacia farmacia) {

        System.out.println("\nTipo de produto:");
        System.out.println("1 - Analgésico");
        System.out.println("2 - Fralda");
        System.out.println("3 - Vitamina");
        System.out.print("Escolha: ");
        int tipo = sc.nextInt();
        sc.nextLine();

        System.out.print("Código: ");
        int codigo = sc.nextInt();
        sc.nextLine();

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Preço: ");
        double preco = sc.nextDouble();

        System.out.print("Quantidade: ");
        int quantidade = sc.nextInt();
        sc.nextLine();

        Produto produto = null;

        switch (tipo) {

            case 1: // Analgésico
                System.out.print("Princípio ativo: ");
                String principio = sc.nextLine();

                System.out.print("Necessita receita? (true/false): ");
                boolean receita = sc.nextBoolean();
                sc.nextLine();

                System.out.print("Laboratório: ");
                String laboratorio = sc.nextLine();

                produto = new Analgesico(
                        codigo, nome, preco, quantidade,
                        principio, receita, laboratorio
                );
                break;

            case 2: // Fralda
                sc.nextLine();
                System.out.print("Faixa etária: ");
                String faixa = sc.nextLine();

                System.out.print("Hipoalergênica? (true/false): ");
                boolean hipo = sc.nextBoolean();
                sc.nextLine();

                System.out.print("Marca: ");
                String marcaFralda = sc.nextLine();

                System.out.print("Tamanho (P/M/G/XG): ");
                String tamanho = sc.nextLine();

                produto = new Fralda(
                        codigo, nome, preco, quantidade,
                        faixa, hipo, marcaFralda, tamanho
                );
                break;

            case 3: // Vitamina
                sc.nextLine();
                System.out.print("Objetivo: ");
                String objetivo = sc.nextLine();

                System.out.print("Forma (cápsula, pó, etc.): ");
                String forma = sc.nextLine();

                System.out.print("Marca: ");
                String marcaVit = sc.nextLine();

                System.out.print("Tipo da vitamina: ");
                String tipoVit = sc.nextLine();

                produto = new Vitamina(
                        codigo, nome, preco, quantidade,
                        objetivo, forma, marcaVit, tipoVit
                );
                break;

            default:
                System.out.println("Tipo inválido!");
                return;
        }

        farmacia.adicionarProduto(produto);
    }
}
