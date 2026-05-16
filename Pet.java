// Davi Augusto Domingos da Silva Alves
// RA 1261944157
public class Pet {
    String nome;
    String especie;
    String raca;
    int idade;
    double peso;
    void apresentar() {
        System.out.println("Olá! Meu nome é " + nome +
                ", sou um " + especie +
                " da raça " + raca + ".");

        System.out.println("Tenho " + idade +
                " anos e peso " + peso + " kg.");
    }
    void aniversario() {
        idade++;
        System.out.println(nome + " fez aniversário!");
    }
    void avaliarPeso(double pesoIdeal) {
        if (peso < pesoIdeal) {
            System.out.println(nome +
                    " está abaixo do peso ideal.");
        } else if (peso > pesoIdeal) {
            System.out.println(nome +
                    " está acima do peso ideal.");
        } else {
            System.out.println(nome +
                    " está no peso ideal.");
        }
    }
}