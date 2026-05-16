// Davi Augusto Domingos da Silva Alves
// RA 1261944157
public class Testbanco {
    public static void main(String[] args) {
        Contabanco conta = new Contabanco();
        conta.titular = "Carlos Souza";
        conta.numeroConta = "0042-7";
        conta.saldo = 0;
        conta.depositar(1500.00);
        conta.depositar(250.00);
        conta.sacar(300.00);
        conta.exibirExtrato();
    }
}