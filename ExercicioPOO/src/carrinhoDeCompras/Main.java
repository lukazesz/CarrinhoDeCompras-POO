package carrinhoDeCompras;

public class Main {

    public static void main(String[] args) {

        // Criando um objeto da classe Carrinho
        Carrinho carrinho = new Carrinho();

        // Adicionando itens
        carrinho.adicionarItemNoCarrinho("Arroz");
        carrinho.adicionarItemNoCarrinho("Feijão");
        carrinho.adicionarItemNoCarrinho("Café");

        System.out.println();

        // Mostrando os itens
        carrinho.mostrarItensDoCarrinho();

        System.out.println();

        // Mostrando quantidade de itens
        carrinho.mostrarQuantidadeItens();

        System.out.println();

        // Removendo um item
        carrinho.removerItemDoCarrinho("Feijão");

        System.out.println();

        // Mostrando novamente os itens
        carrinho.mostrarItensDoCarrinho();

        System.out.println();

        // Mostrando novamente a quantidade
        carrinho.mostrarQuantidadeItens();
    }
}