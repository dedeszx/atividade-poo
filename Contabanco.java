// Davi Augusto Domingos da Silva Alves
// RA 1261944157
public class Contabanco {
    String titular;
    String numeroConta;
    double saldo;
    void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }
    void sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }
    void exibirExtrato() {
        System.out.println("Extrato");
        System.out.println("Titular: " + titular);
        System.out.println("Conta: " + numeroConta);
        System.out.println("Saldo: R$ " + saldo);
    }
}