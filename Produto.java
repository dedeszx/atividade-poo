// Davi Augusto Domingos da Silva Alves
// RA 1261944157
public class Produto {

    String nome;
    double preco;
    int quantidadeEstoque;

    void vender(int quantidade) {

        if (quantidade <= quantidadeEstoque) {
            quantidadeEstoque -= quantidade;
            System.out.println("Venda realizada.");
        } else {
            System.out.println("Estoque insuficiente.");
        }
    }

    void repor(int quantidade) {
        quantidadeEstoque += quantidade;
    }

    double calcularValorTotal() {
        return preco * quantidadeEstoque;
    }

    void exibirInformacoes() {

        System.out.println("Produto: " + nome +
                " | Preço: R$ " + preco +
                " | Estoque: " + quantidadeEstoque + " unidades");

        System.out.println("Valor total em estoque: R$ " +
                calcularValorTotal());
    }
}