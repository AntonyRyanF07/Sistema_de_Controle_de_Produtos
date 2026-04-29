import java.util.ArrayList;

public class Estoque {
    private ArrayList<Produto> produtos = new ArrayList<>();

    public void adicionarProduto(String nome, int qtd) {
        produtos.add(new Produto(nome, qtd));
    }

    public void listarProdutos() {
        for (int i = 0; i < produtos.size(); i++) {
            Produto p = produtos.get(i);
            System.out.println(i + " - " + p.getNome() + " | Qtd: " + p.getQuantidade());
        }
    }

    public void atualizarQuantidade(int indice, int qtd) {
        if (indice >= 0 && indice < produtos.size()) {
            produtos.get(indice).adicionarQuantidade(qtd);
        }
    }
}