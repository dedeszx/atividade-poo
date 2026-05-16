// Davi Augusto Domingos da Silva Alves
// RA 1261944157
public class Filme {
    String titulo;
    String diretor;
    int anoLancamento;
    int duracao;
    double nota;

    void exibirDetalhes() {

        System.out.println("Título: " + titulo +
                " (" + anoLancamento + ")");

        System.out.println("Diretor: " + diretor);

        System.out.println("Duração: " +
                duracaoFormatada());

        System.out.println("Nota: " + nota + " ★");

        if (recomendado()) {
            System.out.println("Recomendado: SIM");
        } else {
            System.out.println("Recomendado: NÃO");
        }
    }

    String duracaoFormatada() {

        int horas = duracao / 60;
        int minutos = duracao % 60;

        return horas + "h " + minutos + "m";
    }

    boolean recomendado() {
        return nota >= 7.0;
    }
}