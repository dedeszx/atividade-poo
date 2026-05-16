// Davi Augusto Domingos da Silva Alves
// RA 1261944157
public class Testaproduto {
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.nome = "Caneta Azul";
        produto.preco = 2.50;
        produto.quantidadeEstoque = 100;
        produto.vender(30);
        produto.exibirInformacoes();
    }
}