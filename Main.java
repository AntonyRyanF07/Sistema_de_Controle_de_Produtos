import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Estoque estoque = new Estoque();
        int opcao;

        do {
            System.out.println("\n1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Atualizar quantidade");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Quantidade: ");
                    int qtd = sc.nextInt();
                    estoque.adicionarProduto(nome, qtd);
                    break;

                case 2:
                    estoque.listarProdutos();
                    break;

                case 3:
                    estoque.listarProdutos();
                    System.out.print("Indice: ");
                    int i = sc.nextInt();
                    System.out.print("Quantidade a adicionar: ");
                    int q = sc.nextInt();
                    estoque.atualizarQuantidade(i, q);
                    break;
            }

        } while (opcao != 0);

        sc.close();
    }
}