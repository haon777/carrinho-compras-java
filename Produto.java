public class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    // Getters para o Carrinho conseguir ler os dados
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
}