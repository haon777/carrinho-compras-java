import java.util.ArrayList;

public class Carrinho {
    private ArrayList<Produto> itens;

    public Carrinho() {
        this.itens = new ArrayList<>();
    }

    public void adicionarProduto(Produto p) {
        this.itens.add(p);
        System.out.println(">>> " + p.getNome() + " adicionado ao carrinho!");
    }

    public void removerProduto(int indice) {
        if (indice >= 0 && indice < itens.size()) {
            Produto removido = itens.remove(indice);
            System.out.println(">>> " + removido.getNome() + " removido com sucesso!");
        } else {
            System.out.println(">>> Erro: ID do item não encontrado no carrinho.");
        }
    }

    public void exibirCarrinho() {
        System.out.println("\n--- SEU CARRINHO ATUAL ---");
        if (itens.isEmpty()) {
            System.out.println("O carrinho está vazio.");
        } else {
            for (int i = 0; i < itens.size(); i++) {
                Produto p = itens.get(i);
                System.out.printf("[%d] %s - R$ %.2f\n", i, p.getNome(), p.getPreco());
            }
            System.out.printf("VALOR TOTAL: R$ %.2f\n", calcularTotal());
        }
    }

    public double calcularTotal() {
        double total = 0;
        for (Produto p : itens) {
            total += p.getPreco();
        }
        return total;
    }

    public void limparCarrinho() {
        itens.clear();
    }
}