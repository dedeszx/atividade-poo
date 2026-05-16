// Davi Augusto Domingos da Silva Alves
// RA 1261944157
public class Testfilme {

    public static void main(String[] args) {

        Filme filme = new Filme();

        filme.titulo = "Velozes e Furiosos";
        filme.diretor = "Vin diesel";
        filme.anoLancamento = 2003;
        filme.duracao = 107;
        filme.nota = 9.2;

        filme.exibirDetalhes();
    }
}