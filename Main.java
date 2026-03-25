import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Carrinho meuCarrinho = new Carrinho();
        
        // Catálogo de produtos (Estoque da loja)
        ArrayList<Produto> catalogo = new ArrayList<>();
        catalogo.add(new Produto("Mouse Gamer", 150.00));
        catalogo.add(new Produto("Teclado Mecânico", 350.00));
        catalogo.add(new Produto("Monitor 144Hz", 1200.00));
        catalogo.add(new Produto("Peça Original Marea", 450.00));
        catalogo.add(new Produto("Capa de Banco Mobi", 80.00));

        int opcao = 0;

        while (opcao != 5) {
            System.out.println("\n--- LOJA MULTI-COISAS DO NOAH ---");
            System.out.println("1 - Ver Catálogo e Comprar");
            System.out.println("2 - Ver Meu Carrinho");
            System.out.println("3 - Remover Item do Carrinho");
            System.out.println("4 - Finalizar Compra");
            System.out.println("5 - Sair");
            System.out.print("Escolha: ");
            opcao = leitor.nextInt();

            if (opcao == 1) {
                System.out.println("\n--- VITRINE DISPONÍVEL ---");
                for (int i = 0; i < catalogo.size(); i++) {
                    System.out.printf("[%d] %s - R$ %.2f\n", i, catalogo.get(i).getNome(), catalogo.get(i).getPreco());
                }
                System.out.print("Digite o ID do produto para adicionar: ");
                int escolha = leitor.nextInt();
                if (escolha >= 0 && escolha < catalogo.size()) {
                    meuCarrinho.adicionarProduto(catalogo.get(escolha));
                } else {
                    System.out.println(">>> ID inválido!");
                }

            } else if (opcao == 2) {
                meuCarrinho.exibirCarrinho();

            } else if (opcao == 3) {
                meuCarrinho.exibirCarrinho();
                if (meuCarrinho.calcularTotal() > 0) {
                    System.out.print("Digite o ID [número entre colchetes] para remover: ");
                    int idRemover = leitor.nextInt();
                    meuCarrinho.removerProduto(idRemover);
                }

            } else if (opcao == 4) {
                if (meuCarrinho.calcularTotal() > 0) {
                    System.out.printf("Total da compra: R$ %.2f. Confirmar? (1-Sim / 2-Não): ", meuCarrinho.calcularTotal());
                    int confirma = leitor.nextInt();
                    if (confirma == 1) {
                        System.out.println(">>> Pagamento aprovado! Obrigado pela compra, Noah.");
                        meuCarrinho.limparCarrinho();
                    }
                } else {
                    System.out.println(">>> Adicione itens antes de finalizar!");
                }
            }
        }
        System.out.println("Encerrando sistema da loja...");
    }
}