package carrinhoDeCompras;
import java.util.ArrayList;

public class Carrinho {
    private ArrayList<String> itens;

    public Carrinho() {

        // Cria uma lista vazia
        this.itens = new ArrayList<>();
    }

    public void adicionarItemNoCarrinho(String item) {

        // add() adiciona um novo elemento na lista
        itens.add(item);
        System.out.println(item + " foi adicionado ao carrinho.");
    }

    public void removerItemDoCarrinho(String item) {

        // contains() verifica se o item existe na lista
        if (itens.contains(item)) {
            // remove() remove o item encontrado
            itens.remove(item);
            System.out.println(item + " foi removido do carrinho.");
        } else {
            System.out.println("O item " + item + " não está no carrinho.");
        }
    }

    public void mostrarItensDoCarrinho() {
        // Verifica se o carrinho está vazio
        if (itens.isEmpty()) {
            System.out.println("O carrinho está vazio.");
        } else {
            System.out.println("Itens do carrinho:");

            // Percorre todos os elementos da lista
            for (String item : itens) {
                System.out.println("- " + item);
            }
        }
    }

    public void mostrarQuantidadeItens() {

        // size() retorna a quantidade de elementos da lista
        System.out.println("Quantidade de itens: " + itens.size());
    }
}
