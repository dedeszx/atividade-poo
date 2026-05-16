// Davi Augusto Domingos da Silva Alves
// RA 1261944157
// Utilizei IA pois não estava conseguindo fazer esse então pedi orientações onde estavam os erros.
public class Celular {
    String marca;
    String modelo;
    int bateria;
    boolean ligado;
    double armazenamentoUsado;
    double armazenamentoTotal;
    void ligar() {
        if (bateria > 0) {
            ligado = true;
            System.out.println("Celular ligado.");
        } else {
            System.out.println("Bateria insuficiente.");
        }
    }
    void desligar() {
        ligado = false;
        System.out.println("Celular desligado.");
    }
    void carregarBateria(int percentual) {
        bateria += percentual;
        if (bateria > 100) {
            bateria = 100;
        }
        System.out.println("Bateria carregada.");
    }
    void usarArmazenamento(double gb) {
        if (armazenamentoUsado + gb <= armazenamentoTotal) {
            armazenamentoUsado += gb;
            System.out.println("armazenado com sucesso");
        } else {
            System.out.println("sem espaço");
        }
    }
    void exibirStatus() {
        String status;
        if (ligado) {
            status = "ligado";
        } else {
            status = "desligado";
        }
        System.out.println(marca + " " + modelo + " — " + status);
        System.out.println("Bateria: " + bateria + "%");
        System.out.println("Armazenamento: " +
                armazenamentoUsado + " GB / " +
                armazenamentoTotal + " GB usados");
    }
}