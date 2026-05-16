// Davi Augusto Domingos da SIlva Alves
//1261944157
public class Testacarro {
    public static void main(String[] args) throws Exception {
        Carro carro1 = new Carro();
        carro1.marca = "Chevrolet";  
        carro1.modelo = "Camaro";
        carro1.ano = 2012;
        carro1.acelerar(120);
        carro1.exibirDados();
    }
}